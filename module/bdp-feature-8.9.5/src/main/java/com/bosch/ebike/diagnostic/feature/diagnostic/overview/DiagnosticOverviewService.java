package com.bosch.ebike.diagnostic.feature.diagnostic.overview;

import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.service.GenerationService;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
   d1 = "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\b\u0010\u001f\u001a\u00020 H\u0014J\u0016\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"2\u0006\u0010#\u001a\u00020$H\u0002J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u0006\u0010&\u001a\u00020'R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u000e8F\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u000e8F\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u0011\u00a8\u0006(",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "mixin",
         "Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;",
         "generation",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "bes2Source",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSourceBes2;",
         "bes3Source",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSourceBes3;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSourceBes2;Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSourceBes3;)V",
         "bikeConnected",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "getBikeConnected",
         "()Lkotlinx/coroutines/flow/Flow;",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "configuredComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "getConfiguredComponents",
         "getGeneration",
         "()Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "getMixin",
         "()Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;",
         "odometer",
         "",
         "getOdometer",
         "doInit",
         "",
         "getImpl",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSource;",
         "gen",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "getOverviewFlow",
         "base",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentId;",
         "bdp-feature"
   }
)
public final class DiagnosticOverviewService extends AbstractService {
   @NotNull
   private final Bus bus;
   @NotNull
   private final ParticipantMixin mixin;
   @NotNull
   private final GenerationService generation;
   @NotNull
   private final DiagnosticOverviewSourceBes2 bes2Source;
   @NotNull
   private final DiagnosticOverviewSourceBes3 bes3Source;

   @Inject
   private DiagnosticOverviewService(
      Bus bus, ParticipantMixin mixin, GenerationService generation, DiagnosticOverviewSourceBes2 bes2Source, DiagnosticOverviewSourceBes3 bes3Source
   ) {
      IService[] var6 = new IService[]{generation, bes2Source, bes3Source};
      super(CollectionsKt.listOf(var6));
      this.bus = bus;
      this.mixin = mixin;
      this.generation = generation;
      this.bes2Source = bes2Source;
      this.bes3Source = bes3Source;
   }

   @NotNull
   public final Bus getBus() {
      return this.bus;
   }

   @NotNull
   public final ParticipantMixin getMixin() {
      return this.mixin;
   }

   @NotNull
   public final GenerationService getGeneration() {
      return this.generation;
   }

   @NotNull
   public final Flow<DiagnosticOverviewComponent> getOverviewFlow(@NotNull DiagnosticOverviewComponentId base) {
      Intrinsics.checkNotNullParameter(base, "base");
      DiagnosticOverviewComponentId var2 = base;
      return var2 instanceof DiagnosticOverviewComponentIdBes2
         ? this.bes2Source.getOverviewFlow((DiagnosticOverviewComponentIdBes2)base)
         : (var2 instanceof DiagnosticOverviewComponentIdBes3 ? this.bes3Source.getOverviewFlow((DiagnosticOverviewComponentIdBes3)base) : FlowKt.flowOf());
   }

   private final DiagnosticOverviewSource<?> getImpl(BikeGeneration gen) {
      return switch (DiagnosticOverviewService.WhenMappings.$EnumSwitchMapping$0[gen.ordinal()]) {
         case 1 -> (DiagnosticOverviewSource)this.bes2Source;
         case 2 -> (DiagnosticOverviewSource)this.bes3Source;
         case 3, 4 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public final Flow<List<DiagnosticOverviewComponent>> getConfiguredComponents() {
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      int $i$f$flatMapLatest = 0;
      $this$flatMapLatest$iv = FlowKt.transformLatest($this$flatMapLatest$iv, new DiagnosticOverviewService$special$$inlined$flatMapLatest$1(null, this));
      $i$f$flatMapLatest = 0;
      Flow $this$unsafeTransform$iv$iv = $this$flatMapLatest$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return new DiagnosticOverviewService$special$$inlined$map$1($this$unsafeTransform$iv$iv);
   }

   @NotNull
   public final Flow<Boolean> getBikeConnected() {
      Flow $this$map$iv = this.generation.getGeneration();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return new DiagnosticOverviewService$special$$inlined$map$2($this$unsafeTransform$iv$iv);
   }

   @NotNull
   public final Flow<Long> getOdometer() {
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new DiagnosticOverviewService$special$$inlined$flatMapLatest$2(null, this));
   }

   @Override
   protected void doInit() {
   }

   public static final DiagnosticOverviewSource access$getImpl(DiagnosticOverviewService $this, BikeGeneration gen) {
      return $this.getImpl(gen);
   }
}
