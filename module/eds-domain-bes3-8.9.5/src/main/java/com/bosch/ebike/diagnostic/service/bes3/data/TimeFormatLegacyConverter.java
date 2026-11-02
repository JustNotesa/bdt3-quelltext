package com.bosch.ebike.diagnostic.service.bes3.data;

import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.TimeFormat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/TimeFormatLegacyConverter;",
         "",
         "()V",
         "toMessageBus",
         "Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumType$TimeFormatEnum;",
         "value",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/TimeFormat;",
         "eds-domain-bes3"
   }
)
public final class TimeFormatLegacyConverter {
   @NotNull
   public static final TimeFormatLegacyConverter INSTANCE = new TimeFormatLegacyConverter();

   private TimeFormatLegacyConverter() {
   }

   @Nullable
   public final TimeFormatEnum toMessageBus(@Nullable TimeFormat value) {
      return switch (value == null ? -1 : TimeFormatLegacyConverter.WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
         case -1 -> null;
         default -> throw new NoWhenBranchMatchedException();
         case 1 -> TimeFormatEnum.HOUR24;
         case 2 -> TimeFormatEnum.HOUR12;
      };
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[com.bosch.ebike.diagnostic.service.bes3.bike.data.TimeFormat.values().length];
         enumSwitchMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.TimeFormat.HOUR24.ordinal()] = 1;
         enumSwitchMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.TimeFormat.HOUR12.ordinal()] = 2;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
