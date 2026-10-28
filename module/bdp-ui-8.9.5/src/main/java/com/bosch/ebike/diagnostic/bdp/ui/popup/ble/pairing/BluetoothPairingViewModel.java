package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.pairing;

import com.bosch.ebike.diagnostic.base.domain.framework.util.MacAddressUtils;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableProperty;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner.ProgressSpinnerSingleIconProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.google.inject.Inject;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BluetoothPairingViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(BluetoothPairingViewModel.class);
   @InjectTexts
   private BluetoothPairingTexts popupTexts;
   @InjectTexts
   private BluetoothPairingHintTexts hintTexts;
   @InjectTexts
   private TxtProperties sharedTexts;
   @InjectTexts
   private ComponentTileTexts componentTileTexts;
   @Inject
   private BluetoothPairingModel model;
   @Inject
   private BdFormatter formatter;
   @Inject
   private BdPopupProvider popupProvider;
   private Runnable closeAction = () -> {};
   private Runnable saveAction = () -> {};
   private final List<BluetoothDeviceProperty> deviceProperties = new ArrayList<>();
   private final BooleanProperty inputValid = new SimpleBooleanProperty();
   private final BdButtonProperty btnCloseProperty = new BdButtonProperty();
   private final BdButtonProperty btnCancelProperty = new BdButtonProperty();
   private final BdButtonProperty btnSaveProperty = new BdButtonProperty();
   private final BdButtonProperty btnBluetoothGuideProperty = new BdButtonProperty();
   private final BdLabelTextProperty txtFilterProperty = new BdLabelTextProperty();
   private final BdButtonProperty btnAddDevicesProperty = new BdButtonProperty();
   private final BdTableProperty tblOnlineDevicesProperty = new BdTableProperty();
   private final ProgressSpinnerSingleIconProperty scanningSpinnerIconProperty = new ProgressSpinnerSingleIconProperty();
   private ObservableList<BluetoothDevice> selectedOnlineDevices = FXCollections.observableArrayList();

   @Override
   public void init() {
      this.btnCloseProperty.setOnAction(discard -> this.closeAction.run());
      this.btnCloseProperty.typeProperty().set(ButtonType.TERTIARY);
      this.btnCloseProperty.iconProperty().set(BdIcon.CLOSE);
      this.btnCloseProperty.setId("btnClose");
      this.btnCancelProperty.setOnAction(discard -> this.closeAction.run());
      this.btnCancelProperty.labelTextProperty().bind(this.sharedTexts.cancel());
      this.btnCancelProperty.typeProperty().set(ButtonType.SECONDARY);
      this.btnCancelProperty.setId("btnCancel");
      this.btnSaveProperty.setOnAction(discard -> {
         this.model.updateBleCentralDatabaseAsync();
         this.saveAction.run();
      });
      this.btnSaveProperty.labelTextProperty().bind(this.sharedTexts.save());
      this.btnSaveProperty.typeProperty().set(ButtonType.PRIMARY);
      this.btnSaveProperty.disableProperty().bind(this.inputValid.not());
      this.btnSaveProperty.setId("btnSave");
      this.btnBluetoothGuideProperty.setOnAction(discard -> this.popupProvider.getBluetoothGuidePopup().show());
      this.btnBluetoothGuideProperty.labelTextProperty().bind(this.componentTileTexts.bluetoothGuide());
      this.btnBluetoothGuideProperty.typeProperty().set(ButtonType.TERTIARY);
      this.btnBluetoothGuideProperty.iconProperty().set(BdIcon.QUESTION_FRAME);
      this.btnBluetoothGuideProperty.setId("btnBluetoothGuide");
      this.deviceProperties.add(this.createDeviceInputProperty("txtDevice1"));
      this.deviceProperties.add(this.createDeviceInputProperty("txtDevice2"));
      this.deviceProperties.add(this.createDeviceInputProperty("txtDevice3"));
      this.deviceProperties.add(this.createDeviceInputProperty("txtDevice4"));
      this.deviceProperties.add(this.createDeviceInputProperty("txtDevice5"));
      this.deviceProperties.add(this.createDeviceInputProperty("txtDevice6"));
      this.deviceProperties.add(this.createDeviceInputProperty("txtDevice7"));
      this.txtFilterProperty.setId("txtFilter");
      this.txtFilterProperty.labelTextProperty().bind(this.popupTexts.scanFilter());
      this.model.filterProperty().bind(this.txtFilterProperty.textProperty());
      this.tblOnlineDevicesProperty.setId("tblOnlineDevices");
      this.btnAddDevicesProperty.labelTextProperty().bind(this.popupTexts.addSelection());
      this.btnAddDevicesProperty.iconProperty().set(BdIcon.PLUS_FRAME);
      this.btnAddDevicesProperty.typeProperty().set(ButtonType.TERTIARY);
      this.btnAddDevicesProperty.setId("btnAddDevices");
      this.btnAddDevicesProperty.setOnAction(discard -> this.addSelectionToBookmark());
      this.model.numberOfBleSlotsProperty().addListener((observable, oldValue, newValue) -> this.onNumberOfAvailabelSlotsChanged((Integer)newValue));
      this.onNumberOfAvailabelSlotsChanged(this.model.getNumberOfAvailbleSlots());
      this.scanningSpinnerIconProperty.isSpinningProperty().bind(this.model.scanningActiveProperty());
   }

   @Override
   public void load() {
      this.model.startSubscriptions();
      this.initializePairedDevices();
      ListenerHandle.<Boolean>createReadableFor(this.model.bikeConnectedProperty(), connected -> {
         if (!Boolean.TRUE.equals(connected)) {
            this.closeAction.run();
         }
      }).readAndSubscribe();
   }

   @Override
   public void unload() {
      this.model.stopSubscriptions();
   }

   private BluetoothDeviceProperty createDeviceInputProperty(String id) {
      BluetoothDeviceProperty deviceProperty = new BluetoothDeviceProperty();
      deviceProperty.textProperty().addListener((observable, oldValue, newValue) -> this.onInputChanged(deviceProperty, newValue));
      deviceProperty.addButton(BdIcon.PLUS, null);
      deviceProperty.focusedProperty().addListener((observable, oldValue, newValue) -> {
         if (!Boolean.TRUE.equals(newValue)) {
            this.onFocusLost(deviceProperty);
         }
      });
      deviceProperty.managedProperty().bind(deviceProperty.visibleProperty());
      deviceProperty.setId(id);
      return deviceProperty;
   }

   private void initializePairedDevices() {
      int index = 0;

      for (BluetoothDevice btDevice : this.model.bookmarkDevices()) {
         this.showDeviceInfo(this.deviceProperties.get(index), btDevice);
         index++;
      }

      this.recomputeDeviceTypeWarnings();
   }

   void onFocusLost(BluetoothDeviceProperty deviceProperty) {
      if (deviceProperty.getDevice() == null && !deviceProperty.hasError()) {
         String text = deviceProperty.textProperty().get();
         if (MacAddressUtils.isValidAddress(text)) {
            BluetoothDevice device = new BluetoothDevice(this.getMacAddressBytes(text));
            this.setDeviceInputPropertyValue(deviceProperty, device);
         }
      }
   }

   private void setDeviceInputPropertyValue(BluetoothDeviceProperty deviceProperty, BluetoothDevice device) {
      this.model.addBookmarkDevice(device);
      this.showDeviceInfo(deviceProperty, device);
   }

   private void setNextEmptyDeviceInputPropertyValue(BluetoothDevice device) {
      Optional<BluetoothDeviceProperty> deviceInputPropertyOptional = this.deviceProperties
         .stream()
         .filter(it -> StringUtils.isEmpty(it.textProperty().get()))
         .findFirst();
      if (deviceInputPropertyOptional.isPresent()) {
         this.setDeviceInputPropertyValue(deviceInputPropertyOptional.get(), device);
      }
   }

   private void showDeviceInfo(BluetoothDeviceProperty deviceProperty, BluetoothDevice device) {
      deviceProperty.setDevice(device);
      String addressString = this.formatter.macToString(device.getAddress());
      if (StringUtils.isNotEmpty(device.getName())) {
         deviceProperty.textProperty().set(device.getName());
         deviceProperty.infoTextProperty().set(addressString);
      } else {
         deviceProperty.textProperty().set(addressString);
         deviceProperty.infoTextProperty().set(null);
      }

      this.showDeleteIconButton(deviceProperty, device);
   }

   private void onInputChanged(BluetoothDeviceProperty deviceProperty, String text) {
      if (StringUtils.isEmpty(text)) {
         deviceProperty.setButton(BdIcon.PLUS, null);
         deviceProperty.setErrorText(null);
         this.recomputeValidity();
      } else {
         deviceProperty.buttonProperties().set(null);
         this.validateInput(deviceProperty, text);
         this.recomputeValidity();
      }
   }

   private void validateInput(BluetoothDeviceProperty deviceProperty, String text) {
      if (deviceProperty.getDevice() == null) {
         if (!this.isDeviceNameOrValidMacAddress(text)) {
            deviceProperty.setErrorText(this.hintTexts.notValidMacAddress().get());
            return;
         }

         if (!this.isMacAddressUnique(text)) {
            deviceProperty.setErrorText(this.popupTexts.hintDuplicate().get());
            return;
         }
      }

      deviceProperty.setErrorText(null);
   }

   private boolean isDeviceNameOrValidMacAddress(@NotNull String text) {
      return this.model.isNameInBookmarkDeviceList(text) || MacAddressUtils.isValidAddress(text);
   }

   private boolean isMacAddressUnique(String address) {
      return MacAddressUtils.isValidAddress(address) ? !this.model.isMacAddressInBookmarkDeviceList(this.getMacAddressBytes(address)) : true;
   }

   private void showDeleteIconButton(BluetoothDeviceProperty deviceInputProperty, BluetoothDevice device) {
      deviceInputProperty.setButton(BdIcon.DELETE, () -> this.onDeleteIconClicked(deviceInputProperty, device));
   }

   private void onDeleteIconClicked(BluetoothDeviceProperty deviceProperty, BluetoothDevice device) {
      this.model.removeBookmarkDevice(device);
      deviceProperty.textProperty().set("");
      deviceProperty.infoTextProperty().set(null);
      deviceProperty.setDevice(null);
      this.recomputeDeviceTypeWarnings();
      this.recomputeDeviceTypeErrors();
   }

   private byte[] getMacAddressBytes(String address) {
      try {
         String hexString = MacAddressUtils.toHexString(address);
         return Hex.decodeHex(hexString);
      } catch (DecoderException e) {
         LOGGER.error("Error parsing mac address", e);
         return new byte[0];
      }
   }

   protected void addSelectionToBookmark() {
      List<BluetoothDevice> devices = this.selectedOnlineDevices.stream().toList();
      devices.forEach(this::setNextEmptyDeviceInputPropertyValue);
      this.recomputeDeviceTypeWarnings();
   }

   BluetoothDeviceProperty getDeviceProperty(int number) {
      if (number >= 1 && number <= this.model.getNumberOfAvailbleSlots()) {
         return this.deviceProperties.get(number - 1);
      } else {
         throw new IllegalArgumentException("Argument " + number + " out of range. Must be in the range from 1 to " + this.model.getNumberOfAvailbleSlots());
      }
   }

   private void recomputeValidity() {
      this.inputValid.set(this.deviceProperties.stream().map(it -> it.errorTextProperty().get()).allMatch(Objects::isNull));
   }

   private void recomputeDeviceTypeWarnings() {
      this.deviceProperties.forEach(deviceProperty -> {
         BluetoothDevice device = deviceProperty.getDevice();
         if (device != null && !this.model.isPeripheralTypeUnique(device.getPeripheralProfile())) {
            String warningText = MessageFormat.format("{0} ({1})", this.popupTexts.hintDuplicateType().get(), this.formatter.macToString(device.getAddress()));
            deviceProperty.setWarningText(warningText);
         } else {
            deviceProperty.setWarningText(null);
         }
      });
   }

   private void recomputeDeviceTypeErrors() {
      this.deviceProperties.forEach(deviceProperty -> {
         if (!StringUtils.isEmpty(deviceProperty.textProperty().get())) {
            this.validateInput(deviceProperty, deviceProperty.textProperty().get());
            this.onFocusLost(deviceProperty);
         }
      });
      this.recomputeValidity();
   }

   void setCloseAction(Runnable closeAction) {
      this.closeAction = closeAction;
   }

   void setSaveAction(Runnable saveAction) {
      this.saveAction = saveAction;
   }

   BooleanProperty inputValidProperty() {
      return this.inputValid;
   }

   BdButtonProperty btnCloseProperty() {
      return this.btnCloseProperty;
   }

   BdButtonProperty btnSaveProperty() {
      return this.btnSaveProperty;
   }

   BdButtonProperty btnCancelProperty() {
      return this.btnCancelProperty;
   }

   public BdButtonProperty btnBluetoothGuideProperty() {
      return this.btnBluetoothGuideProperty;
   }

   StringBinding titleTextProperty() {
      return this.popupTexts.title();
   }

   StringBinding descriptionTextProperty() {
      return this.popupTexts.description();
   }

   StringBinding bookmarkTextProperty() {
      return Bindings.createStringBinding(
         () -> MessageFormat.format(this.popupTexts.bookmarkedDevices().get(), this.model.bookmarkDevices().size(), this.model.getNumberOfAvailbleSlots()),
         this.model.bookmarkDevices()
      );
   }

   StringBinding scanDevicesTextProperty() {
      return this.popupTexts.scanDevices();
   }

   BdLabelTextProperty txtFilterProperty() {
      return this.txtFilterProperty;
   }

   BdButtonProperty btnAddDevicesProperty() {
      return this.btnAddDevicesProperty;
   }

   BdTableProperty tblOnlineDevicesProperty() {
      return this.tblOnlineDevicesProperty;
   }

   ObservableList<BluetoothDevice> filteredOnlineDevices() {
      return this.model.filteredOnlineDevices();
   }

   void setSelectedOnlineItemsList(ObservableList<BluetoothDevice> list) {
      this.selectedOnlineDevices = list;
      this.btnAddDevicesProperty.disableProperty().unbind();
      this.btnAddDevicesProperty
         .disableProperty()
         .bind(
            Bindings.createBooleanBinding(
               () -> this.selectedOnlineDevices.isEmpty()
                  || this.model.bookmarkDevices().size() + this.selectedOnlineDevices.size() > this.model.getNumberOfAvailbleSlots(),
               this.selectedOnlineDevices,
               this.model.bookmarkDevices()
            )
         );
   }

   public BdFormatter getFormatter() {
      return this.formatter;
   }

   StringBinding noDevicesTextProperty() {
      return this.popupTexts.noDevicesFound();
   }

   public boolean isDynamicPairingEnabled() {
      return this.model.isDynamicPairingEnabled();
   }

   public ReadOnlyBooleanProperty dynamicPairingEnabledProperty() {
      return this.model.dynamicPairingEnabledProperty();
   }

   void onNumberOfAvailabelSlotsChanged(int noOfSlots) {
      for (int i = 0; i < this.deviceProperties.size(); i++) {
         this.deviceProperties.get(i).visibleProperty().set(i < noOfSlots);
      }
   }

   public ProgressSpinnerSingleIconProperty scanningSpinnerIconProperty() {
      return this.scanningSpinnerIconProperty;
   }
}
