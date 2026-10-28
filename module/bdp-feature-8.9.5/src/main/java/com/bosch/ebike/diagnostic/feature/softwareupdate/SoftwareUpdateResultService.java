package com.bosch.ebike.diagnostic.feature.softwareupdate;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.SoftwareUpdateResult;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.InstallationReportRequest.Status;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateResultInfo;
import com.bosch.ebike.diagnostic.feature.releaseset.ISoftwareUpdateResultService;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes3;
import com.bosch.ebike.diagnostic.feature.serviceinspection.data.BikeIdentifier;
import com.bosch.ebike.diagnostic.service.GenerationService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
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
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0014H\u0014J\b\u0010\u001a\u001a\u00020\u0014H\u0016J\u0018\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/softwareupdate/SoftwareUpdateResultService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/ISoftwareUpdateResultService;",
         "generation",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "bes2Source",
         "Lcom/bosch/ebike/diagnostic/feature/softwareupdate/SoftwareUpdateResultSourceBes2;",
         "bes3Source",
         "Lcom/bosch/ebike/diagnostic/feature/softwareupdate/SoftwareUpdateResultSourceBes3;",
         "(Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/feature/softwareupdate/SoftwareUpdateResultSourceBes2;Lcom/bosch/ebike/diagnostic/feature/softwareupdate/SoftwareUpdateResultSourceBes3;)V",
         "currentBikeIdentifier",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;",
         "getGeneration",
         "()Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "lastSoftwareUpdateResult",
         "Lkotlinx/coroutines/flow/MutableSharedFlow;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/SoftwareUpdateResult;",
         "getLastSoftwareUpdateResult",
         "()Lkotlinx/coroutines/flow/MutableSharedFlow;",
         "createSoftwareUpdateResult",
         "",
         "ibdUpdateReleaseSetInfo",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
         "resultInfo",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateResultInfo;",
         "doInit",
         "doShutdown",
         "getBikeIdentifier",
         "Lkotlinx/coroutines/flow/Flow;",
         "gen",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "resetLastSoftwareUpdateResult",
         "bdp-feature"
   }
)
public final class SoftwareUpdateResultService extends AbstractService implements ISoftwareUpdateResultService {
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
   private final SoftwareUpdateResultSourceBes2 bes2Source;
   @NotNull
   private final SoftwareUpdateResultSourceBes3 bes3Source;
   @Nullable
   private BikeIdentifier currentBikeIdentifier;
   @NotNull
   private final MutableSharedFlow<SoftwareUpdateResult> lastSoftwareUpdateResult;

   @Inject
   public SoftwareUpdateResultService(
      @NotNull GenerationService generation, @NotNull SoftwareUpdateResultSourceBes2 bes2Source, @NotNull SoftwareUpdateResultSourceBes3 bes3Source
   ) {
      super(CollectionsKt.listOf(new IService[]{generation, bes2Source, bes3Source}));
      Intrinsics.checkNotNullParameter(generation, "generation");
      Intrinsics.checkNotNullParameter(bes2Source, "bes2Source");
      Intrinsics.checkNotNullParameter(bes3Source, "bes3Source");
      this.generation = generation;
      this.bes2Source = bes2Source;
      this.bes3Source = bes3Source;
      this.lastSoftwareUpdateResult = KotlinBruecke.SharedFlowKt_MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
   }

   @NotNull
   public final GenerationService getGeneration() {
      return this.generation;
   }

   private final Flow<BikeIdentifier> getBikeIdentifier(BikeGeneration gen) {
      return switch (SoftwareUpdateResultService.WhenMappings.$EnumSwitchMapping$0[gen.ordinal()]) {
         case 1 -> this.bes2Source.getBikeIdentifier();
         case 2 -> this.bes3Source.getBikeIdentifier();
         case 3, 4 -> FlowKt.flowOf((BikeIdentifier)null);
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public MutableSharedFlow<SoftwareUpdateResult> getLastSoftwareUpdateResult() {
      return this.lastSoftwareUpdateResult;
   }

   @Override
   public void createSoftwareUpdateResult(@NotNull IbdUpdateReleaseSetInfo ibdUpdateReleaseSetInfo, @NotNull BikeUpdateResultInfo resultInfo) {
      Intrinsics.checkNotNullParameter(ibdUpdateReleaseSetInfo, "ibdUpdateReleaseSetInfo");
      Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
      Logger var10000 = AbstractService.Companion.getLOGGER();
      Status var10002 = resultInfo.getStatus();
      var10000.info("Software update status: {}", var10002 != null ? var10002.getValue() : null);
      if (resultInfo.getStatus() == Status.iNSTALLATIONSUCCESSFUL) {
         this.getLastSoftwareUpdateResult()
            .tryEmit(
               ibdUpdateReleaseSetInfo instanceof IbdUpdateReleaseSetInfoBes3
                  ? this.bes3Source.createSoftwareUpdateResult((IbdUpdateReleaseSetInfoBes3)ibdUpdateReleaseSetInfo, resultInfo)
                  : null
            );
      }
   }

   @Override
   protected void doInit() {
      this.bes2Source.init();
      this.bes3Source.init();
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      int $i$f$flatMapLatest = 0;
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.transformLatest($this$flatMapLatest$iv, new SoftwareUpdateResultService$doInit$$inlined$flatMapLatest$1(null, this)),
            new SoftwareUpdateResultService.doInit$2(this, null)
         ),
         this.getScope()
      );
   }

   private final void resetLastSoftwareUpdateResult() {
      this.getLastSoftwareUpdateResult().tryEmit(null);
   }

   @Override
   public void doShutdown() {
      this.bes3Source.shutdown();
      this.bes2Source.shutdown();
   }

   public static final BikeIdentifier access$getCurrentBikeIdentifier$p(SoftwareUpdateResultService $this) {
      return $this.currentBikeIdentifier;
   }

   public static final void access$setCurrentBikeIdentifier$p(SoftwareUpdateResultService $this, BikeIdentifier $set$$$) {
      $this.currentBikeIdentifier = $set$$$;
   }

   public static final void access$resetLastSoftwareUpdateResult(SoftwareUpdateResultService $this) {
      $this.resetLastSoftwareUpdateResult();
   }

   public static final Flow access$getBikeIdentifier(SoftwareUpdateResultService $this, BikeGeneration gen) {
      return $this.getBikeIdentifier(gen);
   }

   @DebugMetadata(
      f = "SoftwareUpdateResultService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.softwareupdate.SoftwareUpdateResultService$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;"}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<BikeIdentifier, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SoftwareUpdateResultService this$0;

      doInit$2(SoftwareUpdateResultService $receiver, Continuation $completion) {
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
               SoftwareUpdateResultService var3 = this.this$0;
               SoftwareUpdateResultService var4 = this.this$0;
               synchronized (var3) {
                  int $i$a$$synchronized$SoftwareUpdateResultService$doInit$2$1 = 0;
                  if (!Objects.equals(SoftwareUpdateResultService.access$getCurrentBikeIdentifier$p(var4), it)) {
                     SoftwareUpdateResultService.access$setCurrentBikeIdentifier$p(var4, it);
                     SoftwareUpdateResultService.access$resetLastSoftwareUpdateResult(var4);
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
         SoftwareUpdateResultService.doInit$2 var3 = new SoftwareUpdateResultService.doInit$2(this.this$0, $completion);
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(@Nullable BikeIdentifier p1, @Nullable Continuation<? super Unit> p2) {
         return ((SoftwareUpdateResultService.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
