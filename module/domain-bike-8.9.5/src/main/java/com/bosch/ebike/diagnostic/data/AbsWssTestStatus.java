package com.bosch.ebike.diagnostic.data;

import com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;",
         "",
         "bes2Repr",
         "",
         "(Ljava/lang/String;IB)V",
         "getBes2Repr",
         "()B",
         "PENDING",
         "INCOMPLETE",
         "PASSED",
         "FAILED",
         "UNRECOGNIZED",
         "Companion",
         "domain-bike"
   }
)
public enum AbsWssTestStatus {
   PENDING((byte)0),
   INCOMPLETE((byte)1),
   PASSED((byte)3),
   FAILED((byte)4),
   UNRECOGNIZED((byte)5);

   @NotNull
   public static final AbsWssTestStatus.Companion Companion = new AbsWssTestStatus.Companion(null);
   private final byte bes2Repr;
   private static final AbsWssTestStatus[] $VALUES = $values();

   AbsWssTestStatus(byte bes2Repr) {
      this.bes2Repr = bes2Repr;
   }

   public final byte getBes2Repr() {
      return this.bes2Repr;
   }

   private static final AbsWssTestStatus[] $values() {
      return new AbsWssTestStatus[]{PENDING, INCOMPLETE, PASSED, FAILED, UNRECOGNIZED};
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus$Companion;",
            "",
            "()V",
            "fromBes2Repr",
            "Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;",
            "id",
            "",
            "fromBes3Repr",
            "value",
            "Lcom/bosch/ebike/bes3/messagebus/TestResultEnumType$TestResultEnum;",
            "domain-bike"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final AbsWssTestStatus fromBes2Repr(byte id) {
         AbsWssTestStatus[] statusValues = AbsWssTestStatus.values();
         int index = 0;

         for (int length = statusValues.length; index < length; index++) {
            AbsWssTestStatus value = statusValues[index];
            if (value.getBes2Repr() == id) {
               return value;
            }
         }

         return AbsWssTestStatus.UNRECOGNIZED;
      }

      @NotNull
      public final AbsWssTestStatus fromBes3Repr(@NotNull TestResultEnum value) {
         Intrinsics.checkNotNullParameter(value, "value");

         return switch (WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
            case 1 -> AbsWssTestStatus.FAILED;
            case 2 -> AbsWssTestStatus.PASSED;
            case 3 -> AbsWssTestStatus.PENDING;
            case 4 -> AbsWssTestStatus.INCOMPLETE;
            case 5 -> AbsWssTestStatus.UNRECOGNIZED;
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
            int[] switchMapping = new int[com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum.values().length];
            switchMapping[com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum.FAILED.ordinal()] = 1;
            switchMapping[com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum.PASSED.ordinal()] = 2;
            switchMapping[com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum.PENDING.ordinal()] = 3;
            switchMapping[com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum.INCOMPLETE.ordinal()] = 4;
            switchMapping[com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum.UNRECOGNIZED.ordinal()] = 5;
            $EnumSwitchMapping$0 = switchMapping;
         }
      }
   }
}
