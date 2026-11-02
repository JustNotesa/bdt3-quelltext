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
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\tH\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J=\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u000bH\u00d6\u0001R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/UpdateBikeIdRequestBodyData;",
         "",
         "bikeIdChange",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsBikeIdChange;",
         "odometerValue",
         "",
         "ibd",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordIbd;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/BikeInformation;",
         "toolVersion",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsBikeIdChange;JLcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordIbd;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/BikeInformation;Ljava/lang/String;)V",
         "getBike",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/BikeInformation;",
         "getBikeIdChange",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsBikeIdChange;",
         "getIbd",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordIbd;",
         "getOdometerValue",
         "()J",
         "getToolVersion",
         "()Ljava/lang/String;",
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
         "bdp-obc-digital-service-book-client"
   }
)
public final class UpdateBikeIdRequestBodyData {
   @NotNull
   private final EntryDetailsBikeIdChange bikeIdChange;
   private final long odometerValue;
   @NotNull
   private final ServiceRecordIbd ibd;
   @NotNull
   private final BikeInformation bike;
   @Nullable
   private final String toolVersion;

   public UpdateBikeIdRequestBodyData(
      @Json(name = "bikeIdChange") @NotNull EntryDetailsBikeIdChange bikeIdChange,
      @Json(name = "odometerValue") long odometerValue,
      @Json(name = "ibd") @NotNull ServiceRecordIbd ibd,
      @Json(name = "bike") @NotNull BikeInformation bike,
      @Json(name = "toolVersion") @Nullable String toolVersion
   ) {
      super();
      Intrinsics.checkNotNullParameter(bikeIdChange, "bikeIdChange");
      Intrinsics.checkNotNullParameter(ibd, "ibd");
      Intrinsics.checkNotNullParameter(bike, "bike");
      this.bikeIdChange = bikeIdChange;
      this.odometerValue = odometerValue;
      this.ibd = ibd;
      this.bike = bike;
      this.toolVersion = toolVersion;
   }

   public UpdateBikeIdRequestBodyData(
      EntryDetailsBikeIdChange bikeIdChange, long odometerValue, ServiceRecordIbd ibd, BikeInformation bike, String toolVersion, int mask, DefaultConstructorMarker marker
   ) {
      this(bikeIdChange, odometerValue, ibd, bike, ((mask & 16) != 0 ? null : toolVersion));
   }

   @NotNull
   public final EntryDetailsBikeIdChange getBikeIdChange() {
      return this.bikeIdChange;
   }

   public final long getOdometerValue() {
      return this.odometerValue;
   }

   @NotNull
   public final ServiceRecordIbd getIbd() {
      return this.ibd;
   }

   @NotNull
   public final BikeInformation getBike() {
      return this.bike;
   }

   @Nullable
   public final String getToolVersion() {
      return this.toolVersion;
   }

   @NotNull
   public final EntryDetailsBikeIdChange component1() {
      return this.bikeIdChange;
   }

   public final long component2() {
      return this.odometerValue;
   }

   @NotNull
   public final ServiceRecordIbd component3() {
      return this.ibd;
   }

   @NotNull
   public final BikeInformation component4() {
      return this.bike;
   }

   @Nullable
   public final String component5() {
      return this.toolVersion;
   }

   @NotNull
   public final UpdateBikeIdRequestBodyData copy(
      @Json(name = "bikeIdChange") @NotNull EntryDetailsBikeIdChange bikeIdChange,
      @Json(name = "odometerValue") long odometerValue,
      @Json(name = "ibd") @NotNull ServiceRecordIbd ibd,
      @Json(name = "bike") @NotNull BikeInformation bike,
      @Json(name = "toolVersion") @Nullable String toolVersion
   ) {
      Intrinsics.checkNotNullParameter(bikeIdChange, "bikeIdChange");
      Intrinsics.checkNotNullParameter(ibd, "ibd");
      Intrinsics.checkNotNullParameter(bike, "bike");
      return new UpdateBikeIdRequestBodyData(bikeIdChange, odometerValue, ibd, bike, toolVersion);
   }

   public static UpdateBikeIdRequestBodyData copy$default(
      UpdateBikeIdRequestBodyData instance,
      EntryDetailsBikeIdChange bikeIdChange,
      long odometerValue,
      ServiceRecordIbd ibd,
      BikeInformation bike,
      String toolVersion,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         bikeIdChange = instance.bikeIdChange;
      }

      if ((mask & 2) != 0) {
         odometerValue = instance.odometerValue;
      }

      if ((mask & 4) != 0) {
         ibd = instance.ibd;
      }

      if ((mask & 8) != 0) {
         bike = instance.bike;
      }

      if ((mask & 16) != 0) {
         toolVersion = instance.toolVersion;
      }

      return instance.copy(bikeIdChange, odometerValue, ibd, bike, toolVersion);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateBikeIdRequestBodyData(bikeIdChange="
         + this.bikeIdChange
         + ", odometerValue="
         + this.odometerValue
         + ", ibd="
         + this.ibd
         + ", bike="
         + this.bike
         + ", toolVersion="
         + this.toolVersion
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.bikeIdChange.hashCode();
      result = result * 31 + Long.hashCode(this.odometerValue);
      result = result * 31 + this.ibd.hashCode();
      result = result * 31 + this.bike.hashCode();
      return result * 31 + (this.toolVersion == null ? 0 : this.toolVersion.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateBikeIdRequestBodyData otherUpdateBikeIdRequestBodyData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bikeIdChange, otherUpdateBikeIdRequestBodyData.bikeIdChange)) {
         return false;
      } else if (this.odometerValue != otherUpdateBikeIdRequestBodyData.odometerValue) {
         return false;
      } else if (!Intrinsics.areEqual(this.ibd, otherUpdateBikeIdRequestBodyData.ibd)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.bike, otherUpdateBikeIdRequestBodyData.bike) ? false : Intrinsics.areEqual(this.toolVersion, otherUpdateBikeIdRequestBodyData.toolVersion);
      }
   }
}
