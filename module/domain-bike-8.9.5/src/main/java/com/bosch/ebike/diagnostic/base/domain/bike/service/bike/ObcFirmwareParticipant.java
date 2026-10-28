package com.bosch.ebike.diagnostic.base.domain.bike.service.bike;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ObcFirmware;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ObcFirmware.DataPoints.LastCheckForUpdatesError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ObcFirmware.Errors.NotLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ObcFirmware.Methods.CheckForUpdates;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ObcFirmware.Methods.DownloadUpdates;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IndividualBikeUpdateContainer.Methods.DownloadLatestFirmwares;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IndividualBikeUpdateContainer.Methods.GetLatestFirmwareVersions;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BduApplication;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadProgress;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.VersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.VersionInfoUpToDate;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type;
import com.bosch.ebike.diagnostic.base.domain.framework.util.CollectionUtils;
import com.bosch.ebike.diagnostic.base.domain.framework.util.ProductCodeUtils;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.WritableDataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesApplications;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesApplicationsProduct;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesSoftwareBootloader;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesSoftwareFirmware;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseData;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesSoftwareFirmware.Pki;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ObcFirmwareParticipant extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(ObcFirmwareParticipant.class);
   private static final String UNKNOWN = "unknown";
   @Inject
   protected TaskFactory taskFactory;

   public ObcFirmwareParticipant() {
      super(ObcFirmware.INSTANCE, List.of(LastCheckForUpdatesError.INSTANCE));
   }

   @Override
   protected void doInit() {
      this.registerMethod(CheckForUpdates.INSTANCE, this::checkForUpdates);
      this.registerMethod(DownloadUpdates.INSTANCE, this::downloadUpdates);
   }

   protected Either<ErrorResult, Unit> checkForUpdates(Pair<? extends Set<Component>, ? extends UUID> args) {
      Set<Component> forComponents = (Set<Component>)args.getFirst();
      UUID updateSetId = args.getSecond();
      return this.checkForUpdates(forComponents, updateSetId);
   }

   public Either<ErrorResult, Unit> checkForUpdates(Set<Component> forComponents, UUID updateSetId) {
      DriveUnitDataPoints duDps = DriveUnit.INSTANCE.getDataPoints();
      List<WritableDataPoint<?>> updatedVersionInfos = new ArrayList<>();
      Either<ErrorResult, Unit> result = this.checkForFirmwareUpdates(forComponents, updateSetId, duDps, updatedVersionInfos);
      Consumer<WritableDataPoint<?>> clearIfOutdated = this.clearDatapointIfOutdatedConsumer(updatedVersionInfos);
      forComponents.forEach(c -> {
         ComponentDataPoints compDps = c.getDataPoints();
         clearIfOutdated.accept(compDps.getSoftwareUpdateAvailable());
         clearIfOutdated.accept(compDps.getBootloaderUpdateAvailable());
         if (compDps == duDps) {
            clearIfOutdated.accept(duDps.getAvailableAssistModesUpdates());
            clearIfOutdated.accept(duDps.getGearshiftApplicationAvailableUpdate());
            clearIfOutdated.accept(duDps.getProductApplicationAvailableUpdate());
            clearIfOutdated.accept(duDps.getRegioSpeedApplicationAvailableUpdate());
         }
      });
      result.observeLeft(e -> {
         updatedVersionInfos.forEach(dp -> this.bus.write((WritableDataPoint<?>)dp, null));
         this.update(LastCheckForUpdatesError.INSTANCE, e);
         LOGGER.warn("Updated OBC CheckForUpdatesError {}: ", e);
      });
      return result;
   }

   private Consumer<WritableDataPoint<?>> clearDatapointIfOutdatedConsumer(List<WritableDataPoint<?>> updatedVersionInfos) {
      return dataPoint -> {
         if (!updatedVersionInfos.contains(dataPoint)) {
            this.bus.write(dataPoint, null);
         }
      };
   }

   private Either<ErrorResult, Unit> checkForFirmwareUpdates(
      Set<Component> forComponents, UUID updateSetId, DriveUnitDataPoints duDps, List<WritableDataPoint<?>> updatedVersionInfos
   ) {
      if (Boolean.TRUE.equals(this.bus.read(IsLoggedIn.INSTANCE))) {
         Either<ErrorResult, UpdateSetsResponseData> response = this.bus.rpcSync(GetLatestFirmwareVersions.INSTANCE, new Pair<>(forComponents, updateSetId));
         return response.andThen(
            updateSetsResponseData -> {
               UpdateSetsResponseAttributesApplications applications = updateSetsResponseData.getAttributes().getApplications();
               if (this.bus.read(duDps.getConnectedState()) == EConnectedState.APPLICATION && applications == null) {
                  String msg = "No applications found in response";
                  LOGGER.warn(msg);
                  return Either.left(new ErrorMessage(msg));
               } else {
                  Either<ErrorResult, Unit> firmwareCheckResult = this.checkAvailableBootloaderSoftwareUpdates(
                        forComponents, updatedVersionInfos, updateSetsResponseData
                     )
                     .sequence(() -> this.checkAvailableSoftwareUpdates(forComponents, updatedVersionInfos, updateSetsResponseData));
                  return applications == null
                     ? firmwareCheckResult
                     : firmwareCheckResult.<Unit>sequence(() -> this.checkForAssistModeUpdates(duDps, updatedVersionInfos, updateSetId, applications))
                        .sequence(() -> this.checkForDuGearshiftUpdates(duDps, updatedVersionInfos, updateSetId, applications))
                        .sequence(() -> this.checkForDuProductApplicationUpdates(duDps, updatedVersionInfos, updateSetId, applications))
                        .sequence(() -> this.checkForDuSpeedRegionUpdates(duDps, updatedVersionInfos, updateSetId, applications));
               }
            }
         );
      } else {
         return Either.left(NotLoggedIn.INSTANCE);
      }
   }

   private Either<ErrorResult, Unit> checkForDuSpeedRegionUpdates(
      DriveUnitDataPoints duDps, List<WritableDataPoint<?>> updatedVersionInfos, UUID updateSetId, UpdateSetsResponseAttributesApplications applications
   ) {
      UpdateSetsResponseAttributesApplicationsProduct speedRegion = applications.getSpeedRegion();
      BduApplication duSpeedRegion = this.bus.read(duDps.getRegioSpeedApplicationRequired());
      if (speedRegion == null && duSpeedRegion == null) {
         return Either.right(Unit.INSTANCE);
      }

      if (speedRegion != null && duSpeedRegion != null && duSpeedRegion.getConfigId().equals(speedRegion.getId())) {
         IbdVersionInfoBes3 speedRegionApplicationVersionInfo;
         if (duSpeedRegion.getConfigVersion() < speedRegion.getVersion()) {
            speedRegionApplicationVersionInfo = new IbdVersionInfoBes3(
               updateSetId,
               speedRegion.getId(),
               speedRegion.getName(),
               speedRegion.getProductCode(),
               null,
               null,
               Type.APPLICATION,
               new Semver("1." + speedRegion.getVersion() + ".0"),
               null,
               speedRegion.getDownloadUrl(),
               speedRegion.getLocalizedReleaseNotes(),
               this.getPkiName(speedRegion.getPki())
            );
         } else {
            speedRegionApplicationVersionInfo = new VersionInfoUpToDate(
               updateSetId,
               speedRegion.getId(),
               speedRegion.getName(),
               speedRegion.getProductCode(),
               null,
               Type.APPLICATION,
               new Semver("1." + speedRegion.getVersion() + ".0"),
               speedRegion.getDownloadUrl(),
               speedRegion.getLocalizedReleaseNotes(),
               this.getPkiName(speedRegion.getPki())
            );
         }

         this.bus.write(duDps.getRegioSpeedApplicationAvailableUpdate(), speedRegionApplicationVersionInfo);
         updatedVersionInfos.add(duDps.getRegioSpeedApplicationAvailableUpdate());
         LOGGER.info("Added SpeedRegion for transfer: {}={}", speedRegion.getId(), speedRegionApplicationVersionInfo);
         return Either.right(Unit.INSTANCE);
      } else {
         String obc = speedRegion != null ? speedRegion.getId() : null;
         String du = duSpeedRegion != null ? duSpeedRegion.getConfigId() : null;
         LOGGER.error("SpeedRegion ID mismatch! (OBC='{}', DU='{}')", obc, du);
         return Either.left(new ErrorMessage("SpeedRegion ID mismatch!"));
      }
   }

   private Either<ErrorResult, Unit> checkForDuProductApplicationUpdates(
      DriveUnitDataPoints duDps, List<WritableDataPoint<?>> updatedVersionInfos, UUID updateSetId, UpdateSetsResponseAttributesApplications applications
   ) {
      UpdateSetsResponseAttributesApplicationsProduct product = applications.getProduct();
      BduApplication duProduct = this.bus.read(duDps.getProductApplicationRequired());
      if (product == null && duProduct == null) {
         return Either.right(Unit.INSTANCE);
      }

      if (product != null && duProduct != null && duProduct.getConfigId().equals(product.getId())) {
         IbdVersionInfoBes3 productApplicationVersionInfo;
         if (duProduct.getConfigVersion() < product.getVersion()) {
            productApplicationVersionInfo = new IbdVersionInfoBes3(
               updateSetId,
               product.getId(),
               product.getName(),
               product.getProductCode(),
               null,
               null,
               Type.APPLICATION,
               new Semver("1." + product.getVersion() + ".0"),
               null,
               product.getDownloadUrl(),
               product.getLocalizedReleaseNotes(),
               this.getPkiName(product.getPki())
            );
         } else {
            productApplicationVersionInfo = new VersionInfoUpToDate(
               updateSetId,
               product.getId(),
               product.getName(),
               product.getProductCode(),
               null,
               Type.APPLICATION,
               new Semver("1." + product.getVersion() + ".0"),
               product.getDownloadUrl(),
               product.getLocalizedReleaseNotes(),
               this.getPkiName(product.getPki())
            );
         }

         this.bus.write(duDps.getProductApplicationAvailableUpdate(), productApplicationVersionInfo);
         updatedVersionInfos.add(duDps.getProductApplicationAvailableUpdate());
         LOGGER.info("Added Product application for transfer: {}={}", product.getId(), productApplicationVersionInfo);
         return Either.right(Unit.INSTANCE);
      } else {
         String obc = product != null ? product.getId() : null;
         String du = duProduct != null ? duProduct.getConfigId() : null;
         LOGGER.error("Product ID mismatch! (OBC='{}', DU='{}')", obc, du);
         return Either.left(new ErrorMessage("Product ID mismatch!"));
      }
   }

   private Either<ErrorResult, Unit> checkForDuGearshiftUpdates(
      DriveUnitDataPoints duDps, List<WritableDataPoint<?>> updatedVersionInfos, UUID updateSetId, UpdateSetsResponseAttributesApplications applications
   ) {
      UpdateSetsResponseAttributesApplicationsProduct gear = applications.getGear();
      BduApplication duGear = this.bus.read(duDps.getGearshiftApplicationRequired());
      if (gear == null && duGear == null) {
         return Either.right(Unit.INSTANCE);
      }

      if (gear != null && duGear != null && duGear.getConfigId().equals(gear.getId())) {
         IbdVersionInfoBes3 gearshiftApplicationVersionInfo;
         if (duGear.getConfigVersion() < gear.getVersion()) {
            gearshiftApplicationVersionInfo = new IbdVersionInfoBes3(
               updateSetId,
               gear.getId(),
               gear.getName(),
               gear.getProductCode(),
               null,
               null,
               Type.APPLICATION,
               new Semver("1." + gear.getVersion() + ".0"),
               null,
               gear.getDownloadUrl(),
               gear.getLocalizedReleaseNotes(),
               this.getPkiName(gear.getPki())
            );
         } else {
            gearshiftApplicationVersionInfo = new VersionInfoUpToDate(
               updateSetId,
               gear.getId(),
               gear.getName(),
               gear.getProductCode(),
               null,
               Type.APPLICATION,
               new Semver("1." + gear.getVersion() + ".0"),
               gear.getDownloadUrl(),
               gear.getLocalizedReleaseNotes(),
               this.getPkiName(gear.getPki())
            );
         }

         this.bus.write(duDps.getGearshiftApplicationAvailableUpdate(), gearshiftApplicationVersionInfo);
         updatedVersionInfos.add(duDps.getGearshiftApplicationAvailableUpdate());
         LOGGER.info("Added Product application for transfer: {}={}", gear.getId(), gearshiftApplicationVersionInfo);
         return Either.right(Unit.INSTANCE);
      } else {
         String obc = gear != null ? gear.getId() : null;
         String du = duGear != null ? duGear.getConfigId() : null;
         LOGGER.error("Gearshift ID mismatch! (OBC='{}', DU='{}')", obc, du);
         return Either.left(new ErrorMessage("Gearshift ID mismatch!"));
      }
   }

   protected String createAssistModeDescription(String longName, String description) {
      String descriptionPart = description == null ? "" : description;
      String separator = !descriptionPart.isEmpty() ? " - " : "";
      String longNamePart = longName != null && !longName.isEmpty() ? longName + separator : "";
      return longNamePart + descriptionPart;
   }

   private Either<ErrorResult, Unit> checkForAssistModeUpdates(
      DriveUnitDataPoints duDps, List<WritableDataPoint<?>> updatedVersionInfos, UUID updateSetId, UpdateSetsResponseAttributesApplications applications
   ) {
      Map<String, Integer> availableAssistModesLower = this.bus.read(duDps.getAvailableAssistModesLower());
      Map<String, Integer> availableAssistModesUpper = this.bus.read(duDps.getAvailableAssistModesUpper());
      Map<String, Integer> availableAssistModes = CollectionUtils.safeUnion(availableAssistModesLower, availableAssistModesUpper);
      Map<String, Integer> requiredAssistModesLower = this.bus.read(duDps.getRequiredAssistModesLower());
      Map<String, Integer> requiredAssistModesUpper = this.bus.read(duDps.getRequiredAssistModesUpper());
      Map<String, Integer> requiredAssistModes = CollectionUtils.safeUnion(requiredAssistModesLower, requiredAssistModesUpper);
      Map<String, Integer> allAssistModes = CollectionUtils.safeUnion(requiredAssistModes, availableAssistModes);
      List<IbdVersionInfoBes3> obcAssistModes = Optional.ofNullable(applications.getAssistModes())
         .orElse(Collections.emptyList())
         .stream()
         .map(
            assistMode -> new IbdVersionInfoBes3(
               updateSetId,
               assistMode.getId(),
               assistMode.getShortName(),
               assistMode.getProductCode(),
               null,
               this.createAssistModeDescription(assistMode.getLocalizedName(), assistMode.getLocalizedDescription()),
               Type.APPLICATION,
               new Semver("1." + assistMode.getVersion() + ".0"),
               null,
               assistMode.getDownloadUrl(),
               assistMode.getLocalizedReleaseNotes(),
               this.getPkiName(assistMode.getPki())
            )
         )
         .collect(Collectors.toList());
      LOGGER.info("Added OBC assist modes: {}", obcAssistModes);
      this.update(LastCheckForUpdatesError.INSTANCE, null);
      LOGGER.debug("Cleared OBC CheckForUpdatesError.");
      Map<String, VersionInfo> assistModeUpdates = obcAssistModes.stream()
         .filter(versionInfo -> allAssistModes.containsKey(versionInfo.getId()))
         .map(versionInfo -> {
            Integer bikeVersion = allAssistModes.get(versionInfo.getId());
            return (IbdVersionInfoBes3)(bikeVersion < versionInfo.getVersion().getMinor() ? versionInfo : new VersionInfoUpToDate(versionInfo));
         })
         .collect(Collectors.toMap(IbdVersionInfoBes3::getId, Function.identity()));
      this.bus.write(duDps.getAvailableAssistModesUpdates(), assistModeUpdates);
      updatedVersionInfos.add(duDps.getAvailableAssistModesUpdates());
      LOGGER.info("Added assist modes for transfer: {}", assistModeUpdates);
      return Either.right(Unit.INSTANCE);
   }

   private Either<ErrorResult, Unit> checkAvailableBootloaderSoftwareUpdates(
      Set<Component> forComponents, List<WritableDataPoint<?>> updatedVersionInfos, UpdateSetsResponseData updateSetsResponseData
   ) {
      return updateSetsResponseData.getAttributes()
         .getSoftware()
         .getBootloader()
         .stream()
         .map(bootloader -> this.determineBootloaderUpdates(forComponents, updatedVersionInfos, updateSetsResponseData, bootloader))
         .collect(EitherUtils.chainCollectDirect(Unit.INSTANCE));
   }

   private Either<ErrorResult, Unit> determineBootloaderUpdates(
      Set<Component> forComponents,
      List<WritableDataPoint<?>> updatedVersionInfos,
      UpdateSetsResponseData updateSetsResponseData,
      UpdateSetsResponseAttributesSoftwareBootloader bootloader
   ) {
      return this.getComponent(forComponents, bootloader)
         .<Either<ErrorResult, Unit>>map(
            c -> {
               Semver componentVersion = this.bus.read(c.getDataPoints().getBootloaderSoftwareVersion());
               if (componentVersion == null) {
                  LOGGER.error("Unable to get bootloader software version of component {}", c);
                  return Either.left(new ErrorMessage("Unable to get bootloader software version of component " + c));
               }

               String obcVersionStr = bootloader.getSoftwareVersion();
               Semver obcVersion = SemverUtils.tryParseVersion(obcVersionStr);
               if (obcVersion == null) {
                  LOGGER.error("Unable to parse OBC firmware version ({}) for component {}", obcVersionStr, c);
                  return Either.left(new ErrorMessage("Unable to parse OBC firmware version"));
               }

               String obcHardwareSoftwareVersionStr = bootloader.getHardwareSoftwareVersion();
               Semver obcHardwareSoftwareVersion = SemverUtils.tryParseVersion(obcHardwareSoftwareVersionStr);
               if (obcHardwareSoftwareVersion == null) {
                  LOGGER.error("Unable to parse OBC firmware hardware software version ({}) for component {}", obcHardwareSoftwareVersionStr, c);
                  return Either.left(new ErrorMessage("Unable to parse OBC firmware hardware software version"));
               }

               IbdVersionInfoBes3 bootloaderVersionInfo;
               if (this.isGreaterThanWithoutSuffixAndBuild(obcVersion, componentVersion)) {
                  bootloaderVersionInfo = new IbdVersionInfoBes3(
                     updateSetsResponseData.getId(),
                     null,
                     null,
                     bootloader.getProductCode(),
                     bootloader.getSerialNumber(),
                     null,
                     Type.BOOTLOADER,
                     obcVersion,
                     obcHardwareSoftwareVersion,
                     bootloader.getDownloadUrl(),
                     bootloader.getLocalizedReleaseNotes(),
                     this.getPkiName(bootloader.getPki())
                  );
               } else {
                  bootloaderVersionInfo = new VersionInfoUpToDate(
                     updateSetsResponseData.getId(),
                     null,
                     null,
                     bootloader.getProductCode(),
                     null,
                     Type.BOOTLOADER,
                     obcVersion,
                     bootloader.getDownloadUrl(),
                     bootloader.getLocalizedReleaseNotes(),
                     this.getPkiName(bootloader.getPki())
                  );
               }

               this.bus.write(c.getDataPoints().getBootloaderUpdateAvailable(), bootloaderVersionInfo);
               updatedVersionInfos.add(c.getDataPoints().getBootloaderUpdateAvailable());
               return Either.right(Unit.INSTANCE);
            }
         )
         .orElseGet(() -> {
            LOGGER.error("Unable to find a component matching the OBC bootloader {}", bootloader);
            return Either.left(new ErrorMessage("Unable to find a component matching the OBC bootloader " + bootloader));
         });
   }

   private Either<ErrorResult, Unit> checkAvailableSoftwareUpdates(
      Set<Component> forComponents, List<WritableDataPoint<?>> updatedVersionInfos, UpdateSetsResponseData updateSetsResponseData
   ) {
      return updateSetsResponseData.getAttributes()
         .getSoftware()
         .getFirmware()
         .stream()
         .<Either<ErrorResult, Unit>>map(
            firmware -> this.getComponent(forComponents, firmware)
               .<Either<ErrorResult, Unit>>map(
                  c -> {
                     Semver componentVersion = this.bus.read(c.getDataPoints().getSoftwareVersion());
                     if (componentVersion == null) {
                        LOGGER.error("Unable to get software version of component {}", c);
                        return Either.left(new ErrorMessage("Unable to get software version of component " + c));
                     }

                     String obcVersionStr = firmware.getSoftwareVersion();
                     Semver obcVersion = SemverUtils.tryParseVersion(obcVersionStr);
                     if (obcVersion == null) {
                        LOGGER.error("Unable to parse OBC firmware version ({}) for component {}", obcVersionStr, c);
                        return Either.left(new ErrorMessage("Unable to parse OBC firmware version"));
                     }

                     String obcHardwareSoftwareVersionStr = firmware.getHardwareSoftwareVersion();
                     Semver obcHardwareSoftwareVersion = SemverUtils.tryParseVersion(obcHardwareSoftwareVersionStr);
                     if (obcHardwareSoftwareVersion == null) {
                        LOGGER.error("Unable to parse OBC firmware hardware software version ({}) for component {}", obcHardwareSoftwareVersionStr, c);
                        return Either.left(new ErrorMessage("Unable to parse OBC firmware hardware software version"));
                     }

                     boolean isInFbl = this.bus.read(c.getDataPoints().getConnectedState()) == EConnectedState.BOOTLOADER;
                     IbdVersionInfoBes3 softwareVersionInfo;
                     if (!isInFbl && !this.isGreaterThanWithoutSuffixAndBuild(obcVersion, componentVersion)) {
                        softwareVersionInfo = new VersionInfoUpToDate(
                           updateSetsResponseData.getId(),
                           null,
                           null,
                           firmware.getProductCode(),
                           null,
                           Type.FIRMWARE,
                           obcVersion,
                           firmware.getDownloadUrl(),
                           firmware.getLocalizedReleaseNotes(),
                           this.getPkiName(firmware.getPki())
                        );
                     } else {
                        softwareVersionInfo = new IbdVersionInfoBes3(
                           updateSetsResponseData.getId(),
                           null,
                           null,
                           firmware.getProductCode(),
                           firmware.getSerialNumber(),
                           null,
                           Type.FIRMWARE,
                           obcVersion,
                           obcHardwareSoftwareVersion,
                           firmware.getDownloadUrl(),
                           firmware.getLocalizedReleaseNotes(),
                           this.getPkiName(firmware.getPki())
                        );
                     }

                     this.bus.write(c.getDataPoints().getSoftwareUpdateAvailable(), softwareVersionInfo);
                     updatedVersionInfos.add(c.getDataPoints().getSoftwareUpdateAvailable());
                     return Either.right(Unit.INSTANCE);
                  }
               )
               .orElseGet(() -> {
                  LOGGER.error("Unable to find a component matching the OBC firmware {}", firmware);
                  return Either.left(new ErrorMessage("Unable to find a component matching the OBC firmware " + firmware));
               })
         )
         .collect(EitherUtils.chainCollectDirect(Unit.INSTANCE));
   }

   @NotNull
   private String getPkiName(Pki pki) {
      return this.getPkiName(pki, Pki::getValue);
   }

   @NotNull
   private String getPkiName(com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesSoftwareBootloader.Pki pki) {
      return this.getPkiName(pki, com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesSoftwareBootloader.Pki::getValue);
   }

   @NotNull
   private String getPkiName(com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesApplicationsProduct.Pki pki) {
      return this.getPkiName(
         pki, com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesApplicationsProduct.Pki::getValue
      );
   }

   @NotNull
   private String getPkiName(com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesApplicationsAssistModes.Pki pki) {
      return this.getPkiName(
         pki, com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesApplicationsAssistModes.Pki::getValue
      );
   }

   @NotNull
   private <P> String getPkiName(P pki, Function<P, String> getValueMapper) {
      return Optional.ofNullable(pki).map(getValueMapper).orElse("unknown");
   }

   public boolean isGreaterThanWithoutSuffixAndBuild(Semver version, Semver otherVersion) {
      return version.withClearedSuffixAndBuild().isGreaterThan(otherVersion.withClearedSuffixAndBuild());
   }

   private Optional<Component> getComponent(Set<Component> forComponents, UpdateSetsResponseAttributesSoftwareFirmware firmware) {
      return forComponents.stream()
         .filter(
            c -> Objects.equals(this.bus.read(c.getDataPoints().getSerialNumber()), firmware.getSerialNumber())
               && ProductCodeUtils.matches(firmware.getProductCode(), this.bus.read(c.getDataPoints().getProductCode()))
         )
         .findAny();
   }

   private Optional<Component> getComponent(Set<Component> forComponents, UpdateSetsResponseAttributesSoftwareBootloader bootloader) {
      return forComponents.stream()
         .filter(
            c -> Objects.equals(this.bus.read(c.getDataPoints().getSerialNumber()), bootloader.getSerialNumber())
               && ProductCodeUtils.matches(bootloader.getProductCode(), this.bus.read(c.getDataPoints().getProductCode()))
         )
         .findAny();
   }

   protected Either<ErrorResult, List<DownloadProgress>> downloadUpdates(Set<Component> forComponents) {
      return this.bus.rpcSync(DownloadLatestFirmwares.INSTANCE, forComponents);
   }
}
