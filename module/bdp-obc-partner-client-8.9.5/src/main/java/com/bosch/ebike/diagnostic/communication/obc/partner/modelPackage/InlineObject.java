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
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/InlineObject;",
         "",
         "data",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/V1BdpInstallationSystemIdentifierAssociateLicenseData;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/V1BdpInstallationSystemIdentifierAssociateLicenseData;)V",
         "getData",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/V1BdpInstallationSystemIdentifierAssociateLicenseData;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-partner-client"
   }
)
public final class InlineObject {
   @Nullable
   private final V1BdpInstallationSystemIdentifierAssociateLicenseData data;

   public InlineObject(@Json(name = "data") @Nullable V1BdpInstallationSystemIdentifierAssociateLicenseData data) {
      this.data = data;
   }

   public InlineObject(V1BdpInstallationSystemIdentifierAssociateLicenseData data, int mask, DefaultConstructorMarker marker) {
      this(
         (V1BdpInstallationSystemIdentifierAssociateLicenseData)((mask & 1) != 0 ? null : data)
      );
   }

   @Nullable
   public final V1BdpInstallationSystemIdentifierAssociateLicenseData getData() {
      return this.data;
   }

   @Nullable
   public final V1BdpInstallationSystemIdentifierAssociateLicenseData component1() {
      return this.data;
   }

   @NotNull
   public final InlineObject copy(@Json(name = "data") @Nullable V1BdpInstallationSystemIdentifierAssociateLicenseData data) {
      return new InlineObject(data);
   }

   public static InlineObject copy$default(InlineObject instance, V1BdpInstallationSystemIdentifierAssociateLicenseData data, int mask, Object marker) {
      if ((mask & 1) != 0) {
         data = instance.data;
      }

      return instance.copy(data);
   }

   @NotNull
   @Override
   public String toString() {
      return "InlineObject(data=" + this.data + ")";
   }

   @Override
   public int hashCode() {
      return this.data == null ? 0 : this.data.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof InlineObject otherInlineObject) ? false : Intrinsics.areEqual(this.data, otherInlineObject.data);
      }
   }

   public InlineObject() {
      this(null, 1, null);
   }
}
