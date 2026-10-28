package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice;
import com.bosch.ebike.diagnostic.common.service.IService;
import java.util.Set;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u0006\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeAdapter;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "connectedBui",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/BuiDevice;",
         "getConnectedBui",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "connectedCanComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2UdsComponent;",
         "getConnectedCanComponents",
         "eds-domain-bes2"
   }
)
public interface Bes2BikeAdapter extends IService {
   @NotNull
   StateFlow<BuiDevice> getConnectedBui();

   @NotNull
   StateFlow<Set<Bes2UdsComponent>> getConnectedCanComponents();
}
