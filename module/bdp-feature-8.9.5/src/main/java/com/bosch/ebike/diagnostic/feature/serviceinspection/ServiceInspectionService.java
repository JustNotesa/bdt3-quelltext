package com.bosch.ebike.diagnostic.feature.serviceinspection;

import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceInspectionResult;
import com.bosch.ebike.diagnostic.feature.serviceinspection.data.BikeIdentifier;
import com.bosch.ebike.diagnostic.service.GenerationService;
import com.bosch.ebike.diagnostic.service.spec.IServiceInspectionService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0006\u0010%\u001a\u00020&J\b\u0010'\u001a\u00020&H\u0014J\u0018\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00122\u0006\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u0004\u0018\u00010,R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00128F\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$\u00a8\u0006-",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/spec/IServiceInspectionService;",
         "generation",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "bes2Source",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionSourceBes2;",
         "bes3Source",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionSourceBes3;",
         "(Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionSourceBes2;Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionSourceBes3;)V",
         "_currentBikeIdentifier",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;",
         "getBes2Source",
         "()Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionSourceBes2;",
         "getBes3Source",
         "()Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionSourceBes3;",
         "bikeConnected",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "getBikeConnected",
         "()Lkotlinx/coroutines/flow/Flow;",
         "connectedComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategory;",
         "getConnectedComponents",
         "currentBikeIdentifier",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getCurrentBikeIdentifier",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "getGeneration",
         "()Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "lastActualBikeIdentifier",
         "lastInspectionResult",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceInspectionResult;",
         "getLastInspectionResult",
         "()Lkotlinx/coroutines/flow/MutableStateFlow;",
         "clearLastInspectionResult",
         "",
         "doInit",
         "getBikeIdentifier",
         "gen",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "getOemBikeId",
         "",
         "bdp-feature"
   }
)
public final class ServiceInspectionService extends AbstractService implements IServiceInspectionService {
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
   private final GenerationService generation;
   @NotNull
   private final ServiceInspectionSourceBes2 bes2Source;
   @NotNull
   private final ServiceInspectionSourceBes3 bes3Source;
   @NotNull
   private final MutableStateFlow<BikeIdentifier> _currentBikeIdentifier;
   @NotNull
   private final StateFlow<BikeIdentifier> currentBikeIdentifier;
   @Nullable
   private BikeIdentifier lastActualBikeIdentifier;
   @NotNull
   private final MutableStateFlow<ServiceInspectionResult> lastInspectionResult;

   @Inject
   public ServiceInspectionService(
      @NotNull GenerationService generation, @NotNull ServiceInspectionSourceBes2 bes2Source, @NotNull ServiceInspectionSourceBes3 bes3Source
   ) {
      super(CollectionsKt.listOf(new IService[]{generation, bes2Source, bes3Source}));
      Intrinsics.checkNotNullParameter(generation, "generation");
      Intrinsics.checkNotNullParameter(bes2Source, "bes2Source");
      Intrinsics.checkNotNullParameter(bes3Source, "bes3Source");
      this.generation = generation;
      this.bes2Source = bes2Source;
      this.bes3Source = bes3Source;
      this._currentBikeIdentifier = AbstractService.Companion.state(null);
      this.currentBikeIdentifier = this._currentBikeIdentifier;
      this.lastInspectionResult = AbstractService.Companion.state();
   }

   @NotNull
   public final GenerationService getGeneration() {
      return this.generation;
   }

   @NotNull
   public final ServiceInspectionSourceBes2 getBes2Source() {
      return this.bes2Source;
   }

   @NotNull
   public final ServiceInspectionSourceBes3 getBes3Source() {
      return this.bes3Source;
   }

   @NotNull
   public final Flow<Boolean> getBikeConnected() {
      Flow $this$map$iv = this.generation.getGeneration();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return new ServiceInspectionService$special$$inlined$map$1($this$unsafeTransform$iv$iv);
   }

