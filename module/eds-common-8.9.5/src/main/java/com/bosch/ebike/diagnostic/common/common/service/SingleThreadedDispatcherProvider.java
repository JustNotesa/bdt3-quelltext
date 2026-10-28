package com.bosch.ebike.diagnostic.common.common.service;

import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.name.Named;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0003\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/service/SingleThreadedDispatcherProvider;",
         "Lcom/google/inject/Provider;",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "defaultDispatcher",
         "(Lkotlinx/coroutines/CoroutineDispatcher;)V",
         "get",
         "eds-common"
   }
)
public final class SingleThreadedDispatcherProvider implements Provider<CoroutineDispatcher> {
   @NotNull
   private final CoroutineDispatcher defaultDispatcher;

   @Inject
   private SingleThreadedDispatcherProvider(@Named("Dispatcher_Default") CoroutineDispatcher defaultDispatcher) {
      this.defaultDispatcher = defaultDispatcher;
   }

   @NotNull
   public CoroutineDispatcher get() {
      return this.defaultDispatcher.limitedParallelism(1);
   }
}
