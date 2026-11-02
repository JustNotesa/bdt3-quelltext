package com.bosch.ebike.diagnostic.domain.securitymodule.impl;

import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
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
   f = "SecurityModuleServiceImpl.kt",
   l = 221,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.domain.securitymodule.impl.SecurityModuleServiceImpl$doInit$$inlined$flatMapLatest$1"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u008a@\u00a8\u0006\u0006",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}
)
public final class SecurityModuleServiceImpl$doInit$$inlined$flatMapLatest$1
   extends SuspendLambda
   implements Function3<FlowCollector<? super SecurityModuleModule>, Collection<? extends SecurityModuleModule>, Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;

   public SecurityModuleServiceImpl$doInit$$inlined$flatMapLatest$1(Continuation $completion) {
      super(3, $completion);
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            FlowCollector $this$transformLatest = (FlowCollector)this.L$0;
            Object it = this.L$1;
            FlowCollector collector = $this$transformLatest;
            Collection securityModuleModules = (Collection)it;
            Iterable $this$map$iv = securityModuleModules;
            Iterable $i$f$toTypedArray = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

            for (Object item$iv$iv : $i$f$toTypedArray) {
               SecurityModuleModule itx = (SecurityModuleModule)item$iv$iv;
               Collection destination = destination$iv$iv;
               destination.add(itx.isAvailable());
            }

            List allAvailabilities = (List)destination$iv$iv;
            Collection $this$toTypedArray$iv$iv = (Collection)CollectionsKt.toList(allAvailabilities);
            destination$iv$iv = $this$toTypedArray$iv$iv;
            Object[] flowArrayRaw = destination$iv$iv.toArray(new Flow[0]);
            if (flowArrayRaw == null) {
               throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }

            Flow[] flowArray$iv = (Flow[])flowArrayRaw;
            Flow combinedFlow = new SecurityModuleServiceImpl$doInit$lambda$3$$inlined$combine$1(flowArray$iv, securityModuleModules);
            Continuation continuation = this;
            this.label = 1;
            if (FlowKt.emitAll(collector, combinedFlow, continuation) == suspended) {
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
   public final Object invoke(@NotNull FlowCollector<? super SecurityModuleModule> p1, Collection<? extends SecurityModuleModule> p2, @Nullable Continuation<? super Unit> p3) {
      SecurityModuleServiceImpl$doInit$$inlined$flatMapLatest$1 continuation = new SecurityModuleServiceImpl$doInit$$inlined$flatMapLatest$1(p3);
      continuation.L$0 = p1;
      continuation.L$1 = p2;
      return continuation.invokeSuspend(Unit.INSTANCE);
   }
}
