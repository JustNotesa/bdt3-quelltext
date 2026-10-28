package com.bosch.ebike.diagnostic.bdp.ui.view.checkupdate.popup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.view.checkupdate.control.BdUpdateRequestView;
import com.bosch.ebike.diagnostic.bdp.ui.view.checkupdate.control.BdUpdateRequestViewModel;
import de.saxsys.mvvmfx.utils.commands.Action;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UpdateRequestPopup extends BdViewPopup<BdUpdateRequestView, BdUpdateRequestViewModel, Void> {
   private static final Logger LOGGER = LoggerFactory.getLogger(UpdateRequestPopup.class);
   private static final double ADDITIONAL_REQUIRED_SIZE_FOR_VIEW_IN_POPUP = 40.0;
   private static final PopupPriority popupPriority = PopupPriority.UPDATE_REQUEST;

   @Inject
   public UpdateRequestPopup(BdFluentViewLoader viewLoader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getView().setCloseAction(this.createCloseAction());
      this.getView().setResizeAction(this.createResizeAction());
      this.getViewModel().setClosePopupAction(this.createCloseAction());
   }

   private Action createResizeAction() {
      return new Action() {
         @Override
         protected void action() {
            UpdateRequestPopup.this.updateSize();
         }
      };
   }

   public void updateSize() {
      double width = this.getView().getCurrentWidth();
      double height = this.getView().getCurrentHeight();
      LOGGER.debug("Resize popup: width='{}', height='{}'", width, height);
      this.close(null);
      this.setPopupSize(width, height);
      this.show();
   }

   private void setPopupSize(double width, double height) {
      this.getPopup().setPrefHeight(height + 40.0);
      this.getPopup().setPrefWidth(width + 40.0);
   }

   private Action createCloseAction() {
      return new Action() {
         @Override
         protected void action() {
            UpdateRequestPopup.this.close(null);
         }
      };
   }

   public interface Provider {
      UpdateRequestPopup get();
   }
}
