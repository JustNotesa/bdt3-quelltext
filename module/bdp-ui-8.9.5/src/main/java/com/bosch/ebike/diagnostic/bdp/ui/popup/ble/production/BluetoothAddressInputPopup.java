package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.production;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.KeyToProceed;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import javafx.event.EventHandler;
import javafx.scene.input.KeyEvent;

public class BluetoothAddressInputPopup extends BdJavaViewPopup<BluetoothAddressInputPopupView, BluetoothAddressInputPopupViewModel, List<String>> {
   private static final PopupPriority popupPriority = PopupPriority.BLUETOOTH_ADDRESS_INPUT;
   @Inject
   private TaskFactory taskFactory;
   @Inject
   private Settings settings;
   private KeyToProceed keyToProceed = KeyToProceed.TAB_OR_ENTER;
   final EventHandler<KeyEvent> sceneEventFilter = event -> {
      switch (event.getCode()) {
         case ESCAPE:
            this.getViewModel().closeActionProperty().get().run();
            event.consume();
            break;
         case TAB:
            if (this.keyToProceed == KeyToProceed.TAB || this.keyToProceed == KeyToProceed.TAB_OR_ENTER) {
               if (event.isShiftDown()) {
                  this.focusPreviousInputField();
               } else {
                  this.focusNextInputField();
               }
            }

            event.consume();
            break;
         case ENTER:
            if (this.keyToProceed == KeyToProceed.ENTER || this.keyToProceed == KeyToProceed.TAB_OR_ENTER) {
               this.focusNextInputField();
               event.consume();
            }
            break;
         case DOWN:
            this.focusNextInputField();
            event.consume();
            break;
         case UP:
            this.focusPreviousInputField();
            event.consume();
      }
   };

   @Inject
   public BluetoothAddressInputPopup(@Assisted List<String> macAddresses, @Assisted Consumer<List<String>> consumer, BdFluentViewLoader viewLoader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.setBluetoothAddressesList(macAddresses);
      this.getViewModel().closeActionProperty().set(() -> this.close(List.of()));
      this.getViewModel()
         .confirmActionProperty()
         .set(
            () -> this.close(
               this.getViewModel()
                  .getBluetoothAddresses()
                  .stream()
                  .map(labelTextProperty -> labelTextProperty.textProperty().get())
                  .collect(Collectors.toList())
            )
         );
      this.getView().sceneProperty().addListener((o, oc, nc) -> {
         if (nc != null) {
            nc.addEventFilter(KeyEvent.KEY_PRESSED, this.sceneEventFilter);
            this.taskFactory.create(() -> {}).onSuccessUI(aVoid -> {
               if (!this.getViewModel().getBluetoothAddresses().isEmpty()) {
                  this.getViewModel().getBluetoothAddresses().get(0).requestFocus();
               }
            }).executeWithDelay(50L);
         }

         if (oc != null) {
            oc.removeEventFilter(KeyEvent.KEY_PRESSED, this.sceneEventFilter);
         }
      });
   }

   @Override
   public void show() {
      super.show();
      this.keyToProceed = this.settings.get(Setting.ProductionNextStepKey);
   }

   private void setBluetoothAddressesList(List<String> macAddresses) {
      this.getViewModel().setNumberOfAddresses(macAddresses.size());

      for (String macAddress : macAddresses) {
         this.getViewModel().getBluetoothAddresses().get(macAddresses.indexOf(macAddress)).textProperty().set(macAddress);
      }
   }

   private void focusNextInputField() {
      List<BdLabelTextProperty> bluetoothAddresses = this.getViewModel().getBluetoothAddresses();

      for (BdLabelTextProperty addressProperty : bluetoothAddresses) {
         if (addressProperty.isFocused()) {
            if (bluetoothAddresses.indexOf(addressProperty) == bluetoothAddresses.size() - 1) {
               if (!this.getViewModel().getButtons().get(1).isDisabled()) {
                  this.getViewModel().confirmActionProperty().get().run();
               }
            } else {
               bluetoothAddresses.get(bluetoothAddresses.indexOf(addressProperty) + 1).requestFocus();
            }
            break;
         }
      }
   }

   private void focusPreviousInputField() {
      List<BdLabelTextProperty> bluetoothAddresses = this.getViewModel().getBluetoothAddresses();

      for (BdLabelTextProperty addressProperty : bluetoothAddresses) {
         if (addressProperty.isFocused() && bluetoothAddresses.indexOf(addressProperty) > 0) {
            bluetoothAddresses.get(bluetoothAddresses.indexOf(addressProperty) - 1).requestFocus();
            break;
         }
      }
   }

   public interface Provider {
      BluetoothAddressInputPopup get(List<String> macAddresses, Consumer<List<String>> consumer);
   }
}
