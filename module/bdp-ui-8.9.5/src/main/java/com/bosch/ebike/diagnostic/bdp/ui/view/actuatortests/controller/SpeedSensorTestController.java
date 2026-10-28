package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller;

import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestViewModel;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.assistedinject.Assisted;
import com.vdurmont.semver4j.Semver;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SpeedSensorTestController extends AbstractComponentTestController {
   public static final Semver BDU_FIRST_MY23_VERSION_WITH_EXTENDED_BIKE_SPEED = new Semver("4.6.0");
   private static final Logger LOGGER = LoggerFactory.getLogger(SpeedSensorTestController.class);
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private TaskFactory taskFactory;
   @Inject
   private UiParticipantMixin participantMixin;
   @Inject
   private KmhMphUnitSystemWrapper kmhMphUnitSystemWrapper;
   @Inject
   private Settings settings;
   private final SpeedSourceConfigurationEnum speedSourceConfiguration;
   private final BooleanProperty testSuccessful = new SimpleBooleanProperty(false);
   private final AtomicBoolean userOrTimeoutClosedSpeedPopup = new AtomicBoolean(false);
   private volatile BdPopupControl<Void> popup;
   private Task<Void> taskAutoClosePopup;
   private double thresholdSpeedTestSuccessfull;
   private double thresholdShowPopup;
   private double thresholdHidePopup;
   private long timeoutAutoClosePopupAfterSuccess;
   private StringProperty speedText = new SimpleStringProperty();
   private volatile boolean popupIsShown = false;

   @Inject
   public SpeedSensorTestController(@Assisted SpeedSourceConfigurationEnum speedSourceConfiguration) {
      this.speedSourceConfiguration = speedSourceConfiguration;
   }

   @Override
   public void startTest(ActuatorTestViewModel viewModel) {
      this.getValuesFromSettings();
      this.initPopup();
      this.taskAutoClosePopup = null;
      this.testSuccessful.set(false);
      this.userOrTimeoutClosedSpeedPopup.set(false);
      this.subscribeToSpeedDatapoint();
   }

   private void subscribeToSpeedDatapoint() {
      Semver swVersion = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getSoftwareVersion());
      OemSpeedSourceConfiguration oemSpeedSourceConfiguration = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOemSpeedSourceConfiguration());
      if (!swVersion.isLowerThan(BDU_FIRST_MY23_VERSION_WITH_EXTENDED_BIKE_SPEED) && oemSpeedSourceConfiguration != null) {
         boolean isPrimarySource = this.speedSourceConfiguration.equals(oemSpeedSourceConfiguration.getOemSpeedSource());
         this.participantMixin.subscribeToDataPointAndReadFromUi(DriveUnit.INSTANCE.getDataPoints().getExtendedBikeSpeed(), value -> {
            if (isPrimarySource) {
               this.handleSpeed(value.getFirst());
            } else {
               this.handleSpeed(value.getSecond());
            }
         });
      } else {
         this.participantMixin.subscribeToDataPointAndReadFromUi(DriveUnit.INSTANCE.getDataPoints().getDisplayedBikeSpeed(), this::handleSpeed);
      }
   }

   @Override
   public void stopTest() {
      LOGGER.debug("Stop speed sensor test startet");
      this.unsubscribeDataPoints();
      this.hidePopup(SpeedSensorTestController.CloseSpeedPopupReason.TEST_STOP);
      this.popup = null;
      LOGGER.info("Stopped speed sensor test");
   }

   private void getValuesFromSettings() {
      this.thresholdSpeedTestSuccessfull = this.settings.get(Setting.ActuatortestSpeedSensorSuccessThresholdInKmh);
      this.thresholdShowPopup = this.settings.get(Setting.ActuatortestSpeedSensorShowPopupThresholdInKmh);
      this.thresholdHidePopup = this.settings.get(Setting.ActuatortestSpeedSensorHidePopupThresholdInKmh);
      this.timeoutAutoClosePopupAfterSuccess = this.settings.get(Setting.ActuatortestSpeedSensorAutoClosePopupOnSuccessAfterMs);
      LOGGER.info(
         String.format(
            "used settings for speed sensor test: %n\t sucess: %.1f %n\t show: %.1f %n\t hide: %.1f %n\t timeout %d",
            this.thresholdSpeedTestSuccessfull,
            this.thresholdShowPopup,
            this.thresholdHidePopup,
            this.timeoutAutoClosePopupAfterSuccess
         )
      );
   }

   private void initPopup() {
      this.popup = this.popupProvider
         .getSpeedIndicatorPopup(actionEvent -> this.hidePopup(SpeedSensorTestController.CloseSpeedPopupReason.USER), this.speedText, this.testSuccessful);
   }

   private void unsubscribeDataPoints() {
      this.participantMixin.getAllOpenSubscriptions().forEach(this.participantMixin::unsubscribeAll);
   }

   private void handleSpeed(Double speed) {
      if (speed != null) {
         LOGGER.debug("displayed speed: {}", speed);
         this.handleResetUserTimerClosedPopup(speed);
         this.handleShowAndUpdatePopup(speed);
         this.handleHidePopup(speed);
         this.manageTestSuccessful(speed);
      }
   }

   private void handleResetUserTimerClosedPopup(double speed) {
      if (speed <= this.thresholdHidePopup) {
         this.userOrTimeoutClosedSpeedPopup.set(false);
      }
   }

   private synchronized void handleShowAndUpdatePopup(double speed) {
      this.speedText.set(this.kmhMphUnitSystemWrapper.toUserWithoutUnitString(speed));
      if (this.shouldPopupBeVisible(speed) && !this.popupIsShown) {
         this.popup.show();
         this.popupIsShown = true;
      }
   }

   private boolean shouldPopupBeVisible(double actualSpeed) {
      return !this.userOrTimeoutClosedSpeedPopup.get() && actualSpeed >= this.thresholdShowPopup;
   }

   private void manageTestSuccessful(double speed) {
      if (speed >= this.thresholdSpeedTestSuccessfull && this.popupIsShown) {
         this.testSuccessful.setValue(true);
         this.handleTimerToAutoclosePopup();
      }
   }

   private void handleTimerToAutoclosePopup() {
      if (this.popupIsShown && (Objects.isNull(this.taskAutoClosePopup) || this.taskAutoClosePopup.isDone() || this.taskAutoClosePopup.isCancelled())) {
         this.taskAutoClosePopup = this.taskFactory
            .create(() -> {})
            .onSuccessUI(aVoid -> this.hidePopup(SpeedSensorTestController.CloseSpeedPopupReason.TIMEOUT_AFTER_SUCCESS_TEST))
            .executeWithDelay(this.timeoutAutoClosePopupAfterSuccess);
         LOGGER.debug("create task to close popup after timeout");
      }
   }

   private synchronized void hidePopup(SpeedSensorTestController.CloseSpeedPopupReason closeSpeedPopupReason) {
      if (this.popupIsShown) {
         LOGGER.debug("hide speed popup reason: {}", closeSpeedPopupReason.name());
         this.userOrTimeoutClosedSpeedPopup
            .set(
               SpeedSensorTestController.CloseSpeedPopupReason.USER.equals(closeSpeedPopupReason)
                  || SpeedSensorTestController.CloseSpeedPopupReason.TIMEOUT_AFTER_SUCCESS_TEST.equals(closeSpeedPopupReason)
            );
         this.popup.close(null);
         this.popupIsShown = false;
      }

      if (Objects.nonNull(this.taskAutoClosePopup)) {
         this.taskAutoClosePopup.cancel();
         this.taskAutoClosePopup = null;
         LOGGER.debug("cancel task to close popup after timeout");
      }
   }

   private void handleHidePopup(double speed) {
      if (speed <= this.thresholdHidePopup) {
         this.hidePopup(SpeedSensorTestController.CloseSpeedPopupReason.FALLING_BELOW_MIN_SPEED);
      }
   }

   public BooleanProperty testSuccessful() {
      return this.testSuccessful;
   }

   String getSpeedText() {
      return this.speedText.get();
   }

   private enum CloseSpeedPopupReason {
      USER,
      TIMEOUT_AFTER_SUCCESS_TEST,
      TEST_STOP,
      FALLING_BELOW_MIN_SPEED;
   }
}
