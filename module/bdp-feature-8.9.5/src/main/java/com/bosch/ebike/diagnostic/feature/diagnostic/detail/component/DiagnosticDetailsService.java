package com.bosch.ebike.diagnostic.feature.diagnostic.detail.component;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetails;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.Bes2DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.Bes3DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.service.GenerationService;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0014J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bes2",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsSourceBes2;",
         "bes3",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsSourceBes3;",
         "generation",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsSourceBes2;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsSourceBes3;Lcom/bosch/ebike/diagnostic/service/GenerationService;)V",
         "getGeneration",
         "()Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "doInit",
         "",
         "getDetailsFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetails;",
         "base",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "bdp-feature"
   }
)
public final class DiagnosticDetailsService extends AbstractService {
   @NotNull
   private final DiagnosticDetailsSourceBes2 bes2;
   @NotNull
   private final DiagnosticDetailsSourceBes3 bes3;
   @NotNull
   private final GenerationService generation;

   @Inject
   private DiagnosticDetailsService(DiagnosticDetailsSourceBes2 bes2, DiagnosticDetailsSourceBes3 bes3, GenerationService generation) {
      super(CollectionsKt.listOf(new IService[]{bes2, bes3, generation}));
      this.bes2 = bes2;
      this.bes3 = bes3;
      this.generation = generation;
   }

   @NotNull
   public final GenerationService getGeneration() {
      return this.generation;
   }

   @NotNull
   public final Flow<DiagnosticDetails> getDetailsFlow(@NotNull DiagnosticOverviewComponent base) {
      Intrinsics.checkNotNullParameter(base, "base");
      DiagnosticOverviewComponent overviewComponent = base;
      return overviewComponent instanceof Bes2DiagnosticOverviewComponent
         ? this.bes2.getDetailsFlow((Bes2DiagnosticOverviewComponent)base)
         : (overviewComponent instanceof Bes3DiagnosticOverviewComponent ? this.bes3.getDetailsFlow((Bes3DiagnosticOverviewComponent)base) : FlowKt.flowOf());
   }

   @Override
   protected void doInit() {
   }
}
