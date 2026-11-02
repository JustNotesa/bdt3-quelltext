package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UdsRequest;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0014\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003H&J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u000b\u001a\u00020\fH&J%\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\tH&\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapter;",
         "Lcom/bosch/ebike/diagnostic/common/common/Initializable;",
         "connectDevice",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/BuiDevice;",
         "pid",
         "",
         "disconnectDevice",
         "",
         "selectProtocol",
         "protocolId",
         "",
         "sendRequest",
         "",
         "udsRequest",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "sendRequestNoResponse",
         "setHidMessageInterval",
         "interval",
         "",
         "setHidMessageIntervalDefault",
         "eds-adapter-bes2"
   }
)
public interface Bes2UdsAdapter extends Initializable {
   @NotNull
   Either<ErrorResult, BuiDevice> connectDevice(short pid);

   @NotNull
   Either<ErrorResult, Unit> disconnectDevice();

   @Nullable
   Object sendRequest(@NotNull UdsRequest udsRequest, @NotNull Continuation<? super Either<ErrorResult, byte[]>> $completion);

   @NotNull
   Either<ErrorResult, Unit> sendRequestNoResponse(@NotNull UdsRequest udsRequest);

   @NotNull
   Either<ErrorResult, Unit> selectProtocol(int protocolId);

   void setHidMessageInterval(long interval);

   void setHidMessageIntervalDefault();
}
