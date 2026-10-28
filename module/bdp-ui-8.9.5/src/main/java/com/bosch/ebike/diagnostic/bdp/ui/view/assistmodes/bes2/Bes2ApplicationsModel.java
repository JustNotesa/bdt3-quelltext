package com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes2;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadArtifact;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadProgress;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.util.DownloadTracker;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2ComponentFirmware;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2SoftwareComponentType;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan;
import com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2;
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.BikeUpdateService;
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.IbdBikeUpdateService;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateProgress;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2;
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Motor;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.optionals.OptionalsKt;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ \u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001f2\u0006\u0010#\u001a\u00020\u000fJ(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0!2\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0!0%H\u0002J$\u0010(\u001a\u0004\u0018\u00010\u000f2\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0!0%H\u0002J\b\u0010)\u001a\u00020*H\u0016J\u0010\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020 H\u0002J\u0014\u0010-\u001a\u00020 2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\"0!J\"\u0010/\u001a\u00020*2\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0!0%H\u0002J\"\u00100\u001a\u00020*2\u0018\u00101\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0!0%H\u0002J\f\u00102\u001a\u000203*\u00020\u000fH\u0002J\f\u00104\u001a\u000203*\u00020\u000fH\u0002R5\u0010\r\u001a&\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f \u0010*\u0012\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f\u0018\u00010\u000e0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R5\u0010\u0015\u001a&\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f \u0010*\u0012\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f\u0018\u00010\u000e0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0010*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d\u00a8\u00065",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes2/Bes2ApplicationsModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "duInfoService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "releaseSetService",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2;",
         "updateService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateService;",
         "ibdUpdateService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/IbdBikeUpdateService;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateService;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/IbdBikeUpdateService;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "availableApplications",
         "Ljavafx/collections/ObservableList;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2DuApplication;",
         "kotlin.jvm.PlatformType",
         "getAvailableApplications",
         "()Ljavafx/collections/ObservableList;",
         "bduFlashDriver",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2ComponentFirmware;",
         "installedApplications",
         "getInstalledApplications",
         "sharedTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;",
         "updateStatus",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;",
         "getUpdateStatus",
         "()Ljavafx/beans/property/ObjectProperty;",
         "downloadApplication",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/DownloadArtifact;",
         "application",
         "releaseSetResponse",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;",
         "getInstalledApplication",
         "startSubscriptions",
         "",
         "subscribeUpdateProgress",
         "updateProgress",
         "updateApplication",
         "artifacts",
         "updateApplications",
         "updateBduFlashDriver",
         "releaseSet",
         "isInstalledOnBike",
         "",
         "matchesBike",
         "bdp-ui"
   }
)
public final class Bes2ApplicationsModel extends BdModel {
   @NotNull
   private final Bes2MotorInformationService duInfoService;
   @NotNull
   private final ReleaseSetServiceBes2 releaseSetService;
   @NotNull
   private final BikeUpdateService updateService;
   @NotNull
   private final IbdBikeUpdateService ibdUpdateService;
   @NotNull
   private final BdPropertiesFactory propertiesFactory;
   private final TxtProperties sharedTexts;
   @Nullable
   private Bes2ComponentFirmware bduFlashDriver;
   private final ObservableList<Bes2DuApplication> installedApplications;
   private final ObservableList<Bes2DuApplication> availableApplications;
   @NotNull
   private final ObjectProperty<BikeUpdateProgress> updateStatus;

   @Inject
   private Bes2ApplicationsModel(
      Bes2MotorInformationService duInfoService,
      ReleaseSetServiceBes2 releaseSetService,
      BikeUpdateService updateService,
      IbdBikeUpdateService ibdUpdateService,
      BdPropertiesFactory propertiesFactory
   ) {
      this.duInfoService = duInfoService;
      this.releaseSetService = releaseSetService;
      this.updateService = updateService;
      this.ibdUpdateService = ibdUpdateService;
      this.propertiesFactory = propertiesFactory;
      this.sharedTexts = this.propertiesFactory.createTextProperties(TxtProperties.class);
      this.installedApplications = FXCollections.observableArrayList();
      this.availableApplications = FXCollections.observableArrayList();
      this.updateStatus = new SimpleObjectProperty<>();
   }

   public final ObservableList<Bes2DuApplication> getInstalledApplications() {
      return this.installedApplications;
   }

   public final ObservableList<Bes2DuApplication> getAvailableApplications() {
      return this.availableApplications;
   }

