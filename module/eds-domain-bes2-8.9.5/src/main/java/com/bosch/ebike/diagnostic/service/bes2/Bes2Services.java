package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateServiceImpl;
import com.google.inject.name.Named;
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
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Bc\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\r\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\u0002\u0010\u0017\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2Services;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "bikeInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;",
         "displayInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "motorInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "motorConfigurationService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorConfigurationService;",
         "absInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "battery1InformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "battery2InformationService",
         "productNameService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ProductNameService;",
         "bootLoaderDetectionService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/BootLoaderDetectionService;",
         "bikeUpdateService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2BikeUpdateServiceImpl;",
         "boschDevNodeCleanWatchdogService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/BoschDevNodeCleanWatchdogService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorConfigurationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ProductNameService;Lcom/bosch/ebike/diagnostic/service/bes2/BootLoaderDetectionService;Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2BikeUpdateServiceImpl;Lcom/bosch/ebike/diagnostic/service/bes2/BoschDevNodeCleanWatchdogService;)V",
         "eds-domain-bes2"
   }
)
public final class Bes2Services extends ServicesInitializer {
   @Inject
   public Bes2Services(
      @NotNull Bes2BikeInformationService bikeInformationService,
      @NotNull Bes2DisplayInformationService displayInformationService,
      @NotNull Bes2MotorInformationService motorInformationService,
      @NotNull Bes2MotorConfigurationService motorConfigurationService,
      @NotNull Bes2AbsInformationService absInformationService,
      @Named("BBP1") @NotNull Bes2BatteryInformationService battery1InformationService,
      @Named("BBP2") @NotNull Bes2BatteryInformationService battery2InformationService,
      @NotNull Bes2ProductNameService productNameService,
      @NotNull BootLoaderDetectionService bootLoaderDetectionService,
      @NotNull Bes2BikeUpdateServiceImpl bikeUpdateService,
      @NotNull BoschDevNodeCleanWatchdogService boschDevNodeCleanWatchdogService
   ) {
      Intrinsics.checkNotNullParameter(bikeInformationService, "bikeInformationService");
      Intrinsics.checkNotNullParameter(displayInformationService, "displayInformationService");
      Intrinsics.checkNotNullParameter(motorInformationService, "motorInformationService");
      Intrinsics.checkNotNullParameter(motorConfigurationService, "motorConfigurationService");
      Intrinsics.checkNotNullParameter(absInformationService, "absInformationService");
      Intrinsics.checkNotNullParameter(battery1InformationService, "battery1InformationService");
      Intrinsics.checkNotNullParameter(battery2InformationService, "battery2InformationService");
      Intrinsics.checkNotNullParameter(productNameService, "productNameService");
      Intrinsics.checkNotNullParameter(bootLoaderDetectionService, "bootLoaderDetectionService");
      Intrinsics.checkNotNullParameter(bikeUpdateService, "bikeUpdateService");
      Intrinsics.checkNotNullParameter(boschDevNodeCleanWatchdogService, "boschDevNodeCleanWatchdogService");
      IService[] var12 = new IService[]{
         bikeInformationService,
         displayInformationService,
         motorInformationService,
         motorConfigurationService,
         absInformationService,
         battery1InformationService,
         battery2InformationService,
         productNameService,
         bootLoaderDetectionService,
         bikeUpdateService,
         boschDevNodeCleanWatchdogService
      };
      super(CollectionsKt.listOf(var12));
   }
}
