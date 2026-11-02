package com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.bes3;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.AssistModeTransferDetails;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.UpdatePlanFactoryBes3;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.FlashInProgressBikeUpdateTransferDetails;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.IbdBikeUpdateTransferDetails;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.OemBikeUpdateTransferDetails;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.TransferDetails;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Bes3BikeTransferPopup extends BdViewPopup<Bes3BikeTransferView, Bes3BikeTransferViewModel, Void> {
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes3BikeTransferPopup.class);
   private static final PopupPriority popupPriority = PopupPriority.BIKE_TRANSFER;
   private final BikeFlashService bikeFlashService;

   @Inject
   public Bes3BikeTransferPopup(
      @Assisted Bes3BikeUpdate update, BdFluentViewLoader loader, UpdatePlanFactoryBes3 updatePlanFactory, BikeFlashService bikeFlashService
   ) {
      super(discard -> {}, popupPriority.getContext(), popupPriority.getPriority(), loader);
      this.bikeFlashService = bikeFlashService;
      SubscribableProgress progress = update.getProgress();
      TransferDetails transferDetails = update.getDetails();
      this.getViewModel().setSubscribableProgress(progress);

      java.util.Objects.requireNonNull(transferDetails);
      UpdatePlan $plan;
      if (transferDetails instanceof OemBikeUpdateTransferDetails oemTransferDetails) {
         this.getViewModel().composeProductionTransferDetails(oemTransferDetails.getProductionData());
         $plan = oemTransferDetails.getUpdatePlan();
      } else if (transferDetails instanceof IbdBikeUpdateTransferDetails ibdTransferDetails) {
         $plan = ibdTransferDetails.getUpdatePlan();
      } else if (transferDetails instanceof AssistModeTransferDetails assistModeTransferDetails) {
         this.getViewModel().composeTransferAssistModeDetails(assistModeTransferDetails);
         $plan = assistModeTransferDetails.getUpdatePlan();
      } else {
         LOGGER.error("unknown control path used! {}", transferDetails, new Exception());
         $plan = this.emptyUpdatePlan(updatePlanFactory);
      }
      this.getViewModel().setUpdatePlanAndInstallationMethod($plan, update.getInstallationMethod());
      this.getViewModel().setDetectedFlashInProgress(transferDetails instanceof FlashInProgressBikeUpdateTransferDetails);
      this.getPopup().setInitialFocusedNode(this.getView().getCloseButton());
   }

   private UpdatePlan emptyUpdatePlan(UpdatePlanFactoryBes3 updatePlanFactory) {
      return updatePlanFactory.constructIbdBes3(Set.of(), Set.of(), Set.of(), Set.of());
   }

   @Override
   protected void bindActions() {
      this.getViewModel().onCloseHandlerProperty().set(() -> {
         this.bikeFlashService.clearProgress().handleLeft(EitherUtils.log(LOGGER));
         this.close(null);
      });
   }

   public interface Provider {
      Bes3BikeTransferPopup get(Bes3BikeUpdate update);
   }
}
