package com.bosch.ebike.diagnostic.domain.bct.internal;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctError;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.google.inject.Inject;
import java.text.MessageFormat;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0016\u0018\u0000 62\u00020\u0001:\u00016B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0002J'\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\n2\u0006\u0010\u000e\u001a\u00020\bH\u0002\u00a2\u0006\u0002\u0010\u000fJ!\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u0012\u001a\u00020\bH\u0002\u00a2\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\bH\u0014J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\"\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u000b2\u0006\u0010\u001b\u001a\u00020\rH\u0002J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\rH\u0002J\u0012\u0010\u001e\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020!H\u0002J\"\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u000b2\u0006\u0010\u001d\u001a\u00020\rH\u0002J)\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\bH\u0002\u00a2\u0006\u0002\u0010\u0013J\u0017\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010!H\u0002\u00a2\u0006\u0002\u0010%J\u0010\u0010&\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\rH\u0002J\u0010\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020!H\u0002J\u0010\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\rH\u0002J\u0010\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020\rH\u0002J\u0010\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020!H\u0002J!\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\u000e\u001a\u00020\bH\u0002\u00a2\u0006\u0002\u0010\u0013J\b\u0010/\u001a\u00020\bH\u0016J\u001c\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u00101\u001a\u00020\bH\u0002J$\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J!\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\u000e\u001a\u00020\bH\u0002\u00a2\u0006\u0002\u0010\u0013J\u0010\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00067",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "bctService",
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctServiceImpl;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctServiceImpl;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "clearBbpDetails",
         "",
         "connectBattery",
         "Ljava/util/concurrent/CompletableFuture;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctError;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "unused",
         "(Lkotlin/Unit;)Ljava/util/concurrent/CompletableFuture;",
         "deleteAllIssues",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "unit",
         "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "doInit",
         "doStartBctAction",
         "bctAction",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctAction;",
         "getBctActionIssues",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
         "bctStatusInfo",
         "handleNewlyConnectedBct",
         "status",
         "handleStateChange",
         "loadDisconnectTimeout",
         "disconnectTimeout",
         "",
         "loadIssues",
         "loadMeasuredCapacity",
         "measuredCapacity",
         "(Ljava/lang/Integer;)V",
         "loadMeasuredCapacityIfNeeded",
         "loadRemainingRuntimeActivity",
         "remainingRuntime",
         "loadStatus",
         "it",
         "loadStatusCallback",
         "loadTotalRuntimeActivity",
         "totalRuntime",
         "reinitBattery",
         "shutdown",
         "startBctAction",
         "startBctServiceSubscriptions",
         "startWinterStorageWhenSocIsEnough",
         "stopBctAction",
         "updateBctCountDp",
         "numberOfBcts",
         "Companion",
         "eds-domain-bct"
   }
)
public final class BctParticipant extends LegacyParticipant {
   @NotNull
   public static final BctParticipant.Companion Companion = new BctParticipant.Companion(null);
   @NotNull
   private final BctServiceImpl bctService;
   @NotNull
   private final Settings settings;
   @JvmField
   @NotNull
   public static final Logger LOGGER;
   private static final int MAX_SOC_FOR_BLOCKING_DISCHARGE = 60;
   @NotNull
   public static final String BLOCKED_DISCHARGE_ERROR = "Can not start winter storage as SoC is {0}% which is less than or equal to 60%";

