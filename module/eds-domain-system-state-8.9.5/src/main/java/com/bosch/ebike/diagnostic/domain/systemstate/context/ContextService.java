package com.bosch.ebike.diagnostic.domain.systemstate.context;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0014J\r\u0010\u000e\u001a\u00020\u0007H\u0000\u00a2\u0006\u0002\b\u000fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/ContextService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "_currentContext",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
         "currentContext",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getCurrentContext$eds_domain_system_state",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "doInit",
         "",
         "getCurrentContextNow",
         "getCurrentContextNow$eds_domain_system_state",
         "eds-domain-system-state"
   }
)
public final class ContextService extends AbstractService {
   @NotNull
   private final Bus bus;
   @NotNull
   private final MutableStateFlow<Context> _currentContext;
   @NotNull
   private final StateFlow<Context> currentContext;

   @Inject
   public ContextService(@NotNull Bus bus) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(bus, "bus");
      this.bus = bus;
      this._currentContext = AbstractService.Companion.state(Context.IBD);
      this.currentContext = FlowKt.asStateFlow(this._currentContext);
   }

   @NotNull
   public final StateFlow<Context> getCurrentContext$eds_domain_system_state() {
      return this.currentContext;
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(FlowKt.onEach(BusFlowKt.busFlow(this.bus, CurrentRole.INSTANCE), new ContextService.doInit$1(this, null)), this.getScope());
   }

   @NotNull
   public final Context getCurrentContextNow$eds_domain_system_state() {
      return this.currentContext.getValue();
   }

   public static final MutableStateFlow access$get_currentContext$p(ContextService $this) {
      return $this._currentContext;
   }

   @DebugMetadata(
      f = "ContextService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.systemstate.context.ContextService$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<RoleType, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ContextService this$0;

      doInit$1(ContextService $receiver, Continuation $completion) {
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
               if (it != null) {
                  RoleType roleType = it;
                  ContextService service = this.this$0;
                  RoleType it$1 = roleType;

                  ContextService.access$get_currentContext$p(service).setValue(switch (ContextService.doInit$1.WhenMappings.$EnumSwitchMapping$0[it$1.ordinal()]) {
                     case 1, 2, 3 -> Context.OEM;
                     case 4 -> Context.SP;
                     case 5 -> Context.UNKNOWN;
                     default -> Context.IBD;
                  });
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ContextService.doInit$1 continuation = new ContextService.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable RoleType p1, @Nullable Continuation<? super Unit> p2) {
         return ((ContextService.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // $FF: synthetic class
      // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
      public static final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] roleTypeMapping = new int[com.bosch.ebike.diagnostic.common.common.data.RoleType.values().length];
            roleTypeMapping[com.bosch.ebike.diagnostic.common.common.data.RoleType.OEM.ordinal()] = 1;
            roleTypeMapping[com.bosch.ebike.diagnostic.common.common.data.RoleType.OEM_OFFLINE.ordinal()] = 2;
            roleTypeMapping[com.bosch.ebike.diagnostic.common.common.data.RoleType.OEM_WORKER.ordinal()] = 3;
            roleTypeMapping[com.bosch.ebike.diagnostic.common.common.data.RoleType.SP.ordinal()] = 4;
            roleTypeMapping[com.bosch.ebike.diagnostic.common.common.data.RoleType.UNKNOWN.ordinal()] = 5;
            $EnumSwitchMapping$0 = roleTypeMapping;
         }
      }
   }
}
