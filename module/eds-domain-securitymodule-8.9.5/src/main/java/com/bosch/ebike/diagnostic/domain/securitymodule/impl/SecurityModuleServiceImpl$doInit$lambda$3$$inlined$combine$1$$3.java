package com.bosch.ebike.diagnostic.domain.securitymodule.impl;

import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleModule;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(
   f = "SecurityModuleServiceImpl.kt",
   l = 333,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.domain.securitymodule.impl.SecurityModuleServiceImpl$doInit$lambda-3$$inlined$combine$1$3"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u008a@\u00a8\u0006\u0007",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$6$2"}
)
public final class SecurityModuleServiceImpl$doInit$lambda$3$$inlined$combine$1$$3
   extends SuspendLambda
   implements Function3<FlowCollector<? super SecurityModuleModule>, Object[], Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;
   final Collection $securityModuleModules$inlined;

   public SecurityModuleServiceImpl$doInit$lambda$3$$inlined$combine$1$$3(Continuation $completion, Collection securityModuleModules) {
      super(3, $completion);
      this.$securityModuleModules$inlined = securityModuleModules;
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
            Iterable securityModuleModules = this.$securityModuleModules$inlined;
            Iterator iterator = securityModuleModules.iterator();

            Object availableModule;
            while (true) {
               if (!iterator.hasNext()) {
                  availableModule = null;
                  break;
               }

               Object module = iterator.next();
               SecurityModuleModule itx = (SecurityModuleModule)module;
               if (itx.isAvailable().getValue()) {
                  availableModule = module;
                  break;
               }
            }

            Continuation continuation = this;
            this.label = 1;
            if (collector.emit(availableModule, continuation) == suspended) {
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
   public final Object invoke(@NotNull FlowCollector<? super SecurityModuleModule> p1, @NotNull Object[] p2, @Nullable Continuation<? super Unit> p3) {
      SecurityModuleServiceImpl$doInit$lambda$3$$inlined$combine$1$$3 continuation = new SecurityModuleServiceImpl$doInit$lambda$3$$inlined$combine$1$$3(
         p3, this.$securityModuleModules$inlined
      );
      continuation.L$0 = p1;
      continuation.L$1 = p2;
      return continuation.invokeSuspend(Unit.INSTANCE);
   }
}
