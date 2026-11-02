package com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2Uds;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\u0004\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/UdsCallResultTrimmer;",
         "",
         "()V",
         "trimAnswer",
         "",
         "dp",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ICallable;",
         "data",
         "eds-adapter-bes2"
   }
)
public final class UdsCallResultTrimmer {
   @NotNull
   public static final UdsCallResultTrimmer INSTANCE = new UdsCallResultTrimmer();

   private UdsCallResultTrimmer() {
   }

   @NotNull
   public final byte[] trimAnswer(@NotNull Bes2UdsDataPoint.ICallable<?, ?> dp, @NotNull byte[] data) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(data, "data");
      byte[] trimmedAnswer;
      if (Intrinsics.areEqual(dp, Bes2Uds.BUI.INSTANCE.getCanInterfaceControl())) {
         byte[] lastByteOnly = new byte[]{data[data.length - 1]};
         trimmedAnswer = lastByteOnly;
      } else {
         byte[] responseData = data;
         int responseHeaderSize = dp.getResponseHeaderSize();
         int dataLength = data.length;
         trimmedAnswer = ArraysKt.copyOfRange((byte[])responseData, responseHeaderSize, dataLength);
      }

      return trimmedAnswer;
   }
}
