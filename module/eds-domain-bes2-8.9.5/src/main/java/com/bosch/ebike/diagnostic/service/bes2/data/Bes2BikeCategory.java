package com.bosch.ebike.diagnostic.service.bes2.data;

import com.bosch.ebike.diagnostic.common.common.language.Translated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0010B\u0017\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory;",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/language/Translated;",
         "id",
         "",
         "typeDescriptor",
         "",
         "(Ljava/lang/String;IBLjava/lang/String;)V",
         "getId",
         "()B",
         "getTypeDescriptor",
         "()Ljava/lang/String;",
         "INVALID",
         "PEDELEC",
         "SPEED_BIKE",
         "SPORT",
         "Companion",
         "eds-domain-bes2"
   }
)
public enum Bes2BikeCategory implements Translated {
   INVALID((byte)0, ""),
   PEDELEC((byte)1, ""),
   SPEED_BIKE((byte)2, "Speed"),
   SPORT((byte)3, "Sport");

   @NotNull
   public static final Bes2BikeCategory.Companion Companion = new Bes2BikeCategory.Companion(null);
   private final byte id;
   @NotNull
   private final String typeDescriptor;
   private static final Bes2BikeCategory[] $VALUES = $values();

   Bes2BikeCategory(byte id, String typeDescriptor) {
      this.id = id;
      this.typeDescriptor = typeDescriptor;
   }

   public final byte getId() {
      return this.id;
   }

   @NotNull
   public final String getTypeDescriptor() {
      return this.typeDescriptor;
   }

   private static final Bes2BikeCategory[] $values() {
      return new Bes2BikeCategory[]{INVALID, PEDELEC, SPEED_BIKE, SPORT};
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory$Companion;",
            "",
            "()V",
            "fromId",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory;",
            "id",
            "",
            "eds-domain-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Bes2BikeCategory fromId(byte id) {
         Bes2BikeCategory[] enumValues = Bes2BikeCategory.values();
         int index = 0;

         for (int valuesLength = enumValues.length; index < valuesLength; index++) {
            Bes2BikeCategory value = enumValues[index];
            if (value.getId() == id) {
               return value;
            }
         }

         return Bes2BikeCategory.INVALID;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
