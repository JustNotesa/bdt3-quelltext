package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "",
         "id",
         "",
         "(Ljava/lang/String;IB)V",
         "getId",
         "()B",
         "UNDEFINED",
         "PRDL_COMFORT_LINE",
         "PRDL_PERFORMANCE_LINE",
         "PRDL_X_LINE",
         "PRDL_ACTIVE40_GEN3",
         "PRDL_ACTIVE50_GEN3",
         "PRDL_PERFORMANCE_GEN4_LINE",
         "PRDL_X_GEN4_LINE",
         "PRDL_PERFORMANCE_GEN3_LINE",
         "Companion",
         "eds-domain-bes2"
   }
)
public enum Bes2DuProductLine {
   UNDEFINED((byte)0),
   PRDL_COMFORT_LINE((byte)1),
   PRDL_PERFORMANCE_LINE((byte)2),
   PRDL_X_LINE((byte)3),
   PRDL_ACTIVE40_GEN3((byte)4),
   PRDL_ACTIVE50_GEN3((byte)5),
   PRDL_PERFORMANCE_GEN4_LINE((byte)6),
   PRDL_X_GEN4_LINE((byte)7),
   PRDL_PERFORMANCE_GEN3_LINE((byte)8);

   @NotNull
   public static final Bes2DuProductLine.Companion Companion = new Bes2DuProductLine.Companion(null);
   private final byte id;
   private static final Bes2DuProductLine[] $VALUES = $values();

   Bes2DuProductLine(byte id) {
      this.id = id;
   }

   public final byte getId() {
      return this.id;
   }

   private static final Bes2DuProductLine[] $values() {
      return new Bes2DuProductLine[]{
         UNDEFINED,
         PRDL_COMFORT_LINE,
         PRDL_PERFORMANCE_LINE,
         PRDL_X_LINE,
         PRDL_ACTIVE40_GEN3,
         PRDL_ACTIVE50_GEN3,
         PRDL_PERFORMANCE_GEN4_LINE,
         PRDL_X_GEN4_LINE,
         PRDL_PERFORMANCE_GEN3_LINE
      };
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine$Companion;",
            "",
            "()V",
            "fromId",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
            "id",
            "",
            "eds-domain-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Bes2DuProductLine fromId(byte id) {
         Bes2DuProductLine[] enumValues = Bes2DuProductLine.values();
         int index = 0;

         for (int valuesLength = enumValues.length; index < valuesLength; index++) {
            Bes2DuProductLine value = enumValues[index];
            if (value.getId() == id) {
               return value;
            }
         }

         return Bes2DuProductLine.UNDEFINED;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
