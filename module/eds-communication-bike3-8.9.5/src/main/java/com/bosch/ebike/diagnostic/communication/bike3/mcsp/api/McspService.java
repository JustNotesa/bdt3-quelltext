package com.bosch.ebike.diagnostic.communication.bike3.mcsp.api;

import com.bosch.ebike.diagnostic.common.service.IService;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0012\u0010\n\u001a\u00020\u000bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0012\u0010\u0010\u001a\u00020\u000bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\r\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "brcUsbVersion",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "getBrcUsbVersion",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "connected",
         "",
         "getConnected",
         "controlChannel",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspDataChannel;",
         "getControlChannel",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspDataChannel;",
         "lbtpChannel",
         "getLbtpChannel",
         "messageBusChannel",
         "getMessageBusChannel",
         "eds-communication-bike3"
   }
)
public interface McspService extends IService {
   @NotNull
   StateFlow<Boolean> getConnected();

   @NotNull
   StateFlow<Integer> getBrcUsbVersion();

   @NotNull
   McspDataChannel getControlChannel();

   @NotNull
   McspDataChannel getMessageBusChannel();

   @NotNull
   McspDataChannel getLbtpChannel();
}
