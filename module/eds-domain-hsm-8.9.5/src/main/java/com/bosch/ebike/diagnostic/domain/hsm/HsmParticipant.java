package com.bosch.ebike.diagnostic.domain.hsm;

import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.ebike.diagnostic.domain.crypto.CertificateVerifier.KnownRoot;
import com.bosch.ebike.diagnostic.domain.hsm.api.HsmService;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.google.inject.Inject;
import com.google.inject.Singleton;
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

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "delegate",
         "Lcom/bosch/ebike/diagnostic/domain/hsm/api/HsmService;",
         "(Lcom/bosch/ebike/diagnostic/domain/hsm/api/HsmService;)V",
         "getDelegate",
         "()Lcom/bosch/ebike/diagnostic/domain/hsm/api/HsmService;",
         "doInit",
         "",
         "eds-domain-hsm"
   }
)
public class HsmParticipant extends LegacyParticipant {
   @NotNull
   private final HsmService delegate;

   @Inject
   public HsmParticipant(@NotNull HsmService delegate) {
      super(Hsm.INSTANCE, CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(delegate, "delegate");
      this.delegate = delegate;
   }

   @NotNull
   public final HsmService getDelegate() {
      return this.delegate;
   }

   @Override
   protected void doInit() {
      this.afterInitialization(this.delegate, () -> HsmParticipant.doInit$lambda$0(this));
   }

   private static final void doInit$lambda$0(HsmParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getRole(), new HsmParticipant.doInit$1$1(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getSerialNumber(), new HsmParticipant.doInit$1$2(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getExpirationDate(), new HsmParticipant.doInit$1$3(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getDongleAdded(), new HsmParticipant.doInit$1$4(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getDongleRemoved(), new HsmParticipant.doInit$1$5(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getClearDongles(), new HsmParticipant.doInit$1$6(this$0, null)), this$0.getScope());
      this$0.registerMethod(Hsm.Methods.GetDongles.INSTANCE, new HsmParticipant.doInit$1$7(this$0));
      this$0.registerMethod(Hsm.Methods.GetCurrentDongleCertificate.INSTANCE, new HsmParticipant.doInit$1$8(this$0));
      this$0.registerMethod(Hsm.Methods.GetSerialNumber.INSTANCE, new HsmParticipant.doInit$1$9(this$0));
      this$0.registerMethod(Hsm.Methods.GetDongleType.INSTANCE, new HsmParticipant.doInit$1$10(this$0));
      this$0.registerMethod(Hsm.Methods.GetDongleRoot.INSTANCE, new HsmParticipant.doInit$1$11(this$0));
      this$0.registerMethod(Hsm.Methods.GetDongleExpirationDate.INSTANCE, new HsmParticipant.doInit$1$12(this$0));
      this$0.registerMethod(Hsm.Methods.GetCertificateSerialNumber.INSTANCE, new HsmParticipant.doInit$1$13(this$0));
      this$0.registerMethod(Hsm.Methods.GetDongleCreationDate.INSTANCE, new HsmParticipant.doInit$1$14(this$0));
      this$0.registerMethod(Hsm.Methods.GetDonglePermissionList.INSTANCE, new HsmParticipant.doInit$1$15(this$0));
      this$0.registerMethod(Hsm.Methods.GetDongleOwnerId.INSTANCE, new HsmParticipant.doInit$1$16(this$0));
      this$0.registerMethod(Hsm.Methods.ValidateCertificate.INSTANCE, new HsmParticipant.doInit$1$17(this$0));
      this$0.getBus().publish(Hsm.Events.ClearDongles.INSTANCE);
   }

   public static final void access$update(HsmParticipant $this, DataPoint d, Object data) {
      $this.update(d, data);
   }

   @DebugMetadata(
      f = "HsmParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.hsm.HsmParticipant$doInit$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/hsm/Dongle;"}
   )
   static final class doInit$1$1 extends SuspendLambda implements Function2<Dongle, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final HsmParticipant this$0;

      doInit$1$1(HsmParticipant $receiver, Continuation $completion) {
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
               Dongle it = (Dongle)this.L$0;
               HsmParticipant.access$update(this.this$0, Hsm.DataPoints.Role.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         HsmParticipant.doInit$1$1 continuation = new HsmParticipant.doInit$1$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Dongle p1, @Nullable Continuation<? super Unit> p2) {
         return ((HsmParticipant.doInit$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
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
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Dongle;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$10 extends Lambda<Either<ErrorResult, Dongle>> implements Function1<Unit, Either<ErrorResult, Dongle>> {
      final HsmParticipant this$0;

      doInit$1$10(HsmParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Dongle> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate().getDongleType();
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
            "Lcom/bosch/ebike/diagnostic/domain/crypto/CertificateVerifier$KnownRoot;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$11 extends Lambda<Either<ErrorResult, KnownRoot>> implements Function1<Unit, Either<ErrorResult, KnownRoot>> {
      final HsmParticipant this$0;

      doInit$1$11(HsmParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, KnownRoot> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate().getDongleRoot();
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
            "Ljava/time/ZonedDateTime;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$12 extends Lambda<Either<ErrorResult, ZonedDateTime>> implements Function1<Unit, Either<ErrorResult, ZonedDateTime>> {
      final HsmParticipant this$0;

      doInit$1$12(HsmParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, ZonedDateTime> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate().getDongleExpirationDate();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$13 extends Lambda<Either<ErrorResult, byte[]>> implements Function1<Unit, Either<ErrorResult, byte[]>> {
      final HsmParticipant this$0;

      doInit$1$13(HsmParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, byte[]> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate().getCertificateSerialNumber();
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
            "Ljava/time/ZonedDateTime;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$14 extends Lambda<Either<ErrorResult, ZonedDateTime>> implements Function1<Unit, Either<ErrorResult, ZonedDateTime>> {
      final HsmParticipant this$0;

      doInit$1$14(HsmParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, ZonedDateTime> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate().getDongleCreationDate();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$15 extends Lambda<Either<ErrorResult, byte[]>> implements Function1<Unit, Either<ErrorResult, byte[]>> {
      final HsmParticipant this$0;

      doInit$1$15(HsmParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, byte[]> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate().getDonglePermissionList();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$16 extends Lambda<Either<ErrorResult, String>> implements Function1<Unit, Either<ErrorResult, String>> {
      final HsmParticipant this$0;

      doInit$1$16(HsmParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, String> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate().getDongleOwnerId();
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
            "Lcom/bosch/ebike/diagnostic/domain/crypto/ValidationResult;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$17 extends Lambda<Either<ErrorResult, ValidationResult>> implements Function1<Unit, Either<ErrorResult, ValidationResult>> {
      final HsmParticipant this$0;

      doInit$1$17(HsmParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, ValidationResult> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate().validateCertificate();
      }
   }

   @DebugMetadata(
      f = "HsmParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.hsm.HsmParticipant$doInit$1$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1$2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final HsmParticipant this$0;

      doInit$1$2(HsmParticipant $receiver, Continuation $completion) {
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
               HsmParticipant.access$update(this.this$0, Hsm.DataPoints.SerialNumber.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         HsmParticipant.doInit$1$2 continuation = new HsmParticipant.doInit$1$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable String p1, @Nullable Continuation<? super Unit> p2) {
         return ((HsmParticipant.doInit$1$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "HsmParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.hsm.HsmParticipant$doInit$1$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Ljava/time/ZonedDateTime;"}
   )
   static final class doInit$1$3 extends SuspendLambda implements Function2<ZonedDateTime, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final HsmParticipant this$0;

      doInit$1$3(HsmParticipant $receiver, Continuation $completion) {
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
               HsmParticipant.access$update(this.this$0, Hsm.DataPoints.ExpirationDate.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         HsmParticipant.doInit$1$3 continuation = new HsmParticipant.doInit$1$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable ZonedDateTime p1, @Nullable Continuation<? super Unit> p2) {
         return ((HsmParticipant.doInit$1$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "HsmParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.hsm.HsmParticipant$doInit$1$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/hsm/Dongle;"}
   )
   static final class doInit$1$4 extends SuspendLambda implements Function2<Dongle, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final HsmParticipant this$0;

      doInit$1$4(HsmParticipant $receiver, Continuation $completion) {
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
               Dongle it = (Dongle)this.L$0;
               this.this$0.getBus().publish(Hsm.Events.DongleAdded.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         HsmParticipant.doInit$1$4 continuation = new HsmParticipant.doInit$1$4(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull Dongle p1, @Nullable Continuation<? super Unit> p2) {
         return ((HsmParticipant.doInit$1$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "HsmParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.hsm.HsmParticipant$doInit$1$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/hsm/Dongle;"}
   )
   static final class doInit$1$5 extends SuspendLambda implements Function2<Dongle, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final HsmParticipant this$0;

      doInit$1$5(HsmParticipant $receiver, Continuation $completion) {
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
               Dongle it = (Dongle)this.L$0;
               this.this$0.getBus().publish(Hsm.Events.DongleRemoved.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         HsmParticipant.doInit$1$5 continuation = new HsmParticipant.doInit$1$5(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull Dongle p1, @Nullable Continuation<? super Unit> p2) {
         return ((HsmParticipant.doInit$1$5)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "HsmParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.hsm.HsmParticipant$doInit$1$6"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "it"}
   )
   static final class doInit$1$6 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final HsmParticipant this$0;

      doInit$1$6(HsmParticipant $receiver, Continuation $completion) {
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
               Unit it = (Unit)this.L$0;
               this.this$0.getBus().publish(Hsm.Events.ClearDongles.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         HsmParticipant.doInit$1$6 continuation = new HsmParticipant.doInit$1$6(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull Unit p1, @Nullable Continuation<? super Unit> p2) {
         return ((HsmParticipant.doInit$1$6)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\n\u00a2\u0006\u0004\b\u0007\u0010\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Dongle;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$7
      extends Lambda
      implements Function1 {
      final HsmParticipant this$0;

      doInit$1$7(HsmParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, List<Dongle>> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate().getDongles();
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1) {
         return this.invoke((Unit)p1);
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
   static final class doInit$1$8 extends Lambda<Either<ErrorResult, Bes3Certificate>> implements Function1<Unit, Either<ErrorResult, Bes3Certificate>> {
      final HsmParticipant this$0;

      doInit$1$8(HsmParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Bes3Certificate> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate().getCurrentDongleCertificate();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$9 extends Lambda<Either<ErrorResult, String>> implements Function1<Unit, Either<ErrorResult, String>> {
      final HsmParticipant this$0;

      doInit$1$9(HsmParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, String> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate().getSerialNumber1();
      }
   }
}
