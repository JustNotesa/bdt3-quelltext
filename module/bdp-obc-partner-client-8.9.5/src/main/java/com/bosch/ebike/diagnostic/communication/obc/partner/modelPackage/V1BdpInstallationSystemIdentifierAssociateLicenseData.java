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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/V1BdpInstallationSystemIdentifierAssociateLicenseData;",
         "",
         "id",
         "",
         "type",
         "attributes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes;",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes;)V",
         "getAttributes",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes;",
         "getId",
         "()Ljava/lang/String;",
         "getType",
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
         "bdp-obc-partner-client"
   }
)
public final class V1BdpInstallationSystemIdentifierAssociateLicenseData {
   @Nullable
   private final String id;
   @Nullable
   private final String type;
   @Nullable
   private final V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes attributes;

   public V1BdpInstallationSystemIdentifierAssociateLicenseData(
      @Json(name = "id") @Nullable String id,
      @Json(name = "type") @Nullable String type,
      @Json(name = "attributes") @Nullable V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes attributes
   ) {
      this.id = id;
      this.type = type;
      this.attributes = attributes;
   }

   public V1BdpInstallationSystemIdentifierAssociateLicenseData(
      String id, String type, V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes attributes, int mask, DefaultConstructorMarker marker
   ) {
      this(
         (String)((mask & 1) != 0 ? null : id),
         (String)((mask & 2) != 0 ? null : type),
         (V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes)((mask & 4) != 0 ? null : attributes)
      );
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final String getType() {
      return this.type;
   }

   @Nullable
   public final V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes getAttributes() {
      return this.attributes;
   }

   @Nullable
   public final String component1() {
      return this.id;
   }

   @Nullable
   public final String component2() {
      return this.type;
   }

   @Nullable
   public final V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes component3() {
      return this.attributes;
   }

   @NotNull
   public final V1BdpInstallationSystemIdentifierAssociateLicenseData copy(
      @Json(name = "id") @Nullable String id,
      @Json(name = "type") @Nullable String type,
      @Json(name = "attributes") @Nullable V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes attributes
   ) {
      return new V1BdpInstallationSystemIdentifierAssociateLicenseData(id, type, attributes);
   }

   public static V1BdpInstallationSystemIdentifierAssociateLicenseData copy$default(
      V1BdpInstallationSystemIdentifierAssociateLicenseData self,
      String id,
      String type,
      V1BdpInstallationSystemIdentifierAssociateLicenseDataAttributes attributes,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         id = self.id;
      }

      if ((mask & 2) != 0) {
         type = self.type;
      }

      if ((mask & 4) != 0) {
         attributes = self.attributes;
      }

      return self.copy(id, type, attributes);
   }

   @NotNull
   @Override
   public String toString() {
      return "V1BdpInstallationSystemIdentifierAssociateLicenseData(id=" + this.id + ", type=" + this.type + ", attributes=" + this.attributes + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id == null ? 0 : this.id.hashCode();
      result = result * 31 + (this.type == null ? 0 : this.type.hashCode());
      return result * 31 + (this.attributes == null ? 0 : this.attributes.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof V1BdpInstallationSystemIdentifierAssociateLicenseData otherV1BdpInstallationSystemIdentifierAssociateLicenseData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherV1BdpInstallationSystemIdentifierAssociateLicenseData.id)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.type, otherV1BdpInstallationSystemIdentifierAssociateLicenseData.type) ? false : Intrinsics.areEqual(this.attributes, otherV1BdpInstallationSystemIdentifierAssociateLicenseData.attributes);
      }
   }

   public V1BdpInstallationSystemIdentifierAssociateLicenseData() {
      this(null, null, null, 7, null);
   }
}
