package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J)\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J)\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0007H&J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fH&\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/UsbIsoTpLayer;",
         "Lcom/bosch/ebike/diagnostic/common/common/Initializable;",
         "connectDevice",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/BuiDevice;",
         "pid",
         "",
         "disconnectDevice",
         "",
         "selectProtocol",
         "",
         "protocolId",
         "sendRequest",
         "",
         "toCanId",
         "fromCanId",
         "udsRequest",
         "(SS[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "sendRequestWithoutIsoTp",
         "setHidMessageInterval",
         "interval",
         "",
         "setHidMessageIntervalDefault",
         "writeNonSynchronizedRequest",
         "",
         "eds-adapter-bes2"
   }
)
public interface UsbIsoTpLayer extends Initializable {
   @NotNull
   BuiDevice connectDevice(short pid);

   void disconnectDevice();

   @Nullable
   Object sendRequest(short toCanId, short fromCanId, @NotNull byte[] udsRequest, @NotNull Continuation<byte[]> continuation);

   @Nullable
   Object sendRequestWithoutIsoTp(short toCanId, short fromCanId, @NotNull byte[] udsRequest, @NotNull Continuation<byte[]> continuation);

   boolean writeNonSynchronizedRequest(short toCanId, @NotNull byte[] udsRequest);

   int selectProtocol(int protocolId);

   void setHidMessageInterval(long interval);

   void setHidMessageIntervalDefault();
}
