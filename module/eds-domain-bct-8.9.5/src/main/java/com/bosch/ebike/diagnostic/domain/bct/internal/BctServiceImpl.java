package com.bosch.ebike.diagnostic.domain.bct.internal;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctConnectionState;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctConnectionStateListener;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctConnectionStateProvider;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctDatamining;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctService;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctError;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctInterface;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctBatterySpecialState;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.mapper.BctErrorToComponentIssueMapper;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00a6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 V2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001VB\u001f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 H\u0016J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\u0016J\b\u0010&\u001a\u00020\u0016H\u0002J,\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b0\u001a2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00160\u0014J\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bJ\b\u0010*\u001a\u00020\u0016H\u0014J\b\u0010+\u001a\u00020\u0016H\u0016J\"\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0\u001b2\b\b\u0002\u0010/\u001a\u00020\u001dJ\r\u00100\u001a\u00020\u0015H\u0000\u00a2\u0006\u0002\b1J\u0006\u00102\u001a\u000203J\u001e\u00104\u001a\u001a\u0012\u0004\u0012\u00020\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u0015050\u001bJO\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0\u001b2$\u00108\u001a \u0012\u0004\u0012\u00020\u0018\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0\u001b0\u00142\b\b\u0002\u0010/\u001a\u00020\u001dH\u0000\u00a2\u0006\u0002\b9J\"\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0\u001b2\b\b\u0002\u0010/\u001a\u00020\u001dJ\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020;0\u001bJ\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00150\u001bJ\u000f\u0010=\u001a\u0004\u0018\u00010\u0015H\u0002\u00a2\u0006\u0002\u0010>J\u0006\u0010?\u001a\u00020\u001dJ\u000e\u0010@\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u001dJ\u0006\u0010A\u001a\u00020\u0016J\u0010\u0010B\u001a\u00020\u00162\u0006\u0010C\u001a\u00020\u0015H\u0002J\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00160\u001bJ$\u0010E\u001a\u00020\u001d2\u0006\u0010F\u001a\u00020\u00182\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00160\u0014H\u0002Jj\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00160\u001b2\u0006\u0010H\u001a\u00020I2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00160\u00142\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014J,\u0010M\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b0\u001a2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00160\u0014JV\u0010N\u001a\u00020\u00162\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00160\u00142\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014J\u0012\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00160\u001bJ!\u0010P\u001a\u00020\u00162\u0012\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0000\u00a2\u0006\u0002\bRJ!\u0010S\u001a\u00020\u00162\u0012\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0000\u00a2\u0006\u0002\bTJ\b\u0010U\u001a\u00020\u0016H\u0002R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b0\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006W",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctConnectionStateListener;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctService;",
         "bctConnectionStateProvider",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctConnectionStateProvider;",
         "bctCommandScheduler",
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctCommandScheduler;",
         "bctDataAggregator",
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctDataAggregator;",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctConnectionStateProvider;Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctCommandScheduler;Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctDataAggregator;)V",
         "_bbpDetails",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "bbpDetails",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getBbpDetails",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "bctCountSubscribers",
         "",
         "Lkotlin/Function1;",
         "",
         "",
         "bcts",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctInterface;",
         "connectBatteryFuture",
         "Ljava/util/concurrent/CompletableFuture;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctError;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "bctConnectionStateChanged",
         "bctConnectionState",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctConnectionState;",
         "bctOperationStatusToBatterySpecialState",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctBatterySpecialState;",
         "bctOperationStatus",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
         "clearBbpDetails",
         "clearSocInBbpDetails",
         "connectBattery",
         "statusCallback",
         "deleteAllIssues",
         "doInit",
         "doShutdown",
         "getBctActionIssues",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
         "status",
         "getBctCount",
         "getBctCount$eds_domain_bct",
         "getBctDetails",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetails;",
         "getBctMiningData",
         "Ljava/util/EnumMap;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctDatamining;",
         "getIssues",
         "issuesSupplier",
         "getIssues$eds_domain_bct",
         "getLastBikeId",
         "Ljava/util/UUID;",
         "getMeasuredCapacity",
         "getSoc",
         "()Ljava/lang/Integer;",
         "getStatus",
         "loadBbpDataIfNeeded",
         "loadBbpDetails",
         "notifyBctCountSubscribers",
         "bctCount",
         "reinitBattery",
         "reinitBatteryAndUpdateStatus",
         "bct",
         "startBctAction",
         "bctAction",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctAction;",
         "remainingRuntimeCallback",
         "totalRuntimeCallback",
         "disconnectTimeoutCallback",
         "startPollingBatteryQuery",
         "startPollingBctAction",
         "stopBctAction",
         "subscribeToBctCount",
         "consumer",
         "subscribeToBctCount$eds_domain_bct",
         "unsubscribeFromBctCount",
         "unsubscribeFromBctCount$eds_domain_bct",
         "updateSocInBbpDetails",
         "Companion",
         "eds-domain-bct"
   }
)
public final class BctServiceImpl extends AbstractService implements BctConnectionStateListener, BctService {
   @NotNull
   public static final BctServiceImpl.Companion Companion = new BctServiceImpl.Companion(null);
   @NotNull
   private final BctConnectionStateProvider bctConnectionStateProvider;
   @NotNull
   private final BctCommandScheduler bctCommandScheduler;
   @NotNull
   private final BctDataAggregator bctDataAggregator;
   @NotNull
   private final List<BctInterface> bcts;
   @NotNull
   private final List<Function1<Integer, Unit>> bctCountSubscribers;
   @NotNull
   private CompletableFuture<Either<BctError, BctStatusInfo>> connectBatteryFuture;
   @NotNull
   private final MutableStateFlow<BbpDetails> _bbpDetails;
   @NotNull
   private static final Logger LOGGER;

