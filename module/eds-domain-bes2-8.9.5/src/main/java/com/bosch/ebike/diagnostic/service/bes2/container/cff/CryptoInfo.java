package com.bosch.ebike.diagnostic.service.bes2.container.cff;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CryptoInfo;",
         "",
         "keyId",
         "",
         "keyIv",
         "",
         "fblSignature",
         "(Ljava/lang/String;[B[B)V",
         "getFblSignature",
         "()[B",
         "getKeyId",
         "()Ljava/lang/String;",
         "getKeyIv",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "eds-domain-bes2"
   }
)
public final class CryptoInfo {
   @NotNull
   private final String keyId;
   @NotNull
   private final byte[] keyIv;
   @Nullable
   private final byte[] fblSignature;

   public CryptoInfo(@NotNull String keyId, @NotNull byte[] keyIv, @Nullable byte[] fblSignature) {
      super();
      Intrinsics.checkNotNullParameter(keyId, "keyId");
      Intrinsics.checkNotNullParameter(keyIv, "keyIv");
      this.keyId = keyId;
      this.keyIv = keyIv;
      this.fblSignature = fblSignature;
   }

   @NotNull
   public final String getKeyId() {
      return this.keyId;
   }

   @NotNull
   public final byte[] getKeyIv() {
      return this.keyIv;
   }

   @Nullable
   public final byte[] getFblSignature() {
      return this.fblSignature;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      }

      if (!(other instanceof CryptoInfo)) {
         return false;
      }

      if (!Intrinsics.areEqual(this.keyId, ((CryptoInfo)other).keyId)) {
         return false;
      }

      if (!Arrays.equals(this.keyIv, ((CryptoInfo)other).keyIv)) {
         return false;
      }

      if (this.fblSignature != null) {
         if (((CryptoInfo)other).fblSignature == null) {
            return false;
         }

         if (!Arrays.equals(this.fblSignature, ((CryptoInfo)other).fblSignature)) {
            return false;
         }
      } else if (((CryptoInfo)other).fblSignature != null) {
         return false;
      }

      return true;
   }

   @Override
   public int hashCode() {
      int result = this.keyId.hashCode();
      result = 31 * result + Arrays.hashCode(this.keyIv);
      return 31 * result + (this.fblSignature != null ? Arrays.hashCode(this.fblSignature) : 0);
   }

   @NotNull
   public final String component1() {
      return this.keyId;
   }

   @NotNull
   public final byte[] component2() {
      return this.keyIv;
   }

   @Nullable
   public final byte[] component3() {
      return this.fblSignature;
   }

   @NotNull
   public final CryptoInfo copy(@NotNull String keyId, @NotNull byte[] keyIv, @Nullable byte[] fblSignature) {
      Intrinsics.checkNotNullParameter(keyId, "keyId");
      Intrinsics.checkNotNullParameter(keyIv, "keyIv");
      return new CryptoInfo(keyId, keyIv, fblSignature);
   }

   public static CryptoInfo copy$default(CryptoInfo this$0, String keyId, byte[] keyIv, byte[] fblSignature, int mask, Object marker) {
      if ((mask & 1) != 0) {
         keyId = this$0.keyId;
      }

      if ((mask & 2) != 0) {
         keyIv = this$0.keyIv;
      }

      if ((mask & 4) != 0) {
         fblSignature = this$0.fblSignature;
      }

      return this$0.copy(keyId, keyIv, fblSignature);
   }

   @NotNull
   @Override
   public String toString() {
      return "CryptoInfo(keyId=" + this.keyId + ", keyIv=" + Arrays.toString(this.keyIv) + ", fblSignature=" + Arrays.toString(this.fblSignature) + ")";
   }
}
