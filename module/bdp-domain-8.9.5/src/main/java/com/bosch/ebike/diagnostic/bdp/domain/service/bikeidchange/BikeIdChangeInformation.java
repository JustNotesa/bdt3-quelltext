package com.bosch.ebike.diagnostic.bdp.domain.service.bikeidchange;

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DealerInformation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u00c6\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020\tH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010\u00a8\u0006$",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeInformation;",
         "",
         "bikeIdChangeResult",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeResult;",
         "odometerValue",
         "",
         "dealerInformation",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DealerInformation;",
         "oemBikeId",
         "",
         "brandId",
         "toolVersion",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeResult;JLcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DealerInformation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getBikeIdChangeResult",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeResult;",
         "getBrandId",
         "()Ljava/lang/String;",
         "getDealerInformation",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DealerInformation;",
         "getOdometerValue",
         "()J",
         "getOemBikeId",
         "getToolVersion",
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
         "bdp-domain"
   }
)
public final class BikeIdChangeInformation {
   @NotNull
   private final BikeIdChangeResult bikeIdChangeResult;
   private final long odometerValue;
   @NotNull
   private final DealerInformation dealerInformation;
   @Nullable
   private final String oemBikeId;
   @Nullable
   private final String brandId;
   @Nullable
   private final String toolVersion;

   public BikeIdChangeInformation(
      @NotNull BikeIdChangeResult bikeIdChangeResult,
      long odometerValue,
      @NotNull DealerInformation dealerInformation,
      @Nullable String oemBikeId,
      @Nullable String brandId,
      @Nullable String toolVersion
   ) {
      super();
      Intrinsics.checkNotNullParameter(bikeIdChangeResult, "bikeIdChangeResult");
      Intrinsics.checkNotNullParameter(dealerInformation, "dealerInformation");
      this.bikeIdChangeResult = bikeIdChangeResult;
      this.odometerValue = odometerValue;
      this.dealerInformation = dealerInformation;
      this.oemBikeId = oemBikeId;
      this.brandId = brandId;
      this.toolVersion = toolVersion;
   }

   @NotNull
   public final BikeIdChangeResult getBikeIdChangeResult() {
      return this.bikeIdChangeResult;
   }

   public final long getOdometerValue() {
      return this.odometerValue;
   }

   @NotNull
   public final DealerInformation getDealerInformation() {
      return this.dealerInformation;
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
   public final String getToolVersion() {
      return this.toolVersion;
   }

   @NotNull
   public final BikeIdChangeResult component1() {
      return this.bikeIdChangeResult;
   }

   public final long component2() {
      return this.odometerValue;
   }

   @NotNull
   public final DealerInformation component3() {
      return this.dealerInformation;
   }

   @Nullable
   public final String component4() {
      return this.oemBikeId;
   }

   @Nullable
   public final String component5() {
      return this.brandId;
   }

   @Nullable
   public final String component6() {
      return this.toolVersion;
   }

   @NotNull
   public final BikeIdChangeInformation copy(
      @NotNull BikeIdChangeResult bikeIdChangeResult,
      long odometerValue,
      @NotNull DealerInformation dealerInformation,
      @Nullable String oemBikeId,
      @Nullable String brandId,
      @Nullable String toolVersion
   ) {
      Intrinsics.checkNotNullParameter(bikeIdChangeResult, "bikeIdChangeResult");
      Intrinsics.checkNotNullParameter(dealerInformation, "dealerInformation");
      return new BikeIdChangeInformation(bikeIdChangeResult, odometerValue, dealerInformation, oemBikeId, brandId, toolVersion);
   }

   public static BikeIdChangeInformation copy$default(
      BikeIdChangeInformation this$0, BikeIdChangeResult bikeIdChangeResult, long odometerValue, DealerInformation dealerInformation, String oemBikeId, String brandId, String toolVersion, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         bikeIdChangeResult = this$0.bikeIdChangeResult;
      }

      if ((mask & 2) != 0) {
         odometerValue = this$0.odometerValue;
      }

      if ((mask & 4) != 0) {
         dealerInformation = this$0.dealerInformation;
      }

      if ((mask & 8) != 0) {
         oemBikeId = this$0.oemBikeId;
      }

      if ((mask & 16) != 0) {
         brandId = this$0.brandId;
      }

      if ((mask & 32) != 0) {
         toolVersion = this$0.toolVersion;
      }

      return this$0.copy(bikeIdChangeResult, odometerValue, dealerInformation, oemBikeId, brandId, toolVersion);
   }

   @NotNull
   @Override
   public String toString() {
      return "BikeIdChangeInformation(bikeIdChangeResult="
         + this.bikeIdChangeResult
         + ", odometerValue="
         + this.odometerValue
         + ", dealerInformation="
         + this.dealerInformation
         + ", oemBikeId="
         + this.oemBikeId
         + ", brandId="
         + this.brandId
         + ", toolVersion="
         + this.toolVersion
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.bikeIdChangeResult.hashCode();
      result = result * 31 + Long.hashCode(this.odometerValue);
      result = result * 31 + this.dealerInformation.hashCode();
      result = result * 31 + (this.oemBikeId == null ? 0 : this.oemBikeId.hashCode());
      result = result * 31 + (this.brandId == null ? 0 : this.brandId.hashCode());
      return result * 31 + (this.toolVersion == null ? 0 : this.toolVersion.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BikeIdChangeInformation otherBikeIdChangeInformation)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bikeIdChangeResult, otherBikeIdChangeInformation.bikeIdChangeResult)) {
         return false;
      } else if (this.odometerValue != otherBikeIdChangeInformation.odometerValue) {
         return false;
      } else if (!Intrinsics.areEqual(this.dealerInformation, otherBikeIdChangeInformation.dealerInformation)) {
         return false;
      } else if (!Intrinsics.areEqual(this.oemBikeId, otherBikeIdChangeInformation.oemBikeId)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.brandId, otherBikeIdChangeInformation.brandId) ? false : Intrinsics.areEqual(this.toolVersion, otherBikeIdChangeInformation.toolVersion);
      }
   }
}
