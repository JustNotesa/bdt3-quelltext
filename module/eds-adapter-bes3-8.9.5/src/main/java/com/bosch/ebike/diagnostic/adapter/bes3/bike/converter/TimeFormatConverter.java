package com.bosch.ebike.diagnostic.adapter.bes3.bike.converter;

import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.TimeFormat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/converter/TimeFormatConverter;",
         "",
         "()V",
         "fromMessageBus",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/TimeFormat;",
         "value",
         "Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumType$TimeFormatEnum;",
         "toMessageBus",
         "eds-adapter-bes3"
   }
)
public final class TimeFormatConverter {
   @NotNull
   public static final TimeFormatConverter INSTANCE = new TimeFormatConverter();

   private TimeFormatConverter() {
   }

   @Nullable
   public final TimeFormat fromMessageBus(@NotNull TimeFormatEnum value) {
      Intrinsics.checkNotNullParameter(value, "value");

      return switch (TimeFormatConverter.WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
         case 1 -> TimeFormat.HOUR12;
         case 2 -> TimeFormat.HOUR24;
         case 3 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public final TimeFormatEnum toMessageBus(@NotNull TimeFormat value) {
      Intrinsics.checkNotNullParameter(value, "value");

      return switch (TimeFormatConverter.WhenMappings.$EnumSwitchMapping$1[value.ordinal()]) {
         case 1 -> TimeFormatEnum.HOUR12;
         case 2 -> TimeFormatEnum.HOUR24;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;

      static {
         int[] timeFormatMapping = new int[com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum.values().length];
         timeFormatMapping[com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum.HOUR12.ordinal()] = 1;
         timeFormatMapping[com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum.HOUR24.ordinal()] = 2;
         timeFormatMapping[com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum.UNRECOGNIZED.ordinal()] = 3;
         $EnumSwitchMapping$0 = timeFormatMapping;
         int[] timeFormatReverseMapping = new int[com.bosch.ebike.diagnostic.service.bes3.bike.data.TimeFormat.values().length];
         timeFormatReverseMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.TimeFormat.HOUR12.ordinal()] = 1;
         timeFormatReverseMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.TimeFormat.HOUR24.ordinal()] = 2;
         $EnumSwitchMapping$1 = timeFormatReverseMapping;
      }
   }
}
