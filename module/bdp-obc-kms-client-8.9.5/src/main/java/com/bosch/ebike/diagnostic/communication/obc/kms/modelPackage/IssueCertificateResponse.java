package com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0003J3\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/IssueCertificateResponse;",
         "",
         "ownerId",
         "",
         "certificate",
         "certificateAuthorityChain",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/IssueCertificateResponseCertificateAuthorityChain;",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V",
         "getCertificate",
         "()Ljava/lang/String;",
         "getCertificateAuthorityChain",
         "()Ljava/util/List;",
         "getOwnerId",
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
         "bdp-obc-kms-client"
   }
)
public final class IssueCertificateResponse {
   @Nullable
   private final String ownerId;
   @Nullable
   private final String certificate;
   @Nullable
   private final List<IssueCertificateResponseCertificateAuthorityChain> certificateAuthorityChain;

   public IssueCertificateResponse(
      @Json(name = "ownerId") @Nullable String ownerId,
      @Json(name = "certificate") @Nullable String certificate,
      @Json(name = "certificateAuthorityChain") @Nullable List<IssueCertificateResponseCertificateAuthorityChain> certificateAuthorityChain
   ) {
      this.ownerId = ownerId;
      this.certificate = certificate;
      this.certificateAuthorityChain = certificateAuthorityChain;
   }

   public IssueCertificateResponse(String ownerId, String certificate, List certificateAuthorityChain, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : ownerId), ((mask & 2) != 0 ? null : certificate), ((mask & 4) != 0 ? null : certificateAuthorityChain));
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
   public final List<IssueCertificateResponseCertificateAuthorityChain> getCertificateAuthorityChain() {
      return this.certificateAuthorityChain;
   }

   @Nullable
   public final String component1() {
      return this.ownerId;
   }

   @Nullable
   public final String component2() {
      return this.certificate;
   }

   @Nullable
   public final List<IssueCertificateResponseCertificateAuthorityChain> component3() {
      return this.certificateAuthorityChain;
   }

   @NotNull
   public final IssueCertificateResponse copy(
      @Json(name = "ownerId") @Nullable String ownerId,
      @Json(name = "certificate") @Nullable String certificate,
      @Json(name = "certificateAuthorityChain") @Nullable List<IssueCertificateResponseCertificateAuthorityChain> certificateAuthorityChain
   ) {
      return new IssueCertificateResponse(ownerId, certificate, certificateAuthorityChain);
   }

   public static IssueCertificateResponse copy$default(IssueCertificateResponse self, String ownerId, String certificate, List certificateAuthorityChain, int mask, Object marker) {
      if ((mask & 1) != 0) {
         ownerId = self.ownerId;
      }

      if ((mask & 2) != 0) {
         certificate = self.certificate;
      }

      if ((mask & 4) != 0) {
         certificateAuthorityChain = self.certificateAuthorityChain;
      }

      return self.copy(ownerId, certificate, certificateAuthorityChain);
   }

   @NotNull
   @Override
   public String toString() {
      return "IssueCertificateResponse(ownerId="
         + this.ownerId
         + ", certificate="
         + this.certificate
         + ", certificateAuthorityChain="
         + this.certificateAuthorityChain
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.ownerId == null ? 0 : this.ownerId.hashCode();
      result = result * 31 + (this.certificate == null ? 0 : this.certificate.hashCode());
      return result * 31 + (this.certificateAuthorityChain == null ? 0 : this.certificateAuthorityChain.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IssueCertificateResponse otherIssueCertificateResponse)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ownerId, otherIssueCertificateResponse.ownerId)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.certificate, otherIssueCertificateResponse.certificate)
            ? false
            : Intrinsics.areEqual(this.certificateAuthorityChain, otherIssueCertificateResponse.certificateAuthorityChain);
      }
   }

   public IssueCertificateResponse() {
      this(null, null, null, 7, null);
   }
}
