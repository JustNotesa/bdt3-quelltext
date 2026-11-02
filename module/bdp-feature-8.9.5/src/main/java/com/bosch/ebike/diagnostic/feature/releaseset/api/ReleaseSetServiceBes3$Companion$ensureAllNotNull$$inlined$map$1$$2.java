package com.bosch.ebike.diagnostic.feature.releaseset.api;

import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3.Companion.ensureAllNotNull$1$2;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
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
public final class ReleaseSetServiceBes3$Companion$ensureAllNotNull$$inlined$map$1$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;

   public ReleaseSetServiceBes3$Companion$ensureAllNotNull$$inlined$map$1$$2(FlowCollector $receiver) {
      this.$this_unsafeFlow = $receiver;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation completion) {
      ReleaseSetServiceBes3$Companion$ensureAllNotNull$$inlined$map$1$$2$$1 $continuation;
      label44: {
         if (completion instanceof ReleaseSetServiceBes3$Companion$ensureAllNotNull$$inlined$map$1$$2$$1) {
            $continuation = (ReleaseSetServiceBes3$Companion$ensureAllNotNull$$inlined$map$1$$2$$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label44;
            }
         }

         $continuation = new ReleaseSetServiceBes3$Companion$ensureAllNotNull$$inlined$map$1$$2$$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Object valuex = value;
            FlowCollector $this$map_u24lambda_u2d4 = this.$this_unsafeFlow;
            FlowCollector collector = $this$map_u24lambda_u2d4;
            Sequence items = (Sequence)valuex;
            Sequence $this$all$iv = items;

            boolean allNotNull;
            label36: {
               for (Iterator iterator = $this$all$iv.iterator(); iterator.hasNext(); ) {
                  Object element$iv = iterator.next();
                  Object elem = element$iv;
                  if (elem == null) {
                     allNotNull = false;
                     break label36;
                  }
               }

               allNotNull = true;
            }

            Sequence mappedItems = allNotNull ? SequencesKt.map(items, ensureAllNotNull$1$2.INSTANCE) : (Sequence)null;
            $continuation.label = 1;
            if (collector.emit(mappedItems, $continuation) == suspended) {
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