   @Inject
   public BctParticipant(@NotNull BctServiceImpl bctService, @NotNull Settings settings) {
      super(BctAddress.INSTANCE, CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(bctService, "bctService");
      Intrinsics.checkNotNullParameter(settings, "settings");
      this.bctService = bctService;
      this.settings = settings;
   }

   @Override
   protected void doInit() {
      this.registerDataPoint(BctAddress.DataPoints.BctDetails.INSTANCE);
      this.registerDataPoint(BctAddress.DataPoints.NumberOfBcts.INSTANCE, 0);
      this.registerDataPoint(BctAddress.DataPoints.Issues.INSTANCE, CollectionsKt.emptyList());
      this.registerDataPoint(
         BctAddress.DataPoints.BbpDetails.INSTANCE, new BbpDetails(null, null, null, null, null, null, null, null, null, null, null, 2047, null)
      );
      this.registerDataPoint(BctAddress.DataPoints.Status.INSTANCE, BctStatusInfo.Companion.getNOT_CONNECTED_STATUS_INFO());
      this.registerDataPoint(BctAddress.DataPoints.RemainingRuntimeAction.INSTANCE);
      this.registerDataPoint(BctAddress.DataPoints.TotalRuntimeAction.INSTANCE);
      this.registerDataPoint(BctAddress.DataPoints.DisconnectTimeout.INSTANCE);
      this.registerDataPoint(BctAddress.DataPoints.BbpSpecialStates.INSTANCE);
      this.registerDataPoint(BctAddress.DataPoints.MeasuredCapacity.INSTANCE);
      this.registerMethodWrapped(BctAddress.Methods.ConnectBattery.INSTANCE, new BctParticipant.doInit$1(this));
      this.registerMethod(BctAddress.Methods.DeleteAllIssues.INSTANCE, new BctParticipant.doInit$2(this));
      this.registerMethod(BctAddress.Methods.LoadIssues.INSTANCE, new BctParticipant.doInit$3(this));
      this.registerMethod(BctAddress.Methods.MapStatusToBctActionIssues.INSTANCE, new BctParticipant.doInit$4(this));
      this.settings.subscribe(Setting.Language, x$0 -> BctParticipant.doInit$lambda$1(this, (BdLanguage)x$0));
      this.registerMethod(BctAddress.Methods.StartBctAction.INSTANCE, new BctParticipant.doInit$6(this));
      this.registerMethod(BctAddress.Methods.ReinitBattery.INSTANCE, new BctParticipant.doInit$7(this));
      this.registerMethod(BctAddress.Methods.StopBctAction.INSTANCE, new BctParticipant.doInit$8(this));
      this.afterInitialization(this.bctService, () -> BctParticipant.doInit$lambda$2(this));
   }

   private final void startBctServiceSubscriptions() {
      FlowKt.launchIn(FlowKt.onEach(this.bctService.getBbpDetails(), new BctParticipant.startBctServiceSubscriptions$1(this, null)), this.getScope());
   }

   private final Either<ErrorResult, List<BctIssue>> getBctActionIssues(BctStatusInfo bctStatusInfo) {
      Either bctActionIssuesRaw = this.bctService.getBctActionIssues(bctStatusInfo);
      Intrinsics.checkNotNull(
         bctActionIssuesRaw,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.common.common.either.Either<com.bosch.ebike.diagnostic.common.common.ErrorResult, kotlin.collections.List<com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue>>"
      );
      return bctActionIssuesRaw;
   }

   private final Either<ErrorResult, BctStatusInfo> deleteAllIssues(Unit unit) {
      Either deleteAllIssuesRaw = this.bctService.deleteAllIssues().observeRight(x$0 -> BctParticipant.deleteAllIssues$lambda$3(this, (BctStatusInfo)x$0));
      Intrinsics.checkNotNull(
         deleteAllIssuesRaw,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.common.common.either.Either<com.bosch.ebike.diagnostic.common.common.ErrorResult, com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo>"
      );
      return deleteAllIssuesRaw;
   }

   private final void handleStateChange(BctStatusInfo status) {
      if (status != null) {
         this.update(BctAddress.DataPoints.BbpSpecialStates.INSTANCE, this.bctService.bctOperationStatusToBatterySpecialState(status.getOperationStatus()));
         this.bctService.loadBbpDataIfNeeded(status);
         this.loadMeasuredCapacityIfNeeded(status);
      }
   }

   private final void loadMeasuredCapacityIfNeeded(BctStatusInfo status) {
      Integer measuredCapacityDpValue = this.readOwn(BctAddress.DataPoints.MeasuredCapacity.INSTANCE);
      if (BctOperationStatus.Companion.getMEASUREMENT_FINISHED_OR_ERROR_STATES().contains(status.getOperationStatus())) {
         if (measuredCapacityDpValue == null) {
            this.bctService.getMeasuredCapacity().handle(x$0 -> BctParticipant.loadMeasuredCapacityIfNeeded$lambda$4(this, (BctError)x$0), this::loadMeasuredCapacity);
         }
      } else if (measuredCapacityDpValue != null) {
         this.loadMeasuredCapacity(null);
      }
   }

   private final Either<ErrorResult, Unit> startBctAction(BctAction bctAction) {
      LOGGER.info("startBctAction was invoked: {}", bctAction);
      Either actionResult;
      if (bctAction == BctAction.WINTER_STORAGE) {
         CompletableFuture future = this.connectBattery(Unit.INSTANCE);
         try {
            actionResult = (Either)future.thenApply(x$0 -> BctParticipant.startBctAction$lambda$5(this, bctAction, (Either)x$0)).get();
         } catch (InterruptedException | ExecutionException e) {
            throw BctParticipant.<RuntimeException>$sneakyThrow(e);
         }
         Intrinsics.checkNotNullExpressionValue(actionResult, "{\n      val future = con\u2026    }\n      }.get()\n    }");
         actionResult = actionResult;
      } else {
         actionResult = this.doStartBctAction(bctAction);
      }

      return actionResult;
   }

   private final Either<ErrorResult, Unit> startWinterStorageWhenSocIsEnough(BctStatusInfo bctStatusInfo, BctAction bctAction) {
      BbpDetails bbpDetails = this.readOwn(BctAddress.DataPoints.BbpDetails.INSTANCE);
      Integer soc = bbpDetails != null ? bbpDetails.getSoc() : null;
      Either actionResult;
      if (soc != null && soc < 60) {
         Object[] formatArguments = new Object[]{soc};
         String errorText = MessageFormat.format("Can not start winter storage as SoC is {0}% which is less than or equal to 60%", formatArguments);
         Intrinsics.checkNotNullExpressionValue(errorText, "format(BLOCKED_DISCHARGE_ERROR, soc)");
         Either blockedResult = Either.left(new BctError(bctStatusInfo.withErrorText(errorText)));
         Intrinsics.checkNotNullExpressionValue(blockedResult, "left(\n      BctError(bct\u2026_DISCHARGE_ERROR, soc))))");
         actionResult = blockedResult;
      } else {
         actionResult = this.doStartBctAction(bctAction);
      }

      return actionResult;
   }

   private final Either<ErrorResult, Unit> doStartBctAction(BctAction bctAction) {
      this.loadTotalRuntimeActivity(-1);
      this.loadRemainingRuntimeActivity(-1);
      Either startBctActionResultRaw = this.bctService
         .startBctAction(
            bctAction,
            new BctParticipant.doStartBctAction$1(this),
            new BctParticipant.doStartBctAction$2(this),
            new BctParticipant.doStartBctAction$3(this),
            new BctParticipant.doStartBctAction$4(this)
         );
      Intrinsics.checkNotNull(
         startBctActionResultRaw,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.common.common.either.Either<com.bosch.ebike.diagnostic.common.common.ErrorResult, kotlin.Unit>"
      );
      return startBctActionResultRaw;
   }

   private final void loadStatus(BctStatusInfo it) {
      this.update(BctAddress.DataPoints.Status.INSTANCE, it);
   }

   private final void loadStatusCallback(BctStatusInfo it) {
      this.loadStatus(it);
      if (it.getOperationStatus() == BctOperationStatus.BATTERY_DATA_QUERY_ERROR && it.getBctProtocolError() != BctProtocolError.BATTERY_NOT_FULLY_CHARGED) {
         this.clearBbpDetails();
      }
   }

   @Override
   public void shutdown() {
      super.shutdown();
      this.bctService.unsubscribeFromBctCount$eds_domain_bct(new BctParticipant.shutdown$1(this));
   }

   private final CompletableFuture<Either<BctError, BctStatusInfo>> connectBattery(Unit unused) {
      CompletableFuture future = this.bctService.connectBattery(new BctParticipant.connectBattery$future$1(this));
      CompletableFuture connectBatteryFuture = future.thenApply(x$0 -> BctParticipant.connectBattery$lambda$8(this, (Either)x$0));
      Intrinsics.checkNotNullExpressionValue(connectBatteryFuture, "future.thenApply {\n     \u2026        })\n      it\n    }");
      return connectBatteryFuture;
   }

   private final Either<ErrorResult, Unit> reinitBattery(Unit unused) {
      Either reinitBatteryResultRaw = this.bctService.reinitBattery().observeLeft(BctParticipant::reinitBattery$lambda$9).observeRight(x$0 -> BctParticipant.reinitBattery$lambda$10(this, (Unit)x$0));
      Intrinsics.checkNotNull(
         reinitBatteryResultRaw,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.common.common.either.Either<com.bosch.ebike.diagnostic.common.common.ErrorResult, kotlin.Unit>"
      );
      return reinitBatteryResultRaw;
   }

   private final void updateBctCountDp(int numberOfBcts) {
      this.update(BctAddress.DataPoints.NumberOfBcts.INSTANCE, numberOfBcts);
      if (numberOfBcts > 0) {
         this.update(BctAddress.DataPoints.BctDetails.INSTANCE, this.bctService.getBctDetails());
         BctStatusInfo status = this.bctService.getStatus();
         this.loadStatus(status);
         this.handleNewlyConnectedBct(status);
      } else {
         this.loadStatus(BctStatusInfo.Companion.getNOT_CONNECTED_STATUS_INFO());
         this.clearBbpDetails();
      }
   }

   private final void handleNewlyConnectedBct(BctStatusInfo status) {
      BctOperationStatus operationStatus = status.getOperationStatus();
      if (operationStatus == BctOperationStatus.BATTERY_DATA_QUERY_FINISHED) {
         this.bctService.loadBbpDetails();
         this.loadIssues(status);
      } else if (BctOperationStatus.Companion.getBCT_ACTION_RUNNING_OR_INTERRUPTED_STATES().contains(operationStatus)) {
         this.bctService
            .startPollingBctAction(
               new BctParticipant.handleNewlyConnectedBct$1(this),
               new BctParticipant.handleNewlyConnectedBct$2(this),
               new BctParticipant.handleNewlyConnectedBct$3(this),
               new BctParticipant.handleNewlyConnectedBct$4(this)
            );
      } else if (operationStatus == BctOperationStatus.BATTERY_DATA_QUERY_RUNNING) {
         this.bctService.startPollingBatteryQuery(new BctParticipant.handleNewlyConnectedBct$5(this));
      } else {
         this.loadIssues(status);
      }
   }

   private final Either<ErrorResult, List<BctIssue>> loadIssues(Unit unit) {
      return this.loadIssues(this.bctService.getStatus());
   }

   static Either loadIssues$default(BctParticipant $this, Unit unit, int mask, Object marker) {
      if ((mask & 1) != 0) {
         unit = Unit.INSTANCE;
      }

      return $this.loadIssues(unit);
   }

   private final Either<ErrorResult, List<BctIssue>> loadIssues(BctStatusInfo status) {
      Either response = this.bctService.getIssues(status);
      response.handleRight(x$0 -> BctParticipant.loadIssues$lambda$11(this, (List)x$0));
      Intrinsics.checkNotNull(
         response,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.common.common.either.Either<com.bosch.ebike.diagnostic.common.common.ErrorResult, kotlin.collections.List<com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue>>"
      );
      return response;
   }

   private final void clearBbpDetails() {
      this.bctService.clearBbpDetails();
   }

   private final void loadRemainingRuntimeActivity(int remainingRuntime) {
      this.update(BctAddress.DataPoints.RemainingRuntimeAction.INSTANCE, remainingRuntime);
   }

   private final void loadTotalRuntimeActivity(int totalRuntime) {
      this.update(BctAddress.DataPoints.TotalRuntimeAction.INSTANCE, totalRuntime);
   }

   private final void loadDisconnectTimeout(int disconnectTimeout) {
      this.update(BctAddress.DataPoints.DisconnectTimeout.INSTANCE, disconnectTimeout);
   }

   private final void loadMeasuredCapacity(Integer measuredCapacity) {
      this.update(BctAddress.DataPoints.MeasuredCapacity.INSTANCE, measuredCapacity);
   }

   private final Either<ErrorResult, Unit> stopBctAction(Unit unused) {
      Either response = this.bctService.stopBctAction();
      this.update(BctAddress.DataPoints.Status.INSTANCE, this.bctService.getStatus());
      Intrinsics.checkNotNull(
         response,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.common.common.either.Either<com.bosch.ebike.diagnostic.common.common.ErrorResult, kotlin.Unit>"
      );
      return response;
   }

   private static final void doInit$lambda$1(BctParticipant this$0, BdLanguage it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(it, "it");
      Object numberOfBcts = this$0.readOwn(BctAddress.DataPoints.NumberOfBcts.INSTANCE);
      Intrinsics.checkNotNull(numberOfBcts);
      if (((Number)numberOfBcts).intValue() > 0) {
         BctStatusInfo status = this$0.readOwn(BctAddress.DataPoints.Status.INSTANCE);
         if (status != null) {
            BctStatusInfo itx = status;
            this$0.loadStatus(itx);
            this$0.loadIssues(itx);
         }
      }
   }

   private static final void doInit$lambda$2(BctParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.bctService.subscribeToBctCount$eds_domain_bct(new BctParticipant.doInit$9$1(this$0));
      this$0.updateBctCountDp(this$0.bctService.getBctCount$eds_domain_bct());
      this$0.subscribeToDataPoint(BctAddress.DataPoints.Status.INSTANCE, new BctParticipant.doInit$9$2(this$0));
      this$0.startBctServiceSubscriptions();
   }

   private static final void deleteAllIssues$lambda$3(BctParticipant this$0, BctStatusInfo it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      this$0.loadIssues(it);
   }

   private static final void loadMeasuredCapacityIfNeeded$lambda$4(BctParticipant this$0, BctError it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.loadMeasuredCapacity(null);
   }

   private static final Either startBctAction$lambda$5(BctParticipant this$0, BctAction $bctAction, Either connectBatteryResult) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($bctAction, "$bctAction");
      Either actionResult;
      if (connectBatteryResult.isLeft()) {
         Object errorResult = connectBatteryResult.getLeft();
         Intrinsics.checkNotNull(errorResult, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.common.common.ErrorResult");
         Either leftResult = Either.left((ErrorResult)errorResult);
         Intrinsics.checkNotNullExpressionValue(leftResult, "{\n          Either.left(\u2026as ErrorResult)\n        }");
         actionResult = leftResult;
      } else {
         Object status = connectBatteryResult.getRight();
         Intrinsics.checkNotNullExpressionValue(status, "connectBatteryResult.right");
         actionResult = this$0.startWinterStorageWhenSocIsEnough((BctStatusInfo)status, $bctAction);
      }

      return actionResult;
   }

   private static final void connectBattery$lambda$8$lambda$6(BctParticipant this$0, BctError error) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (!BctOperationStatus.Companion.getBCT_ACTION_RUNNING_OR_INTERRUPTED_STATES().contains(error.getStatus().getOperationStatus())) {
         this$0.clearBbpDetails();
      }
   }

