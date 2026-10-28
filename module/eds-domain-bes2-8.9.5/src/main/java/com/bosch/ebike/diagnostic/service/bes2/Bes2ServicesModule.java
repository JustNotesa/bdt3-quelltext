package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.BikeInformationService;
import com.bosch.ebike.diagnostic.common.common.inject.FactoryModule;
import com.bosch.ebike.diagnostic.service.bes2.security.api.SecurityApi;
import com.bosch.ebike.diagnostic.service.bes2.security.impl.SecurityApiImpl;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateService;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateServiceImpl;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import com.google.inject.name.Names;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\u001a\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u001a\u0010\u000b\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ServicesModule;",
         "Lcom/bosch/ebike/diagnostic/common/common/inject/FactoryModule;",
         "()V",
         "configure",
         "",
         "provideBes2Battery1InformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "adapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpAdapter;",
         "factory",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService$Provider;",
         "provideBes2Battery2InformationService",
         "eds-domain-bes2"
   }
)
public final class Bes2ServicesModule extends FactoryModule {
   @Override
   protected void configure() {
      super.configure();
      this.bind(BikeInformationService.class).annotatedWith(Names.named("Bes2")).to(Bes2BikeInformationService.class);
      this.bind(BootLoaderDetectionService.class).to(Bes2BootloaderDetectionService.class);
      this.bind(Bes2BikeUpdateService.class).to(Bes2BikeUpdateServiceImpl.class);
      this.installFactory(Bes2BatteryInformationService.class, Bes2BatteryInformationService.Provider.class);
      this.bind(SecurityApi.class).to(SecurityApiImpl.class);
   }

   @Provides
   @Named("BBP1")
   @Singleton
   @NotNull
   public final Bes2BatteryInformationService provideBes2Battery1InformationService(
      @Named("BBP1") @NotNull Bes2BbpAdapter adapter, @NotNull Bes2BatteryInformationService.Provider factory
   ) {
      Intrinsics.checkNotNullParameter(adapter, "adapter");
      Intrinsics.checkNotNullParameter(factory, "factory");
      return factory.get(adapter);
   }

   @Provides
   @Named("BBP2")
   @Singleton
   @NotNull
   public final Bes2BatteryInformationService provideBes2Battery2InformationService(
      @Named("BBP2") @NotNull Bes2BbpAdapter adapter, @NotNull Bes2BatteryInformationService.Provider factory
   ) {
      Intrinsics.checkNotNullParameter(adapter, "adapter");
      Intrinsics.checkNotNullParameter(factory, "factory");
      return factory.get(adapter);
   }
}
