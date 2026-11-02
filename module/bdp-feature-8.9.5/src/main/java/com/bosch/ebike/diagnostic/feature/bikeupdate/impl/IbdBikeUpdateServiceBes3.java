package com.bosch.ebike.diagnostic.feature.bikeupdate.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes3IbdUpdateFacade;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes3InstallationResultStatus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.InstallationReportRequest;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateInstallationReport;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes3;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BrcAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.BatteryOne;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.BatteryThree;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.BatteryTwo;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.ConnectModule;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.Display;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.Motor;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.RemoteControl;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateComponentProgress;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateComponentStatus;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateProgress;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0000\u00a2\u0006\u0002\b\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0014J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\"\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/IbdBikeUpdateServiceBes3;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "brcAdapter",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;",
         "bes3IbdUpdateFacade",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes3IbdUpdateFacade;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes3IbdUpdateFacade;)V",
         "lastNonNullBrcUpdateStatus",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;",
         "brcResultToOverallResult",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes3IbdUpdateInstallationResultStatus;",
         "",
         "status",
         "brcResultToOverallResult$bdp_feature",
         "doInit",
         "",
         "reportInstallationResult",
         "report",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateInstallationReport$Bes3BikeUpdateInstallationReport;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "updateSet",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;",
         "overallState",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;",
         "Companion",
         "bdp-feature"
   }
)
public final class IbdBikeUpdateServiceBes3 extends AbstractService {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;

