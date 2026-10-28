package com.bosch.ebike.diagnostic.feature.diagnostic.detail.system;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsData;
import com.bosch.ebike.diagnostic.service.GenerationService;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010!\u001a\u00020\"H\u0014J\u0012\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&H\u0002R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n8F\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\n8F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u000eR\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\n8F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u0016\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u000b0\n8F\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\n8F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\n8F\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u000eR!\u0010\u001f\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u000b0\n8F\u00a2\u0006\u0006\u001a\u0004\b \u0010\u000e\u00a8\u0006'",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bes2",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSourceBes2;",
         "bes3",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSourceBes3;",
         "generation",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSourceBes2;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSourceBes3;Lcom/bosch/ebike/diagnostic/service/GenerationService;)V",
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
         "doInit",
         "",
         "getImpl",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSource;",
         "gen",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "bdp-feature"
   }
)
public final class SystemDetailsService extends AbstractService {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.values().length];
         var0[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES2.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES3.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.NONE.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.AMBIGUOUS.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
      }
   }

   @NotNull
   private final SystemDetailsSourceBes2 bes2;
   @NotNull
   private final SystemDetailsSourceBes3 bes3;
   @NotNull
   private final GenerationService generation;

   @Inject
   private SystemDetailsService(SystemDetailsSourceBes2 bes2, SystemDetailsSourceBes3 bes3, GenerationService generation) {
      super(CollectionsKt.listOf(new IService[]{bes2, bes3, generation}));
      this.bes2 = bes2;
      this.bes3 = bes3;
      this.generation = generation;
   }

   private final SystemDetailsSource getImpl(BikeGeneration gen) {
      return switch (SystemDetailsService.WhenMappings.$EnumSwitchMapping$0[gen.ordinal()]) {
         case 1 -> (SystemDetailsSource)this.bes2;
         case 2 -> (SystemDetailsSource)this.bes3;
         case 3, 4 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public final Flow<List<DiagnosticDetail<?>>> getSystemDetailsFlow() {
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new SystemDetailsService$special$$inlined$flatMapLatest$1(null, this));
   }

   @NotNull
   public final Flow<Set<IbdAssistMode>> getAssistModes() {
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new SystemDetailsService$special$$inlined$flatMapLatest$2(null, this));
   }

   @NotNull
   public final Flow<GeneralStatisticsData> getGeneralStatistics() {
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new SystemDetailsService$special$$inlined$flatMapLatest$3(null, this));
   }

   @NotNull
   public final Flow<RideStatisticsData> getRideStatistics() {
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new SystemDetailsService$special$$inlined$flatMapLatest$4(null, this));
   }

   @NotNull
   public final Flow<List<AssistModeChartData>> getAssistModeChart() {
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new SystemDetailsService$special$$inlined$flatMapLatest$5(null, this));
   }

   @NotNull
   public final Flow<AssistModeConfiguration> getAssistModeConfiguration() {
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new SystemDetailsService$special$$inlined$flatMapLatest$6(null, this));
   }

   @NotNull
   public final Flow<List<DiagnosticDetail<?>>> getDependencyList() {
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new SystemDetailsService$special$$inlined$flatMapLatest$7(null, this));
   }

   @Override
   protected void doInit() {
   }

   public static final SystemDetailsSource access$getImpl(SystemDetailsService $this, BikeGeneration gen) {
      return $this.getImpl(gen);
   }
}
