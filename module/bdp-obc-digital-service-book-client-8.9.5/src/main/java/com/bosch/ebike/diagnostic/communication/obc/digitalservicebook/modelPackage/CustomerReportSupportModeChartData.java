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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J>\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0006H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportSupportModeChartData;",
         "",
         "distanceValue",
         "",
         "energyValue",
         "displayName",
         "",
         "tooltipName",
         "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V",
         "getDisplayName",
         "()Ljava/lang/String;",
         "getDistanceValue",
         "()Ljava/lang/Integer;",
         "Ljava/lang/Integer;",
         "getEnergyValue",
         "getTooltipName",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportSupportModeChartData;",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "bdp-obc-digital-service-book-client"
   }
)
public final class CustomerReportSupportModeChartData {
   @Nullable
   private final Integer distanceValue;
   @Nullable
   private final Integer energyValue;
   @Nullable
   private final String displayName;
   @Nullable
   private final String tooltipName;

   public CustomerReportSupportModeChartData(
      @Json(name = "distanceValue") @Nullable Integer distanceValue,
      @Json(name = "energyValue") @Nullable Integer energyValue,
      @Json(name = "displayName") @Nullable String displayName,
      @Json(name = "tooltipName") @Nullable String tooltipName
   ) {
      this.distanceValue = distanceValue;
      this.energyValue = energyValue;
      this.displayName = displayName;
      this.tooltipName = tooltipName;
   }

   public CustomerReportSupportModeChartData(Integer distanceValue, Integer energyValue, String displayName, String tooltipName, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : distanceValue), ((mask & 2) != 0 ? null : energyValue), ((mask & 4) != 0 ? null : displayName), ((mask & 8) != 0 ? null : tooltipName));
   }

   @Nullable
   public final Integer getDistanceValue() {
      return this.distanceValue;
   }

   @Nullable
   public final Integer getEnergyValue() {
      return this.energyValue;
   }

   @Nullable
   public final String getDisplayName() {
      return this.displayName;
   }

   @Nullable
   public final String getTooltipName() {
      return this.tooltipName;
   }

   @Nullable
   public final Integer component1() {
      return this.distanceValue;
   }

   @Nullable
   public final Integer component2() {
      return this.energyValue;
   }

   @Nullable
   public final String component3() {
      return this.displayName;
   }

   @Nullable
   public final String component4() {
      return this.tooltipName;
   }

   @NotNull
   public final CustomerReportSupportModeChartData copy(
      @Json(name = "distanceValue") @Nullable Integer distanceValue,
      @Json(name = "energyValue") @Nullable Integer energyValue,
      @Json(name = "displayName") @Nullable String displayName,
      @Json(name = "tooltipName") @Nullable String tooltipName
   ) {
      return new CustomerReportSupportModeChartData(distanceValue, energyValue, displayName, tooltipName);
   }

   public static CustomerReportSupportModeChartData copy$default(
      CustomerReportSupportModeChartData instance, Integer distanceValue, Integer energyValue, String displayName, String tooltipName, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         distanceValue = instance.distanceValue;
      }

      if ((mask & 2) != 0) {
         energyValue = instance.energyValue;
      }

      if ((mask & 4) != 0) {
         displayName = instance.displayName;
      }

      if ((mask & 8) != 0) {
         tooltipName = instance.tooltipName;
      }

      return instance.copy(distanceValue, energyValue, displayName, tooltipName);
   }

   @NotNull
   @Override
   public String toString() {
      return "CustomerReportSupportModeChartData(distanceValue="
         + this.distanceValue
         + ", energyValue="
         + this.energyValue
         + ", displayName="
         + this.displayName
         + ", tooltipName="
         + this.tooltipName
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.distanceValue == null ? 0 : this.distanceValue.hashCode();
      result = result * 31 + (this.energyValue == null ? 0 : this.energyValue.hashCode());
      result = result * 31 + (this.displayName == null ? 0 : this.displayName.hashCode());
      return result * 31 + (this.tooltipName == null ? 0 : this.tooltipName.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CustomerReportSupportModeChartData otherChartData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.distanceValue, otherChartData.distanceValue)) {
         return false;
      } else if (!Intrinsics.areEqual(this.energyValue, otherChartData.energyValue)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.displayName, otherChartData.displayName) ? false : Intrinsics.areEqual(this.tooltipName, otherChartData.tooltipName);
      }
   }

   public CustomerReportSupportModeChartData() {
      this(null, null, null, null, 15, null);
   }
}
