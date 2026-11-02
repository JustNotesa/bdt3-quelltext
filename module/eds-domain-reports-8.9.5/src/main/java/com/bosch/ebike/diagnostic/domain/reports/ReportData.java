package com.bosch.ebike.diagnostic.domain.reports;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsData;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0010\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u00a2\u0006\u0002\u0010\u0013J\u0013\u0010!\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\u0013\u0010(\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\u00c6\u0003J\u0085\u0001\u0010)\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0012\b\u0002\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\u00c6\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020.H\u00d6\u0001J\t\u0010/\u001a\u000200H\u00d6\u0001R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u001b\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015\u00a8\u00061",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
         "",
         "systemDataList",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "componentDataList",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportComponentData;",
         "assistModes",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
         "generalStatistics",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
         "rideStatistics",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;",
         "assistModeChart",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
         "assistModeConfiguration",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;",
         "dependencyList",
         "(Ljava/util/List;Ljava/util/List;Ljava/util/Set;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;Ljava/util/List;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;Ljava/util/List;)V",
         "getAssistModeChart",
         "()Ljava/util/List;",
         "getAssistModeConfiguration",
         "()Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;",
         "getAssistModes",
         "()Ljava/util/Set;",
         "getComponentDataList",
         "getDependencyList",
         "getGeneralStatistics",
         "()Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
         "getRideStatistics",
         "()Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;",
         "getSystemDataList",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-reports"
   }
)
public final class ReportData {
   @NotNull
   private final List<DiagnosticDetail<?>> systemDataList;
   @NotNull
   private final List<ReportComponentData> componentDataList;
   @NotNull
   private final Set<IbdAssistMode> assistModes;
   @Nullable
   private final GeneralStatisticsData generalStatistics;
   @Nullable
   private final RideStatisticsData rideStatistics;
   @NotNull
   private final List<AssistModeChartData> assistModeChart;
   @Nullable
   private final AssistModeConfiguration assistModeConfiguration;
   @NotNull
   private final List<DiagnosticDetail<?>> dependencyList;

   public ReportData(
      @NotNull List<? extends DiagnosticDetail<?>> systemDataList,
      @NotNull List<ReportComponentData> componentDataList,
      @NotNull Set<IbdAssistMode> assistModes,
      @Nullable GeneralStatisticsData generalStatistics,
      @Nullable RideStatisticsData rideStatistics,
      @NotNull List<? extends AssistModeChartData> assistModeChart,
      @Nullable AssistModeConfiguration assistModeConfiguration,
      @NotNull List<? extends DiagnosticDetail<?>> dependencyList
   ) {
      super();
      Intrinsics.checkNotNullParameter(systemDataList, "systemDataList");
      Intrinsics.checkNotNullParameter(componentDataList, "componentDataList");
      Intrinsics.checkNotNullParameter(assistModes, "assistModes");
      Intrinsics.checkNotNullParameter(assistModeChart, "assistModeChart");
      Intrinsics.checkNotNullParameter(dependencyList, "dependencyList");
      this.systemDataList = (List)systemDataList;
      this.componentDataList = componentDataList;
      this.assistModes = assistModes;
      this.generalStatistics = generalStatistics;
      this.rideStatistics = rideStatistics;
      this.assistModeChart = (List)assistModeChart;
      this.assistModeConfiguration = assistModeConfiguration;
      this.dependencyList = (List)dependencyList;
   }

   @NotNull
   public final List<DiagnosticDetail<?>> getSystemDataList() {
      return this.systemDataList;
   }

   @NotNull
   public final List<ReportComponentData> getComponentDataList() {
      return this.componentDataList;
   }

   @NotNull
   public final Set<IbdAssistMode> getAssistModes() {
      return this.assistModes;
   }

   @Nullable
   public final GeneralStatisticsData getGeneralStatistics() {
      return this.generalStatistics;
   }

   @Nullable
   public final RideStatisticsData getRideStatistics() {
      return this.rideStatistics;
   }

   @NotNull
   public final List<AssistModeChartData> getAssistModeChart() {
      return this.assistModeChart;
   }

   @Nullable
   public final AssistModeConfiguration getAssistModeConfiguration() {
      return this.assistModeConfiguration;
   }

   @NotNull
   public final List<DiagnosticDetail<?>> getDependencyList() {
      return this.dependencyList;
   }

   @NotNull
   public final List<DiagnosticDetail<?>> component1() {
      return this.systemDataList;
   }

   @NotNull
   public final List<ReportComponentData> component2() {
      return this.componentDataList;
   }

   @NotNull
   public final Set<IbdAssistMode> component3() {
      return this.assistModes;
   }

   @Nullable
   public final GeneralStatisticsData component4() {
      return this.generalStatistics;
   }

