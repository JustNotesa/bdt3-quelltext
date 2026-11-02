package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/Client;",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/Client$Type;",
         "version",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/Client$Type;Ljava/lang/String;)V",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/Client$Type;",
         "getVersion",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "Type",
         "bdp-obc-digital-service-book-client"
   }
)
public final class Client {
   @NotNull
   private final Client.Type type;
   @NotNull
   private final String version;

   public Client(@Json(name = "type") @NotNull Client.Type type, @Json(name = "version") @NotNull String version) {
      super();
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(version, "version");
      this.type = type;
      this.version = version;
   }

   @NotNull
   public final Client.Type getType() {
      return this.type;
   }

   @NotNull
   public final String getVersion() {
      return this.version;
   }

   @NotNull
   public final Client.Type component1() {
      return this.type;
   }

   @NotNull
   public final String component2() {
      return this.version;
   }

   @NotNull
   public final Client copy(@Json(name = "type") @NotNull Client.Type type, @Json(name = "version") @NotNull String version) {
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(version, "version");
      return new Client(type, version);
   }

   public static Client copy$default(Client instance, Client.Type type, String version, int mask, Object marker) {
      if ((mask & 1) != 0) {
         type = instance.type;
      }

      if ((mask & 2) != 0) {
         version = instance.version;
      }

      return instance.copy(type, version);
   }

   @NotNull
   @Override
   public String toString() {
      return "Client(type=" + this.type + ", version=" + this.version + ")";
   }

   @Override
   public int hashCode() {
      int result = this.type.hashCode();
      return result * 31 + this.version.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Client otherClient)) {
         return false;
      } else {
         return this.type != otherClient.type ? false : Intrinsics.areEqual(this.version, otherClient.version);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/Client$Type;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "bdp",
            "flowMinusIos",
            "flowMinusAndroid",
            "bdp-obc-digital-service-book-client"
      }
   )
   public enum Type {
      @Json(name = "bdp")
      bdp("bdp"),
      @Json(name = "flow-ios")
      flowMinusIos("flow-ios"),
      @Json(name = "flow-android")
      flowMinusAndroid("flow-android");

      @NotNull
      private final String value;
      private static final Client.Type[] $VALUES = $values();

      Type(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Client.Type[] $values() {
         return new Client.Type[]{bdp, flowMinusIos, flowMinusAndroid};
      }
   }
}
