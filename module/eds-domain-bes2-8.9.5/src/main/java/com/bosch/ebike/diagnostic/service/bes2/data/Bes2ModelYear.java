package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ModelYear;",
         "",
         "id",
         "",
         "(Ljava/lang/String;IB)V",
         "getId",
         "()B",
         "UNDEFINED",
         "BEFORE_MY17",
         "MY17",
         "MY18",
         "MY19",
         "MY20",
         "MY21",
         "MY22",
         "MY23",
         "MY24",
         "MY25",
         "MY26",
         "MY27",
         "MY28",
         "MY29",
         "MY30",
         "Companion",
         "eds-domain-bes2"
   }
)
public enum Bes2ModelYear {
   UNDEFINED((byte)0),
   BEFORE_MY17((byte)1),
   MY17((byte)2),
   MY18((byte)3),
   MY19((byte)4),
   MY20((byte)5),
   MY21((byte)6),
   MY22((byte)7),
   MY23((byte)8),
   MY24((byte)9),
   MY25((byte)10),
   MY26((byte)11),
   MY27((byte)12),
   MY28((byte)13),
   MY29((byte)14),
   MY30((byte)15);

   @NotNull
   public static final Bes2ModelYear.Companion Companion = new Bes2ModelYear.Companion(null);
   private final byte id;
   private static final Bes2ModelYear[] $VALUES = $values();

   Bes2ModelYear(byte id) {
      this.id = id;
   }

   public final byte getId() {
      return this.id;
   }

   private static final Bes2ModelYear[] $values() {
      return new Bes2ModelYear[]{UNDEFINED, BEFORE_MY17, MY17, MY18, MY19, MY20, MY21, MY22, MY23, MY24, MY25, MY26, MY27, MY28, MY29, MY30};
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ModelYear$Companion;",
            "",
            "()V",
            "fromId",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ModelYear;",
            "id",
            "",
            "eds-domain-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Bes2ModelYear fromId(byte id) {
         Bes2ModelYear[] enumValues = Bes2ModelYear.values();
         int index = 0;

         for (int valuesLength = enumValues.length; index < valuesLength; index++) {
            Bes2ModelYear value = enumValues[index];
            if (value.getId() == id) {
               return value;
            }
         }

         return Bes2ModelYear.UNDEFINED;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
