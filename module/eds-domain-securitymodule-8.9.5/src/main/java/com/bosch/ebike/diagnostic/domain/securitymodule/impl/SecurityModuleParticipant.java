package com.bosch.ebike.diagnostic.domain.securitymodule.impl;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModule;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModuleService;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/impl/SecurityModuleParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "delegate",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleService;",
         "(Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleService;)V",
         "getDelegate$eds_domain_securitymodule",
         "()Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleService;",
         "doInit",
         "",
         "Companion",
         "eds-domain-securitymodule"
   }
)
public final class SecurityModuleParticipant extends LegacyParticipant {
   @NotNull
   public static final SecurityModuleParticipant.Companion Companion = new SecurityModuleParticipant.Companion(null);
   @NotNull
   private final SecurityModuleService delegate;
   @NotNull
   private static final Logger LOGGER;

   @Inject
   private SecurityModuleParticipant(SecurityModuleService delegate) {
      super(SecurityModule.INSTANCE, init$args$0(delegate));
      this.delegate = delegate;
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <T> T init$args$0(SecurityModuleService delegate) {
      AddressBook addressBook = SecurityModule.INSTANCE;
      SecurityModule.DataPoints[] dataPoints = new SecurityModule.DataPoints[]{
         SecurityModule.DataPoints.IsSoftwareSecurityModule.INSTANCE,
         SecurityModule.DataPoints.SerialNumber.INSTANCE,
         SecurityModule.DataPoints.ExpirationDate.INSTANCE
      };
      return (T)((List)(CollectionsKt.listOf(dataPoints)));
   }

   @NotNull
   public final SecurityModuleService getDelegate$eds_domain_securitymodule() {
      return this.delegate;
   }

   @Override
   protected void doInit() {
      this.afterInitialization(this.delegate, () -> SecurityModuleParticipant.doInit$lambda$0(this));
   }

   private static final void doInit$lambda$0(SecurityModuleParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.isSoftwareSecurityModule(), new SecurityModuleParticipant.doInit$1$1(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getSerialNumber(), new SecurityModuleParticipant.doInit$1$2(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getExpirationDate(), new SecurityModuleParticipant.doInit$1$3(this$0, null)), this$0.getScope());
      this$0.registerMethod(SecurityModule.Methods.ValidateCertificate.INSTANCE, new SecurityModuleParticipant.doInit$1$4(this$0));
      this$0.registerMethod(SecurityModule.Methods.GetCurrentCertificate.INSTANCE, new SecurityModuleParticipant.doInit$1$5(this$0));
   }

   public static final void access$update(SecurityModuleParticipant $this, DataPoint d, Object data) {
      $this.update(d, data);
   }

   static {
      Logger loggerRaw = LoggerFactory.getLogger(SecurityModuleParticipant.class);
      Intrinsics.checkNotNullExpressionValue(loggerRaw, "getLogger(SecurityModuleParticipant::class.java)");
      LOGGER = loggerRaw;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/impl/SecurityModuleParticipant$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "eds-domain-securitymodule"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "SecurityModuleParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.securitymodule.impl.SecurityModuleParticipant$doInit$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1$1 extends SuspendLambda implements Function2<Object, Object, Object> {
      int label;
      boolean Z$0;
      final SecurityModuleParticipant this$0;

      doInit$1$1(SecurityModuleParticipant $receiver, Continuation $completion) {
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
               boolean it = this.Z$0;
               SecurityModuleParticipant.access$update(this.this$0, SecurityModule.DataPoints.IsSoftwareSecurityModule.INSTANCE, Boxing.boxBoolean(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SecurityModuleParticipant.doInit$1$1 continuation = new SecurityModuleParticipant.doInit$1$1(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((SecurityModuleParticipant.doInit$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert).
      // Achtung: das Boolean muss explizit entboxt werden, sonst wählt javac in Phase 1
      // (nur Widening Reference Conversion) wieder diese Brücke selbst -> Rekursion.
      public Object invoke(Object p1, Object p2) {
         return this.invoke(((Boolean)p1).booleanValue(), (Continuation)p2);
      }
   }

   @DebugMetadata(
      f = "SecurityModuleParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.securitymodule.impl.SecurityModuleParticipant$doInit$1$2"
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
      final SecurityModuleParticipant this$0;

      doInit$1$2(SecurityModuleParticipant $receiver, Continuation $completion) {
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
               SecurityModuleParticipant.access$update(this.this$0, SecurityModule.DataPoints.SerialNumber.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SecurityModuleParticipant.doInit$1$2 continuation = new SecurityModuleParticipant.doInit$1$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable String p1, @Nullable Continuation<? super Unit> p2) {
         return ((SecurityModuleParticipant.doInit$1$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SecurityModuleParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.securitymodule.impl.SecurityModuleParticipant$doInit$1$3"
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
      final SecurityModuleParticipant this$0;

      doInit$1$3(SecurityModuleParticipant $receiver, Continuation $completion) {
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
               SecurityModuleParticipant.access$update(this.this$0, SecurityModule.DataPoints.ExpirationDate.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SecurityModuleParticipant.doInit$1$3 continuation = new SecurityModuleParticipant.doInit$1$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable ZonedDateTime p1, @Nullable Continuation<? super Unit> p2) {
         return ((SecurityModuleParticipant.doInit$1$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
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
   static final class doInit$1$4 extends Lambda<Either<ErrorResult, ValidationResult>> implements Function1<Unit, Either<ErrorResult, ValidationResult>> {
      final SecurityModuleParticipant this$0;

      doInit$1$4(SecurityModuleParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, ValidationResult> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate$eds_domain_securitymodule().validateCertificate();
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
   static final class doInit$1$5 extends Lambda<Either<ErrorResult, Bes3Certificate>> implements Function1<Unit, Either<ErrorResult, Bes3Certificate>> {
      final SecurityModuleParticipant this$0;

      doInit$1$5(SecurityModuleParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Bes3Certificate> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate$eds_domain_securitymodule().getCurrentCertificate();
      }
   }
}
