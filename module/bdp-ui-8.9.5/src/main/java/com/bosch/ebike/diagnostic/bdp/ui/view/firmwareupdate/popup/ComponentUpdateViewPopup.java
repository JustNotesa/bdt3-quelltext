package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.popup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.ComponentUpdateView;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.ComponentUpdateViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;

public class ComponentUpdateViewPopup extends BdViewPopup<ComponentUpdateView, ComponentUpdateViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.COMPONENT_UPDATE;

   @Inject
   public ComponentUpdateViewPopup(@Assisted Consumer<Boolean> consumer, BdFluentViewLoader viewLoaderader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoaderader);
   }

   @Override
   protected void bindActions() {
      this.getViewModel().onCompleteExitProperty().set(() -> {
         this.closeBikeTransferPopup();
         this.close(true);
      });
      this.getViewModel().onCancelExitProperty().set(() -> {
         this.closeBikeTransferPopup();
         this.close(false);
      });
      this.getPopup().setPrefSize(1100.0, 700.0);
   }

   private void closeBikeTransferPopup() {
      this.getViewModel().getBikeFlashService().clearProgress();
   }

   public interface Provider {
      ComponentUpdateViewPopup get(Consumer<Boolean> consumer);
   }
}
