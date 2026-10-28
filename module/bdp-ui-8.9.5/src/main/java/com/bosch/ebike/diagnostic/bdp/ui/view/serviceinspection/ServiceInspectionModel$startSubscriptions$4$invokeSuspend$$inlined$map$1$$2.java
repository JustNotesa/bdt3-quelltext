package com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection;

import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceActionResult;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceInspectionResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
public final class ServiceInspectionModel$startSubscriptions$4$invokeSuspend$$inlined$map$1$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;

   public ServiceInspectionModel$startSubscriptions$4$invokeSuspend$$inlined$map$1$$2(FlowCollector $receiver) {
      this.$this_unsafeFlow = $receiver;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation var2) {
      ServiceInspectionModel$startSubscriptions$4$invokeSuspend$$inlined$map$1$$2$$1 $continuation;
      label63: {
         if (var2 instanceof ServiceInspectionModel$startSubscriptions$4$invokeSuspend$$inlined$map$1$$2$$1) {
            $continuation = (ServiceInspectionModel$startSubscriptions$4$invokeSuspend$$inlined$map$1$$2$$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label63;
            }
         }

         $continuation = new ServiceInspectionModel$startSubscriptions$4$invokeSuspend$$inlined$map$1$$2$$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            FlowCollector var9;
            boolean var30;
            label56: {
               ResultKt.throwOnFailure($result);
               Object valuex = value;
               FlowCollector $this$map_u24lambda_u2d4 = this.$this_unsafeFlow;
               int $i$a$$unsafeTransform$FlowKt__TransformKt$map$1 = 0;
               var9 = $this$map_u24lambda_u2d4;
               ServiceInspectionResult inspectionResult = (ServiceInspectionResult)valuex;
               int $i$a$$map$ServiceInspectionModel$startSubscriptions$4$hasResult$1 = 0;
               if (inspectionResult != null) {
                  Map var10000 = inspectionResult.getInspections();
                  if (var10000 != null) {
                     Collection var29 = var10000.values();
                     if (var29 != null) {
                        Iterable $this$flatMap$iv = var29;
                        int $i$f$flatMap = 0;
                        Iterable $i$f$any = $this$flatMap$iv;
                        var destination$iv$iv = new ArrayList();
                        int $i$f$flatMapTo = 0;

                        for (Object element$iv$iv : $i$f$any) {
                           Map it = (Map)element$iv$iv;
                           int $i$a$$flatMap$ServiceInspectionModel$startSubscriptions$4$hasResult$1$1 = 0;
                           Iterable list$iv$iv = it.values();
                           CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
                        }

                        var $this$any$iv = (Iterable & List)destination$iv$iv;
                        int $i$f$anyx = 0;
                        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                           var30 = false;
                           break label56;
                        }

                        for (Object element$iv : $this$any$iv) {
                           ServiceActionResult it = (ServiceActionResult)element$iv;
                           int $i$a$$any$ServiceInspectionModel$startSubscriptions$4$hasResult$1$2 = 0;
                           if (it != ServiceActionResult.NOT_CHECKED) {
                              var30 = true;
                              break label56;
                           }
                        }

                        var30 = false;
                        break label56;
                     }
                  }
               }

               var30 = false;
            }

            Boolean var10001 = Boxing.boxBoolean(var30);
            $continuation.label = 1;
            if (var9.emit(var10001, $continuation) == var5) {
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
