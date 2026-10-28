package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure;

import com.squareup.moshi.FromJson;
import com.squareup.moshi.ToJson;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0007\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/UUIDAdapter;",
         "",
         "()V",
         "fromJson",
         "Ljava/util/UUID;",
         "s",
         "",
         "toJson",
         "uuid",
         "bdp-obc-digital-service-book-client"
   }
)
public final class UUIDAdapter {
   @ToJson
   @NotNull
   public final String toJson(@NotNull UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      String var10000 = uuid.toString();
      Intrinsics.checkNotNullExpressionValue(var10000, "uuid.toString()");
      return var10000;
   }

   @FromJson
   @NotNull
   public final UUID fromJson(@NotNull String s) {
      Intrinsics.checkNotNullParameter(s, "s");
      UUID var10000 = UUID.fromString(s);
      Intrinsics.checkNotNullExpressionValue(var10000, "fromString(s)");
      return var10000;
   }
}
