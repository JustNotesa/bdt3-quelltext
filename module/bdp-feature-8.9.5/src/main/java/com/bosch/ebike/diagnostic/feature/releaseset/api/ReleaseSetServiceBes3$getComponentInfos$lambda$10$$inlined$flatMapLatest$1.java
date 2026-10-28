package com.bosch.ebike.diagnostic.feature.releaseset.api;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(
   f = "ReleaseSetServiceBes3.kt",
   l = 226,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3$getComponentInfos$lambda-10$$inlined$flatMapLatest$1"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u008a@\u00a8\u0006\u0006",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}
)
public final class ReleaseSetServiceBes3$getComponentInfos$lambda$10$$inlined$flatMapLatest$1
   extends SuspendLambda
   implements Function3<FlowCollector<? super Map<Component, ? extends IdentificationData>>, List<? extends Component>, Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;
   final ReleaseSetServiceBes3 this$0;

   public ReleaseSetServiceBes3$getComponentInfos$lambda$10$$inlined$flatMapLatest$1(Continuation $completion, ReleaseSetServiceBes3 var2) {
      super(3, $completion);
      this.this$0 = var2;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            FlowCollector $this$transformLatest = (FlowCollector)this.L$0;
            Object it = this.L$1;
            FlowCollector var5 = $this$transformLatest;
            List componentList = (List)it;
            int $i$a$$flatMapLatest$ReleaseSetServiceBes3$getComponentInfos$1$1 = 0;
            Iterable $this$map$iv = componentList;
            int $i$f$map = 0;
            Iterable $this$unsafeTransform$iv$iv = $this$map$iv;
            var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            int $i$f$mapTo = 0;

            for (Object item$iv$iv : $this$unsafeTransform$iv$iv) {
               Component component = (Component)item$iv$iv;
               Collection var16 = destination$iv$iv;
               int $i$a$$map$ReleaseSetServiceBes3$getComponentInfos$1$1$infos$1 = 0;
               Flow $this$map$ivx = ReleaseSetServiceBes3.access$getInfos(this.this$0, component);
               int $i$f$mapx = 0;
               Flow $this$unsafeTransform$iv$ivx = $this$map$ivx;
               int $i$f$unsafeTransform = 0;
               int $i$f$unsafeFlow = 0;
               var16.add(new ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1($this$unsafeTransform$iv$ivx, component));
            }

            List infos = (List)destination$iv$iv;
            ReleaseSetServiceBes3.Companion var10000 = ReleaseSetServiceBes3.Companion;
            int $i$f$combine = 0;
            Collection $this$toTypedArray$iv$iv = CollectionsKt.toList(infos);
            int $i$f$toTypedArray = 0;
            destination$iv$iv = $this$toTypedArray$iv$iv;
            Object[] var10001 = destination$iv$iv.toArray(new Flow[0]);
            if (var10001 == null) {
               throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }

            Flow[] flowArray$iv = (Flow[])var10001;
            $i$f$map = 0;
            Flow $this$map$ivx = ReleaseSetServiceBes3.Companion.access$ensureAllNotNull(
               var10000, new ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$$inlined$combine$1(flowArray$iv)
            );
            $i$f$map = 0;
            Flow $this$unsafeTransform$iv$ivx = $this$map$ivx;
            int $i$f$unsafeTransform = 0;
            $i$f$mapTo = 0;
            Flow var35 = new ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$$inlined$map$1($this$unsafeTransform$iv$ivx);
            Continuation var10002 = this;
            this.label = 1;
            if (FlowKt.emitAll(var5, var35, var10002) == var2) {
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
   public final Object invoke(
      @NotNull FlowCollector<? super Map<Component, ? extends IdentificationData>> p1, Object p2, @Nullable Continuation<? super Unit> p3
   ) {
      ReleaseSetServiceBes3$getComponentInfos$lambda$10$$inlined$flatMapLatest$1 var4 = new ReleaseSetServiceBes3$getComponentInfos$lambda$10$$inlined$flatMapLatest$1(
         p3, this.this$0
      );
      var4.L$0 = p1;
      var4.L$1 = p2;
      return var4.invokeSuspend(Unit.INSTANCE);
   }
}
