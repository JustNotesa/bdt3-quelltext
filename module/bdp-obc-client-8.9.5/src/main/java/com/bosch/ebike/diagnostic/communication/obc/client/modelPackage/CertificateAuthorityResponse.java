package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CertificateAuthorityResponse;",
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
         "bdp-obc-client"
   }
)
public final class CertificateAuthorityResponse {
   @NotNull
   private final String ownerId;
   @NotNull
   private final String certificate;

   public CertificateAuthorityResponse(@Json(name = "ownerId") @NotNull String ownerId, @Json(name = "certificate") @NotNull String certificate) {
      super();
      Intrinsics.checkNotNullParameter(ownerId, "ownerId");
      Intrinsics.checkNotNullParameter(certificate, "certificate");
      this.ownerId = ownerId;
      this.certificate = certificate;
   }

   @NotNull
   public final String getOwnerId() {
      return this.ownerId;
   }

   @NotNull
   public final String getCertificate() {
      return this.certificate;
   }

   @NotNull
   public final String component1() {
      return this.ownerId;
   }

   @NotNull
   public final String component2() {
      return this.certificate;
   }

   @NotNull
   public final CertificateAuthorityResponse copy(@Json(name = "ownerId") @NotNull String ownerId, @Json(name = "certificate") @NotNull String certificate) {
      Intrinsics.checkNotNullParameter(ownerId, "ownerId");
      Intrinsics.checkNotNullParameter(certificate, "certificate");
      return new CertificateAuthorityResponse(ownerId, certificate);
   }

   public static CertificateAuthorityResponse copy$default(CertificateAuthorityResponse self, String ownerId, String certificate, int mask, Object marker) {
      if ((mask & 1) != 0) {
         ownerId = self.ownerId;
      }

      if ((mask & 2) != 0) {
         certificate = self.certificate;
      }

      return self.copy(ownerId, certificate);
   }

   @NotNull
   @Override
   public String toString() {
      return "CertificateAuthorityResponse(ownerId=" + this.ownerId + ", certificate=" + this.certificate + ")";
   }

   @Override
   public int hashCode() {
      int result = this.ownerId.hashCode();
      return result * 31 + this.certificate.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CertificateAuthorityResponse otherCertificateAuthorityResponse)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.ownerId, otherCertificateAuthorityResponse.ownerId) ? false : Intrinsics.areEqual(this.certificate, otherCertificateAuthorityResponse.certificate);
      }
   }
}
