package com.bosch.ebike.diagnostic.service.bes3.bike;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.common.service.IService;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0012R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u001e\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BikeAdapter;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "bikeConnected",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "getBikeConnected",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "brcUsbVersion",
         "",
         "getBrcUsbVersion",
         "connectedMessageBusAdapters",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3ComponentAdapter;",
         "getConnectedMessageBusAdapters",
         "setMainUseCase",
         "",
         "useCase",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "eds-domain-bes3"
   }
)
public interface Bes3BikeAdapter extends IService {
   @NotNull
   StateFlow<Boolean> getBikeConnected();

   @NotNull
   StateFlow<List<Bes3ComponentAdapter>> getConnectedMessageBusAdapters();

   @NotNull
   StateFlow<Integer> getBrcUsbVersion();

   @Nullable
   Object setMainUseCase(@NotNull MainUseCase useCase, @NotNull Continuation<? super Unit> completion);
}
