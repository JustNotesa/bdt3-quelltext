package com.bosch.ebike.diagnostic.service.bes3.production.api;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.ComponentResources;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.ProductionContainerRepr;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Errors.IncompatibleHwSwVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Errors.MoreThanOneFileFound;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Errors.NoFirmwareEntryFoundForHwSwVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Errors.NoFirmwareEntryFoundForProductCode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Bootloader;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasVersions;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerFile;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.service.bes3.production.impl.ProductionContainerServiceImpl;
import com.google.inject.ImplementedBy;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@ImplementedBy(ProductionContainerServiceImpl.class)
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 -2\u00020\u0001:\u0001-J\u001c\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J2\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&J$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H&J\u001c\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00140\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J*\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0011H&J*\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00160\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0011H&J\u001c\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001c0\u00032\u0006\u0010\u001d\u001a\u00020\u000eH&J\u001c\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001c0\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J$\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001f0\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010 \u001a\u00020!H&J\"\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00160\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J$\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00032\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020'H&J$\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00032\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020'H&J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u001cH&\u00a8\u0006.",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "deleteProductionContainer",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "id",
         "",
         "exportConfigurations",
         "path",
         "Ljava/nio/file/Path;",
         "productionContainerId",
         "configurationData",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
         "findProductionContainer",
         "brandId",
         "",
         "releaseSetId",
         "getAbsConfigData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/abs/AbsConfigData;",
         "getBootloaderData",
         "Ljava/util/stream/Stream;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Bootloader;",
         "productCode",
         "getFirmwareData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Firmware;",
         "getProductionContainerData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
         "forConfig",
         "getResourcesForComponent",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ComponentResources;",
         "bikeVersion",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "getResourcesInContainer",
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "importParsedProductionContainer",
         "containerPath",
         "data",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ProductionContainerRepr;",
         "importProductionContainerDirect",
         "fileHolder",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerFile;",
         "repr",
         "loadProductionContainer",
         "Companion",
         "eds-domain-bes3"
   }
)
public interface ProductionContainerService extends IService {
   @NotNull
   ProductionContainerService.Companion Companion = ProductionContainerService.Companion.$$INSTANCE;

   @NotNull
   Either<ErrorResult, Long> importParsedProductionContainer(@NotNull Path var1, @NotNull ProductionContainerRepr var2);

   @NotNull
   Either<ErrorResult, Long> importProductionContainerDirect(@NotNull ProductionContainerFile var1, @NotNull ProductionContainerRepr var2);

   @NotNull
   Either<ErrorResult, ProductionContainerData> getProductionContainerData(long var1);

   @NotNull
   Either<ErrorResult, ProductionContainerData> getProductionContainerData(@NotNull ConfigurationData var1);

   @NotNull
   Either<ErrorResult, Long> findProductionContainer(@NotNull String var1, @NotNull String var2);

   @NotNull
   Either<ErrorResult, AbsConfigData> getAbsConfigData(long var1);

   @NotNull
   Either<ErrorResult, Stream<Resource>> getResourcesInContainer(long var1);

   @NotNull
   Either<ErrorResult, Stream<Firmware>> getFirmwareData(long var1, @NotNull String var3);

   @NotNull
   Either<ErrorResult, Stream<Bootloader>> getBootloaderData(long var1, @NotNull String var3);

   @NotNull
   Either<ErrorResult, ComponentResources> getResourcesForComponent(long var1, @NotNull IdentificationData var3);

   @NotNull
   Either<ErrorResult, Unit> exportConfigurations(@NotNull Path var1, long var2, @NotNull List<? extends ConfigurationData> var4);

   @NotNull
   Either<ErrorResult, Unit> deleteProductionContainer(long var1);

