package com.bosch.ebike.diagnostic.bdp.ui.view.statusarea;

import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileView;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
public final class StatusAreaModel$startSubscriptions$$inlined$map$3$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;
   final StatusAreaModel this$0;

   public StatusAreaModel$startSubscriptions$$inlined$map$3$$2(FlowCollector $receiver, StatusAreaModel service) {
      this.$this_unsafeFlow = $receiver;
      this.this$0 = service;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation completion) {
      StatusAreaModel$startSubscriptions$$inlined$map$3$$2$$1 $continuation;
      label29: {
         if (completion instanceof StatusAreaModel$startSubscriptions$$inlined$map$3$$2$$1) {
            $continuation = (StatusAreaModel$startSubscriptions$$inlined$map$3$$2$$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label29;
            }
         }

         $continuation = new StatusAreaModel$startSubscriptions$$inlined$map$3$$2$$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Object valuex = value;
            FlowCollector $this$map_u24lambda_u2d4 = this.$this_unsafeFlow;
            FlowCollector collector = $this$map_u24lambda_u2d4;
            List it = (List)valuex;
            Iterable $this$map$iv = it;
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

            for (Object item$iv$iv : $this$mapTo$iv$iv) {
               DiagnosticOverviewComponentId component = (DiagnosticOverviewComponentId)item$iv$iv;
               Collection destination = destination$iv$iv;
               destination.add(
                  StatusAreaModel.access$getViewLoader$p(this.this$0)
                     .load(NavigationTileView.class, StatusAreaModel.access$getNavigationTileViewModelProvider$p(this.this$0).get(component))
               );
            }

            List viewTuples = (List)destination$iv$iv;
            $continuation.label = 1;
            if (collector.emit(viewTuples, $continuation) == suspended) {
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
