package com.bosch.ebike.diagnostic.adapter.bes3.bike.converter;

import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BduApplicationWithName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/converter/ApplicationConverter;",
         "",
         "()V",
         "fromMessageBus",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BduApplicationWithName;",
         "value",
         "Lcom/bosch/ebike/bes3/messagebus/IdentifierAvailableApplication;",
         "eds-adapter-bes3"
   }
)
public final class ApplicationConverter {
   @NotNull
   public static final ApplicationConverter INSTANCE = new ApplicationConverter();

   private ApplicationConverter() {
   }

   @NotNull
   public final BduApplicationWithName fromMessageBus(@NotNull IdentifierAvailableApplication value) {
      Intrinsics.checkNotNullParameter(value, "value");
      String name = value.getName();
      Intrinsics.checkNotNullExpressionValue(name, "value.name");
      String configIdValue = value.getConfigId().getValue();
      Intrinsics.checkNotNullExpressionValue(configIdValue, "value.configId.value");
      return new BduApplicationWithName(name, configIdValue, value.getConfigVersion());
   }
}
