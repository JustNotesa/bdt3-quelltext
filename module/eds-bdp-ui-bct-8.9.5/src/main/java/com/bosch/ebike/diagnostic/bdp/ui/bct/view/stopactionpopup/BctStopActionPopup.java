package com.bosch.ebike.diagnostic.bdp.ui.bct.view.stopactionpopup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;

public class BctStopActionPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   public static final String BCT_STOP_ACTION_POPUP = "bctStopActionPopup";
   public static final String BCT_STOP_ACTION_POPUP_CONTINUE_ACTION = "bctStopActionPopupContinueAction";
   public static final String BCT_STOP_ACTION_POPUP_STOP_ACTION = "bctStopActionPopupStopAction";
   private static final PopupPriority popupPriority = PopupPriority.BCT_STOP_ACTION;
   private final BctOverviewTexts bctOverviewTexts;
   private final SharedProperties sharedProperties;
   private final BctAction bctAction;

   @Inject
   public BctStopActionPopup(
      @Assisted Consumer<Boolean> consumer,
      @Assisted BctAction bctAction,
      BdFluentViewLoader viewLoader,
      SharedProperties sharedProperties,
      BdPropertiesFactory propertiesFactory
   ) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.bctOverviewTexts = propertiesFactory.createTextProperties(BctOverviewTexts.class);
      this.sharedProperties = sharedProperties;
      this.bctAction = bctAction;
      this.getView().setId("bctStopActionPopup");
   }

   public void init() {
      BdSimplePopupViewModel viewModel = this.getViewModel();
      viewModel.idProperty().set("bctStopActionPopup");
      viewModel.closeActionProperty().set(() -> this.close(false));
      viewModel.titleTextProperty().bind(this.sharedProperties.getTextProperty().cancelProcess());
      if (BctAction.CAPACITY_TEST == this.bctAction) {
         viewModel.descriptionTextProperty().bind(this.bctOverviewTexts.bctMeasurementCancelWarning());
         viewModel.addSecondaryButton(this.bctOverviewTexts.bctMeasurementCancelTest(), () -> this.close(true), "bctStopActionPopupStopAction");
         viewModel.addPrimaryButton(this.bctOverviewTexts.bctMeasurementProceedTest(), () -> this.close(false), "bctStopActionPopupContinueAction");
      } else {
         viewModel.descriptionTextProperty().bind(this.bctOverviewTexts.bctDischargeCancelWarning());
         viewModel.addSecondaryButton(this.bctOverviewTexts.dischargeCancel(), () -> this.close(true), "bctStopActionPopupStopAction");
         viewModel.addPrimaryButton(this.bctOverviewTexts.bctDischargeContinueProcess(), () -> this.close(false), "bctStopActionPopupContinueAction");
      }

      viewModel.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
   }

   public interface Provider {
      BctStopActionPopup get(Consumer<Boolean> consumer, BctAction bctAction);
   }
}
