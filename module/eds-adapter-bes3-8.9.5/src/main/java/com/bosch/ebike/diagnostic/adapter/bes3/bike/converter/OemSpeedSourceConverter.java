package com.bosch.ebike.diagnostic.adapter.bes3.bike.converter;

import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.OemSpeedSourceConfiguration;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.SpeedSource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\b\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/converter/OemSpeedSourceConverter;",
         "",
         "()V",
         "fromMessageBus",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/OemSpeedSourceConfiguration;",
         "value",
         "Lcom/bosch/ebike/bes3/messagebus/OemSpeedSourceConfiguration;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/SpeedSource;",
         "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
         "eds-adapter-bes3"
   }
)
public final class OemSpeedSourceConverter {
   @NotNull
   public static final OemSpeedSourceConverter INSTANCE = new OemSpeedSourceConverter();

   private OemSpeedSourceConverter() {
   }

   @Nullable
   public final OemSpeedSourceConfiguration fromMessageBus(@NotNull com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration value) {
      Intrinsics.checkNotNullParameter(value, "value");
      OemSpeedSourceConfiguration var10000;
      SpeedSourceConfigurationEnum var10003 = value.getOemSpeedSource();
      Intrinsics.checkNotNullExpressionValue(var10003, "value.oemSpeedSource");
      SpeedSource var10002 = this.fromMessageBus(var10003);
      if (var10002 == null) {
         return null;
      }

      boolean var2 = value.getOemSecondSpeedSourceRequired();
      SpeedSourceConfigurationEnum var10005 = value.getOemSecondSpeedSource();
      Intrinsics.checkNotNullExpressionValue(var10005, "value.oemSecondSpeedSource");
      SpeedSource var10004 = this.fromMessageBus(var10005);
      if (var10004 == null) {
         return null;
      }

      var10000 = new OemSpeedSourceConfiguration(var10002, var2, var10004, value.getSpeedSourceConfigurableByIbd());
      return var10000;
   }

   @Nullable
   public final SpeedSource fromMessageBus(@NotNull SpeedSourceConfigurationEnum value) {
      Intrinsics.checkNotNullParameter(value, "value");

      return switch (OemSpeedSourceConverter.WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
         case 1 -> SpeedSource.SPEED_SOURCE_NOT_CONFIGURED;
         case 2 -> SpeedSource.RIM_MAGNET;
         case 3 -> SpeedSource.REED;
         case 4 -> SpeedSource.ABS_FRONT;
         case 5 -> SpeedSource.ABS_REAR;
         case 6 -> SpeedSource.CADENCE;
         case 7 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.values().length];
         var0[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED.ordinal()] = 1;
         var0[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.RIM_MAGNET.ordinal()] = 2;
         var0[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.REED.ordinal()] = 3;
         var0[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.ABS_FRONT.ordinal()] = 4;
         var0[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.ABS_REAR.ordinal()] = 5;
         var0[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.CADENCE.ordinal()] = 6;
         var0[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.UNRECOGNIZED.ordinal()] = 7;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
