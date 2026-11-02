package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;",
         "",
         "id",
         "",
         "(Ljava/lang/String;IB)V",
         "getId",
         "()B",
         "INVALID",
         "_6V",
         "_12V",
         "Companion",
         "eds-domain-bes2"
   }
)
public enum Bes2BduLightOutput {
   INVALID((byte)0),
   _6V((byte)1),
   _12V((byte)2);

   @NotNull
   public static final Bes2BduLightOutput.Companion Companion = new Bes2BduLightOutput.Companion(null);
   private final byte id;
   private static final Bes2BduLightOutput[] $VALUES = $values();

   Bes2BduLightOutput(byte id) {
      this.id = id;
   }

   public final byte getId() {
      return this.id;
   }

   private static final Bes2BduLightOutput[] $values() {
      return new Bes2BduLightOutput[]{INVALID, _6V, _12V};
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput$Companion;",
            "",
            "()V",
            "fromId",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;",
            "id",
            "",
            "eds-domain-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Bes2BduLightOutput fromId(byte id) {
         Bes2BduLightOutput[] enumValues = Bes2BduLightOutput.values();
         int index = 0;

         for (int valuesLength = enumValues.length; index < valuesLength; index++) {
            Bes2BduLightOutput value = enumValues[index];
            if (value.getId() == id) {
               return value;
            }
         }

         return Bes2BduLightOutput.INVALID;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
