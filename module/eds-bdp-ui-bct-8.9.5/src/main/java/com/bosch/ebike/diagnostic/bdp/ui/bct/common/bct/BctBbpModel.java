package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct;

import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.BbpSpecialStates;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.Status;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.Methods.ConnectBattery;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.Methods.ReinitBattery;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctError;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctBatterySpecialState;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctProductCode;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.google.inject.Inject;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 >2\u00020\u0001:\u0001>B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010#\u001a\u00020$J\u001c\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010(\u001a\u00020)J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020.0+H\u0002J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020!0+H\u0002J\u000e\u00100\u001a\b\u0012\u0004\u0012\u0002010+H\u0002J6\u00102\u001a\u00020$2$\u00103\u001a \u0012\u0004\u0012\u000205\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002010406042\u0006\u00108\u001a\u000209H\u0002J\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020$04J\b\u0010;\u001a\u00020$H\u0016J\u0012\u0010<\u001a\u00020$2\b\u0010=\u001a\u0004\u0018\u00010,H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\nR\u001a\u0010\u0018\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\nR#\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006?",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctBbpModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "bbpProductCode",
         "Ljavafx/beans/property/StringProperty;",
         "getBbpProductCode",
         "()Ljavafx/beans/property/StringProperty;",
         "setBbpProductCode",
         "(Ljavafx/beans/property/StringProperty;)V",
         "bbpProductName",
         "getBbpProductName",
         "setBbpProductName",
         "bbpTypeVariant",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "getBbpTypeVariant",
         "()Ljavafx/beans/property/ObjectProperty;",
         "bbpTypeVariantProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BbpTypeVariantProvider;",
         "bctProductCode",
         "getBctProductCode",
         "setBctProductCode",
         "bctProductName",
         "getBctProductName",
         "setBctProductName",
         "operationState",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
         "",
         "getOperationState",
         "specialState",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctBatterySpecialState;",
         "getSpecialState",
         "connectBattery",
         "",
         "errorCallback",
         "Ljava/util/function/Consumer;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctProtocolError;",
         "successCallback",
         "Ljava/lang/Runnable;",
         "getBbpDetailsFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "getBctDetailsFlow",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetails;",
         "getSpecialStateFlow",
         "getStatusFlow",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "logConnectBattery",
         "result",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Ljava/util/concurrent/CompletableFuture;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctError;",
         "customMessage",
         "",
         "reinitBattery",
         "startSubscriptions",
         "updateBbpTypeVariant",
         "bbpDetails",
         "Companion",
         "eds-bdp-ui-bct"
   }
)
public final class BctBbpModel extends BdModel {
   @NotNull
   public static final BctBbpModel.Companion Companion = new BctBbpModel.Companion(null);
   @NotNull
   private final UiParticipantMixin uiParticipantMixin;
   @NotNull
   private StringProperty bbpProductName;
   @NotNull
   private StringProperty bbpProductCode;
   @NotNull
   private StringProperty bctProductName;
   @NotNull
   private StringProperty bctProductCode;
   @NotNull
   private final ObjectProperty<TYPE_VARIANT> bbpTypeVariant;
   @NotNull
   private final ObjectProperty<BctBatterySpecialState> specialState;
   @NotNull
   private final ObjectProperty<Pair<BctOperationStatus, Boolean>> operationState;
   @NotNull
   private final BbpTypeVariantProvider bbpTypeVariantProvider;
   private static final Logger LOGGER = LoggerFactory.getLogger(BctBbpModel.class);

   @Inject
   public BctBbpModel(@NotNull UiParticipantMixin uiParticipantMixin) {
      super();
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      this.uiParticipantMixin = uiParticipantMixin;
      this.bbpProductName = new SimpleStringProperty();
      this.bbpProductCode = new SimpleStringProperty();
      this.bctProductName = new SimpleStringProperty();
      this.bctProductCode = new SimpleStringProperty();
      this.bbpTypeVariant = new SimpleObjectProperty<>();
      this.specialState = new SimpleObjectProperty<>(BctBatterySpecialState.NOT_CONNECTED);
      this.operationState = new SimpleObjectProperty<>(new Pair<>(BctOperationStatus.READY, false));
      this.bbpTypeVariantProvider = new BbpTypeVariantProvider();
   }

