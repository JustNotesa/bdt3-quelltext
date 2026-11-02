package com.bosch.ebike.diagnostic.data.softwareupdate;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u000fJJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateBikeInfo;",
         "",
         "systemId",
         "Ljava/util/UUID;",
         "oemBikeId",
         "",
         "brand",
         "bikeCategory",
         "odometer",
         "",
         "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V",
         "getBikeCategory",
         "()Ljava/lang/String;",
         "getBrand",
         "getOdometer",
         "()Ljava/lang/Long;",
         "Ljava/lang/Long;",
         "getOemBikeId",
         "getSystemId",
         "()Ljava/util/UUID;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateBikeInfo;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "domain-bike"
   }
)
public final class SoftwareUpdateBikeInfo {
   @Nullable
   private final UUID systemId;
   @Nullable
   private final String oemBikeId;
   @Nullable
   private final String brand;
   @Nullable
   private final String bikeCategory;
   @Nullable
   private final Long odometer;

   public SoftwareUpdateBikeInfo(
      @Nullable UUID systemId, @Nullable String oemBikeId, @Nullable String brand, @Nullable String bikeCategory, @Nullable Long odometer
   ) {
      this.systemId = systemId;
      this.oemBikeId = oemBikeId;
      this.brand = brand;
      this.bikeCategory = bikeCategory;
      this.odometer = odometer;
   }

   @Nullable
   public final UUID getSystemId() {
      return this.systemId;
   }

   @Nullable
   public final String getOemBikeId() {
      return this.oemBikeId;
   }

   @Nullable
   public final String getBrand() {
      return this.brand;
   }

   @Nullable
   public final String getBikeCategory() {
      return this.bikeCategory;
   }

   @Nullable
   public final Long getOdometer() {
      return this.odometer;
   }

   @Nullable
   public final UUID component1() {
      return this.systemId;
   }

   @Nullable
   public final String component2() {
      return this.oemBikeId;
   }

   @Nullable
   public final String component3() {
      return this.brand;
   }

   @Nullable
   public final String component4() {
      return this.bikeCategory;
   }

   @Nullable
   public final Long component5() {
      return this.odometer;
   }

   @NotNull
   public final SoftwareUpdateBikeInfo copy(
      @Nullable UUID systemId, @Nullable String oemBikeId, @Nullable String brand, @Nullable String bikeCategory, @Nullable Long odometer
   ) {
      return new SoftwareUpdateBikeInfo(systemId, oemBikeId, brand, bikeCategory, odometer);
   }

   public static SoftwareUpdateBikeInfo copy$default(
      SoftwareUpdateBikeInfo self, UUID systemId, String oemBikeId, String brand, String bikeCategory, Long odometer, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         systemId = self.systemId;
      }

      if ((mask & 2) != 0) {
         oemBikeId = self.oemBikeId;
      }

      if ((mask & 4) != 0) {
         brand = self.brand;
      }

      if ((mask & 8) != 0) {
         bikeCategory = self.bikeCategory;
      }

      if ((mask & 16) != 0) {
         odometer = self.odometer;
      }

      return self.copy(systemId, oemBikeId, brand, bikeCategory, odometer);
   }

   @NotNull
   @Override
   public String toString() {
      return "SoftwareUpdateBikeInfo(systemId="
         + this.systemId
         + ", oemBikeId="
         + this.oemBikeId
         + ", brand="
         + this.brand
         + ", bikeCategory="
         + this.bikeCategory
         + ", odometer="
         + this.odometer
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.systemId == null ? 0 : this.systemId.hashCode();
      result = result * 31 + (this.oemBikeId == null ? 0 : this.oemBikeId.hashCode());
      result = result * 31 + (this.brand == null ? 0 : this.brand.hashCode());
      result = result * 31 + (this.bikeCategory == null ? 0 : this.bikeCategory.hashCode());
      return result * 31 + (this.odometer == null ? 0 : this.odometer.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoftwareUpdateBikeInfo otherBikeInfo)) {
         return false;
      } else if (!Intrinsics.areEqual(this.systemId, otherBikeInfo.systemId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.oemBikeId, otherBikeInfo.oemBikeId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.brand, otherBikeInfo.brand)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.bikeCategory, otherBikeInfo.bikeCategory) ? false : Intrinsics.areEqual(this.odometer, otherBikeInfo.odometer);
      }
   }
}
