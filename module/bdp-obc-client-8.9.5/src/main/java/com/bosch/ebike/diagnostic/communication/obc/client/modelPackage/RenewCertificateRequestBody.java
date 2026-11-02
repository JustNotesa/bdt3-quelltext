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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/RenewCertificateRequestBody;",
         "",
         "signingRequest",
         "",
         "proofSignature",
         "existingCertificate",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getExistingCertificate",
         "()Ljava/lang/String;",
         "getProofSignature",
         "getSigningRequest",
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
         "bdp-obc-client"
   }
)
public final class RenewCertificateRequestBody {
   @NotNull
   private final String signingRequest;
   @NotNull
   private final String proofSignature;
   @NotNull
   private final String existingCertificate;

   public RenewCertificateRequestBody(
      @Json(name = "signingRequest") @NotNull String signingRequest,
      @Json(name = "proofSignature") @NotNull String proofSignature,
      @Json(name = "existingCertificate") @NotNull String existingCertificate
   ) {
      super();
      Intrinsics.checkNotNullParameter(signingRequest, "signingRequest");
      Intrinsics.checkNotNullParameter(proofSignature, "proofSignature");
      Intrinsics.checkNotNullParameter(existingCertificate, "existingCertificate");
      this.signingRequest = signingRequest;
      this.proofSignature = proofSignature;
      this.existingCertificate = existingCertificate;
   }

   @NotNull
   public final String getSigningRequest() {
      return this.signingRequest;
   }

   @NotNull
   public final String getProofSignature() {
      return this.proofSignature;
   }

   @NotNull
   public final String getExistingCertificate() {
      return this.existingCertificate;
   }

   @NotNull
   public final String component1() {
      return this.signingRequest;
   }

   @NotNull
   public final String component2() {
      return this.proofSignature;
   }

   @NotNull
   public final String component3() {
      return this.existingCertificate;
   }

   @NotNull
   public final RenewCertificateRequestBody copy(
      @Json(name = "signingRequest") @NotNull String signingRequest,
      @Json(name = "proofSignature") @NotNull String proofSignature,
      @Json(name = "existingCertificate") @NotNull String existingCertificate
   ) {
      Intrinsics.checkNotNullParameter(signingRequest, "signingRequest");
      Intrinsics.checkNotNullParameter(proofSignature, "proofSignature");
      Intrinsics.checkNotNullParameter(existingCertificate, "existingCertificate");
      return new RenewCertificateRequestBody(signingRequest, proofSignature, existingCertificate);
   }

   public static RenewCertificateRequestBody copy$default(
      RenewCertificateRequestBody self,
      String signingRequest,
      String proofSignature,
      String existingCertificate,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         signingRequest = self.signingRequest;
      }

      if ((mask & 2) != 0) {
         proofSignature = self.proofSignature;
      }

      if ((mask & 4) != 0) {
         existingCertificate = self.existingCertificate;
      }

      return self.copy(signingRequest, proofSignature, existingCertificate);
   }

   @NotNull
   @Override
   public String toString() {
      return "RenewCertificateRequestBody(signingRequest="
         + this.signingRequest
         + ", proofSignature="
         + this.proofSignature
         + ", existingCertificate="
         + this.existingCertificate
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.signingRequest.hashCode();
      result = result * 31 + this.proofSignature.hashCode();
      return result * 31 + this.existingCertificate.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof RenewCertificateRequestBody otherRenewCertificateRequestBody)) {
         return false;
      } else if (!Intrinsics.areEqual(this.signingRequest, otherRenewCertificateRequestBody.signingRequest)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.proofSignature, otherRenewCertificateRequestBody.proofSignature)
            ? false
            : Intrinsics.areEqual(this.existingCertificate, otherRenewCertificateRequestBody.existingCertificate);
      }
   }
}
