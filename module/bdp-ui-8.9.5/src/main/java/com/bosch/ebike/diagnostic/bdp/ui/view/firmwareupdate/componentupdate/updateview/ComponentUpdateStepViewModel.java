package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadArtifact;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadProgress;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.util.DownloadTracker;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarProperty;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarBase.State;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.componentupdatestatus.ComponentUpdateStatusTileBase;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.componentupdatestatus.ComponentUpdateStatusTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.componentupdatestatus.ComponentUpdateStatusTilesViewModel;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.InstallationReportRequest;
import com.bosch.ebike.diagnostic.data.softwareupdate.ComponentPlanState;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan;
import com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2;
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.IbdBikeUpdateService.DownloadError;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateComponentProgress;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateComponentStatus;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateInstallationReport;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateProgress;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.UpdatePlanMut;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes3;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Display;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentUpdateStepViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentUpdateStepViewModel.class);
   @Inject
   protected UiParticipantMixin mixin;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private ComponentUpdateStatusTilesViewModel componentUpdateStatusTilesViewModel;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private ComponentUpdateStepModel model;
   @Inject
   private BdPopupProvider popupProvider;
   private ComponentUpdateStepViewTexts textProperties;
   private final SimpleObjectProperty<ComponentUpdateStepViewModel.Status> statusProperty = new SimpleObjectProperty<>(
      ComponentUpdateStepViewModel.Status.PENDING
   );
   private final BdCalloutProperty calloutProperty = new BdCalloutProperty();
   private final BdProgressBarProperty progressBarProperty = new BdProgressBarProperty();
   private final ObjectProperty<Pair<ComponentUpdateStepViewModel.StatusCategory, StringExpression>> statusMessageProperty = new SimpleObjectProperty<>();
   private final StringProperty statusIconColorProperty = new SimpleStringProperty();
   private final BdButtonProperty closeButtonProperty = new BdButtonProperty();
   private final BdButtonProperty cancelButtonProperty = new BdButtonProperty();
   private final BooleanProperty shortenedFlashingProperty = new SimpleBooleanProperty(false);
   private final StringProperty shortenedFlashingTextProperty = new SimpleStringProperty();
   final List<String> additionalComponents = new ArrayList<>();
   final List<String> missingComponents = new ArrayList<>();
   final List<String> missingCoreComponents = new ArrayList<>();
   Runnable cancelDownloads = () -> {};
   UiThreadDispatcher<ComponentUpdateStepViewModel.Status> statusUpdater;
   UiThreadDispatcher<String> calloutTextUpdater;
   UiThreadDispatcher<Double> progressBarProgressUpdater;
   UiThreadDispatcher<BdIcon> progressBarIconUpdater;
   UiThreadDispatcher<State> progressBarStateUpdater;
   UiThreadDispatcher<Pair<ComponentUpdateStepViewModel.StatusCategory, StringExpression>> statusMessageUpdater;
   private BdPopupControl<Void> bui330ReconnectPopup = null;

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(ComponentUpdateStepViewTexts.class);
      this.initThreadDispatchers();
      this.manageButtons();
      this.initCallout();
      this.model.init();
      this.shortenedFlashingTextProperty.set(this.textProperties.shortenedFlashingText().get());
   }

   @Override
   public void load() {
      this.componentUpdateStatusTilesViewModel.load();
      this.model.startSubscriptions();
   }

   @Override
   public void unload() {
      this.cancelDownloads.run();
      this.componentUpdateStatusTilesViewModel.unload();
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
      this.model.stopSubscriptions();
   }

   protected BdCalloutProperty calloutProperty() {
      return this.calloutProperty;
   }

   protected BdProgressBarProperty progressBarProperty() {
      return this.progressBarProperty;
   }

   protected ComponentUpdateStatusTilesViewModel getComponentUpdateStatusTilesViewModel() {
      return this.componentUpdateStatusTilesViewModel;
   }

   protected ObjectProperty<Pair<ComponentUpdateStepViewModel.StatusCategory, StringExpression>> statusMessageProperty() {
      return this.statusMessageProperty;
   }

   public StringProperty statusIconColorProperty() {
      return this.statusIconColorProperty;
   }

   public BdButtonProperty closeButtonProperty() {
      return this.closeButtonProperty;
   }

   protected BdButtonProperty cancelButtonProperty() {
      return this.cancelButtonProperty;
   }

   void initThreadDispatchers() {
      UIExecutor executor = this.mixin.getUiExecutor();
      this.statusUpdater = new UiThreadDispatcher<>(executor, this.statusProperty::set);
      this.calloutTextUpdater = new UiThreadDispatcher<>(executor, this.calloutProperty.labelTextProperty()::set);
      this.statusMessageUpdater = new UiThreadDispatcher<>(executor, this.statusMessageProperty::set);
      this.progressBarProgressUpdater = new UiThreadDispatcher<>(executor, percent -> this.progressBarProperty.percentProperty().set((int)(percent * 100.0)));
      this.progressBarIconUpdater = new UiThreadDispatcher<>(executor, this.progressBarProperty.iconProperty()::set);
      this.progressBarStateUpdater = new UiThreadDispatcher<>(executor, this.progressBarProperty.stateProperty()::set);
   }

   void manageButtons() {
      this.closeButtonProperty.labelTextProperty().bind(this.textProperties.close());
      this.cancelButtonProperty.labelTextProperty().bind(this.textProperties.cancel());
      this.cancelButtonProperty.onActionProperty().set(eventHandler -> {
         this.cancelDownloads.run();
         this.cancelButtonProperty.setVisible(false);
      });
      ListenerHandle.<ComponentUpdateStepViewModel.Status>createReadableFor(
            this.statusProperty,
            status -> {
               this.cancelButtonProperty
                  .setVisible(
                     status != null
                        && List.of(
                              ComponentUpdateStepViewModel.Status.PENDING,
                              ComponentUpdateStepViewModel.Status.DOWNLOADING,
                              ComponentUpdateStepViewModel.Status.DOWNLOAD_SUCCESS
                           )
                           .contains(status)
                  );
               this.closeButtonProperty
                  .setVisible(
                     status != null
                        && List.of(
                              ComponentUpdateStepViewModel.Status.DOWNLOAD_ERROR,
                              ComponentUpdateStepViewModel.Status.FLASH_ERROR,
                              ComponentUpdateStepViewModel.Status.FLASH_SUCCESS
                           )
                           .contains(status)
                  );
            }
         )
         .readAndSubscribe();
      this.cancelButtonProperty.managedProperty().bind(this.cancelButtonProperty.visibleProperty());
      this.closeButtonProperty.managedProperty().bind(this.closeButtonProperty.visibleProperty());
   }

   private void initCallout() {
      this.calloutProperty.visibleProperty().bind(this.calloutProperty.labelTextProperty().isNotEmpty());
      this.calloutProperty.managedProperty().bind(this.calloutProperty.visibleProperty());
   }

   private void updateCalloutText() {
      List<String> calloutLines = new ArrayList<>();
      if (!this.missingComponents.isEmpty()) {
         calloutLines.add(this.textProperties.partialProgramming().get() + " " + String.join(", ", this.missingComponents));
      }

      if (!this.missingCoreComponents.isEmpty()) {
         calloutLines.add(this.textProperties.completeProgrammingNotPossible().get() + " " + String.join(", ", this.missingCoreComponents));
      }

      if (!this.additionalComponents.isEmpty()) {
         calloutLines.add(this.textProperties.additionalComponents().get() + " " + String.join(", ", this.additionalComponents));
      }

      if (!calloutLines.isEmpty()) {
         calloutLines.add(this.textProperties.retryAdditionalComponents().get());
      }

      this.calloutTextUpdater.callOnThread(String.join("\n", calloutLines));
   }

   void handleComponentDownloadProgress(IbdUpdateComponentId component, SubscribableProgress componentDownloadProgress) {
      ComponentUpdateStatusTileProperty componentTileProperty = this.componentUpdateStatusTilesViewModel.getOrCreateTileProperty(component);
      UiThreadDispatcher<BdIcon> tileIconUpdater = new UiThreadDispatcher<>(this.mixin.getUiExecutor(), componentTileProperty.iconProperty()::set);
      UiThreadDispatcher<ComponentUpdateStatusTileBase.State> tileStateUpdater = new UiThreadDispatcher<>(
         this.mixin.getUiExecutor(), componentTileProperty.stateProperty()::set
      );
      tileStateUpdater.callOnThread(ComponentUpdateStatusTileBase.State.PASSIVE);
      componentDownloadProgress.subscribeAndReadCompleted(completed -> {
         if (Boolean.TRUE.equals(completed) && !componentDownloadProgress.isAborted()) {
            LOGGER.info("Download of update resources completed for {}", component);
            tileStateUpdater.callOnThread(ComponentUpdateStatusTileBase.State.ACTIVE);
            tileIconUpdater.callOnThread(null);
         }
      });
      componentDownloadProgress.subscribeAndReadAborted(errorResult -> {
         if (errorResult != null) {
            LOGGER.error("Could not download update resources for {}:\n{}", component, errorResult);
            tileStateUpdater.callOnThread(ComponentUpdateStatusTileBase.State.ERROR);
            tileIconUpdater.callOnThread(BdIcon.ALERT_ERROR_FILLED);
            componentDownloadProgress.setCompleted(true);
         }
      });
   }

   void handleTotalDownloadProgress(SubscribableProgress totalDownloadProgress) {
      this.progressBarStateUpdater.callOnThread(State.ACTIVE);
      totalDownloadProgress.subscribeAndReadProgress(this.progressBarProgressUpdater::callOnThread);
      totalDownloadProgress.subscribeAndReadCompleted(completed -> {
         if (Boolean.TRUE.equals(completed) && !totalDownloadProgress.isAborted()) {
            this.progressBarStateUpdater.callOnThread(State.SUCCESS);
            this.statusUpdater.callOnThread(ComponentUpdateStepViewModel.Status.DOWNLOAD_SUCCESS);
         }
      });
      totalDownloadProgress.subscribeAndReadAborted(
         errorResult -> {
            if (errorResult != null) {
               this.statusUpdater.callOnThread(ComponentUpdateStepViewModel.Status.DOWNLOAD_ERROR);
               this.progressBarStateUpdater.callOnThread(State.ERROR);
               if (errorResult instanceof ComponentUpdateStepViewModel.Errors.DownloadCanceled) {
                  LOGGER.info("Download of update artifact was canceled");
                  this.statusMessageUpdater
                     .callOnThread(new Pair<>(ComponentUpdateStepViewModel.StatusCategory.ERROR, this.textProperties.errorDownloadCancelled()));
               } else {
                  LOGGER.error("Download of update artifacts failed: {}", errorResult);
                  this.statusMessageUpdater
                     .callOnThread(
                        new Pair<>(
                           ComponentUpdateStepViewModel.StatusCategory.ERROR,
                           Bindings.concat(this.textProperties.errorDownloadAborted(), "\n", this.textProperties.errorDownloadAbortedUserHint())
                        )
                     );
               }
            }
         }
      );
   }

   Map<IbdUpdateComponentId, List<DownloadProgress>> cancelRemainingDownloads() {
      this.cancelDownloads.run();
      Map<IbdUpdateComponentId, List<DownloadProgress>> downloadProgresses = new HashMap<>();
      this.cancelDownloads = () -> {
         LOGGER.info("Cancel remaining downloads of update resources");
         downloadProgresses.values().forEach(progresses -> progresses.forEach(progress -> {
            progress.setAbortedReason(new ComponentUpdateStepViewModel.Errors.DownloadCanceled());
            progress.setCompleted(true);
            progress.cancel();
         }));
      };
      return downloadProgresses;
   }

   public Pair<SubscribableProgress, Map<IbdUpdateComponentId, List<DownloadProgress>>> downloadComponentUpdateFiles(
      Map<IbdUpdateComponentId, List<IbdVersionInfo>> componentsUpdateInfos, IbdUpdateReleaseSetInfo updateSet
   ) {
      Consumer<String> reportDownloadError = msg -> {
         if (updateSet instanceof IbdUpdateReleaseSetInfoBes2 s) {
            this.model
               .reportInstallationResult(new Bes2BikeUpdateInstallationReport(s, Bes2IbdUpdateInstallationResultStatus.ERROR_NETWORK, null, null, null, msg));
         } else if (updateSet instanceof IbdUpdateReleaseSetInfoBes3 s) {
            this.model.reportInstallationResult(new Bes3BikeUpdateInstallationReport(s, Bes3IbdUpdateInstallationResultStatus.ERROR_NETWORK, msg));
         }
      };
      Map<IbdUpdateComponentId, List<DownloadProgress>> componentsDownloadProgresses = this.cancelRemainingDownloads();
      LOGGER.info("Start download of update resources");
      this.statusUpdater.callOnThread(ComponentUpdateStepViewModel.Status.DOWNLOADING);
      this.progressBarIconUpdater.callOnThread(BdIcon.CLOUD_DOWNLOAD);
      this.progressBarStateUpdater.callOnThread(State.PASSIVE);
      this.statusMessageUpdater.callOnThread(new Pair<>(ComponentUpdateStepViewModel.StatusCategory.INFO, this.textProperties.downloadHint()));
      this.componentUpdateStatusTilesViewModel.showTilesFor(componentsUpdateInfos.keySet());
      this.model.downloadComponentArtefacts(componentsUpdateInfos).forEach((ibdUpdateComponentId, downloadProgresses) -> {
         componentsDownloadProgresses.put(ibdUpdateComponentId, (List<DownloadProgress>)downloadProgresses);
         SubscribableProgress componentDownloadProgress = new DownloadTracker().trackDownloadPercentages((List<DownloadProgress>)downloadProgresses, true);
         this.handleComponentDownloadProgress(ibdUpdateComponentId, componentDownloadProgress);
      });
      List<DownloadProgress> allDownloadProgresses = componentsDownloadProgresses.values().stream().flatMap(Collection::stream).collect(Collectors.toList());
      SubscribableProgress totalDownloadProgress = new DownloadTracker().trackDownloadPercentages(allDownloadProgresses, true);
      this.handleTotalDownloadProgress(totalDownloadProgress);
      this.handleDownloadErrorReport(totalDownloadProgress, reportDownloadError);
      return new Pair<>(totalDownloadProgress, componentsDownloadProgresses);
   }

   void handleDownloadErrorReport(SubscribableProgress downloadProgress, Consumer<String> reportDownloadError) {
      downloadProgress.subscribeAndReadCompleted(completed -> {
         if (Boolean.TRUE.equals(completed) && downloadProgress.isAborted() && reportDownloadError != null) {
            ErrorResult downloadError = downloadProgress.getAbortedReason();
            if (downloadError instanceof ComponentUpdateStepViewModel.Errors.DownloadCanceled) {
               LOGGER.info("Download of update artifact was canceled - no installation result status will be created");
            }

            String msg = downloadError.toString();
            if (downloadError instanceof DownloadError err) {
               ErrorResult inner = err.getError();
               msg = inner != null ? inner.toString() : null;
            }

            reportDownloadError.accept(msg);
         }
      });
   }

   @Nullable
   public UpdatePlan flashComponentUpdateFiles(
      Map<IbdUpdateComponentId, List<DownloadArtifact>> componentsUpdateFiles, boolean samegradeAllowed, IbdUpdateReleaseSetInfo updateSet
   ) {
      Set<IbdUpdateComponentId> initialComponents = new HashSet<>(updateSet.getConsideredComponents());
      Long odometer = this.mixin.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOdometer());
      LOGGER.info("Start flashing update resources");
      this.statusUpdater.callOnThread(ComponentUpdateStepViewModel.Status.FLASHING);
      this.progressBarStateUpdater.callOnThread(State.PASSIVE);
      this.progressBarIconUpdater.callOnThread(null);
      this.progressBarProgressUpdater.callOnThread(0.0);
      this.mixin
         .getUiExecutor()
         .execute(() -> this.componentUpdateStatusTilesViewModel.getComponentUpdateStatusTileProperties().values().forEach(tileProperty -> {
            tileProperty.stateProperty().set(ComponentUpdateStatusTileBase.State.PASSIVE);
            tileProperty.iconProperty().set(null);
            tileProperty.percentProperty().set(0);
         }));
      List<DownloadArtifact> allUpdateFiles = componentsUpdateFiles.values().stream().flatMap(Collection::stream).collect(Collectors.toList());
      UpdatePlan updatePlan = this.model.startTransfer(allUpdateFiles, new ArrayList<>(initialComponents), samegradeAllowed);
      if (updatePlan == null) {
         this.handleError(new BikeUpdateResult(BikeUpdateFinishedReason.OTHER_ERROR, Set.of()));
         this.model.createSoftwareUpdateResult(updateSet, InstallationReportRequest.Status.iNSTALLATIONUNKNOWN, odometer, samegradeAllowed);
         this.model.reportInstallationResult(BikeUpdateInstallationReport.failure(updateSet));
         return null;
      } else {
         this.handleBikeFlashProgressAndReportToObc(updatePlan, odometer, samegradeAllowed, updateSet);
         return updatePlan;
      }
   }

   private void showWarningTile(IbdUpdateComponentId component) {
      this.mixin.getUiExecutor().execute(() -> {
         ComponentUpdateStatusTileProperty tileProperty = this.componentUpdateStatusTilesViewModel.getOrCreateTileProperty(component);
         tileProperty.iconProperty().set(BdIcon.ALERT_WARNING_FILLED);
         tileProperty.stateProperty().set(ComponentUpdateStatusTileBase.State.WARNING);
      });
   }

   private String getComponentName(TYPE typeVariant) {
      return this.sharedProperties.typeToProperty(typeVariant).get();
   }

   private void updateUpdatePlanOnBikeChanges(UpdatePlanMut plan) {
      this.model.getUpdateableComponents().forEach(component -> this.model.subscribeToComponentInfos(component, info -> {
         plan.update(component, info);
         this.recalculateMessages(plan);
         return Unit.INSTANCE;
      }));
   }

   private void recalculateMessages(UpdatePlanMut plan) {
      this.missingCoreComponents.clear();
      this.additionalComponents.clear();
      Map<IbdUpdateComponentId, Pair<ComponentPlanState, TYPE>> planState = plan.getState();
      this.showTilesForComponents(planState.keySet());
      planState.forEach((component, stateAndInfo) -> {
         ComponentPlanState state = stateAndInfo.getFirst();
         TYPE type = stateAndInfo.getSecond();
         String compName = this.getComponentName(type == null ? this.model.getFallbackType(component) : type);
         if (state == ComponentPlanState.ADDED_OUT_OF_DATE || state == ComponentPlanState.ADDITIONAL_COMPONENT_NOT_CONFIGURED) {
            this.showWarningTile(component);
            this.additionalComponents.add(compName);
         } else if (state == ComponentPlanState.CORE_COMPONENT_NOT_CONFIGURED) {
            this.missingCoreComponents.add(compName);
         }
      });
      this.updateCalloutText();
   }

   protected void handleLostComponents(BikeUpdateProgress softwareUpdateStatus, UpdatePlanMut plan) {
      if (softwareUpdateStatus.getUpdateFinished() != null && softwareUpdateStatus.getUpdateFinished().getReason() == BikeUpdateFinishedReason.ALL_OK) {
         this.recalculateMessages(plan);
         plan.getState().forEach((component, stateAndInfo) -> {
            ComponentPlanState state = stateAndInfo.getFirst();
            TYPE type = stateAndInfo.getSecond();
            if (state == ComponentPlanState.MISSING) {
               this.missingComponents.add(this.getComponentName(type == null ? this.model.getFallbackType(component) : type));
               this.showWarningTile(component);
            }
         });
         this.updateCalloutText();
      }
   }

   public void handleBikeFlashProgress(BikeGenerationStatic bikeGeneration, @NotNull UpdatePlan plan) {
      UpdatePlanMut planMut = new UpdatePlanMut(plan);
      this.statusMessageUpdater.callOnThread(new Pair<>(ComponentUpdateStepViewModel.StatusCategory.WARNING, this.textProperties.flashingUserHint()));
      this.progressBarStateUpdater.callOnThread(State.ACTIVE);
      if (!this.isShortenedFlashing()) {
         this.updateUpdatePlanOnBikeChanges(planMut);
      }

      this.model
         .subscribeToUpdateState(
            bikeGeneration,
            softwareUpdateStatus -> {
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.RuntimeException: invalid constant type: Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult$BikeUpdateFinishedReason; with value 1
               //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
               //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:169)
               //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
               //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
               //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
               //   at org.jetbrains.java.decompiler.main.ClassWriter.methodLambdaToJava(ClassWriter.java:1017)
               //
               // Bytecode:
               // 000: aload 0
               // 001: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.isShortenedFlashing ()Z
               // 004: ifne 00d
               // 007: aload 0
               // 008: aload 2
               // 009: aload 1
               // 00a: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.handleLostComponents (Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/UpdatePlanMut;)V
               // 00d: aload 0
               // 00e: aload 2
               // 00f: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.handleNeedForUserInteraction (Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;)V
               // 012: aload 0
               // 013: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.componentUpdateStatusTilesViewModel Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/componentupdatestatus/ComponentUpdateStatusTilesViewModel;
               // 016: aload 2
               // 017: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/componentupdatestatus/ComponentUpdateStatusTilesViewModel.updateSoftwareUpdateStatus (Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;)V
               // 01a: aload 0
               // 01b: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.progressBarProgressUpdater Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher;
               // 01e: aload 2
               // 01f: invokevirtual com/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress.getOverallProgress ()D
               // 022: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
               // 025: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher.callOnThread (Ljava/lang/Object;)Z
               // 028: pop
               // 029: aload 2
               // 02a: invokevirtual com/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress.getUpdateFinished ()Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;
               // 02d: astore 3
               // 02e: aload 3
               // 02f: ifnull 039
               // 032: aload 3
               // 033: invokevirtual com/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult.getReason ()Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult$BikeUpdateFinishedReason;
               // 036: goto 03a
               // 039: aconst_null
               // 03a: astore 4
               // 03c: aload 4
               // 03e: astore 5
               // 040: aload 5
               // 042: ifnull 051
               // 045: getstatic com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel$1.$SwitchMap$com$bosch$ebike$diagnostic$feature$bikeupdate$data$BikeUpdateResult$BikeUpdateFinishedReason [I
               // 048: aload 5
               // 04a: invokevirtual com/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult$BikeUpdateFinishedReason.ordinal ()I
               // 04d: iaload
               // 04e: goto 052
               // 051: bipush -1
               // 052: tableswitch 201 -1 7 50 201 196 196 196 196 196 196 53
               // 084: goto 11b
               // 087: aload 0
               // 088: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.calloutProperty ()Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;
               // 08b: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty.visibleProperty ()Ljavafx/beans/property/BooleanProperty;
               // 08e: invokevirtual javafx/beans/property/BooleanProperty.get ()Z
               // 091: ifeq 0ab
               // 094: aload 0
               // 095: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.progressBarStateUpdater Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher;
               // 098: getstatic com/bosch/ebike/diagnostic/base/ui/control/progressbar/BdProgressBarBase$State.WARNING Lcom/bosch/ebike/diagnostic/base/ui/control/progressbar/BdProgressBarBase$State;
               // 09b: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher.callOnThread (Ljava/lang/Object;)Z
               // 09e: pop
               // 09f: aload 0
               // 0a0: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.statusMessageUpdater Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher;
               // 0a3: aconst_null
               // 0a4: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher.callOnThread (Ljava/lang/Object;)Z
               // 0a7: pop
               // 0a8: goto 104
               // 0ab: aload 0
               // 0ac: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.shortenedFlashingProperty Ljavafx/beans/property/BooleanProperty;
               // 0af: invokevirtual javafx/beans/property/BooleanProperty.get ()Z
               // 0b2: ifeq 0de
               // 0b5: aload 0
               // 0b6: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.progressBarStateUpdater Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher;
               // 0b9: getstatic com/bosch/ebike/diagnostic/base/ui/control/progressbar/BdProgressBarBase$State.SUCCESS Lcom/bosch/ebike/diagnostic/base/ui/control/progressbar/BdProgressBarBase$State;
               // 0bc: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher.callOnThread (Ljava/lang/Object;)Z
               // 0bf: pop
               // 0c0: aload 0
               // 0c1: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.statusMessageUpdater Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher;
               // 0c4: new kotlin/Pair
               // 0c7: dup
               // 0c8: getstatic com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel$StatusCategory.SHORTENED_SUCCESS Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel$StatusCategory;
               // 0cb: aload 0
               // 0cc: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.textProperties Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewTexts;
               // 0cf: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewTexts.bikeCanBeDisconnected ()Ljavafx/beans/binding/StringBinding; 1
               // 0d4: invokespecial kotlin/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
               // 0d7: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher.callOnThread (Ljava/lang/Object;)Z
               // 0da: pop
               // 0db: goto 104
               // 0de: aload 0
               // 0df: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.progressBarStateUpdater Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher;
               // 0e2: getstatic com/bosch/ebike/diagnostic/base/ui/control/progressbar/BdProgressBarBase$State.SUCCESS Lcom/bosch/ebike/diagnostic/base/ui/control/progressbar/BdProgressBarBase$State;
               // 0e5: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher.callOnThread (Ljava/lang/Object;)Z
               // 0e8: pop
               // 0e9: aload 0
               // 0ea: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.statusMessageUpdater Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher;
               // 0ed: new kotlin/Pair
               // 0f0: dup
               // 0f1: getstatic com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel$StatusCategory.SUCCESS Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel$StatusCategory;
               // 0f4: aload 0
               // 0f5: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.textProperties Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewTexts;
               // 0f8: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewTexts.flashSuccess ()Ljavafx/beans/binding/StringBinding; 1
               // 0fd: invokespecial kotlin/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
               // 100: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher.callOnThread (Ljava/lang/Object;)Z
               // 103: pop
               // 104: aload 0
               // 105: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.statusUpdater Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher;
               // 108: getstatic com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel$Status.FLASH_SUCCESS Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel$Status;
               // 10b: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher.callOnThread (Ljava/lang/Object;)Z
               // 10e: pop
               // 10f: aload 0
               // 110: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.setPassiveTilesToCompleted ()V
               // 113: goto 11b
               // 116: aload 0
               // 117: aload 3
               // 118: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepViewModel.handleError (Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;)V
               // 11b: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
               // 11e: areturn
            }
         );
   }

   public void handleNeedForUserInteraction(BikeUpdateProgress bikeUpdateProgress) {
      BikeUpdateComponentProgress bes2BuiProgress = bikeUpdateProgress.getComponentProgresses().get(new IbdUpdateComponentIdBes2(Display.INSTANCE));
      if (bes2BuiProgress != null && bes2BuiProgress.getState() == BikeUpdateComponentStatus.WAITING_FOR_USER_INTERACTION) {
         if (this.bui330ReconnectPopup == null) {
            this.bui330ReconnectPopup = this.popupProvider.getBui330ReconnectPopup();
         }

         this.bui330ReconnectPopup.show();
      } else if (this.bui330ReconnectPopup != null) {
         this.bui330ReconnectPopup.close(null);
         this.bui330ReconnectPopup = null;
      }
   }

   public void handleBikeFlashProgressAndReportToObc(
      @NotNull UpdatePlan plan, @Nullable Long odometer, boolean samegradeAllowed, IbdUpdateReleaseSetInfo updateSet
   ) {
      this.handleBikeFlashProgress(updateSet.getGeneration(), plan);
      this.model.reportUpdateWhenComplete(updateSet.getGeneration(), odometer, samegradeAllowed, updateSet);
   }

   void handleError(@NotNull BikeUpdateResult overallState) {
      LOGGER.error("Flashing updates of components failed: {}", overallState);
      this.statusUpdater.callOnThread(ComponentUpdateStepViewModel.Status.FLASH_ERROR);
      this.progressBarStateUpdater.callOnThread(State.ERROR);

      StringExpression errorText = switch (overallState.getReason()) {
         case ERROR_LOW_BRC_CHARGE -> this.textProperties.errorLowBrcCharge();
         case ERROR_LOW_BBP1_CHARGE -> this.textProperties.errorLowBbp1Charge();
         case ERROR_LOW_BBP2_CHARGE -> this.textProperties.errorLowBbp2Charge();
         case ERROR_COMPONENT_DISCONNECTED -> Bindings.concat(
            this.textProperties.disconnectedComponents().get()
               + " "
               + String.join(", ", overallState.getDisconnectedComponents().stream().map(it -> this.getComponentName(this.model.getFallbackType(it))).toList())
         );
         case ERROR_TRANSFER_FAILED, OTHER_ERROR -> Bindings.concat(this.textProperties.errorFlashingFailed(), " ", this.textProperties.errorFlashingUserHint());
         case ALL_OK -> {
            LOGGER.error("Unreachable code!", new Exception());
            throw new IllegalStateException("unreachable");
         }
      };
      this.statusMessageUpdater.callOnThread(new Pair<>(ComponentUpdateStepViewModel.StatusCategory.ERROR, errorText));
   }

   public void showTilesForComponents(Collection<IbdUpdateComponentId> components) {
      this.componentUpdateStatusTilesViewModel.showTilesFor(components);
   }

   public void setPassiveTilesToCompleted() {
      this.componentUpdateStatusTilesViewModel.setPassiveTilesToCompleted();
   }

   public ObjectProperty<ComponentUpdateStepViewModel.Status> statusProperty() {
      return this.statusProperty;
   }

   public void setOnCloseAction(Runnable onCloseAction) {
      this.closeButtonProperty.setOnAction(event -> onCloseAction.run());
   }

   public BooleanProperty shortenedFlashingProperty() {
      return this.shortenedFlashingProperty;
   }

   public void setShortenedFlashingProperty(boolean shortenedFlashingProperty) {
      this.shortenedFlashingProperty.set(shortenedFlashingProperty);
   }

   private boolean isShortenedFlashing() {
      return this.shortenedFlashingProperty.get();
   }

   public StringProperty shortenedFlashingTextProperty() {
      return this.shortenedFlashingTextProperty;
   }

   public static class Errors {
      private Errors() {
      }

      public static class DownloadCanceled extends ErrorResult {
      }
   }

   public enum Status {
      PENDING,
      DOWNLOADING,
      DOWNLOAD_ERROR,
      DOWNLOAD_SUCCESS,
      FLASHING,
      FLASH_ERROR,
      FLASH_SUCCESS;
   }

   public enum StatusCategory {
      INFO,
      WARNING,
      ERROR,
      SUCCESS,
      SHORTENED_SUCCESS;
   }
}