   private static final void connectBattery$lambda$8$lambda$7(BctParticipant this$0, BctStatusInfo it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.bctService.loadBbpDetails();
      this$0.loadStatus(this$0.bctService.getStatus());
   }

   private static final Either connectBattery$lambda$8(BctParticipant this$0, Either it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      it.handle(x$0 -> BctParticipant.connectBattery$lambda$8$lambda$6(this$0, (BctError)x$0), x$0 -> BctParticipant.connectBattery$lambda$8$lambda$7(this$0, (BctStatusInfo)x$0));
      return it;
   }

   private static final void reinitBattery$lambda$9(BctError it) {
      LOGGER.error("Error during reinit battery {}", it.getStatus());
   }

   private static final void reinitBattery$lambda$10(BctParticipant this$0, Unit it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.clearBbpDetails();
      this$0.update(BctAddress.DataPoints.Status.INSTANCE, this$0.bctService.getStatus());
   }

   private static final void loadIssues$lambda$11(BctParticipant this$0, List it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.update(BctAddress.DataPoints.Issues.INSTANCE, it);
   }

   public static final CompletableFuture access$connectBattery(BctParticipant $this, Unit unused) {
      return $this.connectBattery(unused);
   }

   public static final Either access$deleteAllIssues(BctParticipant $this, Unit unit) {
      return $this.deleteAllIssues(unit);
   }

