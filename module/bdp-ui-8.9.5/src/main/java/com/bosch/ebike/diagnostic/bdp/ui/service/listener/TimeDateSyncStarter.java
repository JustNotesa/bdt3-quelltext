package com.bosch.ebike.diagnostic.bdp.ui.service.listener;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Methods.ReadCloudDateTime;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.TimeDateContainer.Methods.GetDateTimeContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate.TimeDateAddress.BrcClockState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate.TimeDateAddress.DataPoints.BrcTimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.TimeDateContainerInfo;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.timesync.TimeSyncPhase;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.file.Resource.Direct;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistry.Methods.RegisterResource;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashUploadArgs.ConfigurationContainers;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Unit;
import org.apache.commons.codec.digest.DigestUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class TimeDateSyncStarter implements Initializable {
   private static final Logger LOGGER = LoggerFactory.getLogger(TimeDateSyncStarter.class);
   private final BdPopupProvider popupProvider;
   private final ParticipantMixin participantMixin;
   private final UIExecutor uiExecutor;
   private final Settings settings;
   private final Bes3BusBikeInformationService bes3Bike;
   private final BikeFlashService bikeFlashService;
   private BdPopupControl<Boolean> timeSyncPopup;
   private volatile boolean timeSyncCheckStarted = false;
   private volatile boolean timeSyncCheckOngoing = false;
   private final ObjectProperty<TimeSyncPhase> phase = new SimpleObjectProperty<>();

   @Inject
   public TimeDateSyncStarter(
      ParticipantMixin participantMixin,
      BdPopupProvider popupProvider,
      UIExecutor uiExecutor,
      Settings settings,
      Bes3BusBikeInformationService bes3Bike,
      BikeFlashService bikeFlashService
   ) {
      this.popupProvider = popupProvider;
      this.participantMixin = participantMixin;
      this.uiExecutor = uiExecutor;
      this.settings = settings;
      this.bes3Bike = bes3Bike;
      this.bikeFlashService = bikeFlashService;
   }

   @Override
   public void init() {
      this.participantMixin.subscribeToDataPointAndRead(BrcTimeState.INSTANCE, this::onBrcClockStatusChange);
      this.participantMixin.subscribeToDataPointAndRead(IsLoggedIn.INSTANCE, this::loginChanged);
   }

   @Override
   public void shutdown() {
   }

   private void onBrcClockStatusChange(BrcClockState state) {
      Boolean isBrcConnected = this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getComponentConnectedAndFullyReadOut());
      boolean isLoggedIn = Boolean.TRUE.equals(this.getBus().read(IsLoggedIn.INSTANCE));
      if (!this.timeSyncCheckStarted && isLoggedIn && Boolean.TRUE.equals(isBrcConnected) && BrcClockState.BRC_AT_LEAST_7_DAYS_IN_FUTURE.equals(state)) {
         this.timeSyncCheckStarted = true;
         this.showPopup();
      } else if (!this.timeSyncCheckOngoing && this.timeSyncPopup != null) {
         this.timeSyncPopup.close(false);
         this.timeSyncCheckStarted = false;
      } else {
         this.timeSyncCheckStarted = false;
      }
   }

   private void loginChanged(Boolean isLoggedIn) {
      BrcClockState state = this.getBus().read(BrcTimeState.INSTANCE);
      this.onBrcClockStatusChange(state);
   }

   protected void showPopup() {
      LOGGER.info("Must call popup for cloud interaction to set correct time");
      this.timeSyncPopup = this.popupProvider.getTimeSynchronization(unused -> this.handleTimeSyncPopupResult(), this.phase);
      this.timeSyncPopup.show();
      this.phase.addListener((observable, oldValue, newValue) -> this.handlePopupResult(newValue));
   }

   protected void handlePopupResult(TimeSyncPhase newPhase) {
      if (newPhase == TimeSyncPhase.ONGOING && !this.timeSyncCheckOngoing) {
         this.participantMixin.unsubscribeAllFromDataPoint(BrcTimeState.INSTANCE);
         this.timeSyncCheckOngoing = true;
         this.getBus()
            .rpcAsync(
               ReadCloudDateTime.INSTANCE,
               Unit.INSTANCE,
               (Consumer<Either<ErrorResult, OffsetDateTime>>)result -> result.observeLeft(EitherUtils.log(LOGGER, "Could not get dateTime container"))
                  .andThen(
                     systemTime -> {
                        Long lastStoredTimeResetNonce = this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getLastStoredTimeResetNonce());
                        if (lastStoredTimeResetNonce == null) {
                           String msg = "Error reading last stored time reset nonce";
                           LOGGER.error(msg);
                           return Either.left(new ErrorMessage(msg));
                        } else {
                           TimeDateContainerInfo timeDateContainerInfo = new TimeDateContainerInfo(
                              lastStoredTimeResetNonce,
                              this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getProductCode()),
                              this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getSerialNumber()),
                              this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getPartNumber()),
                              this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getSoftwareVersion()),
                              this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getHardwareSoftwareVersion()),
                              systemTime
                           );
                           return this.getBus().rpcSync(GetDateTimeContainer.INSTANCE, timeDateContainerInfo);
                        }
                     }
                  )
                  .andThen(this::handleContainerRequest)
                  .handle(this::handleError, this::handleDownloadResult)
            );
      } else {
         LOGGER.debug("Nothing to do in phase {}", newPhase);
      }
   }

   private Bus getBus() {
      return this.participantMixin.getBus();
   }

   protected Either<ErrorResult, SubscribableProgress> handleContainerRequest(byte[] containerBytes) {
      String resourceName = DigestUtils.sha256Hex(containerBytes).substring(0, 32) + ".ccf";
      Direct resource = new Direct(resourceName, containerBytes);
      return this.getBus()
         .rpcSync(RegisterResource.INSTANCE, resource)
         .andThen(
            r -> this.bes3Bike
               .getMessageBusComponentsConnected()
               .andThen(
                  components -> this.bikeFlashService
                     .uploadConfigurationContainers(
                        new ConfigurationContainers(new HashSet<>(components), Set.of(r), this.settings.get(Setting.IbdFlashSuccessBikeShutdownWaitMs))
                     )
                     .mapRight(Bes3BikeUpdate::getProgress)
               )
         );
   }

   private void handleError(ErrorResult error) {
      EitherUtils.log(LOGGER, error);
      this.uiExecutor.execute(() -> {
         if (this.timeSyncPopup != null) {
            this.phase.set(TimeSyncPhase.FAILED);
         }
      });
   }

   protected void handleDownloadResult(SubscribableProgress progress) {
      progress.subscribeAndReadCompleted(completed -> {
         if (Boolean.TRUE.equals(completed)) {
            this.bikeFlashService.clearProgress().handleLeft(EitherUtils.log(LOGGER, "Error clearing progress"));
            this.uiExecutor.execute(() -> {
               if (this.timeSyncPopup != null) {
                  this.phase.set(TimeSyncPhase.COMPLETE);
               }

               this.getBus().write(BrcTimeState.INSTANCE, BrcClockState.OK);
               this.participantMixin.subscribeToDataPointAndRead(BrcTimeState.INSTANCE, this::onBrcClockStatusChange);
            });
         }
      });
      progress.subscribeAndReadAborted(e -> {
         if (e != null) {
            EitherUtils.log(LOGGER, e, "Error installing date time container");
            this.bikeFlashService.clearProgress().handleLeft(EitherUtils.log(LOGGER, "Error clearing progress"));
            this.uiExecutor.execute(() -> {
               if (this.timeSyncPopup != null) {
                  this.phase.set(TimeSyncPhase.FAILED);
               }

               this.participantMixin.subscribeToDataPointAndRead(BrcTimeState.INSTANCE, this::onBrcClockStatusChange);
            });
         }
      });
   }

   protected void handleTimeSyncPopupResult() {
      this.timeSyncCheckOngoing = false;
   }

   protected boolean timeSyncCheckStarted() {
      return this.timeSyncCheckStarted;
   }
}
