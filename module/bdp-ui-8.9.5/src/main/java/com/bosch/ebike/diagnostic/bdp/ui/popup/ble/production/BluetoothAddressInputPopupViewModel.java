package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.production;

import com.bosch.ebike.diagnostic.base.domain.framework.util.MacAddressUtils;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModelBase;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyIntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import org.apache.commons.lang3.StringUtils;

public class BluetoothAddressInputPopupViewModel extends BdSimplePopupViewModelBase {
   public static final String PRODUCTION_BLE_POPUP = "productionBlePopup";
   @InjectTexts
   private BluetoothAddressInputPopupTexts texts;
   @InjectTexts
   private BluetoothAddressInputButtonTexts btnTexts;
   private BooleanProperty inputValidProperty = new SimpleBooleanProperty();
   private IntegerProperty numberOfAddresses = new SimpleIntegerProperty();
   private List<BdLabelTextProperty> bluetoothAddresses = new ArrayList<>();
   private final ObjectProperty<Runnable> confirmActionProperty = new SimpleObjectProperty<>();

   @Override
   protected void extend() {
      this.idProperty().set("productionBlePopup");
      this.titleTextProperty().bind(this.texts.title());
      this.descriptionTextProperty().bind(this.texts.description());
      this.addSecondaryButton(this.btnTexts.btnCancelWithEsc(), () -> this.closeActionProperty().get().run(), "btnCancel");
      BdButtonProperty btnAdd = this.addPrimaryButton(this.texts.add(), () -> this.confirmActionProperty.get().run(), "btnAdd");
      btnAdd.disableProperty().bind(this.inputValidProperty.not());
   }

   private void initBluetoothAddressesList(int numberOfAddresses) {
      for (int i = 0; i < numberOfAddresses; i++) {
         BdLabelTextProperty addressProperty = new BdLabelTextProperty();
         addressProperty.textProperty().addListener((observable, oldValue, newValue) -> this.validateAddressInput());
         addressProperty.focusedProperty().addListener((observable, oldValue, newValue) -> this.checkTextFieldContent(addressProperty));
         this.bluetoothAddresses.add(addressProperty);
      }
   }

   private void validateAddressInput() {
      boolean isValid = true;

      for (BdLabelTextProperty addressProperty : this.bluetoothAddresses) {
         String mac = addressProperty.textProperty().get();
         if (StringUtils.isNotEmpty(mac)) {
            if (MacAddressUtils.isValidAddress(mac)) {
               int numCount = this.getNumberOfDuplicateAddresses(addressProperty);
               if (numCount > 0) {
                  isValid = false;
                  addressProperty.setErrorText(this.texts.multipleValue().get());
               } else {
                  addressProperty.setErrorText(null);
               }
            } else {
               isValid = false;
               addressProperty.setErrorText(this.texts.notValidMacAddress().get());
            }
         } else {
            isValid = false;
            addressProperty.setErrorText(null);
         }
      }

      this.inputValidProperty.set(isValid);
   }

   private int getNumberOfDuplicateAddresses(BdLabelTextProperty addressProperty) {
      int numCount = 0;
      String addressOne = addressProperty.textProperty().get();

      for (BdLabelTextProperty labelTxtProperty : this.bluetoothAddresses) {
         if (!labelTxtProperty.equals(addressProperty) && MacAddressUtils.isSameAddress(addressOne, labelTxtProperty.textProperty().get())) {
            numCount++;
         }
      }

      return numCount;
   }

   void checkTextFieldContent(BdLabelTextProperty txtProperty) {
      if (!txtProperty.isFocused() && StringUtils.isEmpty(txtProperty.textProperty().get())) {
         txtProperty.setErrorText(this.texts.emptyValue().get());
      }
   }

   public List<BdLabelTextProperty> getBluetoothAddresses() {
      return this.bluetoothAddresses;
   }

   public ReadOnlyIntegerProperty numberOfAddressesProperty() {
      return this.numberOfAddresses;
   }

   public void setNumberOfAddresses(int numberOfAddresses) {
      this.initBluetoothAddressesList(numberOfAddresses);
      this.numberOfAddresses.set(numberOfAddresses);
   }

   boolean isInputValid() {
      return this.inputValidProperty.get();
   }

   public ObjectProperty<Runnable> confirmActionProperty() {
      return this.confirmActionProperty;
   }
}
