package com.bosch.ebike.diagnostic.feature.releaseset.api;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0007\u00b8\u0006\t",
   d2 = {
         "kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1",
         "Lkotlinx/coroutines/flow/Flow;",
         "collect",
         "",
         "collector",
         "Lkotlinx/coroutines/flow/FlowCollector;",
         "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "kotlinx-coroutines-core",
         "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1",
         "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1"
   }
)
public final class ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1
   implements Flow<Pair<? extends Component, ? extends IdentificationData>> {
   final Flow $this_unsafeTransform$inlined;
   final Component $component$inlined;

   public ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1(Flow var1, Component var2) {
      this.$this_unsafeTransform$inlined = var1;
      this.$component$inlined = var2;
   }

   @Nullable
   @Override
   public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
      FlowCollector $this$unsafeTransform_u24lambda_u2d0 = collector;
      int $i$a$$unsafeFlow$FlowKt__EmittersKt$unsafeTransform$1 = 0;
      Object var10000 = this.$this_unsafeTransform$inlined
         .collect(
            new ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2(
               $this$unsafeTransform_u24lambda_u2d0, this.$component$inlined
            ),
            $completion
         );
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }
}