   @NotNull
   public final StringProperty getBbpProductName() {
      return this.bbpProductName;
   }

   public final void setBbpProductName(@NotNull StringProperty $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.bbpProductName = $set$$$;
   }

   @NotNull
   public final StringProperty getBbpProductCode() {
      return this.bbpProductCode;
   }

   public final void setBbpProductCode(@NotNull StringProperty $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.bbpProductCode = $set$$$;
   }

   @NotNull
   public final StringProperty getBctProductName() {
      return this.bctProductName;
   }

   public final void setBctProductName(@NotNull StringProperty $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.bctProductName = $set$$$;
   }

   @NotNull
   public final StringProperty getBctProductCode() {
      return this.bctProductCode;
   }

   public final void setBctProductCode(@NotNull StringProperty $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.bctProductCode = $set$$$;
   }

   @NotNull
   public final ObjectProperty<TYPE_VARIANT> getBbpTypeVariant() {
      return this.bbpTypeVariant;
   }

   @NotNull
   public final ObjectProperty<BctBatterySpecialState> getSpecialState() {
      return this.specialState;
   }

   @NotNull
   public final ObjectProperty<Pair<BctOperationStatus, Boolean>> getOperationState() {
      return this.operationState;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(FlowKt.onEach(this.getBbpDetailsFlow(), new BctBbpModel.startSubscriptions$1(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.getBctDetailsFlow(), new BctBbpModel.startSubscriptions$2(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.getSpecialStateFlow(), new BctBbpModel.startSubscriptions$3(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.getStatusFlow(), new BctBbpModel.startSubscriptions$4(this, null)), this.getScope());
   }

   @NotNull
   public final Either<ErrorResult, Unit> reinitBattery() {
      return this.uiParticipantMixin.getBus().rpcSync(ReinitBattery.INSTANCE, Unit.INSTANCE);
   }

   public final void connectBattery() {
      Either resultFuture = this.uiParticipantMixin.getBus().rpcSync(ConnectBattery.INSTANCE);
      this.logConnectBattery(resultFuture, "BctError during ConnectBattery: ");
   }

   private final void logConnectBattery(Either<ErrorResult, CompletableFuture<Either<BctError, BctStatusInfo>>> result, String customMessage) {
      result.observeLeft(errorResult -> BctBbpModel.logConnectBattery$lambda$0(customMessage, errorResult)).handleRight(future -> BctBbpModel.logConnectBattery$lambda$3(customMessage, future));
   }

   public final void connectBattery(@NotNull Consumer<BctProtocolError> errorCallback, @NotNull Runnable successCallback) {
      Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
      Intrinsics.checkNotNullParameter(successCallback, "successCallback");
      this.uiParticipantMixin
         .getBus()
         .rpcSync(ConnectBattery.INSTANCE)
         .observeLeft(errorResult -> BctBbpModel.connectBattery$lambda$4(errorCallback, errorResult))
         .handleRight(future -> BctBbpModel.connectBattery$lambda$8(errorCallback, successCallback, future));
   }

   private final Flow<BctDetails> getBctDetailsFlow() {
      return UiFlowUtils.INSTANCE
         .getNotNullConflatedFlow(this.uiParticipantMixin, com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.BctDetails.INSTANCE);
   }

   private final Flow<BbpDetails> getBbpDetailsFlow() {
      return UiFlowUtils.INSTANCE
         .getNotNullConflatedFlow(this.uiParticipantMixin, com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.BbpDetails.INSTANCE);
   }

   private final Flow<BctBatterySpecialState> getSpecialStateFlow() {
      return UiFlowUtils.INSTANCE.getNotNullConflatedFlow(this.uiParticipantMixin, BbpSpecialStates.INSTANCE);
   }

   private final void updateBbpTypeVariant(BbpDetails bbpDetails) {
      String productCode = bbpDetails != null ? bbpDetails.getProductCode() : null;
      TYPE_VARIANT typeVariant = this.bbpTypeVariantProvider.getBbpTypeVariant(productCode);
      this.bbpTypeVariant.set(typeVariant);
   }

   private final Flow<BctStatusInfo> getStatusFlow() {
      return UiFlowUtils.INSTANCE.getNotNullConflatedFlow(this.uiParticipantMixin, Status.INSTANCE);
   }

   private static final void logConnectBattery$lambda$0(String $customMessage, ErrorResult errorResult) {
      Intrinsics.checkNotNullParameter($customMessage, "$customMessage");
      Intrinsics.checkNotNullParameter(errorResult, "errorResult");
      LOGGER.warn($customMessage + errorResult);
   }

   private static final void logConnectBattery$lambda$3$lambda$2$lambda$1(String $customMessage, BctError bctError) {
      Intrinsics.checkNotNullParameter($customMessage, "$customMessage");
      Intrinsics.checkNotNullParameter(bctError, "bctError");
      LOGGER.warn($customMessage + bctError);
   }

   private static final void logConnectBattery$lambda$3$lambda$2(String $customMessage, Either either) {
      Intrinsics.checkNotNullParameter($customMessage, "$customMessage");
      Intrinsics.checkNotNullParameter(either, "either");
      either.observeLeft(bctError -> BctBbpModel.logConnectBattery$lambda$3$lambda$2$lambda$1($customMessage, (BctError)bctError));
   }

   private static final void logConnectBattery$lambda$3(String $customMessage, CompletableFuture future) {
      Intrinsics.checkNotNullParameter($customMessage, "$customMessage");
      Intrinsics.checkNotNullParameter(future, "future");
      future.thenAccept(either -> BctBbpModel.logConnectBattery$lambda$3$lambda$2($customMessage, (Either)either));
   }

   private static final void connectBattery$lambda$4(Consumer $errorCallback, ErrorResult errorResult) {
      Intrinsics.checkNotNullParameter($errorCallback, "$errorCallback");
      Intrinsics.checkNotNullParameter(errorResult, "errorResult");
      LOGGER.warn("ErrorResult during ConnectBattery: " + errorResult);
      BctStatusInfo status = ((BctError)errorResult).component1();
      $errorCallback.accept(status.getBctProtocolError());
   }

   private static final void connectBattery$lambda$8$lambda$7$lambda$5(Consumer $errorCallback, BctError bctError) {
      Intrinsics.checkNotNullParameter($errorCallback, "$errorCallback");
      BctStatusInfo status = bctError.component1();
      $errorCallback.accept(status.getBctProtocolError());
   }

   private static final void connectBattery$lambda$8$lambda$7$lambda$6(Runnable $successCallback, BctStatusInfo it) {
      Intrinsics.checkNotNullParameter($successCallback, "$successCallback");
      $successCallback.run();
   }

   private static final void connectBattery$lambda$8$lambda$7(Consumer $errorCallback, Runnable $successCallback, Either either) {
      Intrinsics.checkNotNullParameter($errorCallback, "$errorCallback");
      Intrinsics.checkNotNullParameter($successCallback, "$successCallback");
      Intrinsics.checkNotNullParameter(either, "either");
      either.observeLeft(bctError -> BctBbpModel.connectBattery$lambda$8$lambda$7$lambda$5($errorCallback, (BctError)bctError)).handleRight(it -> BctBbpModel.connectBattery$lambda$8$lambda$7$lambda$6($successCallback, (BctStatusInfo)it));
   }

   private static final void connectBattery$lambda$8(Consumer $errorCallback, Runnable $successCallback, CompletableFuture future) {
      Intrinsics.checkNotNullParameter($errorCallback, "$errorCallback");
      Intrinsics.checkNotNullParameter($successCallback, "$successCallback");
      Intrinsics.checkNotNullParameter(future, "future");
      future.thenAccept(either -> BctBbpModel.connectBattery$lambda$8$lambda$7($errorCallback, $successCallback, (Either)either));
   }

   public static final CoroutineDispatcher access$getJavaFx(BctBbpModel $this) {
      return $this.getJavaFx();
   }

   public static final void access$updateBbpTypeVariant(BctBbpModel $this, BbpDetails bbpDetails) {
      $this.updateBbpTypeVariant(bbpDetails);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctBbpModel$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-bdp-ui-bct"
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
      f = "BctBbpModel.kt",
      l = 60,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctBbpModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<BbpDetails, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctBbpModel this$0;

      startSubscriptions$1(BctBbpModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BbpDetails it = (BbpDetails)this.L$0;
               CoroutineContext context = BctBbpModel.access$getJavaFx(this.this$0);
               Function2 block = new BctBbpModel.startSubscriptions$1.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BctBbpModel.startSubscriptions$1 continuation = new BctBbpModel.startSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BbpDetails p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctBbpModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctBbpModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctBbpModel$startSubscriptions$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BctBbpModel this$0;
         final BbpDetails $it;

         $1(BctBbpModel $receiver, BbpDetails $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getBbpProductName().setValue(this.$it.getProductName());
                  this.this$0.getBbpProductCode().setValue(this.$it.getProductCode());
                  BctBbpModel.access$updateBbpTypeVariant(this.this$0, this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BctBbpModel.startSubscriptions$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctBbpModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BctBbpModel.kt",
      l = 68,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctBbpModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetails;"}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function2<BctDetails, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctBbpModel this$0;

      startSubscriptions$2(BctBbpModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BctDetails it = (BctDetails)this.L$0;
               CoroutineContext context = BctBbpModel.access$getJavaFx(this.this$0);
               Function2 block = new BctBbpModel.startSubscriptions$2.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BctBbpModel.startSubscriptions$2 continuation = new BctBbpModel.startSubscriptions$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BctDetails p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctBbpModel.startSubscriptions$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctBbpModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctBbpModel$startSubscriptions$2$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BctBbpModel this$0;
         final BctDetails $it;

         $1(BctBbpModel $receiver, BctDetails $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  StringProperty targetProperty = this.this$0.getBctProductName();
                  BctDomainElement productName = this.$it.getProductName();
                  targetProperty.setValue(productName != null ? productName.name() : null);
                  targetProperty = this.this$0.getBctProductCode();
                  BctProductCode productCode = this.$it.getProductCode();
                  targetProperty.setValue(productCode != null ? productCode.name() : null);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BctBbpModel.startSubscriptions$2.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctBbpModel.startSubscriptions$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BctBbpModel.kt",
      l = 77,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctBbpModel$startSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctBatterySpecialState;"}
   )
   static final class startSubscriptions$3 extends SuspendLambda implements Function2<BctBatterySpecialState, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctBbpModel this$0;

      startSubscriptions$3(BctBbpModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BctBatterySpecialState it = (BctBatterySpecialState)this.L$0;
               CoroutineContext context = BctBbpModel.access$getJavaFx(this.this$0);
               Function2 block = new BctBbpModel.startSubscriptions$3.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BctBbpModel.startSubscriptions$3 continuation = new BctBbpModel.startSubscriptions$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BctBatterySpecialState p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctBbpModel.startSubscriptions$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctBbpModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctBbpModel$startSubscriptions$3$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BctBbpModel this$0;
         final BctBatterySpecialState $it;

         $1(BctBbpModel $receiver, BctBatterySpecialState $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getSpecialState().set(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BctBbpModel.startSubscriptions$3.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctBbpModel.startSubscriptions$3.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BctBbpModel.kt",
      l = 81,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctBbpModel$startSubscriptions$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;"}
   )
   static final class startSubscriptions$4 extends SuspendLambda implements Function2<BctStatusInfo, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctBbpModel this$0;

      startSubscriptions$4(BctBbpModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BctStatusInfo it = (BctStatusInfo)this.L$0;
               CoroutineContext context = BctBbpModel.access$getJavaFx(this.this$0);
               Function2 block = new BctBbpModel.startSubscriptions$4.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BctBbpModel.startSubscriptions$4 continuation = new BctBbpModel.startSubscriptions$4(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BctStatusInfo p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctBbpModel.startSubscriptions$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctBbpModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctBbpModel$startSubscriptions$4$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BctBbpModel this$0;
         final BctStatusInfo $it;

         $1(BctBbpModel $receiver, BctStatusInfo $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getOperationState().set(new Pair<>(this.$it.getOperationStatus(), this.this$0.getOperationState().get().getSecond()));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BctBbpModel.startSubscriptions$4.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctBbpModel.startSubscriptions$4.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
