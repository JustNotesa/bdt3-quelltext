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
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostResponseBodyData;",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostResponseBodyData$Type;",
         "id",
         "",
         "attributes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostResponseBodyDataAttributes;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostResponseBodyData$Type;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostResponseBodyDataAttributes;)V",
         "getAttributes",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostResponseBodyDataAttributes;",
         "getId",
         "()Ljava/lang/String;",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostResponseBodyData$Type;",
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
public final class CasesPostResponseBodyData {
   @Nullable
   private final CasesPostResponseBodyData.Type type;
   @Nullable
   private final String id;
   @Nullable
   private final CasesPostResponseBodyDataAttributes attributes;

   public CasesPostResponseBodyData(
      @Json(name = "type") @Nullable CasesPostResponseBodyData.Type type,
      @Json(name = "id") @Nullable String id,
      @Json(name = "attributes") @Nullable CasesPostResponseBodyDataAttributes attributes
   ) {
      this.type = type;
      this.id = id;
      this.attributes = attributes;
   }

   public CasesPostResponseBodyData(
      CasesPostResponseBodyData.Type type, String id, CasesPostResponseBodyDataAttributes attributes, int mask, DefaultConstructorMarker marker
   ) {
      this(
         (CasesPostResponseBodyData.Type)((mask & 1) != 0 ? null : type),
         (String)((mask & 2) != 0 ? null : id),
         (CasesPostResponseBodyDataAttributes)((mask & 4) != 0 ? null : attributes)
      );
   }

   @Nullable
   public final CasesPostResponseBodyData.Type getType() {
      return this.type;
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final CasesPostResponseBodyDataAttributes getAttributes() {
      return this.attributes;
   }

   @Nullable
   public final CasesPostResponseBodyData.Type component1() {
      return this.type;
   }

   @Nullable
   public final String component2() {
      return this.id;
   }

   @Nullable
   public final CasesPostResponseBodyDataAttributes component3() {
      return this.attributes;
   }

   @NotNull
   public final CasesPostResponseBodyData copy(
      @Json(name = "type") @Nullable CasesPostResponseBodyData.Type type,
      @Json(name = "id") @Nullable String id,
      @Json(name = "attributes") @Nullable CasesPostResponseBodyDataAttributes attributes
   ) {
      return new CasesPostResponseBodyData(type, id, attributes);
   }

   public static CasesPostResponseBodyData copy$default(
      CasesPostResponseBodyData self, CasesPostResponseBodyData.Type type, String id, CasesPostResponseBodyDataAttributes attributes, int mask, Object marker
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
      return "CasesPostResponseBodyData(type=" + this.type + ", id=" + this.id + ", attributes=" + this.attributes + ")";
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
      } else if (!(other instanceof CasesPostResponseBodyData otherCasesPostResponseBodyData)) {
         return false;
      } else if (this.type != otherCasesPostResponseBodyData.type) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.id, otherCasesPostResponseBodyData.id) ? false : Intrinsics.areEqual(this.attributes, otherCasesPostResponseBodyData.attributes);
      }
   }

   public CasesPostResponseBodyData() {
      this(null, null, null, 7, null);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostResponseBodyData$Type;",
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
      private static final CasesPostResponseBodyData.Type[] $VALUES = $values();

      Type(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final CasesPostResponseBodyData.Type[] $values() {
         return new CasesPostResponseBodyData.Type[]{configurationMinusChangeMinusCase};
      }
   }
}
