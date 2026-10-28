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
      String var1, String var2, CasesPatchRequestBodyDataAttributesOemHsmProof var3, int var4, DefaultConstructorMarker var5
   ) {
      if ((var4 & 1) != 0) {
         var1 = null;
      }

      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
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
      CasesPatchRequestBodyDataAttributes var0, String var1, String var2, CasesPatchRequestBodyDataAttributesOemHsmProof var3, int var4, Object var5
   ) {
      if ((var4 & 1) != 0) {
         var1 = var0.updatedConfiguration;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.denyingReason;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.oemHsmProof;
      }

      return var0.copy(var1, var2, var3);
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
      } else if (!(other instanceof CasesPatchRequestBodyDataAttributes var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.updatedConfiguration, var2.updatedConfiguration)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.denyingReason, var2.denyingReason) ? false : Intrinsics.areEqual(this.oemHsmProof, var2.oemHsmProof);
      }
   }

   public CasesPatchRequestBodyDataAttributes() {
      this(null, null, null, 7, null);
   }
}
