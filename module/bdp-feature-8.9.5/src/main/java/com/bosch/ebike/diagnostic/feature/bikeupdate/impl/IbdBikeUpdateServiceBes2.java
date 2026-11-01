package com.bosch.ebike.diagnostic.feature.bikeupdate.impl;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2BikeComponent;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateFacade;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateComponentProgress;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateComponentStatus;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateInstallationReport;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateProgress;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2;
import com.bosch.ebike.diagnostic.service.bes2.Bes2AbsInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2CombiningBikeService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.ABS;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.BatteryOne;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.BatteryTwo;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Display;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Motor;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(BK\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J5\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00130\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001fJ'\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0!H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010%J\f\u0010&\u001a\u00020'*\u00020\u001cH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006)",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/IbdBikeUpdateServiceBes2;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2CombiningBikeService;",
         "display",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "battery1",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "battery2",
         "abs",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;",
         "releaseSetService",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2;",
         "ibdUpdateFacade",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2IbdUpdateFacade;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2IbdUpdateFacade;)V",
         "doInit",
         "",
         "reportInstallationResult",
         "report",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateInstallationReport$Bes2BikeUpdateInstallationReport;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "updateSet",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;",
         "softwareUpdateStatus",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;",
         "overallState",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;",
         "(Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "waitForBikeData",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponent;",
         "expectedComponents",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getFailedComponent",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2IbdUpdateInstallationResultStatus;",
         "Companion",
         "bdp-feature"
   }
)
public final class IbdBikeUpdateServiceBes2 extends Bes2CombiningBikeService {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.values().length];
         var0[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ALL_OK.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BRC_CHARGE.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BBP1_CHARGE.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BBP2_CHARGE.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_COMPONENT_DISCONNECTED.ordinal()] = 5;
         var0[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_TRANSFER_FAILED.ordinal()] = 6;
         var0[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.OTHER_ERROR.ordinal()] = 7;
         $EnumSwitchMapping$0 = var0;
      }
   }

   @NotNull
   public static final IbdBikeUpdateServiceBes2.Companion Companion = new IbdBikeUpdateServiceBes2.Companion(null);
   @NotNull
   private final Bes2BikeInformationService bike;
   @NotNull
   private final ReleaseSetServiceBes2 releaseSetService;
   @NotNull
   private final Bes2IbdUpdateFacade ibdUpdateFacade;
   private static final long TIMEOUT_GET_BIKE_DATA = 10000L;

   @Inject
   private IbdBikeUpdateServiceBes2(
      Bes2DisplayInformationService display,
      Bes2MotorInformationService motor,
      @Named("BBP1") Bes2BatteryInformationService battery1,
      @Named("BBP2") Bes2BatteryInformationService battery2,
      Bes2AbsInformationService abs,
      Bes2BikeInformationService bike,
      ReleaseSetServiceBes2 releaseSetService,
      Bes2IbdUpdateFacade ibdUpdateFacade
   ) {
      super(CollectionsKt.listOf(new IService[]{bike, releaseSetService, ibdUpdateFacade}), display, motor, battery1, battery2, abs);
      this.bike = bike;
      this.releaseSetService = releaseSetService;
      this.ibdUpdateFacade = ibdUpdateFacade;
   }

   @Override
   protected void doInit() {
   }

   public final void reportInstallationResult(@NotNull BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport report) {
      Intrinsics.checkNotNullParameter(report, "report");
      this.ibdUpdateFacade
         .reportInstallationResult(
            report.getUpdateSet().getBikeInfos(),
            report.getUpdateSet().getRequestedApplication(),
            report.getStatus(),
            report.getBikeAfterInstallation(),
            report.getInstalledApplication(),
            report.getMsg()
         );
   }

   private final Object waitForBikeData(List<? extends Bes2Component> expectedComponents, Continuation<? super List<? extends Bes2BikeComponent>> var2) {
      IbdBikeUpdateServiceBes2.waitForBikeData$1 $continuation;
      label20: {
         if (var2 instanceof IbdBikeUpdateServiceBes2.waitForBikeData$1) {
            $continuation = (IbdBikeUpdateServiceBes2.waitForBikeData$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new IbdBikeUpdateServiceBes2.waitForBikeData$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Function2 var10001 = new IbdBikeUpdateServiceBes2.waitForBikeData$result$1(this, expectedComponents, null);
            $continuation.label = 1;
            var10000 = TimeoutKt.withTimeoutOrNull(10000L, var10001, $continuation);
            if (var10000 == var6) {
               return var6;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return (List)var10000;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Nullable
   public final Object reportInstallationResult(
      @NotNull IbdUpdateReleaseSetInfoBes2 updateSet,
      @NotNull BikeUpdateProgress softwareUpdateStatus,
      @NotNull BikeUpdateResult overallState,
      @NotNull Continuation<? super Either<ErrorResult, Unit>> var4
   ) {
      IbdBikeUpdateServiceBes2.reportInstallationResult$1 $continuation;
      label114: {
         if (var4 instanceof IbdBikeUpdateServiceBes2.reportInstallationResult$1) {
            $continuation = (IbdBikeUpdateServiceBes2.reportInstallationResult$1)var4;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label114;
            }
         }

         $continuation = new IbdBikeUpdateServiceBes2.reportInstallationResult$1(this, var4);
      }

      BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport var109;
      // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs (waitForBikeData) wird NICHT
      // sofort gecastet, sondern zuerst mit COROUTINE_SUSPENDED verglichen (Original-Bytecode:
      // 231/435/656 invokespecial waitForBikeData; danach dup; aload 39; if_acmpne - kein checkcast).
      // Der Cast auf List erfolgt erst danach (Original-Bytecode 312/526/747 checkcast java/util/List).
      Object var10010;
      label107: {
         label106: {
            BikeUpdateProgress var10;
            Bes2IbdUpdateInstallationResultStatus var11;
            IbdUpdateReleaseSetInfoBes2 var12;
            String msg;
            label105: {
               label104: {
                  Object $result = $continuation.result;
                  Object var39 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch ($continuation.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        AbstractService this_$iv = this;
                        int $i$f$safeWrap$1 = 0;
                        int $i$f$safe$2 = 0;

                        label118: {
                           label119: {
                              try {
                                 int $i$a$$safe$AbstractService$safeWrap$1$iv$3 = 0;
                                 int $i$a$$safeWrap$IbdBikeUpdateServiceBes2$reportInstallationResult$2$4 = 0;
                                 switch (IbdBikeUpdateServiceBes2.WhenMappings.$EnumSwitchMapping$0[overallState.getReason().ordinal()]) {
                                    case 1:
                                       var10 = softwareUpdateStatus;
                                       var11 = Bes2IbdUpdateInstallationResultStatus.SUCCESSFUL;
                                       var12 = updateSet;
                                       List var120 = updateSet.getRequestedComponents();
                                       $continuation.L$0 = this;
                                       $continuation.L$1 = var10;
                                       $continuation.L$2 = var11;
                                       $continuation.L$3 = var12;
                                       $continuation.label = 1;
                                       var10010 = this.waitForBikeData(var120, $continuation);
                                       break label118;
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                       break;
                                    case 6:
                                    case 7:
                                       break label119;
                                    default:
                                       break label106;
                                 }
                              } catch (Throwable e$iv$iv) {
                                 if (e$iv$iv instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                    String msg$iv$iv = "call was interrupted";
                                    AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
                                    Either var102 = Either.left(new Interrupted(msg$iv$iv));
                                    Intrinsics.checkNotNullExpressionValue(var102, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                                    Either var128 = var102;
                                    return var128;
                                 }

                                 AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
                                 Either var101 = Either.left(new ExceptionThrown(e$iv$iv));
                                 Intrinsics.checkNotNullExpressionValue(var101, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                                 Either var127 = var101;
                                 return var127;
                              }

                              try {
                                 msg = overallState.getReason().name();
                                 var10 = softwareUpdateStatus;
                                 var11 = Bes2IbdUpdateInstallationResultStatus.ERROR_PRECONDITIONS;
                                 var12 = updateSet;
                                 List var119 = this.bike.getConnectedComponentsNow();
                                 $continuation.L$0 = this;
                                 $continuation.L$1 = var10;
                                 $continuation.L$2 = var11;
                                 $continuation.L$3 = var12;
                                 $continuation.L$4 = msg;
                                 $continuation.label = 2;
                                 var10010 = this.waitForBikeData(var119, $continuation);
                              } catch (Throwable var53) {
                                 if (var53 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                    String var89 = "call was interrupted";
                                    AbstractService.Companion.getLOGGER().warn(var89, var53);
                                    Either var111 = Either.left(new Interrupted(var89));
                                    Intrinsics.checkNotNullExpressionValue(var111, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                                    Either var136 = var111;
                                    return var136;
                                 }

                                 AbstractService.Companion.getLOGGER().error("call threw {}", var53.getClass().getSimpleName(), var53);
                                 Either var110 = Either.left(new ExceptionThrown(var53));
                                 Intrinsics.checkNotNullExpressionValue(var110, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                                 Either var135 = var110;
                                 return var135;
                              }

                              if (var10010 == var39) {
                                 return var39;
                              }
                              break label104;
                           }

                           try {
                              msg = overallState.getReason().name();
                              Bes2IbdUpdateInstallationResultStatus error = this.getFailedComponent(softwareUpdateStatus);
                              var10 = softwareUpdateStatus;
                              var11 = error;
                              var12 = updateSet;
                              List var10001 = this.bike.getConnectedComponentsNow();
                              $continuation.L$0 = this;
                              $continuation.L$1 = var10;
                              $continuation.L$2 = var11;
                              $continuation.L$3 = var12;
                              $continuation.L$4 = msg;
                              $continuation.label = 3;
                              var10010 = this.waitForBikeData(var10001, $continuation);
                           } catch (Throwable var47) {
                              if (var47 instanceof InterruptedException) {
                                 Thread.currentThread().interrupt();
                                 String var87 = "call was interrupted";
                                 AbstractService.Companion.getLOGGER().warn(var87, var47);
                                 Either var106 = Either.left(new Interrupted(var87));
                                 Intrinsics.checkNotNullExpressionValue(var106, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                                 Either var132 = var106;
                                 return var132;
                              }

                              AbstractService.Companion.getLOGGER().error("call threw {}", var47.getClass().getSimpleName(), var47);
                              Either var105 = Either.left(new ExceptionThrown(var47));
                              Intrinsics.checkNotNullExpressionValue(var105, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                              Either var131 = var105;
                              return var131;
                           }

                           if (var10010 == var39) {
                              return var39;
                           }
                           break label105;
                        }

                        if (var10010 == var39) {
                           return var39;
                        }
                        break;
                     case 1:
                        int $i$f$safeWrap$5 = 0;
                        int $i$f$safe$6 = 0;
                        int $i$a$$safe$AbstractService$safeWrap$1$iv$7 = 0;
                        int $i$a$$safeWrap$IbdBikeUpdateServiceBes2$reportInstallationResult$2$8 = 0;
                        var12 = (IbdUpdateReleaseSetInfoBes2)$continuation.L$3;
                        var11 = (Bes2IbdUpdateInstallationResultStatus)$continuation.L$2;
                        var10 = (BikeUpdateProgress)$continuation.L$1;


                        Either var126;
                        try {
                           ResultKt.throwOnFailure($result);
                           var10010 = $result;
                           break;
                        } catch (Throwable var59) {
                           if (var59 instanceof InterruptedException) {
                              Thread.currentThread().interrupt();
                              String var84 = "call was interrupted";
                              AbstractService.Companion.getLOGGER().warn(var84, var59);
                              Either var99 = Either.left(new Interrupted(var84));
                              Intrinsics.checkNotNullExpressionValue(var99, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                              var126 = var99;
                           } else {
                              AbstractService.Companion.getLOGGER().error("call threw {}", var59.getClass().getSimpleName(), var59);
                              Either var98 = Either.left(new ExceptionThrown(var59));
                              Intrinsics.checkNotNullExpressionValue(var98, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                              var126 = var98;
                           }
                        }

                        return var126;
                     case 2:
                        int $i$f$safeWrap$9 = 0;
                        int $i$f$safe$10 = 0;
                        int $i$a$$safe$AbstractService$safeWrap$1$iv$11 = 0;
                        int $i$a$$safeWrap$IbdBikeUpdateServiceBes2$reportInstallationResult$2$12 = 0;
                        msg = (String)$continuation.L$4;
                        var12 = (IbdUpdateReleaseSetInfoBes2)$continuation.L$3;
                        var11 = (Bes2IbdUpdateInstallationResultStatus)$continuation.L$2;
                        var10 = (BikeUpdateProgress)$continuation.L$1;


                        Either var125;
                        try {
                           ResultKt.throwOnFailure($result);
                           var10010 = $result;
                           break label104;
                        } catch (Throwable var55) {
                           if (var55 instanceof InterruptedException) {
                              Thread.currentThread().interrupt();
                              String var83 = "call was interrupted";
                              AbstractService.Companion.getLOGGER().warn(var83, var55);
                              Either var96 = Either.left(new Interrupted(var83));
                              Intrinsics.checkNotNullExpressionValue(var96, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                              var125 = var96;
                           } else {
                              AbstractService.Companion.getLOGGER().error("call threw {}", var55.getClass().getSimpleName(), var55);
                              Either var95 = Either.left(new ExceptionThrown(var55));
                              Intrinsics.checkNotNullExpressionValue(var95, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                              var125 = var95;
                           }
                        }

                        return var125;
                     case 3:
                        int $i$f$safeWrap$13 = 0;
                        int $i$f$safe$14 = 0;
                        int $i$a$$safe$AbstractService$safeWrap$1$iv$15 = 0;
                        int $i$a$$safeWrap$IbdBikeUpdateServiceBes2$reportInstallationResult$2$16 = 0;
                        msg = (String)$continuation.L$4;
                        var12 = (IbdUpdateReleaseSetInfoBes2)$continuation.L$3;
                        var11 = (Bes2IbdUpdateInstallationResultStatus)$continuation.L$2;
                        var10 = (BikeUpdateProgress)$continuation.L$1;


                        Either var17;
                        try {
                           ResultKt.throwOnFailure($result);
                           var10010 = $result;
                           break label105;
                        } catch (Throwable var49) {
                           if (var49 instanceof InterruptedException) {
                              Thread.currentThread().interrupt();
                              String msg$iv$iv = "call was interrupted";
                              AbstractService.Companion.getLOGGER().warn(msg$iv$iv, var49);
                              Either var93 = Either.left(new Interrupted(msg$iv$iv));
                              Intrinsics.checkNotNullExpressionValue(var93, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                              var17 = var93;
                           } else {
                              AbstractService.Companion.getLOGGER().error("call threw {}", var49.getClass().getSimpleName(), var49);
                              Either var10000 = Either.left(new ExceptionThrown(var49));
                              Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                              var17 = var10000;
                           }
                        }

                        return var17;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  try {
                     Object var81 = var10010;
                     List var122 = (List)var81;
                     String var124 = this.getMotor().getApplicationId().getValue();
                     Object var21 = null;
                     String var22 = var124;
                     List var23 = var122;
                     BikeUpdateProgress var24 = var10;
                     Bes2IbdUpdateInstallationResultStatus var25 = var11;
                     IbdUpdateReleaseSetInfoBes2 var26 = var12;
                     var109 = new BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport(var26, var25, var24, var23, var22, (String)var21);
                     break label107;
                  } catch (Throwable var57) {
                     if (var57 instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                        String var91 = "call was interrupted";
                        AbstractService.Companion.getLOGGER().warn(var91, var57);
                        Either var115 = Either.left(new Interrupted(var91));
                        Intrinsics.checkNotNullExpressionValue(var115, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                        Either var140 = var115;
                        return var140;
                     }

                     AbstractService.Companion.getLOGGER().error("call threw {}", var57.getClass().getSimpleName(), var57);
                     Either var114 = Either.left(new ExceptionThrown(var57));
                     Intrinsics.checkNotNullExpressionValue(var114, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                     Either var139 = var114;
                     return var139;
                  }
               }

               try {
                  Object var80 = var10010;
                  List var121 = (List)var80;
                  String var123 = this.getMotor().getApplicationId().getValue();
                  String var27 = msg;
                  String var28 = var123;
                  List var29 = var121;
                  BikeUpdateProgress var30 = var10;
                  Bes2IbdUpdateInstallationResultStatus var31 = var11;
                  IbdUpdateReleaseSetInfoBes2 var32 = var12;
                  var109 = new BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport(var32, var31, var30, var29, var28, var27);
                  break label107;
               } catch (Throwable var51) {
                  if (var51 instanceof InterruptedException) {
                     Thread.currentThread().interrupt();
                     String var90 = "call was interrupted";
                     AbstractService.Companion.getLOGGER().warn(var90, var51);
                     Either var113 = Either.left(new Interrupted(var90));
                     Intrinsics.checkNotNullExpressionValue(var113, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                     Either var138 = var113;
                     return var138;
                  }

                  AbstractService.Companion.getLOGGER().error("call threw {}", var51.getClass().getSimpleName(), var51);
                  Either var112 = Either.left(new ExceptionThrown(var51));
                  Intrinsics.checkNotNullExpressionValue(var112, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                  Either var137 = var112;
                  return var137;
               }
            }

            try {
               Object var13 = var10010;
               List var10003 = (List)var13;
               String var10004 = this.getMotor().getApplicationId().getValue();
               String var33 = msg;
               String var34 = var10004;
               List var35 = var10003;
               BikeUpdateProgress var36 = var10;
               Bes2IbdUpdateInstallationResultStatus var37 = var11;
               IbdUpdateReleaseSetInfoBes2 var38 = var12;
               var109 = new BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport(var38, var37, var36, var35, var34, var33);
               break label107;
            } catch (Throwable var45) {
               if (var45 instanceof InterruptedException) {
                  Thread.currentThread().interrupt();
                  String var88 = "call was interrupted";
                  AbstractService.Companion.getLOGGER().warn(var88, var45);
                  Either var108 = Either.left(new Interrupted(var88));
                  Intrinsics.checkNotNullExpressionValue(var108, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                  Either var134 = var108;
                  return var134;
               }

               AbstractService.Companion.getLOGGER().error("call threw {}", var45.getClass().getSimpleName(), var45);
               Either var107 = Either.left(new ExceptionThrown(var45));
               Intrinsics.checkNotNullExpressionValue(var107, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
               Either var133 = var107;
               return var133;
            }
         }

         try {
            throw new NoWhenBranchMatchedException();
         } catch (Throwable var43) {
            if (var43 instanceof InterruptedException) {
               Thread.currentThread().interrupt();
               String var86 = "call was interrupted";
               AbstractService.Companion.getLOGGER().warn(var86, var43);
               Either var104 = Either.left(new Interrupted(var86));
               Intrinsics.checkNotNullExpressionValue(var104, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
               Either var130 = var104;
               return var130;
            }

            AbstractService.Companion.getLOGGER().error("call threw {}", var43.getClass().getSimpleName(), var43);
            Either var103 = Either.left(new ExceptionThrown(var43));
            Intrinsics.checkNotNullExpressionValue(var103, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            Either var129 = var103;
            return var129;
         }
      }

      Either var141;
      try {
         BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport report = var109;
         this.reportInstallationResult(report);
         Either var118 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var118, "right(actual())");
         var141 = var118;
      } catch (Throwable var41) {
         if (var41 instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String var92 = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(var92, var41);
            Either var117 = Either.left(new Interrupted(var92));
            Intrinsics.checkNotNullExpressionValue(var117, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            var141 = var117;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", var41.getClass().getSimpleName(), var41);
            Either var116 = Either.left(new ExceptionThrown(var41));
            Intrinsics.checkNotNullExpressionValue(var116, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            var141 = var116;
         }
      }

      return var141;
   }

   private final Bes2IbdUpdateInstallationResultStatus getFailedComponent(BikeUpdateProgress $this$getFailedComponent) {
      Iterable $this$map$iv = $this$getFailedComponent.getComponentProgresses().entrySet();
      int $i$f$filter = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$mapTo$iv$iv) {
         Entry it = (Entry)element$iv$iv;
         int $i$a$$filter$IbdBikeUpdateServiceBes2$getFailedComponent$1$17 = 0;
         BikeUpdateComponentProgress itx = (BikeUpdateComponentProgress)it.getValue();
         if (itx.getState() == BikeUpdateComponentStatus.FINISHED_ERROR) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$map$iv = (Iterable & List)destination$iv$iv;
      $i$f$filter = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$filterTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Entry var34 = (Entry)item$iv$iv;
         Collection var12 = destination$iv$iv;
         int $i$a$$map$IbdBikeUpdateServiceBes2$getFailedComponent$2$18 = 0;
         IbdUpdateComponentId it = (IbdUpdateComponentId)var34.getKey();
         var12.add(it);
      }

      $this$map$iv = (Iterable & List)destination$iv$iv;
      $i$f$filter = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList();
      $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$mapTo$iv$iv) {
         if (element$iv$iv instanceof IbdUpdateComponentIdBes2) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$map$iv = (Iterable & List)destination$iv$iv;
      $i$f$filter = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$filterTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         IbdUpdateComponentIdBes2 var35 = (IbdUpdateComponentIdBes2)item$iv$iv;
         Collection var40 = destination$iv$iv;
         int $i$a$$map$IbdBikeUpdateServiceBes2$getFailedComponent$3$19 = 0;
         Bes2Component var39 = var35.getBase();
         Bes2IbdUpdateInstallationResultStatus var10000;
         if (Intrinsics.areEqual(var39, ABS.INSTANCE)) {
            var10000 = Bes2IbdUpdateInstallationResultStatus.BAS_FAILED;
         } else if (Intrinsics.areEqual(var39, BatteryOne.INSTANCE)) {
            var10000 = Bes2IbdUpdateInstallationResultStatus.BBP1_FAILED;
         } else if (Intrinsics.areEqual(var39, BatteryTwo.INSTANCE)) {
            var10000 = Bes2IbdUpdateInstallationResultStatus.BBP2_FAILED;
         } else if (Intrinsics.areEqual(var39, Display.INSTANCE)) {
            var10000 = Bes2IbdUpdateInstallationResultStatus.BUI_FAILED;
         } else {
            if (!Intrinsics.areEqual(var39, Motor.INSTANCE)) {
               throw new NoWhenBranchMatchedException();
            }

            var10000 = Bes2IbdUpdateInstallationResultStatus.BDU_FAILED;
         }

         var40.add(var10000);
      }

      Bes2IbdUpdateInstallationResultStatus var41 = CollectionsKt.firstOrNull((List<? extends Bes2IbdUpdateInstallationResultStatus>)destination$iv$iv);
      if (var41 == null) {
         var41 = Bes2IbdUpdateInstallationResultStatus.ERROR_GENERAL;
      }

      return var41;
   }

   public static final Object access$waitForBikeData(IbdBikeUpdateServiceBes2 $this, List expectedComponents, Continuation $completion) {
      return $this.waitForBikeData(expectedComponents, $completion);
   }

   public static final ReleaseSetServiceBes2 access$getReleaseSetService$p(IbdBikeUpdateServiceBes2 $this) {
      return $this.releaseSetService;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/IbdBikeUpdateServiceBes2$Companion;", "", "()V", "TIMEOUT_GET_BIKE_DATA", "", "bdp-feature"}
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "IbdBikeUpdateServiceBes2.kt",
      l = {82, 95, 105},
      i = {0, 1, 1, 2, 2},
      s = {"L$0", "L$0", "L$4", "L$0", "L$4"},
      n = {"this", "this", "msg", "this", "msg"},
      m = "reportInstallationResult",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.IbdBikeUpdateServiceBes2"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class reportInstallationResult$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      Object L$4;
      Object result;
      final IbdBikeUpdateServiceBes2 this$0;
      int label;

      reportInstallationResult$1(IbdBikeUpdateServiceBes2 this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.reportInstallationResult(null, null, null, this);
      }
   }

   @DebugMetadata(
      f = "IbdBikeUpdateServiceBes2.kt",
      l = 68,
      i = {},
      s = {},
      n = {},
      m = "waitForBikeData",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.IbdBikeUpdateServiceBes2"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class waitForBikeData$1 extends ContinuationImpl {
      Object result;
      final IbdBikeUpdateServiceBes2 this$0;
      int label;

      waitForBikeData$1(IbdBikeUpdateServiceBes2 this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return IbdBikeUpdateServiceBes2.access$waitForBikeData(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "IbdBikeUpdateServiceBes2.kt",
      l = 69,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.IbdBikeUpdateServiceBes2$waitForBikeData$result$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponent;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class waitForBikeData$result$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super List<? extends Bes2BikeComponent>>, Object> {
      int label;
      final IbdBikeUpdateServiceBes2 this$0;
      final List<Bes2Component> $expectedComponents;

      waitForBikeData$result$1(IbdBikeUpdateServiceBes2 $receiver, List $expectedComponents, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$expectedComponents = $expectedComponents;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               var10000 = FlowKt.filterNotNull(
                  IbdBikeUpdateServiceBes2.access$getReleaseSetService$p(this.this$0).getInfosForComponents(this.$expectedComponents)
               );
               Continuation var10001 = this;
               this.label = 1;
               var10000 = FlowKt.firstOrNull((Flow)var10000, var10001);
               if (var10000 == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               // REKONSTRUIERT aus Bytecode: das Resume-Ergebnis von firstOrNull wird NICHT
               // gecastet (Original-Bytecode 72: aload_1; 76: aload_1; 77: areturn - kein checkcast).
               var10000 = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return var10000;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new IbdBikeUpdateServiceBes2.waitForBikeData$result$1(this.this$0, this.$expectedComponents, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super List<? extends Bes2BikeComponent>> p2) {
         return ((IbdBikeUpdateServiceBes2.waitForBikeData$result$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
