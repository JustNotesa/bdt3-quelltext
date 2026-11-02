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
      OemSpeedSourceConfiguration configuration;
      SpeedSourceConfigurationEnum oemSpeedSourceEnum = value.getOemSpeedSource();
      Intrinsics.checkNotNullExpressionValue(oemSpeedSourceEnum, "value.oemSpeedSource");
      SpeedSource oemSpeedSource = this.fromMessageBus(oemSpeedSourceEnum);
      if (oemSpeedSource == null) {
         return null;
      }

      boolean oemSecondSpeedSourceRequired = value.getOemSecondSpeedSourceRequired();
      SpeedSourceConfigurationEnum oemSecondSpeedSourceEnum = value.getOemSecondSpeedSource();
      Intrinsics.checkNotNullExpressionValue(oemSecondSpeedSourceEnum, "value.oemSecondSpeedSource");
      SpeedSource oemSecondSpeedSource = this.fromMessageBus(oemSecondSpeedSourceEnum);
      if (oemSecondSpeedSource == null) {
         return null;
      }

      configuration = new OemSpeedSourceConfiguration(oemSpeedSource, oemSecondSpeedSourceRequired, oemSecondSpeedSource, value.getSpeedSourceConfigurableByIbd());
      return configuration;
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
         int[] enumSwitchMapping = new int[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.values().length];
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED.ordinal()] = 1;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.RIM_MAGNET.ordinal()] = 2;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.REED.ordinal()] = 3;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.ABS_FRONT.ordinal()] = 4;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.ABS_REAR.ordinal()] = 5;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.CADENCE.ordinal()] = 6;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum.UNRECOGNIZED.ordinal()] = 7;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
