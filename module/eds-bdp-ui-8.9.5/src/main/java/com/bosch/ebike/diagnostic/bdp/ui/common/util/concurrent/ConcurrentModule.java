package com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent;

import com.bosch.ebike.diagnostic.base.domain.framework.persistence.properties.ConfigurationProperties;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactoryImpl;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.CallbackExecutor;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.TaskExecutor;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.TaskExecutorImpl;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.name.Names;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import javax.inject.Inject;
import javax.inject.Singleton;

public class ConcurrentModule extends AbstractModule {
   private ScheduledExecutorService scheduledExecutorService;

   @Override
   protected void configure() {
      this.bind(TaskExecutor.class).to(TaskExecutorImpl.class);
      this.bind(CallbackExecutor.class).annotatedWith(Names.named("callbackExecutor")).to(TaskExecutorImpl.class);
      this.bind(CallbackExecutor.class).annotatedWith(Names.named("uiCallbackExecutor")).to(JavaFXUIThreadCallbackExecutor.class);
      this.bind(UIExecutor.class).to(JavaFXUIThreadCallbackExecutor.class);
      this.bind(UISupplierExecutor.class).to(JavaFXUIThreadCallbackExecutor.class);
      this.bind(TaskFactory.class).to(TaskFactoryImpl.class);
      this.bind(ExecutorService.class).annotatedWith(Names.named("singleThreadedExecutor")).toProvider(Executors::newSingleThreadExecutor);
   }

   @Provides
   @Singleton
   @Inject
   public ScheduledExecutorService scheduledExecutorService(ConfigurationProperties properties) {
      if (this.scheduledExecutorService == null) {
         this.scheduledExecutorService = Executors.newScheduledThreadPool(properties.getThreadPoolCoreThreadCount());
      }

      return this.scheduledExecutorService;
   }

   public ScheduledExecutorService getProvidedScheduledExecutorService() {
      return this.scheduledExecutorService;
   }
}
