package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.pairing;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;

public class BluetoothPairingPopup extends BdViewPopup<BluetoothPairingView, BluetoothPairingViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.BLUETOOTH_PAIRING;

   @Inject
   public BluetoothPairingPopup(@Assisted Consumer<Boolean> consumer, BdFluentViewLoader viewLoader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
   }

   @Override
   protected void bindActions() {
      this.getViewModel().setCloseAction(() -> this.close(false));
      this.getViewModel().setSaveAction(() -> this.close(true));
   }

   public interface Provider {
      BluetoothPairingPopup get(Consumer<Boolean> consumer);
   }
}
