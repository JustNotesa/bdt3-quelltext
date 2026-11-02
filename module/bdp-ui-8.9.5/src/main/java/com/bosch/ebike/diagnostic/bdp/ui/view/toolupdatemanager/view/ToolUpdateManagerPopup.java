package com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.view;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.viewmodel.ToolUpdateManagerViewModel;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javax.inject.Inject;

public class ToolUpdateManagerPopup extends BdViewPopup<ToolUpdateManagerView, ToolUpdateManagerViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.TOOL_UPDATE_MANAGER;

   @Inject
   public ToolUpdateManagerPopup(@Assisted Consumer<Void> consumer, BdFluentViewLoader viewLoader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
   }

   @Override
   protected void bindActions() {
      this.getViewModel().setCloseAction(() -> this.close(null));
   }

   public interface Provider {
      ToolUpdateManagerPopup get(Consumer<Void> consumer);
   }
}
