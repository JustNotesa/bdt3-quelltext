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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/GetOrRenewCertificateRequestBodyDataAttributes;",
         "",
         "signingRequest",
         "",
         "systemIdentifier",
         "(Ljava/lang/String;Ljava/lang/String;)V",
         "getSigningRequest",
         "()Ljava/lang/String;",
         "getSystemIdentifier",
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
public final class GetOrRenewCertificateRequestBodyDataAttributes {
   @Nullable
   private final String signingRequest;
   @Nullable
   private final String systemIdentifier;

   public GetOrRenewCertificateRequestBodyDataAttributes(
      @Json(name = "signingRequest") @Nullable String signingRequest, @Json(name = "systemIdentifier") @Nullable String systemIdentifier
   ) {
      this.signingRequest = signingRequest;
      this.systemIdentifier = systemIdentifier;
   }

   public GetOrRenewCertificateRequestBodyDataAttributes(String var1, String var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   @Nullable
   public final String getSigningRequest() {
      return this.signingRequest;
   }

   @Nullable
   public final String getSystemIdentifier() {
      return this.systemIdentifier;
   }

   @Nullable
   public final String component1() {
      return this.signingRequest;
   }

   @Nullable
   public final String component2() {
      return this.systemIdentifier;
   }

   @NotNull
   public final GetOrRenewCertificateRequestBodyDataAttributes copy(
      @Json(name = "signingRequest") @Nullable String signingRequest, @Json(name = "systemIdentifier") @Nullable String systemIdentifier
   ) {
      return new GetOrRenewCertificateRequestBodyDataAttributes(signingRequest, systemIdentifier);
   }

   public static GetOrRenewCertificateRequestBodyDataAttributes copy$default(
      GetOrRenewCertificateRequestBodyDataAttributes var0, String var1, String var2, int var3, Object var4
   ) {
      if ((var3 & 1) != 0) {
         var1 = var0.signingRequest;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.systemIdentifier;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "GetOrRenewCertificateRequestBodyDataAttributes(signingRequest=" + this.signingRequest + ", systemIdentifier=" + this.systemIdentifier + ")";
   }

   @Override
   public int hashCode() {
      int result = this.signingRequest == null ? 0 : this.signingRequest.hashCode();
      return result * 31 + (this.systemIdentifier == null ? 0 : this.systemIdentifier.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof GetOrRenewCertificateRequestBodyDataAttributes var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.signingRequest, var2.signingRequest) ? false : Intrinsics.areEqual(this.systemIdentifier, var2.systemIdentifier);
      }
   }

   public GetOrRenewCertificateRequestBodyDataAttributes() {
      this(null, null, 3, null);
   }
}
