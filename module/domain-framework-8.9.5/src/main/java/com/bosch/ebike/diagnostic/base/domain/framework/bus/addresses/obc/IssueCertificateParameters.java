package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u000bH\u00c6\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0007H\u00d6\u0001R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IssueCertificateParameters;",
         "",
         "publicKeyFromHsm",
         "",
         "targetRole",
         "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
         "serialNumberHsm",
         "",
         "calculateSignature",
         "Lkotlin/Function1;",
         "isTestCertificate",
         "",
         "([BLcom/bosch/ebike/diagnostic/common/common/data/RoleType;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V",
         "getCalculateSignature",
         "()Lkotlin/jvm/functions/Function1;",
         "()Z",
         "getPublicKeyFromHsm",
         "()[B",
         "getSerialNumberHsm",
         "()Ljava/lang/String;",
         "getTargetRole",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "domain-framework"
   }
)
public final class IssueCertificateParameters {
   @NotNull
   private final byte[] publicKeyFromHsm;
   @NotNull
   private final RoleType targetRole;
   @NotNull
   private final String serialNumberHsm;
   @NotNull
   private final Function1<byte[], byte[]> calculateSignature;
   private final boolean isTestCertificate;

   public IssueCertificateParameters(
      @NotNull byte[] publicKeyFromHsm,
      @NotNull RoleType targetRole,
      @NotNull String serialNumberHsm,
      @NotNull Function1<byte[], byte[]> calculateSignature,
      boolean isTestCertificate
   ) {
      super();
      Intrinsics.checkNotNullParameter(publicKeyFromHsm, "publicKeyFromHsm");
      Intrinsics.checkNotNullParameter(targetRole, "targetRole");
      Intrinsics.checkNotNullParameter(serialNumberHsm, "serialNumberHsm");
      Intrinsics.checkNotNullParameter(calculateSignature, "calculateSignature");
      this.publicKeyFromHsm = publicKeyFromHsm;
      this.targetRole = targetRole;
      this.serialNumberHsm = serialNumberHsm;
      this.calculateSignature = calculateSignature;
      this.isTestCertificate = isTestCertificate;
   }

   @NotNull
   public final byte[] getPublicKeyFromHsm() {
      return this.publicKeyFromHsm;
   }

   @NotNull
   public final RoleType getTargetRole() {
      return this.targetRole;
   }

   @NotNull
   public final String getSerialNumberHsm() {
      return this.serialNumberHsm;
   }

   @NotNull
   public final Function1<byte[], byte[]> getCalculateSignature() {
      return this.calculateSignature;
   }

   public final boolean isTestCertificate() {
      return this.isTestCertificate;
   }

   @NotNull
   public final byte[] component1() {
      return this.publicKeyFromHsm;
   }

   @NotNull
   public final RoleType component2() {
      return this.targetRole;
   }

   @NotNull
   public final String component3() {
      return this.serialNumberHsm;
   }

   @NotNull
   public final Function1<byte[], byte[]> component4() {
      return this.calculateSignature;
   }

   public final boolean component5() {
      return this.isTestCertificate;
   }

   @NotNull
   public final IssueCertificateParameters copy(
      @NotNull byte[] publicKeyFromHsm,
      @NotNull RoleType targetRole,
      @NotNull String serialNumberHsm,
      @NotNull Function1<byte[], byte[]> calculateSignature,
      boolean isTestCertificate
   ) {
      Intrinsics.checkNotNullParameter(publicKeyFromHsm, "publicKeyFromHsm");
      Intrinsics.checkNotNullParameter(targetRole, "targetRole");
      Intrinsics.checkNotNullParameter(serialNumberHsm, "serialNumberHsm");
      Intrinsics.checkNotNullParameter(calculateSignature, "calculateSignature");
      return new IssueCertificateParameters(publicKeyFromHsm, targetRole, serialNumberHsm, calculateSignature, isTestCertificate);
   }

   public static IssueCertificateParameters copy$default(
      IssueCertificateParameters var0, byte[] var1, RoleType var2, String var3, Function1 var4, boolean var5, int var6, Object var7
   ) {
      if ((var6 & 1) != 0) {
         var1 = var0.publicKeyFromHsm;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.targetRole;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.serialNumberHsm;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.calculateSignature;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.isTestCertificate;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      return "IssueCertificateParameters(publicKeyFromHsm="
         + Arrays.toString(this.publicKeyFromHsm)
         + ", targetRole="
         + this.targetRole
         + ", serialNumberHsm="
         + this.serialNumberHsm
         + ", calculateSignature="
         + this.calculateSignature
         + ", isTestCertificate="
         + this.isTestCertificate
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Arrays.hashCode(this.publicKeyFromHsm);
      result = result * 31 + this.targetRole.hashCode();
      result = result * 31 + this.serialNumberHsm.hashCode();
      result = result * 31 + this.calculateSignature.hashCode();
      int var10000 = result * 31;
      byte var10001 = (byte)(this.isTestCertificate ? 1 : 0);
      if (this.isTestCertificate) {
         var10001 = 1;
      }

      return var10000 + var10001;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IssueCertificateParameters var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.publicKeyFromHsm, var2.publicKeyFromHsm)) {
         return false;
      } else if (this.targetRole != var2.targetRole) {
         return false;
      } else if (!Intrinsics.areEqual(this.serialNumberHsm, var2.serialNumberHsm)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.calculateSignature, var2.calculateSignature) ? false : this.isTestCertificate == var2.isTestCertificate;
      }
   }
}