   @NotNull
   public final ObjectProperty<BikeUpdateProgress> getUpdateStatus() {
      return this.updateStatus;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(
         FlowKt.onEach(this.releaseSetService.getAvailableReleaseSets(), new Bes2ApplicationsModel.startSubscriptions$1(this, null)), this.getScope()
      );
   }

   private final void updateBduFlashDriver(Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>> releaseSet) {
      this.bduFlashDriver = (Bes2ComponentFirmware)releaseSet.mapRight(Bes2ApplicationsModel::updateBduFlashDriver$lambda$2).orElse(null);
   }

   private final void updateApplications(Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>> releaseSetResponse) {
      this.installedApplications.clear();
      Bes2DuApplication var10000 = this.getInstalledApplication(releaseSetResponse);
      if (var10000 != null) {
         Bes2DuApplication it = var10000;
         int $i$a$$let$Bes2ApplicationsModel$updateApplications$1 = 0;
         ObservableList var15 = this.installedApplications;
         Bes2DuApplication[] destination$iv$iv = new Bes2DuApplication[]{it};
         var15.setAll(destination$iv$iv);
      }

      Iterable $this$filter$iv = this.getAvailableApplications(releaseSetResponse);
      int $i$f$filter = 0;
      Iterable var13 = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : var13) {
         Bes2DuApplication it = (Bes2DuApplication)element$iv$iv;
         int $i$a$$filter$Bes2ApplicationsModel$updateApplications$applications$1 = 0;
         if (!this.isInstalledOnBike(it) && this.matchesBike(it)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List applications = (List)destination$iv$iv;
      this.availableApplications.setAll(applications);
   }

   private final List<Bes2DuApplication> getAvailableApplications(Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>> releaseSetResponse) {
      Object var10000 = releaseSetResponse.mapRight(Bes2ApplicationsModel::getAvailableApplications$lambda$6).orElse(CollectionsKt.emptyList());
      Intrinsics.checkNotNullExpressionValue(var10000, "releaseSetResponse.mapRi\u2026()\n    }.orElse(listOf())");
      return (List<Bes2DuApplication>)var10000;
   }

   private final boolean isInstalledOnBike(Bes2DuApplication $this$isInstalledOnBike) {
      String var10000 = this.duInfoService.getApplicationId().getValue();
      boolean var4;
      if (var10000 != null) {
         String it = var10000;
         int $i$a$$let$Bes2ApplicationsModel$isInstalledOnBike$1 = 0;
         var4 = Intrinsics.areEqual(it, $this$isInstalledOnBike.getName());
      } else {
         var4 = false;
      }

      return var4;
   }

   private final boolean matchesBike(Bes2DuApplication $this$matchesBike) {
      return this.duInfoService.getProductLine().getValue() == $this$matchesBike.getProductLine();
   }

   private final Bes2DuApplication getInstalledApplication(Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>> releaseSetResponse) {
      ObjectRef application = new ObjectRef();
      application.element = (String)this.duInfoService.getApplicationId().getValue();
      Bes2DuApplication var5;
      if ((String)application.element != null) {
         int $i$a$$let$Bes2ApplicationsModel$getInstalledApplication$1 = 0;
         Optional var10000 = this.getAvailableApplications(releaseSetResponse)
            .stream()
            .filter((Bes2DuApplication it) -> Bes2ApplicationsModel.getInstalledApplication$lambda$9$lambda$8(application, it))
            .findFirst();
         Intrinsics.checkNotNullExpressionValue(var10000, "getAvailableApplications\u2026on }\n        .findFirst()");
         String var10003 = (String)application.element;
         Semver var10004 = new Semver("0.0.0");
         String var10005 = this.sharedTexts.notAvailable().get();
         Intrinsics.checkNotNullExpressionValue(var10005, "sharedTexts.notAvailable().get()");
         List var10008 = CollectionsKt.emptyList();
         byte[] var10009 = new byte[0];
         Bes2DuProductLine var10010 = Bes2DuProductLine.UNDEFINED;
         String var10011 = this.sharedTexts.notAvailable().get();
         Intrinsics.checkNotNullExpressionValue(var10011, "sharedTexts.notAvailable().get()");
         var5 = OptionalsKt.getOrDefault(var10000, new Bes2DuApplication(var10003, var10004, var10005, "", 0, var10008, var10009, var10010, var10011));
      } else {
         var5 = null;
      }

      return var5;
   }

   @NotNull
   public final Map<SubscribableProgress, List<DownloadArtifact>> downloadApplication(@NotNull Bes2DuApplication application) {
      Intrinsics.checkNotNullParameter(application, "application");
      AbstractService.Companion.getLOGGER().info("BES2 application update - Download");
      Bes2ComponentFirmware flashDriver = this.bduFlashDriver;
      if (flashDriver == null) {
         return MapsKt.mapOf(new Pair<>(SubscribableProgress.failed(new ErrorMessage("No flash driver found")), CollectionsKt.emptyList()));
      }

      IbdUpdateComponentIdBes2 component = new IbdUpdateComponentIdBes2(Motor.INSTANCE);
      IbdVersionInfo[] result = new IbdVersionInfo[]{application, flashDriver};
      List<IbdVersionInfo> versionInfos = CollectionsKt.listOf(result);
      Map<IbdUpdateComponentId, List<DownloadProgress>> resultx =
         this.ibdUpdateService.downloadComponentArtefacts(MapsKt.mapOf(new Pair<>(component, versionInfos)));
      List<DownloadProgress> var10000 = resultx.get(component);
      List<DownloadArtifact> artifacts = CollectionsKt.emptyList();
      if (var10000 != null) {
         Iterable $this$map$iv = var10000;
         int $i$f$map = 0;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         List<DownloadArtifact> destination$iv$iv = new ArrayList<>(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            DownloadProgress it = (DownloadProgress)item$iv$iv;
            Collection<DownloadArtifact> var17 = destination$iv$iv;
            int $i$a$$map$Bes2ApplicationsModel$downloadApplication$artifacts$1 = 0;
            var17.add(it.getArtifact());
         }

         artifacts = destination$iv$iv;
      }

      if (artifacts.isEmpty()) {
         return MapsKt.mapOf(new Pair<>(SubscribableProgress.failed(new ErrorMessage("No download artifacts found")), CollectionsKt.emptyList()));
      }

      SubscribableProgress progress = new DownloadTracker().trackDownloadPercentages(resultx.get(component), true);
      return MapsKt.mapOf(new Pair<>(progress, artifacts));
   }

   @NotNull
   public final SubscribableProgress updateApplication(@NotNull List<? extends DownloadArtifact> artifacts) {
      Intrinsics.checkNotNullParameter(artifacts, "artifacts");
      AbstractService.Companion.getLOGGER().info("BES2 application update - Update");
      SubscribableProgress progress = this.updateService
         .startTransfer(artifacts, CollectionsKt.listOf(new IbdUpdateComponentIdBes2(Motor.INSTANCE)), false, true)
         .mapRight(it -> Bes2ApplicationsModel.updateApplication$lambda$11(this, it))
         .orElseGet(Bes2ApplicationsModel::updateApplication$lambda$12);
      Intrinsics.checkNotNullExpressionValue(progress, "progress");
      return progress;
   }

   private final void subscribeUpdateProgress(SubscribableProgress updateProgress) {
      FlowKt.launchIn(
         FlowKt.takeWhile(
            this.updateService.getUpdateStatus(BikeGenerationStatic.BES2), new Bes2ApplicationsModel.subscribeUpdateProgress$1(this, updateProgress, null)
         ),
         CoroutineScopeKt.plus(this.getScope(), KotlinBruecke.JobKt_Job$default(null, 1, null))
      );
   }

   private static final Bes2ComponentFirmware updateBduFlashDriver$lambda$2(List it) {
      Intrinsics.checkNotNullExpressionValue(it, "it");
      Iterable $this$filter$iv = it;
      int $i$f$flatMap = 0;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$flatMapTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         IbdUpdateReleaseSetInfoBes2 itx = (IbdUpdateReleaseSetInfoBes2)element$iv$iv;
         int $i$a$$flatMap$Bes2ApplicationsModel$updateBduFlashDriver$1$1 = 0;
         Iterable list$iv$iv = itx.getArtifacts();
         CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
      }

      $this$filter$iv = (Iterable & List)destination$iv$iv;
      $i$f$flatMap = 0;
      $this$filterTo$iv$iv = $this$filter$iv;
      destination$iv$iv = new ArrayList();
      $i$f$flatMapTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         if (element$iv$iv instanceof Bes2ComponentFirmware) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$filter$iv = (Iterable & List)destination$iv$iv;
      $i$f$flatMap = 0;
      $this$filterTo$iv$iv = $this$filter$iv;
      destination$iv$iv = new ArrayList();
      $i$f$flatMapTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         Bes2ComponentFirmware itx = (Bes2ComponentFirmware)element$iv$iv;
         int $i$a$$filter$Bes2ApplicationsModel$updateBduFlashDriver$1$2 = 0;
         if (itx.getFirmwareType() == Bes2SoftwareComponentType.FLASH_DRIVER && itx.getComponentType().isBdu()) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return CollectionsKt.firstOrNull((List<? extends Bes2ComponentFirmware>)destination$iv$iv);
   }

