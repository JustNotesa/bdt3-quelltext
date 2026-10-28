package com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0082\u0004\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0001H\u0002\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0005H\u0002\u00a8\u0006\u0007",
   d2 = {"shl", "", "bitCount", "", "toBoolean", "", "toByte", "eds-adapter-bes2"}
)
public final class Bes2DeSerializerKt {
   // Kotlin-Dateifassade hat im Original keinen Konstruktor; privat, damit keiner öffentlich sichtbar wird
   private Bes2DeSerializerKt() {
   }

   private static final byte toByte(boolean $this$toByte) {
      return (byte)($this$toByte ? 1 : 0);
   }

   private static final boolean toBoolean(byte $this$toBoolean) {
      return $this$toBoolean != 0;
   }

   private static final byte shl(byte $this$shl, int bitCount) {
      return (byte)($this$shl << bitCount);
   }

   public static final byte access$toByte(boolean $receiver) {
      return toByte($receiver);
   }

   public static final byte access$shl(byte $receiver, int bitCount) {
      return shl($receiver, bitCount);
   }

   public static final boolean access$toBoolean(byte $receiver) {
      return toBoolean($receiver);
   }
}
