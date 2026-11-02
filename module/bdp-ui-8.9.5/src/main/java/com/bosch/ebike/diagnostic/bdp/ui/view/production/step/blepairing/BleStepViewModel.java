package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.blepairing;

import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.InputValidationResult;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepOwner;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepViewModel;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.apache.commons.lang3.StringUtils;

public class BleStepViewModel extends ProductionStepViewModel {
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private Settings settings;
   private final BooleanProperty availableByConfiguration = new SimpleBooleanProperty();
   private final IntegerProperty numberOfBleDevices = new SimpleIntegerProperty(0);
   private final ProductionViewTexts productionViewTexts;
   private final List<StringProperty> bluetoothAddressValues = new ArrayList<>();

   @Inject
   protected BleStepViewModel(@Assisted ProductionViewTexts translation, @Assisted ProductionStepOwner owner) {
      super(new ProductionStepProperty(owner, ProductionStepProperty.ProductionStep.BLE, null, null), owner);
      this.productionViewTexts = translation;
   }

   @Override
   public void init() {
      super.init();
      this.availableByConfiguration.addListener((observable, oldValue, newValue) -> this.reset(true));
      this.numberOfBleDevices.addListener((observable, oldValue, newValue) -> this.reset(true));
      this.reset(true);
   }

   @Override
   public void reset(boolean forceReset) {
      this.getStepProperty().setInputExists(false);
      this.initializeValueProperties();
      if (Boolean.TRUE.equals(this.availableByConfiguration.get())) {
         this.updateState(ProductionStepProperty.ProductionStepState.MANDATORY);
      } else {
         this.updateState(ProductionStepProperty.ProductionStepState.INVISIBLE);
      }
   }

   @Override
   public List<String> getInputs() {
      return new ArrayList<>();
   }

   @Override
   public InputValidationResult onAnyInputChanged(List<String> allInputs, ProductionStepProperty.ProductionStep focussedProductionStep) {
      return new InputValidationResult();
   }

   public BooleanProperty availableByConfigurationProperty() {
      return this.availableByConfiguration;
   }

   public IntegerProperty numberOfBleDevicesProperty() {
      return this.numberOfBleDevices;
   }

   public void showInputPopup() {
      this.updateState(ProductionStepProperty.ProductionStepState.FOCUSED);
      List<String> macAddresses = new ArrayList<>();

      for (int i = 0; i < this.numberOfBleDevicesProperty().get(); i++) {
         String macAddress = this.bluetoothAddressValues.get(i).get();
         if (!StringUtils.equals(macAddress, this.productionViewTexts.bluetoothAddressNotRecorded().get())) {
            macAddresses.add(macAddress);
         } else {
            macAddresses.add("");
         }
      }

      this.popupProvider.getBluetoothAddressPopup(macAddresses, this::onInputFinished).show();
   }

   private void onInputFinished(List<String> macAddresses) {
      if (null != macAddresses && !macAddresses.isEmpty()) {
         for (int i = 0; i < macAddresses.size(); i++) {
            String macAddress = macAddresses.get(i);
            if (StringUtils.isNotEmpty(macAddress)) {
               this.bluetoothAddressValues.get(i).set(this.editMacAddress(macAddress));
            } else {
               this.bluetoothAddressValues.get(i).set(this.productionViewTexts.bluetoothAddressNotRecorded().get());
            }
         }
      }

      if (this.isInputComplete()) {
         this.updateState(ProductionStepProperty.ProductionStepState.VALID);
         this.getStepProperty().setInputExists(true);
      } else {
         this.updateState(ProductionStepProperty.ProductionStepState.MANDATORY);
         this.getStepProperty().setInputExists(false);
      }

      this.getOwner().stepDone(ProductionStepProperty.ProductionStep.BLE);
   }

   private boolean isInputComplete() {
      for (int i = 0; i < this.numberOfBleDevices.get(); i++) {
         if (StringUtils.equals(this.bluetoothAddressValues.get(i).get(), this.productionViewTexts.bluetoothAddressNotRecorded().get())) {
            return false;
         }
      }

      return true;
   }

   private String editMacAddress(String macAddress) {
      macAddress = macAddress.replace(":", "").replace("-", "").replace("@", "").replace(" ", "");
      macAddress = macAddress.toUpperCase(Locale.ROOT);
      StringBuilder editedMacAddress = new StringBuilder();

      for (int i = 0; i < macAddress.length(); i++) {
         if (i != 0 && i % 2 == 0) {
            editedMacAddress.append(":");
         }

         editedMacAddress.append(macAddress.charAt(i));
      }

      return editedMacAddress.toString();
   }

   private void updateState(ProductionStepProperty.ProductionStepState state) {
      this.getStepProperty().setState(state);
      switch (state) {
         case INVISIBLE:
         case VALID:
         case MANDATORY:
            this.getStepProperty().setInputInvalid(false);
            break;
         case IDLE_MANDATORY:
         case INVALID:
            this.getStepProperty().setInputInvalid(true);
         case IDLE:
         case FOCUSED:
      }
   }

   String getBluetoothAddressLabel(int number) {
      return MessageFormat.format(this.productionViewTexts.bluetoothAddress().get(), number);
   }

   StringExpression getBluetoothAddressValue(int number) {
      return this.bluetoothAddressValues.get(number - 1);
   }

   private void initializeValueProperties() {
      for (int i = this.bluetoothAddressValues.size(); i < this.numberOfBleDevices.get(); i++) {
         this.bluetoothAddressValues.add(new SimpleStringProperty(this.productionViewTexts.bluetoothAddressNotRecorded().get()));
      }

      for (StringProperty value : this.bluetoothAddressValues) {
         value.set(this.productionViewTexts.bluetoothAddressNotRecorded().get());
      }
   }

   public List<String> getEnteredMacAddresses() {
      ArrayList<String> addresses = new ArrayList<>();

      for (StringProperty addressProperty : this.bluetoothAddressValues) {
         String address = addressProperty.get();
         if (StringUtils.isNotEmpty(address) && !StringUtils.equals(address, this.productionViewTexts.bluetoothAddressNotRecorded().get())) {
            addresses.add(address);
         }
      }

      return addresses;
   }

   public interface Factory {
      BleStepViewModel get(ProductionViewTexts translation, ProductionStepOwner owner);
   }
}
