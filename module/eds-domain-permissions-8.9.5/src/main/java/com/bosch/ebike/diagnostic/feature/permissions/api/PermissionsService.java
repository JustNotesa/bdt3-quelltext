package com.bosch.ebike.diagnostic.feature.permissions.api;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permissions;
import com.bosch.ebike.diagnostic.feature.permissions.impl.DonglePermissionSource;
import com.bosch.ebike.diagnostic.feature.permissions.impl.IbdLicensePermissionSource;
import com.bosch.ebike.diagnostic.feature.permissions.impl.ObcPermissionSource;
import com.bosch.ebike.diagnostic.feature.permissions.impl.PermissionSource;
import com.bosch.ebike.diagnostic.feature.permissions.impl.TokenPermissionSource;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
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
   d1 = "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u0015\u001a\u00020\u0016H\u0014J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "dongleSource",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/DonglePermissionSource;",
         "licenseSource",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/IbdLicensePermissionSource;",
         "obcSource",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/ObcPermissionSource;",
         "tokenSource",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/TokenPermissionSource;",
         "(Lcom/bosch/ebike/diagnostic/feature/permissions/impl/DonglePermissionSource;Lcom/bosch/ebike/diagnostic/feature/permissions/impl/IbdLicensePermissionSource;Lcom/bosch/ebike/diagnostic/feature/permissions/impl/ObcPermissionSource;Lcom/bosch/ebike/diagnostic/feature/permissions/impl/TokenPermissionSource;)V",
         "_currentPermissions",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permissions;",
         "currentPermissions",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getCurrentPermissions",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "sources",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/PermissionSource;",
         "doInit",
         "",
         "hasPermission",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "p",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permission;",
         "hasPermissionNow",
         "eds-domain-permissions"
   }
)
public class PermissionsService extends AbstractService {
   @NotNull
   private final MutableStateFlow<Permissions> _currentPermissions;
   @NotNull
   private final StateFlow<Permissions> currentPermissions;
   @NotNull
   private final List<PermissionSource> sources;

   @Inject
   public PermissionsService(
      @NotNull DonglePermissionSource dongleSource,
      @NotNull IbdLicensePermissionSource licenseSource,
      @NotNull ObcPermissionSource obcSource,
      @NotNull TokenPermissionSource tokenSource
   ) {
      super(init$args$0(dongleSource, licenseSource, obcSource, tokenSource));
      this._currentPermissions = AbstractService.Companion.state(Permissions.Companion.getNONE());
      this.currentPermissions = FlowKt.asStateFlow(this._currentPermissions);
      PermissionSource[] var5 = new PermissionSource[]{dongleSource, licenseSource, obcSource, tokenSource};
      this.sources = CollectionsKt.listOf(var5);
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht).
   // Der Rückgabetyp List<? extends IService> sorgt dafür, dass die Varargs-Überladung
   // CollectionsKt.listOf(Object[]) gewählt wird (wie im Kotlin-Bytecode), nicht listOf(Object).
   private static List<? extends IService> init$args$0(DonglePermissionSource dongleSource, IbdLicensePermissionSource licenseSource, ObcPermissionSource obcSource, TokenPermissionSource tokenSource) {
      Intrinsics.checkNotNullParameter(dongleSource, "dongleSource");
      Intrinsics.checkNotNullParameter(licenseSource, "licenseSource");
      Intrinsics.checkNotNullParameter(obcSource, "obcSource");
      Intrinsics.checkNotNullParameter(tokenSource, "tokenSource");
      PermissionSource[] var5 = new PermissionSource[]{dongleSource, licenseSource, obcSource, tokenSource};
      return CollectionsKt.listOf(var5);
   }

   @NotNull
   public final StateFlow<Permissions> getCurrentPermissions() {
      return this.currentPermissions;
   }

   @Override
   protected void doInit() {
      Iterable $this$map$iv = this.sources;
      int $i$f$map = 0;
      Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$map$iv) {
         PermissionSource it = (PermissionSource)item$iv$iv;
         Collection var10 = destination$iv$iv;
         int $i$a$$map$PermissionsService$doInit$1 = 0;
         var10.add(it.getCurrentPermissions());
      }

      $this$map$iv = (Iterable)destination$iv$iv;
      $i$f$map = 0;
      Collection $this$toTypedArray$iv$iv = CollectionsKt.toList($this$map$iv);
      int $i$f$toTypedArray = 0;
      Object[] var10000 = $this$toTypedArray$iv$iv.toArray(new Flow[0]);
      if (var10000 == null) {
         throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      }

      Flow[] flowArray$iv = (Flow[])var10000;
      int $i$f$unsafeFlow = 0;
      FlowKt.launchIn(
         FlowKt.onEach(new PermissionsService$doInit$$inlined$combine$1(flowArray$iv), new PermissionsService.doInit$3(this, null)), this.getScope()
      );
   }

   public boolean hasPermissionNow(@NotNull Permission p) {
      Intrinsics.checkNotNullParameter(p, "p");
      return this.currentPermissions.getValue().get(p);
   }

   @NotNull
   public Flow<Boolean> hasPermission(@NotNull Permission p) {
      Intrinsics.checkNotNullParameter(p, "p");
      Flow $this$map$iv = this.currentPermissions;
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return new PermissionsService$hasPermission$$inlined$map$1($this$unsafeTransform$iv$iv, p);
   }

   public static final MutableStateFlow access$get_currentPermissions$p(PermissionsService $this) {
      return $this._currentPermissions;
   }

   @DebugMetadata(
      f = "PermissionsService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService$doInit$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permissions;"}
   )
   static final class doInit$3 extends SuspendLambda implements Function2<Permissions, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final PermissionsService this$0;

      doInit$3(PermissionsService $receiver, Continuation $completion) {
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
               PermissionsService.access$get_currentPermissions$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         PermissionsService.doInit$3 var3 = new PermissionsService.doInit$3(this.this$0, $completion);
         var3.L$0 = value;
         return (Continuation)var3;
      }

      @Nullable
      public final Object invoke(@NotNull Permissions p1, @Nullable Continuation<? super Unit> p2) {
         return ((PermissionsService.doInit$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
