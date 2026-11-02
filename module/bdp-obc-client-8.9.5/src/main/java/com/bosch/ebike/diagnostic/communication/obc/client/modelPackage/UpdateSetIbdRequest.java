package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\fH\u00c6\u0003JI\u0010\u001d\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020\bH\u00d6\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006$",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequest;",
         "",
         "components",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestComponents;",
         "client",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/Client;",
         "brandId",
         "",
         "bikeCategory",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/BikeCategory;",
         "applications",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplications;",
         "(Ljava/util/List;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/Client;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/BikeCategory;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplications;)V",
         "getApplications",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplications;",
         "getBikeCategory",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/BikeCategory;",
         "getBrandId",
         "()Ljava/lang/String;",
         "getClient",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/Client;",
         "getComponents",
         "()Ljava/util/List;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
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
public final class UpdateSetIbdRequest {
   @NotNull
   private final List<UpdateSetIbdRequestComponents> components;
   @Nullable
   private final Client client;
   @Nullable
   private final String brandId;
   @Nullable
   private final BikeCategory bikeCategory;
   @Nullable
   private final UpdateSetIbdRequestApplications applications;

   public UpdateSetIbdRequest(
      @Json(name = "components") @NotNull List<UpdateSetIbdRequestComponents> components,
      @Json(name = "client") @Nullable Client client,
      @Json(name = "brandId") @Nullable String brandId,
      @Json(name = "bikeCategory") @Nullable BikeCategory bikeCategory,
      @Json(name = "applications") @Nullable UpdateSetIbdRequestApplications applications
   ) {
      super();
      Intrinsics.checkNotNullParameter(components, "components");
      this.components = components;
      this.client = client;
      this.brandId = brandId;
      this.bikeCategory = bikeCategory;
      this.applications = applications;
   }

   public UpdateSetIbdRequest(
      List components,
      Client client,
      String brandId,
      BikeCategory bikeCategory,
      UpdateSetIbdRequestApplications applications,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         components,
         (Client)((mask & 2) != 0 ? null : client),
         (String)((mask & 4) != 0 ? null : brandId),
         (BikeCategory)((mask & 8) != 0 ? null : bikeCategory),
         (UpdateSetIbdRequestApplications)((mask & 16) != 0 ? null : applications)
      );
   }

   @NotNull
   public final List<UpdateSetIbdRequestComponents> getComponents() {
      return this.components;
   }

   @Nullable
   public final Client getClient() {
      return this.client;
   }

   @Nullable
   public final String getBrandId() {
      return this.brandId;
   }

   @Nullable
   public final BikeCategory getBikeCategory() {
      return this.bikeCategory;
   }

   @Nullable
   public final UpdateSetIbdRequestApplications getApplications() {
      return this.applications;
   }

   @NotNull
   public final List<UpdateSetIbdRequestComponents> component1() {
      return this.components;
   }

   @Nullable
   public final Client component2() {
      return this.client;
   }

   @Nullable
   public final String component3() {
      return this.brandId;
   }

   @Nullable
   public final BikeCategory component4() {
      return this.bikeCategory;
   }

   @Nullable
   public final UpdateSetIbdRequestApplications component5() {
      return this.applications;
   }

   @NotNull
   public final UpdateSetIbdRequest copy(
      @Json(name = "components") @NotNull List<UpdateSetIbdRequestComponents> components,
      @Json(name = "client") @Nullable Client client,
      @Json(name = "brandId") @Nullable String brandId,
      @Json(name = "bikeCategory") @Nullable BikeCategory bikeCategory,
      @Json(name = "applications") @Nullable UpdateSetIbdRequestApplications applications
   ) {
      Intrinsics.checkNotNullParameter(components, "components");
      return new UpdateSetIbdRequest(components, client, brandId, bikeCategory, applications);
   }

   public static UpdateSetIbdRequest copy$default(
      UpdateSetIbdRequest self,
      List components,
      Client client,
      String brandId,
      BikeCategory bikeCategory,
      UpdateSetIbdRequestApplications applications,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         components = self.components;
      }

      if ((mask & 2) != 0) {
         client = self.client;
      }

      if ((mask & 4) != 0) {
         brandId = self.brandId;
      }

      if ((mask & 8) != 0) {
         bikeCategory = self.bikeCategory;
      }

      if ((mask & 16) != 0) {
         applications = self.applications;
      }

      return self.copy(components, client, brandId, bikeCategory, applications);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetIbdRequest(components="
         + this.components
         + ", client="
         + this.client
         + ", brandId="
         + this.brandId
         + ", bikeCategory="
         + this.bikeCategory
         + ", applications="
         + this.applications
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.components.hashCode();
      result = result * 31 + (this.client == null ? 0 : this.client.hashCode());
      result = result * 31 + (this.brandId == null ? 0 : this.brandId.hashCode());
      result = result * 31 + (this.bikeCategory == null ? 0 : this.bikeCategory.hashCode());
      return result * 31 + (this.applications == null ? 0 : this.applications.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetIbdRequest otherUpdateSetIbdRequest)) {
         return false;
      } else if (!Intrinsics.areEqual(this.components, otherUpdateSetIbdRequest.components)) {
         return false;
      } else if (!Intrinsics.areEqual(this.client, otherUpdateSetIbdRequest.client)) {
         return false;
      } else if (!Intrinsics.areEqual(this.brandId, otherUpdateSetIbdRequest.brandId)) {
         return false;
      } else {
         return this.bikeCategory != otherUpdateSetIbdRequest.bikeCategory
            ? false
            : Intrinsics.areEqual(this.applications, otherUpdateSetIbdRequest.applications);
      }
   }
}
