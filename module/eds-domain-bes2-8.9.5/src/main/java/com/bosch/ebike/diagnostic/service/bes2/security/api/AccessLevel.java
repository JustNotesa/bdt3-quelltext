package com.bosch.ebike.diagnostic.service.bes2.security.api;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/security/api/AccessLevel;",
         "",
         "seedRequestValue",
         "",
         "keyResponseValue",
         "(Ljava/lang/String;IBB)V",
         "getKeyResponseValue",
         "()B",
         "getSeedRequestValue",
         "LEVEL0",
         "LEVEL1",
         "LEVEL2",
         "eds-domain-bes2"
   }
)
public enum AccessLevel {
   LEVEL0((byte)1, (byte)2),
   LEVEL1((byte)17, (byte)18),
   LEVEL2((byte)33, (byte)34);

   private final byte seedRequestValue;
   private final byte keyResponseValue;
   private static final AccessLevel[] $VALUES = $values();

   AccessLevel(byte seedRequestValue, byte keyResponseValue) {
      this.seedRequestValue = seedRequestValue;
      this.keyResponseValue = keyResponseValue;
   }

   public final byte getSeedRequestValue() {
      return this.seedRequestValue;
   }

   public final byte getKeyResponseValue() {
      return this.keyResponseValue;
   }

   private static final AccessLevel[] $values() {
      return new AccessLevel[]{LEVEL0, LEVEL1, LEVEL2};
   }
}
