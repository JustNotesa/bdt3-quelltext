package com.bosch.ebike.diagnostic.feature.permissions.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.feature.permissions.api.ObcPermissionsFacade;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permissions;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0014J\f\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/ObcPermissionSource;",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/PermissionSource;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "obcPermissionFacade",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/ObcPermissionsFacade;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/feature/permissions/api/ObcPermissionsFacade;)V",
         "computePermissions",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permissions;",
         "doInit",
         "",
         "flowOfDependencies",
         "Lkotlinx/coroutines/flow/Flow;",
         "eds-domain-permissions"
   }
)
public final class ObcPermissionSource extends PermissionSource {
   @NotNull
   private final Bus bus;
   @NotNull
   private final ObcPermissionsFacade obcPermissionFacade;

   @Inject
   public ObcPermissionSource(@NotNull Bus bus, @NotNull ObcPermissionsFacade obcPermissionFacade) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(obcPermissionFacade, "obcPermissionFacade");
      this.bus = bus;
      this.obcPermissionFacade = obcPermissionFacade;
   }

   @Override
   protected void doInit() {
      Flow $this$filter$iv = this.obcPermissionFacade.isInitialized();
      int $i$f$filter = 0;
      Flow $this$unsafeTransform$iv$iv = $this$filter$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      FlowKt.launchIn(
         FlowKt.onEach(new ObcPermissionSource$doInit$$inlined$filter$1($this$unsafeTransform$iv$iv), new ObcPermissionSource.doInit$2(this, null)),
         this.getScope()
      );
      this.setupPermissionsState();
   }

   @NotNull
   @Override
   protected Flow<?> flowOfDependencies() {
      return BusFlowKt.busFlow(this.bus, AccessToken.INSTANCE);
   }

   @NotNull
   @Override
   protected Permissions computePermissions() {
      if (this.bus.read(AccessToken.INSTANCE) == null) {
         return Permissions.Companion.getNONE();
      } else {
         Either permissionResult = this.obcPermissionFacade.getPermissions();
         if (permissionResult.isLeft()) {
            AbstractService.Companion.getLOGGER().debug(((ErrorResult)permissionResult.getLeft()).toString());
            return Permissions.Companion.getNONE();
         } else {
            Object var10000 = permissionResult.getRight();
            Intrinsics.checkNotNullExpressionValue(var10000, "permissionResult.right");
            return (Permissions)var10000;
         }
      }
   }

   @DebugMetadata(
      f = "ObcPermissionSource.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.permissions.impl.ObcPermissionSource$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<Object, Object, Object> {
      int label;
      final ObcPermissionSource this$0;

      doInit$2(ObcPermissionSource $receiver, Continuation $completion) {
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
               this.this$0.forceRecalculate();
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation)new ObcPermissionSource.doInit$2(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((ObcPermissionSource.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert).
      // Achtung: das Boolean muss hier entpackt werden, sonst bindet der Aufruf
      // an invoke(Object,Object) und die Brücke ruft sich selbst auf (Rekursion).
      public Object invoke(Object p1, Object p2) {
         return this.invoke(((Boolean)p1).booleanValue(), (Continuation)p2);
      }
   }
}
