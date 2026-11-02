package com.bosch.ebike.diagnostic.feature.permissions.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.LicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.CurrentLicenseState;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permissions;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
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
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\u000bH\u0014J\f\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/IbdLicensePermissionSource;",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/PermissionSource;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "stateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;)V",
         "ibdPermissions",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permissions;",
         "computePermissions",
         "doInit",
         "",
         "flowOfDependencies",
         "Lkotlinx/coroutines/flow/Flow;",
         "eds-domain-permissions"
   }
)
public final class IbdLicensePermissionSource extends PermissionSource {
   @NotNull
   private final Bus bus;
   @NotNull
   private final SystemStateService stateService;
   private Permissions ibdPermissions;

   @Inject
   public IbdLicensePermissionSource(@NotNull Bus bus, @NotNull SystemStateService stateService) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(stateService, "stateService");
      this.bus = bus;
      this.stateService = stateService;
   }

   @Override
   protected void doInit() {
      Set permissionSet;
      Permissions ibdPermissionsValue;
      label11: {
         ObjectMapper deserializer = new ObjectMapper();
         Map rawMap;

         try {
            rawMap = deserializer.readValue(
               this.getClass().getResourceAsStream("/roleBasedPermissions.json"), new IbdLicensePermissionSource.doInit$rawMap$1()
            );
         } catch (java.io.IOException $e) {
            // Kotlin kennt keine geprüften Ausnahmen; IOException wird unverändert weitergeworfen (wie im Bytecode)
            throw IbdLicensePermissionSource.<RuntimeException>sneakyThrow($e);
         }

         List rawPermissions = (List)rawMap.get(RoleType.IBD);
         if (rawPermissions != null) {
            permissionSet = CollectionsKt.toSet(rawPermissions);
            if (permissionSet != null) {
               break label11;
            }
         }

         permissionSet = SetsKt.emptySet();
      }

      ibdPermissionsValue = new Permissions(permissionSet);
      this.ibdPermissions = ibdPermissionsValue;
      this.setupPermissionsState();
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   @NotNull
   @Override
   protected Flow<?> flowOfDependencies() {
      return FlowKt.combine(
         BusFlowKt.busFlow(this.bus, CurrentLicenseState.INSTANCE),
         this.stateService.getCurrentContext(),
         new IbdLicensePermissionSource.flowOfDependencies$1(null)
      );
   }

   @NotNull
   @Override
   protected Permissions computePermissions() {
      Permissions permissions;
      if (this.bus.read(CurrentLicenseState.INSTANCE) == LicenseState.LICENSE_VALID && this.stateService.getCurrentContextNow() == Context.IBD) {
         permissions = this.ibdPermissions;
         if (this.ibdPermissions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ibdPermissions");
            permissions = null;
         }
      } else {
         permissions = Permissions.Companion.getNONE();
      }

      return permissions;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00020\u0001\u00a8\u0006\u0006",
      d2 = {
            "com/bosch/ebike/diagnostic/feature/permissions/impl/IbdLicensePermissionSource$doInit$rawMap$1",
            "Lcom/fasterxml/jackson/core/type/TypeReference;",
            "",
            "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permission;",
            "eds-domain-permissions"
      }
   )
   public static final class doInit$rawMap$1 extends TypeReference<Map<RoleType, ? extends List<? extends Permission>>> {
      doInit$rawMap$1() {
      }
   }

   @DebugMetadata(
      f = "IbdLicensePermissionSource.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.permissions.impl.IbdLicensePermissionSource$flowOfDependencies$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "<anonymous parameter 0>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$LicenseState;",
            "<anonymous parameter 1>",
            "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;"
      }
   )
   static final class flowOfDependencies$1 extends SuspendLambda implements Function3<LicenseState, Context, Continuation<? super Unit>, Object> {
      int label;

      flowOfDependencies$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable LicenseState p1, @NotNull Context p2, @Nullable Continuation<? super Unit> p3) {
         return new IbdLicensePermissionSource.flowOfDependencies$1(p3).invokeSuspend(Unit.INSTANCE);
      }
   }
}