   public static final Either access$loadIssues(BctParticipant $this, Unit unit) {
      return $this.loadIssues(unit);
   }

   public static final Either access$getBctActionIssues(BctParticipant $this, BctStatusInfo bctStatusInfo) {
      return $this.getBctActionIssues(bctStatusInfo);
   }

   public static final Either access$startBctAction(BctParticipant $this, BctAction bctAction) {
      return $this.startBctAction(bctAction);
   }

   public static final Either access$reinitBattery(BctParticipant $this, Unit unused) {
      return $this.reinitBattery(unused);
   }

   public static final Either access$stopBctAction(BctParticipant $this, Unit unused) {
      return $this.stopBctAction(unused);
   }

   public static final void access$update(BctParticipant $this, DataPoint d, Object data) {
      $this.update(d, data);
   }

   public static final void access$loadStatusCallback(BctParticipant $this, BctStatusInfo it) {
      $this.loadStatusCallback(it);
   }

   public static final void access$loadRemainingRuntimeActivity(BctParticipant $this, int remainingRuntime) {
      $this.loadRemainingRuntimeActivity(remainingRuntime);
   }

   public static final void access$loadTotalRuntimeActivity(BctParticipant $this, int totalRuntime) {
      $this.loadTotalRuntimeActivity(totalRuntime);
   }

