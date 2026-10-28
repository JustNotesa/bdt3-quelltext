package com.bosch.ebike.diagnostic.feature.permissions.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permissions;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\bH\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\f\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/TokenPermissionSource;",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/PermissionSource;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "mapping",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permissions;",
         "getMapping",
         "()Ljava/util/Map;",
         "computePermissions",
         "doInit",
         "",
         "flowOfDependencies",
         "Lkotlinx/coroutines/flow/Flow;",
         "Companion",
         "eds-domain-permissions"
   }
)
public final class TokenPermissionSource extends PermissionSource {
   @NotNull
   public static final TokenPermissionSource.Companion Companion = new TokenPermissionSource.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final Map<RoleType, Permissions> mapping;
   @NotNull
   public static final String mappingJson = "/roleBasedPermissions.json";

   @Inject
   public TokenPermissionSource(@NotNull Bus bus) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(bus, "bus");
      this.bus = bus;
      this.mapping = new LinkedHashMap<>();
   }

   @NotNull
   public final Map<RoleType, Permissions> getMapping() {
      return this.mapping;
   }

   @Override
   protected void doInit() {
      ObjectMapper deserializer = new ObjectMapper();
      Map rawMap;

      try {
         rawMap = deserializer.readValue(this.getClass().getResourceAsStream("/roleBasedPermissions.json"), new TokenPermissionSource.doInit$rawMap$1());
      } catch (java.io.IOException $e) {
         // Kotlin kennt keine geprüften Ausnahmen; IOException wird unverändert weitergeworfen (wie im Bytecode)
         throw TokenPermissionSource.<RuntimeException>sneakyThrow($e);
      }

      Map var3 = this.mapping;
      Intrinsics.checkNotNullExpressionValue(rawMap, "rawMap");
      Map $this$mapValues$iv = rawMap;
      int $i$f$mapValues = 0;
      Map $this$mapValuesTo$iv$iv = $this$mapValues$iv;
      Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
      int $i$f$mapValuesTo = 0;
      Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
      int $i$f$associateByTo = 0;

      for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
         Entry it$iv$iv = (Entry)element$iv$iv$iv;
         Map var14 = destination$iv$iv;
         int $i$a$$associateByTo$MapsKt__MapsKt$mapValuesTo$1$iv$iv = 0;
         Object var10001 = it$iv$iv.getKey();
         Entry var16 = (Entry)element$iv$iv$iv;
         Object var20 = var10001;
         Map var19 = var14;
         int $i$a$$mapValues$TokenPermissionSource$doInit$1 = 0;
         List v = (List)var16.getValue();
         Permissions var21 = new Permissions(CollectionsKt.toSet(v));
         var19.put(var20, var21);
      }

      $this$mapValues$iv = destination$iv$iv;
      var3.putAll($this$mapValues$iv);
      this.mapping.put(RoleType.OEM_OFFLINE, this.mapping.getOrDefault(RoleType.OEM, Permissions.Companion.getNONE()));
      this.mapping.put(RoleType.OEM_WORKER, this.mapping.getOrDefault(RoleType.OEM, Permissions.Companion.getNONE()));
      this.mapping.put(RoleType.IBD_OFFLINE, this.mapping.getOrDefault(RoleType.IBD, Permissions.Companion.getNONE()));
      this.setupPermissionsState();
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   @NotNull
   @Override
   protected Flow<?> flowOfDependencies() {
      return BusFlowKt.busFlow(this.bus, AccessToken.INSTANCE);
   }

   @NotNull
   @Override
   protected Permissions computePermissions() {
      com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken var10000 = this.bus.read(AccessToken.INSTANCE);
      if (var10000 == null) {
         return Permissions.Companion.getNONE();
      }

      com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken accessToken = var10000;
      Permissions permissions = null;
      permissions = new Permissions(SetsKt.emptySet());
      List var10 = accessToken.getRoles();
      Intrinsics.checkNotNullExpressionValue(var10, "accessToken.roles");
      Iterable $this$forEach$iv = var10;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         RoleType it = (RoleType)element$iv;
         int $i$a$$forEach$TokenPermissionSource$computePermissions$1 = 0;
         Map var10001 = this.mapping;
         Intrinsics.checkNotNullExpressionValue(it, "it");
         permissions = permissions.plus((Permissions)var10001.getOrDefault(it, Permissions.Companion.getNONE()));
      }

      return permissions;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/feature/permissions/impl/TokenPermissionSource$Companion;", "", "()V", "mappingJson", "", "eds-domain-permissions"}
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00020\u0001\u00a8\u0006\u0006",
      d2 = {
            "com/bosch/ebike/diagnostic/feature/permissions/impl/TokenPermissionSource$doInit$rawMap$1",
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
}
