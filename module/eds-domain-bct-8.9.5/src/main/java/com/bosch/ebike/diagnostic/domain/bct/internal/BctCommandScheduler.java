package com.bosch.ebike.diagnostic.domain.bct.internal;

import com.bosch.ebike.diagnostic.base.domain.framework.util.threading.Sleeper;
import com.bosch.ebike.diagnostic.common.common.ThrowingRunnable;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctError;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctInterface;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctGeneralStatus;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import java.util.concurrent.CompletableFuture;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J`\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J$\u0010\u001b\u001a\u00020\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u001c\u001a\u00020\u0014H\u0002J\u0010\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\tH\u0002J4\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00140\b0 2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ^\u0010!\u001a\u00020\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\"\u001a\u00020\u0015J@\u0010#\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010$\u001a\u00020%H\u0002J$\u0010&\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u0013H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\u000f8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000\u00a8\u0006(",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctCommandScheduler;",
         "",
         "sleeper",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/util/threading/Sleeper;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/util/threading/Sleeper;)V",
         "batteryQueryCancelled",
         "",
         "lastTotalRuntime",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctError;",
         "",
         "scheduledTask",
         "Lcom/bosch/ebike/diagnostic/common/common/concurrent/Task;",
         "Ljava/lang/Void;",
         "taskFactory",
         "Lcom/bosch/ebike/diagnostic/common/common/concurrent/TaskFactory;",
         "createBctActionPollingTask",
         "Lcom/bosch/ebike/diagnostic/common/common/ThrowingRunnable;",
         "statusCallback",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "",
         "remainingRuntimeCallback",
         "totalRuntimeCallback",
         "disconnectTimeoutCallback",
         "bct",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctInterface;",
         "executeStatusCallbackIfQueryNotCancelled",
         "status",
         "logError",
         "it",
         "pollUntilBatteryQueryFinished",
         "Ljava/util/concurrent/CompletableFuture;",
         "startPollingAction",
         "stopPolling",
         "updateBctActionTime",
         "bctAction",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctAction;",
         "updateDisconnectTimeout",
         "Companion",
         "eds-domain-bct"
   }
)
public final class BctCommandScheduler {
   @NotNull
   public static final BctCommandScheduler.Companion Companion = new BctCommandScheduler.Companion(null);
   @NotNull
   private final Sleeper sleeper;
   @Inject
   private TaskFactory taskFactory;
   @Nullable
   private Task<Void> scheduledTask;
   private boolean batteryQueryCancelled;
   @NotNull
   private Either<BctError, Integer> lastTotalRuntime;
   private static final Logger LOGGER = LoggerFactory.getLogger(BctCommandScheduler.class);
   private static final long POLLING_PERIOD_BCT_ACTION_MS = 500L;
   private static final long POLLING_PERIOD_BATTERY_QUERY_MS = 200L;
   public static final int GET_STATUS_RETRIES = 90;
   @NotNull
   private static final BctStatusInfo BCT_NOT_RESPONSIVE_STATUS_INFO = new BctStatusInfo(
      BctGeneralStatus.UNKNOWN_HW_STATUS, BctOperationStatus.BCT_NOT_RESPONSIVE, BctProtocolError.NO_FAULT, null, 8, null
   );

   @Inject
   public BctCommandScheduler(@NotNull Sleeper sleeper) {
      super();
      Intrinsics.checkNotNullParameter(sleeper, "sleeper");
      this.sleeper = sleeper;
      Either lastTotalRuntimeRaw = Either.right(-1);
      Intrinsics.checkNotNullExpressionValue(lastTotalRuntimeRaw, "right(-1)");
      this.lastTotalRuntime = lastTotalRuntimeRaw;
   }

   public final synchronized void startPollingAction(
      @NotNull Function1<? super BctStatusInfo, Unit> statusCallback,
      @NotNull Function1<? super Integer, Unit> remainingRuntimeCallback,
      @NotNull Function1<? super Integer, Unit> totalRuntimeCallback,
      @NotNull Function1<? super Integer, Unit> disconnectTimeoutCallback,
      @NotNull BctInterface bct
   ) {
      Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
      Intrinsics.checkNotNullParameter(remainingRuntimeCallback, "remainingRuntimeCallback");
      Intrinsics.checkNotNullParameter(totalRuntimeCallback, "totalRuntimeCallback");
      Intrinsics.checkNotNullParameter(disconnectTimeoutCallback, "disconnectTimeoutCallback");
      Intrinsics.checkNotNullParameter(bct, "bct");
      this.stopPolling();
      Either lastTotalRuntimeRaw = Either.right(-1);
      Intrinsics.checkNotNullExpressionValue(lastTotalRuntimeRaw, "right(-1)");
      this.lastTotalRuntime = lastTotalRuntimeRaw;
      ThrowingRunnable updateTask = this.createBctActionPollingTask(
         statusCallback, remainingRuntimeCallback, totalRuntimeCallback, disconnectTimeoutCallback, bct
      );
      TaskFactory taskFactoryValue = this.taskFactory;
      if (this.taskFactory == null) {
         Intrinsics.throwUninitializedPropertyAccessException("taskFactory");
         taskFactoryValue = null;
      }

      this.scheduledTask = taskFactoryValue.create(updateTask).executeWithFixRate(0L, 500L);
   }

   @NotNull
   public final synchronized CompletableFuture<Either<BctError, BctStatusInfo>> pollUntilBatteryQueryFinished(
      @NotNull Function1<? super BctStatusInfo, Unit> statusCallback, @NotNull BctInterface bct
   ) {
      Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
      Intrinsics.checkNotNullParameter(bct, "bct");
      this.stopPolling();
      this.batteryQueryCancelled = false;
      CompletableFuture batteryQueryFuture = new CompletableFuture<Either>().completeAsync(() -> BctCommandScheduler.pollUntilBatteryQueryFinished$lambda$0(bct, statusCallback, this));
      Intrinsics.checkNotNullExpressionValue(batteryQueryFuture, "CompletableFuture<Either\u2026or(status))\n      }\n    }");
      return batteryQueryFuture;
   }

   private final void executeStatusCallbackIfQueryNotCancelled(Function1<? super BctStatusInfo, Unit> statusCallback, BctStatusInfo status) {
      if (!this.batteryQueryCancelled) {
         statusCallback.invoke(status);
      }
   }

   private final ThrowingRunnable createBctActionPollingTask(
      Function1<? super BctStatusInfo, Unit> statusCallback,
      Function1<? super Integer, Unit> remainingRuntimeCallback,
      Function1<? super Integer, Unit> totalRuntimeCallback,
      Function1<? super Integer, Unit> disconnectTimeoutCallback,
      BctInterface bct
   ) {
      return () -> BctCommandScheduler.createBctActionPollingTask$lambda$1(bct, statusCallback, this, remainingRuntimeCallback, totalRuntimeCallback, disconnectTimeoutCallback);
   }

   private final void updateBctActionTime(
      BctInterface bct, Function1<? super Integer, Unit> remainingRuntimeCallback, Function1<? super Integer, Unit> totalRuntimeCallback, BctAction bctAction
   ) {
      if (!this.lastTotalRuntime.isLeft()) {
         Object lastTotalRuntimeRight = this.lastTotalRuntime.getRight();
         Intrinsics.checkNotNullExpressionValue(lastTotalRuntimeRight, "lastTotalRuntime.right");
         if (((Number)lastTotalRuntimeRight).intValue() >= 0) {
            Either remainingRuntime = bctAction == BctAction.CAPACITY_TEST ? bct.getRemainingRuntimeMeasurement() : bct.getRemainingRuntimeDischarge();
            LOGGER.debug("Update remaining time: {}", remainingRuntime);
            remainingRuntime.handle(x$0 -> BctCommandScheduler.updateBctActionTime$lambda$4(this, (BctError)x$0), x$1 -> BctCommandScheduler.updateBctActionTime$lambda$5(remainingRuntimeCallback, (Integer)x$1));
            return;
         }
      }

      this.lastTotalRuntime = bctAction == BctAction.CAPACITY_TEST ? bct.getTotalRuntimeMeasurement() : bct.getTotalRuntimeDischarge();
      this.lastTotalRuntime.handle(x$0 -> BctCommandScheduler.updateBctActionTime$lambda$2(this, (BctError)x$0), x$1 -> BctCommandScheduler.updateBctActionTime$lambda$3(totalRuntimeCallback, (Integer)x$1));
      LOGGER.debug("Update total time: {}", this.lastTotalRuntime);
   }

   private final void updateDisconnectTimeout(BctInterface bct, Function1<? super Integer, Unit> disconnectTimeoutCallback) {
      Either disconnectTimeout = bct.getDisconnectTimeout();
      LOGGER.debug("Updated disconnect timeout: {}", disconnectTimeout);
      disconnectTimeout.handle(x$0 -> BctCommandScheduler.updateDisconnectTimeout$lambda$6(this, (BctError)x$0), x$1 -> BctCommandScheduler.updateDisconnectTimeout$lambda$7(disconnectTimeoutCallback, (Integer)x$1));
   }

   private final void logError(BctError it) {
      Logger logger = LOGGER;
      Object[] arguments = new Object[]{it.getStatus().getGeneralStatus(), it.getStatus().getOperationStatus(), it.getStatus().getBctProtocolError()};
      logger.warn("Could not get runtime. General status: {}, Operation status: {}, Protocol error: {}", arguments);
   }

   public final void stopPolling() {
      if (this.scheduledTask != null) {
         this.scheduledTask.cancel();
      }

      this.batteryQueryCancelled = true;
   }

   private static final Either pollUntilBatteryQueryFinished$lambda$0(BctInterface $bct, Function1 $statusCallback, BctCommandScheduler this$0) {
      Intrinsics.checkNotNullParameter($bct, "$bct");
      Intrinsics.checkNotNullParameter($statusCallback, "$statusCallback");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      BctStatusInfo status = $bct.getStatus();
      $statusCallback.invoke(status);
      int tries = 0;

      while (
         BctOperationStatus.Companion.getBATTERY_NOT_YET_CONNECTED_STATES().contains(status.getOperationStatus())
            && tries < 90
            && !this$0.batteryQueryCancelled
      ) {
         tries++;
         status = $bct.getStatus();
         this$0.executeStatusCallbackIfQueryNotCancelled($statusCallback, status);
         this$0.sleeper.threadSleep(200L);
      }

      Either queryResult;
      if (BctOperationStatus.Companion.getCONNECT_BATTERY_SUCCESSFUL_STATES().contains(status.getOperationStatus())) {
         queryResult = Either.right(status);
      } else {
         LOGGER.warn("Unexpected operationStatus '{}' after Battery Query Polling finished!", status.getOperationStatus());
         if (tries == 90) {
            status = BCT_NOT_RESPONSIVE_STATUS_INFO;
            this$0.executeStatusCallbackIfQueryNotCancelled($statusCallback, status);
         }

         queryResult = Either.left(new BctError(status));
      }

      return queryResult;
   }

   private static final void createBctActionPollingTask$lambda$1(
      BctInterface $bct,
      Function1 $statusCallback,
      BctCommandScheduler this$0,
      Function1 $remainingRuntimeCallback,
      Function1 $totalRuntimeCallback,
      Function1 $disconnectTimeoutCallback
   ) {
      Intrinsics.checkNotNullParameter($bct, "$bct");
      Intrinsics.checkNotNullParameter($statusCallback, "$statusCallback");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($remainingRuntimeCallback, "$remainingRuntimeCallback");
      Intrinsics.checkNotNullParameter($totalRuntimeCallback, "$totalRuntimeCallback");
      Intrinsics.checkNotNullParameter($disconnectTimeoutCallback, "$disconnectTimeoutCallback");
      BctStatusInfo bctStatusInfo = $bct.getStatus();
      $statusCallback.invoke(bctStatusInfo);
      BctOperationStatus operationStatus = bctStatusInfo.getOperationStatus();
      if (operationStatus == BctOperationStatus.MEASUREMENT_RUNNING) {
         this$0.updateBctActionTime($bct, $remainingRuntimeCallback, $totalRuntimeCallback, BctAction.CAPACITY_TEST);
      } else if (operationStatus == BctOperationStatus.DISCHARGE_RUNNING) {
         this$0.updateBctActionTime($bct, $remainingRuntimeCallback, $totalRuntimeCallback, BctAction.WINTER_STORAGE);
      } else if (BctOperationStatus.Companion.getINTERRUPTED_STATES().contains(operationStatus)) {
         this$0.updateDisconnectTimeout($bct, $disconnectTimeoutCallback);
      } else if (BctOperationStatus.Companion.getTERMINAL_STATES().contains(operationStatus)) {
         this$0.stopPolling();
      } else if (!BctOperationStatus.Companion.getJUST_CONTINUE_POLLING_STATES().contains(operationStatus)) {
         Logger logger = LOGGER;
         Object[] arguments = new Object[]{
            bctStatusInfo.getGeneralStatus(), bctStatusInfo.getOperationStatus(), bctStatusInfo.getBctProtocolError(), bctStatusInfo.getOptionalErrorText()
         };
         logger.warn(
            "Reached unexpected state while polling for new states:\n          GeneralState: {}\n          OperationState: {}\n          ProtocolError: {}\n          Additional: {}",
            arguments
         );
      }
   }

   private static final void updateBctActionTime$lambda$2(BctCommandScheduler this$0, BctError it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      this$0.logError(it);
   }

   private static final void updateBctActionTime$lambda$3(Function1 $tmp0, Integer p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      $tmp0.invoke(p0);
   }

   private static final void updateBctActionTime$lambda$4(BctCommandScheduler this$0, BctError it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      this$0.logError(it);
   }

   private static final void updateBctActionTime$lambda$5(Function1 $tmp0, Integer p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      $tmp0.invoke(p0);
   }

   private static final void updateDisconnectTimeout$lambda$6(BctCommandScheduler this$0, BctError it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      this$0.logError(it);
   }

   private static final void updateDisconnectTimeout$lambda$7(Function1 $tmp0, Integer p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      $tmp0.invoke(p0);
   }

   public static final BctStatusInfo access$getBCT_NOT_RESPONSIVE_STATUS_INFO$cp() {
      return BCT_NOT_RESPONSIVE_STATUS_INFO;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctCommandScheduler$Companion;",
            "",
            "()V",
            "BCT_NOT_RESPONSIVE_STATUS_INFO",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
            "getBCT_NOT_RESPONSIVE_STATUS_INFO",
            "()Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
            "GET_STATUS_RETRIES",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "POLLING_PERIOD_BATTERY_QUERY_MS",
            "",
            "POLLING_PERIOD_BCT_ACTION_MS",
            "eds-domain-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final BctStatusInfo getBCT_NOT_RESPONSIVE_STATUS_INFO() {
         return BctCommandScheduler.access$getBCT_NOT_RESPONSIVE_STATUS_INFO$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