   public static final void access$loadDisconnectTimeout(BctParticipant $this, int disconnectTimeout) {
      $this.loadDisconnectTimeout(disconnectTimeout);
   }

   public static final void access$updateBctCountDp(BctParticipant $this, int numberOfBcts) {
      $this.updateBctCountDp(numberOfBcts);
   }

   public static final void access$loadStatus(BctParticipant $this, BctStatusInfo it) {
      $this.loadStatus(it);
   }

   public static final void access$handleStateChange(BctParticipant $this, BctStatusInfo status) {
      $this.handleStateChange(status);
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException $sneakyThrow(Throwable t) throws T {
      throw (T)t; // Kotlin kennt keine geprüften Ausnahmen: unverändert weiterwerfen
   }

   static {
      Logger logger = LoggerFactory.getLogger(BctParticipant.class);
      Intrinsics.checkNotNullExpressionValue(logger, "getLogger(BctParticipant::class.java)");
      LOGGER = logger;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctParticipant$Companion;",
            "",
            "()V",
            "BLOCKED_DISCHARGE_ERROR",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "MAX_SOC_FOR_BLOCKING_DISCHARGE",
            "",
            "eds-domain-bct"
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
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "status", "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;", "invoke"}
   )
   static final class connectBattery$future$1 extends Lambda implements Function1 {
      final BctParticipant this$0;

