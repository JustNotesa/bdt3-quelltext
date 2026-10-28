package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.pairing;

import com.bosch.ebike.bes3.messagebus.BleCentralBookmarkParameter;
import com.bosch.ebike.bes3.messagebus.BleCentralScanResult;
import com.bosch.ebike.bes3.messagebus.BleDeviceId;
import com.bosch.ebike.bes3.messagebus.MacAddress;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease4;
import com.bosch.ebike.bes3.messagebus.BleCentralBookmarkParameter.Builder;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralProfileEnumType.BleCentralPeripheralProfileEnum;
import com.bosch.ebike.bes3.messagebus.BleDeviceAddressTypeEnumType.BleDeviceAddressTypeEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import com.google.protobuf.ByteString;
import java.time.Duration;
import java.time.Instant;
import java.time.InstantSource;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyIntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import javafx.util.Pair;
import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.util.Hex;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BluetoothPairingModel extends BdModuleModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(BluetoothPairingModel.class);
   private static final long BLE_RADIO_SCAN_RESULT_PURGE_INTERVAL = 10000L;
   public static final int DEFAULT_NO_OF_BLE_SLOTS = 7;
   private final TaskFactory taskFactory;
   private final Settings settings;
   private final InstantSource instantSource;
   private Task<Void> bleScanRefresh;
   private final BooleanProperty dynamicPairingEnabled = new SimpleBooleanProperty();
   private final BooleanProperty bikeConnectedProperty = new SimpleBooleanProperty();
   private final ObservableList<BluetoothDevice> bookmarkDevices = FXCollections.observableArrayList();
   private final ObservableMap<MacAddress, Pair<Instant, BluetoothDevice>> onlineDevices = FXCollections.observableHashMap();
   private final ObservableList<BluetoothDevice> filteredDevices = FXCollections.observableArrayList();
   private final StringProperty filter = new SimpleStringProperty();
   private final IntegerProperty numberOfBleSlots = new SimpleIntegerProperty(7);
   private final BooleanProperty scanningActiveProperty = new SimpleBooleanProperty();

   @Inject
   BluetoothPairingModel(TaskFactory taskFactory, Settings settings, InstantSource instantSource) {
      this.taskFactory = taskFactory;
      this.settings = settings;
      this.instantSource = instantSource;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.getParticipant()
         .subscribeToDataPointAndReadFromUi(
            RemoteControl.INSTANCE.getDataPoints().getConnectedState(), connected -> this.bikeConnectedProperty.set(connected == EConnectedState.APPLICATION)
         );
      this.getParticipant().subscribe(RemoteControl.INSTANCE.getEvents().getBleCentralScanResults(), this::updateOnlineDeviceList);
      ListenerHandle.createReadableFor(this.filter, this::updateFilteredOnlineDevices).readAndSubscribe();
      ListenerHandle.createReadableFor(this.bookmarkDevices, this::updateFilteredOnlineDevices).subscribe();
      this.getBleCentralDatabaseDevices();
      RemoteControlFeaturePropertiesRelease4 featureProperties = this.getBus()
         .read(RemoteControl.INSTANCE.getDataPoints().getRemoteControlFeaturePropertiesRelease4());
      boolean enabledByFeature = featureProperties != null && featureProperties.getBleCentralScanningAvailable();
      Boolean enabledBySettings = this.settings.get(Setting.ShowBlePairingDynamic);
      this.dynamicPairingEnabled.set(enabledBySettings && enabledByFeature);
      if (this.dynamicPairingEnabled.get()) {
         this.startBleScanning();
      }
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      if (this.dynamicPairingEnabled.get()) {
         this.stopBleScanning();
      }

      this.scanningActiveProperty.set(false);
   }

   private void handleScanningStateChanged(boolean enabled) {
      this.scanningActiveProperty.set(enabled);
      if (!enabled) {
         this.getBus().rpcAsyncNative(RemoteControl.INSTANCE.getDataPoints().getBleCentralScanningEnabled().getSetInBackground(), true);
      }
   }

   private void startBleScanning() {
      this.getParticipant()
         .subscribeToDataPointAndReadFromUi(
            RemoteControl.INSTANCE.getDataPoints().getBleCentralScanningEnabled(), enabled -> this.handleScanningStateChanged(enabled == Boolean.TRUE)
         );
      this.bleScanRefresh = this.taskFactory
         .create(this::updateFilteredOnlineDevices)
         .executeWithFixRate(1000L, this.settings.get(Setting.BleRadioScanRefreshPeriod));
   }

   private void stopBleScanning() {
      this.getBus().rpcAsyncNative(RemoteControl.INSTANCE.getDataPoints().getBleCentralScanningEnabled().getSetInBackground(), false);
      this.bleScanRefresh.cancel();
   }

   ReadOnlyBooleanProperty bikeConnectedProperty() {
      return this.bikeConnectedProperty;
   }

   private void getBleCentralDatabaseDevices() {
      Short noSlots = this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getBleCentralGetAvailableDatabaseSlots());
      this.numberOfBleSlots.set(noSlots != null ? noSlots : 7);
      this.bookmarkDevices.clear();
      this.getBleDevicesFromBrcAndAddToList(this.bookmarkDevices);
   }

   private void getBleDevicesFromBrcAndAddToList(List<BluetoothDevice> bleDeviceList) {
      for (BleDevice bleDevice : this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getBleDevices())) {
         byte[] address = this.getBus().read(bleDevice.getDataPoints().getBleAddress());
         String name = this.getBus().read(bleDevice.getDataPoints().getProductName());
         TYPE_VARIANT type = this.getBus().read(bleDevice.getDataPoints().getTypeVariant());
         if (address != null) {
            bleDeviceList.add(
               new BluetoothDevice(
                  address,
                  type != null ? this.typeVariantToPeripheralProfile(type) : BleCentralPeripheralProfileEnum.UNRECOGNIZED,
                  name != null ? name : "",
                  0,
                  bleDevice.getId()
               )
            );
         }
      }
   }

   private BleCentralPeripheralProfileEnum typeVariantToPeripheralProfile(TYPE_VARIANT typeVariant) {
      return switch (typeVariant) {
         case BOSCH_BLE_DEVICE_BHU3200 -> BleCentralPeripheralProfileEnum.BLE_BOSCH_HEAD_UNIT;
         case BOSCH_BLE_DEVICE_BRC3300, BOSCH_BLE_DEVICE_BRC3310 -> BleCentralPeripheralProfileEnum.BLE_BOSCH_REMOTE_CONTROL;
         case BLE_E_SHIFT_DEVICE -> BleCentralPeripheralProfileEnum.BLE_E_SHIFT;
         default -> BleCentralPeripheralProfileEnum.UNRECOGNIZED;
      };
   }

   private void updateOnlineDeviceList(BleCentralScanResult result) {
      List<BleCentralPeripheralProfileEnum> types = result.getBookmarkParameter().getPeripheralTypeList();
      byte[] address = result.getBookmarkParameter().getBleAddress().getValue().toByteArray();
      BleCentralPeripheralProfileEnum peripheralType = types.get(0);
      this.onlineDevices
         .put(
            result.getBookmarkParameter().getBleAddress(),
            new Pair<>(this.instantSource.instant(), new BluetoothDevice(address, peripheralType, result.getName().getName(), result.getRssi().getValue(), -1))
         );
   }

   private synchronized void updateFilteredOnlineDevices() {
      this.filteredDevices
         .setAll(
            this.onlineDevices
               .values()
               .stream()
               .filter(devicePair -> Duration.between(devicePair.getKey(), this.instantSource.instant()).toMillis() < 10000L)
               .map(Pair::getValue)
               .filter(device -> this.matchesTextFilter(device) && !this.isMacAddressInBookmarkDeviceList(device.getAddress()))
               .sorted(Comparator.comparingInt(BluetoothDevice::getSignalStrength).reversed())
               .limit(10L)
               .toList()
         );
   }

   private boolean matchesTextFilter(BluetoothDevice device) {
      String text = this.filter.get();
      if (StringUtils.isEmpty(text)) {
         return true;
      }

      String deviceNameLowerCase = device.getName().toLowerCase();
      String macAddressString = Hex.getString(device.getAddress()).toLowerCase();
      return Arrays.stream(text.trim().toLowerCase().split("\\s+"))
         .allMatch(searchString -> deviceNameLowerCase.contains(searchString) || macAddressString.contains(searchString.replace(":", "")));
   }

   void updateBleCentralDatabaseAsync() {
      this.taskFactory.create(this::updateBleCentralDatabase).execute();
   }

   private void updateBleCentralDatabase() {
      ObservableList<BluetoothDevice> bleDevicesOnBrc = FXCollections.observableArrayList();
      this.getBleDevicesFromBrcAndAddToList(bleDevicesOnBrc);
      bleDevicesOnBrc.filtered(it -> !this.bookmarkDevices.contains(it)).forEach(this::unbookmarkDevice);
      this.bookmarkDevices.filtered(it -> !bleDevicesOnBrc.contains(it)).forEach(this::bookmarkDevice);
   }

   private void unbookmarkDevice(BluetoothDevice device) {
      List<BleDevice> bleDevices = this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getBleDevices());
      bleDevices.stream()
         .filter(bleDevice -> Arrays.equals(this.getBus().read(bleDevice.getDataPoints().getBleAddress()), device.getAddress()))
         .findFirst()
         .ifPresent(it -> this.getBus().rpcSync(it.getMethods().getUnbookmark()).observeLeft(e -> EitherUtils.log(LOGGER, e)));
   }

   private void bookmarkDevice(BluetoothDevice device) {
      ByteString byteString = ByteString.copyFrom(device.getAddress());
      Builder bookmarkBuilder = BleCentralBookmarkParameter.newBuilder();
      MacAddress macAddress = MacAddress.newBuilder().setValue(byteString.substring(0, 6)).build();
      bookmarkBuilder.setBleAddress(macAddress);
      if (byteString.size() == 9) {
         BleDeviceAddressTypeEnum addressType = BleDeviceAddressTypeEnum.forNumber(byteString.byteAt(6));
         byte vendorId = byteString.byteAt(7);
         byte componentId = byteString.byteAt(8);
         BleDeviceId deviceId = BleDeviceId.newBuilder().setVendorId(vendorId).setComponentId(componentId).build();
         bookmarkBuilder.setBleAddressType(addressType).setDeviceId(deviceId).build();
      }

      BleCentralBookmarkParameter bookmark = bookmarkBuilder.build();
      this.getBus().rpcSync(RemoteControl.INSTANCE.getMethods().getBleCentralBookmark(), bookmark).observeLeft(e -> EitherUtils.log(LOGGER, e));
   }

   ObservableList<BluetoothDevice> bookmarkDevices() {
      return this.bookmarkDevices;
   }

   void addBookmarkDevice(BluetoothDevice device) {
      this.bookmarkDevices.add(device);
   }

   void removeBookmarkDevice(BluetoothDevice device) {
      this.bookmarkDevices.remove(device);
   }

   boolean isNameInBookmarkDeviceList(String name) {
      return this.bookmarkDevices.stream().map(BluetoothDevice::getName).anyMatch(btName -> btName.equals(name));
   }

   boolean isMacAddressInBookmarkDeviceList(byte[] macAddress) {
      return this.bookmarkDevices.stream().map(BluetoothDevice::getAddress).anyMatch(btAddress -> Arrays.equals(btAddress, 0, 6, macAddress, 0, 6));
   }

   boolean isPeripheralTypeUnique(BleCentralPeripheralProfileEnum peripheralProfile) {
      return peripheralProfile == null
         || peripheralProfile == BleCentralPeripheralProfileEnum.UNRECOGNIZED
         || this.bookmarkDevices.stream().map(BluetoothDevice::getPeripheralProfile).filter(peripheralProfile::equals).count() < 2L;
   }

   ObservableList<BluetoothDevice> filteredOnlineDevices() {
      return this.filteredDevices;
   }

   StringProperty filterProperty() {
      return this.filter;
   }

   public boolean isDynamicPairingEnabled() {
      return this.dynamicPairingEnabled.get();
   }

   public ReadOnlyBooleanProperty dynamicPairingEnabledProperty() {
      return this.dynamicPairingEnabled;
   }

   public ReadOnlyIntegerProperty numberOfBleSlotsProperty() {
      return this.numberOfBleSlots;
   }

   public int getNumberOfAvailbleSlots() {
      return this.numberOfBleSlots.get();
   }

   public BooleanProperty scanningActiveProperty() {
      return this.scanningActiveProperty;
   }
}
