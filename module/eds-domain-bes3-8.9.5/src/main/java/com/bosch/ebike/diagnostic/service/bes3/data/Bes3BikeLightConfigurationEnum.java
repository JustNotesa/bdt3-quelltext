package com.bosch.ebike.diagnostic.service.bes3.data;

import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;",
         "",
         "(Ljava/lang/String;I)V",
         "toMessageBus",
         "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationEnumType$BikeLightConfigurationEnum;",
         "LIGHT_ALWAYS_OFF",
         "LIGHT_ALWAYS_ON",
         "LIGHT_ON_AFTER_STARTUP",
         "LIGHT_OFF_AFTER_STARTUP",
         "USE_LIGHT_STATUS_AT_SHUTDOWN",
         "UNRECOGNIZED",
         "Companion",
         "eds-domain-bes3"
   }
)
public enum Bes3BikeLightConfigurationEnum {
   LIGHT_ALWAYS_OFF,
   LIGHT_ALWAYS_ON,
   LIGHT_ON_AFTER_STARTUP,
   LIGHT_OFF_AFTER_STARTUP,
   USE_LIGHT_STATUS_AT_SHUTDOWN,
   UNRECOGNIZED;

   @NotNull
   public static final Bes3BikeLightConfigurationEnum.Companion Companion = new Bes3BikeLightConfigurationEnum.Companion(null);
   private static final Bes3BikeLightConfigurationEnum[] $VALUES = $values();

   @NotNull
   public final BikeLightConfigurationEnum toMessageBus() {
      return switch (Bes3BikeLightConfigurationEnum.WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
         case 1 -> BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF;
         case 2 -> BikeLightConfigurationEnum.LIGHT_ALWAYS_ON;
         case 3 -> BikeLightConfigurationEnum.LIGHT_ON_AFTER_STARTUP;
         case 4 -> BikeLightConfigurationEnum.LIGHT_OFF_AFTER_STARTUP;
         case 5 -> BikeLightConfigurationEnum.USE_LIGHT_STATUS_AT_SHUTDOWN;
         case 6 -> BikeLightConfigurationEnum.UNRECOGNIZED;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private static final Bes3BikeLightConfigurationEnum[] $values() {
      return new Bes3BikeLightConfigurationEnum[]{
         LIGHT_ALWAYS_OFF, LIGHT_ALWAYS_ON, LIGHT_ON_AFTER_STARTUP, LIGHT_OFF_AFTER_STARTUP, USE_LIGHT_STATUS_AT_SHUTDOWN, UNRECOGNIZED
      };
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings (Enum-Ebene, $EnumSwitchMapping$0 = Ordinal dieses Enums)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[Bes3BikeLightConfigurationEnum.values().length];
         enumSwitchMapping[Bes3BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF.ordinal()] = 1;
         enumSwitchMapping[Bes3BikeLightConfigurationEnum.LIGHT_ALWAYS_ON.ordinal()] = 2;
         enumSwitchMapping[Bes3BikeLightConfigurationEnum.LIGHT_ON_AFTER_STARTUP.ordinal()] = 3;
         enumSwitchMapping[Bes3BikeLightConfigurationEnum.LIGHT_OFF_AFTER_STARTUP.ordinal()] = 4;
         enumSwitchMapping[Bes3BikeLightConfigurationEnum.USE_LIGHT_STATUS_AT_SHUTDOWN.ordinal()] = 5;
         enumSwitchMapping[Bes3BikeLightConfigurationEnum.UNRECOGNIZED.ordinal()] = 6;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum$Companion;",
            "",
            "()V",
            "ofMessageBus",
            "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationEnumType$BikeLightConfigurationEnum;",
            "eds-domain-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Bes3BikeLightConfigurationEnum ofMessageBus(@NotNull BikeLightConfigurationEnum it) {
         Intrinsics.checkNotNullParameter(it, "it");

         return switch (WhenMappings.$EnumSwitchMapping$0[it.ordinal()]) {
            case 1 -> Bes3BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF;
            case 2 -> Bes3BikeLightConfigurationEnum.LIGHT_ALWAYS_ON;
            case 3 -> Bes3BikeLightConfigurationEnum.LIGHT_ON_AFTER_STARTUP;
            case 4 -> Bes3BikeLightConfigurationEnum.LIGHT_OFF_AFTER_STARTUP;
            case 5 -> Bes3BikeLightConfigurationEnum.USE_LIGHT_STATUS_AT_SHUTDOWN;
            case 6 -> Bes3BikeLightConfigurationEnum.UNRECOGNIZED;
            default -> throw new NoWhenBranchMatchedException();
         };
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      // $FF: synthetic class
      // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
      public static final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] enumSwitchMapping = new int[com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum.values().length];
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF.ordinal()] = 1;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum.LIGHT_ALWAYS_ON.ordinal()] = 2;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum.LIGHT_ON_AFTER_STARTUP.ordinal()] = 3;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum.LIGHT_OFF_AFTER_STARTUP.ordinal()] = 4;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum.USE_LIGHT_STATUS_AT_SHUTDOWN.ordinal()] = 5;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum.UNRECOGNIZED.ordinal()] = 6;
            $EnumSwitchMapping$0 = enumSwitchMapping;
         }
      }
   }
}
