package com.bosch.ebike.diagnostic.data;

import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/BikeTimeFormat;",
         "",
         "(Ljava/lang/String;I)V",
         "toMessageBus",
         "Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumType$TimeFormatEnum;",
         "HOUR12",
         "HOUR24",
         "UNRECOGNIZED",
         "Companion",
         "domain-bike"
   }
)
public enum BikeTimeFormat {
   HOUR12,
   HOUR24,
   UNRECOGNIZED;

   @NotNull
   public static final BikeTimeFormat.Companion Companion = new BikeTimeFormat.Companion(null);
   private static final BikeTimeFormat[] $VALUES = $values();

   @NotNull
   public final TimeFormatEnum toMessageBus() {
      return switch (BikeTimeFormat.WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
         case 1 -> TimeFormatEnum.HOUR12;
         case 2 -> TimeFormatEnum.HOUR24;
         case 3 -> TimeFormatEnum.UNRECOGNIZED;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private static final BikeTimeFormat[] $values() {
      return new BikeTimeFormat[]{HOUR12, HOUR24, UNRECOGNIZED};
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/data/BikeTimeFormat$Companion;",
            "",
            "()V",
            "ofMessageBus",
            "Lcom/bosch/ebike/diagnostic/data/BikeTimeFormat;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumType$TimeFormatEnum;",
            "domain-bike"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final BikeTimeFormat ofMessageBus(@NotNull TimeFormatEnum it) {
         Intrinsics.checkNotNullParameter(it, "it");

         return switch (WhenMappings.$EnumSwitchMapping$0[it.ordinal()]) {
            case 1 -> BikeTimeFormat.HOUR12;
            case 2 -> BikeTimeFormat.HOUR24;
            case 3 -> BikeTimeFormat.UNRECOGNIZED;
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
            int[] switchMapping = new int[com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum.values().length];
            switchMapping[com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum.HOUR12.ordinal()] = 1;
            switchMapping[com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum.HOUR24.ordinal()] = 2;
            switchMapping[com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum.UNRECOGNIZED.ordinal()] = 3;
            $EnumSwitchMapping$0 = switchMapping;
         }
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] switchMapping = new int[com.bosch.ebike.diagnostic.data.BikeTimeFormat.values().length];
         switchMapping[com.bosch.ebike.diagnostic.data.BikeTimeFormat.HOUR12.ordinal()] = 1;
         switchMapping[com.bosch.ebike.diagnostic.data.BikeTimeFormat.HOUR24.ordinal()] = 2;
         switchMapping[com.bosch.ebike.diagnostic.data.BikeTimeFormat.UNRECOGNIZED.ordinal()] = 3;
         $EnumSwitchMapping$0 = switchMapping;
      }
   }
}
