package com.bosch.ebike.diagnostic.feature.diagnostic.overview;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BasicComponentInformationService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(
   f = "DiagnosticOverviewSourceBes2.kt",
   l = 333,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewSourceBes2$createComponent$$inlined$combine$1$3"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u008a@\u00a8\u0006\u0007",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$6$2"}
)
public final class DiagnosticOverviewSourceBes2$createComponent$$inlined$combine$1$$3
   extends SuspendLambda
   implements Function3<FlowCollector<? super Bes2DiagnosticOverviewComponent>, Object[], Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;
   final DiagnosticOverviewSourceBes2 this$0;
   final Bes2Component $base$inlined;
   final TYPE_VARIANT $type$inlined;
   final Bes2BasicComponentInformationService $service$inlined;

   public DiagnosticOverviewSourceBes2$createComponent$$inlined$combine$1$$3(
      Continuation $completion, DiagnosticOverviewSourceBes2 var2, Bes2Component var3, TYPE_VARIANT var4, Bes2BasicComponentInformationService var5
   ) {
      super(3, $completion);
      this.this$0 = var2;
      this.$base$inlined = var3;
      this.$type$inlined = var4;
      this.$service$inlined = var5;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            FlowCollector $this$combineInternal = (FlowCollector)this.L$0;
            Object[] it = (Object[])this.L$1;
            FlowCollector var5 = $this$combineInternal;
            int $i$a$$combine$DiagnosticOverviewSourceBes2$createComponent$1 = 0;
            Bes2DiagnosticOverviewComponent var10001 = DiagnosticOverviewSourceBes2.access$readComponent(
               this.this$0, this.$base$inlined, this.$type$inlined, this.$service$inlined
            );
            Continuation var10002 = this;
            this.label = 1;
            if (var5.emit(var10001, var10002) == var2) {
               return var2;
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
   public final Object invoke(@NotNull FlowCollector<? super Bes2DiagnosticOverviewComponent> p1, @NotNull Object[] p2, @Nullable Continuation<? super Unit> p3) {
      DiagnosticOverviewSourceBes2$createComponent$$inlined$combine$1$$3 var4 = new DiagnosticOverviewSourceBes2$createComponent$$inlined$combine$1$$3(
         p3, this.this$0, this.$base$inlined, this.$type$inlined, this.$service$inlined
      );
      var4.L$0 = p1;
      var4.L$1 = p2;
      return var4.invokeSuspend(Unit.INSTANCE);
   }
}
