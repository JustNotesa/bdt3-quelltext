package com.bosch.ebike.diagnostic.communication.bct.bes3.response;

import com.bosch.ebike.diagnostic.communication.bct.bes3.query.BctCommand;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/response/BytesToBctResponseMapper;",
         "",
         "()V",
         "map",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/response/BctResponse;",
         "byteArray",
         "",
         "eds-communication-bct"
   }
)
@ExperimentalUnsignedTypes
public final class BytesToBctResponseMapper {
   @NotNull
   public static final BytesToBctResponseMapper INSTANCE = new BytesToBctResponseMapper();

   private BytesToBctResponseMapper() {
   }

   @NotNull
   public final BctResponse map(@NotNull byte[] byteArray) {
      Intrinsics.checkNotNullParameter(byteArray, "byteArray");
      BctResponse response;
      if (byteArray.length == 0) {
         response = new BctResponse(BctCommand.UNKNOWN.ordinal(), true, byteArray);
      } else {
         byte header = KotlinBruecke.UByte_constructor$impl(byteArray[0]);
         byte[] bytes = byteArray;
         byte fromIndex = 1;
         int toIndex = byteArray.length;
         response = new BctResponse(header, ArraysKt.copyOfRange(bytes, fromIndex, toIndex), null);
      }

      return response;
   }
}
