package com.bosch.ebike.diagnostic.common.common.service;

import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016\u00a8\u0006\t\u00b8\u0006\u0000",
   d2 = {
         "kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1",
         "Lkotlin/coroutines/AbstractCoroutineContextElement;",
         "Lkotlinx/coroutines/CoroutineExceptionHandler;",
         "handleException",
         "",
         "context",
         "Lkotlin/coroutines/CoroutineContext;",
         "exception",
         "",
         "kotlinx-coroutines-core"
   }
)
public final class CoroutinesModule$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
   public CoroutinesModule$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key $super_call_param$1) {
      super($super_call_param$1);
   }

   @Override
   public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
      Throwable e = exception;
      CoroutineContext c = context;
      int $i$a$$CoroutineExceptionHandler$CoroutinesModule$Companion$coroutineExceptionHandler$1 = 0;
      CoroutinesModule.access$getLOGGER$cp().error("Error in coroutine: {}", c, e);
   }
}
