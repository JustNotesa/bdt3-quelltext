package com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.resolveidconflict;

import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.CompleteConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController.ForceFlashMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.id.BikeId.Methods.CreateBrcContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarProperty;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarBase.State;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.ResolveIdConflictPopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.ResolveIdConflictText;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashUploadArgs.ConfigurationContainers;
import com.bosch.ebike.diagnostic.service.bes3.bikesession.BikeSessionService;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.utils.commands.Command;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ResolveIdConflictViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ResolveIdConflictViewModel.class);
   public static final double PERCENTAGE_OBC_DOWNLOAD = 0.1;
   private final BdProgressBarProperty progressBarProperty = new BdProgressBarProperty();
   private final BdCalloutProperty warningDisconnectionProperty = new BdCalloutProperty();
   private final BdCalloutProperty warningDeactivatedServiceBooks = new BdCalloutProperty();
   private final BdCalloutProperty infoCompletion = new BdCalloutProperty();
   private final BdCalloutProperty errorFailure = new BdCalloutProperty();
   private final BdCalloutProperty infoIdChangeAndServiceBookTransfer = new BdCalloutProperty();
   private final BdCalloutProperty infoIdChangeAndServiceBookDeactivation = new BdCalloutProperty();
   private final BooleanProperty serviceBookWillBeTransferred = new SimpleBooleanProperty(false);
   private final BooleanProperty serviceBookWillBeDeactivated = new SimpleBooleanProperty(false);
   private final UiThreadDispatcher<Double> progressBarProgressUpdater;
   private final UiThreadDispatcher<State> stateUpdater;
   private final ResolveIdConflictText textProperties;
   private Resource container;
   @Inject
   protected BikeSessionService bikeSessionService;
   @Inject
   protected UiParticipantMixin uiParticipantMixin;
   @Inject
   private Settings settings;
   @Inject
   private Bes3BusBikeInformationService bes3Bike;
   @Inject
   private BikeFlashService bikeFlashService;
   private Command closeAction;

   @Inject
   public ResolveIdConflictViewModel(BdPropertiesFactory propertiesFactory, UIExecutor uiExecutor) {
      this.textProperties = propertiesFactory.createTextProperties(ResolveIdConflictText.class);
      this.stateUpdater = new UiThreadDispatcher<>(uiExecutor, this.progressBarProperty.stateProperty()::set);
      this.progressBarProgressUpdater = new UiThreadDispatcher<>(uiExecutor, percent -> this.progressBarProperty.percentProperty().set((int)(percent * 100.0)));
      this.configureCallouts();
   }

   private void configureCallouts() {
      this.infoIdChangeAndServiceBookTransfer.labelTextProperty().bind(this.textProperties.infoIdChangeAndServiceBookTransfer());
      this.infoIdChangeAndServiceBookTransfer.typeProperty().set(CalloutType.INFO);
      this.infoIdChangeAndServiceBookTransfer.managedProperty().bind(this.infoIdChangeAndServiceBookTransfer.visibleProperty());
      this.infoIdChangeAndServiceBookTransfer.visibleProperty().bind(this.serviceBookWillBeTransferred.and(this.isDone().not()));
      this.infoIdChangeAndServiceBookDeactivation.labelTextProperty().bind(this.textProperties.infoIdChangeAndServiceBookDeactivation());
      this.infoIdChangeAndServiceBookDeactivation.typeProperty().set(CalloutType.INFO);
      this.infoIdChangeAndServiceBookDeactivation.managedProperty().bind(this.infoIdChangeAndServiceBookDeactivation.visibleProperty());
      this.infoIdChangeAndServiceBookDeactivation.visibleProperty().bind(this.serviceBookWillBeDeactivated.and(this.isDone().not()));
      this.warningDisconnectionProperty.labelTextProperty().bind(this.textProperties.warningDisconnectingBike());
      this.warningDisconnectionProperty.typeProperty().set(CalloutType.WARNING);
      this.warningDisconnectionProperty.managedProperty().bind(this.warningDisconnectionProperty.visibleProperty());
      this.warningDisconnectionProperty.visibleProperty().bind(this.isDone().not());
      this.warningDeactivatedServiceBooks.labelTextProperty().bind(this.textProperties.warningDeactivatedServiceBooks());
      this.warningDeactivatedServiceBooks.typeProperty().set(CalloutType.WARNING);
      this.warningDeactivatedServiceBooks.managedProperty().bind(this.warningDeactivatedServiceBooks.visibleProperty());
      this.warningDeactivatedServiceBooks.visibleProperty().bind(this.serviceBookWillBeDeactivated.and(this.isDone().not()));
      this.infoCompletion.labelTextProperty().bind(this.textProperties.idConflictSuccessHeaderText());
      this.infoCompletion.typeProperty().set(CalloutType.SUCCESS);
      this.infoCompletion.managedProperty().bind(this.infoCompletion.visibleProperty());
      this.infoCompletion.visibleProperty().bind(this.progressBarProperty.stateProperty().isEqualTo(State.SUCCESS));
      this.errorFailure.typeProperty().set(CalloutType.ERROR);
      this.errorFailure.labelTextProperty().bind(this.textProperties.idConflictFailedHeaderText());
      this.errorFailure.managedProperty().bind(this.errorFailure.visibleProperty());
      this.errorFailure.visibleProperty().bind(this.progressBarProperty.stateProperty().isEqualTo(State.ERROR));
   }

   public void downloadContainerFromObc(Consumer<ResolveIdConflictPopupViewModel.State> overallStateUpdater) {
      LOGGER.info("Download container from OBC");
      this.uiParticipantMixin
         .getBus()
         .rpcAsync(
            CreateBrcContainer.INSTANCE,
            Unit.INSTANCE,
            (Consumer<Either<ErrorResult, Resource>>) either -> either.handle(
               e -> this.onContainerDownloadFailed(e, overallStateUpdater), resource -> this.onContainerDownloadSuccess(resource, overallStateUpdater)
            )
         );
   }

   private void onContainerDownloadFailed(ErrorResult result, Consumer<ResolveIdConflictPopupViewModel.State> overallStateUpdater) {
      EitherUtils.log(LOGGER, result, "Failed to download container from OBC");
      this.errorFailure.labelTextProperty().unbind();
      this.errorFailure.labelTextProperty().bind(this.textProperties.downloadFailed());
      this.setFlashContainer(null);
      this.stateUpdater.callOnThread(State.ERROR);
      overallStateUpdater.accept(ResolveIdConflictPopupViewModel.State.CONTAINER_DOWNLOAD_FROM_OBC_FAILED);
   }

   private void onContainerDownloadSuccess(Resource container, Consumer<ResolveIdConflictPopupViewModel.State> overallStateUpdater) {
      LOGGER.info("Container download finished");
      this.progressBarProgressUpdater.callOnThread(0.1);
      this.setFlashContainer(container);
      overallStateUpdater.accept(ResolveIdConflictPopupViewModel.State.CONTAINER_DOWNLOAD_FROM_OBC_DONE);
   }

   public synchronized void flashContainerToBike() {
      LOGGER.info("Generate oem bdu configuration backup");
      this.buildCompleteConfiguration().handle(errorResult -> {
         this.stateUpdater.callOnThread(State.ERROR);
         LOGGER.error("Could not generate oem backup configuration: {}", errorResult);
      }, this::flashContainerToBike);
   }

   private void flashContainerToBike(CompleteConfiguration completeConfiguration) {
      LOGGER.info("Flash container '{}' to BRC", this.container);
      this.progressBarProgressUpdater.callOnThread(0.1);
      this.stateUpdater.callOnThread(State.ACTIVE);
      this.bes3Bike
         .getMessageBusComponentsConnected()
         .andThen(
            components -> this.bikeFlashService
               .uploadConfigurationContainers(
                  new ConfigurationContainers(
                     new HashSet<>(components), Set.of(this.container), completeConfiguration, this.settings.get(Setting.IbdFlashSuccessBikeShutdownWaitMs)
                  )
               )
         )
         .mapRight(Bes3BikeUpdate::getProgress)
         .handle(EitherUtils.log(LOGGER), p -> {
            p.subscribeAndReadProgress(p1 -> this.progressBarProgressUpdater.callOnThread(this.computePercentage(p1)));
            p.subscribeAndReadCompleted(completed -> {
               if (Boolean.TRUE.equals(completed)) {
                  this.bikeSessionService.setIdConflictSolved(completeConfiguration.getBikeId());
                  this.stateUpdater.callOnThread(State.SUCCESS);
                  this.bikeFlashService.clearProgress().handleLeft(EitherUtils.log(LOGGER, "Error clearing progress"));
               }
            });
            p.subscribeAndReadAborted(e -> {
               if (e != null) {
                  this.stateUpdater.callOnThread(State.ERROR);
                  EitherUtils.log(LOGGER, e, "Error installing date time container");
                  this.bikeFlashService.clearProgress().handleLeft(EitherUtils.log(LOGGER, "Error clearing progress"));
               }
            });
         });
   }

   private double computePercentage(double p1) {
      return Math.min(0.1 + p1 * 0.9, 1.0);
   }

   public ResolveIdConflictText getTextProperties() {
      return this.textProperties;
   }

   public BdCalloutProperty warningDisconnection() {
      return this.warningDisconnectionProperty;
   }

   public BdCalloutProperty warningDeactivatedServiceBooks() {
      return this.warningDeactivatedServiceBooks;
   }

   public BdCalloutProperty infoCompletion() {
      return this.infoCompletion;
   }

   public BdCalloutProperty errorFailure() {
      return this.errorFailure;
   }

   public BdCalloutProperty infoIdChangeAndServiceBookTransfer() {
      return this.infoIdChangeAndServiceBookTransfer;
   }

   public BdCalloutProperty infoIdChangeAndServiceBookDeactivation() {
      return this.infoIdChangeAndServiceBookDeactivation;
   }

   public IntegerProperty progressProperty() {
      return this.progressBarProperty.percentProperty();
   }

   public State getState() {
      return this.progressBarProperty.stateProperty().get();
   }

   public BdProgressBarProperty progressBarProperty() {
      return this.progressBarProperty;
   }

   public ObjectProperty<State> stateProperty() {
      return this.progressBarProperty.stateProperty();
   }

   public BooleanProperty serviceBookWillBeTransferred() {
      return this.serviceBookWillBeTransferred;
   }

   public BooleanProperty serviceBookWillBeDeactivated() {
      return this.serviceBookWillBeDeactivated;
   }

   public void setState(State state) {
      this.progressBarProperty.stateProperty().set(state);
   }

   public void setFlashContainer(Resource container) {
      this.container = container;
   }

   public void setCloseAction(Command closeAction) {
      this.closeAction = closeAction;
   }

   public void onClose() {
      if (this.closeAction != null) {
         this.closeAction.execute();
      }
   }

   public BooleanBinding isDone() {
      BooleanBinding isSuccess = this.progressBarProperty.stateProperty().isEqualTo(State.SUCCESS);
      BooleanBinding isFailed = this.progressBarProperty.stateProperty().isEqualTo(State.ERROR);
      return isSuccess.or(isFailed);
   }

   private Either<ErrorResult, CompleteConfiguration> buildCompleteConfiguration() {
      return this.uiParticipantMixin
         .getBus()
         .rpcSync(Bike.INSTANCE.getMethods().getReadOemConfiguration())
         .mapRight(
            configurationData -> {
               String oemBikeModelId = this.uiParticipantMixin.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOemBikeModelId());
               UUID bikeIdDU = this.uiParticipantMixin.getBus().read(DriveUnit.INSTANCE.getDataPoints().getBikeId());
               String oemBikeId = this.uiParticipantMixin.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOemBikeId());
               String batteryKeyLockNumber = this.uiParticipantMixin.getBus().read(DriveUnit.INSTANCE.getDataPoints().getBatteryKeyLockNumber());
               String note = this.uiParticipantMixin.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOemFreeTextField());
               DateDDMMYYYY manufactureDate = this.uiParticipantMixin.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOemManufacturingDate());
               BikeProductionData configurationContainer = new BikeProductionData(
                  configurationData, manufactureDate, oemBikeModelId, oemBikeId, note, batteryKeyLockNumber, false, true, ForceFlashMode.NONE
               );
               return new CompleteConfiguration(configurationContainer, null, bikeIdDU);
            }
         );
   }
}
