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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostChallengeResponseResponseBodyDataAttributes;",
         "",
         "response",
         "",
         "(Ljava/lang/String;)V",
         "getResponse",
         "()Ljava/lang/String;",
         "component1",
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
public final class CasesPostChallengeResponseResponseBodyDataAttributes {
   @NotNull
   private final String response;

   public CasesPostChallengeResponseResponseBodyDataAttributes(@Json(name = "response") @NotNull String response) {
      super();
      Intrinsics.checkNotNullParameter(response, "response");
      this.response = response;
   }

   @NotNull
   public final String getResponse() {
      return this.response;
   }

   @NotNull
   public final String component1() {
      return this.response;
   }

   @NotNull
   public final CasesPostChallengeResponseResponseBodyDataAttributes copy(@Json(name = "response") @NotNull String response) {
      Intrinsics.checkNotNullParameter(response, "response");
      return new CasesPostChallengeResponseResponseBodyDataAttributes(response);
   }

   public static CasesPostChallengeResponseResponseBodyDataAttributes copy$default(
      CasesPostChallengeResponseResponseBodyDataAttributes self, String response, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         response = self.response;
      }

      return self.copy(response);
   }

   @NotNull
   @Override
   public String toString() {
      return "CasesPostChallengeResponseResponseBodyDataAttributes(response=" + this.response + ")";
   }

   @Override
   public int hashCode() {
      return this.response.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof CasesPostChallengeResponseResponseBodyDataAttributes otherCasesPostChallengeResponseResponseBodyDataAttributes)
            ? false
            : Intrinsics.areEqual(this.response, otherCasesPostChallengeResponseResponseBodyDataAttributes.response);
      }
   }
}
