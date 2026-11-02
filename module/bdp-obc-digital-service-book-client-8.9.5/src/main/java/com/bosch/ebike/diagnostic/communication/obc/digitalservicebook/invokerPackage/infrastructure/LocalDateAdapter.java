package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure;

import com.squareup.moshi.FromJson;
import com.squareup.moshi.ToJson;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/LocalDateAdapter;",
         "",
         "()V",
         "fromJson",
         "Ljava/time/LocalDate;",
         "value",
         "",
         "toJson",
         "bdp-obc-digital-service-book-client"
   }
)
public final class LocalDateAdapter {
   @ToJson
   @NotNull
   public final String toJson(@NotNull LocalDate value) {
      Intrinsics.checkNotNullParameter(value, "value");
      String formattedDate = DateTimeFormatter.ISO_LOCAL_DATE.format(value);
      Intrinsics.checkNotNullExpressionValue(formattedDate, "ISO_LOCAL_DATE.format(value)");
      return formattedDate;
   }

   @FromJson
   @NotNull
   public final LocalDate fromJson(@NotNull String value) {
      Intrinsics.checkNotNullParameter(value, "value");
      LocalDate parsedDate = LocalDate.parse(value, DateTimeFormatter.ISO_LOCAL_DATE);
      Intrinsics.checkNotNullExpressionValue(parsedDate, "parse(value, DateTimeFormatter.ISO_LOCAL_DATE)");
      return parsedDate;
   }
}
