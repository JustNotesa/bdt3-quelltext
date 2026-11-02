package com.bosch.ebike.diagnostic.feature.permissions.api;

import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.feature.permissions.impl.DonglePermissionSource;
import com.bosch.ebike.diagnostic.feature.permissions.impl.IbdLicensePermissionSource;
import com.bosch.ebike.diagnostic.feature.permissions.impl.ObcPermissionSource;
import com.bosch.ebike.diagnostic.feature.permissions.impl.TokenPermissionSource;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B/\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionServicesInitializer;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "donglePermissionSource",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/DonglePermissionSource;",
         "ibdLicensePermissionSource",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/IbdLicensePermissionSource;",
         "obcPermissionSource",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/ObcPermissionSource;",
         "tokenPermissionSource",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/impl/TokenPermissionSource;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "(Lcom/bosch/ebike/diagnostic/feature/permissions/impl/DonglePermissionSource;Lcom/bosch/ebike/diagnostic/feature/permissions/impl/IbdLicensePermissionSource;Lcom/bosch/ebike/diagnostic/feature/permissions/impl/ObcPermissionSource;Lcom/bosch/ebike/diagnostic/feature/permissions/impl/TokenPermissionSource;Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;)V",
         "eds-domain-permissions"
   }
)
public final class PermissionServicesInitializer extends ServicesInitializer {
   @Inject
   private PermissionServicesInitializer(
      DonglePermissionSource donglePermissionSource,
      IbdLicensePermissionSource ibdLicensePermissionSource,
      ObcPermissionSource obcPermissionSource,
      TokenPermissionSource tokenPermissionSource,
      PermissionsService permissionsService
   ) {
      super(init$args$0(donglePermissionSource, ibdLicensePermissionSource, obcPermissionSource, tokenPermissionSource, permissionsService));
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht).
   // Der Rückgabetyp List<? extends Initializable> sorgt dafür, dass die Varargs-Überladung
   // CollectionsKt.listOf(Object[]) gewählt wird (wie im Kotlin-Bytecode), nicht listOf(Object).
   private static List<? extends Initializable> init$args$0(DonglePermissionSource donglePermissionSource, IbdLicensePermissionSource ibdLicensePermissionSource, ObcPermissionSource obcPermissionSource, TokenPermissionSource tokenPermissionSource, PermissionsService permissionsService) {
      AbstractService[] servicesRaw = new AbstractService[]{
         donglePermissionSource, ibdLicensePermissionSource, obcPermissionSource, tokenPermissionSource, permissionsService
      };
      return CollectionsKt.listOf(servicesRaw);
   }
}
