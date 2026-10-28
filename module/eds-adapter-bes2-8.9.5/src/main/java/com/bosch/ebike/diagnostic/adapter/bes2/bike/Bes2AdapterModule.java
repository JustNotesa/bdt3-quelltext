package com.bosch.ebike.diagnostic.adapter.bes2.bike;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2DeSerializer;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2Gateway;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.UdsCallResultTrimmer;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2Uds;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BasFlashAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BbpFlashAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BbpTwoFlashAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BduFlashAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BuiFlashAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.Bes2UdsAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.Bes2UdsAdapterImpl;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.UsbIsoTpLayer;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.UsbIsoTpLayerImpl;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.usb.Bes2BikeConnectionStateServiceImpl;
import com.bosch.ebike.diagnostic.common.common.inject.FactoryModule;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BasAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BbpAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BbpManager;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BduAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeConnectionStateService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BuiAdapter;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2DriveUnitFlashAdapter;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2FlashAdapter;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2GatewayResource;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0012\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u000eH\u0007J\u0012\u0010\u000f\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u000eH\u0007J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u001bH\u0007\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2AdapterModule;",
         "Lcom/bosch/ebike/diagnostic/common/common/inject/FactoryModule;",
         "()V",
         "configure",
         "",
         "provideBasFlashAdapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2FlashAdapter;",
         "factory",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BasFlashAdapter$Provider;",
         "provideBbp1Adapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpAdapter;",
         "instance",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BbpAdapterImpl;",
         "provideBbp1AdapterImpl",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BbpAdapterImpl$Provider;",
         "provideBbp2Adapter",
         "provideBbp2AdapterImpl",
         "provideBbpOneFlashAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BbpFlashAdapter$Provider;",
         "provideBbpTwoFlashAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BbpTwoFlashAdapter$Provider;",
         "provideBduFlashAdapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2DriveUnitFlashAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BduFlashAdapter$Provider;",
         "provideBui2xxFlashAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BuiFlashAdapter$Provider;",
         "provideBui330FlashAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2Bui330FlashAdapter$Provider;",
         "eds-adapter-bes2"
   }
)
public final class Bes2AdapterModule extends FactoryModule {
   @Override
   protected void configure() {
      super.configure();
      this.bind(UsbIsoTpLayer.class).to(UsbIsoTpLayerImpl.class);
      this.bind(Bes2UdsAdapter.class).to(Bes2UdsAdapterImpl.class);
      this.bind(Bes2DeSerializer.class).toInstance(Bes2DeSerializer.INSTANCE);
      this.bind(UdsCallResultTrimmer.class).toInstance(UdsCallResultTrimmer.INSTANCE);
      this.bind(Bes2BikeAdapter.class).to(Bes2BikeAdapterImpl.class);
      this.bind(Bes2BuiAdapter.class).to(Bes2BuiAdapterImpl.class);
      this.bind(Bes2BduAdapter.class).to(Bes2BduAdapterImpl.class);
      this.bind(Bes2BasAdapter.class).to(Bes2BasAdapterImpl.class);
      this.bind(Bes2BbpManager.class).to(BbpManagerImpl.class);
      this.bind(Bes2GatewayResource.class).to(Bes2Gateway.class);
      this.installFactory(Bes2BbpAdapterImpl.class, Bes2BbpAdapterImpl.Provider.class);
      this.installFactory(Bes2BuiFlashAdapter.class, Bes2BuiFlashAdapter.Provider.class);
      this.installFactory(Bes2Bui330FlashAdapter.class, Bes2Bui330FlashAdapter.Provider.class);
      this.installFactory(Bes2BbpFlashAdapter.class, Bes2BbpFlashAdapter.Provider.class);
      this.installFactory(Bes2BbpTwoFlashAdapter.class, Bes2BbpTwoFlashAdapter.Provider.class);
      this.installFactory(Bes2BduFlashAdapter.class, Bes2BduFlashAdapter.Provider.class);
      this.installFactory(Bes2BasFlashAdapter.class, Bes2BasFlashAdapter.Provider.class);
      this.bind(Bes2BikeConnectionStateService.class).to(Bes2BikeConnectionStateServiceImpl.class);
   }

   @Provides
   @Named("BUI2xx")
   @Singleton
   @NotNull
   public final Bes2FlashAdapter provideBui2xxFlashAdapter(@NotNull Bes2BuiFlashAdapter.Provider factory) {
      Intrinsics.checkNotNullParameter(factory, "factory");
      return factory.get(Bes2Uds.BUI.INSTANCE);
   }

   @Provides
   @Named("BUI330")
   @Singleton
   @NotNull
   public final Bes2FlashAdapter provideBui330FlashAdapter(@NotNull Bes2Bui330FlashAdapter.Provider factory) {
      Intrinsics.checkNotNullParameter(factory, "factory");
      return factory.get(Bes2Uds.BUI.INSTANCE);
   }

   @Provides
   @Named("BBP")
   @Singleton
   @NotNull
   public final Bes2FlashAdapter provideBbpOneFlashAdapter(@NotNull Bes2BbpFlashAdapter.Provider factory) {
      Intrinsics.checkNotNullParameter(factory, "factory");
      return factory.get(Bes2Uds.BBP1.INSTANCE);
   }

   @Provides
   @Named("BBP2")
   @Singleton
   @NotNull
   public final Bes2FlashAdapter provideBbpTwoFlashAdapter(@NotNull Bes2BbpTwoFlashAdapter.Provider factory) {
      Intrinsics.checkNotNullParameter(factory, "factory");
      return factory.get(Bes2Uds.BBP2.INSTANCE);
   }

   @Provides
   @Named("BDU")
   @Singleton
   @NotNull
   public final Bes2DriveUnitFlashAdapter provideBduFlashAdapter(@NotNull Bes2BduFlashAdapter.Provider factory) {
      Intrinsics.checkNotNullParameter(factory, "factory");
      return factory.get(Bes2Uds.BDU.INSTANCE);
   }

   @Provides
   @Named("BAS")
   @Singleton
   @NotNull
   public final Bes2FlashAdapter provideBasFlashAdapter(@NotNull Bes2BasFlashAdapter.Provider factory) {
      Intrinsics.checkNotNullParameter(factory, "factory");
      return factory.get(Bes2Uds.BAS.INSTANCE);
   }

   @Provides
   @Named("BBP1")
   @Singleton
   @NotNull
   public final Bes2BbpAdapterImpl provideBbp1AdapterImpl(@NotNull Bes2BbpAdapterImpl.Provider factory) {
      Intrinsics.checkNotNullParameter(factory, "factory");
      return factory.get(Bes2Uds.BBP1.INSTANCE);
   }

   @Provides
   @Named("BBP1")
   @Singleton
   @NotNull
   public final Bes2BbpAdapter provideBbp1Adapter(@Named("BBP1") @NotNull Bes2BbpAdapterImpl instance) {
      Intrinsics.checkNotNullParameter(instance, "instance");
      return instance;
   }

   @Provides
   @Named("BBP2")
   @Singleton
   @NotNull
   public final Bes2BbpAdapterImpl provideBbp2AdapterImpl(@NotNull Bes2BbpAdapterImpl.Provider factory) {
      Intrinsics.checkNotNullParameter(factory, "factory");
      return factory.get(Bes2Uds.BBP2.INSTANCE);
   }

   @Provides
   @Named("BBP2")
   @Singleton
   @NotNull
   public final Bes2BbpAdapter provideBbp2Adapter(@Named("BBP2") @NotNull Bes2BbpAdapterImpl instance) {
      Intrinsics.checkNotNullParameter(instance, "instance");
      return instance;
   }
}
