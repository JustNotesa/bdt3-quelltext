package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadArtifact;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadProgress;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.InstallationReportRequest.Status;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateComponentInfo;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateResultInfo;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan;
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.BikeUpdateBikeInformationService;
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.BikeUpdateService;
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.IbdBikeUpdateService;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateInstallationReport;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateProgress;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes3;
import com.bosch.ebike.diagnostic.feature.softwareupdate.SoftwareUpdateResultService;
import com.google.inject.Inject;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 <2\u00020\u0001:\u0001<B'\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ/\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\u0002\u0010\u0017J/\u0010\r\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0002\u00a2\u0006\u0002\u0010\u001bJ2\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001d2\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001f0\u001dJ\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001eJ\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001fJ\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*J-\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020-2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010.J,\u0010/\u001a\u0004\u0018\u0001002\f\u00101\u001a\b\u0012\u0004\u0012\u0002020\u001f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001f2\u0006\u00104\u001a\u00020\u0016J\b\u00105\u001a\u00020\u000eH\u0016J\"\u00106\u001a\u00020(2\u0006\u0010%\u001a\u00020\u001e2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u000e08J\"\u0010:\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020-2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u000e08R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006=",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "bikeUpdateService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateService;",
         "ibdBikeUpdateService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/IbdBikeUpdateService;",
         "softwareUpdateResultService",
         "Lcom/bosch/ebike/diagnostic/feature/softwareupdate/SoftwareUpdateResultService;",
         "ibdBikeUpdateBikeInformationService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateBikeInformationService;",
         "(Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateService;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/IbdBikeUpdateService;Lcom/bosch/ebike/diagnostic/feature/softwareupdate/SoftwareUpdateResultService;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateBikeInformationService;)V",
         "otherSubscriptions",
         "Lkotlinx/coroutines/CompletableJob;",
         "createSoftwareUpdateResult",
         "",
         "updateSet",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
         "status",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest$Status;",
         "odometer",
         "",
         "forcedUpdate",
         "",
         "(Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest$Status;Ljava/lang/Long;Z)V",
         "samegradeAllowed",
         "overallState",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;",
         "(Ljava/lang/Long;ZLcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;)V",
         "downloadComponentArtefacts",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/DownloadProgress;",
         "componentsUpdateInfos",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo;",
         "getFallbackType",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE;",
         "component",
         "getUpdateableComponents",
         "reportInstallationResult",
         "Lkotlinx/coroutines/Job;",
         "report",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateInstallationReport;",
         "reportUpdateWhenComplete",
         "forGeneration",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGenerationStatic;",
         "(Lcom/bosch/ebike/diagnostic/common/common/data/BikeGenerationStatic;Ljava/lang/Long;ZLcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;)V",
         "startTransfer",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;",
         "allUpdateFiles",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/DownloadArtifact;",
         "involvedComponents",
         "forceFlash",
         "stopSubscriptions",
         "subscribeToComponentInfos",
         "callback",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;",
         "subscribeToUpdateState",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;",
         "Companion",
         "bdp-ui"
   }
)
public final class ComponentUpdateStepModel extends BdModel {
   @NotNull
   public static final ComponentUpdateStepModel.Companion Companion = new ComponentUpdateStepModel.Companion(null);
   @NotNull
   private final BikeUpdateService bikeUpdateService;
   @NotNull
   private final IbdBikeUpdateService ibdBikeUpdateService;
   @NotNull
   private final SoftwareUpdateResultService softwareUpdateResultService;
   @NotNull
   private final BikeUpdateBikeInformationService ibdBikeUpdateBikeInformationService;
   @NotNull
   private final CompletableJob otherSubscriptions;
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentUpdateStepModel.class);

   @Inject
   private ComponentUpdateStepModel(
      BikeUpdateService bikeUpdateService,
      IbdBikeUpdateService ibdBikeUpdateService,
      SoftwareUpdateResultService softwareUpdateResultService,
      BikeUpdateBikeInformationService ibdBikeUpdateBikeInformationService
   ) {
      this.bikeUpdateService = bikeUpdateService;
      this.ibdBikeUpdateService = ibdBikeUpdateService;
      this.softwareUpdateResultService = softwareUpdateResultService;
      this.ibdBikeUpdateBikeInformationService = ibdBikeUpdateBikeInformationService;
      this.otherSubscriptions = KotlinBruecke.JobKt_Job$default(null, 1, null);
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      KotlinBruecke.JobKt_cancelChildren$default(this.otherSubscriptions, null, 1, null);
   }

   @NotNull
   public final List<IbdUpdateComponentId> getUpdateableComponents() {
      return this.ibdBikeUpdateBikeInformationService.getUpdatableComponents();
   }

   @NotNull
   public final Job subscribeToComponentInfos(@NotNull IbdUpdateComponentId component, @NotNull Function1<? super BikeUpdateComponentInfo, Unit> callback) {
      Intrinsics.checkNotNullParameter(component, "component");
      Intrinsics.checkNotNullParameter(callback, "callback");
      return KotlinBruecke.BuildersKt_launch$default(
         this.getScope(),
         this.getJavaFx().plus(this.otherSubscriptions),
         null,
         new ComponentUpdateStepModel.subscribeToComponentInfos$1(this, component, callback, null),
         2,
         null
      );
   }

   public final void subscribeToUpdateState(@NotNull BikeGenerationStatic forGeneration, @NotNull Function1<? super BikeUpdateProgress, Unit> callback) {
      Intrinsics.checkNotNullParameter(forGeneration, "forGeneration");
      Intrinsics.checkNotNullParameter(callback, "callback");
      KotlinBruecke.BuildersKt_launch$default(
         this.getScope(),
         this.getJavaFx().plus(this.otherSubscriptions),
         null,
         new ComponentUpdateStepModel.subscribeToUpdateState$1(this, forGeneration, callback, null),
         2,
         null
      );
   }

   @NotNull
   public final Map<IbdUpdateComponentId, List<DownloadProgress>> downloadComponentArtefacts(
      @NotNull Map<IbdUpdateComponentId, ? extends List<? extends IbdVersionInfo>> componentsUpdateInfos
   ) {
      Intrinsics.checkNotNullParameter(componentsUpdateInfos, "componentsUpdateInfos");
      return this.ibdBikeUpdateService.downloadComponentArtefacts(componentsUpdateInfos);
   }

   public final void createSoftwareUpdateResult(
      @NotNull IbdUpdateReleaseSetInfo updateSet, @Nullable Status status, @Nullable Long odometer, boolean forcedUpdate
   ) {
      Intrinsics.checkNotNullParameter(updateSet, "updateSet");
      LOGGER.info("Creating software update result from updateSet: {}", updateSet);
      this.softwareUpdateResultService.createSoftwareUpdateResult(updateSet, new BikeUpdateResultInfo(status, odometer, forcedUpdate));
   }

   @NotNull
   public final Job reportInstallationResult(@NotNull BikeUpdateInstallationReport report) {
      Intrinsics.checkNotNullParameter(report, "report");
      return KotlinBruecke.BuildersKt_launch$default(
         this.getScope(), this.getIo(), null, new ComponentUpdateStepModel.reportInstallationResult$1(this, report, null), 2, null
      );
   }

   @Nullable
   public final UpdatePlan startTransfer(
      @NotNull List<? extends DownloadArtifact> allUpdateFiles, @NotNull List<? extends IbdUpdateComponentId> involvedComponents, boolean forceFlash
   ) {
      Intrinsics.checkNotNullParameter(allUpdateFiles, "allUpdateFiles");
      Intrinsics.checkNotNullParameter(involvedComponents, "involvedComponents");
      return (UpdatePlan)BikeUpdateService.startTransfer$default(this.bikeUpdateService, allUpdateFiles, involvedComponents, forceFlash, false, 8, null)
         .observeLeft(EitherUtils.log(LOGGER, "Error starting transfer"))
         .orElse(null);
   }

   @NotNull
   public final TYPE getFallbackType(@NotNull IbdUpdateComponentId component) {
      Intrinsics.checkNotNullParameter(component, "component");
      return this.ibdBikeUpdateBikeInformationService.getFallbackType(component);
   }

   public final void reportUpdateWhenComplete(
      @NotNull BikeGenerationStatic forGeneration, @Nullable Long odometer, boolean samegradeAllowed, @NotNull IbdUpdateReleaseSetInfo updateSet
   ) {
      Intrinsics.checkNotNullParameter(forGeneration, "forGeneration");
      Intrinsics.checkNotNullParameter(updateSet, "updateSet");
      FlowKt.launchIn(
         FlowKt.takeWhile(
            this.bikeUpdateService.getUpdateStatus(forGeneration),
            new ComponentUpdateStepModel.reportUpdateWhenComplete$1(this, odometer, samegradeAllowed, updateSet, null)
         ),
         this.getScope()
      );
      this.ibdBikeUpdateService.reportUpdateWhenComplete(updateSet);
   }

   private final void createSoftwareUpdateResult(Long odometer, boolean samegradeAllowed, IbdUpdateReleaseSetInfo updateSet, BikeUpdateResult overallState) {
      if (updateSet instanceof IbdUpdateReleaseSetInfoBes3) {
         switch (ComponentUpdateStepModel.WhenMappings.$EnumSwitchMapping$0[overallState.getReason().ordinal()]) {
            case 1:
               this.createSoftwareUpdateResult(updateSet, Status.iNSTALLATIONSUCCESSFUL, odometer, samegradeAllowed);
               break;
            case 2:
            case 3:
            case 4:
            case 5:
               this.createSoftwareUpdateResult(updateSet, Status.iNSTALLATIONERRORPRECONDITIONS, odometer, samegradeAllowed);
               break;
            case 6:
               this.createSoftwareUpdateResult(updateSet, Status.tRANSFERFAILED, odometer, samegradeAllowed);
               break;
            case 7:
               this.createSoftwareUpdateResult(updateSet, null, odometer, samegradeAllowed);
         }
      }
   }

   public static final BikeUpdateBikeInformationService access$getIbdBikeUpdateBikeInformationService$p(ComponentUpdateStepModel $this) {
      return $this.ibdBikeUpdateBikeInformationService;
   }

   public static final BikeUpdateService access$getBikeUpdateService$p(ComponentUpdateStepModel $this) {
      return $this.bikeUpdateService;
   }

   public static final IbdBikeUpdateService access$getIbdBikeUpdateService$p(ComponentUpdateStepModel $this) {
      return $this.ibdBikeUpdateService;
   }

   public static final void access$createSoftwareUpdateResult(
      ComponentUpdateStepModel $this, Long odometer, boolean samegradeAllowed, IbdUpdateReleaseSetInfo updateSet, BikeUpdateResult overallState
   ) {
      $this.createSoftwareUpdateResult(odometer, samegradeAllowed, updateSet, overallState);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updateview/ComponentUpdateStepModel$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "ComponentUpdateStepModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview.ComponentUpdateStepModel$reportInstallationResult$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class reportInstallationResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final ComponentUpdateStepModel this$0;
      final BikeUpdateInstallationReport $report;

      reportInstallationResult$1(ComponentUpdateStepModel $receiver, BikeUpdateInstallationReport $report, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$report = $report;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               ComponentUpdateStepModel.access$getIbdBikeUpdateService$p(this.this$0).reportInstallationResult(this.$report);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new ComponentUpdateStepModel.reportInstallationResult$1(this.this$0, this.$report, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((ComponentUpdateStepModel.reportInstallationResult$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ComponentUpdateStepModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview.ComponentUpdateStepModel$reportUpdateWhenComplete$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "softwareUpdateStatus", "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;"}
   )
   static final class reportUpdateWhenComplete$1 extends SuspendLambda implements Function2<BikeUpdateProgress, Continuation<? super Boolean>, Object> {
      int label;
      Object L$0;
      final ComponentUpdateStepModel this$0;
      final Long $odometer;
      final boolean $samegradeAllowed;
      final IbdUpdateReleaseSetInfo $updateSet;

      reportUpdateWhenComplete$1(
         ComponentUpdateStepModel $receiver, Long $odometer, boolean $samegradeAllowed, IbdUpdateReleaseSetInfo $updateSet, Continuation $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$odometer = $odometer;
         this.$samegradeAllowed = $samegradeAllowed;
         this.$updateSet = $updateSet;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeUpdateProgress softwareUpdateStatus = (BikeUpdateProgress)this.L$0;
               BikeUpdateResult updateFinished = softwareUpdateStatus.getUpdateFinished();
               if (updateFinished != null) {
                  BikeUpdateResult updateFinishedValue = updateFinished;
                  ComponentUpdateStepModel service = this.this$0;
                  Long odometer = this.$odometer;
                  boolean samegradeAllowed = this.$samegradeAllowed;
                  IbdUpdateReleaseSetInfo updateSet = this.$updateSet;
                  BikeUpdateResult overallState = updateFinishedValue;
                  ComponentUpdateStepModel.access$createSoftwareUpdateResult(service, odometer, samegradeAllowed, updateSet, overallState);
                  updateFinished = updateFinishedValue;
               } else {
                  updateFinished = null;
               }

               BikeUpdateResult softwareUpdateDone = updateFinished;
               return Boxing.boxBoolean(softwareUpdateDone == null);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ComponentUpdateStepModel.reportUpdateWhenComplete$1 continuation = new ComponentUpdateStepModel.reportUpdateWhenComplete$1(
            this.this$0, this.$odometer, this.$samegradeAllowed, this.$updateSet, $completion
         );
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BikeUpdateProgress p1, @Nullable Continuation<? super Boolean> p2) {
         return ((ComponentUpdateStepModel.reportUpdateWhenComplete$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ComponentUpdateStepModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview.ComponentUpdateStepModel$subscribeToComponentInfos$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class subscribeToComponentInfos$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final ComponentUpdateStepModel this$0;
      final IbdUpdateComponentId $component;
      final Function1<BikeUpdateComponentInfo, Unit> $callback;

      subscribeToComponentInfos$1(ComponentUpdateStepModel $receiver, IbdUpdateComponentId $component, Function1 $callback, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$component = $component;
         this.$callback = $callback;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               FlowKt.launchIn(
                  FlowKt.onEach(
                     ComponentUpdateStepModel.access$getIbdBikeUpdateBikeInformationService$p(this.this$0).getComponentInfo(this.$component),
                     new ComponentUpdateStepModel.subscribeToComponentInfos$1.$1(this.$callback)
                  ),
                  $this$launch
               );
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ComponentUpdateStepModel.subscribeToComponentInfos$1 continuation = new ComponentUpdateStepModel.subscribeToComponentInfos$1(
            this.this$0, this.$component, this.$callback, $completion
         );
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((ComponentUpdateStepModel.subscribeToComponentInfos$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final Object invokeSuspend$suspendConversion0(
         Function1 $this$invokeSuspend_u24suspendConversion0, BikeUpdateComponentInfo p0, Continuation $completion
      ) {
         $this$invokeSuspend_u24suspendConversion0.invoke(p0);
         return Unit.INSTANCE;
      }

      public static final Object access$invokeSuspend$suspendConversion0(Function1 $receiver, BikeUpdateComponentInfo p0, Continuation $completion) {
         return invokeSuspend$suspendConversion0($receiver, p0, $completion);
      }

      // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz auf invokeSuspend$suspendConversion0
      // (Original: ComponentUpdateStepModel$subscribeToComponentInfos$1$$1)
      static final class $1 extends FunctionReferenceImpl implements Function2, SuspendFunction {
         $1(Object $receiver) {
            super(
               2,
               $receiver,
               Intrinsics.Kotlin.class,
               "suspendConversion0",
               "invokeSuspend$suspendConversion0(Lkotlin/jvm/functions/Function1;Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
               0
            );
         }

         @Nullable
         public final Object invoke(@NotNull BikeUpdateComponentInfo p1, @Nullable Continuation<? super Unit> p2) {
            return ComponentUpdateStepModel.subscribeToComponentInfos$1.access$invokeSuspend$suspendConversion0((Function1)this.receiver, p1, p2);
         }

         // Brücke wie im Original-Bytecode (invoke(Object,Object))
         @Override
         public Object invoke(Object p1, Object p2) {
            return this.invoke((BikeUpdateComponentInfo)p1, (Continuation<? super Unit>)p2);
         }
      }
   }

   @DebugMetadata(
      f = "ComponentUpdateStepModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview.ComponentUpdateStepModel$subscribeToUpdateState$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class subscribeToUpdateState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final ComponentUpdateStepModel this$0;
      final BikeGenerationStatic $forGeneration;
      final Function1<BikeUpdateProgress, Unit> $callback;

      subscribeToUpdateState$1(ComponentUpdateStepModel $receiver, BikeGenerationStatic $forGeneration, Function1 $callback, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$forGeneration = $forGeneration;
         this.$callback = $callback;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               FlowKt.launchIn(
                  FlowKt.onEach(
                     ComponentUpdateStepModel.access$getBikeUpdateService$p(this.this$0).getUpdateStatus(this.$forGeneration),
                     new ComponentUpdateStepModel.subscribeToUpdateState$1.$1(this.$callback)
                  ),
                  $this$launch
               );
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ComponentUpdateStepModel.subscribeToUpdateState$1 continuation = new ComponentUpdateStepModel.subscribeToUpdateState$1(
            this.this$0, this.$forGeneration, this.$callback, $completion
         );
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((ComponentUpdateStepModel.subscribeToUpdateState$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final Object invokeSuspend$suspendConversion0(
         Function1 $this$invokeSuspend_u24suspendConversion0, BikeUpdateProgress p0, Continuation $completion
      ) {
         $this$invokeSuspend_u24suspendConversion0.invoke(p0);
         return Unit.INSTANCE;
      }

      public static final Object access$invokeSuspend$suspendConversion0(Function1 $receiver, BikeUpdateProgress p0, Continuation $completion) {
         return invokeSuspend$suspendConversion0($receiver, p0, $completion);
      }

      // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz auf invokeSuspend$suspendConversion0
      // (Original: ComponentUpdateStepModel$subscribeToUpdateState$1$$1)
      static final class $1 extends FunctionReferenceImpl implements Function2, SuspendFunction {
         $1(Object $receiver) {
            super(
               2,
               $receiver,
               Intrinsics.Kotlin.class,
               "suspendConversion0",
               "invokeSuspend$suspendConversion0(Lkotlin/jvm/functions/Function1;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
               0
            );
         }

         @Nullable
         public final Object invoke(@NotNull BikeUpdateProgress p1, @Nullable Continuation<? super Unit> p2) {
            return ComponentUpdateStepModel.subscribeToUpdateState$1.access$invokeSuspend$suspendConversion0((Function1)this.receiver, p1, p2);
         }

         // Brücke wie im Original-Bytecode (invoke(Object,Object))
         @Override
         public Object invoke(Object p1, Object p2) {
            return this.invoke((BikeUpdateProgress)p1, (Continuation<? super Unit>)p2);
         }
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[BikeUpdateResult.BikeUpdateFinishedReason.values().length];
         enumSwitchMapping[BikeUpdateResult.BikeUpdateFinishedReason.ALL_OK.ordinal()] = 1;
         enumSwitchMapping[BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BRC_CHARGE.ordinal()] = 2;
         enumSwitchMapping[BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BBP1_CHARGE.ordinal()] = 3;
         enumSwitchMapping[BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BBP2_CHARGE.ordinal()] = 4;
         enumSwitchMapping[BikeUpdateResult.BikeUpdateFinishedReason.ERROR_COMPONENT_DISCONNECTED.ordinal()] = 5;
         enumSwitchMapping[BikeUpdateResult.BikeUpdateFinishedReason.ERROR_TRANSFER_FAILED.ordinal()] = 6;
         enumSwitchMapping[BikeUpdateResult.BikeUpdateFinishedReason.OTHER_ERROR.ordinal()] = 7;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
