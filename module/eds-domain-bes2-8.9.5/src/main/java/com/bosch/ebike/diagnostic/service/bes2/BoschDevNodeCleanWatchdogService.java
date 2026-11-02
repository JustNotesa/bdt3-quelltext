package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice;
import com.bosch.ebike.diagnostic.common.common.util.Execution;
import com.bosch.ebike.diagnostic.common.common.util.ProcessUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB\u0017\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0011\u0010\f\u001a\u00020\u0010H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0017J\u0011\u0010\u0018\u001a\u00020\u0019H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011J\u001b\u0010\u001a\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00020\t0\u001bH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001cR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8F\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/BoschDevNodeCleanWatchdogService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bes2Bike",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeAdapter;",
         "processUtils",
         "Lcom/bosch/ebike/diagnostic/common/common/util/ProcessUtils;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeAdapter;Lcom/bosch/ebike/diagnostic/common/common/util/ProcessUtils;)V",
         "_serviceState",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/BoschDevNodeCleanStatus;",
         "serviceState",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getServiceState",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "doInit",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/BoschDevNodeCleanWatchdogService$ServiceState;",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "runScCommand",
         "Lcom/bosch/ebike/diagnostic/common/common/util/Execution;",
         "args",
         "",
         "",
         "([Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "startService",
         "",
         "checkServiceStateOrStartIt",
         "Lkotlinx/coroutines/flow/FlowCollector;",
         "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "ServiceState",
         "eds-domain-bes2"
   }
)
public final class BoschDevNodeCleanWatchdogService extends AbstractService {
   @NotNull
   public static final BoschDevNodeCleanWatchdogService.Companion Companion = new BoschDevNodeCleanWatchdogService.Companion(null);
   @NotNull
   private final Bes2BikeAdapter bes2Bike;
   @NotNull
   private final ProcessUtils processUtils;
   @NotNull
   private final MutableStateFlow<BoschDevNodeCleanStatus> _serviceState;
   private static final Logger LOGGER = LoggerFactory.getLogger(BoschDevNodeCleanWatchdogService.class);
   @NotNull
   public static final String SERVICE_BOSCH_DEV_NODE_CLEAN_NAME = "BoschDevNodeService";
   @NotNull
   public static final String SERVICE_BOSCH_DEV_NODE_CLEAN_SCHEDULED_TASK_NAME = "\"Bosch - start BoschDevNodeService\"";
   @NotNull
   public static final String SERVICE_STATE_RUNNING = "RUNNING";
   @NotNull
   public static final String SERVICE_STATE_STOPPED = "STOPPED";
   @NotNull
   public static final String SERVICE_STATE_START_PENDING = "START_PENDING";
   @NotNull
   public static final String SERVICE_STATE_STOP_PENDING = "STOP_PENDING";
   private static final long PROCESS_TIMEOUT_MS = 60000L;
   private static final long SERVICE_START_TIMEOUT = 600000L;
   private static final long SERVICE_START_POLL_INTERVAL = 250L;

   @Inject
   private BoschDevNodeCleanWatchdogService(Bes2BikeAdapter bes2Bike, ProcessUtils processUtils) {
      super(CollectionsKt.listOf(bes2Bike));
      this.bes2Bike = bes2Bike;
      this.processUtils = processUtils;
      this._serviceState = AbstractService.Companion.state(BoschDevNodeCleanStatus.NO_APPLICABLE_BUI_CONNECTED);
   }

