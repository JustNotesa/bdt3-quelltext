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
         int[] mapping = new int[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.values().length];
         mapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ALL_OK.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BRC_CHARGE.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BBP1_CHARGE.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BBP2_CHARGE.ordinal()] = 4;
         mapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_COMPONENT_DISCONNECTED.ordinal()] = 5;
         mapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.ERROR_TRANSFER_FAILED.ordinal()] = 6;
         mapping[com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason.OTHER_ERROR.ordinal()] = 7;
         $EnumSwitchMapping$0 = mapping;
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

   private final Object waitForBikeData(List<? extends Bes2Component> expectedComponents, Continuation<? super List<? extends Bes2BikeComponent>> completion) {
      IbdBikeUpdateServiceBes2.waitForBikeData$1 $continuation;
      label20: {
         if (completion instanceof IbdBikeUpdateServiceBes2.waitForBikeData$1) {
            $continuation = (IbdBikeUpdateServiceBes2.waitForBikeData$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new IbdBikeUpdateServiceBes2.waitForBikeData$1(this, completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object bikeComponents;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Function2 timeoutBlock = new IbdBikeUpdateServiceBes2.waitForBikeData$result$1(this, expectedComponents, null);
            $continuation.label = 1;
            bikeComponents = TimeoutKt.withTimeoutOrNull(10000L, timeoutBlock, $continuation);
            if (bikeComponents == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            bikeComponents = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return (List)bikeComponents;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Nullable
   public final Object reportInstallationResult(
      @NotNull IbdUpdateReleaseSetInfoBes2 updateSet,
      @NotNull BikeUpdateProgress softwareUpdateStatus,
      @NotNull BikeUpdateResult overallState,
      @NotNull Continuation<? super Either<ErrorResult, Unit>> completion
   ) {
      IbdBikeUpdateServiceBes2.reportInstallationResult$1 $continuation;
      label114: {
         if (completion instanceof IbdBikeUpdateServiceBes2.reportInstallationResult$1) {
            $continuation = (IbdBikeUpdateServiceBes2.reportInstallationResult$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label114;
            }
         }

         $continuation = new IbdBikeUpdateServiceBes2.reportInstallationResult$1(this, completion);
      }

      BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport installationReport;
      // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs (waitForBikeData) wird NICHT
      // sofort gecastet, sondern zuerst mit COROUTINE_SUSPENDED verglichen (Original-Bytecode:
      // 231/435/656 invokespecial waitForBikeData; danach dup; aload 39; if_acmpne - kein checkcast).
      // Der Cast auf List erfolgt erst danach (Original-Bytecode 312/526/747 checkcast java/util/List).
      Object bikeData;
      label107: {
         label106: {
            BikeUpdateProgress progress;
            Bes2IbdUpdateInstallationResultStatus installationStatus;
            IbdUpdateReleaseSetInfoBes2 updateSetInfo;
            String msg;
            label105: {
               label104: {
                  Object $result = $continuation.result;
                  Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch ($continuation.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        AbstractService this_$iv = this;

                        label118: {
                           label119: {
                              try {
                                 switch (IbdBikeUpdateServiceBes2.WhenMappings.$EnumSwitchMapping$0[overallState.getReason().ordinal()]) {
                                    case 1:
                                       progress = softwareUpdateStatus;
                                       installationStatus = Bes2IbdUpdateInstallationResultStatus.SUCCESSFUL;
                                       updateSetInfo = updateSet;
                                       List requestedComponents = updateSet.getRequestedComponents();
                                       $continuation.L$0 = this;
                                       $continuation.L$1 = progress;
                                       $continuation.L$2 = installationStatus;
                                       $continuation.L$3 = updateSetInfo;
                                       $continuation.label = 1;
                                       bikeData = this.waitForBikeData(requestedComponents, $continuation);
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
                                    Either interruptedRaw = Either.left(new Interrupted(msg$iv$iv));
                                    Intrinsics.checkNotNullExpressionValue(interruptedRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                                    Either interrupted = interruptedRaw;
                                    return interrupted;
                                 }

                                 AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
                                 Either exceptionThrownRaw = Either.left(new ExceptionThrown(e$iv$iv));
                                 Intrinsics.checkNotNullExpressionValue(exceptionThrownRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                                 Either exceptionThrown = exceptionThrownRaw;
                                 return exceptionThrown;
                              }

                              try {
                                 msg = overallState.getReason().name();
                                 progress = softwareUpdateStatus;
                                 installationStatus = Bes2IbdUpdateInstallationResultStatus.ERROR_PRECONDITIONS;
                                 updateSetInfo = updateSet;
                                 List connectedComponents = this.bike.getConnectedComponentsNow();
                                 $continuation.L$0 = this;
                                 $continuation.L$1 = progress;
                                 $continuation.L$2 = installationStatus;
                                 $continuation.L$3 = updateSetInfo;
                                 $continuation.L$4 = msg;
                                 $continuation.label = 2;
                                 bikeData = this.waitForBikeData(connectedComponents, $continuation);
                              } catch (Throwable e) {
                                 if (e instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                    String interruptedMsg = "call was interrupted";
                                    AbstractService.Companion.getLOGGER().warn(interruptedMsg, e);
                                    Either interruptedRaw = Either.left(new Interrupted(interruptedMsg));
                                    Intrinsics.checkNotNullExpressionValue(interruptedRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                                    Either interrupted = interruptedRaw;
                                    return interrupted;
                                 }

                                 AbstractService.Companion.getLOGGER().error("call threw {}", e.getClass().getSimpleName(), e);
                                 Either exceptionThrownRaw = Either.left(new ExceptionThrown(e));
                                 Intrinsics.checkNotNullExpressionValue(exceptionThrownRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                                 Either exceptionThrown = exceptionThrownRaw;
                                 return exceptionThrown;
                              }

                              if (bikeData == coroutineSuspended) {
                                 return coroutineSuspended;
                              }
                              break label104;
                           }

                           try {
                              msg = overallState.getReason().name();
                              Bes2IbdUpdateInstallationResultStatus error = this.getFailedComponent(softwareUpdateStatus);
                              progress = softwareUpdateStatus;
                              installationStatus = error;
                              updateSetInfo = updateSet;
                              List connectedComponents = this.bike.getConnectedComponentsNow();
                              $continuation.L$0 = this;
                              $continuation.L$1 = progress;
                              $continuation.L$2 = installationStatus;
                              $continuation.L$3 = updateSetInfo;
                              $continuation.L$4 = msg;
                              $continuation.label = 3;
                              bikeData = this.waitForBikeData(connectedComponents, $continuation);
                           } catch (Throwable e) {
                              if (e instanceof InterruptedException) {
                                 Thread.currentThread().interrupt();
                                 String interruptedMsg = "call was interrupted";
                                 AbstractService.Companion.getLOGGER().warn(interruptedMsg, e);
                                 Either interruptedRaw = Either.left(new Interrupted(interruptedMsg));
                                 Intrinsics.checkNotNullExpressionValue(interruptedRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                                 Either interrupted = interruptedRaw;
                                 return interrupted;
                              }

                              AbstractService.Companion.getLOGGER().error("call threw {}", e.getClass().getSimpleName(), e);
                              Either exceptionThrownRaw = Either.left(new ExceptionThrown(e));
                              Intrinsics.checkNotNullExpressionValue(exceptionThrownRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                              Either exceptionThrown = exceptionThrownRaw;
                              return exceptionThrown;
                           }

                           if (bikeData == coroutineSuspended) {
                              return coroutineSuspended;
                           }
                           break label105;
                        }

                        if (bikeData == coroutineSuspended) {
                           return coroutineSuspended;
                        }
                        break;
                     case 1:
                        updateSetInfo = (IbdUpdateReleaseSetInfoBes2)$continuation.L$3;
                        installationStatus = (Bes2IbdUpdateInstallationResultStatus)$continuation.L$2;
                        progress = (BikeUpdateProgress)$continuation.L$1;


                        Either successfulResult;
                        try {
                           ResultKt.throwOnFailure($result);
                           bikeData = $result;
                           break;
                        } catch (Throwable e) {
                           if (e instanceof InterruptedException) {
                              Thread.currentThread().interrupt();
                              String interruptedMsg = "call was interrupted";
                              AbstractService.Companion.getLOGGER().warn(interruptedMsg, e);
                              Either interruptedRaw = Either.left(new Interrupted(interruptedMsg));
                              Intrinsics.checkNotNullExpressionValue(interruptedRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                              successfulResult = interruptedRaw;
                           } else {
                              AbstractService.Companion.getLOGGER().error("call threw {}", e.getClass().getSimpleName(), e);
                              Either exceptionThrownRaw = Either.left(new ExceptionThrown(e));
                              Intrinsics.checkNotNullExpressionValue(exceptionThrownRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                              successfulResult = exceptionThrownRaw;
                           }
                        }

                        return successfulResult;
                     case 2:
                        msg = (String)$continuation.L$4;
                        updateSetInfo = (IbdUpdateReleaseSetInfoBes2)$continuation.L$3;
                        installationStatus = (Bes2IbdUpdateInstallationResultStatus)$continuation.L$2;
                        progress = (BikeUpdateProgress)$continuation.L$1;


                        Either preconditionFailedResult;
                        try {
                           ResultKt.throwOnFailure($result);
                           bikeData = $result;
                           break label104;
                        } catch (Throwable e) {
                           if (e instanceof InterruptedException) {
                              Thread.currentThread().interrupt();
                              String interruptedMsg = "call was interrupted";
                              AbstractService.Companion.getLOGGER().warn(interruptedMsg, e);
                              Either interruptedRaw = Either.left(new Interrupted(interruptedMsg));
                              Intrinsics.checkNotNullExpressionValue(interruptedRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                              preconditionFailedResult = interruptedRaw;
                           } else {
                              AbstractService.Companion.getLOGGER().error("call threw {}", e.getClass().getSimpleName(), e);
                              Either exceptionThrownRaw = Either.left(new ExceptionThrown(e));
                              Intrinsics.checkNotNullExpressionValue(exceptionThrownRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                              preconditionFailedResult = exceptionThrownRaw;
                           }
                        }

                        return preconditionFailedResult;
                     case 3:
                        msg = (String)$continuation.L$4;
                        updateSetInfo = (IbdUpdateReleaseSetInfoBes2)$continuation.L$3;
                        installationStatus = (Bes2IbdUpdateInstallationResultStatus)$continuation.L$2;
                        progress = (BikeUpdateProgress)$continuation.L$1;


                        Either failedComponentResult;
                        try {
                           ResultKt.throwOnFailure($result);
                           bikeData = $result;
                           break label105;
                        } catch (Throwable e) {
                           if (e instanceof InterruptedException) {
                              Thread.currentThread().interrupt();
                              String msg$iv$iv = "call was interrupted";
                              AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e);
                              Either interruptedRaw = Either.left(new Interrupted(msg$iv$iv));
                              Intrinsics.checkNotNullExpressionValue(interruptedRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                              failedComponentResult = interruptedRaw;
                           } else {
                              AbstractService.Companion.getLOGGER().error("call threw {}", e.getClass().getSimpleName(), e);
                              Either exceptionThrownRaw = Either.left(new ExceptionThrown(e));
                              Intrinsics.checkNotNullExpressionValue(exceptionThrownRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                              failedComponentResult = exceptionThrownRaw;
                           }
                        }

                        return failedComponentResult;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  try {
                     Object bikeDataResult = bikeData;
                     List bikeComponents = (List)bikeDataResult;
                     String motorApplicationId = this.getMotor().getApplicationId().getValue();
                     Object reportMsg = null;
                     String installedApplication = motorApplicationId;
                     List bikeAfterInstallation = bikeComponents;
                     BikeUpdateProgress reportProgress = progress;
                     Bes2IbdUpdateInstallationResultStatus reportStatus = installationStatus;
                     IbdUpdateReleaseSetInfoBes2 reportUpdateSet = updateSetInfo;
                     installationReport = new BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport(reportUpdateSet, reportStatus, reportProgress, bikeAfterInstallation, installedApplication, (String)reportMsg);
                     break label107;
                  } catch (Throwable e) {
                     if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                        String interruptedMsg = "call was interrupted";
                        AbstractService.Companion.getLOGGER().warn(interruptedMsg, e);
                        Either interruptedRaw = Either.left(new Interrupted(interruptedMsg));
                        Intrinsics.checkNotNullExpressionValue(interruptedRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                        Either interrupted = interruptedRaw;
                        return interrupted;
                     }

                     AbstractService.Companion.getLOGGER().error("call threw {}", e.getClass().getSimpleName(), e);
                     Either exceptionThrownRaw = Either.left(new ExceptionThrown(e));
                     Intrinsics.checkNotNullExpressionValue(exceptionThrownRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                     Either exceptionThrown = exceptionThrownRaw;
                     return exceptionThrown;
                  }
               }

               try {
                  Object bikeDataResult = bikeData;
                  List bikeComponents = (List)bikeDataResult;
                  String motorApplicationId = this.getMotor().getApplicationId().getValue();
                  String reportMsg = msg;
                  String installedApplication = motorApplicationId;
                  List bikeAfterInstallation = bikeComponents;
                  BikeUpdateProgress reportProgress = progress;
                  Bes2IbdUpdateInstallationResultStatus reportStatus = installationStatus;
                  IbdUpdateReleaseSetInfoBes2 reportUpdateSet = updateSetInfo;
                  installationReport = new BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport(reportUpdateSet, reportStatus, reportProgress, bikeAfterInstallation, installedApplication, reportMsg);
                  break label107;
               } catch (Throwable e) {
                  if (e instanceof InterruptedException) {
                     Thread.currentThread().interrupt();
                     String interruptedMsg = "call was interrupted";
                     AbstractService.Companion.getLOGGER().warn(interruptedMsg, e);
                     Either interruptedRaw = Either.left(new Interrupted(interruptedMsg));
                     Intrinsics.checkNotNullExpressionValue(interruptedRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                     Either interrupted = interruptedRaw;
                     return interrupted;
                  }

                  AbstractService.Companion.getLOGGER().error("call threw {}", e.getClass().getSimpleName(), e);
                  Either exceptionThrownRaw = Either.left(new ExceptionThrown(e));
                  Intrinsics.checkNotNullExpressionValue(exceptionThrownRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                  Either exceptionThrown = exceptionThrownRaw;
                  return exceptionThrown;
               }
            }

            try {
               Object bikeDataResult = bikeData;
               List bikeComponents = (List)bikeDataResult;
               String motorApplicationId = this.getMotor().getApplicationId().getValue();
               String reportMsg = msg;
               String installedApplication = motorApplicationId;
               List bikeAfterInstallation = bikeComponents;
               BikeUpdateProgress reportProgress = progress;
               Bes2IbdUpdateInstallationResultStatus reportStatus = installationStatus;
               IbdUpdateReleaseSetInfoBes2 reportUpdateSet = updateSetInfo;
               installationReport = new BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport(reportUpdateSet, reportStatus, reportProgress, bikeAfterInstallation, installedApplication, reportMsg);
               break label107;
            } catch (Throwable e) {
               if (e instanceof InterruptedException) {
                  Thread.currentThread().interrupt();
                  String interruptedMsg = "call was interrupted";
                  AbstractService.Companion.getLOGGER().warn(interruptedMsg, e);
                  Either interruptedRaw = Either.left(new Interrupted(interruptedMsg));
                  Intrinsics.checkNotNullExpressionValue(interruptedRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                  Either interrupted = interruptedRaw;
                  return interrupted;
               }

               AbstractService.Companion.getLOGGER().error("call threw {}", e.getClass().getSimpleName(), e);
               Either exceptionThrownRaw = Either.left(new ExceptionThrown(e));
               Intrinsics.checkNotNullExpressionValue(exceptionThrownRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
               Either exceptionThrown = exceptionThrownRaw;
               return exceptionThrown;
            }
         }

         try {
            throw new NoWhenBranchMatchedException();
         } catch (Throwable e) {
            if (e instanceof InterruptedException) {
               Thread.currentThread().interrupt();
               String interruptedMsg = "call was interrupted";
               AbstractService.Companion.getLOGGER().warn(interruptedMsg, e);
               Either interruptedRaw = Either.left(new Interrupted(interruptedMsg));
               Intrinsics.checkNotNullExpressionValue(interruptedRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
               Either interrupted = interruptedRaw;
               return interrupted;
            }

            AbstractService.Companion.getLOGGER().error("call threw {}", e.getClass().getSimpleName(), e);
            Either exceptionThrownRaw = Either.left(new ExceptionThrown(e));
            Intrinsics.checkNotNullExpressionValue(exceptionThrownRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            Either exceptionThrown = exceptionThrownRaw;
            return exceptionThrown;
         }
      }

      Either result;
      try {
         BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport report = installationReport;
         this.reportInstallationResult(report);
         Either rightRaw = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(rightRaw, "right(actual())");
         result = rightRaw;
      } catch (Throwable e) {
         if (e instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String interruptedMsg = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(interruptedMsg, e);
            Either interruptedRaw = Either.left(new Interrupted(interruptedMsg));
            Intrinsics.checkNotNullExpressionValue(interruptedRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            result = interruptedRaw;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e.getClass().getSimpleName(), e);
            Either exceptionThrownRaw = Either.left(new ExceptionThrown(e));
            Intrinsics.checkNotNullExpressionValue(exceptionThrownRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            result = exceptionThrownRaw;
         }
      }

      return result;
   }

   private final Bes2IbdUpdateInstallationResultStatus getFailedComponent(BikeUpdateProgress $this$getFailedComponent) {
      Iterable $this$map$iv = $this$getFailedComponent.getComponentProgresses().entrySet();
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$mapTo$iv$iv) {
         Entry it = (Entry)element$iv$iv;
         BikeUpdateComponentProgress itx = (BikeUpdateComponentProgress)it.getValue();
         if (itx.getState() == BikeUpdateComponentStatus.FINISHED_ERROR) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$map$iv = (Iterable & List)destination$iv$iv;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Entry entry = (Entry)item$iv$iv;
         Collection destination = destination$iv$iv;
         IbdUpdateComponentId it = (IbdUpdateComponentId)entry.getKey();
         destination.add(it);
      }

      $this$map$iv = (Iterable & List)destination$iv$iv;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$mapTo$iv$iv) {
         if (element$iv$iv instanceof IbdUpdateComponentIdBes2) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$map$iv = (Iterable & List)destination$iv$iv;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         IbdUpdateComponentIdBes2 componentId = (IbdUpdateComponentIdBes2)item$iv$iv;
         Collection destination = destination$iv$iv;
         Bes2Component baseComponent = componentId.getBase();
         Bes2IbdUpdateInstallationResultStatus failedStatus;
         if (Intrinsics.areEqual(baseComponent, ABS.INSTANCE)) {
            failedStatus = Bes2IbdUpdateInstallationResultStatus.BAS_FAILED;
         } else if (Intrinsics.areEqual(baseComponent, BatteryOne.INSTANCE)) {
            failedStatus = Bes2IbdUpdateInstallationResultStatus.BBP1_FAILED;
         } else if (Intrinsics.areEqual(baseComponent, BatteryTwo.INSTANCE)) {
            failedStatus = Bes2IbdUpdateInstallationResultStatus.BBP2_FAILED;
         } else if (Intrinsics.areEqual(baseComponent, Display.INSTANCE)) {
            failedStatus = Bes2IbdUpdateInstallationResultStatus.BUI_FAILED;
         } else {
            if (!Intrinsics.areEqual(baseComponent, Motor.INSTANCE)) {
               throw new NoWhenBranchMatchedException();
            }

            failedStatus = Bes2IbdUpdateInstallationResultStatus.BDU_FAILED;
         }

         destination.add(failedStatus);
      }

      Bes2IbdUpdateInstallationResultStatus resultStatus = CollectionsKt.firstOrNull((List<? extends Bes2IbdUpdateInstallationResultStatus>)destination$iv$iv);
      if (resultStatus == null) {
         resultStatus = Bes2IbdUpdateInstallationResultStatus.ERROR_GENERAL;
      }

      return resultStatus;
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
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object bikeComponent;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               bikeComponent = FlowKt.filterNotNull(
                  IbdBikeUpdateServiceBes2.access$getReleaseSetService$p(this.this$0).getInfosForComponents(this.$expectedComponents)
               );
               Continuation flowCompletion = this;
               this.label = 1;
               bikeComponent = FlowKt.firstOrNull((Flow)bikeComponent, flowCompletion);
               if (bikeComponent == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               // REKONSTRUIERT aus Bytecode: das Resume-Ergebnis von firstOrNull wird NICHT
               // gecastet (Original-Bytecode 72: aload_1; 76: aload_1; 77: areturn - kein checkcast).
               bikeComponent = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return bikeComponent;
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
