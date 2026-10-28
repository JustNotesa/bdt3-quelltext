package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadArtifact;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadProgress;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ReleaseSetAddress;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updatecheckview.ComponentUpdateCheckViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview.ComponentUpdateStepViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.google.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentUpdateViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentUpdateViewModel.class);
   final UiParticipantMixin mixin;
   private final TaskFactory taskFactory;
   private final BdPropertiesFactory propertiesFactory;
   private final ObjectProperty<Runnable> onCompleteExitProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onCancelExitProperty = new SimpleObjectProperty<>();
   private final BdButtonProperty closeButtonProperty = new BdButtonProperty();
   private ComponentUpdateViewTexts textProperties;
   protected Task<Void> flashTask;
   @Inject
   private ComponentUpdateCheckViewModel componentUpdateCheckViewModel;
   @Inject
   private ComponentUpdateStepViewModel componentUpdateStepViewModel;
   @Inject
   private ComponentUpdateModel model;
   @Inject
   private BikeFlashService bikeFlashService;

   @Inject
   public ComponentUpdateViewModel(TaskFactory taskFactory, UiParticipantMixin mixin, BdPropertiesFactory propertiesFactory) {
      this.taskFactory = taskFactory;
      this.mixin = mixin;
      this.propertiesFactory = propertiesFactory;
   }

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(ComponentUpdateViewTexts.class);
      this.initControlProperties();
      this.componentUpdateCheckViewModel
         .addOnContinueAction(
            () -> {
               IbdUpdateReleaseSetInfo updateSet = this.componentUpdateCheckViewModel.selectedReleaseSetProperty().get();
               IbdUpdateReleaseSetInfo versionInfos = this.componentUpdateCheckViewModel.allVersionInfosOfSelectedReleaseSetProperty().get();
               if (versionInfos != null && updateSet != null) {
                  Either<ErrorResult, ? extends Map<IbdUpdateComponentId, List<IbdVersionInfo>>> componentClassifications = versionInfos.getComponentClassification(
                     true
                  );
                  if (componentClassifications.isRight() && !versionInfos.getArtifacts().isEmpty()) {
                     componentClassifications.handle(
                        EitherUtils.log(LOGGER, "Error classifying components"),
                        relevantComponents -> this.downloadAndFlash(updateSet, (Map<IbdUpdateComponentId, List<IbdVersionInfo>>)relevantComponents)
                     );
                  }
               }
            }
         );
      this.model.init();
   }

   @Override
   public void load() {
      this.model.startSubscriptions();
      this.mixin.afterInitialization(ReleaseSetAddress.INSTANCE, this::updateAvailableReleaseSetsIfNecessary);
      this.manageBikeConnectedProperty();
      this.componentUpdateCheckViewModel.load();
      this.componentUpdateStepViewModel.load();
   }

   @Override
   public void unload() {
      this.componentUpdateCheckViewModel.unload();
      this.componentUpdateStepViewModel.unload();
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
      if (this.flashTask != null) {
         this.flashTask.cancelNow();
      }

      this.model.stopSubscriptions();
   }

   private void updateAvailableReleaseSetsIfNecessary() {
      boolean loggedIn = Boolean.TRUE.equals(this.getBus().read(IsLoggedIn.INSTANCE));
      ComponentUpdateCheckStatus lastReleaseSetUpdateStatus = this.model.getUpdateCheckStatus();
      if (loggedIn
         && (lastReleaseSetUpdateStatus == ComponentUpdateCheckStatus.PENDING || lastReleaseSetUpdateStatus == ComponentUpdateCheckStatus.UPDATE_CHECK_FAILED)) {
         this.model.triggerUpdateCheck();
      }
   }

   protected ComponentUpdateViewTexts textProperties() {
      return this.textProperties;
   }

   private void initControlProperties() {
      this.initCloseButtonProperty();
   }

   void initCloseButtonProperty() {
      BooleanBinding isDownloadingOrFlashingBinding = Bindings.createBooleanBinding(() -> {
         ComponentUpdateStepViewModel.Status status = this.componentUpdateStepViewModel.statusProperty().get();
         return status != ComponentUpdateStepViewModel.Status.DOWNLOADING && status != ComponentUpdateStepViewModel.Status.FLASHING;
      }, this.componentUpdateStepViewModel.statusProperty());
      this.closeButtonProperty.visibleProperty().bind(isDownloadingOrFlashingBinding);
      this.closeButtonProperty.managedProperty().bind(this.closeButtonProperty.visibleProperty());
      this.closeButtonProperty.setOnAction(e -> this.onCloseButtonClicked());
      this.componentUpdateStepViewModel.setOnCloseAction(this::onCloseButtonClicked);
   }

   void onCloseButtonClicked() {
      if (ComponentUpdateStepViewModel.Status.FLASH_SUCCESS.equals(this.componentUpdateStepViewModel.statusProperty().get())) {
         this.runSafe(this.onCompleteExitProperty);
      } else {
         this.runSafe(this.onCancelExitProperty);
      }
   }

   protected BdButtonProperty closeButtonProperty() {
      return this.closeButtonProperty;
   }

   void manageBikeConnectedProperty() {
      ListenerHandle.<Boolean>createReadableFor(
            this.model.getBikeConnected(),
            connected -> {
               if (!Boolean.TRUE.equals(connected)
                  && !List.of(
                        ComponentUpdateStepViewModel.Status.FLASHING,
                        ComponentUpdateStepViewModel.Status.FLASH_SUCCESS,
                        ComponentUpdateStepViewModel.Status.FLASH_ERROR
                     )
                     .contains(this.componentUpdateStepViewModel.statusProperty().get())) {
                  this.runSafe(this.onCancelExitProperty);
               }
            }
         )
         .readAndSubscribe();
   }

   void downloadAndFlash(IbdUpdateReleaseSetInfo updateSet, Map<IbdUpdateComponentId, List<IbdVersionInfo>> relevantComponents) {
      this.componentUpdateStepViewModel.showTilesForComponents(relevantComponents.keySet());
      Pair<SubscribableProgress, Map<IbdUpdateComponentId, List<DownloadProgress>>> downloadResult = this.componentUpdateStepViewModel
         .downloadComponentUpdateFiles(relevantComponents, updateSet);
      SubscribableProgress downloadProgress = downloadResult.getFirst();
      Map<IbdUpdateComponentId, List<DownloadProgress>> downloadProgresses = downloadResult.getSecond();
      downloadProgress.subscribeAndReadCompleted(
         completed -> {
            if (Boolean.TRUE.equals(completed) && !downloadProgress.isAborted()) {
               Map<IbdUpdateComponentId, List<DownloadArtifact>> componentUpdateFiles = downloadProgresses.entrySet()
                  .stream()
                  .collect(Collectors.toMap(Entry::getKey, entry -> entry.getValue().stream().map(DownloadProgress::getArtifact).collect(Collectors.toList())));
               this.flashTask = this.taskFactory.create(() -> {
                  boolean samegradeAllowed = this.componentUpdateCheckViewModel.samegradeAllowedProperty().get();
                  this.componentUpdateStepViewModel.flashComponentUpdateFiles(componentUpdateFiles, samegradeAllowed, updateSet);
               }).executeWithDelay(2000L);
            }
         }
      );
      downloadProgress.subscribeAndReadAborted(errorResult -> {
         if (errorResult != null && this.flashTask != null) {
            this.flashTask.cancelNow();
            this.flashTask = null;
         }
      });
   }

   public Bus getBus() {
      return this.mixin.getBus();
   }

   public BikeFlashService getBikeFlashService() {
      return this.bikeFlashService;
   }

   public ObjectProperty<Runnable> onCompleteExitProperty() {
      return this.onCompleteExitProperty;
   }

   public ObjectProperty<Runnable> onCancelExitProperty() {
      return this.onCancelExitProperty;
   }

   public ComponentUpdateCheckViewModel getComponentUpdateCheckViewModel() {
      return this.componentUpdateCheckViewModel;
   }

   public ComponentUpdateStepViewModel getComponentUpdateStepViewModel() {
      return this.componentUpdateStepViewModel;
   }

   void runSafe(ObjectProperty<Runnable> runnableProperty) {
      Runnable runnable = runnableProperty.get();
      if (runnable != null) {
         runnable.run();
      }
   }
}
