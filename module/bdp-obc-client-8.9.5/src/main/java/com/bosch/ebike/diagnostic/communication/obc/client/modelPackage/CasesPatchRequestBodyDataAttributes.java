package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPatchRequestBodyDataAttributes;",
         "",
         "updatedConfiguration",
         "",
         "denyingReason",
         "oemHsmProof",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPatchRequestBodyDataAttributesOemHsmProof;",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPatchRequestBodyDataAttributesOemHsmProof;)V",
         "getDenyingReason",
         "()Ljava/lang/String;",
         "getOemHsmProof",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPatchRequestBodyDataAttributesOemHsmProof;",
         "getUpdatedConfiguration",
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
public final class CasesPatchRequestBodyDataAttributes {
   @Nullable
   private final String updatedConfiguration;
   @Nullable
   private final String denyingReason;
   @Nullable
   private final CasesPatchRequestBodyDataAttributesOemHsmProof oemHsmProof;

   public CasesPatchRequestBodyDataAttributes(
      @Json(name = "updatedConfiguration") @Nullable String updatedConfiguration,
      @Json(name = "denyingReason") @Nullable String denyingReason,
      @Json(name = "oemHsmProof") @Nullable CasesPatchRequestBodyDataAttributesOemHsmProof oemHsmProof
   ) {
      this.updatedConfiguration = updatedConfiguration;
      this.denyingReason = denyingReason;
      this.oemHsmProof = oemHsmProof;
   }

   public CasesPatchRequestBodyDataAttributes(
      String updatedConfiguration,
      String denyingReason,
      CasesPatchRequestBodyDataAttributesOemHsmProof oemHsmProof,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         (String)((mask & 1) != 0 ? null : updatedConfiguration),
         (String)((mask & 2) != 0 ? null : denyingReason),
         (CasesPatchRequestBodyDataAttributesOemHsmProof)((mask & 4) != 0 ? null : oemHsmProof)
      );
   }

   @Nullable
   public final String getUpdatedConfiguration() {
      return this.updatedConfiguration;
   }

   @Nullable
   public final String getDenyingReason() {
      return this.denyingReason;
   }

   @Nullable
   public final CasesPatchRequestBodyDataAttributesOemHsmProof getOemHsmProof() {
      return this.oemHsmProof;
   }

   @Nullable
   public final String component1() {
      return this.updatedConfiguration;
   }

   @Nullable
   public final String component2() {
      return this.denyingReason;
   }

   @Nullable
   public final CasesPatchRequestBodyDataAttributesOemHsmProof component3() {
      return this.oemHsmProof;
   }

   @NotNull
   public final CasesPatchRequestBodyDataAttributes copy(
      @Json(name = "updatedConfiguration") @Nullable String updatedConfiguration,
      @Json(name = "denyingReason") @Nullable String denyingReason,
      @Json(name = "oemHsmProof") @Nullable CasesPatchRequestBodyDataAttributesOemHsmProof oemHsmProof
   ) {
      return new CasesPatchRequestBodyDataAttributes(updatedConfiguration, denyingReason, oemHsmProof);
   }

   public static CasesPatchRequestBodyDataAttributes copy$default(
      CasesPatchRequestBodyDataAttributes self,
      String updatedConfiguration,
      String denyingReason,
      CasesPatchRequestBodyDataAttributesOemHsmProof oemHsmProof,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         updatedConfiguration = self.updatedConfiguration;
      }

      if ((mask & 2) != 0) {
         denyingReason = self.denyingReason;
      }

      if ((mask & 4) != 0) {
         oemHsmProof = self.oemHsmProof;
      }

      return self.copy(updatedConfiguration, denyingReason, oemHsmProof);
   }

   @NotNull
   @Override
   public String toString() {
      return "CasesPatchRequestBodyDataAttributes(updatedConfiguration="
         + this.updatedConfiguration
         + ", denyingReason="
         + this.denyingReason
         + ", oemHsmProof="
         + this.oemHsmProof
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.updatedConfiguration == null ? 0 : this.updatedConfiguration.hashCode();
      result = result * 31 + (this.denyingReason == null ? 0 : this.denyingReason.hashCode());
      return result * 31 + (this.oemHsmProof == null ? 0 : this.oemHsmProof.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CasesPatchRequestBodyDataAttributes otherCasesPatchRequestBodyDataAttributes)) {
         return false;
      } else if (!Intrinsics.areEqual(this.updatedConfiguration, otherCasesPatchRequestBodyDataAttributes.updatedConfiguration)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.denyingReason, otherCasesPatchRequestBodyDataAttributes.denyingReason)
            ? false
            : Intrinsics.areEqual(this.oemHsmProof, otherCasesPatchRequestBodyDataAttributes.oemHsmProof);
      }
   }

   public CasesPatchRequestBodyDataAttributes() {
      this(null, null, null, 7, null);
   }
}
