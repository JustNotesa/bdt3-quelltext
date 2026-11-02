package com.bosch.ebike.diagnostic.service.bes3.data;

import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.SpeedSource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/SpeedSourceLegacyConverter;",
         "",
         "()V",
         "toMessageBus",
         "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
         "value",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/SpeedSource;",
         "eds-domain-bes3"
   }
)
public final class SpeedSourceLegacyConverter {
   @NotNull
   public static final SpeedSourceLegacyConverter INSTANCE = new SpeedSourceLegacyConverter();

   private SpeedSourceLegacyConverter() {
   }

   @NotNull
   public final SpeedSourceConfigurationEnum toMessageBus(@NotNull SpeedSource value) {
      Intrinsics.checkNotNullParameter(value, "value");

      return switch (SpeedSourceLegacyConverter.WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
         case 1 -> SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED;
         case 2 -> SpeedSourceConfigurationEnum.RIM_MAGNET;
         case 3 -> SpeedSourceConfigurationEnum.REED;
         case 4 -> SpeedSourceConfigurationEnum.ABS_FRONT;
         case 5 -> SpeedSourceConfigurationEnum.ABS_REAR;
         case 6 -> SpeedSourceConfigurationEnum.CADENCE;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[com.bosch.ebike.diagnostic.service.bes3.bike.data.SpeedSource.values().length];
         enumSwitchMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.SpeedSource.SPEED_SOURCE_NOT_CONFIGURED.ordinal()] = 1;
         enumSwitchMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.SpeedSource.RIM_MAGNET.ordinal()] = 2;
         enumSwitchMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.SpeedSource.REED.ordinal()] = 3;
         enumSwitchMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.SpeedSource.ABS_FRONT.ordinal()] = 4;
         enumSwitchMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.SpeedSource.ABS_REAR.ordinal()] = 5;
         enumSwitchMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.SpeedSource.CADENCE.ordinal()] = 6;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
