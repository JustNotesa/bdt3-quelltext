package com.bosch.ebike.diagnostic.common.common.service;

import com.google.inject.AbstractModule;
import com.google.inject.name.Names;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.CoroutineExceptionHandler.Key;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/service/CoroutinesModule;",
         "Lcom/google/inject/AbstractModule;",
         "()V",
         "configure",
         "",
         "createScope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "Companion",
         "eds-common"
   }
)
public final class CoroutinesModule extends AbstractModule {
   @NotNull
   public static final CoroutinesModule.Companion Companion = new CoroutinesModule.Companion(null);
   private static final Logger LOGGER = LoggerFactory.getLogger(CoroutinesModule.class);
   @NotNull
   private static final CoroutineExceptionHandler coroutineExceptionHandler;

   @Override
   protected void configure() {
      super.configure();
      this.bind(CoroutineScope.class).annotatedWith(Names.named("CoroutineScope_DefaultScope")).toProvider(this::createScope);
      this.bind(CoroutineDispatcher.class).annotatedWith(Names.named("Dispatcher_Default")).toInstance(Dispatchers.getDefault());
      this.bind(CoroutineDispatcher.class).annotatedWith(Names.named("Dispatcher_IO")).toInstance(Dispatchers.getIO());
      this.bind(CoroutineDispatcher.class).annotatedWith(Names.named("Dispatcher_SingleThreaded")).toProvider(SingleThreadedDispatcherProvider.class);
   }

   @NotNull
   public final CoroutineScope createScope() {
      return CoroutineScopeKt.CoroutineScope(KotlinBruecke.SupervisorKt_SupervisorJob$default(null, 1, null).plus(coroutineExceptionHandler));
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   static {
      int $i$f$CoroutineExceptionHandler = 0;
      Key var1 = CoroutineExceptionHandler.Key;
      coroutineExceptionHandler = new CoroutinesModule$special$$inlined$CoroutineExceptionHandler$1(var1);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/service/CoroutinesModule$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "coroutineExceptionHandler",
            "Lkotlinx/coroutines/CoroutineExceptionHandler;",
            "eds-common"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
