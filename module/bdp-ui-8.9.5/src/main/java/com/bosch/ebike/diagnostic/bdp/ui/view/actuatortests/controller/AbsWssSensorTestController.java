package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller;

import com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.abswss.ActuatorWssSensorTableRow;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.inject.Inject;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AbsWssSensorTestController {
   private static final Logger LOGGER = LoggerFactory.getLogger(AbsWssSensorTestController.class);
   @Inject
   Bus bus;
   @Inject
   UiParticipantMixin mixin;
   @Inject
   private TaskFactory taskFactory;
   private Task<Void> startRead = null;

   public void startTest(ActuatorWssSensorTableRow frontRow, ActuatorWssSensorTableRow rearRow) {
      this.cancelStartReadTasks();
      frontRow.internalTestResultProperty().set(ActuatorWssSensorTableRow.InternalTestResult.INITIAL);
      rearRow.internalTestResultProperty().set(ActuatorWssSensorTableRow.InternalTestResult.INITIAL);
      this.bus
         .rpcAsyncNative(AntiLockBrakeSystem.INSTANCE.getMethods().getResetWheelSpeedSensorAssemblyTestResult().getInBackgroundNativeAsync(), Unit.INSTANCE)
         .thenCompose(
            r1 -> r1.andThenAsync(
               u1 -> this.bus
                  .rpcAsyncNative(
                     AntiLockBrakeSystem.INSTANCE.getMethods().getTriggerFrontWheelSpeedSensorAssemblyTest().getInBackgroundNativeAsync(), Unit.INSTANCE
                  )
                  .thenCompose(
                     r -> r.andThenAsync(
                        u -> this.bus
                           .rpcAsyncNative(
                              AntiLockBrakeSystem.INSTANCE.getMethods().getTriggerRearWheelSpeedSensorAssemblyTest().getInBackgroundNativeAsync(), u
                           )
                     )
                  )
            )
         )
         .whenComplete((r, t) -> r.handle(e -> {
            EitherUtils.log(LOGGER, e);
            frontRow.internalTestResultProperty().set(ActuatorWssSensorTableRow.InternalTestResult.ERROR);
            rearRow.internalTestResultProperty().set(ActuatorWssSensorTableRow.InternalTestResult.ERROR);
         }, u -> this.startRead = this.taskFactory.create(() -> {}).onSuccessUI(unused -> this.startReadAndSubscribe(frontRow, rearRow)).executeWithDelay(500L)));
   }

   private void cancelStartReadTasks() {
      if (this.startRead != null && !this.startRead.isDone() && !this.startRead.isCancelled()) {
         this.startRead.cancel();
      }
   }

   private void startReadAndSubscribe(ActuatorWssSensorTableRow frontRow, ActuatorWssSensorTableRow rearRow) {
      this.mixin.getBus().rpcSync(AntiLockBrakeSystem.INSTANCE.getDataPoints().getFrontWheelSpeedSensorAssemblyTest().getForceUpdate(), true);
      this.mixin
         .subscribeToDataPointAndReadFromUi(
            AntiLockBrakeSystem.INSTANCE.getDataPoints().getFrontWheelSpeedSensorAssemblyTest(), result -> this.onResultChanged(result, frontRow)
         );
      this.mixin.getBus().rpcSync(AntiLockBrakeSystem.INSTANCE.getDataPoints().getRearWheelSpeedSensorAssemblyTest().getForceUpdate(), true);
      this.mixin
         .subscribeToDataPointAndReadFromUi(
            AntiLockBrakeSystem.INSTANCE.getDataPoints().getRearWheelSpeedSensorAssemblyTest(), result -> this.onResultChanged(result, rearRow)
         );
   }

   private void onResultChanged(TestResultEnum result, ActuatorWssSensorTableRow row) {
      if (result == null) {
         row.internalTestResultProperty().set(ActuatorWssSensorTableRow.InternalTestResult.ERROR);
      } else {
         switch (result) {
            case INCOMPLETE:
               row.internalTestResultProperty().set(ActuatorWssSensorTableRow.InternalTestResult.INCOMPLETE);
               break;
            case UNRECOGNIZED:
            case FAILED:
               row.internalTestResultProperty().set(ActuatorWssSensorTableRow.InternalTestResult.ERROR);
               break;
            case PASSED:
               row.internalTestResultProperty().set(ActuatorWssSensorTableRow.InternalTestResult.OK);
               break;
            case PENDING:
               row.internalTestResultProperty().set(ActuatorWssSensorTableRow.InternalTestResult.PENDING);
               break;
            default:
               LOGGER.error("unexpected value {}", result);
         }
      }
   }

   public void stopTest(ActuatorWssSensorTableRow frontRow, ActuatorWssSensorTableRow rearRow) {
      if (frontRow.internalTestResultProperty().get() == ActuatorWssSensorTableRow.InternalTestResult.PENDING) {
         frontRow.internalTestResultProperty().set(ActuatorWssSensorTableRow.InternalTestResult.INITIAL);
      }

      if (rearRow.internalTestResultProperty().get() == ActuatorWssSensorTableRow.InternalTestResult.PENDING) {
         rearRow.internalTestResultProperty().set(ActuatorWssSensorTableRow.InternalTestResult.INITIAL);
      }

      this.cancelStartReadTasks();
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
   }
}
