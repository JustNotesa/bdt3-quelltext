package com.bosch.ebike.diagnostic.feature.releaseset.api;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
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
   l = 250,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3$getComponentInfos$$inlined$flatMapLatest$1"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u008a@\u00a8\u0006\u0006",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}
)
public final class ReleaseSetServiceBes3$getComponentInfos$$inlined$flatMapLatest$1
   extends SuspendLambda
   implements Function3<FlowCollector<? super Map<Component, ? extends IdentificationData>>, Object, Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;
   final ReleaseSetServiceBes3 this$0;

   public ReleaseSetServiceBes3$getComponentInfos$$inlined$flatMapLatest$1(Continuation $completion, ReleaseSetServiceBes3 service) {
      super(3, $completion);
      this.this$0 = service;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            FlowCollector $this$transformLatest = (FlowCollector)this.L$0;
            Object it = this.L$1;
            FlowCollector collector = $this$transformLatest;
            ((Boolean)it).booleanValue();
            Iterable $this$map$iv = ReleaseSetServiceBes3.UPDATABLE_COMPONENTS;
            Iterable connectedComponentsFiltered = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

            for (Object item$iv$iv : connectedComponentsFiltered) {
               Component c = (Component)item$iv$iv;
               Collection destination = destination$iv$iv;
               Flow $this$map$ivx = BusFlowKt.busFlow(
                  ReleaseSetServiceBes3.access$getBus$p(this.this$0), c.getDataPoints().getComponentConnectedAndFullyReadOut()
               );
               Flow $this$unsafeTransform$iv$iv = $this$map$ivx;
               destination.add(new ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$1$$inlined$map$1($this$unsafeTransform$iv$iv, c));
            }

            List connectedComponentFlows = (List)destination$iv$iv;
            Flow $this$map$ivx = BusFlowKt.busFlow(
               ReleaseSetServiceBes3.access$getBus$p(this.this$0), RemoteControl.INSTANCE.getDataPoints().getRemoteControlStaticFeatureProperties()
            );
            Flow $this$unsafeTransform$iv$iv = $this$map$ivx;
            Flow canAskObcForSecondBattery = new ReleaseSetServiceBes3$getComponentInfos$lambda$10$$inlined$map$1($this$unsafeTransform$iv$iv);
            destination$iv$iv = CollectionsKt.toList(connectedComponentFlows);
            Collection thisCollection$iv$iv = destination$iv$iv;
            Object[] flowArrayRaw = thisCollection$iv$iv.toArray(new Flow[0]);
            if (flowArrayRaw == null) {
               throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }

            Flow[] flowArray$iv = (Flow[])flowArrayRaw;
            Flow connectedComponents = new ReleaseSetServiceBes3$getComponentInfos$lambda$10$$inlined$combine$1(flowArray$iv);
            Flow connectedComponentsFilteredx = FlowKt.combine(
               connectedComponents, canAskObcForSecondBattery, new ReleaseSetServiceBes3.getComponentInfos$1$connectedComponentsFiltered$1(null)
            );
            Flow $this$flatMapLatest$iv = connectedComponentsFilteredx;
            Flow filteredComponentsFlow = FlowKt.transformLatest(
               $this$flatMapLatest$iv, new ReleaseSetServiceBes3$getComponentInfos$lambda$10$$inlined$flatMapLatest$1(null, this.this$0)
            );
            Continuation continuation = this;
            this.label = 1;
            if (FlowKt.emitAll(collector, filteredComponentsFlow, continuation) == suspended) {
               return suspended;
            }
            break;
         }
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
      ReleaseSetServiceBes3$getComponentInfos$$inlined$flatMapLatest$1 lambda = new ReleaseSetServiceBes3$getComponentInfos$$inlined$flatMapLatest$1(
         p3, this.this$0
      );
      lambda.L$0 = p1;
      lambda.L$1 = p2;
      return lambda.invokeSuspend(Unit.INSTANCE);
   }
}