   private static final List getAvailableApplications$lambda$6(List it) {
      Intrinsics.checkNotNullExpressionValue(it, "it");
      Iterable $this$flatMap$iv = it;
      int $i$f$flatMap = 0;
      Iterable $this$filterIsInstanceTo$iv$iv = $this$flatMap$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$flatMapTo = 0;

      for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
         IbdUpdateReleaseSetInfoBes2 itx = (IbdUpdateReleaseSetInfoBes2)element$iv$iv;
         int $i$a$$flatMap$Bes2ApplicationsModel$getAvailableApplications$1$1 = 0;
         Iterable list$iv$iv = itx.getArtifacts();
         CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
      }

      $this$flatMap$iv = (Iterable & List)destination$iv$iv;
      $i$f$flatMap = 0;
      $this$filterIsInstanceTo$iv$iv = $this$flatMap$iv;
      destination$iv$iv = new ArrayList();
      $i$f$flatMapTo = 0;

      for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
         if (element$iv$iv instanceof Bes2DuApplication) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return (List)destination$iv$iv;
   }

   private static final boolean getInstalledApplication$lambda$9$lambda$8(ObjectRef $application, Bes2DuApplication it) {
      Intrinsics.checkNotNullParameter($application, "$application");
      return Intrinsics.areEqual(it.getName(), $application.element);
   }

   private static final SubscribableProgress updateApplication$lambda$11(Bes2ApplicationsModel this$0, UpdatePlan it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      SubscribableProgress progress = new SubscribableProgress();
      this$0.subscribeUpdateProgress(progress);
      return progress;
   }

   private static final SubscribableProgress updateApplication$lambda$12(ErrorResult it) {
      return SubscribableProgress.failed(it);
   }

   public static final void access$updateApplications(Bes2ApplicationsModel $this, Either releaseSetResponse) {
      $this.updateApplications(releaseSetResponse);
   }

   public static final void access$updateBduFlashDriver(Bes2ApplicationsModel $this, Either releaseSet) {
      $this.updateBduFlashDriver(releaseSet);
   }

   @DebugMetadata(
      f = "Bes2ApplicationsModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes2.Bes2ApplicationsModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;"
      }
   )
   static final class startSubscriptions$1
      extends SuspendLambda
      implements Function2<Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2ApplicationsModel this$0;

      startSubscriptions$1(Bes2ApplicationsModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Either it = (Either)this.L$0;
               Bes2ApplicationsModel.access$updateApplications(this.this$0, it);
               Bes2ApplicationsModel.access$updateBduFlashDriver(this.this$0, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2ApplicationsModel.startSubscriptions$1 var3 = new Bes2ApplicationsModel.startSubscriptions$1(this.this$0, $completion);
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(@NotNull Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>> p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2ApplicationsModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2ApplicationsModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes2.Bes2ApplicationsModel$subscribeUpdateProgress$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;"}
   )
   static final class subscribeUpdateProgress$1 extends SuspendLambda implements Function2<BikeUpdateProgress, Continuation<? super Boolean>, Object> {
      int label;
      Object L$0;
      final Bes2ApplicationsModel this$0;
      final SubscribableProgress $updateProgress;

      subscribeUpdateProgress$1(Bes2ApplicationsModel $receiver, SubscribableProgress $updateProgress, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$updateProgress = $updateProgress;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeUpdateProgress it = (BikeUpdateProgress)this.L$0;
               this.this$0.getUpdateStatus().set(it);
               this.$updateProgress.setProgress(it.getOverallProgress());
               BikeUpdateResult var10000 = it.getUpdateFinished();
               if (var10000 != null) {
                  BikeUpdateResult var3 = var10000;
                  SubscribableProgress var4 = this.$updateProgress;
                  BikeUpdateResult result = var3;
                  int $i$a$$let$Bes2ApplicationsModel$subscribeUpdateProgress$1$1 = 0;
                  if (result.getReason() == BikeUpdateFinishedReason.ALL_OK) {
                     var4.setCompleted(true);
                  } else {
                     var4.setAbortedReason(new ErrorMessage(result.getReason().name()));
                  }
               }

               return Boxing.boxBoolean(it.getUpdateFinished() == null);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2ApplicationsModel.subscribeUpdateProgress$1 var3 = new Bes2ApplicationsModel.subscribeUpdateProgress$1(
            this.this$0, this.$updateProgress, $completion
         );
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(@NotNull BikeUpdateProgress p1, @Nullable Continuation<? super Boolean> p2) {
         return ((Bes2ApplicationsModel.subscribeUpdateProgress$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
