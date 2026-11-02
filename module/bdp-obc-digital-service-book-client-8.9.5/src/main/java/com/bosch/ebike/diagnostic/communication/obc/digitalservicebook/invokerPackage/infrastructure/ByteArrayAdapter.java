package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure;

import com.squareup.moshi.FromJson;
import com.squareup.moshi.ToJson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/ByteArrayAdapter;",
         "",
         "()V",
         "fromJson",
         "",
         "data",
         "",
         "toJson",
         "bdp-obc-digital-service-book-client"
   }
)
public final class ByteArrayAdapter {
   @ToJson
   @NotNull
   public final String toJson(@NotNull byte[] data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return new String(data, Charsets.UTF_8);
   }

   @FromJson
   @NotNull
   public final byte[] fromJson(@NotNull String data) {
      Intrinsics.checkNotNullParameter(data, "data");
      String stringData = data;
      byte[] bytes = stringData.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
      return bytes;
   }
}
