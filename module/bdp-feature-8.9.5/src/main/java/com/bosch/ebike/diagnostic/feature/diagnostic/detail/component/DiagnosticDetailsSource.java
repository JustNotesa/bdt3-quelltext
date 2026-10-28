package com.bosch.ebike.diagnostic.feature.diagnostic.detail.component;

import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetails;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\b\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsSource;",
         "T",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "",
         "getDetailsFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetails;",
         "base",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;)Lkotlinx/coroutines/flow/Flow;",
         "bdp-feature"
   }
)
public interface DiagnosticDetailsSource<T extends DiagnosticOverviewComponent> {
   @NotNull
   Flow<DiagnosticDetails> getDetailsFlow(@NotNull T var1);
}
