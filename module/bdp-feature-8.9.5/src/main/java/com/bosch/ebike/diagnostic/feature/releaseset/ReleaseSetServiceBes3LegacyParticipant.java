package com.bosch.ebike.diagnostic.feature.releaseset;

import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheck;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ReleaseSetAddress;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ReleaseSetAddress.DataPoints.AvailableReleaseSets;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ReleaseSetAddress.Methods.UpdateAvailableReleaseSets;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\u001e\u0010\u0007\u001a\u00020\b*\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/ReleaseSetServiceBes3LegacyParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "impl",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes3;",
         "(Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes3;)V",
         "doInit",
         "",
         "fromEither",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheck;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;",
         "bdp-feature"
   }
)
public final class ReleaseSetServiceBes3LegacyParticipant extends LegacyParticipant {
   @NotNull
   private final ReleaseSetServiceBes3 impl;

   @Inject
   private ReleaseSetServiceBes3LegacyParticipant(ReleaseSetServiceBes3 impl) {
      super(ReleaseSetAddress.INSTANCE, CollectionsKt.listOf(AvailableReleaseSets.INSTANCE));
      this.impl = impl;
   }

   @Override
   protected void doInit() {
      this.afterInitialization(this.impl, () -> doInit$lambda$0(this));
   }

   private final ComponentUpdateCheck fromEither(Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes3>> $this$fromEither) {
      Either both = $this$fromEither.mapLeft(ReleaseSetServiceBes3LegacyParticipant::fromEither$lambda$1)
         .mapRight(($a0) -> fromEither$lambda$3($this$fromEither, (List)$a0));
      Object var10000 = Either.fromEither(both);
      Intrinsics.checkNotNullExpressionValue(var10000, "fromEither(both)");
      return (ComponentUpdateCheck)var10000;
   }

   private static final void doInit$lambda$0(ReleaseSetServiceBes3LegacyParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      FlowKt.launchIn(
         FlowKt.onEach(this$0.impl.getAvailableReleaseSets(), new ReleaseSetServiceBes3LegacyParticipant.doInit$1$1(this$0, null)), this$0.getScope()
      );
      this$0.registerMethodWrapped(UpdateAvailableReleaseSets.INSTANCE, new ReleaseSetServiceBes3LegacyParticipant.doInit$1$2(this$0));
   }

   private static final ComponentUpdateCheck fromEither$lambda$1(ComponentUpdateCheckStatus it) {
      return new ComponentUpdateCheck(it, CollectionsKt.emptyList());
   }

   private static final ComponentUpdateCheck fromEither$lambda$3(Either $this_fromEither, List it) {
      Intrinsics.checkNotNullParameter($this_fromEither, "$this_fromEither");
      ComponentUpdateCheckStatus var10000 = ComponentUpdateCheckStatus.UPDATE_CHECK_FINISHED;
      Object var10001 = $this_fromEither.getRight();
      Intrinsics.checkNotNullExpressionValue(var10001, "right");
      Iterable $this$map$iv = (Iterable)var10001;
      ComponentUpdateCheckStatus var11 = var10000;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         IbdUpdateReleaseSetInfoBes3 itx = (IbdUpdateReleaseSetInfoBes3)item$iv$iv;
         Collection var12 = destination$iv$iv;
         int $i$a$$map$ReleaseSetServiceBes3LegacyParticipant$fromEither$both$2$1 = 0;
         var12.add(itx.getReleaseSet());
      }

      List var13 = (List)destination$iv$iv;
      ComponentUpdateCheckStatus var14 = var11;
      return new ComponentUpdateCheck(var14, var13);
   }

   public static final void access$update(ReleaseSetServiceBes3LegacyParticipant $this, DataPoint d, Object data) {
      $this.update(d, data);
   }

   public static final ComponentUpdateCheck access$fromEither(ReleaseSetServiceBes3LegacyParticipant $this, Either $receiver) {
      return $this.fromEither($receiver);
   }

   public static final ReleaseSetServiceBes3 access$getImpl$p(ReleaseSetServiceBes3LegacyParticipant $this) {
      return $this.impl;
   }

   @DebugMetadata(
      f = "ReleaseSetServiceBes3LegacyParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.releaseset.ReleaseSetServiceBes3LegacyParticipant$doInit$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;"
      }
   )
   static final class doInit$1$1
      extends SuspendLambda
      implements Function2<Either<ComponentUpdateCheckStatus, List<? extends IbdUpdateReleaseSetInfoBes3>>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ReleaseSetServiceBes3LegacyParticipant this$0;

      doInit$1$1(ReleaseSetServiceBes3LegacyParticipant $receiver, Continuation $completion) {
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
               Either it = (Either)this.L$0;
               ReleaseSetServiceBes3LegacyParticipant.access$update(
                  this.this$0, AvailableReleaseSets.INSTANCE, ReleaseSetServiceBes3LegacyParticipant.access$fromEither(this.this$0, it)
               );
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ReleaseSetServiceBes3LegacyParticipant.doInit$1$1 var3 = new ReleaseSetServiceBes3LegacyParticipant.doInit$1$1(this.this$0, $completion);
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(@NotNull Either<ComponentUpdateCheckStatus, List<? extends IbdUpdateReleaseSetInfoBes3>> p1, @Nullable Continuation<? super Unit> p2) {
         return ((ReleaseSetServiceBes3LegacyParticipant.doInit$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Lkotlin/Unit;)V"}
   )
   static final class doInit$1$2 extends Lambda implements Function1 {
      final ReleaseSetServiceBes3LegacyParticipant this$0;

      doInit$1$2(ReleaseSetServiceBes3LegacyParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         ReleaseSetServiceBes3LegacyParticipant.access$getImpl$p(this.this$0).triggerUpdateCheck();
      }

      // Bruecke wie im Bytecode (Kotlin-Lambda mit Unit-Rueckgabe)
      @Override
      public Object invoke(Object p1) {
         this.invoke((Unit)p1);
         return Unit.INSTANCE;
      }
   }
}
