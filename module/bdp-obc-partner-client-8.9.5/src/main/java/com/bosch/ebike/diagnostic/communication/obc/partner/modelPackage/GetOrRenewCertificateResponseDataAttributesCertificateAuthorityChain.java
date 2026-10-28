package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/GetOrRenewCertificateResponseDataAttributesCertificateAuthorityChain;",
         "",
         "ownerId",
         "",
         "certificate",
         "(Ljava/lang/String;Ljava/lang/String;)V",
         "getCertificate",
         "()Ljava/lang/String;",
         "getOwnerId",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-partner-client"
   }
)
public final class GetOrRenewCertificateResponseDataAttributesCertificateAuthorityChain {
   @Nullable
   private final String ownerId;
   @Nullable
   private final String certificate;

   public GetOrRenewCertificateResponseDataAttributesCertificateAuthorityChain(
      @Json(name = "ownerId") @Nullable String ownerId, @Json(name = "certificate") @Nullable String certificate
   ) {
      this.ownerId = ownerId;
      this.certificate = certificate;
   }

   public GetOrRenewCertificateResponseDataAttributesCertificateAuthorityChain(String var1, String var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   @Nullable
   public final String getOwnerId() {
      return this.ownerId;
   }

   @Nullable
   public final String getCertificate() {
      return this.certificate;
   }

   @Nullable
   public final String component1() {
      return this.ownerId;
   }

   @Nullable
   public final String component2() {
      return this.certificate;
   }

   @NotNull
   public final GetOrRenewCertificateResponseDataAttributesCertificateAuthorityChain copy(
      @Json(name = "ownerId") @Nullable String ownerId, @Json(name = "certificate") @Nullable String certificate
   ) {
      return new GetOrRenewCertificateResponseDataAttributesCertificateAuthorityChain(ownerId, certificate);
   }

   public static GetOrRenewCertificateResponseDataAttributesCertificateAuthorityChain copy$default(
      GetOrRenewCertificateResponseDataAttributesCertificateAuthorityChain var0, String var1, String var2, int var3, Object var4
   ) {
      if ((var3 & 1) != 0) {
         var1 = var0.ownerId;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.certificate;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "GetOrRenewCertificateResponseDataAttributesCertificateAuthorityChain(ownerId=" + this.ownerId + ", certificate=" + this.certificate + ")";
   }

   @Override
   public int hashCode() {
      int result = this.ownerId == null ? 0 : this.ownerId.hashCode();
      return result * 31 + (this.certificate == null ? 0 : this.certificate.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof GetOrRenewCertificateResponseDataAttributesCertificateAuthorityChain var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.ownerId, var2.ownerId) ? false : Intrinsics.areEqual(this.certificate, var2.certificate);
      }
   }

   public GetOrRenewCertificateResponseDataAttributesCertificateAuthorityChain() {
      this(null, null, 3, null);
   }
}