   @NotNull
   public final StateFlow<BoschDevNodeCleanStatus> getServiceState() {
      return FlowKt.asStateFlow(this._serviceState);
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.transformLatest(this.bes2Bike.getConnectedBui(), new BoschDevNodeCleanWatchdogService.doInit$1(this, null)),
            new BoschDevNodeCleanWatchdogService.doInit$2(this, null)
         ),
         this.getScope()
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object checkServiceStateOrStartIt(
      FlowCollector<? super BoschDevNodeCleanStatus> $this$checkServiceStateOrStartIt, Continuation<? super Unit> $completion
   ) {
      BoschDevNodeCleanWatchdogService.checkServiceStateOrStartIt$1 $continuation;
      label216: {
         if ($completion instanceof BoschDevNodeCleanWatchdogService.checkServiceStateOrStartIt$1) {
            $continuation = (BoschDevNodeCleanWatchdogService.checkServiceStateOrStartIt$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label216;
            }
         }

         $continuation = new BoschDevNodeCleanWatchdogService.checkServiceStateOrStartIt$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      long maxIter;
      long i;
      Object serviceStateRaw;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            maxIter = 2400L;
            i = 1L;
            if (i > maxIter) {
               BoschDevNodeCleanStatus startErrorStatusInitial = BoschDevNodeCleanStatus.START_ERROR;
               $continuation.L$0 = null;
               $continuation.L$1 = null;
               $continuation.label = 10;
               if ($this$checkServiceStateOrStartIt.emit(startErrorStatusInitial, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
            }

            $continuation.L$0 = this;
            $continuation.L$1 = $this$checkServiceStateOrStartIt;
            $continuation.J$0 = maxIter;
            $continuation.J$1 = i;
            $continuation.label = 1;
            serviceStateRaw = this.getServiceState($continuation);
            if (serviceStateRaw == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            i = $continuation.J$1;
            maxIter = $continuation.J$0;
            $this$checkServiceStateOrStartIt = (FlowCollector)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            serviceStateRaw = $result;
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         case 3:
            i = $continuation.J$1;
            maxIter = $continuation.J$0;
            $this$checkServiceStateOrStartIt = (FlowCollector)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            $continuation.L$0 = this;
            $continuation.L$1 = $this$checkServiceStateOrStartIt;
            $continuation.J$0 = maxIter;
            $continuation.J$1 = i;
            $continuation.label = 4;
            serviceStateRaw = this.startService($continuation);
            if (serviceStateRaw == coroutineSuspended) {
               return coroutineSuspended;
            }

            if (!(Boolean)serviceStateRaw) {
               BoschDevNodeCleanStatus startErrorStatusServiceStartFailed = BoschDevNodeCleanStatus.START_ERROR;
               $continuation.L$0 = null;
               $continuation.L$1 = null;
               $continuation.label = 5;
               if ($this$checkServiceStateOrStartIt.emit(startErrorStatusServiceStartFailed, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
            }

            $continuation.L$0 = this;
            $continuation.L$1 = $this$checkServiceStateOrStartIt;
            $continuation.J$0 = maxIter;
            $continuation.J$1 = i;
            $continuation.label = 6;
            if (DelayKt.delay(250L, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }

            if (i == maxIter) {
               BoschDevNodeCleanStatus startErrorStatusMaxIterationsAfterStart = BoschDevNodeCleanStatus.START_ERROR;
               $continuation.L$0 = null;
               $continuation.L$1 = null;
               $continuation.label = 10;
               if ($this$checkServiceStateOrStartIt.emit(startErrorStatusMaxIterationsAfterStart, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
            }

            i++;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$checkServiceStateOrStartIt;
            $continuation.J$0 = maxIter;
            $continuation.J$1 = i;
            $continuation.label = 1;
            serviceStateRaw = this.getServiceState($continuation);
            if (serviceStateRaw == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 4:
            i = $continuation.J$1;
            maxIter = $continuation.J$0;
            $this$checkServiceStateOrStartIt = (FlowCollector)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            if (!(Boolean)$result) {
               BoschDevNodeCleanStatus startErrorStatusServiceStartFailedResume = BoschDevNodeCleanStatus.START_ERROR;
               $continuation.L$0 = null;
               $continuation.L$1 = null;
               $continuation.label = 5;
               if ($this$checkServiceStateOrStartIt.emit(startErrorStatusServiceStartFailedResume, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
            }

            $continuation.L$0 = this;
            $continuation.L$1 = $this$checkServiceStateOrStartIt;
            $continuation.J$0 = maxIter;
            $continuation.J$1 = i;
            $continuation.label = 6;
            if (DelayKt.delay(250L, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }

            if (i == maxIter) {
               BoschDevNodeCleanStatus startErrorStatusMaxIterationsAfterStartResume = BoschDevNodeCleanStatus.START_ERROR;
               $continuation.L$0 = null;
               $continuation.L$1 = null;
               $continuation.label = 10;
               if ($this$checkServiceStateOrStartIt.emit(startErrorStatusMaxIterationsAfterStartResume, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
            }

            i++;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$checkServiceStateOrStartIt;
            $continuation.J$0 = maxIter;
            $continuation.J$1 = i;
            $continuation.label = 1;
            serviceStateRaw = this.getServiceState($continuation);
            if (serviceStateRaw == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 5:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         case 6:
            i = $continuation.J$1;
            maxIter = $continuation.J$0;
            $this$checkServiceStateOrStartIt = (FlowCollector)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            if (i == maxIter) {
               BoschDevNodeCleanStatus startErrorStatusMaxIterationsAfterDelay = BoschDevNodeCleanStatus.START_ERROR;
               $continuation.L$0 = null;
               $continuation.L$1 = null;
               $continuation.label = 10;
               if ($this$checkServiceStateOrStartIt.emit(startErrorStatusMaxIterationsAfterDelay, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
            }

            i++;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$checkServiceStateOrStartIt;
            $continuation.J$0 = maxIter;
            $continuation.J$1 = i;
            $continuation.label = 1;
            serviceStateRaw = this.getServiceState($continuation);
            if (serviceStateRaw == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 7:
            i = $continuation.J$1;
            maxIter = $continuation.J$0;
            $this$checkServiceStateOrStartIt = (FlowCollector)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            $continuation.L$0 = this;
            $continuation.L$1 = $this$checkServiceStateOrStartIt;
            $continuation.J$0 = maxIter;
            $continuation.J$1 = i;
            $continuation.label = 8;
            if (DelayKt.delay(250L, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }

            if (i == maxIter) {
               BoschDevNodeCleanStatus startErrorStatusMaxIterationsBeforeDelay = BoschDevNodeCleanStatus.START_ERROR;
               $continuation.L$0 = null;
               $continuation.L$1 = null;
               $continuation.label = 10;
               if ($this$checkServiceStateOrStartIt.emit(startErrorStatusMaxIterationsBeforeDelay, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
            }

            i++;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$checkServiceStateOrStartIt;
            $continuation.J$0 = maxIter;
            $continuation.J$1 = i;
            $continuation.label = 1;
            serviceStateRaw = this.getServiceState($continuation);
            if (serviceStateRaw == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 8:
            i = $continuation.J$1;
            maxIter = $continuation.J$0;
            $this$checkServiceStateOrStartIt = (FlowCollector)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            if (i == maxIter) {
               BoschDevNodeCleanStatus startErrorStatusMaxIterationsAfterDelayResume = BoschDevNodeCleanStatus.START_ERROR;
               $continuation.L$0 = null;
               $continuation.L$1 = null;
               $continuation.label = 10;
               if ($this$checkServiceStateOrStartIt.emit(startErrorStatusMaxIterationsAfterDelayResume, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
            }

            i++;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$checkServiceStateOrStartIt;
            $continuation.J$0 = maxIter;
            $continuation.J$1 = i;
            $continuation.label = 1;
            serviceStateRaw = this.getServiceState($continuation);
            if (serviceStateRaw == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 9:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         case 10:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      do {
         switch (BoschDevNodeCleanWatchdogService.WhenMappings.$EnumSwitchMapping$0[((BoschDevNodeCleanWatchdogService.ServiceState)serviceStateRaw).ordinal()]) {
            case 1:
               BoschDevNodeCleanStatus runningStatus = BoschDevNodeCleanStatus.RUNNING;
               $continuation.L$0 = null;
               $continuation.L$1 = null;
               $continuation.label = 2;
               if ($this$checkServiceStateOrStartIt.emit(runningStatus, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
            case 2:
               BoschDevNodeCleanStatus startingStatus = BoschDevNodeCleanStatus.STARTING;
               $continuation.L$0 = this;
               $continuation.L$1 = $this$checkServiceStateOrStartIt;
               $continuation.J$0 = maxIter;
               $continuation.J$1 = i;
               $continuation.label = 3;
               if ($this$checkServiceStateOrStartIt.emit(startingStatus, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               $continuation.L$0 = this;
               $continuation.L$1 = $this$checkServiceStateOrStartIt;
               $continuation.J$0 = maxIter;
               $continuation.J$1 = i;
               $continuation.label = 4;
               serviceStateRaw = this.startService($continuation);
               if (serviceStateRaw == coroutineSuspended) {
                  return coroutineSuspended;
               }

               if (!(Boolean)serviceStateRaw) {
                  startingStatus = BoschDevNodeCleanStatus.START_ERROR;
                  $continuation.L$0 = null;
                  $continuation.L$1 = null;
                  $continuation.label = 5;
                  if ($this$checkServiceStateOrStartIt.emit(startingStatus, $continuation) == coroutineSuspended) {
                     return coroutineSuspended;
                  }

                  return Unit.INSTANCE;
               }

               $continuation.L$0 = this;
               $continuation.L$1 = $this$checkServiceStateOrStartIt;
               $continuation.J$0 = maxIter;
               $continuation.J$1 = i;
               $continuation.label = 6;
               if (DelayKt.delay(250L, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 3:
            case 4:
               BoschDevNodeCleanStatus startingStatusPending = BoschDevNodeCleanStatus.STARTING;
               $continuation.L$0 = this;
               $continuation.L$1 = $this$checkServiceStateOrStartIt;
               $continuation.J$0 = maxIter;
               $continuation.J$1 = i;
               $continuation.label = 7;
               if ($this$checkServiceStateOrStartIt.emit(startingStatusPending, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               $continuation.L$0 = this;
               $continuation.L$1 = $this$checkServiceStateOrStartIt;
               $continuation.J$0 = maxIter;
               $continuation.J$1 = i;
               $continuation.label = 8;
               if (DelayKt.delay(250L, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 5:
               BoschDevNodeCleanStatus missingStatus = BoschDevNodeCleanStatus.MISSING;
               $continuation.L$0 = null;
               $continuation.L$1 = null;
               $continuation.label = 9;
               if ($this$checkServiceStateOrStartIt.emit(missingStatus, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
         }

         if (i == maxIter) {
            BoschDevNodeCleanStatus startErrorStatusMaxIterations = BoschDevNodeCleanStatus.START_ERROR;
            $continuation.L$0 = null;
            $continuation.L$1 = null;
            $continuation.label = 10;
            if ($this$checkServiceStateOrStartIt.emit(startErrorStatusMaxIterations, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }

            return Unit.INSTANCE;
         }

         i++;
         $continuation.L$0 = this;
         $continuation.L$1 = $this$checkServiceStateOrStartIt;
         $continuation.J$0 = maxIter;
         $continuation.J$1 = i;
         $continuation.label = 1;
         serviceStateRaw = this.getServiceState($continuation);
      } while (serviceStateRaw != coroutineSuspended);

      return coroutineSuspended;
   }

   private final Object runScCommand(String[] args, Continuation<? super Execution> $completion) {
      ProcessUtils processUtilsLocal = this.processUtils;
      String[] scArgs = new String[]{"sc"};
      return processUtilsLocal.runCommand(60000L, ArraysKt.plus(scArgs, args), $completion);
   }

   private final Object getServiceState(Continuation<? super BoschDevNodeCleanWatchdogService.ServiceState> $completion) {
      BoschDevNodeCleanWatchdogService.getServiceState$1 $continuation;
      label56: {
         if ($completion instanceof BoschDevNodeCleanWatchdogService.getServiceState$1) {
            $continuation = (BoschDevNodeCleanWatchdogService.getServiceState$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label56;
            }
         }

         $continuation = new BoschDevNodeCleanWatchdogService.getServiceState$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object executionRaw;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            String[] stateStr = new String[]{"query", "BoschDevNodeService"};
            $continuation.label = 1;
            executionRaw = this.runScCommand(stateStr, $continuation);
            if (executionRaw == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            executionRaw = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Execution result = (Execution)executionRaw;
      if (result.getExitCode() == 0 && result.getErr().isEmpty()) {
         String stateStr = SequencesKt.firstOrNull(
            SequencesKt.map(
               SequencesKt.filter(
                  SequencesKt.map(CollectionsKt.asSequence(result.getOut()), BoschDevNodeCleanWatchdogService.getServiceState$stateStr$1.INSTANCE),
                  BoschDevNodeCleanWatchdogService.getServiceState$stateStr$2.INSTANCE
               ),
               BoschDevNodeCleanWatchdogService.getServiceState$stateStr$3.INSTANCE
            )
         );
         String stateStrValue = stateStr;
         if (stateStrValue != null) {
            switch (stateStrValue.hashCode()) {
               case -2026200673:
                  if (stateStrValue.equals("RUNNING")) {
                     return BoschDevNodeCleanWatchdogService.ServiceState.RUNNING;
                  }
                  break;
               case -1604609478:
                  if (stateStrValue.equals("STOP_PENDING")) {
                     return BoschDevNodeCleanWatchdogService.ServiceState.STOPPING;
                  }
                  break;
               case -1166336595:
                  if (stateStrValue.equals("STOPPED")) {
                     return BoschDevNodeCleanWatchdogService.ServiceState.STOPPED;
                  }
                  break;
               case 494741114:
                  if (stateStrValue.equals("START_PENDING")) {
                     return BoschDevNodeCleanWatchdogService.ServiceState.STARTING;
                  }
            }
         }

         return BoschDevNodeCleanWatchdogService.ServiceState.MISSING;
      } else {
         LOGGER.error("Error querying sc: {} | {}", Boxing.boxInt(result.getExitCode()), result.getErr());
         return BoschDevNodeCleanWatchdogService.ServiceState.MISSING;
      }
   }

   private final Object startService(Continuation<? super Boolean> $completion) {
      BoschDevNodeCleanWatchdogService.startService$1 $continuation;
      label51: {
         if ($completion instanceof BoschDevNodeCleanWatchdogService.startService$1) {
            $continuation = (BoschDevNodeCleanWatchdogService.startService$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label51;
            }
         }

         $continuation = new BoschDevNodeCleanWatchdogService.startService$1(this, $completion);
      }

      Object executionRaw;
      label55: {
         Object coroutineSuspended;
         label56: {
            Object $result = $continuation.result;
            coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  String[] scheduledTaskResult = new String[]{"start", "BoschDevNodeService"};
                  $continuation.L$0 = this;
                  $continuation.label = 1;
                  executionRaw = this.runScCommand(scheduledTaskResult, $continuation);
                  if (executionRaw == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break;
               case 1:

                  ResultKt.throwOnFailure($result);
                  executionRaw = $result;
                  break;
               case 2:

                  ResultKt.throwOnFailure($result);
                  executionRaw = $result;
                  break label56;
               case 3:
                  ResultKt.throwOnFailure($result);
                  executionRaw = $result;
                  break label55;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Execution defaultStartResult = (Execution)executionRaw;
            if (defaultStartResult.getExitCode() == 0) {
               return Boxing.boxBoolean(true);
            }

            LOGGER.debug("Couldn't start service regularly, trying scheduled task ({})", Boxing.boxInt(defaultStartResult.getExitCode()));
            ProcessUtils scheduledTaskProcessUtils = this.processUtils;
            String[] adminResult = new String[]{"schtasks", "/run", "/TN", "\"Bosch - start BoschDevNodeService\""};
            $continuation.L$0 = this;
            $continuation.label = 2;
            executionRaw = scheduledTaskProcessUtils.runCommand(60000L, adminResult, $continuation);
            if (executionRaw == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         Execution scheduledTaskResult = (Execution)executionRaw;
         if (scheduledTaskResult.getExitCode() == 0) {
            return Boxing.boxBoolean(true);
         }

         LOGGER.debug("Couldn't start service with scheduled task, trying with admin rights ({})", Boxing.boxInt(scheduledTaskResult.getExitCode()));
         ProcessUtils adminRightsProcessUtils = this.processUtils;
         String[] adminRightsArgs = new String[]{"powershell", "Start-Process", "sc", "-argumentList", "'start BoschDevNodeService'", "-Wait", "-verb", "RunAs"};
         $continuation.L$0 = null;
         $continuation.label = 3;
         executionRaw = adminRightsProcessUtils.runCommand(60000L, adminRightsArgs, $continuation);
         if (executionRaw == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      Execution adminResult = (Execution)executionRaw;
      if (adminResult.getExitCode() == 0) {
         return Boxing.boxBoolean(true);
      }

      LOGGER.error("Couldn't start service with admin rights ({})", Boxing.boxInt(adminResult.getExitCode()));
      return Boxing.boxBoolean(false);
   }

   public static final Object access$checkServiceStateOrStartIt(BoschDevNodeCleanWatchdogService $this, FlowCollector $receiver, Continuation $completion) {
      return $this.checkServiceStateOrStartIt($receiver, $completion);
   }

   // umbenannt: gleichnamige static final Methode in AbstractService (Java verbietet Verdecken); nur klassenintern benutzt

   public static final Logger access$getLOGGER$cp$BoschDevNodeCleanWatchdogService() {
      return LOGGER;
   }

   public static final MutableStateFlow access$get_serviceState$p(BoschDevNodeCleanWatchdogService $this) {
      return $this._serviceState;
   }

   public static final Object access$runScCommand(BoschDevNodeCleanWatchdogService $this, String[] args, Continuation $completion) {
      return $this.runScCommand(args, $completion);
   }

   public static final Object access$getServiceState(BoschDevNodeCleanWatchdogService $this, Continuation $completion) {
      return $this.getServiceState($completion);
   }

   public static final Object access$startService(BoschDevNodeCleanWatchdogService $this, Continuation $completion) {
      return $this.startService($completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0080T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0080T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0080T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0080T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0080T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0080T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/BoschDevNodeCleanWatchdogService$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "PROCESS_TIMEOUT_MS",
            "",
            "SERVICE_BOSCH_DEV_NODE_CLEAN_NAME",
            "",
            "SERVICE_BOSCH_DEV_NODE_CLEAN_SCHEDULED_TASK_NAME",
            "SERVICE_START_POLL_INTERVAL",
            "SERVICE_START_TIMEOUT",
            "SERVICE_STATE_RUNNING",
            "SERVICE_STATE_START_PENDING",
            "SERVICE_STATE_STOPPED",
            "SERVICE_STATE_STOP_PENDING",
            "eds-domain-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/BoschDevNodeCleanWatchdogService$ServiceState;",
            "",
            "(Ljava/lang/String;I)V",
            "RUNNING",
            "STOPPED",
            "STARTING",
            "STOPPING",
            "MISSING",
            "eds-domain-bes2"
      }
   )
   private enum ServiceState {
      RUNNING,
      STOPPED,
      STARTING,
      STOPPING,
      MISSING;

      private static final BoschDevNodeCleanWatchdogService.ServiceState[] $VALUES = $values();

      private static final BoschDevNodeCleanWatchdogService.ServiceState[] $values() {
         return new BoschDevNodeCleanWatchdogService.ServiceState[]{RUNNING, STOPPED, STARTING, STOPPING, MISSING};
      }
   }

   @DebugMetadata(
      f = "BoschDevNodeCleanWatchdogService.kt",
      l = {76, 78, 83, 84, 85, 88, 93, 94, 98, 104},
      i = {0, 0, 0, 0, 2, 2, 2, 2, 3, 3, 3, 3, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7},
      s = {
            "L$0",
            "L$1",
            "J$0",
            "J$1",
            "L$0",
            "L$1",
            "J$0",
            "J$1",
            "L$0",
            "L$1",
            "J$0",
            "J$1",
            "L$0",
            "L$1",
            "J$0",
            "J$1",
            "L$0",
            "L$1",
            "J$0",
            "J$1",
            "L$0",
            "L$1",
            "J$0",
            "J$1"
      },
      n = {
            "this",
            "$this$checkServiceStateOrStartIt",
            "maxIter",
            "i",
            "this",
            "$this$checkServiceStateOrStartIt",
            "maxIter",
            "i",
            "this",
            "$this$checkServiceStateOrStartIt",
            "maxIter",
            "i",
            "this",
            "$this$checkServiceStateOrStartIt",
            "maxIter",
            "i",
            "this",
            "$this$checkServiceStateOrStartIt",
            "maxIter",
            "i",
            "this",
            "$this$checkServiceStateOrStartIt",
            "maxIter",
            "i"
      },
      m = "checkServiceStateOrStartIt",
      c = "com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanWatchdogService"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class checkServiceStateOrStartIt$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      long J$0;
      long J$1;
      Object result;
      final BoschDevNodeCleanWatchdogService this$0;
      int label;

      checkServiceStateOrStartIt$1(BoschDevNodeCleanWatchdogService this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return BoschDevNodeCleanWatchdogService.access$checkServiceStateOrStartIt(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "BoschDevNodeCleanWatchdogService.kt",
      l = {63, 64},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanWatchdogService$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "Lkotlinx/coroutines/flow/FlowCollector;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/BoschDevNodeCleanStatus;",
            "it",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/BuiDevice;"
      }
   )
   static final class doInit$1
      extends SuspendLambda
      implements Function3<FlowCollector<? super BoschDevNodeCleanStatus>, BuiDevice, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      Object L$1;
      final BoschDevNodeCleanWatchdogService this$0;

      doInit$1(BoschDevNodeCleanWatchdogService $receiver, Continuation $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               FlowCollector $this$transformLatest = (FlowCollector)this.L$0;
               BuiDevice it = (BuiDevice)this.L$1;
               BuiDevice buiDevice = it;
               switch (BoschDevNodeCleanWatchdogService.doInit$1.WhenMappings.$EnumSwitchMapping$0[buiDevice.ordinal()]) {
                  case 1:
                  case 2:
                  case 3:
                  case 4:
                     BoschDevNodeCleanWatchdogService watchdogService = this.this$0;
                     Continuation continuation = this;
                     this.L$0 = null;
                     this.label = 1;
                     if (BoschDevNodeCleanWatchdogService.access$checkServiceStateOrStartIt(watchdogService, $this$transformLatest, continuation) == coroutineSuspended) {
                        return coroutineSuspended;
                     }

                     return Unit.INSTANCE;
                  default:
                     BoschDevNodeCleanStatus noApplicableBuiConnectedStatus = BoschDevNodeCleanStatus.NO_APPLICABLE_BUI_CONNECTED;
                     Continuation continuationForEmit = this;
                     this.L$0 = null;
                     this.label = 2;
                     if ($this$transformLatest.emit(noApplicableBuiConnectedStatus, continuationForEmit) == coroutineSuspended) {
                        return coroutineSuspended;
                     }

                     return Unit.INSTANCE;
               }
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            case 2:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @Nullable
      public final Object invoke(@NotNull FlowCollector<? super BoschDevNodeCleanStatus> p1, @NotNull BuiDevice p2, @Nullable Continuation<? super Unit> p3) {
         BoschDevNodeCleanWatchdogService.doInit$1 lambda = new BoschDevNodeCleanWatchdogService.doInit$1(this.this$0, p3);
         lambda.L$0 = p1;
         lambda.L$1 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }

      // $FF: synthetic class
      // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
      public static final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] mapping = new int[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.values().length];
            mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI330_APP.ordinal()] = 1;
            mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI330_FBL.ordinal()] = 2;
            mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI350_APP.ordinal()] = 3;
            mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI350_FBL.ordinal()] = 4;
            $EnumSwitchMapping$0 = mapping;
         }
      }
   }

   @DebugMetadata(
      f = "BoschDevNodeCleanWatchdogService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanWatchdogService$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/BoschDevNodeCleanStatus;"}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<BoschDevNodeCleanStatus, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BoschDevNodeCleanWatchdogService this$0;

      doInit$2(BoschDevNodeCleanWatchdogService $receiver, Continuation $completion) {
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
               BoschDevNodeCleanStatus it = (BoschDevNodeCleanStatus)this.L$0;
               BoschDevNodeCleanWatchdogService.access$getLOGGER$cp$BoschDevNodeCleanWatchdogService().debug("service state: {}", it);
               BoschDevNodeCleanWatchdogService.access$get_serviceState$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BoschDevNodeCleanWatchdogService.doInit$2 continuation = new BoschDevNodeCleanWatchdogService.doInit$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BoschDevNodeCleanStatus p1, @Nullable Continuation<? super Unit> p2) {
         return ((BoschDevNodeCleanWatchdogService.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BoschDevNodeCleanWatchdogService.kt",
      l = 112,
      i = {},
      s = {},
      n = {},
      m = "getServiceState",
      c = "com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanWatchdogService"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getServiceState$1 extends ContinuationImpl {
      Object result;
      final BoschDevNodeCleanWatchdogService this$0;
      int label;

      getServiceState$1(BoschDevNodeCleanWatchdogService this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return BoschDevNodeCleanWatchdogService.access$getServiceState(this.this$0, this);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "", "it", "invoke"}
   )
   static final class getServiceState$stateStr$1 extends Lambda<String> implements Function1<String, String> {
      public static final BoschDevNodeCleanWatchdogService.getServiceState$stateStr$1 INSTANCE = new BoschDevNodeCleanWatchdogService.getServiceState$stateStr$1();

      getServiceState$stateStr$1() {
         super(1);
      }

      @NotNull
      public final String invoke(@NotNull String it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return StringsKt.trim(it).toString();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}
   )
   static final class getServiceState$stateStr$2 extends Lambda<Boolean> implements Function1<String, Boolean> {
      public static final BoschDevNodeCleanWatchdogService.getServiceState$stateStr$2 INSTANCE = new BoschDevNodeCleanWatchdogService.getServiceState$stateStr$2();

      getServiceState$stateStr$2() {
         super(1);
      }

      @NotNull
      public final Boolean invoke(@NotNull String it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return KotlinBruecke.StringsKt_startsWith$default(it, "STATE", false, 2, null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "", "it", "invoke"}
   )
   static final class getServiceState$stateStr$3 extends Lambda<String> implements Function1<String, String> {
      public static final BoschDevNodeCleanWatchdogService.getServiceState$stateStr$3 INSTANCE = new BoschDevNodeCleanWatchdogService.getServiceState$stateStr$3();

      getServiceState$stateStr$3() {
         super(1);
      }

      @NotNull
      public final String invoke(@NotNull String it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return KotlinBruecke.StringsKt_substringAfterLast$default(it, " ", null, 2, null);
      }
   }

   @DebugMetadata(
      f = "BoschDevNodeCleanWatchdogService.kt",
      l = {133, 138, 145},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"this", "this"},
      m = "startService",
      c = "com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanWatchdogService"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class startService$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final BoschDevNodeCleanWatchdogService this$0;
      int label;

      startService$1(BoschDevNodeCleanWatchdogService this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return BoschDevNodeCleanWatchdogService.access$startService(this.this$0, this);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanWatchdogService.ServiceState.values().length];
         mapping[com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanWatchdogService.ServiceState.RUNNING.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanWatchdogService.ServiceState.STOPPED.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanWatchdogService.ServiceState.STARTING.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanWatchdogService.ServiceState.STOPPING.ordinal()] = 4;
         mapping[com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanWatchdogService.ServiceState.MISSING.ordinal()] = 5;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
