package com.bosch.ebike.diagnostic.service;

import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.BikeInformationService;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import bdttest.TestModus;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.google.inject.name.Named;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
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
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0014R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/GenerationServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "bes2Bike",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/BikeInformationService;",
         "bes3Bike",
         "(Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/BikeInformationService;Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/BikeInformationService;)V",
         "_generation",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "generation",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getGeneration",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "doInit",
         "",
         "domain-bike"
   }
)
public final class GenerationServiceImpl extends AbstractService implements GenerationService {
   @NotNull
   private final BikeInformationService bes2Bike;
   @NotNull
   private final BikeInformationService bes3Bike;
   @NotNull
   private final MutableStateFlow<BikeGeneration> _generation;
   // MAC-PORT TEST-MODUS (nicht Bosch-Original): nach außen gemeldete Generation. Gleich _generation, außer im
   // erweiterten Test-Modus ohne echtes Rad: dann BES3 (siehe bdttest.TestModus).
   private final MutableStateFlow<BikeGeneration> _gemeldet;

   @Inject
   public GenerationServiceImpl(@Named("Bes2") @NotNull BikeInformationService bes2Bike, @Named("Bes3") @NotNull BikeInformationService bes3Bike) {
      super(init$args$0(bes2Bike, bes3Bike));
      this.bes2Bike = bes2Bike;
      this.bes3Bike = bes3Bike;
      this._generation = AbstractService.Companion.state(BikeGeneration.NONE);
      this._gemeldet = AbstractService.Companion.state(BikeGeneration.NONE);
      TestModus.beobachten(erweitert -> this.meldungAktualisieren());
      this.meldungAktualisieren();
   }

   private void meldungAktualisieren() {
      BikeGeneration echt = this._generation.getValue();
      this._gemeldet.setValue(TestModus.erweitert() && echt == BikeGeneration.NONE ? BikeGeneration.BES3 : echt);
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <T> T init$args$0(BikeInformationService bes2Bike, BikeInformationService bes3Bike) {
      Intrinsics.checkNotNullParameter(bes2Bike, "bes2Bike");
      Intrinsics.checkNotNullParameter(bes3Bike, "bes3Bike");
      BikeInformationService[] bikeServices = new BikeInformationService[]{bes2Bike, bes3Bike};
      return (T)(CollectionsKt.listOf(bikeServices));
   }

   @NotNull
   @Override
   public StateFlow<BikeGeneration> getGeneration() {
      return FlowKt.asStateFlow(this._gemeldet);
   }

   @Override
   protected void doInit() {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new GenerationServiceImpl.doInit$1(this, null), 3, null);
   }

   public static final BikeInformationService access$getBes2Bike$p(GenerationServiceImpl $this) {
      return $this.bes2Bike;
   }

   public static final BikeInformationService access$getBes3Bike$p(GenerationServiceImpl $this) {
      return $this.bes3Bike;
   }

   public static final MutableStateFlow access$get_generation$p(GenerationServiceImpl $this) {
      return $this._generation;
   }

   @DebugMetadata(
      f = "GenerationServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.GenerationServiceImpl$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final GenerationServiceImpl this$0;

      doInit$1(GenerationServiceImpl $receiver, Continuation $completion) {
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
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               FlowKt.launchIn(
                  FlowKt.onEach(
                     FlowKt.flowCombine(
                        GenerationServiceImpl.access$getBes2Bike$p(this.this$0).getBikeConnected(),
                        GenerationServiceImpl.access$getBes3Bike$p(this.this$0).getBikeConnected(),
                        new GenerationServiceImpl.doInit$1.$1(null)
                     ),
                     new GenerationServiceImpl.doInit$1.$2(this.this$0, null)
                  ),
                  $this$launch
               );
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         GenerationServiceImpl.doInit$1 continuation = new GenerationServiceImpl.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((GenerationServiceImpl.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "GenerationServiceImpl.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.service.GenerationServiceImpl$doInit$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@",
         d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;", "bes2", "", "bes3"}
      )
      static final class $1 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super BikeGeneration>, Object> {
         int label;
         boolean Z$0;
         boolean Z$1;

         $1(Continuation $completion) {
            super(3, $completion);
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  boolean bes2 = this.Z$0;
                  boolean bes3 = this.Z$1;
                  return bes2 && bes3 ? BikeGeneration.AMBIGUOUS : (bes2 ? BikeGeneration.BES2 : (bes3 ? BikeGeneration.BES3 : BikeGeneration.NONE));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @Nullable
         public final Object invoke(boolean p1, boolean p2, @Nullable Continuation<? super BikeGeneration> p3) {
            GenerationServiceImpl.doInit$1.$1 continuation = new GenerationServiceImpl.doInit$1.$1(p3);
            continuation.Z$0 = p1;
            continuation.Z$1 = p2;
            return continuation.invokeSuspend(Unit.INSTANCE);
         }

         // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
         public Object invoke(Boolean p1, Boolean p2, Continuation<? super BikeGeneration> p3) {
            return this.invoke(p1.booleanValue(), p2.booleanValue(), p3);
         }
      }

      @DebugMetadata(
         f = "GenerationServiceImpl.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.service.GenerationServiceImpl$doInit$1$2"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
         d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;"}
      )
      static final class $2 extends SuspendLambda implements Function2<BikeGeneration, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final GenerationServiceImpl this$0;

         $2(GenerationServiceImpl $receiver, Continuation $completion) {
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
                  BikeGeneration it = (BikeGeneration)this.L$0;
                  GenerationServiceImpl.access$get_generation$p(this.this$0).setValue(it);
                  this.this$0.meldungAktualisieren();
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            GenerationServiceImpl.doInit$1.$2 continuation = new GenerationServiceImpl.doInit$1.$2(this.this$0, $completion);
            continuation.L$0 = value;
            return (Continuation)continuation;
         }

         @Nullable
         public final Object invoke(@NotNull BikeGeneration p1, @Nullable Continuation<? super Unit> p2) {
            return ((GenerationServiceImpl.doInit$1.$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
