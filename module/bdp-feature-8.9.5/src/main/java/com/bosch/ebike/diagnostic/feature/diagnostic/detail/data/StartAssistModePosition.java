package com.bosch.ebike.diagnostic.feature.diagnostic.detail.data;

import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/StartAssistModePosition;",
         "",
         "(Ljava/lang/String;I)V",
         "toMessageBus",
         "Lcom/bosch/ebike/bes3/messagebus/StartAssistModePositionEnumType$StartAssistModePositionEnum;",
         "NOT_CONFIGURED",
         "LAST_USED",
         "OFF",
         "UNKNOWN",
         "Companion",
         "bdp-feature"
   }
)
public enum StartAssistModePosition {
   NOT_CONFIGURED,
   LAST_USED,
   OFF,
   UNKNOWN;

   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.StartAssistModePosition.values().length];
         var0[com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.StartAssistModePosition.NOT_CONFIGURED.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.StartAssistModePosition.LAST_USED.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.StartAssistModePosition.OFF.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.StartAssistModePosition.UNKNOWN.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
      }
   }


   @NotNull
   public static final StartAssistModePosition.Companion Companion = new StartAssistModePosition.Companion(null);
   private static final StartAssistModePosition[] $VALUES = $values();

   @NotNull
   public final StartAssistModePositionEnum toMessageBus() {
      return switch (StartAssistModePosition.WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
         case 1 -> StartAssistModePositionEnum.START_ASSIST_MODE_NOT_CONFIGURED;
         case 2 -> StartAssistModePositionEnum.START_ASSIST_MODE_LAST_USED;
         case 3 -> StartAssistModePositionEnum.START_ASSIST_MODE_POSITION0;
         case 4 -> StartAssistModePositionEnum.UNRECOGNIZED;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private static final StartAssistModePosition[] $values() {
      return new StartAssistModePosition[]{NOT_CONFIGURED, LAST_USED, OFF, UNKNOWN};
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/StartAssistModePosition$Companion;",
            "",
            "()V",
            "fromMessageBus",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/StartAssistModePosition;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/StartAssistModePositionEnumType$StartAssistModePositionEnum;",
            "bdp-feature"
      }
   )
   public static final class Companion {
      // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
      public static final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] var0 = new int[com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum.values().length];
            var0[com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum.START_ASSIST_MODE_NOT_CONFIGURED.ordinal()] = 1;
            var0[com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum.START_ASSIST_MODE_LAST_USED.ordinal()] = 2;
            var0[com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum.START_ASSIST_MODE_POSITION0.ordinal()] = 3;
            $EnumSwitchMapping$0 = var0;
         }
      }

      private Companion() {
      }

      @NotNull
      public final StartAssistModePosition fromMessageBus(@NotNull StartAssistModePositionEnum it) {
         Intrinsics.checkNotNullParameter(it, "it");

         return switch (StartAssistModePosition.Companion.WhenMappings.$EnumSwitchMapping$0[it.ordinal()]) {
            case 1 -> StartAssistModePosition.NOT_CONFIGURED;
            case 2 -> StartAssistModePosition.LAST_USED;
            case 3 -> StartAssistModePosition.OFF;
            default -> StartAssistModePosition.UNKNOWN;
         };
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
