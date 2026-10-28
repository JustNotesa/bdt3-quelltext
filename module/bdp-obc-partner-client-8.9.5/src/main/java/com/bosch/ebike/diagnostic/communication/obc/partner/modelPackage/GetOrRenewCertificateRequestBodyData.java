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
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/GetOrRenewCertificateRequestBodyData;",
         "",
         "id",
         "",
         "type",
         "attributes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/GetOrRenewCertificateRequestBodyDataAttributes;",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/GetOrRenewCertificateRequestBodyDataAttributes;)V",
         "getAttributes",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/GetOrRenewCertificateRequestBodyDataAttributes;",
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
public final class GetOrRenewCertificateRequestBodyData {
   @Nullable
   private final String id;
   @Nullable
   private final String type;
   @Nullable
   private final GetOrRenewCertificateRequestBodyDataAttributes attributes;

   public GetOrRenewCertificateRequestBodyData(
      @Json(name = "id") @Nullable String id,
      @Json(name = "type") @Nullable String type,
      @Json(name = "attributes") @Nullable GetOrRenewCertificateRequestBodyDataAttributes attributes
   ) {
      this.id = id;
      this.type = type;
      this.attributes = attributes;
   }

   public GetOrRenewCertificateRequestBodyData(
      String var1, String var2, GetOrRenewCertificateRequestBodyDataAttributes var3, int var4, DefaultConstructorMarker var5
   ) {
      this(
         (String)((var4 & 1) != 0 ? null : var1),
         (String)((var4 & 2) != 0 ? null : var2),
         (GetOrRenewCertificateRequestBodyDataAttributes)((var4 & 4) != 0 ? null : var3)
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
   public final GetOrRenewCertificateRequestBodyDataAttributes getAttributes() {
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
   public final GetOrRenewCertificateRequestBodyDataAttributes component3() {
      return this.attributes;
   }

   @NotNull
   public final GetOrRenewCertificateRequestBodyData copy(
      @Json(name = "id") @Nullable String id,
      @Json(name = "type") @Nullable String type,
      @Json(name = "attributes") @Nullable GetOrRenewCertificateRequestBodyDataAttributes attributes
   ) {
      return new GetOrRenewCertificateRequestBodyData(id, type, attributes);
   }

   public static GetOrRenewCertificateRequestBodyData copy$default(
      GetOrRenewCertificateRequestBodyData var0, String var1, String var2, GetOrRenewCertificateRequestBodyDataAttributes var3, int var4, Object var5
   ) {
      if ((var4 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.type;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.attributes;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "GetOrRenewCertificateRequestBodyData(id=" + this.id + ", type=" + this.type + ", attributes=" + this.attributes + ")";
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
      } else if (!(other instanceof GetOrRenewCertificateRequestBodyData var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.type, var2.type) ? false : Intrinsics.areEqual(this.attributes, var2.attributes);
      }
   }

   public GetOrRenewCertificateRequestBodyData() {
      this(null, null, null, 7, null);
   }
}
