package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup;

import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.RemainingRuntimeAction;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.Status;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.TotalRuntimeAction;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.Methods.StopBctAction;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.google.inject.Inject;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u001eH\u0002J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001eH\u0002J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001eH\u0002J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001eH\u0002J\b\u0010$\u001a\u00020\u001cH\u0016J\u0006\u0010%\u001a\u00020\u001cJ\b\u0010&\u001a\u00020\u001cH\u0002R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\tR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006'",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bctactionpopup/BctActionPopupModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "bbpDetails",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "getBbpDetails",
         "()Ljavafx/beans/property/ObjectProperty;",
         "operationState",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
         "",
         "getOperationState",
         "remainingRuntimeActivity",
         "Ljavafx/beans/property/IntegerProperty;",
         "getRemainingRuntimeActivity",
         "()Ljavafx/beans/property/IntegerProperty;",
         "setRemainingRuntimeActivity",
         "(Ljavafx/beans/property/IntegerProperty;)V",
         "runtimePercentage",
         "getRuntimePercentage",
         "setRuntimePercentage",
         "totalRuntimeActivity",
         "getTotalRuntimeActivity",
         "setTotalRuntimeActivity",
         "calcRuntimePercentage",
         "",
         "getBbpDetailsFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "getRemainingRuntimeFlow",
         "",
         "getStatusFlow",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "getTotalRuntimeFlow",
         "startSubscriptions",
         "stopBctAction",
         "updateValidTimeAvailable",
         "eds-bdp-ui-bct"
   }
)
public final class BctActionPopupModel extends BdModel {
   @NotNull
   private final UiParticipantMixin uiParticipantMixin;
   @NotNull
   private IntegerProperty remainingRuntimeActivity;
   @NotNull
   private IntegerProperty totalRuntimeActivity;
   @NotNull
   private IntegerProperty runtimePercentage;
   @NotNull
   private final ObjectProperty<Pair<BctOperationStatus, Boolean>> operationState;
   @NotNull
   private final ObjectProperty<BbpDetails> bbpDetails;

   @Inject
   public BctActionPopupModel(@NotNull UiParticipantMixin uiParticipantMixin) {
      super();
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      this.uiParticipantMixin = uiParticipantMixin;
      this.remainingRuntimeActivity = new SimpleIntegerProperty();
      this.totalRuntimeActivity = new SimpleIntegerProperty();
      this.runtimePercentage = new SimpleIntegerProperty(0);
      this.operationState = new SimpleObjectProperty<>(new Pair<>(BctOperationStatus.READY, false));
      this.bbpDetails = new SimpleObjectProperty<>(new BbpDetails(null, null, null, null, null, null, null, null, null, null, null, 2047, null));
   }

   @NotNull
   public final IntegerProperty getRemainingRuntimeActivity() {
      return this.remainingRuntimeActivity;
   }

   public final void setRemainingRuntimeActivity(@NotNull IntegerProperty $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.remainingRuntimeActivity = $set$$$;
   }

   @NotNull
   public final IntegerProperty getTotalRuntimeActivity() {
      return this.totalRuntimeActivity;
   }

   public final void setTotalRuntimeActivity(@NotNull IntegerProperty $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.totalRuntimeActivity = $set$$$;
   }

   @NotNull
   public final IntegerProperty getRuntimePercentage() {
      return this.runtimePercentage;
   }

   public final void setRuntimePercentage(@NotNull IntegerProperty $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.runtimePercentage = $set$$$;
   }

   @NotNull
   public final ObjectProperty<Pair<BctOperationStatus, Boolean>> getOperationState() {
      return this.operationState;
   }

