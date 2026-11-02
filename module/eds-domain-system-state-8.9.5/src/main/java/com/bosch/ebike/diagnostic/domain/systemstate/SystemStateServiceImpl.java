package com.bosch.ebike.diagnostic.domain.systemstate;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.DongleRole.DataPoints.CurrentDongleRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.WorkerMode;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.domain.systemstate.context.ContextService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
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
import kotlin.jvm.internal.Intrinsics;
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
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\nH\u0016J\b\u0010\u001c\u001a\u00020\nH\u0016J\b\u0010\u001d\u001a\u00020\nH\u0016R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0010X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0010X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0010X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "contextService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/ContextService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/domain/systemstate/context/ContextService;Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "_hasValidCertificate",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "_isInOemWorkerMode",
         "_isLoggedIn",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "currentContext",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
         "getCurrentContext",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "hasValidCertificate",
         "getHasValidCertificate",
         "isInOemWorkerMode",
         "isLoggedIn",
         "doInit",
         "",
         "getCurrentContextNow",
         "hasValidCertificateNow",
         "isInOemWorkerModeNow",
         "isLoggedInNow",
         "eds-domain-system-state"
   }
)
public final class SystemStateServiceImpl extends AbstractService implements SystemStateService {
   @NotNull
   private final ContextService contextService;
   @NotNull
   private final Bus bus;
   @NotNull
   private final MutableStateFlow<Boolean> _isInOemWorkerMode;
   @NotNull
   private final MutableStateFlow<Boolean> _isLoggedIn;
   @NotNull
   private final MutableStateFlow<Boolean> _hasValidCertificate;
   @NotNull
   private final StateFlow<Boolean> isInOemWorkerMode;
   @NotNull
   private final StateFlow<Boolean> isLoggedIn;
   @NotNull
   private final StateFlow<Context> currentContext;
   @NotNull
   private final StateFlow<Boolean> hasValidCertificate;

   @Inject
   public SystemStateServiceImpl(@NotNull ContextService contextService, @NotNull Bus bus) {
      super(CollectionsKt.listOf(contextService));
      Intrinsics.checkNotNullParameter(contextService, "contextService");
      Intrinsics.checkNotNullParameter(bus, "bus");
      this.contextService = contextService;
      this.bus = bus;
      this._isInOemWorkerMode = AbstractService.Companion.state(false);
      this._isLoggedIn = AbstractService.Companion.state(false);
      this._hasValidCertificate = AbstractService.Companion.state(false);
      this.isInOemWorkerMode = FlowKt.asStateFlow(this._isInOemWorkerMode);
      this.isLoggedIn = FlowKt.asStateFlow(this._isLoggedIn);
      this.currentContext = this.contextService.getCurrentContext$eds_domain_system_state();
      this.hasValidCertificate = FlowKt.asStateFlow(this._hasValidCertificate);
   }

   @NotNull
   public final Bus getBus() {
      return this.bus;
   }

   @NotNull
   @Override
   public StateFlow<Boolean> isInOemWorkerMode() {
      return this.isInOemWorkerMode;
   }

   @NotNull
   @Override
   public StateFlow<Boolean> isLoggedIn() {
      return this.isLoggedIn;
   }

   @NotNull
   @Override
   public StateFlow<Context> getCurrentContext() {
      return this.currentContext;
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getHasValidCertificate() {
      return this.hasValidCertificate;
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(FlowKt.onEach(BusFlowKt.busFlow(this.bus, WorkerMode.INSTANCE), new SystemStateServiceImpl.doInit$1(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(BusFlowKt.busFlow(this.bus, IsLoggedIn.INSTANCE), new SystemStateServiceImpl.doInit$2(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(BusFlowKt.busFlow(this.bus, CurrentDongleRole.INSTANCE), new SystemStateServiceImpl.doInit$3(this, null)), this.getScope());
   }

   @NotNull
   @Override
   public Context getCurrentContextNow() {
      return this.contextService.getCurrentContextNow$eds_domain_system_state();
   }

   @Override
   public boolean isInOemWorkerModeNow() {
      return this._isInOemWorkerMode.getValue();
   }

   @Override
   public boolean isLoggedInNow() {
      return this._isLoggedIn.getValue();
   }

   @Override
   public boolean hasValidCertificateNow() {
      return this._hasValidCertificate.getValue();
   }

   public static final MutableStateFlow access$get_isInOemWorkerMode$p(SystemStateServiceImpl $this) {
      return $this._isInOemWorkerMode;
   }

   public static final MutableStateFlow access$get_isLoggedIn$p(SystemStateServiceImpl $this) {
      return $this._isLoggedIn;
   }

   public static final MutableStateFlow access$get_hasValidCertificate$p(SystemStateServiceImpl $this) {
      return $this._hasValidCertificate;
   }

   @DebugMetadata(
      f = "SystemStateServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.systemstate.SystemStateServiceImpl$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SystemStateServiceImpl this$0;

      doInit$1(SystemStateServiceImpl $receiver, Continuation $completion) {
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
               Boolean it = (Boolean)this.L$0;
               SystemStateServiceImpl.access$get_isInOemWorkerMode$p(this.this$0).setValue(Boxing.boxBoolean(Intrinsics.areEqual(it, Boxing.boxBoolean(true))));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SystemStateServiceImpl.doInit$1 continuation = new SystemStateServiceImpl.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((SystemStateServiceImpl.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SystemStateServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.systemstate.SystemStateServiceImpl$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SystemStateServiceImpl this$0;

      doInit$2(SystemStateServiceImpl $receiver, Continuation $completion) {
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
               Boolean it = (Boolean)this.L$0;
               SystemStateServiceImpl.access$get_isLoggedIn$p(this.this$0).setValue(Boxing.boxBoolean(Intrinsics.areEqual(it, Boxing.boxBoolean(true))));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SystemStateServiceImpl.doInit$2 continuation = new SystemStateServiceImpl.doInit$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((SystemStateServiceImpl.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SystemStateServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.systemstate.SystemStateServiceImpl$doInit$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;"}
   )
   static final class doInit$3 extends SuspendLambda implements Function2<RoleType, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SystemStateServiceImpl this$0;

      doInit$3(SystemStateServiceImpl $receiver, Continuation $completion) {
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
               RoleType it = (RoleType)this.L$0;
               SystemStateServiceImpl.access$get_hasValidCertificate$p(this.this$0).setValue(Boxing.boxBoolean(it != null ? it.isDongle() : false));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SystemStateServiceImpl.doInit$3 continuation = new SystemStateServiceImpl.doInit$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable RoleType p1, @Nullable Continuation<? super Unit> p2) {
         return ((SystemStateServiceImpl.doInit$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
