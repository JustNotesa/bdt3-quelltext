package com.bosch.ebike.diagnostic.feature.permissions.impl;

import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleRole;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModuleService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permissions;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\u000bH\u0014J\f\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rH\u0014R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/DonglePermissionSource;",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/PermissionSource;",
         "securityModuleService",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleService;",
         "(Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleService;)V",
         "mapping",
         "",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleRole;",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permissions;",
         "computePermissions",
         "doInit",
         "",
         "flowOfDependencies",
         "Lkotlinx/coroutines/flow/Flow;",
         "eds-domain-permissions"
   }
)
public final class DonglePermissionSource extends PermissionSource {
   @NotNull
   private final SecurityModuleService securityModuleService;
   @NotNull
   private final Map<SecurityModuleRole, Permissions> mapping;

   @Inject
   public DonglePermissionSource(@NotNull SecurityModuleService securityModuleService) {
      super(CollectionsKt.listOf(securityModuleService));
      Intrinsics.checkNotNullParameter(securityModuleService, "securityModuleService");
      this.securityModuleService = securityModuleService;
      this.mapping = new LinkedHashMap<>();
   }

   @Override
   protected void doInit() {
      ObjectMapper deserializer = new ObjectMapper();
      Map rawMap;

      try {
         rawMap = deserializer.readValue(this.getClass().getResourceAsStream("/roleBasedPermissions.json"), new DonglePermissionSource.doInit$rawMap$1());
      } catch (java.io.IOException $e) {
         // Kotlin kennt keine geprüften Ausnahmen; IOException wird unverändert weitergeworfen (wie im Bytecode)
         throw DonglePermissionSource.<RuntimeException>sneakyThrow($e);
      }

      Map mappingValue = this.mapping;
      SecurityModuleRole[] $this$associateWith$iv = SecurityModuleRole.values();
      LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity($this$associateWith$iv.length), 16));
      SecurityModuleRole[] $this$associateWithTo$iv$iv = $this$associateWith$iv;
      int index = 0;

      for (int length = $this$associateWithTo$iv$iv.length; index < length; index++) {
         Map destination;
         Object key;
         Permissions permissionsRaw;
         Set permissionSet;
         label16: {
            SecurityModuleRole element$iv$iv = $this$associateWithTo$iv$iv[index];
            Map destinationRaw = result$iv;
            SecurityModuleRole it = element$iv$iv;
            key = element$iv$iv;
            destination = destinationRaw;

            List rawPermissions = (List)rawMap.get(it.name());
            if (rawPermissions != null) {
               permissionSet = CollectionsKt.toSet(rawPermissions);
               if (permissionSet != null) {
                  break label16;
               }
            }

            permissionSet = SetsKt.emptySet();
         }

         permissionsRaw = new Permissions(permissionSet);
         Permissions permissionsValue = permissionsRaw;
         destination.put(key, permissionsValue);
      }

      Map resultMap = result$iv;
      mappingValue.putAll(resultMap);
      this.setupPermissionsState();
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   @NotNull
   @Override
   protected Flow<?> flowOfDependencies() {
      return this.securityModuleService.getRole();
   }

   @NotNull
   @Override
   protected Permissions computePermissions() {
      return this.mapping.getOrDefault(this.securityModuleService.getRole().getValue(), Permissions.Companion.getNONE());
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00020\u0001\u00a8\u0006\u0006",
      d2 = {
            "com/bosch/ebike/diagnostic/feature/permissions/impl/DonglePermissionSource$doInit$rawMap$1",
            "Lcom/fasterxml/jackson/core/type/TypeReference;",
            "",
            "",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permission;",
            "eds-domain-permissions"
      }
   )
   public static final class doInit$rawMap$1 extends TypeReference<Map<String, ? extends List<? extends Permission>>> {
      doInit$rawMap$1() {
      }
   }
}
