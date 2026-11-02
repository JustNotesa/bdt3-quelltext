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

   public ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2(FlowCollector $receiver, Component component) {
      this.$this_unsafeFlow = $receiver;
      this.$component$inlined = component;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation completion) {
      ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2$$1 $continuation;
      label25: {
         if (completion instanceof ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2$$1) {
            $continuation = (ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2$$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2$$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Object valuex = value;
            FlowCollector $this$map_u24lambda_u2d4 = this.$this_unsafeFlow;
            FlowCollector collector = $this$map_u24lambda_u2d4;
            IdentificationData it = (IdentificationData)valuex;
            Pair componentWithIdentification;
            if (it != null) {
               IdentificationData itx = it;
               componentWithIdentification = TuplesKt.to(this.$component$inlined, itx);
            } else {
               componentWithIdentification = null;
            }

            $continuation.label = 1;
            if (collector.emit(componentWithIdentification, $continuation) == suspended) {
               return suspended;
            }
            break;
         }
         case 1: {
            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Unit.INSTANCE;
   }
}
