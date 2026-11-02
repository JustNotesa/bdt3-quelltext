package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u00c6\u0003JW\u0010 \u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006'",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateBike;",
         "",
         "brandId",
         "",
         "oemBikeId",
         "bikeId",
         "Ljava/util/UUID;",
         "bikeCategory",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/BikeCategory;",
         "updatedApplications",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateBikeUpdatedApplications;",
         "updatedComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateBikeUpdatedComponents;",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/BikeCategory;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateBikeUpdatedApplications;Ljava/util/List;)V",
         "getBikeCategory",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/BikeCategory;",
         "getBikeId",
         "()Ljava/util/UUID;",
         "getBrandId",
         "()Ljava/lang/String;",
         "getOemBikeId",
         "getUpdatedApplications",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateBikeUpdatedApplications;",
         "getUpdatedComponents",
         "()Ljava/util/List;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-digital-service-book-client"
   }
)
public final class ServiceBookSwUpdateBike {
   @Nullable
   private final String brandId;
   @Nullable
   private final String oemBikeId;
   @Nullable
   private final UUID bikeId;
   @Nullable
   private final BikeCategory bikeCategory;
   @Nullable
   private final ServiceBookSwUpdateBikeUpdatedApplications updatedApplications;
   @Nullable
   private final List<ServiceBookSwUpdateBikeUpdatedComponents> updatedComponents;

   public ServiceBookSwUpdateBike(
      @Json(name = "brandId") @Nullable String brandId,
      @Json(name = "oemBikeId") @Nullable String oemBikeId,
      @Json(name = "bikeId") @Nullable UUID bikeId,
      @Json(name = "bikeCategory") @Nullable BikeCategory bikeCategory,
      @Json(name = "updatedApplications") @Nullable ServiceBookSwUpdateBikeUpdatedApplications updatedApplications,
      @Json(name = "updatedComponents") @Nullable List<ServiceBookSwUpdateBikeUpdatedComponents> updatedComponents
   ) {
      this.brandId = brandId;
      this.oemBikeId = oemBikeId;
      this.bikeId = bikeId;
      this.bikeCategory = bikeCategory;
      this.updatedApplications = updatedApplications;
      this.updatedComponents = updatedComponents;
   }

   public ServiceBookSwUpdateBike(
      String brandId,
      String oemBikeId,
      UUID bikeId,
      BikeCategory bikeCategory,
      ServiceBookSwUpdateBikeUpdatedApplications updatedApplications,
      List updatedComponents,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(((mask & 1) != 0 ? null : brandId), ((mask & 2) != 0 ? null : oemBikeId), ((mask & 4) != 0 ? null : bikeId), ((mask & 8) != 0 ? null : bikeCategory), ((mask & 16) != 0 ? null : updatedApplications), ((mask & 32) != 0 ? null : updatedComponents));
   }

   @Nullable
   public final String getBrandId() {
      return this.brandId;
   }

   @Nullable
   public final String getOemBikeId() {
      return this.oemBikeId;
   }

   @Nullable
   public final UUID getBikeId() {
      return this.bikeId;
   }

   @Nullable
   public final BikeCategory getBikeCategory() {
      return this.bikeCategory;
   }

   @Nullable
   public final ServiceBookSwUpdateBikeUpdatedApplications getUpdatedApplications() {
      return this.updatedApplications;
   }

   @Nullable
   public final List<ServiceBookSwUpdateBikeUpdatedComponents> getUpdatedComponents() {
      return this.updatedComponents;
   }

   @Nullable
   public final String component1() {
      return this.brandId;
   }

   @Nullable
   public final String component2() {
      return this.oemBikeId;
   }

   @Nullable
   public final UUID component3() {
      return this.bikeId;
   }

   @Nullable
   public final BikeCategory component4() {
      return this.bikeCategory;
   }

   @Nullable
   public final ServiceBookSwUpdateBikeUpdatedApplications component5() {
      return this.updatedApplications;
   }

   @Nullable
   public final List<ServiceBookSwUpdateBikeUpdatedComponents> component6() {
      return this.updatedComponents;
   }

   @NotNull
   public final ServiceBookSwUpdateBike copy(
      @Json(name = "brandId") @Nullable String brandId,
      @Json(name = "oemBikeId") @Nullable String oemBikeId,
      @Json(name = "bikeId") @Nullable UUID bikeId,
      @Json(name = "bikeCategory") @Nullable BikeCategory bikeCategory,
      @Json(name = "updatedApplications") @Nullable ServiceBookSwUpdateBikeUpdatedApplications updatedApplications,
      @Json(name = "updatedComponents") @Nullable List<ServiceBookSwUpdateBikeUpdatedComponents> updatedComponents
   ) {
      return new ServiceBookSwUpdateBike(brandId, oemBikeId, bikeId, bikeCategory, updatedApplications, updatedComponents);
   }

   public static ServiceBookSwUpdateBike copy$default(
      ServiceBookSwUpdateBike instance,
      String brandId,
      String oemBikeId,
      UUID bikeId,
      BikeCategory bikeCategory,
      ServiceBookSwUpdateBikeUpdatedApplications updatedApplications,
      List updatedComponents,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         brandId = instance.brandId;
      }

      if ((mask & 2) != 0) {
         oemBikeId = instance.oemBikeId;
      }

      if ((mask & 4) != 0) {
         bikeId = instance.bikeId;
      }

      if ((mask & 8) != 0) {
         bikeCategory = instance.bikeCategory;
      }

      if ((mask & 16) != 0) {
         updatedApplications = instance.updatedApplications;
      }

      if ((mask & 32) != 0) {
         updatedComponents = instance.updatedComponents;
      }

      return instance.copy(brandId, oemBikeId, bikeId, bikeCategory, updatedApplications, updatedComponents);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServiceBookSwUpdateBike(brandId="
         + this.brandId
         + ", oemBikeId="
         + this.oemBikeId
         + ", bikeId="
         + this.bikeId
         + ", bikeCategory="
         + this.bikeCategory
         + ", updatedApplications="
         + this.updatedApplications
         + ", updatedComponents="
         + this.updatedComponents
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.brandId == null ? 0 : this.brandId.hashCode();
      result = result * 31 + (this.oemBikeId == null ? 0 : this.oemBikeId.hashCode());
      result = result * 31 + (this.bikeId == null ? 0 : this.bikeId.hashCode());
      result = result * 31 + (this.bikeCategory == null ? 0 : this.bikeCategory.hashCode());
      result = result * 31 + (this.updatedApplications == null ? 0 : this.updatedApplications.hashCode());
      return result * 31 + (this.updatedComponents == null ? 0 : this.updatedComponents.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServiceBookSwUpdateBike otherBike)) {
         return false;
      } else if (!Intrinsics.areEqual(this.brandId, otherBike.brandId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.oemBikeId, otherBike.oemBikeId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bikeId, otherBike.bikeId)) {
         return false;
      } else if (this.bikeCategory != otherBike.bikeCategory) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.updatedApplications, otherBike.updatedApplications)
            ? false
            : Intrinsics.areEqual(this.updatedComponents, otherBike.updatedComponents);
      }
   }

   public ServiceBookSwUpdateBike() {
      this(null, null, null, null, null, null, 63, null);
   }
}
