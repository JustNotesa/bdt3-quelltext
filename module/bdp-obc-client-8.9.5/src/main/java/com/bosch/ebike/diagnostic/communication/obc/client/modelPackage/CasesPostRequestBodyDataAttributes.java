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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#BS\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u00c6\u0003JW\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\nH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f\u00a8\u0006$",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostRequestBodyDataAttributes;",
         "",
         "description",
         "",
         "eMail",
         "originalConfiguration",
         "ibdInternalReference",
         "eMailOEM",
         "oemBikeId",
         "bikeGeneration",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostRequestBodyDataAttributes$BikeGeneration;",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostRequestBodyDataAttributes$BikeGeneration;)V",
         "getBikeGeneration",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostRequestBodyDataAttributes$BikeGeneration;",
         "getDescription",
         "()Ljava/lang/String;",
         "getEMail",
         "getEMailOEM",
         "getIbdInternalReference",
         "getOemBikeId",
         "getOriginalConfiguration",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "BikeGeneration",
         "bdp-obc-client"
   }
)
public final class CasesPostRequestBodyDataAttributes {
   @NotNull
   private final String description;
   @NotNull
   private final String eMail;
   @NotNull
   private final String originalConfiguration;
   @Nullable
   private final String ibdInternalReference;
   @Nullable
   private final String eMailOEM;
   @Nullable
   private final String oemBikeId;
   @Nullable
   private final CasesPostRequestBodyDataAttributes.BikeGeneration bikeGeneration;

   public CasesPostRequestBodyDataAttributes(
      @Json(name = "description") @NotNull String description,
      @Json(name = "eMail") @NotNull String eMail,
      @Json(name = "originalConfiguration") @NotNull String originalConfiguration,
      @Json(name = "ibdInternalReference") @Nullable String ibdInternalReference,
      @Json(name = "eMailOEM") @Nullable String eMailOEM,
      @Json(name = "oemBikeId") @Nullable String oemBikeId,
      @Json(name = "bikeGeneration") @Nullable CasesPostRequestBodyDataAttributes.BikeGeneration bikeGeneration
   ) {
      super();
      Intrinsics.checkNotNullParameter(description, "description");
      Intrinsics.checkNotNullParameter(eMail, "eMail");
      Intrinsics.checkNotNullParameter(originalConfiguration, "originalConfiguration");
      this.description = description;
      this.eMail = eMail;
      this.originalConfiguration = originalConfiguration;
      this.ibdInternalReference = ibdInternalReference;
      this.eMailOEM = eMailOEM;
      this.oemBikeId = oemBikeId;
      this.bikeGeneration = bikeGeneration;
   }

