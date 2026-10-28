package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.popup;

import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.integration.ContainerImportView;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.integration.ContainerImportViewModel;
import de.saxsys.mvvmfx.utils.commands.Action;

public class ContainerImportPopup extends BdViewPopup<ContainerImportView, ContainerImportViewModel, Void> {
   private static final double HEIGHT = 650.0;
   private static final double WIDTH = 740.0;
   private static final PopupPriority popupPriority = PopupPriority.CONTAINER_IMPORT;

   public ContainerImportPopup() {
      super(null, popupPriority.getContext(), popupPriority.getPriority());
   }

   @Override
   protected void bindActions() {
      this.getViewModel().setOnCloseAction(new Action() {
         @Override
         protected void action() throws Exception {
            ContainerImportPopup.this.close(null);
         }
      });
      this.getPopup().setPrefHeight(650.0);
      this.getPopup().setPrefWidth(740.0);
   }

   public interface Provider {
      ContainerImportPopup get();
   }
}
