package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.google.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BbpLedTestController {
   private static final Logger LOGGER = LoggerFactory.getLogger(BbpLedTestController.class);
   @Inject
   private Bus bus;
   @Inject
   private UIExecutor uiExecutor;

   public void startTest(ActuatorTestViewModel viewModel, Battery battery) {
      this.bus
         .rpcSync(battery.getDataPoints().getEnableLedTestMode().getSetInBackground(), true)
         .handle(
            errorResult -> this.handleStartTestFailed(errorResult, viewModel),
            eitherFuture -> this.bus
               .rpcSync(battery.getDataPoints().getLedTestPatternOn().getSetInBackground(), true)
               .handleLeft(errorResult -> this.handleStartTestFailed(errorResult, viewModel))
         );
   }

   private void handleStartTestFailed(ErrorResult errorResult, ActuatorTestViewModel viewModel) {
      LOGGER.error("Test could not be started. {}", errorResult.toString());
      this.uiExecutor.execute(() -> {
         viewModel.onTest();
         viewModel.showGeneralWarningTestCouldNotStarted();
      });
   }

   public void stopTest(Battery battery) {
      this.bus
         .rpcSync(battery.getDataPoints().getLedTestPatternOn().getSetInBackground(), false)
         .handleLeft(errorResult -> LOGGER.error("Could not reset ledTestPatternOn. {}", errorResult.toString()));
      this.bus
         .rpcSync(battery.getDataPoints().getEnableLedTestMode().getSetInBackground(), false)
         .handleLeft(errorResult -> LOGGER.error("Could not reset enableLedTestMode. {}", errorResult.toString()));
   }
}
