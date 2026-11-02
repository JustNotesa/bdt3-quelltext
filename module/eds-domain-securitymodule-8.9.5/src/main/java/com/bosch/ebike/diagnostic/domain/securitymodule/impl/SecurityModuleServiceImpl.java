package com.bosch.ebike.diagnostic.domain.securitymodule.impl;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleModule;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleRole;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModuleService;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\u0014\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dH\u0016J\u0014\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020!0\u001dH\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0014\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/impl/SecurityModuleServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleService;",
         "registry",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/impl/SecurityModuleRegistryImpl;",
         "(Lcom/bosch/ebike/diagnostic/domain/securitymodule/impl/SecurityModuleRegistryImpl;)V",
         "_expirationDate",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Ljava/time/ZonedDateTime;",
         "_isSoftwareSecurityModule",
         "",
         "_role",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleRole;",
         "_serialNumber",
         "",
         "currentSecurityModule",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleModule;",
         "expirationDate",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getExpirationDate",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "isSoftwareSecurityModule",
         "role",
         "getRole",
         "serialNumber",
         "getSerialNumber",
         "doInit",
         "",
         "getCurrentCertificate",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
         "validateCertificate",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/ValidationResult;",
         "Companion",
         "eds-domain-securitymodule"
   }
)
public final class SecurityModuleServiceImpl extends AbstractService implements SecurityModuleService {
   @NotNull
   public static final SecurityModuleServiceImpl.Companion Companion = new SecurityModuleServiceImpl.Companion(null);
   @NotNull
   private final SecurityModuleRegistryImpl registry;
   @NotNull
   private final MutableStateFlow<Boolean> _isSoftwareSecurityModule;
   @NotNull
   private final MutableStateFlow<String> _serialNumber;
   @NotNull
   private final MutableStateFlow<ZonedDateTime> _expirationDate;
   @NotNull
   private final MutableStateFlow<SecurityModuleRole> _role;
   @NotNull
   private final MutableStateFlow<SecurityModuleModule> currentSecurityModule;
   @NotNull
   private static final Logger LOGGER;

