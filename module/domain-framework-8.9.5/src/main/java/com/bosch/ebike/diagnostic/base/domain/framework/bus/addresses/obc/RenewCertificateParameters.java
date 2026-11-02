package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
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
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0007H\u00c6\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0007H\u00d6\u0001R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/RenewCertificateParameters;",
         "",
         "publicKeyFromHsm",
         "",
         "existingCertificate",
         "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
         "serialNumberHsm",
         "",
         "calculateSignature",
         "Lkotlin/Function1;",
         "([BLcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V",
         "getCalculateSignature",
         "()Lkotlin/jvm/functions/Function1;",
         "getExistingCertificate",
         "()Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
         "getPublicKeyFromHsm",
         "()[B",
         "getSerialNumberHsm",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "domain-framework"
   }
)
public final class RenewCertificateParameters {
   @NotNull
   private final byte[] publicKeyFromHsm;
   @NotNull
   private final Bes3Certificate existingCertificate;
   @NotNull
   private final String serialNumberHsm;
   @NotNull
   private final Function1<byte[], byte[]> calculateSignature;

   public RenewCertificateParameters(
      @NotNull byte[] publicKeyFromHsm,
      @NotNull Bes3Certificate existingCertificate,
      @NotNull String serialNumberHsm,
      @NotNull Function1<byte[], byte[]> calculateSignature
   ) {
      super();
      Intrinsics.checkNotNullParameter(publicKeyFromHsm, "publicKeyFromHsm");
      Intrinsics.checkNotNullParameter(existingCertificate, "existingCertificate");
      Intrinsics.checkNotNullParameter(serialNumberHsm, "serialNumberHsm");
      Intrinsics.checkNotNullParameter(calculateSignature, "calculateSignature");
      this.publicKeyFromHsm = publicKeyFromHsm;
      this.existingCertificate = existingCertificate;
      this.serialNumberHsm = serialNumberHsm;
      this.calculateSignature = calculateSignature;
   }

   @NotNull
   public final byte[] getPublicKeyFromHsm() {
      return this.publicKeyFromHsm;
   }

   @NotNull
   public final Bes3Certificate getExistingCertificate() {
      return this.existingCertificate;
   }

   @NotNull
   public final String getSerialNumberHsm() {
      return this.serialNumberHsm;
   }

   @NotNull
   public final Function1<byte[], byte[]> getCalculateSignature() {
      return this.calculateSignature;
   }

   @NotNull
   public final byte[] component1() {
      return this.publicKeyFromHsm;
   }

   @NotNull
   public final Bes3Certificate component2() {
      return this.existingCertificate;
   }

   @NotNull
   public final String component3() {
      return this.serialNumberHsm;
   }

   @NotNull
   public final Function1<byte[], byte[]> component4() {
      return this.calculateSignature;
   }

   @NotNull
   public final RenewCertificateParameters copy(
      @NotNull byte[] publicKeyFromHsm,
      @NotNull Bes3Certificate existingCertificate,
      @NotNull String serialNumberHsm,
      @NotNull Function1<byte[], byte[]> calculateSignature
   ) {
      Intrinsics.checkNotNullParameter(publicKeyFromHsm, "publicKeyFromHsm");
      Intrinsics.checkNotNullParameter(existingCertificate, "existingCertificate");
      Intrinsics.checkNotNullParameter(serialNumberHsm, "serialNumberHsm");
      Intrinsics.checkNotNullParameter(calculateSignature, "calculateSignature");
      return new RenewCertificateParameters(publicKeyFromHsm, existingCertificate, serialNumberHsm, calculateSignature);
   }

   public static RenewCertificateParameters copy$default(
      RenewCertificateParameters this$0, byte[] publicKeyFromHsm, Bes3Certificate existingCertificate, String serialNumberHsm, Function1 calculateSignature, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         publicKeyFromHsm = this$0.publicKeyFromHsm;
      }

      if ((mask & 2) != 0) {
         existingCertificate = this$0.existingCertificate;
      }

      if ((mask & 4) != 0) {
         serialNumberHsm = this$0.serialNumberHsm;
      }

      if ((mask & 8) != 0) {
         calculateSignature = this$0.calculateSignature;
      }

      return this$0.copy(publicKeyFromHsm, existingCertificate, serialNumberHsm, calculateSignature);
   }

   @NotNull
   @Override
   public String toString() {
      return "RenewCertificateParameters(publicKeyFromHsm="
         + Arrays.toString(this.publicKeyFromHsm)
         + ", existingCertificate="
         + this.existingCertificate
         + ", serialNumberHsm="
         + this.serialNumberHsm
         + ", calculateSignature="
         + this.calculateSignature
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Arrays.hashCode(this.publicKeyFromHsm);
      result = result * 31 + this.existingCertificate.hashCode();
      result = result * 31 + this.serialNumberHsm.hashCode();
      return result * 31 + this.calculateSignature.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof RenewCertificateParameters otherRenewCertificateParameters)) {
         return false;
      } else if (!Intrinsics.areEqual(this.publicKeyFromHsm, otherRenewCertificateParameters.publicKeyFromHsm)) {
         return false;
      } else if (!Intrinsics.areEqual(this.existingCertificate, otherRenewCertificateParameters.existingCertificate)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.serialNumberHsm, otherRenewCertificateParameters.serialNumberHsm)
            ? false
            : Intrinsics.areEqual(this.calculateSignature, otherRenewCertificateParameters.calculateSignature);
      }
   }
}
