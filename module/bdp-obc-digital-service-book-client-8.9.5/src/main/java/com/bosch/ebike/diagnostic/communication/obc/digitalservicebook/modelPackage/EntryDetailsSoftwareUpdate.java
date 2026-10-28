package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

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
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u000fJ:\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\b\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsSoftwareUpdate;",
         "",
         "client",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/Client;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateBike;",
         "releaseSet",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateReleaseSet;",
         "isForcedUpdate",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/Client;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateBike;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateReleaseSet;Ljava/lang/Boolean;)V",
         "getBike",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateBike;",
         "getClient",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/Client;",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getReleaseSet",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateReleaseSet;",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/Client;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateBike;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateReleaseSet;Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsSoftwareUpdate;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-digital-service-book-client"
   }
)
public final class EntryDetailsSoftwareUpdate {
   @NotNull
   private final Client client;
   @NotNull
   private final ServiceBookSwUpdateBike bike;
   @Nullable
   private final ServiceBookSwUpdateReleaseSet releaseSet;
   @Nullable
   private final Boolean isForcedUpdate;

   public EntryDetailsSoftwareUpdate(
      @Json(name = "client") @NotNull Client client,
      @Json(name = "bike") @NotNull ServiceBookSwUpdateBike bike,
      @Json(name = "releaseSet") @Nullable ServiceBookSwUpdateReleaseSet releaseSet,
      @Json(name = "isForcedUpdate") @Nullable Boolean isForcedUpdate
   ) {
      super();
      Intrinsics.checkNotNullParameter(client, "client");
      Intrinsics.checkNotNullParameter(bike, "bike");
      this.client = client;
      this.bike = bike;
      this.releaseSet = releaseSet;
      this.isForcedUpdate = isForcedUpdate;
   }

   public EntryDetailsSoftwareUpdate(
      Client var1, ServiceBookSwUpdateBike var2, ServiceBookSwUpdateReleaseSet var3, Boolean var4, int var5, DefaultConstructorMarker var6
   ) {
      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   @NotNull
   public final Client getClient() {
      return this.client;
   }

   @NotNull
   public final ServiceBookSwUpdateBike getBike() {
      return this.bike;
   }

   @Nullable
   public final ServiceBookSwUpdateReleaseSet getReleaseSet() {
      return this.releaseSet;
   }

   @Nullable
   public final Boolean isForcedUpdate() {
      return this.isForcedUpdate;
   }

   @NotNull
   public final Client component1() {
      return this.client;
   }

   @NotNull
   public final ServiceBookSwUpdateBike component2() {
      return this.bike;
   }

   @Nullable
   public final ServiceBookSwUpdateReleaseSet component3() {
      return this.releaseSet;
   }

   @Nullable
   public final Boolean component4() {
      return this.isForcedUpdate;
   }

   @NotNull
   public final EntryDetailsSoftwareUpdate copy(
      @Json(name = "client") @NotNull Client client,
      @Json(name = "bike") @NotNull ServiceBookSwUpdateBike bike,
      @Json(name = "releaseSet") @Nullable ServiceBookSwUpdateReleaseSet releaseSet,
      @Json(name = "isForcedUpdate") @Nullable Boolean isForcedUpdate
   ) {
      Intrinsics.checkNotNullParameter(client, "client");
      Intrinsics.checkNotNullParameter(bike, "bike");
      return new EntryDetailsSoftwareUpdate(client, bike, releaseSet, isForcedUpdate);
   }

   public static EntryDetailsSoftwareUpdate copy$default(
      EntryDetailsSoftwareUpdate var0, Client var1, ServiceBookSwUpdateBike var2, ServiceBookSwUpdateReleaseSet var3, Boolean var4, int var5, Object var6
   ) {
      if ((var5 & 1) != 0) {
         var1 = var0.client;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.bike;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.releaseSet;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.isForcedUpdate;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "EntryDetailsSoftwareUpdate(client="
         + this.client
         + ", bike="
         + this.bike
         + ", releaseSet="
         + this.releaseSet
         + ", isForcedUpdate="
         + this.isForcedUpdate
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.client.hashCode();
      result = result * 31 + this.bike.hashCode();
      result = result * 31 + (this.releaseSet == null ? 0 : this.releaseSet.hashCode());
      return result * 31 + (this.isForcedUpdate == null ? 0 : this.isForcedUpdate.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EntryDetailsSoftwareUpdate var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.client, var2.client)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bike, var2.bike)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.releaseSet, var2.releaseSet) ? false : Intrinsics.areEqual(this.isForcedUpdate, var2.isForcedUpdate);
      }
   }
}