   @Inject
   public BctServiceImpl(
      @NotNull BctConnectionStateProvider bctConnectionStateProvider,
      @NotNull BctCommandScheduler bctCommandScheduler,
      @NotNull BctDataAggregator bctDataAggregator
   ) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(bctConnectionStateProvider, "bctConnectionStateProvider");
      Intrinsics.checkNotNullParameter(bctCommandScheduler, "bctCommandScheduler");
      Intrinsics.checkNotNullParameter(bctDataAggregator, "bctDataAggregator");
      this.bctConnectionStateProvider = bctConnectionStateProvider;
      this.bctCommandScheduler = bctCommandScheduler;
      this.bctDataAggregator = bctDataAggregator;
      this.bctConnectionStateProvider.addBctConnectionStateListener(this);
      this.bcts = new ArrayList<>();
      this.bctCountSubscribers = new ArrayList<>();
      this.connectBatteryFuture = new CompletableFuture<>();
      this._bbpDetails = AbstractService.Companion.state(new BbpDetails(null, null, null, null, null, null, null, null, null, null, null, 2047, null));
   }

   @NotNull
   @Override
   public StateFlow<BbpDetails> getBbpDetails() {
      return FlowKt.asStateFlow(this._bbpDetails);
   }

   @Override
   public void bctConnectionStateChanged(@NotNull BctConnectionState bctConnectionState) {
      Intrinsics.checkNotNullParameter(bctConnectionState, "bctConnectionState");
      LOGGER.info("Bct connected: {} instance: {}", bctConnectionState.getConnected(), bctConnectionState.getBct());
      if (bctConnectionState.getConnected()) {
         this.bcts.add(bctConnectionState.getBct());
      } else {
         this.bcts.remove(bctConnectionState.getBct());
      }

      this.notifyBctCountSubscribers(this.bcts.size());
      if (this.bcts.size() == 0) {
         this.bctCommandScheduler.stopPolling();
         LOGGER.debug("BctCommandScheduler stopped polling");
      }
   }

   @Override
   protected void doInit() {
      this.bctConnectionStateProvider.doInit();
   }

   @Override
   public void doShutdown() {
      this.bctConnectionStateProvider.shutdown();
      this.bctCommandScheduler.stopPolling();
   }

   public final void subscribeToBctCount$eds_domain_bct(@NotNull Function1<? super Integer, Unit> consumer) {
      Intrinsics.checkNotNullParameter(consumer, "consumer");
      this.bctCountSubscribers.add((Function1)consumer);
   }

   public final void unsubscribeFromBctCount$eds_domain_bct(@NotNull Function1<? super Integer, Unit> consumer) {
      Intrinsics.checkNotNullParameter(consumer, "consumer");
      this.bctCountSubscribers.remove(consumer);
   }

   public final int getBctCount$eds_domain_bct() {
      return this.bcts.size();
   }

   private final void notifyBctCountSubscribers(int bctCount) {
      Iterable $this$forEach$iv = this.bctCountSubscribers;

      for (Object element$iv : $this$forEach$iv) {
         Function1 it = (Function1)element$iv;
         it.invoke(bctCount);
      }
   }

   @NotNull
   public final BctDetails getBctDetails() {
      BctInterface bct = CollectionsKt.last(this.bcts);
      String partNumber = bct.getPartNumberBct().orElse(null);
      String serialNumber = bct.getSerialNumberBct().orElse(null);
      String hwVersion = bct.getHwVersionBct().orElse(null);
      String swVersion = bct.getSwVersionBct().orElse(null);
      Logger logger = LOGGER;
      Object[] arguments = new Object[]{bct.getProductName(), partNumber, serialNumber, hwVersion, swVersion};
      logger.debug("getBctDetails() was called,\nproductName: {}, \npartNumber: {}, \nserialNumber: {}, \nhwVersion: {}, \nswVersion: {} ", arguments);
      return new BctDetails(bct.getProductName(), bct.getProductCode(), partNumber, serialNumber, hwVersion, swVersion);
   }

   @NotNull
   public final BctBatterySpecialState bctOperationStatusToBatterySpecialState(@NotNull BctOperationStatus bctOperationStatus) {
      Intrinsics.checkNotNullParameter(bctOperationStatus, "bctOperationStatus");
      BctOperationStatus operationStatus = bctOperationStatus;
      return BctOperationStatus.Companion.getSTORED_DATA_AVAILABLE_STATES().contains(operationStatus)
         ? BctBatterySpecialState.STORED_DATA
         : (
            (operationStatus == BctOperationStatus.BATTERY_DATA_QUERY_ERROR ? true : operationStatus == BctOperationStatus.READY)
               ? BctBatterySpecialState.NOT_CONNECTED
               : BctBatterySpecialState.LIVE_DATA
         );
   }

   public final void loadBbpDataIfNeeded(@NotNull BctStatusInfo status) {
      Intrinsics.checkNotNullParameter(status, "status");
      if (BctOperationStatus.Companion.getSTORED_DATA_AVAILABLE_STATES().contains(status.getOperationStatus())) {
         BbpDetails bbpDetails = this._bbpDetails.getValue();
         if (bbpDetails.getProductName() == null) {
            this.loadBbpDetails();
         }

         if (bbpDetails.getSoc() == null) {
            this.updateSocInBbpDetails();
         }
      }

      if (BctOperationStatus.Companion.getBCT_ACTION_RUNNING_OR_INTERRUPTED_STATES().contains(status.getOperationStatus())) {
         BbpDetails bbpDetails = this._bbpDetails.getValue();
         if (bbpDetails.getSoc() != null) {
            this.clearSocInBbpDetails();
         }
      }
   }

   private final void updateSocInBbpDetails() {
      BbpDetails bbpDetails = this._bbpDetails.getValue().withSoc(this.getSoc());
      this._bbpDetails.setValue(bbpDetails);
   }

   private final void clearSocInBbpDetails() {
      BbpDetails bbpDetails = this._bbpDetails.getValue().withSoc(null);
      this._bbpDetails.setValue(bbpDetails);
   }

   public final void loadBbpDetails() {
      this._bbpDetails.setValue(this.bctDataAggregator.getBbpDetails(CollectionsKt.last(this.bcts)));
   }

   public final void clearBbpDetails() {
      this._bbpDetails.setValue(new BbpDetails(null, null, null, null, null, null, null, null, null, null, null, 2047, null));
   }

   private final Integer getSoc() {
      return this.bctDataAggregator.getSoc(CollectionsKt.last(this.bcts));
   }

   @NotNull
   public final Either<BctError, UUID> getLastBikeId() {
      return CollectionsKt.last(this.bcts).getLastBikeId();
   }

   @NotNull
   public final Either<BctError, List<BctIssue>> getIssues(@NotNull BctStatusInfo status) {
      Intrinsics.checkNotNullParameter(status, "status");
      return this.getIssues$eds_domain_bct(BctServiceImpl.getIssues$1.INSTANCE, status);
   }

   public static Either getIssues$default(BctServiceImpl $this, BctStatusInfo status, int mask, Object marker) {
      if ((mask & 1) != 0) {
         status = $this.getStatus();
      }

      return $this.getIssues(status);
   }

   @NotNull
   public final Either<BctError, List<BctIssue>> getBctActionIssues(@NotNull BctStatusInfo status) {
      Intrinsics.checkNotNullParameter(status, "status");
      return this.getIssues$eds_domain_bct(new BctServiceImpl.getBctActionIssues$1(status), status);
   }

   public static Either getBctActionIssues$default(BctServiceImpl $this, BctStatusInfo status, int mask, Object marker) {
      if ((mask & 1) != 0) {
         status = $this.getStatus();
      }

      return $this.getBctActionIssues(status);
   }

   @NotNull
   public final Either<BctError, List<BctIssue>> getIssues$eds_domain_bct(
      @NotNull Function1<? super BctInterface, ? extends Either<BctError, List<BctIssue>>> issuesSupplier, @NotNull BctStatusInfo status
   ) {
      Intrinsics.checkNotNullParameter(issuesSupplier, "issuesSupplier");
      Intrinsics.checkNotNullParameter(status, "status");
      Either issuesResult;
      if (BctOperationStatus.Companion.getBCT_BUSY_OR_NOT_CONNECTED().contains(status.getOperationStatus())) {
         String errorMessage = "Get Issues not possible in this state!";
         LOGGER.warn(errorMessage + " " + status + ".operationStatus");
         issuesResult = Either.left(new BctError(status.withErrorText(errorMessage)));
         Intrinsics.checkNotNullExpressionValue(issuesResult, "{\n      val errorMessage\u2026ext(errorMessage)))\n    }");
      } else {
         issuesResult = Either.right(
            Either.fromEither(
               ((Either)issuesSupplier.invoke(CollectionsKt.last(this.bcts)))
                  .mapLeft(x$0 -> BctServiceImpl.getIssues$lambda$1(BctErrorToComponentIssueMapper.INSTANCE, (BctError)x$0))
                  .mapLeft(x$0 -> BctServiceImpl.getIssues$lambda$2((BctIssue)x$0))
            )
         );
         Intrinsics.checkNotNullExpressionValue(issuesResult, "right(fromEither( // eve\u2026.mapLeft { listOf(it) }))");
      }

      return issuesResult;
   }

   public static Either getIssues$eds_domain_bct$default(BctServiceImpl $this, Function1 issuesSupplier, BctStatusInfo status, int mask, Object marker) {
      if ((mask & 2) != 0) {
         status = $this.getStatus();
      }

      return $this.getIssues$eds_domain_bct(issuesSupplier, status);
   }

   @NotNull
   public final Either<BctError, BctStatusInfo> deleteAllIssues() {
      BctStatusInfo status = this.getStatus();
      Either issuesResult;
      if (BctOperationStatus.Companion.getBCT_BUSY_OR_NOT_CONNECTED().contains(status.getOperationStatus())) {
         String errorMessage = "Delete Issues not possible in this state: " + status;
         LOGGER.warn(errorMessage);
         issuesResult = Either.left(new BctError(status.withErrorText(errorMessage)));
         Intrinsics.checkNotNullExpressionValue(issuesResult, "{\n      val errorMessage\u2026ext(errorMessage)))\n    }");
      } else {
         issuesResult = CollectionsKt.last(this.bcts).deleteAllIssues().mapRight(x$0 -> BctServiceImpl.deleteAllIssues$lambda$3(status, (BctStatusInfo)x$0));
         Intrinsics.checkNotNullExpressionValue(issuesResult, "bcts.last().deleteAllIss\u2026mapRight { it ?: status }");
      }

      return issuesResult;
   }

   @NotNull
   public final CompletableFuture<Either<BctError, BctStatusInfo>> connectBattery(@NotNull Function1<? super BctStatusInfo, Unit> statusCallback) {
      Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
      BctInterface bct = CollectionsKt.last(this.bcts);
      BctStatusInfo status = bct.getStatus();
      LOGGER.info("connectBattery() was invoked {}", status);
      if (BctOperationStatus.BATTERY_QUERY_FINISHED_OR_ERROR.contains(status.getOperationStatus())) {
         status = this.reinitBatteryAndUpdateStatus(bct, statusCallback);
      }

      if (status.getOperationStatus() == BctOperationStatus.READY) {
         this.connectBatteryFuture.cancel(true);
         this.connectBatteryFuture = new CompletableFuture<>();
         bct.connectBattery();
         LOGGER.debug("connectBattery sent to BCT....");
         this.connectBatteryFuture = this.bctCommandScheduler.pollUntilBatteryQueryFinished(statusCallback, bct);
         return this.connectBatteryFuture;
      } else if (status.getOperationStatus() == BctOperationStatus.BATTERY_DATA_QUERY_RUNNING) {
         return this.connectBatteryFuture;
      } else if (BctOperationStatus.Companion.getSTORED_DATA_AVAILABLE_STATES().contains(status.getOperationStatus())) {
         this.connectBatteryFuture.cancel(true);
         CompletableFuture storedDataFuture = CompletableFuture.completedFuture(Either.right(status));
         Intrinsics.checkNotNullExpressionValue(storedDataFuture, "completedFuture(Either.right(status))");
         this.connectBatteryFuture = storedDataFuture;
         return this.connectBatteryFuture;
      } else {
         LOGGER.debug("connectBattery not possible in status {}", status);
         CompletableFuture errorFuture = CompletableFuture.completedFuture(Either.left(new BctError(status)));
         Intrinsics.checkNotNullExpressionValue(errorFuture, "completedFuture(Either.l\u2026BctError(\n      status)))");
         return errorFuture;
      }
   }

   @NotNull
   public final Either<BctError, Unit> startBctAction(
      @NotNull BctAction bctAction,
      @NotNull Function1<? super BctStatusInfo, Unit> statusCallback,
      @NotNull Function1<? super Integer, Unit> remainingRuntimeCallback,
      @NotNull Function1<? super Integer, Unit> totalRuntimeCallback,
      @NotNull Function1<? super Integer, Unit> disconnectTimeoutCallback
   ) {
      Intrinsics.checkNotNullParameter(bctAction, "bctAction");
      Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
      Intrinsics.checkNotNullParameter(remainingRuntimeCallback, "remainingRuntimeCallback");
      Intrinsics.checkNotNullParameter(totalRuntimeCallback, "totalRuntimeCallback");
      Intrinsics.checkNotNullParameter(disconnectTimeoutCallback, "disconnectTimeoutCallback");
      BctInterface bct = CollectionsKt.last(this.bcts);
      BctStatusInfo status = bct.getStatus();
      if (BctOperationStatus.BATTERY_QUERY_FINISHED_OR_ERROR.contains(status.getOperationStatus())) {
         status = this.reinitBatteryAndUpdateStatus(bct, statusCallback);
      }

      if (BctOperationStatus.BLOCK_START_BCT_ACTIONS_STATES.contains(status.getOperationStatus())) {
         LOGGER.debug("BctAction {} not possible from state {}", bctAction, status.getOperationStatus());
         Either blockedResult = Either.left(new BctError(status));
         Intrinsics.checkNotNullExpressionValue(blockedResult, "left(BctError(status))");
         return blockedResult;
      }

      Either response = bct.startBctAction(bctAction);
      LOGGER.debug("Start_" + bctAction + " sent to BCT....");
      if (response.isRight()) {
         this.bctCommandScheduler.startPollingAction(statusCallback, remainingRuntimeCallback, totalRuntimeCallback, disconnectTimeoutCallback, bct);
      }

      return response;
   }

   private final BctStatusInfo reinitBatteryAndUpdateStatus(BctInterface bct, Function1<? super BctStatusInfo, Unit> statusCallback) {
      bct.reinitBattery();
      BctStatusInfo status = bct.getStatus();
      LOGGER.debug("reinitBattery was sent. New status {} {}", status, statusCallback);
      statusCallback.invoke(status);
      return status;
   }

   public final void startPollingBctAction(
      @NotNull Function1<? super BctStatusInfo, Unit> statusCallback,
      @NotNull Function1<? super Integer, Unit> remainingRuntimeCallback,
      @NotNull Function1<? super Integer, Unit> totalRuntimeCallback,
      @NotNull Function1<? super Integer, Unit> disconnectTimeoutCallback
   ) {
      Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
      Intrinsics.checkNotNullParameter(remainingRuntimeCallback, "remainingRuntimeCallback");
      Intrinsics.checkNotNullParameter(totalRuntimeCallback, "totalRuntimeCallback");
      Intrinsics.checkNotNullParameter(disconnectTimeoutCallback, "disconnectTimeoutCallback");
      this.bctCommandScheduler
         .startPollingAction(statusCallback, remainingRuntimeCallback, totalRuntimeCallback, disconnectTimeoutCallback, CollectionsKt.last(this.bcts));
   }

   @NotNull
   public final CompletableFuture<Either<BctError, BctStatusInfo>> startPollingBatteryQuery(@NotNull Function1<? super BctStatusInfo, Unit> statusCallback) {
      Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
      return this.bctCommandScheduler.pollUntilBatteryQueryFinished(statusCallback, CollectionsKt.last(this.bcts));
   }

   @NotNull
   public final Either<BctError, Unit> stopBctAction() {
      BctInterface bct = CollectionsKt.last(this.bcts);
      BctStatusInfo status = bct.getStatus();
      BctOperationStatus operationStatus = status.getOperationStatus();
      Either stopResult;
      if (BctOperationStatus.STOP_MEASUREMENT_STATES.contains(operationStatus)) {
         LOGGER.debug("sending stopMeasurement to BCT....");
         stopResult = bct.stopBctAction(BctAction.CAPACITY_TEST);
      } else if (BctOperationStatus.STOP_DISCHARGE_STATES.contains(operationStatus)) {
         LOGGER.debug("sending stopDischarge to BCT....");
         stopResult = bct.stopBctAction(BctAction.WINTER_STORAGE);
      } else {
         LOGGER.warn("Stop Action not initiated as BCT operation status is: {}", status.getOperationStatus());
         stopResult = Either.left(new BctError(status));
         Intrinsics.checkNotNullExpressionValue(stopResult, "{\n        LOGGER.warn(\"S\u2026BctError(status))\n      }");
      }

      return stopResult;
   }

   @NotNull
   public final BctStatusInfo getStatus() {
      return this.bcts.size() == 0 ? BctStatusInfo.Companion.getNOT_CONNECTED_STATUS_INFO() : CollectionsKt.last(this.bcts).getStatus();
   }

   @NotNull
   public final Either<BctError, Integer> getMeasuredCapacity() {
      return CollectionsKt.last(this.bcts).getMeasuredCapacity();
   }

   @NotNull
   public final Either<BctError, EnumMap<BctDatamining, Integer>> getBctMiningData() {
      return CollectionsKt.last(this.bcts).getBctMiningData();
   }

   @NotNull
   public final Either<BctError, Unit> reinitBattery() {
      BctStatusInfo status = CollectionsKt.last(this.bcts).getStatus();
      Either reinitResult;
      if (BctOperationStatus.REINIT_POSSIBLE_STATES.contains(status.getOperationStatus())) {
         LOGGER.debug("sending reinitBattery");
         reinitResult = CollectionsKt.last(this.bcts).reinitBattery();
      } else {
         LOGGER.warn("reinitBattery not possible in this state {}", status);
         reinitResult = Either.left(new BctError(status.withErrorText("Reinit not possible in this state!")));
         Intrinsics.checkNotNullExpressionValue(reinitResult, "{\n      LOGGER.warn(\"rei\u2026 in this state!\")))\n    }");
      }

      return reinitResult;
   }

   private static final BctIssue getIssues$lambda$1(BctErrorToComponentIssueMapper $tmp0, BctError p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (BctIssue)$tmp0.invoke(p0);
   }

   private static final List getIssues$lambda$2(BctIssue it) {
      return CollectionsKt.listOf(it);
   }

   private static final BctStatusInfo deleteAllIssues$lambda$3(BctStatusInfo $status, BctStatusInfo it) {
      Intrinsics.checkNotNullParameter($status, "$status");
      BctStatusInfo resolvedStatus = it;
      if (it == null) {
         resolvedStatus = $status;
      }

      return resolvedStatus;
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   public static final Logger access$getLOGGER$cp$BctServiceImpl() {
      return LOGGER;
   }

   static {
      Logger logger = LoggerFactory.getLogger(BctServiceImpl.class);
      Intrinsics.checkNotNullExpressionValue(logger, "getLogger(BctServiceImpl::class.java)");
      LOGGER = logger;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctServiceImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "getLOGGER",
            "()Lorg/slf4j/Logger;",
            "eds-domain-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Logger getLOGGER() {
         return BctServiceImpl.access$getLOGGER$cp$BctServiceImpl();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctError;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
            "it",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctInterface;",
            "invoke"
      }
   )
   static final class getBctActionIssues$1
      extends Lambda
      implements Function1 {
      final BctStatusInfo $status;

      getBctActionIssues$1(BctStatusInfo $status) {
         super(1);
         this.$status = $status;
      }

      @NotNull
      public final Either<BctError, List<BctIssue>> invoke(@NotNull BctInterface it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getBctActionIssues(this.$status);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1) {
         return this.invoke((BctInterface)p1);
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz (von Vineflower ausgelassen)
   static final class getIssues$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      public static final getIssues$1 INSTANCE = new getIssues$1();

      getIssues$1() {
         super(1, null, BctInterface.class, "getIssues", "getIssues()Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }

      public final Either<BctError, List<BctIssue>> invoke(BctInterface p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return p0.getIssues();
      }

      public Object invoke(Object p0) {
         return this.invoke((BctInterface)p0);
      }
   }
}