   void loadProductionContainer(@NotNull ProductionContainerData var1);

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J5\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\b\b\u0000\u0010\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u0002H\u0006H\u0000\u00a2\u0006\u0004\b\u000b\u0010\fJ(\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u00042\u0006\u0010\b\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerService$Companion;",
            "",
            "()V",
            "checkVersions",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "T",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasVersions;",
            "bikeVersion",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
            "firmware",
            "checkVersions$eds_domain_bes3",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasVersions;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "getFirmwareForComponent",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Firmware;",
            "firmwaresStream",
            "Ljava/util/stream/Stream;",
            "eds-domain-bes3"
      }
   )
   final class Companion {
      static final ProductionContainerService.Companion $$INSTANCE = new ProductionContainerService.Companion();

      private Companion() {
      }

      @NotNull
      public final <T extends HasVersions> Either<ErrorResult, T> checkVersions$eds_domain_bes3(@NotNull IdentificationData bikeVersion, @NotNull T firmware) {
         Intrinsics.checkNotNullParameter(bikeVersion, "bikeVersion");
         Intrinsics.checkNotNullParameter(firmware, "firmware");
         if (!ProductionContainerServiceImpl.Companion
            .hardwareSoftwareVersionCheck(bikeVersion.getHardwareSoftwareVersion(), firmware.getHardwareSoftwareVersion())) {
            Either var3 = Either.left(new IncompatibleHwSwVersion(firmware.getHardwareSoftwareVersion()));
            Intrinsics.checkNotNullExpressionValue(var3, "left(ProductionContainer\u2026hardwareSoftwareVersion))");
            return var3;
         } else {
            Either var10000 = Either.right(firmware);
            Intrinsics.checkNotNullExpressionValue(var10000, "right(firmware)");
            return var10000;
         }
      }

      @NotNull
      public final Either<ErrorResult, Firmware> getFirmwareForComponent(@NotNull IdentificationData bikeVersion, @NotNull Stream<Firmware> firmwaresStream) {
         Intrinsics.checkNotNullParameter(bikeVersion, "bikeVersion");
         Intrinsics.checkNotNullParameter(firmwaresStream, "firmwaresStream");
         List<Firmware> firmwares = firmwaresStream.collect(Collectors.toList());
         if (firmwares.isEmpty()) {
            Either var11 = Either.left(NoFirmwareEntryFoundForProductCode.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(var11, "left(ProductionContainer\u2026EntryFoundForProductCode)");
            return var11;
         }

         Stream<Either<ErrorResult, Firmware>> eithers = firmwares.stream().map(lp$0 -> ProductionContainerService.Companion.getFirmwareForComponent$lambda$0(bikeVersion, lp$0));
         List<Either<ErrorResult, Firmware>> rights = eithers.filter(Either::isRight).collect(Collectors.toList());
         if (rights.size() == 1) {
            Object var10 = rights.get(0);
            Intrinsics.checkNotNullExpressionValue(var10, "rights[0]");
            return (Either<ErrorResult, Firmware>)var10;
         }

         Either var10000;
         if (rights.size() > 1) {
            List<String> availableHwSwVersions = rights.stream().map(Either::getRight).map(Firmware::getHardwareSoftwareVersion).collect(Collectors.toList());
            Intrinsics.checkNotNullExpressionValue(availableHwSwVersions, "availableHwSwVersions");
            Either var6 = Either.left(new MoreThanOneFileFound(availableHwSwVersions));
            Intrinsics.checkNotNullExpressionValue(var6, "{\n        val availableH\u2026bleHwSwVersions))\n      }");
            var10000 = var6;
         } else {
            List<String> availableHwSwVersions = firmwares.stream().map(Firmware::getHardwareSoftwareVersion).collect(Collectors.toList());
            Intrinsics.checkNotNullExpressionValue(availableHwSwVersions, "availableHwSwVersions");
            Either var8 = Either.left(new NoFirmwareEntryFoundForHwSwVersion(availableHwSwVersions));
            Intrinsics.checkNotNullExpressionValue(var8, "{\n        val availableH\u2026bleHwSwVersions))\n      }");
            var10000 = var8;
         }

         return var10000;
      }

      private static final Either<ErrorResult, Firmware> getFirmwareForComponent$lambda$0(IdentificationData $bikeVersion, Firmware it) {
         Intrinsics.checkNotNullParameter($bikeVersion, "$bikeVersion");
         return $$INSTANCE.checkVersions$eds_domain_bes3($bikeVersion, it);
      }
   }
}
