package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorBasicTableRow;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Button;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonKeyCode;
import com.google.inject.Inject;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import javafx.beans.property.ObjectProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ButtonTestController {
   private static final Logger LOGGER = LoggerFactory.getLogger(ButtonTestController.class);
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private UiParticipantMixin uiParticipantMixin;
   @Inject
   private ButtonTestModel buttonTestModel;
   private BdPopupControl<Void> buttonIconPopup;
   private ObjectProperty<ActuatorBasicTableRow.TestResult> plus;
   private ObjectProperty<ActuatorBasicTableRow.TestResult> minus;
   private ObjectProperty<ActuatorBasicTableRow.TestResult> left;
   private ObjectProperty<ActuatorBasicTableRow.TestResult> right;
   private ObjectProperty<ActuatorBasicTableRow.TestResult> center;
   private ObjectProperty<ActuatorBasicTableRow.TestResult> start;
   private ObjectProperty<ActuatorBasicTableRow.TestResult> mode;
   private Method<Boolean, CompletableFuture<Either<ErrorResult, Boolean>>> setButtonEnabledMode;
   private BikeDataPoint<Boolean> buttonPressedDataPoint;
   private boolean deactivateTestValue = false;
   private ReadableChangeListenerHandle<Button> debouncedButtonPressedListenerHandle;

   public void startBrcTest(
      @NotNull ActuatorTestViewModel viewModel,
      @Nullable ObjectProperty<ActuatorBasicTableRow.TestResult> plus,
      @Nullable ObjectProperty<ActuatorBasicTableRow.TestResult> minus,
      @Nullable ObjectProperty<ActuatorBasicTableRow.TestResult> left,
      @Nullable ObjectProperty<ActuatorBasicTableRow.TestResult> right,
      @Nullable ObjectProperty<ActuatorBasicTableRow.TestResult> center,
      @Nullable ObjectProperty<ActuatorBasicTableRow.TestResult> start,
      @Nullable ObjectProperty<ActuatorBasicTableRow.TestResult> mode,
      @NotNull DeviceIdentifier deviceId,
      boolean isBle
   ) {
      this.setButtonEnabledMode = RemoteControl.INSTANCE.getDataPoints().getButtonEventsEnabled().getSetInBackground();
      this.deactivateTestValue = true;
      this.plus = plus;
      this.minus = minus;
      this.left = left;
      this.right = right;
      this.center = center;
      this.start = start;
      this.mode = mode;
      this.uiParticipantMixin
         .getBus()
         .rpcSync(this.setButtonEnabledMode, false)
         .handle(errorResult -> this.buttonTestEnabledSetFailed(viewModel, errorResult), eitherFuture -> this.startBrcButtonPolling(deviceId, isBle));
   }

   public void startBbpTest(@NotNull ActuatorTestViewModel viewModel, ObjectProperty<ActuatorBasicTableRow.TestResult> power, Battery battery) {
      Button powerButton = new Button(ButtonDevice.REMOTE_CONTROL, ButtonKeyCode.POWER);
      this.setButtonEnabledMode = battery.getDataPoints().getEnableButtonTestMode().getSetInBackground();
      this.deactivateTestValue = false;
      this.start = power;
      this.uiParticipantMixin
         .getBus()
         .rpcSync(this.setButtonEnabledMode, true)
         .handle(
            errorResult -> this.buttonTestEnabledSetFailed(viewModel, errorResult),
            eitherFuture -> {
               this.buttonPressedDataPoint = battery.getDataPoints().getButtonPressed();
               this.uiParticipantMixin
                  .subscribeToDataPointAndReadFromUi(
                     this.buttonPressedDataPoint, isButtonPressed -> this.handlePressedButton(Boolean.TRUE.equals(isButtonPressed) ? powerButton : null)
                  );
            }
         );
   }

   public void stopTest() {
      this.stopBrcButtonPolling();
      this.plus = null;
      this.minus = null;
      this.left = null;
      this.right = null;
      this.center = null;
      this.start = null;
      if (Objects.nonNull(this.setButtonEnabledMode)) {
         this.uiParticipantMixin
            .getBus()
            .rpcSync(this.setButtonEnabledMode, this.deactivateTestValue)
            .handleLeft(errorResult -> LOGGER.error("ButtonEventsEnabled could not be set to false. {}", errorResult.toString()));
         this.setButtonEnabledMode = null;
         if (Objects.nonNull(this.buttonPressedDataPoint)) {
            this.uiParticipantMixin.unsubscribeAllFromDataPoint(this.buttonPressedDataPoint);
            this.buttonPressedDataPoint = null;
         }
      }

      this.closeAndClearPopup();
   }

   void handlePressedButton(Button button) {
      this.closeAndClearPopup();
      if (null != button) {
         BdIcon icon = this.createPopUpIcon(button.getKeyCode());
         this.buttonIconPopup = this.popupProvider.getSimpleIconDialogPopup(Objects.requireNonNull(icon, "Icon must not be null"));
         this.buttonIconPopup.show();
      }
   }

   private void startBrcButtonPolling(@NotNull DeviceIdentifier deviceId, boolean isBle) {
      this.debouncedButtonPressedListenerHandle = ListenerHandle.createReadableFor(this.buttonTestModel.getPressedButtonProperty(), this::handlePressedButton)
         .readAndSubscribe();
      this.buttonTestModel.startPolling(deviceId, isBle);
   }

   private void stopBrcButtonPolling() {
      this.buttonTestModel.stopPolling();
      if (this.debouncedButtonPressedListenerHandle != null) {
         this.debouncedButtonPressedListenerHandle.unsubscribe();
         this.debouncedButtonPressedListenerHandle = null;
      }
   }

   private void closeAndClearPopup() {
      if (this.buttonIconPopup != null) {
         this.buttonIconPopup.close(null);
         this.buttonIconPopup = null;
      }
   }

   private void buttonTestEnabledSetFailed(@NotNull ActuatorTestViewModel viewModel, ErrorResult errorResult) {
      LOGGER.error("Test could not be started. {}", errorResult.toString());
      this.uiParticipantMixin.getUiExecutor().execute(() -> {
         this.setButtonEnabledMode = null;
         viewModel.onTest();
         viewModel.showGeneralWarningTestCouldNotStarted();
      });
   }

   private BdIcon createPopUpIcon(ButtonKeyCode keyCode) {
      return switch (keyCode) {
         case LEFT -> {
            this.setTestResultValue(this.left, ActuatorBasicTableRow.TestResult.OK);
            yield BdIcon.BACK_LEFT;
         }
         case RIGHT -> {
            this.setTestResultValue(this.right, ActuatorBasicTableRow.TestResult.OK);
            yield BdIcon.FORWARD_RIGHT;
         }
         case PLUS -> {
            this.setTestResultValue(this.plus, ActuatorBasicTableRow.TestResult.OK);
            yield BdIcon.PLUS;
         }
         case MINUS -> {
            this.setTestResultValue(this.minus, ActuatorBasicTableRow.TestResult.OK);
            yield BdIcon.LESS_MINIMIZE;
         }
         case POWER -> {
            this.setTestResultValue(this.start, ActuatorBasicTableRow.TestResult.OK);
            yield BdIcon.STANDBY;
         }
         case ENTER -> {
            this.setTestResultValue(this.center, ActuatorBasicTableRow.TestResult.OK);
            yield BdIcon.STOP;
         }
         case MODE -> {
            this.setTestResultValue(this.mode, ActuatorBasicTableRow.TestResult.OK);
            yield BdIcon.PLUS_MINUS;
         }
         default -> null;
      };
   }

   private void setTestResultValue(ObjectProperty<ActuatorBasicTableRow.TestResult> testResultProperty, ActuatorBasicTableRow.TestResult value) {
      this.uiParticipantMixin.getUiExecutor().execute(() -> Objects.requireNonNull(testResultProperty).set(value));
   }

   ReadableChangeListenerHandle<Button> getDebouncedButtonPressedListenerHandle() {
      return this.debouncedButtonPressedListenerHandle;
   }
}
