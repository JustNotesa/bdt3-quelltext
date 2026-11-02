package com.bosch.ebike.diagnostic.common.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(
   f = "ServicesInitializer.kt",
   l = 341,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.common.service.ServicesInitializer$doInit$1$invokeSuspend$$inlined$combine$2$3"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u008a@\u00a8\u0006\u0007",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$2"}
)
public final class ServicesInitializer$doInit$1$invokeSuspend$$inlined$combine$2$$3
   extends SuspendLambda
   implements Function3<Object, Object, Object, Object> { // generisch im Original anders
   int label;
   private Object L$0;
   Object L$1;
   final ServicesInitializer this$0;
   final List $servicesInitialized$inlined;

   public ServicesInitializer$doInit$1$invokeSuspend$$inlined$combine$2$$3(Continuation $completion, ServicesInitializer initializer, List servicesInitialized) {
      super(3, $completion);
      this.this$0 = initializer;
      this.$servicesInitialized$inlined = servicesInitialized;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            FlowCollector $this$combineInternal = (FlowCollector)this.L$0;
            Object[] it = (Object[])this.L$1;
            FlowCollector collector = $this$combineInternal;
            MutableStateFlow allServicesInitializedFlow = ServicesInitializer.access$get_allServicesInitialized$p(this.this$0);
            Iterable $this$fold$iv = this.$servicesInitialized$inlined;
            MutableStateFlow allServicesInitializedFlowValue = allServicesInitializedFlow;
            Iterable $i$f$fold = $this$fold$iv;
            var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$fold$iv, 10));

            for (Object item$iv$iv : $i$f$fold) {
               StateFlow a = (StateFlow)item$iv$iv;
               Collection destination = destination$iv$iv;
               destination.add(Boxing.boxBoolean((Boolean)a.getValue()));
            }

            $this$fold$iv = (Iterable & List)destination$iv$iv;
            Boolean initialValue = Boxing.boxBoolean(true);
            allServicesInitializedFlowValue = allServicesInitializedFlowValue;
            Object accumulator$iv = initialValue;

            for (Object element$iv : $this$fold$iv) {
               boolean initializedValue = (Boolean)element$iv;
               boolean a = (Boolean)accumulator$iv;
               accumulator$iv = Boxing.boxBoolean(a & initializedValue);
            }

            allServicesInitializedFlowValue.setValue(accumulator$iv);
            Unit unitResult = Unit.INSTANCE;
            Continuation continuation = this;
            this.label = 1;
            if (collector.emit(unitResult, continuation) == suspended) {
               return suspended;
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
   public final Object invoke(@NotNull FlowCollector<? super Unit> p1, @NotNull Object[] p2, @Nullable Continuation<? super Unit> p3) {
      ServicesInitializer$doInit$1$invokeSuspend$$inlined$combine$2$$3 lambda = new ServicesInitializer$doInit$1$invokeSuspend$$inlined$combine$2$$3(
         p3, this.this$0, this.$servicesInitialized$inlined
      );
      lambda.L$0 = p1;
      lambda.L$1 = p2;
      return lambda.invokeSuspend(Unit.INSTANCE);
   }

   // Brücke wie im Original-Bytecode
   @Override
   public Object invoke(Object p1, Object p2, Object p3) {
      return this.invoke((FlowCollector<? super Unit>)p1, (Object[])p2, (Continuation<? super Unit>)p3);
   }
}
