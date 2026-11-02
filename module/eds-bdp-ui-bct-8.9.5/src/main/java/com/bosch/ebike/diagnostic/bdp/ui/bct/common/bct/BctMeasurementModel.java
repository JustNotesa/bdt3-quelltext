package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct;

import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.MeasuredCapacity;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.google.inject.Inject;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H\u0002J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0019J\u0010\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0019H\u0002J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0019J\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0019J\b\u0010 \u001a\u00020!H\u0016R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctMeasurementModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "bbpDetails",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "getBbpDetails",
         "()Ljavafx/beans/property/ObjectProperty;",
         "setBbpDetails",
         "(Ljavafx/beans/property/ObjectProperty;)V",
         "calculatedPercentage",
         "Ljavafx/beans/property/DoubleProperty;",
         "getCalculatedPercentage",
         "()Ljavafx/beans/property/DoubleProperty;",
         "setCalculatedPercentage",
         "(Ljavafx/beans/property/DoubleProperty;)V",
         "measuredCapacity",
         "Ljavafx/beans/property/IntegerProperty;",
         "getMeasuredCapacity",
         "()Ljavafx/beans/property/IntegerProperty;",
         "setMeasuredCapacity",
         "(Ljavafx/beans/property/IntegerProperty;)V",
         "getBbpDetailsFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "getCappedMeasuredCapacityFlow",
         "",
         "getMeasuredCapacityFlow",
         "getMeasurementRatioFlow",
         "",
         "getNominalCapacityFlow",
         "startSubscriptions",
         "",
         "eds-bdp-ui-bct"
   }
)
public final class BctMeasurementModel extends BdModel {
   @NotNull
   private final UiParticipantMixin uiParticipantMixin;
   @NotNull
   private ObjectProperty<BbpDetails> bbpDetails;
   @NotNull
   private IntegerProperty measuredCapacity;
   @NotNull
   private DoubleProperty calculatedPercentage;

   @Inject
   public BctMeasurementModel(@NotNull UiParticipantMixin uiParticipantMixin) {
      super();
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      this.uiParticipantMixin = uiParticipantMixin;
      this.bbpDetails = new SimpleObjectProperty<>(new BbpDetails(null, null, null, null, null, null, null, null, null, null, null, 2047, null));
      this.measuredCapacity = new SimpleIntegerProperty(-1);
      this.calculatedPercentage = new SimpleDoubleProperty(0.0);
   }

   @NotNull
   public final ObjectProperty<BbpDetails> getBbpDetails() {
      return this.bbpDetails;
   }

   public final void setBbpDetails(@NotNull ObjectProperty<BbpDetails> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.bbpDetails = $set$$$;
   }

   @NotNull
   public final IntegerProperty getMeasuredCapacity() {
      return this.measuredCapacity;
   }

   public final void setMeasuredCapacity(@NotNull IntegerProperty $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.measuredCapacity = $set$$$;
   }

   @NotNull
   public final DoubleProperty getCalculatedPercentage() {
      return this.calculatedPercentage;
   }

