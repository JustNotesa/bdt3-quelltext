package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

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
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u00c6\u0003J9\u0010\u0012\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\bH\u00d6\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportStatistics;",
         "",
         "chartData",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportSupportModeChartData;",
         "datapointValues",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportDataPointValue;",
         "encodedChartImage",
         "",
         "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V",
         "getChartData",
         "()Ljava/util/List;",
         "getDatapointValues",
         "getEncodedChartImage",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "component3",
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
public final class CustomerReportStatistics {
   @Nullable
   private final List<CustomerReportSupportModeChartData> chartData;
   @Nullable
   private final List<CustomerReportDataPointValue> datapointValues;
   @Nullable
   private final String encodedChartImage;

   public CustomerReportStatistics(
      @Json(name = "chartData") @Nullable List<CustomerReportSupportModeChartData> chartData,
      @Json(name = "datapointValues") @Nullable List<CustomerReportDataPointValue> datapointValues,
      @Json(name = "encodedChartImage") @Nullable String encodedChartImage
   ) {
      this.chartData = chartData;
      this.datapointValues = datapointValues;
      this.encodedChartImage = encodedChartImage;
   }

   public CustomerReportStatistics(List chartData, List datapointValues, String encodedChartImage, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : chartData), ((mask & 2) != 0 ? null : datapointValues), ((mask & 4) != 0 ? null : encodedChartImage));
   }

   @Nullable
   public final List<CustomerReportSupportModeChartData> getChartData() {
      return this.chartData;
   }

   @Nullable
   public final List<CustomerReportDataPointValue> getDatapointValues() {
      return this.datapointValues;
   }

   @Nullable
   public final String getEncodedChartImage() {
      return this.encodedChartImage;
   }

   @Nullable
   public final List<CustomerReportSupportModeChartData> component1() {
      return this.chartData;
   }

   @Nullable
   public final List<CustomerReportDataPointValue> component2() {
      return this.datapointValues;
   }

   @Nullable
   public final String component3() {
      return this.encodedChartImage;
   }

   @NotNull
   public final CustomerReportStatistics copy(
      @Json(name = "chartData") @Nullable List<CustomerReportSupportModeChartData> chartData,
      @Json(name = "datapointValues") @Nullable List<CustomerReportDataPointValue> datapointValues,
      @Json(name = "encodedChartImage") @Nullable String encodedChartImage
   ) {
      return new CustomerReportStatistics(chartData, datapointValues, encodedChartImage);
   }

   public static CustomerReportStatistics copy$default(CustomerReportStatistics instance, List chartData, List datapointValues, String encodedChartImage, int mask, Object marker) {
      if ((mask & 1) != 0) {
         chartData = instance.chartData;
      }

      if ((mask & 2) != 0) {
         datapointValues = instance.datapointValues;
      }

      if ((mask & 4) != 0) {
         encodedChartImage = instance.encodedChartImage;
      }

      return instance.copy(chartData, datapointValues, encodedChartImage);
   }

   @NotNull
   @Override
   public String toString() {
      return "CustomerReportStatistics(chartData="
         + this.chartData
         + ", datapointValues="
         + this.datapointValues
         + ", encodedChartImage="
         + this.encodedChartImage
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.chartData == null ? 0 : this.chartData.hashCode();
      result = result * 31 + (this.datapointValues == null ? 0 : this.datapointValues.hashCode());
      return result * 31 + (this.encodedChartImage == null ? 0 : this.encodedChartImage.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CustomerReportStatistics otherStatistics)) {
         return false;
      } else if (!Intrinsics.areEqual(this.chartData, otherStatistics.chartData)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.datapointValues, otherStatistics.datapointValues) ? false : Intrinsics.areEqual(this.encodedChartImage, otherStatistics.encodedChartImage);
      }
   }

   public CustomerReportStatistics() {
      this(null, null, null, 7, null);
   }
}
