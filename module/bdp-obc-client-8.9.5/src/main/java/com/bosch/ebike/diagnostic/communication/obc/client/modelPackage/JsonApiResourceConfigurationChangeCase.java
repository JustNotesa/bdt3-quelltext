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
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB3\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u00c6\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/JsonApiResourceConfigurationChangeCase;",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/JsonApiResourceConfigurationChangeCase$Type;",
         "id",
         "",
         "attributes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ConfigurationChangeCase;",
         "links",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/JsonApiResourceConfigurationChangeCaseLinks;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/JsonApiResourceConfigurationChangeCase$Type;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ConfigurationChangeCase;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/JsonApiResourceConfigurationChangeCaseLinks;)V",
         "getAttributes",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ConfigurationChangeCase;",
         "getId",
         "()Ljava/lang/String;",
         "getLinks",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/JsonApiResourceConfigurationChangeCaseLinks;",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/JsonApiResourceConfigurationChangeCase$Type;",
         "component1",
         "component2",
         "component3",
         "component4",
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
public final class JsonApiResourceConfigurationChangeCase {
   @NotNull
   private final JsonApiResourceConfigurationChangeCase.Type type;
   @Nullable
   private final String id;
   @Nullable
   private final ConfigurationChangeCase attributes;
   @Nullable
   private final JsonApiResourceConfigurationChangeCaseLinks links;

   public JsonApiResourceConfigurationChangeCase(
      @Json(name = "type") @NotNull JsonApiResourceConfigurationChangeCase.Type type,
      @Json(name = "id") @Nullable String id,
      @Json(name = "attributes") @Nullable ConfigurationChangeCase attributes,
      @Json(name = "links") @Nullable JsonApiResourceConfigurationChangeCaseLinks links
   ) {
      super();
      Intrinsics.checkNotNullParameter(type, "type");
      this.type = type;
      this.id = id;
      this.attributes = attributes;
      this.links = links;
   }

   public JsonApiResourceConfigurationChangeCase(
      JsonApiResourceConfigurationChangeCase.Type type,
      String id,
      ConfigurationChangeCase attributes,
      JsonApiResourceConfigurationChangeCaseLinks links,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         type,
         (String)((mask & 2) != 0 ? null : id),
         (ConfigurationChangeCase)((mask & 4) != 0 ? null : attributes),
         (JsonApiResourceConfigurationChangeCaseLinks)((mask & 8) != 0 ? null : links)
      );
   }

   @NotNull
   public final JsonApiResourceConfigurationChangeCase.Type getType() {
      return this.type;
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final ConfigurationChangeCase getAttributes() {
      return this.attributes;
   }

   @Nullable
   public final JsonApiResourceConfigurationChangeCaseLinks getLinks() {
      return this.links;
   }

   @NotNull
   public final JsonApiResourceConfigurationChangeCase.Type component1() {
      return this.type;
   }

   @Nullable
   public final String component2() {
      return this.id;
   }

   @Nullable
   public final ConfigurationChangeCase component3() {
      return this.attributes;
   }

   @Nullable
   public final JsonApiResourceConfigurationChangeCaseLinks component4() {
      return this.links;
   }

   @NotNull
   public final JsonApiResourceConfigurationChangeCase copy(
      @Json(name = "type") @NotNull JsonApiResourceConfigurationChangeCase.Type type,
      @Json(name = "id") @Nullable String id,
      @Json(name = "attributes") @Nullable ConfigurationChangeCase attributes,
      @Json(name = "links") @Nullable JsonApiResourceConfigurationChangeCaseLinks links
   ) {
      Intrinsics.checkNotNullParameter(type, "type");
      return new JsonApiResourceConfigurationChangeCase(type, id, attributes, links);
   }

   public static JsonApiResourceConfigurationChangeCase copy$default(
      JsonApiResourceConfigurationChangeCase self,
      JsonApiResourceConfigurationChangeCase.Type type,
      String id,
      ConfigurationChangeCase attributes,
      JsonApiResourceConfigurationChangeCaseLinks links,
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

      if ((mask & 8) != 0) {
         links = self.links;
      }

      return self.copy(type, id, attributes, links);
   }

   @NotNull
   @Override
   public String toString() {
      return "JsonApiResourceConfigurationChangeCase(type=" + this.type + ", id=" + this.id + ", attributes=" + this.attributes + ", links=" + this.links + ")";
   }

   @Override
   public int hashCode() {
      int result = this.type.hashCode();
      result = result * 31 + (this.id == null ? 0 : this.id.hashCode());
      result = result * 31 + (this.attributes == null ? 0 : this.attributes.hashCode());
      return result * 31 + (this.links == null ? 0 : this.links.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof JsonApiResourceConfigurationChangeCase otherJsonApiResourceConfigurationChangeCase)) {
         return false;
      } else if (this.type != otherJsonApiResourceConfigurationChangeCase.type) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherJsonApiResourceConfigurationChangeCase.id)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.attributes, otherJsonApiResourceConfigurationChangeCase.attributes) ? false : Intrinsics.areEqual(this.links, otherJsonApiResourceConfigurationChangeCase.links);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/JsonApiResourceConfigurationChangeCase$Type;",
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
      private static final JsonApiResourceConfigurationChangeCase.Type[] $VALUES = $values();

      Type(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final JsonApiResourceConfigurationChangeCase.Type[] $values() {
         return new JsonApiResourceConfigurationChangeCase.Type[]{configurationMinusChangeMinusCase};
      }
   }
}