      static {
         int[] overallStateMapping = new int[com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3OverallUpdateState.values().length];
         overallStateMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3OverallUpdateState.SYSTEM_UPDATE_FINISHED_SUCCESSFULLY.ordinal()] = 1;
         overallStateMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3OverallUpdateState.SYSTEM_UPDATE_FINISHED_ERROR.ordinal()] = 2;
         $EnumSwitchMapping$0 = overallStateMapping;
         int[] finishedReasonMapping = new int[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.values().length];
         finishedReasonMapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ALL_OK.ordinal()] = 1;
         finishedReasonMapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BRC_CHARGE.ordinal()] = 2;
         finishedReasonMapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BBP1_CHARGE.ordinal()] = 3;
         finishedReasonMapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BBP2_CHARGE.ordinal()] = 4;
         finishedReasonMapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_COMPONENT_DISCONNECTED.ordinal()] = 5;
         finishedReasonMapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_TRANSFER_FAILED.ordinal()] = 6;
         finishedReasonMapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.OTHER_ERROR.ordinal()] = 7;
         $EnumSwitchMapping$1 = finishedReasonMapping;
      }
   }

   @NotNull
   public static final IbdBikeUpdateServiceBes3.Companion Companion = new IbdBikeUpdateServiceBes3.Companion(null);
   @NotNull
   private final Bes3BrcAdapter brcAdapter;
   @NotNull
   private final Bes3IbdUpdateFacade bes3IbdUpdateFacade;
   @Nullable
   private Bes3BikeUpdateProgress lastNonNullBrcUpdateStatus;
   private static final Logger LOGGER = LoggerFactory.getLogger(IbdBikeUpdateServiceBes3.class);

   @Inject
   private IbdBikeUpdateServiceBes3(Bes3BrcAdapter brcAdapter, Bes3IbdUpdateFacade bes3IbdUpdateFacade) {
      super(CollectionsKt.listOf(new IService[]{brcAdapter, bes3IbdUpdateFacade}));
      this.brcAdapter = brcAdapter;
      this.bes3IbdUpdateFacade = bes3IbdUpdateFacade;
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.filterNotNull(this.brcAdapter.getSoftwareUpdateStatus()), new IbdBikeUpdateServiceBes3.doInit$1(this, null)), this.getScope()
      );
   }

   public final void reportInstallationResult(@NotNull BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport report) {
      Intrinsics.checkNotNullParameter(report, "report");
      IbdUpdateReleaseSetInfoBes3 updateSet = report.component1();
      Bes3IbdUpdateInstallationResultStatus status = report.component2();
      String msg = report.component3();
      LOGGER.info("Reporting installation status {}: {}", status, msg);
      Bes3InstallationResultStatus installationResultStatusRaw;
      if (status != null) {
         installationResultStatusRaw = new Bes3InstallationResultStatus(updateSet.getReleaseSet(), status, msg, this.lastNonNullBrcUpdateStatus);
      } else {
         Pair overallResult = this.brcResultToOverallResult$bdp_feature(this.lastNonNullBrcUpdateStatus);
         Bes3IbdUpdateInstallationResultStatus status1 = (Bes3IbdUpdateInstallationResultStatus)overallResult.component1();
         String msg1 = (String)overallResult.component2();
         installationResultStatusRaw = new Bes3InstallationResultStatus(updateSet.getReleaseSet(), status1, msg1, this.lastNonNullBrcUpdateStatus);
      }

      Bes3InstallationResultStatus installationResultStatus = installationResultStatusRaw;
      this.bes3IbdUpdateFacade
         .reportInstallationResult(installationResultStatus)
         .handle(EitherUtils.log(LOGGER, "Error reporting installation result: {}"), IbdBikeUpdateServiceBes3::reportInstallationResult$lambda$0);
   }

   @NotNull
   public final Pair<Bes3IbdUpdateInstallationResultStatus, String> brcResultToOverallResult$bdp_feature(@Nullable Bes3BikeUpdateProgress status) {
      if (status == null) {
         return TuplesKt.to(Bes3IbdUpdateInstallationResultStatus.ERROR_GENERAL, null);
      }

      return switch (IbdBikeUpdateServiceBes3.WhenMappings.$EnumSwitchMapping$0[status.getOverallState().ordinal()]) {
         case 1 -> TuplesKt.to(Bes3IbdUpdateInstallationResultStatus.SUCCESSFUL, null);
         case 2 -> {
            Iterable $this$filter$iv = status.getProgressPerComponent().entrySet();
            Iterable $this$filterTo$iv$iv = $this$filter$iv;
            var destination$iv$iv = new ArrayList();

            for (Object element$iv$iv : $this$filterTo$iv$iv) {
               Entry it = (Entry)element$iv$iv;
               if (((Bes3BikeUpdateComponentProgress)it.getValue()).getState() == Bes3BikeUpdateComponentStatus.UPDATE_FINISHED_ERROR) {
                  destination$iv$iv.add(element$iv$iv);
               }
            }

            Entry firstErrorEntry = CollectionsKt.firstOrNull((List<? extends Entry>)destination$iv$iv);
            if (firstErrorEntry != null) {
               Entry errorEntry = firstErrorEntry;
               Bes3Component errorneousComponent = (Bes3Component)errorEntry.getKey();
               Bes3BikeUpdateComponentProgress errorneousState = (Bes3BikeUpdateComponentProgress)errorEntry.getValue();
               Bes3Component component = errorneousComponent;
               Bes3IbdUpdateInstallationResultStatus errorResultRaw;
               if (Intrinsics.areEqual(component, AntiLockBrakeSystem.INSTANCE)) {
                  errorResultRaw = Bes3IbdUpdateInstallationResultStatus.BAS_FAILED;
               } else if (Intrinsics.areEqual(component, BatteryOne.INSTANCE)) {
                  errorResultRaw = Bes3IbdUpdateInstallationResultStatus.BBP1_FAILED;
               } else if (Intrinsics.areEqual(component, BatteryThree.INSTANCE)) {
                  errorResultRaw = Bes3IbdUpdateInstallationResultStatus.BBP3_FAILED;
               } else if (Intrinsics.areEqual(component, BatteryTwo.INSTANCE)) {
                  errorResultRaw = Bes3IbdUpdateInstallationResultStatus.BBP2_FAILED;
               } else if (Intrinsics.areEqual(component, ConnectModule.INSTANCE)) {
                  errorResultRaw = Bes3IbdUpdateInstallationResultStatus.BCM_FAILED;
               } else if (Intrinsics.areEqual(component, Display.INSTANCE)) {
                  errorResultRaw = Bes3IbdUpdateInstallationResultStatus.BHU_FAILED;
               } else if (Intrinsics.areEqual(component, Motor.INSTANCE)) {
                  errorResultRaw = Bes3IbdUpdateInstallationResultStatus.BDU_FAILED;
               } else {
                  if (!Intrinsics.areEqual(component, RemoteControl.INSTANCE)) {
                     throw new NoWhenBranchMatchedException();
                  }

                  errorResultRaw = Bes3IbdUpdateInstallationResultStatus.BRC_FAILED;
               }

               Bes3IbdUpdateInstallationResultStatus errorResult = errorResultRaw;
               Pair errorResultPair = TuplesKt.to(errorResult, errorneousState.getErrorMessage());
               if (errorResultPair != null) {
                  yield errorResultPair;
               }
            }

            yield TuplesKt.to(Bes3IbdUpdateInstallationResultStatus.ERROR_GENERAL, null);
         }
         default -> TuplesKt.to(Bes3IbdUpdateInstallationResultStatus.ERROR_GENERAL, null);
      };
   }

   @NotNull
   public final Either<ErrorResult, Unit> reportInstallationResult(@NotNull IbdUpdateReleaseSetInfoBes3 updateSet, @NotNull BikeUpdateResult overallState) {
      Intrinsics.checkNotNullParameter(updateSet, "updateSet");
      Intrinsics.checkNotNullParameter(overallState, "overallState");
      AbstractService this_$iv = this;

      Either result;
      try {

         BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport report = switch (IbdBikeUpdateServiceBes3.WhenMappings.$EnumSwitchMapping$1[overallState.getReason()
            .ordinal()]) {
            case 1 -> new BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport(updateSet, Bes3IbdUpdateInstallationResultStatus.SUCCESSFUL, null);
            case 2, 3, 4, 5 -> {
               String msg = overallState.getReason().name();
               yield new BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport(
                  updateSet, Bes3IbdUpdateInstallationResultStatus.ERROR_PRECONDITIONS, msg
               );
            }
            case 6 -> {
               String msg = overallState.getReason().name();
               yield new BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport(
                  updateSet, Bes3IbdUpdateInstallationResultStatus.ERROR_TRANSFER_FAILED, msg
               );
            }
            case 7 -> new BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport(updateSet, null, null);
            default -> throw new NoWhenBranchMatchedException();
         };
         this.reportInstallationResult(report);
         Either rightResult = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(actual())");
         result = rightResult;
      } catch (Throwable e$iv$iv) {
         // Der Original-Bytecode hat hier je einen Exception-Tabellen-Eintrag fuer
         // InterruptedException und fuer Throwable; im Rumpf wird aber nichts
         // InterruptedException werfen (Kotlin kennt keine gepruefften Ausnahmen).
         // Daher wird der InterruptedException-Zweig ueber eine instanceof-Pruefung
         // gebildet - gleiche Reihenfolge, gleiche Log-Texte, gleiches Ergebnis.
         if (e$iv$iv instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String msg$iv$iv = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
            Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
            Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            result = interruptedResult;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
            Either exceptionResult = Either.left(new ExceptionThrown(e$iv$iv));
            Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            result = exceptionResult;
         }
      }

      return result;
   }

   private static final void reportInstallationResult$lambda$0(InstallationReportRequest it) {
      LOGGER.info("Successfully reported installation result");
   }

   public static final void access$setLastNonNullBrcUpdateStatus$p(IbdBikeUpdateServiceBes3 $this, Bes3BikeUpdateProgress $set$$$) {
      $this.lastNonNullBrcUpdateStatus = $set$$$;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/IbdBikeUpdateServiceBes3$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-feature"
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
      f = "IbdBikeUpdateServiceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.IbdBikeUpdateServiceBes3$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<Bes3BikeUpdateProgress, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final IbdBikeUpdateServiceBes3 this$0;

      doInit$1(IbdBikeUpdateServiceBes3 $receiver, Continuation $completion) {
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
               Bes3BikeUpdateProgress it = (Bes3BikeUpdateProgress)this.L$0;
               IbdBikeUpdateServiceBes3.access$setLastNonNullBrcUpdateStatus$p(this.this$0, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         IbdBikeUpdateServiceBes3.doInit$1 continuation = new IbdBikeUpdateServiceBes3.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull Bes3BikeUpdateProgress p1, @Nullable Continuation<? super Unit> p2) {
         return ((IbdBikeUpdateServiceBes3.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