   public final void setCalculatedPercentage(@NotNull DoubleProperty $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.calculatedPercentage = $set$$$;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(
         FlowKt.combine(this.getNominalCapacityFlow(), this.getMeasuredCapacityFlow(), new BctMeasurementModel.startSubscriptions$1(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(FlowKt.onEach(this.getBbpDetailsFlow(), new BctMeasurementModel.startSubscriptions$2(this, null)), this.getScope());
   }

   @NotNull
   public final Flow<Integer> getCappedMeasuredCapacityFlow() {
      return FlowKt.combine(this.getMeasuredCapacityFlow(), this.getNominalCapacityFlow(), new BctMeasurementModel.getCappedMeasuredCapacityFlow$1(null));
   }

   @NotNull
   public final Flow<Double> getMeasurementRatioFlow() {
      return FlowKt.combine(this.getCappedMeasuredCapacityFlow(), this.getNominalCapacityFlow(), new BctMeasurementModel.getMeasurementRatioFlow$1(null));
   }

   @NotNull
   public final Flow<Integer> getNominalCapacityFlow() {
      Flow $this$map$iv = this.getBbpDetailsFlow();
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      return FlowKt.distinctUntilChanged(new BctMeasurementModel$getNominalCapacityFlow$$inlined$map$1($this$unsafeTransform$iv$iv));
   }

   private final Flow<BbpDetails> getBbpDetailsFlow() {
      return UiFlowUtils.INSTANCE
         .getNotNullConflatedFlow(this.uiParticipantMixin, com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.BbpDetails.INSTANCE);
   }

   private final Flow<Integer> getMeasuredCapacityFlow() {
      return FlowKt.conflate(BusFlowKt.busFlow(this.uiParticipantMixin.getBus(), MeasuredCapacity.INSTANCE));
   }

   public static final CoroutineDispatcher access$getJavaFx(BctMeasurementModel $this) {
      return $this.getJavaFx();
   }

   @DebugMetadata(
      f = "BctMeasurementModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel$getCappedMeasuredCapacityFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u008a@",
      d2 = {"<anonymous>", "", "measCap", "nomCap"}
   )
   static final class getCappedMeasuredCapacityFlow$1 extends SuspendLambda implements Function3<Integer, Integer, Continuation<? super Integer>, Object> {
      int label;
      Object L$0;
      Object L$1;

      getCappedMeasuredCapacityFlow$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Integer measCap = (Integer)this.L$0;
               Integer nomCap = (Integer)this.L$1;
               return Boxing.boxInt(BctMeasurementCalculationsUtils.calcMeasuredCapacity(measCap, nomCap));
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable Integer p1, @Nullable Integer p2, @Nullable Continuation<? super Integer> p3) {
         BctMeasurementModel.getCappedMeasuredCapacityFlow$1 continuation = new BctMeasurementModel.getCappedMeasuredCapacityFlow$1(p3);
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BctMeasurementModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel$getMeasurementRatioFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "measCap", "", "nomCap"}
   )
   static final class getMeasurementRatioFlow$1 extends SuspendLambda implements Function3<Integer, Integer, Continuation<? super Double>, Object> {
      int label;
      int I$0;
      Object L$0;

      getMeasurementRatioFlow$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               int measCap = this.I$0;
               Integer nomCap = (Integer)this.L$0;
               return Boxing.boxDouble(BctMeasurementCalculationsUtils.calcMeasuredPercentage(Boxing.boxInt(measCap), nomCap));
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(int p1, @Nullable Integer p2, @Nullable Continuation<? super Double> p3) {
         BctMeasurementModel.getMeasurementRatioFlow$1 continuation = new BctMeasurementModel.getMeasurementRatioFlow$1(p3);
         continuation.I$0 = p1;
         continuation.L$0 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
      // Bruecke wie im Bytecode (invoke(Object…) entpackt primitive Argumente)
      @Override
      public Object invoke(Integer p1, Integer p2, Continuation<? super Double> p3) {
         return this.invoke((int)p1, p2, p3);
      }

   }

   @DebugMetadata(
      f = "BctMeasurementModel.kt",
      l = 62,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "nomCap", "", "measCap"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function3<Integer, Integer, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      Object L$1;
      final BctMeasurementModel this$0;

      startSubscriptions$1(BctMeasurementModel $receiver, Continuation $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Integer nomCap = (Integer)this.L$0;
               Integer measCap = (Integer)this.L$1;
               CoroutineContext context = BctMeasurementModel.access$getJavaFx(this.this$0);
               Function2 block = new BctMeasurementModel.startSubscriptions$1.$1(this.this$0, measCap, nomCap, null);
               Continuation continuation = this;
               this.L$0 = null;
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

      @Nullable
      public final Object invoke(@Nullable Integer p1, @Nullable Integer p2, @Nullable Continuation<? super Unit> p3) {
         BctMeasurementModel.startSubscriptions$1 continuation = new BctMeasurementModel.startSubscriptions$1(this.this$0, p3);
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctMeasurementModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel$startSubscriptions$1$1"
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
         final BctMeasurementModel this$0;
         final Integer $measCap;
         final Integer $nomCap;

         $1(BctMeasurementModel $receiver, Integer $measCap, Integer $nomCap, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$measCap = $measCap;
            this.$nomCap = $nomCap;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getMeasuredCapacity().set(BctMeasurementCalculationsUtils.calcMeasuredCapacity(this.$measCap, this.$nomCap));
                  this.this$0.getCalculatedPercentage().set(BctMeasurementCalculationsUtils.calcMeasuredPercentage(this.$measCap, this.$nomCap));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BctMeasurementModel.startSubscriptions$1.$1(this.this$0, this.$measCap, this.$nomCap, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctMeasurementModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BctMeasurementModel.kt",
      l = 68,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;"}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function2<BbpDetails, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctMeasurementModel this$0;

      startSubscriptions$2(BctMeasurementModel $receiver, Continuation $completion) {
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
               CoroutineContext context = BctMeasurementModel.access$getJavaFx(this.this$0);
               Function2 block = new BctMeasurementModel.startSubscriptions$2.$1(this.this$0, it, null);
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
         BctMeasurementModel.startSubscriptions$2 continuation = new BctMeasurementModel.startSubscriptions$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BbpDetails p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctMeasurementModel.startSubscriptions$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctMeasurementModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel$startSubscriptions$2$1"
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
         final BctMeasurementModel this$0;
         final BbpDetails $it;

         $1(BctMeasurementModel $receiver, BbpDetails $it, Continuation $completion) {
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
            return (Continuation<Unit>)(Object)new BctMeasurementModel.startSubscriptions$2.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctMeasurementModel.startSubscriptions$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
