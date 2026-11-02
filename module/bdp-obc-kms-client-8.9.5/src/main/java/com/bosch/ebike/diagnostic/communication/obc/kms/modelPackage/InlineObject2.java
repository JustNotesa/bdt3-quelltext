package com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage;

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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ8\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject2;",
         "",
         "signingRequest",
         "",
         "proofSignature",
         "existingCertificate",
         "forceRenew",
         "",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V",
         "getExistingCertificate",
         "()Ljava/lang/String;",
         "getForceRenew",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getProofSignature",
         "getSigningRequest",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject2;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-kms-client"
   }
)
public final class InlineObject2 {
   @NotNull
   private final String signingRequest;
   @NotNull
   private final String proofSignature;
   @NotNull
   private final String existingCertificate;
   @Nullable
   private final Boolean forceRenew;

   public InlineObject2(
      @Json(name = "signingRequest") @NotNull String signingRequest,
      @Json(name = "proofSignature") @NotNull String proofSignature,
      @Json(name = "existingCertificate") @NotNull String existingCertificate,
      @Json(name = "forceRenew") @Nullable Boolean forceRenew
   ) {
      super();
      Intrinsics.checkNotNullParameter(signingRequest, "signingRequest");
      Intrinsics.checkNotNullParameter(proofSignature, "proofSignature");
      Intrinsics.checkNotNullParameter(existingCertificate, "existingCertificate");
      this.signingRequest = signingRequest;
      this.proofSignature = proofSignature;
      this.existingCertificate = existingCertificate;
      this.forceRenew = forceRenew;
   }

   public InlineObject2(String signingRequest, String proofSignature, String existingCertificate, Boolean forceRenew, int mask, DefaultConstructorMarker marker) {
      this(signingRequest, proofSignature, existingCertificate, ((mask & 8) != 0 ? null : forceRenew));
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

   @Nullable
   public final Boolean getForceRenew() {
      return this.forceRenew;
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

   @Nullable
   public final Boolean component4() {
      return this.forceRenew;
   }

   @NotNull
   public final InlineObject2 copy(
      @Json(name = "signingRequest") @NotNull String signingRequest,
      @Json(name = "proofSignature") @NotNull String proofSignature,
      @Json(name = "existingCertificate") @NotNull String existingCertificate,
      @Json(name = "forceRenew") @Nullable Boolean forceRenew
   ) {
      Intrinsics.checkNotNullParameter(signingRequest, "signingRequest");
      Intrinsics.checkNotNullParameter(proofSignature, "proofSignature");
      Intrinsics.checkNotNullParameter(existingCertificate, "existingCertificate");
      return new InlineObject2(signingRequest, proofSignature, existingCertificate, forceRenew);
   }

   public static InlineObject2 copy$default(InlineObject2 self, String signingRequest, String proofSignature, String existingCertificate, Boolean forceRenew, int mask, Object marker) {
      if ((mask & 1) != 0) {
         signingRequest = self.signingRequest;
      }

      if ((mask & 2) != 0) {
         proofSignature = self.proofSignature;
      }

      if ((mask & 4) != 0) {
         existingCertificate = self.existingCertificate;
      }

      if ((mask & 8) != 0) {
         forceRenew = self.forceRenew;
      }

      return self.copy(signingRequest, proofSignature, existingCertificate, forceRenew);
   }

   @NotNull
   @Override
   public String toString() {
      return "InlineObject2(signingRequest="
         + this.signingRequest
         + ", proofSignature="
         + this.proofSignature
         + ", existingCertificate="
         + this.existingCertificate
         + ", forceRenew="
         + this.forceRenew
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.signingRequest.hashCode();
      result = result * 31 + this.proofSignature.hashCode();
      result = result * 31 + this.existingCertificate.hashCode();
      return result * 31 + (this.forceRenew == null ? 0 : this.forceRenew.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof InlineObject2 otherInlineObject2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.signingRequest, otherInlineObject2.signingRequest)) {
         return false;
      } else if (!Intrinsics.areEqual(this.proofSignature, otherInlineObject2.proofSignature)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.existingCertificate, otherInlineObject2.existingCertificate) ? false : Intrinsics.areEqual(this.forceRenew, otherInlineObject2.forceRenew);
      }
   }
}
