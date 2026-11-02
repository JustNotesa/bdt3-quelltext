package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0010\b\u0086\u0001\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage;",
         "",
         "id",
         "",
         "(Ljava/lang/String;IB)V",
         "getId",
         "()B",
         "GERMAN",
         "ENGLISH",
         "FRENCH",
         "ITALIAN",
         "SPANISH",
         "JAPANESE",
         "DUTCH",
         "INDEPENDENT",
         "DANISH",
         "SWEDISH",
         "PORTUGUESE",
         "Companion",
         "eds-domain-bes2"
   }
)
public enum Bes2BuiLanguage {
   GERMAN((byte)0),
   ENGLISH((byte)1),
   FRENCH((byte)2),
   ITALIAN((byte)3),
   SPANISH((byte)4),
   JAPANESE((byte)5),
   DUTCH((byte)6),
   INDEPENDENT((byte)7),
   DANISH((byte)8),
   SWEDISH((byte)9),
   PORTUGUESE((byte)10);

   @NotNull
   public static final Bes2BuiLanguage.Companion Companion = new Bes2BuiLanguage.Companion(null);
   private final byte id;
   private static final Bes2BuiLanguage[] $VALUES = $values();

   Bes2BuiLanguage(byte id) {
      this.id = id;
   }

   public final byte getId() {
      return this.id;
   }

   private static final Bes2BuiLanguage[] $values() {
      return new Bes2BuiLanguage[]{GERMAN, ENGLISH, FRENCH, ITALIAN, SPANISH, JAPANESE, DUTCH, INDEPENDENT, DANISH, SWEDISH, PORTUGUESE};
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage$Companion;",
            "",
            "()V",
            "fromId",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage;",
            "id",
            "",
            "eds-domain-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Bes2BuiLanguage fromId(byte id) {
         Bes2BuiLanguage[] enumValues = Bes2BuiLanguage.values();
         int index = 0;

         for (int valuesLength = enumValues.length; index < valuesLength; index++) {
            Bes2BuiLanguage value = enumValues[index];
            if (value.getId() == id) {
               return value;
            }
         }

         return Bes2BuiLanguage.INDEPENDENT;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
