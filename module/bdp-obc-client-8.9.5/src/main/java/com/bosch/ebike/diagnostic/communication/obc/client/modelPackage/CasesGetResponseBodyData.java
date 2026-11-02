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
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBodyData;",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBodyData$Type;",
         "id",
         "",
         "attributes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBodyDataAttributes;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBodyData$Type;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBodyDataAttributes;)V",
         "getAttributes",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBodyDataAttributes;",
         "getId",
         "()Ljava/lang/String;",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBodyData$Type;",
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
         "Type",
         "bdp-obc-client"
   }
)
public final class CasesGetResponseBodyData {
   @Nullable
   private final CasesGetResponseBodyData.Type type;
   @Nullable
   private final String id;
   @Nullable
   private final CasesGetResponseBodyDataAttributes attributes;

   public CasesGetResponseBodyData(
      @Json(name = "type") @Nullable CasesGetResponseBodyData.Type type,
      @Json(name = "id") @Nullable String id,
      @Json(name = "attributes") @Nullable CasesGetResponseBodyDataAttributes attributes
   ) {
      this.type = type;
      this.id = id;
      this.attributes = attributes;
   }

   public CasesGetResponseBodyData(
      CasesGetResponseBodyData.Type type, String id, CasesGetResponseBodyDataAttributes attributes, int mask, DefaultConstructorMarker marker
   ) {
      this(
         (CasesGetResponseBodyData.Type)((mask & 1) != 0 ? null : type),
         (String)((mask & 2) != 0 ? null : id),
         (CasesGetResponseBodyDataAttributes)((mask & 4) != 0 ? null : attributes)
      );
   }

   @Nullable
   public final CasesGetResponseBodyData.Type getType() {
      return this.type;
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final CasesGetResponseBodyDataAttributes getAttributes() {
      return this.attributes;
   }

   @Nullable
   public final CasesGetResponseBodyData.Type component1() {
      return this.type;
   }

   @Nullable
   public final String component2() {
      return this.id;
   }

   @Nullable
   public final CasesGetResponseBodyDataAttributes component3() {
      return this.attributes;
   }

   @NotNull
   public final CasesGetResponseBodyData copy(
      @Json(name = "type") @Nullable CasesGetResponseBodyData.Type type,
      @Json(name = "id") @Nullable String id,
      @Json(name = "attributes") @Nullable CasesGetResponseBodyDataAttributes attributes
   ) {
      return new CasesGetResponseBodyData(type, id, attributes);
   }

   public static CasesGetResponseBodyData copy$default(
      CasesGetResponseBodyData self,
      CasesGetResponseBodyData.Type type,
      String id,
      CasesGetResponseBodyDataAttributes attributes,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         type = self.type;
      }

      if ((mask & 2) != 0) {
         id = self.id;
      }

      if ((mask & 4) != 0) {
         attributes = self.attributes;
      }

      return self.copy(type, id, attributes);
   }

   @NotNull
   @Override
   public String toString() {
      return "CasesGetResponseBodyData(type=" + this.type + ", id=" + this.id + ", attributes=" + this.attributes + ")";
   }

   @Override
   public int hashCode() {
      int result = this.type == null ? 0 : this.type.hashCode();
      result = result * 31 + (this.id == null ? 0 : this.id.hashCode());
      return result * 31 + (this.attributes == null ? 0 : this.attributes.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CasesGetResponseBodyData otherCasesGetResponseBodyData)) {
         return false;
      } else if (this.type != otherCasesGetResponseBodyData.type) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.id, otherCasesGetResponseBodyData.id) ? false : Intrinsics.areEqual(this.attributes, otherCasesGetResponseBodyData.attributes);
      }
   }

   public CasesGetResponseBodyData() {
      this(null, null, null, 7, null);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBodyData$Type;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "configurationMinusChangeMinusCase",
            "bdp-obc-client"
      }
   )
   public enum Type {
      @Json(name = "configuration-change-case")
      configurationMinusChangeMinusCase("configuration-change-case");

      @NotNull
      private final String value;
      private static final CasesGetResponseBodyData.Type[] $VALUES = $values();

      Type(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final CasesGetResponseBodyData.Type[] $values() {
         return new CasesGetResponseBodyData.Type[]{configurationMinusChangeMinusCase};
      }
   }
}