   @NotNull
   public final Flow<List<InspectionCategory>> getConnectedComponents() {
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new ServiceInspectionService$special$$inlined$flatMapLatest$1(null, this));
   }

   @NotNull
   public final StateFlow<BikeIdentifier> getCurrentBikeIdentifier() {
      return this.currentBikeIdentifier;
   }

   private final Flow<BikeIdentifier> getBikeIdentifier(BikeGeneration gen) {
      return switch (ServiceInspectionService.WhenMappings.$EnumSwitchMapping$0[gen.ordinal()]) {
         case 1 -> this.bes2Source.getBikeIdentifier();
         case 2 -> this.bes3Source.getBikeIdentifier();
         case 3, 4 -> FlowKt.flowOf();
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @Nullable
   public final String getOemBikeId() {
      return switch (ServiceInspectionService.WhenMappings.$EnumSwitchMapping$0[this.generation.getGeneration().getValue().ordinal()]) {
         case 1 -> this.bes2Source.getOemBikeId();
         case 2 -> this.bes3Source.getOemBikeId();
         case 3, 4 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public MutableStateFlow<ServiceInspectionResult> getLastInspectionResult() {
      return this.lastInspectionResult;
   }

   public final void clearLastInspectionResult() {
      this.getLastInspectionResult().setValue(null);
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(FlowKt.onEach(this.currentBikeIdentifier, new ServiceInspectionService.doInit$1(this, null)), this.getScope());
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      int $i$f$flatMapLatest = 0;
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.transformLatest($this$flatMapLatest$iv, new ServiceInspectionService$doInit$$inlined$flatMapLatest$1(null, this)),
            new ServiceInspectionService.doInit$3(this, null)
         ),
         this.getScope()
      );
   }

   public static final BikeIdentifier access$getLastActualBikeIdentifier$p(ServiceInspectionService $this) {
      return $this.lastActualBikeIdentifier;
   }

   public static final void access$setLastActualBikeIdentifier$p(ServiceInspectionService $this, BikeIdentifier $set$$$) {
      $this.lastActualBikeIdentifier = $set$$$;
   }

   public static final MutableStateFlow access$get_currentBikeIdentifier$p(ServiceInspectionService $this) {
      return $this._currentBikeIdentifier;
   }

   public static final Flow access$getBikeIdentifier(ServiceInspectionService $this, BikeGeneration gen) {
      return $this.getBikeIdentifier(gen);
   }

   @DebugMetadata(
      f = "ServiceInspectionService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.serviceinspection.ServiceInspectionService$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<BikeIdentifier, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ServiceInspectionService this$0;

      doInit$1(ServiceInspectionService $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      // $VF: Extended synchronized range to monitorexit
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeIdentifier it = (BikeIdentifier)this.L$0;
               ServiceInspectionService var3 = this.this$0;
               ServiceInspectionService var4 = this.this$0;
               synchronized (var3) {
                  int $i$a$$synchronized$ServiceInspectionService$doInit$1$1 = 0;
                  if (!Objects.equals(ServiceInspectionService.access$getLastActualBikeIdentifier$p(var4), it)) {
                     ServiceInspectionService.access$setLastActualBikeIdentifier$p(var4, it);
                     var4.getLastInspectionResult().setValue(null);
                  }

                  Unit var8 = Unit.INSTANCE;
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ServiceInspectionService.doInit$1 var3 = new ServiceInspectionService.doInit$1(this.this$0, $completion);
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(@Nullable BikeIdentifier p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServiceInspectionService.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ServiceInspectionService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.serviceinspection.ServiceInspectionService$doInit$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;"}
   )
   static final class doInit$3 extends SuspendLambda implements Function2<BikeIdentifier, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ServiceInspectionService this$0;

      doInit$3(ServiceInspectionService $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeIdentifier it = (BikeIdentifier)this.L$0;
               if (!Objects.equals(ServiceInspectionService.access$get_currentBikeIdentifier$p(this.this$0).getValue(), it)) {
                  ServiceInspectionService.access$get_currentBikeIdentifier$p(this.this$0).setValue(it);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ServiceInspectionService.doInit$3 var3 = new ServiceInspectionService.doInit$3(this.this$0, $completion);
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(@Nullable BikeIdentifier p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServiceInspectionService.doInit$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