   @NotNull
   public final ObjectProperty<BbpDetails> getBbpDetails() {
      return this.bbpDetails;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(FlowKt.onEach(this.getRemainingRuntimeFlow(), new BctActionPopupModel.startSubscriptions$1(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.getTotalRuntimeFlow(), new BctActionPopupModel.startSubscriptions$2(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.getStatusFlow(), new BctActionPopupModel.startSubscriptions$3(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.getBbpDetailsFlow(), new BctActionPopupModel.startSubscriptions$4(this, null)), this.getScope());
   }

   private final void updateValidTimeAvailable() {
      this.operationState.set(TuplesKt.to(this.operationState.get().getFirst(), this.remainingRuntimeActivity.get() >= 0));
   }

   private final void calcRuntimePercentage() {
      int remainingRuntime = this.remainingRuntimeActivity.get();
      int totalRuntime = this.totalRuntimeActivity.get();
      this.runtimePercentage
         .set(remainingRuntime >= 0 && totalRuntime >= 1 ? Math.max(MathKt.roundToInt(100.0 * (1.0 - (double)remainingRuntime / totalRuntime)), 0) : 0);
      Logger logger = AbstractService.Companion.getLOGGER();
      Object[] logArguments = new Object[]{this.runtimePercentage.get(), totalRuntime, remainingRuntime};
      logger.debug("Percentage: {} Total runtime: {} Remaining runtime: {}", logArguments);
   }

   private final Flow<BctStatusInfo> getStatusFlow() {
      return UiFlowUtils.INSTANCE.getNotNullConflatedFlow(this.uiParticipantMixin, Status.INSTANCE);
   }

   private final Flow<Integer> getRemainingRuntimeFlow() {
      return UiFlowUtils.INSTANCE.getNotNullConflatedFlow(this.uiParticipantMixin, RemainingRuntimeAction.INSTANCE);
   }

   private final Flow<Integer> getTotalRuntimeFlow() {
      return UiFlowUtils.INSTANCE.getNotNullConflatedFlow(this.uiParticipantMixin, TotalRuntimeAction.INSTANCE);
   }

   private final Flow<BbpDetails> getBbpDetailsFlow() {
      return UiFlowUtils.INSTANCE
         .getNotNullConflatedFlow(this.uiParticipantMixin, com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.BbpDetails.INSTANCE);
   }

   public final void stopBctAction() {
      this.uiParticipantMixin.getBus().rpcSync(StopBctAction.INSTANCE, Unit.INSTANCE).handleLeft(BctActionPopupModel::stopBctAction$lambda$0);
   }

   private static final void stopBctAction$lambda$0(ErrorResult bctError) {
      AbstractService.Companion.getLOGGER().error("Error during stopping bct action. {}.", bctError);
   }

   public static final CoroutineDispatcher access$getJavaFx(BctActionPopupModel $this) {
      return $this.getJavaFx();
   }

   public static final void access$calcRuntimePercentage(BctActionPopupModel $this) {
      $this.calcRuntimePercentage();
   }

   public static final void access$updateValidTimeAvailable(BctActionPopupModel $this) {
      $this.updateValidTimeAvailable();
   }

   @DebugMetadata(
      f = "BctActionPopupModel.kt",
      l = 44,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup.BctActionPopupModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
      int label;
      int I$0;
      final BctActionPopupModel this$0;

      startSubscriptions$1(BctActionPopupModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               int it = this.I$0;
               CoroutineContext javaFxContext = BctActionPopupModel.access$getJavaFx(this.this$0);
               Function2 block = new BctActionPopupModel.startSubscriptions$1.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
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
         BctActionPopupModel.startSubscriptions$1 continuation = new BctActionPopupModel.startSubscriptions$1(this.this$0, $completion);
         continuation.I$0 = ((Number)value).intValue();
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(int p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctActionPopupModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctActionPopupModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup.BctActionPopupModel$startSubscriptions$1$1"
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
         final BctActionPopupModel this$0;
         final int $it;

         $1(BctActionPopupModel $receiver, int $it, Continuation $completion) {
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
                  this.this$0.getRemainingRuntimeActivity().set(this.$it);
                  BctActionPopupModel.access$calcRuntimePercentage(this.this$0);
                  BctActionPopupModel.access$updateValidTimeAvailable(this.this$0);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BctActionPopupModel.startSubscriptions$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctActionPopupModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
      // Bruecke wie im Bytecode (invoke(Object…) entpackt primitive Argumente)
      @Override
      public Object invoke(Integer p1, Continuation<? super Unit> p2) {
         return this.invoke((int)p1, p2);
      }

   }

   @DebugMetadata(
      f = "BctActionPopupModel.kt",
      l = 52,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup.BctActionPopupModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
      int label;
      int I$0;
      final BctActionPopupModel this$0;

      startSubscriptions$2(BctActionPopupModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               int it = this.I$0;
               CoroutineContext javaFxContext = BctActionPopupModel.access$getJavaFx(this.this$0);
               Function2 block = new BctActionPopupModel.startSubscriptions$2.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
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
         BctActionPopupModel.startSubscriptions$2 continuation = new BctActionPopupModel.startSubscriptions$2(this.this$0, $completion);
         continuation.I$0 = ((Number)value).intValue();
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(int p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctActionPopupModel.startSubscriptions$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctActionPopupModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup.BctActionPopupModel$startSubscriptions$2$1"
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
         final BctActionPopupModel this$0;
         final int $it;

         $1(BctActionPopupModel $receiver, int $it, Continuation $completion) {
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
                  this.this$0.getTotalRuntimeActivity().set(this.$it);
                  BctActionPopupModel.access$calcRuntimePercentage(this.this$0);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BctActionPopupModel.startSubscriptions$2.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctActionPopupModel.startSubscriptions$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
      // Bruecke wie im Bytecode (invoke(Object…) entpackt primitive Argumente)
      @Override
      public Object invoke(Integer p1, Continuation<? super Unit> p2) {
         return this.invoke((int)p1, p2);
      }

   }

   @DebugMetadata(
      f = "BctActionPopupModel.kt",
      l = 59,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup.BctActionPopupModel$startSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;"}
   )
   static final class startSubscriptions$3 extends SuspendLambda implements Function2<BctStatusInfo, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctActionPopupModel this$0;

      startSubscriptions$3(BctActionPopupModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BctStatusInfo it = (BctStatusInfo)this.L$0;
               CoroutineContext javaFxContext = BctActionPopupModel.access$getJavaFx(this.this$0);
               Function2 block = new BctActionPopupModel.startSubscriptions$3.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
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
         BctActionPopupModel.startSubscriptions$3 continuation = new BctActionPopupModel.startSubscriptions$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BctStatusInfo p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctActionPopupModel.startSubscriptions$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctActionPopupModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup.BctActionPopupModel$startSubscriptions$3$1"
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
         final BctActionPopupModel this$0;
         final BctStatusInfo $it;

         $1(BctActionPopupModel $receiver, BctStatusInfo $it, Continuation $completion) {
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
                  this.this$0.getOperationState().set(TuplesKt.to(this.$it.getOperationStatus(), this.this$0.getOperationState().get().getSecond()));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BctActionPopupModel.startSubscriptions$3.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctActionPopupModel.startSubscriptions$3.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BctActionPopupModel.kt",
      l = 62,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup.BctActionPopupModel$startSubscriptions$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;"}
   )
   static final class startSubscriptions$4 extends SuspendLambda implements Function2<BbpDetails, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctActionPopupModel this$0;

      startSubscriptions$4(BctActionPopupModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BbpDetails it = (BbpDetails)this.L$0;
               CoroutineContext javaFxContext = BctActionPopupModel.access$getJavaFx(this.this$0);
               Function2 block = new BctActionPopupModel.startSubscriptions$4.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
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
         BctActionPopupModel.startSubscriptions$4 continuation = new BctActionPopupModel.startSubscriptions$4(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BbpDetails p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctActionPopupModel.startSubscriptions$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctActionPopupModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup.BctActionPopupModel$startSubscriptions$4$1"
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
         final BctActionPopupModel this$0;
         final BbpDetails $it;

         $1(BctActionPopupModel $receiver, BbpDetails $it, Continuation $completion) {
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
                  this.this$0.getBbpDetails().set(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BctActionPopupModel.startSubscriptions$4.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctActionPopupModel.startSubscriptions$4.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
