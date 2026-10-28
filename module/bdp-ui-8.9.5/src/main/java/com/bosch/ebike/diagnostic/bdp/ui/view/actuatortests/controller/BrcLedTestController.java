package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.google.inject.Inject;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BrcLedTestController {
   private static final Logger LOGGER = LoggerFactory.getLogger(BrcLedTestController.class);
   private static final int CYCLE_TIME = 2000;
   private static final int RED = -16776961;
   private static final int GREEN = 16711935;
   private static final int BLUE = 65535;
   private static final int SILAS = -16776961;
   private int rgbaColor;
   private Timer timer;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private Bus bus;

   public void startTest(ActuatorTestViewModel viewModel) {
      this.bus
         .rpcSync(RemoteControl.INSTANCE.getDataPoints().getLedTestModeEnabled().getSetInBackground(), true)
         .handle(errorResult -> this.testCouldNotStart(errorResult, viewModel), returnType -> this.startLedFlashTimer());
   }

   private void testCouldNotStart(ErrorResult errorResult, ActuatorTestViewModel viewModel) {
      LOGGER.error("Test could not be started. {}", errorResult.toString());
      this.uiExecutor.execute(() -> {
         viewModel.onTest();
         viewModel.showGeneralWarningTestCouldNotStarted();
      });
   }

   private void startLedFlashTimer() {
      this.uiExecutor.execute(() -> {
         this.timer = new Timer();
         this.timer.schedule(new TimerTask() {
            @Override
            public void run() {
               BrcLedTestController.this.onColorTimer();
            }
         }, 0L, 2000L);
      });
   }

   public void stopTest() {
      if (this.timer != null) {
         this.timer.cancel();
         this.timer = null;
      }

      this.bus
         .rpcSync(RemoteControl.INSTANCE.getDataPoints().getLedTestModeEnabled().getSetInBackground(), false)
         .handleLeft(errorResult -> LOGGER.error("LEDTestModeEnabled could not be set to false. {}", errorResult.toString()));
   }

   private List<Integer> switchColor() {
      if (-16776961 == this.rgbaColor) {
         this.rgbaColor = 16711935;
      } else if (16711935 == this.rgbaColor) {
         this.rgbaColor = 65535;
      } else {
         this.rgbaColor = -16776961;
      }

      return List.of(this.rgbaColor, this.rgbaColor, this.rgbaColor, this.rgbaColor, this.rgbaColor, this.rgbaColor, this.rgbaColor, -16776961);
   }

   private void onColorTimer() {
      this.bus
         .rpcSync(RemoteControl.INSTANCE.getDataPoints().getLedColors().getSetInBackground(), this.switchColor())
         .handleLeft(errorResult -> LOGGER.error("Could not set the LED color {0}, because: {1}", this.rgbaColor, errorResult));
   }
}
