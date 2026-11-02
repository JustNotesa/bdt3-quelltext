package com.bosch.ebike.diagnostic.feature.bikecommunication;

import org.jetbrains.annotations.Nullable;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.BikeInformationService;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.service.GenerationService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8F\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikecommunication/BikeCommunicationStateService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "generation",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "bes2Bike",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/BikeInformationService;",
         "bes3Bike",
         "(Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/BikeInformationService;Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/BikeInformationService;)V",
         "communicationState",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/feature/bikecommunication/CommunicationState;",
         "getCommunicationState",
         "()Lkotlinx/coroutines/flow/Flow;",
         "getGeneration",
         "()Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "doInit",
         "",
         "getImpl",
         "gen",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "bdp-feature"
   }
)
public final class BikeCommunicationStateService extends AbstractService {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] generationMapping = new int[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.values().length];
         generationMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES2.ordinal()] = 1;
         generationMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES3.ordinal()] = 2;
         generationMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.NONE.ordinal()] = 3;
         generationMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.AMBIGUOUS.ordinal()] = 4;
         $EnumSwitchMapping$0 = generationMapping;
      }
   }

   @NotNull
   private final GenerationService generation;
   @NotNull
   private final BikeInformationService bes2Bike;
   @NotNull
   private final BikeInformationService bes3Bike;

   @Inject
   private BikeCommunicationStateService(
      GenerationService generation, @Named("Bes2") BikeInformationService bes2Bike, @Named("Bes3") BikeInformationService bes3Bike
   ) {
      super(CollectionsKt.listOf(new IService[]{generation, bes2Bike, bes3Bike}));
      this.generation = generation;
      this.bes2Bike = bes2Bike;
      this.bes3Bike = bes3Bike;
   }

   @NotNull
   public final GenerationService getGeneration() {
      return this.generation;
   }

   @NotNull
   public final Flow<CommunicationState> getCommunicationState() {
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      return FlowKt.transformLatest($this$flatMapLatest$iv, new BikeCommunicationStateService$special$$inlined$flatMapLatest$1(null, this));
   }

   private final BikeInformationService getImpl(BikeGeneration gen) {
      return switch (BikeCommunicationStateService.WhenMappings.$EnumSwitchMapping$0[gen.ordinal()]) {
         case 1 -> this.bes2Bike;
         case 2 -> this.bes3Bike;
         case 3, 4 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @Override
   protected void doInit() {
   }

   private static final Object _get_communicationState_$lambda$2$lambda$1$lambda$0(boolean p0, int p1, boolean p2, Continuation $completion) {
      return new CommunicationState(p0, p1, p2);
   }

   public static final Object access$_get_communicationState_$lambda$2$lambda$1$lambda$0(boolean p0, int p1, boolean p2, Continuation $completion) {
      return _get_communicationState_$lambda$2$lambda$1$lambda$0(p0, p1, p2, $completion);
   }

   public static final BikeInformationService access$getImpl(BikeCommunicationStateService $this, BikeGeneration gen) {
      return $this.getImpl(gen);
   }

   // REKONSTRUIERT aus Bytecode (Kotlin-Konstruktorreferenz ::CommunicationState, von Vineflower ausgelassen)
   static final class communicationState$1$1$2
      extends kotlin.jvm.internal.AdaptedFunctionReference
      implements kotlin.jvm.functions.Function4,
      kotlin.coroutines.jvm.internal.SuspendFunction {
      public static final BikeCommunicationStateService.communicationState$1$1$2 INSTANCE;

      communicationState$1$1$2() {
         super(4, CommunicationState.class, "<init>", "<init>(ZIZ)V", 4);
      }

      @Nullable
      public final Object invoke(boolean p0, int p1, boolean p2, @NotNull Continuation<? super CommunicationState> $completion) {
         return BikeCommunicationStateService.access$_get_communicationState_$lambda$2$lambda$1$lambda$0(p0, p1, p2, $completion);
      }

      @Override
      public Object invoke(Object p1, Object p2, Object p3, Object p4) {
         return this.invoke(((Boolean)p1).booleanValue(), ((Number)p2).intValue(), ((Boolean)p3).booleanValue(), (Continuation)p4);
      }

      static {
         INSTANCE = new BikeCommunicationStateService.communicationState$1$1$2();
      }
   }
}
