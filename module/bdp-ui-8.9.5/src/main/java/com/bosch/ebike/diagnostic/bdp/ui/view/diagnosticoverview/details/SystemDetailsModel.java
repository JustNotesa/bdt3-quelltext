package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details;

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsService;
import com.google.inject.Inject;
import java.util.List;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/details/SystemDetailsModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "detailsService",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsService;",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsService;)V",
         "latestSystemDetails",
         "Ljavafx/beans/property/ObjectProperty;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "getLatestSystemDetails",
         "()Ljavafx/beans/property/ObjectProperty;",
         "startSubscriptions",
         "",
         "bdp-ui"
   }
)
public final class SystemDetailsModel extends BdModel {
   @NotNull
   private final SystemDetailsService detailsService;
   @NotNull
   private final ObjectProperty<List<DiagnosticDetail<?>>> latestSystemDetails;

   @Inject
   public SystemDetailsModel(@NotNull SystemDetailsService detailsService) {
      super();
      Intrinsics.checkNotNullParameter(detailsService, "detailsService");
      this.detailsService = detailsService;
      this.latestSystemDetails = new SimpleObjectProperty<>(CollectionsKt.emptyList());
   }

   @NotNull
   public final ObjectProperty<List<DiagnosticDetail<?>>> getLatestSystemDetails() {
      return this.latestSystemDetails;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(FlowKt.onEach(this.detailsService.getSystemDetailsFlow(), new SystemDetailsModel.startSubscriptions$1(this, null)), this.getScope());
   }

   public static final CoroutineDispatcher access$getJavaFx(SystemDetailsModel $this) {
      return $this.getJavaFx();
   }

   @DebugMetadata(
      f = "SystemDetailsModel.kt",
      l = 30,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.SystemDetailsModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<List<? extends DiagnosticDetail<?>>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SystemDetailsModel this$0;

      startSubscriptions$1(SystemDetailsModel $receiver, Continuation $completion) {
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
               List it = (List)this.L$0;
               CoroutineContext javaFxContext = SystemDetailsModel.access$getJavaFx(this.this$0);
               Function2 block = new SystemDetailsModel.startSubscriptions$1.$1(this.this$0, it, null);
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
         SystemDetailsModel.startSubscriptions$1 continuation = new SystemDetailsModel.startSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull List<? extends DiagnosticDetail<?>> p1, @Nullable Continuation<? super Unit> p2) {
         return ((SystemDetailsModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "SystemDetailsModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.SystemDetailsModel$startSubscriptions$1$1"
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
         final SystemDetailsModel this$0;
         final List<DiagnosticDetail<?>> $it;

         $1(SystemDetailsModel $receiver, List $it, Continuation $completion) {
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
                  this.this$0.getLatestSystemDetails().setValue(CollectionsKt.emptyList());
                  this.this$0.getLatestSystemDetails().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new SystemDetailsModel.startSubscriptions$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((SystemDetailsModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
