package com.bosch.ebike.diagnostic.adapter.lbtp;

import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpStateMachine;
import com.bosch.ebike.diagnostic.domain.common.resource.api.LbtpAdapter;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/lbtp/LbtpAdapterServiceInitializer;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "stateMachine",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine;",
         "adapter",
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/LbtpAdapter;",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine;Lcom/bosch/ebike/diagnostic/domain/common/resource/api/LbtpAdapter;)V",
         "eds-adapter-lbtp"
   }
)
public final class LbtpAdapterServiceInitializer extends ServicesInitializer {
   @Inject
   private LbtpAdapterServiceInitializer(LbtpStateMachine stateMachine, LbtpAdapter adapter) {
      IService[] var3 = new IService[]{stateMachine, adapter};
      super(CollectionsKt.listOf(var3));
   }
}
