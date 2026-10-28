package com.bosch.ebike.diagnostic.feature;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.feature.bikecommunication.BikeCommunicationStateService;
import com.bosch.ebike.diagnostic.feature.bikeupdate.BikeUpdateServices;
import com.bosch.ebike.diagnostic.feature.diagnostic.DiagnosticServices;
import com.bosch.ebike.diagnostic.feature.releaseset.ReleaseSetServices;
import com.bosch.ebike.diagnostic.feature.serviceinspection.ServiceInspectionServices;
import com.bosch.ebike.diagnostic.feature.softwareupdate.SoftwareUpdateResultService;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000e\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/FeatureServices;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "diagnostic",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/DiagnosticServices;",
         "bikeCommunicationStateService",
         "Lcom/bosch/ebike/diagnostic/feature/bikecommunication/BikeCommunicationStateService;",
         "serviceInspectionServices",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionServices;",
         "softwareUpdateResultService",
         "Lcom/bosch/ebike/diagnostic/feature/softwareupdate/SoftwareUpdateResultService;",
         "releaseSetServices",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/ReleaseSetServices;",
         "bikeUpdateServices",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/BikeUpdateServices;",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/DiagnosticServices;Lcom/bosch/ebike/diagnostic/feature/bikecommunication/BikeCommunicationStateService;Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionServices;Lcom/bosch/ebike/diagnostic/feature/softwareupdate/SoftwareUpdateResultService;Lcom/bosch/ebike/diagnostic/feature/releaseset/ReleaseSetServices;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/BikeUpdateServices;)V",
         "bdp-feature"
   }
)
public final class FeatureServices extends ServicesInitializer {
   @Inject
   public FeatureServices(
      @NotNull DiagnosticServices diagnostic,
      @NotNull BikeCommunicationStateService bikeCommunicationStateService,
      @NotNull ServiceInspectionServices serviceInspectionServices,
      @NotNull SoftwareUpdateResultService softwareUpdateResultService,
      @NotNull ReleaseSetServices releaseSetServices,
      @NotNull BikeUpdateServices bikeUpdateServices
   ) {
      Intrinsics.checkNotNullParameter(diagnostic, "diagnostic");
      Intrinsics.checkNotNullParameter(bikeCommunicationStateService, "bikeCommunicationStateService");
      Intrinsics.checkNotNullParameter(serviceInspectionServices, "serviceInspectionServices");
      Intrinsics.checkNotNullParameter(softwareUpdateResultService, "softwareUpdateResultService");
      Intrinsics.checkNotNullParameter(releaseSetServices, "releaseSetServices");
      Intrinsics.checkNotNullParameter(bikeUpdateServices, "bikeUpdateServices");
      AbstractService[] var7 = new AbstractService[]{
         diagnostic, bikeCommunicationStateService, serviceInspectionServices, softwareUpdateResultService, releaseSetServices, bikeUpdateServices
      };
      super(CollectionsKt.listOf(var7));
   }
}
