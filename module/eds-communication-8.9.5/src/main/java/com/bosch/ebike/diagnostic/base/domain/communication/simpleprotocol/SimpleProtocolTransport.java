package com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol;

import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H'\u00a8\u0006\u0005",
   d2 = {"Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/SimpleProtocolTransport;", "", "send", "", "byteArray", "eds-communication"}
)
public interface SimpleProtocolTransport {
   @ExperimentalStdlibApi
   @NotNull
   byte[] send(@NotNull byte[] byteArray);
}
