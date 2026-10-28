package com.bosch.ebike.diagnostic.bdp.ui.common.service;

import com.google.inject.AbstractModule;
import com.google.inject.name.Names;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.javafx.JavaFxDispatcherKt;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014\u00a8\u0006\u0005",
   d2 = {"Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/CoroutinesUiModule;", "Lcom/google/inject/AbstractModule;", "()V", "configure", "", "eds-bdp-ui"}
)
public final class CoroutinesUiModule extends AbstractModule {
   @Override
   protected void configure() {
      super.configure();
      this.bind(CoroutineDispatcher.class).annotatedWith(Names.named("Dispatcher_JavaFX")).toInstance(JavaFxDispatcherKt.getJavaFx(Dispatchers.INSTANCE));
   }
}
