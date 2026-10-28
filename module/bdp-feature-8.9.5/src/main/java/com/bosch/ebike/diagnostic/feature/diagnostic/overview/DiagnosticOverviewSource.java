package com.bosch.ebike.diagnostic.feature.diagnostic.overview;

import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\u000e\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\u000fR\u001e\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSource;",
         "T",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentId;",
         "",
         "configuredComponents",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "getConfiguredComponents",
         "()Lkotlinx/coroutines/flow/Flow;",
         "odometer",
         "",
         "getOdometer",
         "getOverviewFlow",
         "base",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentId;)Lkotlinx/coroutines/flow/Flow;",
         "bdp-feature"
   }
)
public interface DiagnosticOverviewSource<T extends DiagnosticOverviewComponentId> {
   @NotNull
   Flow<List<DiagnosticOverviewComponent>> getConfiguredComponents();

   @NotNull
   Flow<DiagnosticOverviewComponent> getOverviewFlow(@NotNull T var1);

   @NotNull
   Flow<Long> getOdometer();
}
