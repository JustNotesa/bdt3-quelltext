package com.bosch.ebike.diagnostic.feature.permissions.impl;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permissions;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u000f\u001a\u00020\bH$J\f\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0011H$J\b\u0010\u0012\u001a\u00020\u0013H\u0004J\b\u0010\u0014\u001a\u00020\u0013H\u0004R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/PermissionSource;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "dependencies",
         "",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "(Ljava/util/List;)V",
         "_currentPermissions",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permissions;",
         "_forceRecalculate",
         "",
         "currentPermissions",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getCurrentPermissions",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "computePermissions",
         "flowOfDependencies",
         "Lkotlinx/coroutines/flow/Flow;",
         "forceRecalculate",
         "",
         "setupPermissionsState",
         "eds-domain-permissions"
   }
)
public abstract class PermissionSource extends AbstractService {
   @NotNull
   private final MutableStateFlow<Permissions> _currentPermissions;
   @NotNull
   private final StateFlow<Permissions> currentPermissions;
   @NotNull
   private final MutableStateFlow<Boolean> _forceRecalculate;

   public PermissionSource(@NotNull List<? extends IService> dependencies) {
      super(dependencies);
      Intrinsics.checkNotNullParameter(dependencies, "dependencies");
      this._currentPermissions = AbstractService.Companion.state(Permissions.Companion.getNONE());
      this.currentPermissions = FlowKt.asStateFlow(this._currentPermissions);
      this._forceRecalculate = AbstractService.Companion.state(false);
   }

   @NotNull
   public final StateFlow<Permissions> getCurrentPermissions() {
      return this.currentPermissions;
   }

   protected final void setupPermissionsState() {
      Flow[] flows$iv = new Flow[]{this._forceRecalculate, this.flowOfDependencies()};
      flows$iv = flows$iv;
      int $i$f$combine = 0;
      int $i$f$unsafeFlow = 0;
      FlowKt.launchIn(
         FlowKt.onEach(new PermissionSource$setupPermissionsState$$inlined$combine$1(flows$iv, this), new PermissionSource.setupPermissionsState$2(this, null)),
         this.getScope()
      );
   }

   @NotNull
   protected abstract Flow<?> flowOfDependencies();

   @NotNull
   protected abstract Permissions computePermissions();

   protected final void forceRecalculate() {
      MutableStateFlow $this$update$iv = this._forceRecalculate;
      int $i$f$update = 0;

      Object prevValue$iv;
      Object nextValue$iv;
      do {
         prevValue$iv = $this$update$iv.getValue();
         nextValue$iv = (Boolean)prevValue$iv;
         int $i$a$$update$PermissionSource$forceRecalculate$1 = 0;
         nextValue$iv = !nextValue$iv;
      } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
   }

   public static final MutableStateFlow access$get_currentPermissions$p(PermissionSource $this) {
      return $this._currentPermissions;
   }

   @DebugMetadata(
      f = "PermissionSource.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.permissions.impl.PermissionSource$setupPermissionsState$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permissions;"}
   )
   static final class setupPermissionsState$2 extends SuspendLambda implements Function2<Permissions, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final PermissionSource this$0;

      setupPermissionsState$2(PermissionSource $receiver, Continuation<? super PermissionSource.setupPermissionsState$2> $completion) {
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
               Permissions it = (Permissions)this.L$0;
               PermissionSource.access$get_currentPermissions$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         PermissionSource.setupPermissionsState$2 var3 = new PermissionSource.setupPermissionsState$2(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull Permissions p1, @Nullable Continuation<? super Unit> p2) {
         return ((PermissionSource.setupPermissionsState$2)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