      connectBattery$future$1(BctParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(@NotNull BctStatusInfo status) {
         Intrinsics.checkNotNullParameter(status, "status");
         BctParticipant.access$loadStatus(this.this$0, status);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1) {
         this.invoke((BctStatusInfo)p1);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;", "invoke"}
   )
   static final class handleNewlyConnectedBct$5 extends Lambda implements Function1 {
      final BctParticipant this$0;

      handleNewlyConnectedBct$5(BctParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(@NotNull BctStatusInfo it) {
         Intrinsics.checkNotNullParameter(it, "it");
         BctParticipant.access$loadStatus(this.this$0, it);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1) {
         this.invoke((BctStatusInfo)p1);
         return Unit.INSTANCE;
      }
   }

   @DebugMetadata(
      f = "BctParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.bct.internal.BctParticipant$startBctServiceSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;"}
   )
   static final class startBctServiceSubscriptions$1 extends SuspendLambda implements Function2<BbpDetails, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctParticipant this$0;

      startBctServiceSubscriptions$1(BctParticipant $receiver, Continuation $completion) {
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
               BbpDetails it = (BbpDetails)this.L$0;
               BctParticipant.access$update(this.this$0, BctAddress.DataPoints.BbpDetails.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BctParticipant.startBctServiceSubscriptions$1 continuation = new BctParticipant.startBctServiceSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BbpDetails p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctParticipant.startBctServiceSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class doInit$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doInit$1(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "connectBattery", "connectBattery(Lkotlin/Unit;)Ljava/util/concurrent/CompletableFuture;", 0);
      }

      public final CompletableFuture invoke(Unit p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return BctParticipant.access$connectBattery((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         return this.invoke((Unit)p0);
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class doInit$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doInit$2(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "deleteAllIssues", "deleteAllIssues(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }

      public final Either invoke(Unit p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return BctParticipant.access$deleteAllIssues((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         return this.invoke((Unit)p0);
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class doInit$3 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doInit$3(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "loadIssues", "loadIssues(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }

      public final Either invoke(Unit p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return BctParticipant.access$loadIssues((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         return this.invoke((Unit)p0);
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class doInit$4 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doInit$4(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "getBctActionIssues", "getBctActionIssues(Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }

      public final Either invoke(BctStatusInfo p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return BctParticipant.access$getBctActionIssues((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         return this.invoke((BctStatusInfo)p0);
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class doInit$6 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doInit$6(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "startBctAction", "startBctAction(Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctAction;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }

      public final Either invoke(BctAction p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return BctParticipant.access$startBctAction((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         return this.invoke((BctAction)p0);
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class doInit$7 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doInit$7(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "reinitBattery", "reinitBattery(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }

      public final Either invoke(Unit p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return BctParticipant.access$reinitBattery((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         return this.invoke((Unit)p0);
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class doInit$8 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doInit$8(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "stopBctAction", "stopBctAction(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }

      public final Either invoke(Unit p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return BctParticipant.access$stopBctAction((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         return this.invoke((Unit)p0);
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class doInit$9$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doInit$9$1(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "updateBctCountDp", "updateBctCountDp(I)V", 0);
      }

      public final void invoke(int p0) {
         BctParticipant.access$updateBctCountDp((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         this.invoke(((Number)p0).intValue());
         return Unit.INSTANCE;
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class doInit$9$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doInit$9$2(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "handleStateChange", "handleStateChange(Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;)V", 0);
      }

      public final void invoke(BctStatusInfo p0) {
         BctParticipant.access$handleStateChange((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         this.invoke((BctStatusInfo)p0);
         return Unit.INSTANCE;
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class doStartBctAction$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doStartBctAction$1(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "loadStatusCallback", "loadStatusCallback(Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;)V", 0);
      }

      public final void invoke(BctStatusInfo p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         BctParticipant.access$loadStatusCallback((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         this.invoke((BctStatusInfo)p0);
         return Unit.INSTANCE;
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class doStartBctAction$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doStartBctAction$2(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "loadRemainingRuntimeActivity", "loadRemainingRuntimeActivity(I)V", 0);
      }

      public final void invoke(int p0) {
         BctParticipant.access$loadRemainingRuntimeActivity((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         this.invoke(((Number)p0).intValue());
         return Unit.INSTANCE;
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class doStartBctAction$3 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doStartBctAction$3(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "loadTotalRuntimeActivity", "loadTotalRuntimeActivity(I)V", 0);
      }

      public final void invoke(int p0) {
         BctParticipant.access$loadTotalRuntimeActivity((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         this.invoke(((Number)p0).intValue());
         return Unit.INSTANCE;
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class doStartBctAction$4 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doStartBctAction$4(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "loadDisconnectTimeout", "loadDisconnectTimeout(I)V", 0);
      }

      public final void invoke(int p0) {
         BctParticipant.access$loadDisconnectTimeout((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         this.invoke(((Number)p0).intValue());
         return Unit.INSTANCE;
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class handleNewlyConnectedBct$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      handleNewlyConnectedBct$1(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "loadStatusCallback", "loadStatusCallback(Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;)V", 0);
      }

      public final void invoke(BctStatusInfo p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         BctParticipant.access$loadStatusCallback((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         this.invoke((BctStatusInfo)p0);
         return Unit.INSTANCE;
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class handleNewlyConnectedBct$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      handleNewlyConnectedBct$2(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "loadRemainingRuntimeActivity", "loadRemainingRuntimeActivity(I)V", 0);
      }

      public final void invoke(int p0) {
         BctParticipant.access$loadRemainingRuntimeActivity((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         this.invoke(((Number)p0).intValue());
         return Unit.INSTANCE;
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class handleNewlyConnectedBct$3 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      handleNewlyConnectedBct$3(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "loadTotalRuntimeActivity", "loadTotalRuntimeActivity(I)V", 0);
      }

      public final void invoke(int p0) {
         BctParticipant.access$loadTotalRuntimeActivity((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         this.invoke(((Number)p0).intValue());
         return Unit.INSTANCE;
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class handleNewlyConnectedBct$4 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      handleNewlyConnectedBct$4(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "loadDisconnectTimeout", "loadDisconnectTimeout(I)V", 0);
      }

      public final void invoke(int p0) {
         BctParticipant.access$loadDisconnectTimeout((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         this.invoke(((Number)p0).intValue());
         return Unit.INSTANCE;
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class shutdown$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      shutdown$1(Object receiver$0) {
         super(1, receiver$0, BctParticipant.class, "updateBctCountDp", "updateBctCountDp(I)V", 0);
      }

      public final void invoke(int p0) {
         BctParticipant.access$updateBctCountDp((BctParticipant)this.receiver, p0);
      }

      public Object invoke(Object p0) {
         this.invoke(((Number)p0).intValue());
         return Unit.INSTANCE;
      }
   }
}
