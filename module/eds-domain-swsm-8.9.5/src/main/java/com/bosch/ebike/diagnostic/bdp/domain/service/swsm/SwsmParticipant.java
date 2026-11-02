package com.bosch.ebike.diagnostic.bdp.domain.service.swsm;

import com.bosch.ebike.diagnostic.base.domain.swsm.SwsmRole;
import com.bosch.ebike.diagnostic.base.domain.swsm.SwsmService;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.google.inject.Inject;
import java.time.ZonedDateTime;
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

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/swsm/SwsmParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "delegate",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmService;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmService;)V",
         "getDelegate$eds_domain_swsm",
         "()Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmService;",
         "doInit",
         "",
         "eds-domain-swsm"
   }
)
public class SwsmParticipant extends LegacyParticipant {
   @NotNull
   private final SwsmService delegate;

   @Inject
   public SwsmParticipant(@NotNull SwsmService delegate) {
      super(Swsm.INSTANCE, init$args$0(delegate));
      this.delegate = delegate;
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <T> T init$args$0(SwsmService delegate) {
      Intrinsics.checkNotNullParameter(delegate, "delegate");
      AddressBook addressBook = Swsm.INSTANCE;
      Swsm.DataPoints[] dataPoints = new Swsm.DataPoints[]{
         Swsm.DataPoints.Role.INSTANCE, Swsm.DataPoints.SerialNumber.INSTANCE, Swsm.DataPoints.ExpirationDate.INSTANCE
      };
      return (T)((List)(CollectionsKt.listOf(dataPoints)));
   }

   @NotNull
   public final SwsmService getDelegate$eds_domain_swsm() {
      return this.delegate;
   }

   @Override
   protected void doInit() {
      this.afterInitialization(this.delegate, () -> SwsmParticipant.doInit$lambda$0(this));
   }

   private static final void doInit$lambda$0(SwsmParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.registerMethod(Swsm.Methods.ValidateCertificate.INSTANCE, new SwsmParticipant.doInit$1$1(this$0));
      this$0.registerMethod(Swsm.Methods.GetCurrentCertificate.INSTANCE, new SwsmParticipant.doInit$1$2(this$0));
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getRole(), new SwsmParticipant.doInit$1$3(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getSerialNumber(), new SwsmParticipant.doInit$1$4(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getExpirationDate(), new SwsmParticipant.doInit$1$5(this$0, null)), this$0.getScope());
   }

   public static final void access$update(SwsmParticipant $this, DataPoint d, Object data) {
      $this.update(d, data);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/domain/crypto/ValidationResult;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$1 extends Lambda<Either<ErrorResult, ValidationResult>> implements Function1<Unit, Either<ErrorResult, ValidationResult>> {
      final SwsmParticipant this$0;

      doInit$1$1(SwsmParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, ValidationResult> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate$eds_domain_swsm().validateCertificate();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$2 extends Lambda<Either<ErrorResult, Bes3Certificate>> implements Function1<Unit, Either<ErrorResult, Bes3Certificate>> {
      final SwsmParticipant this$0;

      doInit$1$2(SwsmParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Bes3Certificate> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate$eds_domain_swsm().getCurrentCertificate();
      }
   }

   @DebugMetadata(
      f = "SwsmParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.domain.service.swsm.SwsmParticipant$doInit$1$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmRole;"}
   )
   static final class doInit$1$3 extends SuspendLambda implements Function2<SwsmRole, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SwsmParticipant this$0;

      doInit$1$3(SwsmParticipant $receiver, Continuation $completion) {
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
               SwsmRole it = (SwsmRole)this.L$0;
               SwsmParticipant.access$update(this.this$0, Swsm.DataPoints.Role.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SwsmParticipant.doInit$1$3 continuation = new SwsmParticipant.doInit$1$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable SwsmRole p1, @Nullable Continuation<? super Unit> p2) {
         return ((SwsmParticipant.doInit$1$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SwsmParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.domain.service.swsm.SwsmParticipant$doInit$1$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1$4 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SwsmParticipant this$0;

      doInit$1$4(SwsmParticipant $receiver, Continuation $completion) {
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
               String it = (String)this.L$0;
               SwsmParticipant.access$update(this.this$0, Swsm.DataPoints.SerialNumber.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SwsmParticipant.doInit$1$4 continuation = new SwsmParticipant.doInit$1$4(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable String p1, @Nullable Continuation<? super Unit> p2) {
         return ((SwsmParticipant.doInit$1$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SwsmParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.domain.service.swsm.SwsmParticipant$doInit$1$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Ljava/time/ZonedDateTime;"}
   )
   static final class doInit$1$5 extends SuspendLambda implements Function2<ZonedDateTime, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SwsmParticipant this$0;

      doInit$1$5(SwsmParticipant $receiver, Continuation $completion) {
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
               ZonedDateTime it = (ZonedDateTime)this.L$0;
               SwsmParticipant.access$update(this.this$0, Swsm.DataPoints.ExpirationDate.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SwsmParticipant.doInit$1$5 continuation = new SwsmParticipant.doInit$1$5(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable ZonedDateTime p1, @Nullable Continuation<? super Unit> p2) {
         return ((SwsmParticipant.doInit$1$5)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
