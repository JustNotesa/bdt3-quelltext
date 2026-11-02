package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPatchRequestBodyDataAttributesOemHsmProof;",
         "",
         "signature",
         "",
         "certificateChain",
         "",
         "(Ljava/lang/String;Ljava/util/List;)V",
         "getCertificateChain",
         "()Ljava/util/List;",
         "getSignature",
         "()Ljava/lang/String;",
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
public final class CasesPatchRequestBodyDataAttributesOemHsmProof {
   @NotNull
   private final String signature;
   @NotNull
   private final List<String> certificateChain;

   public CasesPatchRequestBodyDataAttributesOemHsmProof(
      @Json(name = "signature") @NotNull String signature, @Json(name = "certificateChain") @NotNull List<String> certificateChain
   ) {
      super();
      Intrinsics.checkNotNullParameter(signature, "signature");
      Intrinsics.checkNotNullParameter(certificateChain, "certificateChain");
      this.signature = signature;
      this.certificateChain = certificateChain;
   }

   @NotNull
   public final String getSignature() {
      return this.signature;
   }

   @NotNull
   public final List<String> getCertificateChain() {
      return this.certificateChain;
   }

   @NotNull
   public final String component1() {
      return this.signature;
   }

   @NotNull
   public final List<String> component2() {
      return this.certificateChain;
   }

   @NotNull
   public final CasesPatchRequestBodyDataAttributesOemHsmProof copy(
      @Json(name = "signature") @NotNull String signature, @Json(name = "certificateChain") @NotNull List<String> certificateChain
   ) {
      Intrinsics.checkNotNullParameter(signature, "signature");
      Intrinsics.checkNotNullParameter(certificateChain, "certificateChain");
      return new CasesPatchRequestBodyDataAttributesOemHsmProof(signature, certificateChain);
   }

   public static CasesPatchRequestBodyDataAttributesOemHsmProof copy$default(
      CasesPatchRequestBodyDataAttributesOemHsmProof self, String signature, List certificateChain, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         signature = self.signature;
      }

      if ((mask & 2) != 0) {
         certificateChain = self.certificateChain;
      }

      return self.copy(signature, certificateChain);
   }

   @NotNull
   @Override
   public String toString() {
      return "CasesPatchRequestBodyDataAttributesOemHsmProof(signature=" + this.signature + ", certificateChain=" + this.certificateChain + ")";
   }

   @Override
   public int hashCode() {
      int result = this.signature.hashCode();
      return result * 31 + this.certificateChain.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CasesPatchRequestBodyDataAttributesOemHsmProof otherCasesPatchRequestBodyDataAttributesOemHsmProof)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.signature, otherCasesPatchRequestBodyDataAttributesOemHsmProof.signature)
            ? false
            : Intrinsics.areEqual(this.certificateChain, otherCasesPatchRequestBodyDataAttributesOemHsmProof.certificateChain);
      }
   }
}
