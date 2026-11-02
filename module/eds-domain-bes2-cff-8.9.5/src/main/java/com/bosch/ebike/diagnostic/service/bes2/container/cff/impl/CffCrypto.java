package com.bosch.ebike.diagnostic.service.bes2.container.cff.impl;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\u0016\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/CffCrypto;",
         "",
         "()V",
         "skey",
         "Ljavax/crypto/spec/SecretKeySpec;",
         "decryptBasVariantData",
         "",
         "encrypted",
         "keyIv",
         "decryptBinaryData",
         "decryptStandardAes",
         "eds-domain-bes2-cff"
   }
)
public final class CffCrypto {
   @NotNull
   public static final CffCrypto INSTANCE = new CffCrypto();
   @NotNull
   private static final SecretKeySpec skey;

   private CffCrypto() {
   }

   @NotNull
   public final byte[] decryptBasVariantData(@NotNull byte[] encrypted, @NotNull byte[] keyIv) {
      Intrinsics.checkNotNullParameter(encrypted, "encrypted");
      Intrinsics.checkNotNullParameter(keyIv, "keyIv");
      return this.decryptStandardAes(keyIv, encrypted);
   }

   @NotNull
   public final byte[] decryptBinaryData(@NotNull byte[] encrypted, @NotNull byte[] keyIv) {
      Intrinsics.checkNotNullParameter(encrypted, "encrypted");
      Intrinsics.checkNotNullParameter(keyIv, "keyIv");
      return this.decryptStandardAes(keyIv, encrypted);
   }

   private final byte[] decryptStandardAes(byte[] keyIv, byte[] encrypted) {
      // Kotlin: geprüfte Ausnahmen unverändert weiterwerfen
      try {
         Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
         cipher.init(2, skey, new IvParameterSpec(keyIv));
         byte[] decryptedBytes = cipher.doFinal(encrypted);
         Intrinsics.checkNotNullExpressionValue(decryptedBytes, "cipher.doFinal(encrypted)");
         return decryptedBytes;
      } catch (Throwable $t) {
         throw CffCrypto.<RuntimeException>sneakyThrow($t);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   static {
      byte[] keyBytes = new byte[]{87, 36, -61, -122, -16, -23, 53, -35, 115, 50, -60, 38, 126, 114, 28, -90};
      skey = new SecretKeySpec(keyBytes, "AES");
   }
}
