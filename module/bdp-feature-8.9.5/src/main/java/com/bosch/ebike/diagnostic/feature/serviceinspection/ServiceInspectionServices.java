package com.bosch.ebike.diagnostic.feature.serviceinspection;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\b\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionServices;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "service",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionService;",
         "bes2Source",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionSourceBes2;",
         "bes3Source",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionSourceBes3;",
         "(Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionService;Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionSourceBes2;Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionSourceBes3;)V",
         "bdp-feature"
   }
)
public final class ServiceInspectionServices extends ServicesInitializer {
   @Inject
   public ServiceInspectionServices(
      @NotNull ServiceInspectionService service, @NotNull ServiceInspectionSourceBes2 bes2Source, @NotNull ServiceInspectionSourceBes3 bes3Source
   ) {
      Intrinsics.checkNotNullParameter(service, "service");
      Intrinsics.checkNotNullParameter(bes2Source, "bes2Source");
      Intrinsics.checkNotNullParameter(bes3Source, "bes3Source");
      AbstractService[] var4 = new AbstractService[]{service, bes2Source, bes3Source};
      super(CollectionsKt.listOf(var4));
   }
}
