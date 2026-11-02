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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/BikeInformation;",
         "",
         "oemBikeId",
         "",
         "brandId",
         "(Ljava/lang/String;Ljava/lang/String;)V",
         "getBrandId",
         "()Ljava/lang/String;",
         "getOemBikeId",
         "component1",
         "component2",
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
public final class BikeInformation {
   @Nullable
   private final String oemBikeId;
   @Nullable
   private final String brandId;

   public BikeInformation(@Json(name = "oemBikeId") @Nullable String oemBikeId, @Json(name = "brandId") @Nullable String brandId) {
      this.oemBikeId = oemBikeId;
      this.brandId = brandId;
   }

   public BikeInformation(String oemBikeId, String brandId, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : oemBikeId), ((mask & 2) != 0 ? null : brandId));
   }

   @Nullable
   public final String getOemBikeId() {
      return this.oemBikeId;
   }

   @Nullable
   public final String getBrandId() {
      return this.brandId;
   }

   @Nullable
   public final String component1() {
      return this.oemBikeId;
   }

   @Nullable
   public final String component2() {
      return this.brandId;
   }

   @NotNull
   public final BikeInformation copy(@Json(name = "oemBikeId") @Nullable String oemBikeId, @Json(name = "brandId") @Nullable String brandId) {
      return new BikeInformation(oemBikeId, brandId);
   }

   public static BikeInformation copy$default(BikeInformation instance, String oemBikeId, String brandId, int mask, Object marker) {
      if ((mask & 1) != 0) {
         oemBikeId = instance.oemBikeId;
      }

      if ((mask & 2) != 0) {
         brandId = instance.brandId;
      }

      return instance.copy(oemBikeId, brandId);
   }

   @NotNull
   @Override
   public String toString() {
      return "BikeInformation(oemBikeId=" + this.oemBikeId + ", brandId=" + this.brandId + ")";
   }

   @Override
   public int hashCode() {
      int result = this.oemBikeId == null ? 0 : this.oemBikeId.hashCode();
      return result * 31 + (this.brandId == null ? 0 : this.brandId.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BikeInformation otherBikeInformation)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.oemBikeId, otherBikeInformation.oemBikeId) ? false : Intrinsics.areEqual(this.brandId, otherBikeInformation.brandId);
      }
   }

   public BikeInformation() {
      this(null, null, 3, null);
   }
}