   @Inject
   public SecurityModuleServiceImpl(@NotNull SecurityModuleRegistryImpl registry) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(registry, "registry");
      this.registry = registry;
      this._isSoftwareSecurityModule = AbstractService.Companion.state(false);
      this._serialNumber = AbstractService.Companion.state();
      this._expirationDate = AbstractService.Companion.state();
      this._role = AbstractService.Companion.state();
      this.currentSecurityModule = AbstractService.Companion.state();
   }

   @NotNull
   @Override
   public StateFlow<Boolean> isSoftwareSecurityModule() {
      return FlowKt.asStateFlow(this._isSoftwareSecurityModule);
   }

   @NotNull
   @Override
   public StateFlow<String> getSerialNumber() {
      return FlowKt.asStateFlow(this._serialNumber);
   }

   @NotNull
   @Override
   public StateFlow<ZonedDateTime> getExpirationDate() {
      return FlowKt.asStateFlow(this._expirationDate);
   }

   @NotNull
   @Override
   public StateFlow<SecurityModuleRole> getRole() {
      return FlowKt.asStateFlow(this._role);
   }

   @Override
   protected void doInit() {
      Flow $this$flatMapLatest$iv = this.registry.getImplementations$eds_domain_securitymodule();
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.transformLatest($this$flatMapLatest$iv, new SecurityModuleServiceImpl$doInit$$inlined$flatMapLatest$1(null)),
            new SecurityModuleServiceImpl.doInit$2(this, null)
         ),
         this.getScope()
      );
      $this$flatMapLatest$iv = this.currentSecurityModule;
      Flow $this$unsafeTransform$iv$iv = $this$flatMapLatest$iv;
      FlowKt.launchIn(
         FlowKt.onEach(new SecurityModuleServiceImpl$doInit$$inlined$map$1($this$unsafeTransform$iv$iv), new SecurityModuleServiceImpl.doInit$4(this, null)),
         this.getScope()
      );
      $this$flatMapLatest$iv = this.currentSecurityModule;
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.transformLatest($this$flatMapLatest$iv, new SecurityModuleServiceImpl$doInit$$inlined$flatMapLatest$2(null)),
            new SecurityModuleServiceImpl.doInit$6(this, null)
         ),
         this.getScope()
      );
      $this$flatMapLatest$iv = this.currentSecurityModule;
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.transformLatest($this$flatMapLatest$iv, new SecurityModuleServiceImpl$doInit$$inlined$flatMapLatest$3(null)),
            new SecurityModuleServiceImpl.doInit$8(this, null)
         ),
         this.getScope()
      );
      $this$flatMapLatest$iv = this.currentSecurityModule;
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.transformLatest($this$flatMapLatest$iv, new SecurityModuleServiceImpl$doInit$$inlined$flatMapLatest$4(null)),
            new SecurityModuleServiceImpl.doInit$10(this, null)
         ),
         this.getScope()
      );
   }

   @NotNull
   @Override
   public Either<ErrorResult, ValidationResult> validateCertificate() {
      SecurityModuleModule currentSecurityModuleValue = this.currentSecurityModule.getValue();
      if (currentSecurityModuleValue != null) {
         Either validationResult = currentSecurityModuleValue.validateCertificate();
         if (validationResult != null) {
            return validationResult;
         }
      }

      Either noSecurityModuleResult = Either.left(new ErrorMessage("No security module available"));
      Intrinsics.checkNotNullExpressionValue(noSecurityModuleResult, "left(\n      ErrorResult.\u2026urity module available\"))");
      return noSecurityModuleResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Bes3Certificate> getCurrentCertificate() {
      SecurityModuleModule currentSecurityModuleValue = this.currentSecurityModule.getValue();
      if (currentSecurityModuleValue != null) {
         Either certificateResult = currentSecurityModuleValue.getCurrentCertificate();
         if (certificateResult != null) {
            return certificateResult;
         }
      }

      Either noSecurityModuleResult = Either.left(new ErrorMessage("No security module available"));
      Intrinsics.checkNotNullExpressionValue(noSecurityModuleResult, "left(\n      ErrorResult.\u2026urity module available\"))");
      return noSecurityModuleResult;
   }

   public static final MutableStateFlow access$getCurrentSecurityModule$p(SecurityModuleServiceImpl $this) {
      return $this.currentSecurityModule;
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   private static final Logger access$getLOGGER$cp$SecurityModuleServiceImpl() {
      return LOGGER;
   }

   public static final MutableStateFlow access$get_isSoftwareSecurityModule$p(SecurityModuleServiceImpl $this) {
      return $this._isSoftwareSecurityModule;
   }

   public static final MutableStateFlow access$get_serialNumber$p(SecurityModuleServiceImpl $this) {
      return $this._serialNumber;
   }

   public static final MutableStateFlow access$get_expirationDate$p(SecurityModuleServiceImpl $this) {
      return $this._expirationDate;
   }

   public static final MutableStateFlow access$get_role$p(SecurityModuleServiceImpl $this) {
      return $this._role;
   }

   static {
      Logger loggerRaw = LoggerFactory.getLogger(SecurityModuleServiceImpl.class);
      Intrinsics.checkNotNullExpressionValue(loggerRaw, "getLogger(SecurityModuleServiceImpl::class.java)");
      LOGGER = loggerRaw;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/impl/SecurityModuleServiceImpl$Companion;",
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
      f = "SecurityModuleServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.securitymodule.impl.SecurityModuleServiceImpl$doInit$10"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleRole;"}
   )
   static final class doInit$10 extends SuspendLambda implements Function2<SecurityModuleRole, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SecurityModuleServiceImpl this$0;

      doInit$10(SecurityModuleServiceImpl $receiver, Continuation $completion) {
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
               SecurityModuleRole it = (SecurityModuleRole)this.L$0;
               SecurityModuleServiceImpl.access$get_role$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SecurityModuleServiceImpl.doInit$10 continuation = new SecurityModuleServiceImpl.doInit$10(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable SecurityModuleRole p1, @Nullable Continuation<? super Unit> p2) {
         return ((SecurityModuleServiceImpl.doInit$10)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SecurityModuleServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.securitymodule.impl.SecurityModuleServiceImpl$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleModule;"}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<SecurityModuleModule, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SecurityModuleServiceImpl this$0;

      doInit$2(SecurityModuleServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               SecurityModuleModule it;
               Object[] formatArgs;
               String serialNumber;
               Logger logger;
               label21: {
                  ResultKt.throwOnFailure($result);
                  it = (SecurityModuleModule)this.L$0;
                  SecurityModuleServiceImpl.access$getCurrentSecurityModule$p(this.this$0).setValue(it);
                  logger = SecurityModuleServiceImpl.access$getLOGGER$cp$SecurityModuleServiceImpl();
                  formatArgs = new Object[]{it, null, null};
                  if (it != null) {
                     StateFlow serialNumberFlow = it.getSerialNumber();
                     if (serialNumberFlow != null) {
                        serialNumber = (String)serialNumberFlow.getValue();
                        break label21;
                     }
                  }

                  serialNumber = null;
               }

               formatArgs[1] = serialNumber;
               formatArgs[2] = it != null ? Boxing.boxBoolean(it.isSoftwareSecurityModule()) : null;
               logger.info("Current security module changed {}, Serial number: {}, Is SWSM: {}", formatArgs);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SecurityModuleServiceImpl.doInit$2 continuation = new SecurityModuleServiceImpl.doInit$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable SecurityModuleModule p1, @Nullable Continuation<? super Unit> p2) {
         return ((SecurityModuleServiceImpl.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SecurityModuleServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.securitymodule.impl.SecurityModuleServiceImpl$doInit$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$4 extends SuspendLambda implements Function2<Object, Object, Object> {
      int label;
      boolean Z$0;
      final SecurityModuleServiceImpl this$0;

      doInit$4(SecurityModuleServiceImpl $receiver, Continuation $completion) {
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
               SecurityModuleServiceImpl.access$get_isSoftwareSecurityModule$p(this.this$0).setValue(Boxing.boxBoolean(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SecurityModuleServiceImpl.doInit$4 continuation = new SecurityModuleServiceImpl.doInit$4(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((SecurityModuleServiceImpl.doInit$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert).
      // Achtung: das Boolean muss explizit entboxt werden, sonst wählt javac in Phase 1
      // (nur Widening Reference Conversion) wieder diese Brücke selbst -> Rekursion.
      public Object invoke(Object p1, Object p2) {
         return this.invoke(((Boolean)p1).booleanValue(), (Continuation)p2);
      }
   }

   @DebugMetadata(
      f = "SecurityModuleServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.securitymodule.impl.SecurityModuleServiceImpl$doInit$6"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$6 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SecurityModuleServiceImpl this$0;

      doInit$6(SecurityModuleServiceImpl $receiver, Continuation $completion) {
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
               SecurityModuleServiceImpl.access$get_serialNumber$p(this.this$0).setValue(it);
               SecurityModuleServiceImpl.access$getLOGGER$cp$SecurityModuleServiceImpl().info("Current security module serial number changed: {}", it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SecurityModuleServiceImpl.doInit$6 continuation = new SecurityModuleServiceImpl.doInit$6(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable String p1, @Nullable Continuation<? super Unit> p2) {
         return ((SecurityModuleServiceImpl.doInit$6)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SecurityModuleServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.securitymodule.impl.SecurityModuleServiceImpl$doInit$8"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Ljava/time/ZonedDateTime;"}
   )
   static final class doInit$8 extends SuspendLambda implements Function2<ZonedDateTime, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SecurityModuleServiceImpl this$0;

      doInit$8(SecurityModuleServiceImpl $receiver, Continuation $completion) {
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
               SecurityModuleServiceImpl.access$get_expirationDate$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SecurityModuleServiceImpl.doInit$8 continuation = new SecurityModuleServiceImpl.doInit$8(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable ZonedDateTime p1, @Nullable Continuation<? super Unit> p2) {
         return ((SecurityModuleServiceImpl.doInit$8)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
