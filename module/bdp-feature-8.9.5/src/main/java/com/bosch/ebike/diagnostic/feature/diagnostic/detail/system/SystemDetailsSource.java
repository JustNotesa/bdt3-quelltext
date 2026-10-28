package com.bosch.ebike.diagnostic.feature.diagnostic.detail.system;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsData;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u0007R\u001e\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007R\"\u0010\u000f\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0007R\u001a\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\"\u0010\u0018\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSource;",
         "",
         "assistModeChart",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
         "getAssistModeChart",
         "()Lkotlinx/coroutines/flow/Flow;",
         "assistModeConfiguration",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;",
         "getAssistModeConfiguration",
         "assistModes",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
         "getAssistModes",
         "dependencyList",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "getDependencyList",
         "generalStatistics",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
         "getGeneralStatistics",
         "rideStatistics",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;",
         "getRideStatistics",
         "systemDetailsFlow",
         "getSystemDetailsFlow",
         "bdp-feature"
   }
)
public interface SystemDetailsSource {
   @NotNull
   Flow<List<DiagnosticDetail<?>>> getSystemDetailsFlow();

   @NotNull
   Flow<Set<IbdAssistMode>> getAssistModes();

   @NotNull
   Flow<GeneralStatisticsData> getGeneralStatistics();

   @NotNull
   Flow<RideStatisticsData> getRideStatistics();

   @NotNull
   Flow<List<AssistModeChartData>> getAssistModeChart();

   @NotNull
   Flow<AssistModeConfiguration> getAssistModeConfiguration();

   @NotNull
   Flow<List<DiagnosticDetail<?>>> getDependencyList();
}
