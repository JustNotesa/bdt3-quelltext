package com.bosch.ebike.diagnostic.bdp.communication.adapter.obc.permission;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.PartnerConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.urls.UrlProviderService;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.communication.obc.partner.apiPackage.BdpPermissionsControllerApi;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.BdpPermissionsDto;
import com.bosch.ebike.diagnostic.feature.permissions.api.ObcPermissionsFacade;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permissions;
import com.google.inject.Singleton;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0016J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/obc/permission/ObcPermissionsFacadeImpl;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/HttpService;",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/ObcPermissionsFacade;",
         "config",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/PartnerConfiguration;",
         "urlProviderService",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/PartnerConfiguration;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService;)V",
         "api",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/apiPackage/BdpPermissionsControllerApi;",
         "configurations",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/ApiConfiguration;",
         "getConfigurations",
         "()Ljava/util/List;",
         "getPermissions",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permissions;",
         "mapStringToPermission",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permission;",
         "name",
         "",
         "setBasePath",
         "",
         "basePath",
         "eds-adapter-obc"
   }
)
public class ObcPermissionsFacadeImpl extends HttpService implements ObcPermissionsFacade {
   @NotNull
   private final PartnerConfiguration config;
   private BdpPermissionsControllerApi api;

   @Inject
   public ObcPermissionsFacadeImpl(@NotNull PartnerConfiguration config, @NotNull UrlProviderService urlProviderService) {
      super(CollectionsKt.emptyList(), ExternalSystemUrl.OBC_CORE_BASEPATH, urlProviderService);
      Intrinsics.checkNotNullParameter(config, "config");
      Intrinsics.checkNotNullParameter(urlProviderService, "urlProviderService");
      this.config = config;
   }

   @NotNull
   @Override
   protected List<ApiConfiguration> getConfigurations() {
      return CollectionsKt.listOf(this.config);
   }

   @Override
   public void setBasePath(@Nullable String basePath) {
      this.api = this.config.getBdpPermissionsControllerApi(basePath);
   }

   @NotNull
   @Override
   public Either<ErrorResult, Permissions> getPermissions() {
      AbstractService this_$iv = this;
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var22;
      try {
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$ObcPermissionsFacadeImpl$getPermissions$1 = 0;
         BdpPermissionsControllerApi var28 = this.api;
         if (this.api == null) {
            Intrinsics.throwUninitializedPropertyAccessException("api");
            var28 = null;
         }

         Set var32;
         label38: {
            BdpPermissionsDto var29 = var28.getPermissionsForGroups();
            if (var29 != null) {
               List var30 = var29.getPermissions();
               if (var30 != null) {
                  Iterable $this$mapNotNull$iv = var30;
                  int $i$f$mapNotNull = 0;
                  Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
                  var destination$iv$iv = new ArrayList();
                  int $i$f$mapNotNullTo = 0;
                  Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                  int $i$f$forEach = 0;

                  for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                     Object element$iv$iv = element$iv$iv$iv;
                     int $i$a$$forEach$CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = 0;
                     String it = (String)element$iv$iv;
                     int $i$a$$mapNotNull$ObcPermissionsFacadeImpl$getPermissions$1$1 = 0;
                     Permission var31 = this.mapStringToPermission(it);
                     if (var31 != null) {
                        Object it$iv$iv = var31;
                        int $i$a$$let$CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = 0;
                        destination$iv$iv.add(it$iv$iv);
                     }
                  }

                  var32 = CollectionsKt.toSet((Iterable)destination$iv$iv);
                  if (var32 != null) {
                     break label38;
                  }
               }
            }

            var32 = SetsKt.emptySet();
         }

         Set var23 = var32;
         Either var33 = Either.right(new Permissions(var23));
         Intrinsics.checkNotNullExpressionValue(var33, "right(actual())");
         var22 = var33;
      } catch (Throwable e$iv$iv) {
 if (e$iv$iv instanceof InterruptedException) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either var27 = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var27, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var22 = var27;
      } else {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var22 = var10000;
      }
}

      return var22;
   }

   private final Permission mapStringToPermission(String name) {
      Permission var2;
      try {
         var2 = Permission.valueOf(name);
      } catch (IllegalArgumentException iae) {
         AbstractService.Companion.getLOGGER().warn("Received unknown permission \"" + name + "\" from OBC.");
         var2 = (Permission)null;
      }

      return var2;
   }
}
