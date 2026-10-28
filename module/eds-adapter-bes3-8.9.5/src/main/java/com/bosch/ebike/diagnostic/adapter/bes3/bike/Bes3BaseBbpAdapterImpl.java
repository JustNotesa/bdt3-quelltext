package com.bosch.ebike.diagnostic.adapter.bes3.bike;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.BatteryMessageBusWrapper;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BbpAdapter;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\r\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BaseBbpAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3SubAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BbpAdapter;",
         "messageBusWrapper",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/BatteryMessageBusWrapper;",
         "messageBusScheduler",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "singleThreadedDispatcher",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "dataPointCacheManagerFactory",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;",
         "brcAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/BatteryMessageBusWrapper;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;)V",
         "eds-adapter-bes3"
   }
)
public abstract class Bes3BaseBbpAdapterImpl extends Bes3SubAdapterImpl implements Bes3BbpAdapter {
   protected Bes3BaseBbpAdapterImpl(
      @NotNull BatteryMessageBusWrapper messageBusWrapper,
      @NotNull MessageBusSchedulerService messageBusScheduler,
      @Named("Dispatcher_SingleThreaded") @NotNull CoroutineDispatcher singleThreadedDispatcher,
      @NotNull DataPointCacheManager.Factory dataPointCacheManagerFactory,
      @NotNull Bes3BrcAdapterImpl brcAdapter
   ) {
      super(messageBusWrapper, messageBusScheduler, singleThreadedDispatcher, dataPointCacheManagerFactory, brcAdapter, null, 32, null);
      Intrinsics.checkNotNullParameter(messageBusWrapper, "messageBusWrapper");
      Intrinsics.checkNotNullParameter(messageBusScheduler, "messageBusScheduler");
      Intrinsics.checkNotNullParameter(singleThreadedDispatcher, "singleThreadedDispatcher");
      Intrinsics.checkNotNullParameter(dataPointCacheManagerFactory, "dataPointCacheManagerFactory");
      Intrinsics.checkNotNullParameter(brcAdapter, "brcAdapter");
   }
}
