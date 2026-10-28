package com.bosch.ebike.diagnostic.feature.diagnostic.overview;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BasicComponentInformationService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0007\u00b8\u0006\b",
   d2 = {
         "kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1",
         "Lkotlinx/coroutines/flow/Flow;",
         "collect",
         "",
         "collector",
         "Lkotlinx/coroutines/flow/FlowCollector;",
         "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "kotlinx-coroutines-core",
         "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$$inlined$unsafeFlow$3"
   }
)
public final class DiagnosticOverviewSourceBes2$createComponent$$inlined$combine$1 implements Flow<Bes2DiagnosticOverviewComponent> {
   final Flow[] $flowArray$inlined;
   final DiagnosticOverviewSourceBes2 this$0;
   final Bes2Component $base$inlined;
   final TYPE_VARIANT $type$inlined;
   final Bes2BasicComponentInformationService $service$inlined;

   public DiagnosticOverviewSourceBes2$createComponent$$inlined$combine$1(
      Flow[] var1, DiagnosticOverviewSourceBes2 var2, Bes2Component var3, TYPE_VARIANT var4, Bes2BasicComponentInformationService var5
   ) {
      this.$flowArray$inlined = var1;
      this.this$0 = var2;
      this.$base$inlined = var3;
      this.$type$inlined = var4;
      this.$service$inlined = var5;
   }

   @Nullable
   @Override
   public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
      FlowCollector $this$combine_u24lambda_u2d11 = collector;
      int $i$a$$unsafeFlow$FlowKt__ZipKt$combine$6 = 0;
      Object var10000 = CombineKt.combineInternal(
         $this$combine_u24lambda_u2d11,
         this.$flowArray$inlined,
         new DiagnosticOverviewSourceBes2$createComponent$$inlined$combine$1$$2(this.$flowArray$inlined),
         new DiagnosticOverviewSourceBes2$createComponent$$inlined$combine$1$$3(
            null, this.this$0, this.$base$inlined, this.$type$inlined, this.$service$inlined
         ),
         $completion
      );
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }
}