   @Nullable
   public final RideStatisticsData component5() {
      return this.rideStatistics;
   }

   @NotNull
   public final List<AssistModeChartData> component6() {
      return this.assistModeChart;
   }

   @Nullable
   public final AssistModeConfiguration component7() {
      return this.assistModeConfiguration;
   }

   @NotNull
   public final List<DiagnosticDetail<?>> component8() {
      return this.dependencyList;
   }

   @NotNull
   public final ReportData copy(
      @NotNull List<? extends DiagnosticDetail<?>> systemDataList,
      @NotNull List<ReportComponentData> componentDataList,
      @NotNull Set<IbdAssistMode> assistModes,
      @Nullable GeneralStatisticsData generalStatistics,
      @Nullable RideStatisticsData rideStatistics,
      @NotNull List<? extends AssistModeChartData> assistModeChart,
      @Nullable AssistModeConfiguration assistModeConfiguration,
      @NotNull List<? extends DiagnosticDetail<?>> dependencyList
   ) {
      Intrinsics.checkNotNullParameter(systemDataList, "systemDataList");
      Intrinsics.checkNotNullParameter(componentDataList, "componentDataList");
      Intrinsics.checkNotNullParameter(assistModes, "assistModes");
      Intrinsics.checkNotNullParameter(assistModeChart, "assistModeChart");
      Intrinsics.checkNotNullParameter(dependencyList, "dependencyList");
      return new ReportData(
         systemDataList, componentDataList, assistModes, generalStatistics, rideStatistics, assistModeChart, assistModeConfiguration, dependencyList
      );
   }

   public static ReportData copy$default(
      ReportData this$0,
      List systemDataList,
      List componentDataList,
      Set assistModes,
      GeneralStatisticsData generalStatistics,
      RideStatisticsData rideStatistics,
      List assistModeChart,
      AssistModeConfiguration assistModeConfiguration,
      List dependencyList,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         systemDataList = this$0.systemDataList;
      }

      if ((mask & 2) != 0) {
         componentDataList = this$0.componentDataList;
      }

      if ((mask & 4) != 0) {
         assistModes = this$0.assistModes;
      }

      if ((mask & 8) != 0) {
         generalStatistics = this$0.generalStatistics;
      }

      if ((mask & 16) != 0) {
         rideStatistics = this$0.rideStatistics;
      }

      if ((mask & 32) != 0) {
         assistModeChart = this$0.assistModeChart;
      }

      if ((mask & 64) != 0) {
         assistModeConfiguration = this$0.assistModeConfiguration;
      }

      if ((mask & 128) != 0) {
         dependencyList = this$0.dependencyList;
      }

      return this$0.copy(
         systemDataList, componentDataList, assistModes, generalStatistics, rideStatistics, assistModeChart, assistModeConfiguration, dependencyList
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "ReportData(systemDataList="
         + this.systemDataList
         + ", componentDataList="
         + this.componentDataList
         + ", assistModes="
         + this.assistModes
         + ", generalStatistics="
         + this.generalStatistics
         + ", rideStatistics="
         + this.rideStatistics
         + ", assistModeChart="
         + this.assistModeChart
         + ", assistModeConfiguration="
         + this.assistModeConfiguration
         + ", dependencyList="
         + this.dependencyList
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.systemDataList.hashCode();
      result = result * 31 + this.componentDataList.hashCode();
      result = result * 31 + this.assistModes.hashCode();
      result = result * 31 + (this.generalStatistics == null ? 0 : this.generalStatistics.hashCode());
      result = result * 31 + (this.rideStatistics == null ? 0 : this.rideStatistics.hashCode());
      result = result * 31 + this.assistModeChart.hashCode();
      result = result * 31 + (this.assistModeConfiguration == null ? 0 : this.assistModeConfiguration.hashCode());
      return result * 31 + this.dependencyList.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReportData otherReportData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.systemDataList, otherReportData.systemDataList)) {
         return false;
      } else if (!Intrinsics.areEqual(this.componentDataList, otherReportData.componentDataList)) {
         return false;
      } else if (!Intrinsics.areEqual(this.assistModes, otherReportData.assistModes)) {
         return false;
      } else if (!Intrinsics.areEqual(this.generalStatistics, otherReportData.generalStatistics)) {
         return false;
      } else if (!Intrinsics.areEqual(this.rideStatistics, otherReportData.rideStatistics)) {
         return false;
      } else if (!Intrinsics.areEqual(this.assistModeChart, otherReportData.assistModeChart)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.assistModeConfiguration, otherReportData.assistModeConfiguration)
            ? false
            : Intrinsics.areEqual(this.dependencyList, otherReportData.dependencyList);
      }
   }
}
