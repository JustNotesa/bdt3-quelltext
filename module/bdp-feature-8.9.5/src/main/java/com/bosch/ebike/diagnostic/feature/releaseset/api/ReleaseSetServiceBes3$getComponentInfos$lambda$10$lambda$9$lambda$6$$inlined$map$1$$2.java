package com.bosch.ebike.diagnostic.feature.releaseset.api;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\b",
   d2 = {
         "<anonymous>",
         "",
         "T",
         "R",
         "value",
         "emit",
         "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1",
         "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"
   }
)
public final class ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;
   final Component $component$inlined;

   public ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2(FlowCollector $receiver, Component var2) {
      this.$this_unsafeFlow = $receiver;
      this.$component$inlined = var2;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation var2) {
      ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2$$1 $continuation;
      label25: {
         if (var2 instanceof ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2$$1) {
            $continuation = (ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2$$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2$$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Object valuex = value;
            FlowCollector $this$map_u24lambda_u2d4 = this.$this_unsafeFlow;
            int $i$a$$unsafeTransform$FlowKt__TransformKt$map$1 = 0;
            FlowCollector var9 = $this$map_u24lambda_u2d4;
            IdentificationData it = (IdentificationData)valuex;
            int $i$a$$map$ReleaseSetServiceBes3$getComponentInfos$1$1$infos$1$1 = 0;
            Pair var10000;
            if (it != null) {
               IdentificationData itx = it;
               int $i$a$$let$ReleaseSetServiceBes3$getComponentInfos$1$1$infos$1$1$1 = 0;
               var10000 = TuplesKt.to(this.$component$inlined, itx);
            } else {
               var10000 = null;
            }

            $continuation.label = 1;
            if (var9.emit(var10000, $continuation) == var5) {
               return var5;
            }
            break;
         }
         case 1: {
            int $i$a$$unsafeTransform$FlowKt__TransformKt$map$1 = 0;
            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Unit.INSTANCE;
   }
}
