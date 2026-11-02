package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details;

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetails;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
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
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u0019\b\u0003\u0012\u0010\b\u0001\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/details/ComponentDetailsModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "infoFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetails;",
         "(Lkotlinx/coroutines/flow/Flow;)V",
         "getInfoFlow",
         "()Lkotlinx/coroutines/flow/Flow;",
         "latestDetails",
         "Ljavafx/beans/property/ObjectProperty;",
         "getLatestDetails",
         "()Ljavafx/beans/property/ObjectProperty;",
         "setLatestDetails",
         "(Ljavafx/beans/property/ObjectProperty;)V",
         "startSubscriptions",
         "",
         "Provider",
         "bdp-ui"
   }
)
public final class ComponentDetailsModel extends BdModel {
   @NotNull
   private final Flow<DiagnosticDetails> infoFlow;
   @NotNull
   private ObjectProperty<DiagnosticDetails> latestDetails;

   @Inject
   private ComponentDetailsModel(@Assisted Flow<DiagnosticDetails> infoFlow) {
      this.infoFlow = infoFlow;
      this.latestDetails = new SimpleObjectProperty<>();
   }

   @NotNull
   public final Flow<DiagnosticDetails> getInfoFlow() {
      return this.infoFlow;
   }

   @NotNull
   public final ObjectProperty<DiagnosticDetails> getLatestDetails() {
      return this.latestDetails;
   }

   public final void setLatestDetails(@NotNull ObjectProperty<DiagnosticDetails> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.latestDetails = $set$$$;
   }

   @Override
   public void startSubscriptions() {
      FlowKt.launchIn(FlowKt.onEach(FlowKt.conflate(this.infoFlow), new ComponentDetailsModel.startSubscriptions$1(this, null)), this.getScope());
   }

   public static final CoroutineDispatcher access$getJavaFx(ComponentDetailsModel $this) {
      return $this.getJavaFx();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H&\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/details/ComponentDetailsModel$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/details/ComponentDetailsModel;",
            "infoFlow",
            "Lkotlinx/coroutines/flow/Flow;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetails;",
            "bdp-ui"
      }
   )
   public interface Provider {
      @NotNull
      ComponentDetailsModel get(@NotNull Flow<DiagnosticDetails> infoFlow);
   }

   @DebugMetadata(
      f = "ComponentDetailsModel.kt",
      l = 33,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.ComponentDetailsModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetails;"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<DiagnosticDetails, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ComponentDetailsModel this$0;

      startSubscriptions$1(ComponentDetailsModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               DiagnosticDetails it = (DiagnosticDetails)this.L$0;
               CoroutineContext javaFxContext = ComponentDetailsModel.access$getJavaFx(this.this$0);
               Function2 block = new ComponentDetailsModel.startSubscriptions$1.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
                  return coroutineSuspended;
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
         ComponentDetailsModel.startSubscriptions$1 continuation = new ComponentDetailsModel.startSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable DiagnosticDetails p1, @Nullable Continuation<? super Unit> p2) {
         return ((ComponentDetailsModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ComponentDetailsModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.ComponentDetailsModel$startSubscriptions$1$1"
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
         final ComponentDetailsModel this$0;
         final DiagnosticDetails $it;

         $1(ComponentDetailsModel $receiver, DiagnosticDetails $it, Continuation $completion) {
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
                  this.this$0.getLatestDetails().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new ComponentDetailsModel.startSubscriptions$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ComponentDetailsModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
