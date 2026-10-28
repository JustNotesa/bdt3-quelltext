package com.bosch.ebike.diagnostic.adapter.bes3.bike;

import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BasAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3Bbp1Adapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3Bbp2Adapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3Bbp3Adapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BcmAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BduAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BhuAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BikeAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BrcAdapter;
import com.google.inject.AbstractModule;
import com.google.inject.assistedinject.FactoryModuleBuilder;
import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014\u00a8\u0006\u0005",
   d2 = {"Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3AdapterModule;", "Lcom/google/inject/AbstractModule;", "()V", "configure", "", "eds-adapter-bes3"}
)
public final class Bes3AdapterModule extends AbstractModule {
   @Override
   protected void configure() {
      super.configure();
      this.bind(Bes3BikeAdapter.class).to(Bes3BikeAdapterImpl.class);
      this.bind(Bes3BrcAdapter.class).to(Bes3BrcAdapterImpl.class);
      this.bind(Bes3BduAdapter.class).to(Bes3BduAdapterImpl.class);
      this.bind(Bes3Bbp1Adapter.class).to(Bes3Bbp1AdapterImpl.class);
      this.bind(Bes3Bbp2Adapter.class).to(Bes3Bbp2AdapterImpl.class);
      this.bind(Bes3Bbp3Adapter.class).to(Bes3Bbp3AdapterImpl.class);
      this.bind(Bes3BhuAdapter.class).to(Bes3BhuAdapterImpl.class);
      this.bind(Bes3BasAdapter.class).to(Bes3BasAdapterImpl.class);
      this.bind(Bes3BcmAdapter.class).to(Bes3BcmAdapterImpl.class);
      this.install(
         new FactoryModuleBuilder().implement(DataPointCacheManager.class, DataPointCacheManagerImpl.class).build(DataPointCacheManager.Factory.class)
      );
   }
}