   public CasesPostRequestBodyDataAttributes(
      String description,
      String eMail,
      String originalConfiguration,
      String ibdInternalReference,
      String eMailOEM,
      String oemBikeId,
      CasesPostRequestBodyDataAttributes.BikeGeneration bikeGeneration,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         description,
         eMail,
         originalConfiguration,
         (String)((mask & 8) != 0 ? null : ibdInternalReference),
         (String)((mask & 16) != 0 ? null : eMailOEM),
         (String)((mask & 32) != 0 ? null : oemBikeId),
         (CasesPostRequestBodyDataAttributes.BikeGeneration)((mask & 64) != 0 ? null : bikeGeneration)
      );
   }

   @NotNull
   public final String getDescription() {
      return this.description;
   }

   @NotNull
   public final String getEMail() {
      return this.eMail;
   }

   @NotNull
   public final String getOriginalConfiguration() {
      return this.originalConfiguration;
   }

   @Nullable
   public final String getIbdInternalReference() {
      return this.ibdInternalReference;
   }

   @Nullable
   public final String getEMailOEM() {
      return this.eMailOEM;
   }

   @Nullable
   public final String getOemBikeId() {
      return this.oemBikeId;
   }

   @Nullable
   public final CasesPostRequestBodyDataAttributes.BikeGeneration getBikeGeneration() {
      return this.bikeGeneration;
   }

   @NotNull
   public final String component1() {
      return this.description;
   }

   @NotNull
   public final String component2() {
      return this.eMail;
   }

   @NotNull
   public final String component3() {
      return this.originalConfiguration;
   }

   @Nullable
   public final String component4() {
      return this.ibdInternalReference;
   }

   @Nullable
   public final String component5() {
      return this.eMailOEM;
   }

   @Nullable
   public final String component6() {
      return this.oemBikeId;
   }

   @Nullable
   public final CasesPostRequestBodyDataAttributes.BikeGeneration component7() {
      return this.bikeGeneration;
   }

   @NotNull
   public final CasesPostRequestBodyDataAttributes copy(
      @Json(name = "description") @NotNull String description,
      @Json(name = "eMail") @NotNull String eMail,
      @Json(name = "originalConfiguration") @NotNull String originalConfiguration,
      @Json(name = "ibdInternalReference") @Nullable String ibdInternalReference,
      @Json(name = "eMailOEM") @Nullable String eMailOEM,
      @Json(name = "oemBikeId") @Nullable String oemBikeId,
      @Json(name = "bikeGeneration") @Nullable CasesPostRequestBodyDataAttributes.BikeGeneration bikeGeneration
   ) {
      Intrinsics.checkNotNullParameter(description, "description");
      Intrinsics.checkNotNullParameter(eMail, "eMail");
      Intrinsics.checkNotNullParameter(originalConfiguration, "originalConfiguration");
      return new CasesPostRequestBodyDataAttributes(description, eMail, originalConfiguration, ibdInternalReference, eMailOEM, oemBikeId, bikeGeneration);
   }

   public static CasesPostRequestBodyDataAttributes copy$default(
      CasesPostRequestBodyDataAttributes self,
      String description,
      String eMail,
      String originalConfiguration,
      String ibdInternalReference,
      String eMailOEM,
      String oemBikeId,
      CasesPostRequestBodyDataAttributes.BikeGeneration bikeGeneration,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         description = self.description;
      }

      if ((mask & 2) != 0) {
         eMail = self.eMail;
      }

      if ((mask & 4) != 0) {
         originalConfiguration = self.originalConfiguration;
      }

      if ((mask & 8) != 0) {
         ibdInternalReference = self.ibdInternalReference;
      }

      if ((mask & 16) != 0) {
         eMailOEM = self.eMailOEM;
      }

      if ((mask & 32) != 0) {
         oemBikeId = self.oemBikeId;
      }

      if ((mask & 64) != 0) {
         bikeGeneration = self.bikeGeneration;
      }

      return self.copy(description, eMail, originalConfiguration, ibdInternalReference, eMailOEM, oemBikeId, bikeGeneration);
   }

   @NotNull
   @Override
   public String toString() {
      return "CasesPostRequestBodyDataAttributes(description="
         + this.description
         + ", eMail="
         + this.eMail
         + ", originalConfiguration="
         + this.originalConfiguration
         + ", ibdInternalReference="
         + this.ibdInternalReference
         + ", eMailOEM="
         + this.eMailOEM
         + ", oemBikeId="
         + this.oemBikeId
         + ", bikeGeneration="
         + this.bikeGeneration
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.description.hashCode();
      result = result * 31 + this.eMail.hashCode();
      result = result * 31 + this.originalConfiguration.hashCode();
      result = result * 31 + (this.ibdInternalReference == null ? 0 : this.ibdInternalReference.hashCode());
      result = result * 31 + (this.eMailOEM == null ? 0 : this.eMailOEM.hashCode());
      result = result * 31 + (this.oemBikeId == null ? 0 : this.oemBikeId.hashCode());
      return result * 31 + (this.bikeGeneration == null ? 0 : this.bikeGeneration.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CasesPostRequestBodyDataAttributes otherCasesPostRequestBodyDataAttributes)) {
         return false;
      } else if (!Intrinsics.areEqual(this.description, otherCasesPostRequestBodyDataAttributes.description)) {
         return false;
      } else if (!Intrinsics.areEqual(this.eMail, otherCasesPostRequestBodyDataAttributes.eMail)) {
         return false;
      } else if (!Intrinsics.areEqual(this.originalConfiguration, otherCasesPostRequestBodyDataAttributes.originalConfiguration)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ibdInternalReference, otherCasesPostRequestBodyDataAttributes.ibdInternalReference)) {
         return false;
      } else if (!Intrinsics.areEqual(this.eMailOEM, otherCasesPostRequestBodyDataAttributes.eMailOEM)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.oemBikeId, otherCasesPostRequestBodyDataAttributes.oemBikeId) ? false : this.bikeGeneration == otherCasesPostRequestBodyDataAttributes.bikeGeneration;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostRequestBodyDataAttributes$BikeGeneration;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "bES2",
            "bES3",
            "bdp-obc-client"
      }
   )
   public enum BikeGeneration {
      @Json(name = "BES2")
      bES2("BES2"),
      @Json(name = "BES3")
      bES3("BES3");

      @NotNull
      private final String value;
      private static final CasesPostRequestBodyDataAttributes.BikeGeneration[] $VALUES = $values();

      BikeGeneration(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final CasesPostRequestBodyDataAttributes.BikeGeneration[] $values() {
         return new CasesPostRequestBodyDataAttributes.BikeGeneration[]{bES2, bES3};
      }
   }
}
