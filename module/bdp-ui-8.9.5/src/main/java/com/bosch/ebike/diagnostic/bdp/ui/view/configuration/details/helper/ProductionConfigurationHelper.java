package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper;

import com.bosch.ebike.bes3.messagebus.RemoteControlStaticFeatureProperties;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Errors;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Errors.MoreThanOneFileFound;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Errors.NoFirmwareEntryFoundForHwSwVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetAbsConfigData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration.PowerPortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Errors.BlDowngrade;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Errors.BlIncompatibleBlOutdated;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Errors.BlMissing;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Errors.SwDowngrade;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Errors.SwIncompatibleBlOutdated;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Methods.CheckCompatibility;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.PrimaryBattery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Compatibility;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Gear;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Product;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Software;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.SpeedRegion;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.BrakeDiskFront;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.CalibrationType;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.Category;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeDiskCaliper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.SystemType;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.WheelCircumferenceFrontRange;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.WheelCircumferenceRearRange;
import com.bosch.ebike.diagnostic.base.domain.framework.util.ProductCodeUtils;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PkiWarningProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SystemLanguageStringConverter;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.CompatibilityIssue;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.AssistModeDetailsI18n;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.bosch.ebike.diagnostic.domain.service.pki.PkiAddress.Methods.IsContainerPkiInconsistent;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.container.util.ConfigurationUtils;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.primitives.Ints;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javax.inject.Inject;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProductionConfigurationHelper {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionConfigurationHelper.class);
   @Inject
   private Bus bus;
   @Inject
   private LanguageWrapper language;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private PkiWarningProvider pkiWarningProvider;
   @Inject
   private Bes3BusBikeInformationService bikeInformationService;
   private final ConfigurationIssues translation;
   private static final String RANGE_EXTENDER_PRODUCT_CODE_SUBSTRING = "BBP36";
   private final LoadingCache<ConfigurationSet, Optional<CompatibilityIssue>> checkPkiCache = CacheBuilder.newBuilder()
      .build(
         new CacheLoader<ConfigurationSet, Optional<CompatibilityIssue>>() {
            @NotNull
            public Optional<CompatibilityIssue> load(@NotNull ConfigurationSet key) {
               HashSet<String> pkiStrings = new HashSet<>();
               ProductionConfigurationHelper.this.getProductionContainer(key)
                  .mapRight(ProductionContainerData::getSoftware)
                  .mapRight(Software::getFirmware)
                  .handleRight(firmwares -> pkiStrings.addAll(firmwares.stream().map(Firmware::getPki).collect(Collectors.toSet())));
               return ProductionConfigurationHelper.this.bus
                  .rpcSync(IsContainerPkiInconsistent.INSTANCE, pkiStrings)
                  .observeLeft(EitherUtils.log(ProductionConfigurationHelper.LOGGER))
                  .mapRight(isInconsistent -> ProductionConfigurationHelper.this.createCompatibilityIssue(pkiStrings, isInconsistent))
                  .mapRight(Optional::ofNullable)
                  .orElse(Optional.empty());
            }
         }
      );
   private final LoadingCache<Triple<Long, Component, IdentificationData>, List<CompatibilityIssue>> checkCompatCache = CacheBuilder.newBuilder()
      .build(
         new CacheLoader<Triple<Long, Component, IdentificationData>, List<CompatibilityIssue>>() {
            @NotNull
            public List<CompatibilityIssue> load(@NotNull Triple<Long, Component, IdentificationData> it) {
               IdentificationData componentInfo = it.getThird();
               Semver softwareVersionBike = ProductionConfigurationHelper.trimTag(componentInfo.getSoftwareVersion());
               Semver hardwareSoftwareVersionBike = ProductionConfigurationHelper.trimTag(componentInfo.getHardwareSoftwareVersion());
               Semver bootloaderVersionBike = ProductionConfigurationHelper.trimTag(componentInfo.getBootloaderVersion());
               String productCode = componentInfo.getProductCode();
               StringExpression namedProductCode = ProductionConfigurationHelper.this.getNamedProductCode(productCode);
               if (softwareVersionBike != null && hardwareSoftwareVersionBike != null && bootloaderVersionBike != null) {
                  Either<List<? extends ErrorResult>, List<? extends ErrorResult>> eitherErrors = ProductionConfigurationHelper.this.bus
                     .rpcSync(CheckCompatibility.INSTANCE, new Pair<>(it.getFirst(), componentInfo))
                     .mapLeft(List::of);
                  List<? extends ErrorResult> errors = Either.fromEither(eitherErrors);
                  return errors.stream()
                     .map(
                        e -> ProductionConfigurationHelper.this.translateCompatibilityError(
                           softwareVersionBike, hardwareSoftwareVersionBike, bootloaderVersionBike, namedProductCode, e
                        )
                     )
                     .toList();
               } else {
                  ProductionConfigurationHelper.LOGGER
                     .error(
                        "Error reading {}: {} | {} | {} | {}",
                        it.getSecond().getAddress(),
                        productCode,
                        softwareVersionBike,
                        hardwareSoftwareVersionBike,
                        bootloaderVersionBike
                     );
                  return List.of(
                     new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, ProductionConfigurationHelper.this.translation.errorReadingBikeDetails())
                  );
               }
            }
         }
      );

   @Inject
   protected ProductionConfigurationHelper(BdPropertiesFactory propertiesFactory) {
      this.translation = propertiesFactory.create(ConfigurationIssues.class);
   }

   private static Semver trimTag(Semver v) {
      return v == null ? null : v.withClearedSuffix().withClearedBuild();
   }

   public void evaluateContainerCompatibility(@NotNull ProductionConfiguration configuration, boolean skipChecksumCheck) {
      this.evaluateContainerCompatibility(
         configuration, skipChecksumCheck, !Boolean.TRUE.equals(this.bus.read(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut()))
      );
   }

   public void evaluateContainerCompatibility(
      @NotNull ProductionConfiguration targetConfiguration, boolean skipChecksumCheck, boolean skipBikeCompatibilityCheck
   ) {
      ConfigurationData currentConfiguration;
      Map<Component, IdentificationData> componentInfos;
      if (!skipBikeCompatibilityCheck) {
         componentInfos = this.bus
            .rpcSync(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsAll())
            .observeLeft(e -> EitherUtils.log(LOGGER, e, "Error reading connected components"))
            .andThen(
               components -> components.stream()
                  .filter(component -> this.isComponentReadableByBrc(component))
                  .map(c -> this.bikeInformationService.getComponentAdapter(c).getIdentificationData().mapRight(it -> new Pair<>(c, it)))
                  .collect(EitherUtils.streamCollectDirect())
                  .observeLeft(EitherUtils.log(LOGGER, "error reading bike details"))
            )
            .mapRight(datas -> datas.collect(Collectors.toMap(Pair::getFirst, Pair::getSecond)))
            .orElse(null);
         currentConfiguration = this.bus
            .rpcSync(Bike.INSTANCE.getMethods().getReadOemConfiguration())
            .observeLeft(EitherUtils.log(LOGGER, "Error reading bike configuration"))
            .orElse(null);
      } else {
         componentInfos = null;
         currentConfiguration = null;
      }

      this.evaluateContainerCompatibility(currentConfiguration, targetConfiguration, skipChecksumCheck, skipBikeCompatibilityCheck, componentInfos);
   }

   private boolean isComponentReadableByBrc(Component component) {
      if (component != Components.INSTANCE.Battery(1)) {
         return true;
      }

      RemoteControlStaticFeatureProperties featureProperties = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getRemoteControlStaticFeatureProperties());
      return featureProperties != null && featureProperties.getDualBatterySoftwareUpdate();
   }

   public void evaluateContainerCompatibility(
      @Nullable ConfigurationData currentConfiguration,
      @NotNull ProductionConfiguration targetConfiguration,
      boolean skipChecksumCheck,
      boolean skipBikeCompatibilityCheck,
      @Nullable Map<Component, IdentificationData> componentInfos
   ) {
      synchronized (targetConfiguration) {
         targetConfiguration.getContainerCompatibilityIssues().clear();
         Pair<ProductionConfiguration.ContainerCompatibility, List<CompatibilityIssue>> compatibilityAndIssues = this.evaluateContainerCompatibilityPure(
            currentConfiguration, targetConfiguration, skipChecksumCheck, skipBikeCompatibilityCheck, componentInfos
         );
         ProductionConfiguration.ContainerCompatibility compatibility = compatibilityAndIssues.getFirst();
         List<CompatibilityIssue> issues = compatibilityAndIssues.getSecond();
         targetConfiguration.containerCompatibilityProperty().set(compatibility);
         targetConfiguration.getContainerCompatibilityIssues().setAll(issues);
      }
   }

   public Pair<ProductionConfiguration.ContainerCompatibility, List<CompatibilityIssue>> evaluateContainerCompatibilityPure(
      @Nullable ConfigurationData currentConfiguration,
      @NotNull ProductionConfiguration targetConfiguration,
      boolean skipChecksumCheck,
      boolean skipBikeCompatibilityCheck,
      @Nullable Map<Component, IdentificationData> componentInfos
   ) {
      List<CompatibilityIssue> issues = new ArrayList<>();
      Optional<CompatibilityIssue> issue = this.getConfigurationSet(targetConfiguration).mapRight(this::getConfigurationPkiIssue).orElse(Optional.empty());
      issue.ifPresent(issues::add);
      Either<StringExpression, Unit> offlineIssue = this.validateContainerOffline(targetConfiguration, skipChecksumCheck);
      ProductionConfiguration.ContainerCompatibility compatibility;
      if (offlineIssue.isLeft()) {
         issues.add(new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, offlineIssue.getLeft()));
         compatibility = ProductionConfiguration.ContainerCompatibility.INVALID;
      } else if (skipBikeCompatibilityCheck) {
         issues.add(new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, this.translation.noBikeConnected()));
         compatibility = ProductionConfiguration.ContainerCompatibility.BIKE_NOT_CONNECTED;
      } else {
         List<CompatibilityIssue> bikeIssues = this.getConfigurationSet(targetConfiguration)
            .andThen(this::getProductionContainer)
            .mapLeft(l -> List.of(new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, l)))
            .andThen(productionContainer -> this.validateWithConnectedBike(currentConfiguration, targetConfiguration, componentInfos, productionContainer))
            .swap()
            .orElseGet(left -> List.of());
         issues.addAll(this.removeDuplicates(bikeIssues));
         if (issues.stream().map(CompatibilityIssue::getSeverity).anyMatch(CompatibilityIssue.Severity.ERROR::equals)) {
            compatibility = ProductionConfiguration.ContainerCompatibility.INCOMPATIBLE;
         } else if (issues.stream().map(CompatibilityIssue::getSeverity).anyMatch(CompatibilityIssue.Severity.WARNING::equals)) {
            compatibility = ProductionConfiguration.ContainerCompatibility.COMPATIBLE_WITH_WARNINGS;
         } else if (issues.stream().map(CompatibilityIssue::getSeverity).anyMatch(CompatibilityIssue.Severity.INFO::equals)) {
            compatibility = ProductionConfiguration.ContainerCompatibility.COMPATIBLE_WITH_INFOS;
         } else {
            compatibility = ProductionConfiguration.ContainerCompatibility.COMPATIBLE;
         }
      }

      return new Pair<>(compatibility, issues);
   }

   private Optional<CompatibilityIssue> getConfigurationPkiIssue(@NotNull ConfigurationSet configSet) {
      try {
         return this.checkPkiCache.get(configSet);
      } catch (ExecutionException e) {
         LOGGER.warn("Error getting configuration PKI issue", e);
         return Optional.empty();
      }
   }

   private CompatibilityIssue createCompatibilityIssue(HashSet<String> pkiStrings, Boolean isInconsistent) {
      if (Boolean.TRUE.equals(isInconsistent)) {
         StringBinding componentPkiString = this.pkiWarningProvider.getPkiWarningTextForContainer(pkiStrings);
         return new CompatibilityIssue(CompatibilityIssue.Severity.WARNING, componentPkiString);
      } else {
         return null;
      }
   }

   Collection<CompatibilityIssue> removeDuplicates(Collection<CompatibilityIssue> list) {
      return list.stream()
         .sequential()
         .collect(
            Collectors.toMap(
               CompatibilityIssue::getContent,
               Function.identity(),
               (b1, b2) -> CompatibilityIssue.getDefaultComparator().compare(b1, b2) > 0 ? b2 : b1,
               LinkedHashMap::new
            )
         )
         .values();
   }

   private Either<StringExpression, ConfigurationSet> getConfigurationSet(@NotNull ProductionConfiguration configuration) {
      Long configurationSetId = configuration.getDetails().getParentId();
      return configurationSetId == null
         ? Either.left(this.translation.errorNoContainer())
         : Either.right(ConfigurationSetKt.GetConfigurationSet(configurationSetId));
   }

   private Either<StringExpression, ProductionContainerData> getProductionContainer(@NotNull ConfigurationSet configurationSet) {
      Long containerId = this.bus.read(configurationSet.getDataPoints().getProductionContainer());
      String configurationSetName = this.bus.read(configurationSet.getDataPoints().getName());
      return containerId == null
         ? Either.left(Bindings.format(this.translation.errorNoContainer().get(), configurationSetName))
         : this.bus.rpcSync(GetProductionContainerData.INSTANCE, containerId).mapLeft(e -> {
            EitherUtils.log(LOGGER, e);
            return Bindings.format(this.translation.errorNoContainer().get(), configurationSetName);
         });
   }

   private Either<StringExpression, Unit> validateContainerOffline(@NotNull ProductionConfiguration configuration, boolean skipChecksumCheck) {
      if (!skipChecksumCheck && !this.validateValueChecksums(configuration.getDetails())) {
         return Either.left(this.translation.errorManipulatedConfiguration());
      }

      SystemLanguageStringConverter converter = new SystemLanguageStringConverter();
      return !converter.isValid(configuration.getDetails().getDisplayLanguage())
         ? Either.left(this.translation.errorInvalidConfiguration())
         : this.getConfigurationSet(configuration)
            .andThen(
               configurationSet -> this.getProductionContainer(configurationSet)
                  .andThen(productionContainer -> this.validateProductionContainerOffline(configuration, configurationSet, productionContainer))
            );
   }

   @NotNull
   private Either<StringExpression, Unit> validateProductionContainerOffline(
      @NotNull ProductionConfiguration configuration, ConfigurationSet configurationSet, ProductionContainerData productionContainer
   ) {
      if (!this.validateProductionContainerReferences(productionContainer, configuration)) {
         return Either.left(this.translation.errorInvalidConfiguration());
      }

      ConfigurationDetails details = configuration.getDetails();
      if (Boolean.TRUE.equals(details.getAbsBuiltIn())) {
         Either<ErrorResult, AbsConfigData> mbAbsConfig = this.bus.rpcSync(GetAbsConfigData.INSTANCE, productionContainer.getAbsConfigId());
         if (mbAbsConfig.isLeft()) {
            String configurationSetName = this.bus.read(configurationSet.getDataPoints().getName());
            return Either.left(Bindings.format(this.translation.errorNoContainer().get(), configurationSetName));
         }

         if (this.validateAbsConfig(details, mbAbsConfig.getRight()) == null) {
            return Either.left(this.translation.errorInvalidConfiguration());
         }
      }

      if (details.getConnectModuleReadiness() != null
         && !EConnectModuleReadiness.NOT_READY_NOT_ASSEMBLED.equals(details.getConnectModuleReadiness())
         && this.bduFirmwareDoesntSupportBcmReadiness(productionContainer)) {
         return Either.left(this.translation.errorInvalidConfiguration());
      } else if (EConnectModuleReadiness.READY_ASSEMBLED.equals(details.getConnectModuleReadiness()) && this.containsNoBcmFirmware(productionContainer)) {
         return Either.left(this.translation.errorInvalidConfiguration());
      } else {
         return Boolean.TRUE.equals(details.getConnectBleDevices()) && this.brcFirmwareDoesNotSupportBle(productionContainer)
            ? Either.left(this.translation.errorInvalidConfiguration())
            : Either.right(Unit.INSTANCE);
      }
   }

   private boolean bduFirmwareDoesntSupportBcmReadiness(ProductionContainerData productionContainer) {
      return productionContainer.getSoftware() == null
         || productionContainer.getSoftware()
            .getFirmware()
            .stream()
            .noneMatch(
               f -> f.getProductCode().startsWith("BDU")
                  && SemverUtils.tryParseVersionSafe(f.getSoftwareVersion(), new Semver("0.0.0"))
                     .isGreaterThanOrEqualTo(Firmware.BDU_FIRST_MY23_VERSION_WITH_CONNECT_MODULE_READINESS)
            );
   }

   private boolean brcFirmwareDoesNotSupportBle(ProductionContainerData productionContainerData) {
      return null == productionContainerData.getSoftware()
         || productionContainerData.getSoftware()
            .getFirmware()
            .stream()
            .noneMatch(
               firmware -> firmware.getProductCode().startsWith("BRC")
                  && SemverUtils.tryParseVersionSafe(firmware.getSoftwareVersion(), new Semver("1.0.0"))
                     .isGreaterThanOrEqualTo(Firmware.BRC_FIRST_MY23_VERSION_WITH_BLE_COMPATIBILITY)
            );
   }

   private boolean containsNoBcmFirmware(ProductionContainerData productionContainer) {
      return productionContainer.getSoftware() == null
         || productionContainer.getSoftware().getFirmware().stream().noneMatch(f -> f.getProductCode().startsWith("BCM"));
   }

   @NotNull
   private Either<List<CompatibilityIssue>, Unit> validateWithConnectedBike(
      @Nullable ConfigurationData currentConfiguration,
      @NotNull ProductionConfiguration targetConfiguration,
      @Nullable Map<Component, IdentificationData> componentInfos,
      ProductionContainerData productionContainer
   ) {
      if (currentConfiguration != null && componentInfos != null) {
         ArrayList<CompatibilityIssue> issues = componentInfos.entrySet().stream().map(entry -> {
            Component component = entry.getKey();
            IdentificationData componentInfo = entry.getValue();
            return this.getCompatibilityIssues(targetConfiguration, productionContainer, component, componentInfo);
         }).flatMap(Collection::stream).collect(Collectors.toCollection(ArrayList::new));
         if (!componentInfos.containsKey(RemoteControl.INSTANCE)) {
            issues.add(new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, this.translation.errorReadingBikeDetails()));
         } else {
            if (this.isRangeExtenderIssueDetected(targetConfiguration, componentInfos)) {
               issues.add(new CompatibilityIssue(CompatibilityIssue.Severity.WARNING, this.translation.errorRangeExtenderDetectedButNotConfigured()));
            }

            boolean isBcmDetectable = this.isBcmDetectable(componentInfos);
            boolean isAbsDetectable = this.isAbsDetectable(currentConfiguration, componentInfos);
            issues.addAll(this.checkBcmCompatibility(targetConfiguration, componentInfos, isBcmDetectable));
            issues.addAll(this.checkAbsCompatibility(productionContainer, targetConfiguration, componentInfos, isAbsDetectable));
         }

         return issues.isEmpty() ? Either.right(Unit.INSTANCE) : Either.left(issues);
      } else {
         return Either.left(List.of(new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, this.translation.errorReadingBikeDetails())));
      }
   }

   @NotNull
   private List<CompatibilityIssue> getCompatibilityIssues(
      @NotNull ProductionConfiguration targetConfiguration, ProductionContainerData productionContainer, Component component, IdentificationData componentInfo
   ) {
      return this.evaluateComponentCompatibility(
         productionContainer.getDbId(),
         targetConfiguration.getDetails().getProduct(productionContainer).orElse(null),
         targetConfiguration.getDetails().getGearShift(productionContainer).orElse(null),
         targetConfiguration.getDetails().getSpeedRegion(productionContainer).orElse(null),
         targetConfiguration.getDetails()
            .getAssistModes()
            .stream()
            .filter(AssistModeData::isAvailableOnBike)
            .flatMap(it -> it.getAssistMode(productionContainer).stream()),
         component,
         componentInfo
      );
   }

   private Collection<CompatibilityIssue> checkBcmCompatibility(
      @NotNull ProductionConfiguration configuration, @NotNull Map<Component, IdentificationData> componentInfos, boolean isBcmDetectable
   ) {
      ArrayList<CompatibilityIssue> result = new ArrayList<>();
      EConnectModuleReadiness connectModuleReadiness = configuration.getDetails().getConnectModuleReadiness();
      boolean bcmConfigured = EConnectModuleReadiness.READY_ASSEMBLED == connectModuleReadiness;
      boolean bcmDetected = componentInfos.containsKey(ConnectModule.INSTANCE);
      if (bcmConfigured && !bcmDetected) {
         if (isBcmDetectable) {
            result.add(
               new CompatibilityIssue(CompatibilityIssue.Severity.WARNING, this.translation.hintConnectModulConfiguredAsReadyAndAssembledButNotConnected())
            );
         } else {
            result.add(
               new CompatibilityIssue(CompatibilityIssue.Severity.INFO, this.translation.hintConnectModulConfiguredAsReadyAndAssembledButNotConnected())
            );
         }
      } else if (bcmDetected && !bcmConfigured) {
         if (EConnectModuleReadiness.NOT_READY_NOT_ASSEMBLED == connectModuleReadiness) {
            result.add(new CompatibilityIssue(CompatibilityIssue.Severity.WARNING, this.translation.hintConnectModulNotConfiguredButConnected()));
         } else {
            result.add(
               new CompatibilityIssue(CompatibilityIssue.Severity.WARNING, this.translation.hintConnectModulConfiguredAsReadyAndNotAssembledButConnected())
            );
         }
      }

      return result;
   }

   private Collection<CompatibilityIssue> checkAbsCompatibility(
      ProductionContainerData productionContainer,
      @NotNull ProductionConfiguration configuration,
      @NotNull Map<Component, IdentificationData> componentInfos,
      boolean isAbsDetectable
   ) {
      ArrayList<CompatibilityIssue> result = new ArrayList<>();
      boolean absConfigured = Boolean.TRUE.equals(configuration.getDetails().getAbsBuiltIn());
      IdentificationData absInfo = componentInfos.get(AntiLockBrakeSystem.INSTANCE);
      boolean absDetected = absInfo != null;
      if (absConfigured && !absDetected) {
         if (isAbsDetectable) {
            result.add(new CompatibilityIssue(CompatibilityIssue.Severity.WARNING, this.translation.hintAbsConfiguredButNotConnected()));
         } else {
            result.add(new CompatibilityIssue(CompatibilityIssue.Severity.INFO, this.translation.hintAbsConfiguredButNotConnected()));
         }
      } else if (absDetected && !absConfigured) {
         result.add(new CompatibilityIssue(CompatibilityIssue.Severity.WARNING, this.translation.hintAbsNotConfiguredButConnected()));
      }

      if (absConfigured && absDetected) {
         Either<ErrorResult, AbsConfigData> mbAbsConfig = this.bus.rpcSync(GetAbsConfigData.INSTANCE, productionContainer.getAbsConfigId());
         ConfigurationSet configurationSet = configuration.getDetails().getParent();
         if (mbAbsConfig.isLeft()) {
            String configurationSetName = configurationSet == null ? null : this.bus.read(configurationSet.getDataPoints().getName());
            result.add(
               new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, Bindings.format(this.translation.errorNoContainer().get(), configurationSetName))
            );
         } else {
            result.addAll(this.checkAbsConfigurationCompatibility(absInfo, mbAbsConfig.getRight(), configuration.getDetails()));
         }
      }

      return result;
   }

   private Collection<? extends CompatibilityIssue> checkAbsConfigurationCompatibility(
      @NotNull IdentificationData absInfo, AbsConfigData absContainer, ConfigurationData config
   ) {
      AbsConfig absConfig = this.validateAbsConfig(config, absContainer);
      if (absConfig == null) {
         return List.of();
      }

      FrontBrakeDiskCaliper brake = absConfig.frontBrakeDiskCaliper();
      return !ProductCodeUtils.matches(brake.getProductCode(), absInfo.getProductCode())
         ? List.of(
            new CompatibilityIssue(
               CompatibilityIssue.Severity.ERROR,
               Bindings.format(this.translation.errorIncompatibleAbs().get(), absInfo.getProductCode(), brake.getProductCode())
            )
         )
         : List.of();
   }

   public boolean isBcmDetectable(@NotNull Map<Component, IdentificationData> componentInfos) {
      Semver brcSoftwareVersion = componentInfos.get(RemoteControl.INSTANCE).getSoftwareVersion();
      boolean isBduAndBbpInApplication = this.isComponentInApplication(DriveUnit.INSTANCE, componentInfos)
         && this.isComponentInApplication(PrimaryBattery.INSTANCE, componentInfos);
      return isBduAndBbpInApplication && brcSoftwareVersion.isGreaterThanOrEqualTo(Firmware.BRC_FIRST_MY23_VERSION_WITH_BAS_AND_BCM_COMPATIBILITY);
   }

   public boolean isAbsDetectable(@NotNull ConfigurationData currentConfiguration, @NotNull Map<Component, IdentificationData> componentInfos) {
      IdentificationData bdu = componentInfos.get(DriveUnit.INSTANCE);
      return this.isBcmDetectable(componentInfos)
         && (bdu != null && Bike.hasNoHighPowerPort(bdu.getProductCode()) || currentConfiguration.getHighPowerPortStatus() == PowerPortStatus.ACTIVE);
   }

   private boolean isRangeExtenderIssueDetected(ProductionConfiguration configuration, Map<Component, IdentificationData> componentInfos) {
      return configuration != null
         && Boolean.FALSE.equals(configuration.getDetails().rangeExtenderReadinessProperty().get())
         && (
            componentInfos.containsKey(PrimaryBattery.INSTANCE) && componentInfos.get(PrimaryBattery.INSTANCE).getProductCode().contains("BBP36")
               || componentInfos.containsKey(Components.INSTANCE.Battery(1))
                  && componentInfos.get(Components.INSTANCE.Battery(1)).getProductCode().contains("BBP36")
         );
   }

   public boolean isComponentInApplication(Component component, Map<Component, IdentificationData> componentInfo) {
      return Optional.ofNullable(componentInfo.get(component)).map(identificationData -> !identificationData.getInBootloader()).orElse(false);
   }

   private boolean validateValueChecksums(ConfigurationData config) {
      Short expectedRearWheelCircumferenceChecksum = Bike.INSTANCE.calculateRearWheelCircumferenceChecksum(config.getRearWheelCircumferenceOem());
      boolean rearWheelCircumferenceChecksumMatch = config.getRearWheelCircumferenceChecksum() != null
         && config.getRearWheelCircumferenceChecksum().equals(expectedRearWheelCircumferenceChecksum);
      Short expectedBikeCategoryChecksum = Bike.INSTANCE.calculateBikeCategoryChecksum(config.getBikeCategory());
      boolean bikeCategoryChecksumMatch = config.getBikeCategoryChecksum() != null && config.getBikeCategoryChecksum().equals(expectedBikeCategoryChecksum);
      boolean duChecksumsMatch = rearWheelCircumferenceChecksumMatch && bikeCategoryChecksumMatch;
      if (!rearWheelCircumferenceChecksumMatch) {
         LOGGER.error(
            "Rear wheel circumference checksum missmatch: expected checksum({}) = {}, but was {}",
            config.getRearWheelCircumferenceOem(),
            nullSafeHex(expectedRearWheelCircumferenceChecksum),
            nullSafeHex(config.getRearWheelCircumferenceChecksum())
         );
      }

      if (!bikeCategoryChecksumMatch) {
         LOGGER.error(
            "Bike category checksum missmatch: expected checksum({}) = {}, but was {}",
            config.getBikeCategory(),
            nullSafeHex(expectedBikeCategoryChecksum),
            nullSafeHex(config.getBikeCategoryChecksum())
         );
      }

      Either<ErrorResult, Unit> absChecksumValidation = ConfigurationUtils.validateAbsChecksums(config);
      if (absChecksumValidation.isLeft()) {
         LOGGER.error("Manipulated ABS configuration detected: {}", ((ErrorMessage)absChecksumValidation.getLeft()).getMsg());
      }

      return duChecksumsMatch && absChecksumValidation.isRight();
   }

   private static String nullSafeHex(Short nullableShort) {
      return nullableShort == null ? "null" : "0x" + Integer.toHexString(nullableShort);
   }

   private boolean validateProductionContainerReferences(ProductionContainerData productionContainer, ProductionConfiguration configuration) {
      ConfigurationDetails details = configuration.getDetails();
      Optional<Compatibility> compatiblity = productionContainer.getMatchingCompatibility(details);
      return compatiblity.isPresent();
   }

   private AbsConfig validateAbsConfig(ConfigurationData details, AbsConfigData absConfigData) {
      Stream<Pair<AbsConfig.Builder, Category>> categories = absConfigData.getCategories()
         .stream()
         .map(it -> new Pair<>(new AbsConfig.Builder().setCategory(it), it))
         .filter(c -> c.getSecond().geteBikeCategory() == details.getBikeCategory());
      Stream<Pair<AbsConfig.Builder, WheelCircumferenceRearRange>> rearRanges = descend(
            categories, Category::getWheelCircumferenceRearRanges, AbsConfig.Builder::setRearRange
         )
         .filter(
            r -> details.getRearWheelCircumferenceOem() != null
               && r.getSecond().getMin() <= details.getRearWheelCircumferenceOem()
               && r.getSecond().getMax() >= details.getRearWheelCircumferenceOem()
         );
      Stream<Pair<AbsConfig.Builder, WheelCircumferenceFrontRange>> frontRanges = descend(
            rearRanges, WheelCircumferenceRearRange::getWheelCircumferenceFrontRanges, AbsConfig.Builder::setFrontRange
         )
         .filter(
            r -> details.getFrontWheelCircumference() != null
               && r.getSecond().getMin() <= details.getFrontWheelCircumference()
               && r.getSecond().getMax() >= details.getFrontWheelCircumference()
         );
      Stream<Pair<AbsConfig.Builder, CalibrationType>> calibrations = descend(
            frontRanges, WheelCircumferenceFrontRange::getCalibrationTypes, AbsConfig.Builder::setCalibration
         )
         .filter(c -> Objects.equals(c.getSecond().getValue(), details.getAbsCalibration()));
      Stream<Pair<AbsConfig.Builder, SystemType>> systems = descend(calibrations, CalibrationType::getSystemTypes, AbsConfig.Builder::setSystem);
      Stream<Pair<AbsConfig.Builder, FrontBrakeDiskCaliper>> frontBrakeDiskCalipers = descend(
            systems, SystemType::getFrontBrakeDiskCalipers, AbsConfig.Builder::setFrontBrakeDiskCaliper
         )
         .filter(c -> Objects.equals(c.getSecond().getValue(), details.getFrontBrakeDiscCalliper()));
      Stream<Pair<AbsConfig.Builder, BrakeDiskFront>> frontBrakeDisks = descend(
            frontBrakeDiskCalipers, FrontBrakeDiskCaliper::getBrakeDisksFront, AbsConfig.Builder::setBrakeDiskFront
         )
         .filter(d -> d.getSecond().getValue() != null)
         .filter(d -> Objects.equals(Ints.tryParse(d.getSecond().getValue()), details.getFrontBrakeDiscDiameter()));
      return frontBrakeDisks.map(Pair::getFirst).map(AbsConfig.Builder::build).findAny().orElse(null);
   }

   private static <T1, T2> Stream<Pair<AbsConfig.Builder, T2>> descend(
      Stream<Pair<AbsConfig.Builder, T1>> before, Function<T1, Collection<T2>> getChildren, BiFunction<AbsConfig.Builder, T2, AbsConfig.Builder> builderSetter
   ) {
      return before.flatMap(
         it -> getChildren.apply(it.getSecond())
            .stream()
            .map(obj -> new Pair<>(builderSetter.apply(((AbsConfig.Builder)it.getFirst()).copy(), (T2)obj), (T2)obj))
      );
   }

   @NotNull
   private List<CompatibilityIssue> evaluateComponentCompatibility(
      Long productionContainerId,
      Product product,
      Gear gearShift,
      SpeedRegion speedRegion,
      Stream<AssistMode> assistModes,
      Component component,
      IdentificationData componentInfo
   ) {
      if (componentInfo == null) {
         LOGGER.error("Error reading component info for {}", component.getAddress());
         return List.of(new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, this.translation.errorReadingBikeDetails()));
      }

      if (product != null && gearShift != null && speedRegion != null) {
         String productCode = componentInfo.getProductCode();
         StringExpression namedProductCode = this.getNamedProductCode(productCode);
         ArrayList<CompatibilityIssue> issues = new ArrayList<>(this.checkFirmwareCompatibility(productionContainerId, component, componentInfo));
         if (component == DriveUnit.INSTANCE) {
            if (!productCode.matches(Bike.convertProductCodeToRegex(product.getProductCode()))) {
               issues.add(
                  new CompatibilityIssue(
                     CompatibilityIssue.Severity.ERROR,
                     Bindings.format(this.translation.errorIncompatibleProductApplication().get(), product.getName(), namedProductCode)
                  )
               );
            }

            if (!productCode.matches(Bike.convertProductCodeToRegex(gearShift.getProductCode()))) {
               issues.add(
                  new CompatibilityIssue(
                     CompatibilityIssue.Severity.ERROR,
                     Bindings.format(this.translation.errorIncompatibleGearShiftApplication().get(), gearShift.getName(), namedProductCode)
                  )
               );
            }

            if (!productCode.matches(Bike.convertProductCodeToRegex(speedRegion.getProductCode()))) {
               issues.add(
                  new CompatibilityIssue(
                     CompatibilityIssue.Severity.ERROR,
                     Bindings.format(this.translation.errorIncompatibleSpeedRegionApplication().get(), speedRegion.getName(), namedProductCode)
                  )
               );
            }

            issues.addAll(
               assistModes.<CompatibilityIssue>map(
                     assistMode -> !productCode.matches(Bike.convertProductCodeToRegex(assistMode.getProductCode()))
                        ? new CompatibilityIssue(
                           CompatibilityIssue.Severity.ERROR,
                           Bindings.format(
                              this.translation.errorIncompatibleAssistModeApplication().get(),
                              AssistModeDetailsI18n.getTranslation(this.language.selectedLanguageProperty(), assistMode),
                              namedProductCode
                           )
                        )
                        : null
                  )
                  .filter(Objects::nonNull)
                  .toList()
            );
         }

         return issues;
      } else {
         return List.of(new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, this.translation.errorIncompleteConfiguration()));
      }
   }

   private StringExpression getNamedProductCode(String productCode) {
      StringBinding nameOrNull = this.sharedProperties.productCodeToComponentPseudoNameOrNull(productCode);
      return nameOrNull == null ? Bindings.createStringBinding(() -> productCode) : Bindings.concat(nameOrNull, " ", productCode);
   }

   @NotNull
   private List<CompatibilityIssue> checkFirmwareCompatibility(Long productionContainerId, Component component, IdentificationData componentInfo) {
      try {
         return this.checkCompatCache.get(new Triple<>(productionContainerId, component, componentInfo));
      } catch (ExecutionException e) {
         LOGGER.error("Error getting firmware compatibility", e);
         return List.of(new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, this.translation.errorReadingBikeDetails()));
      }
   }

   @NotNull
   CompatibilityIssue translateCompatibilityError(
      Semver softwareVersionBike, Semver hardwareSoftwareVersionBike, Semver bootloaderVersionBike, StringExpression namedProductCode, ErrorResult e
   ) {
      if (e instanceof Errors) {
         return this.translateProductionContainerError(hardwareSoftwareVersionBike, namedProductCode, (Errors)e);
      } else {
         return e instanceof com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Errors
            ? this.translateProductionContainerFlashError(
               softwareVersionBike,
               bootloaderVersionBike,
               namedProductCode,
               (com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Errors)e
            )
            : new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, this.translation.errorIncompatibleConfiguration());
      }
   }

   @NotNull
   private CompatibilityIssue translateProductionContainerError(Semver hardwareSoftwareVersionBike, StringExpression namedProductCode, Errors e) {
      if (e instanceof NoFirmwareEntryFoundForHwSwVersion) {
         List<String> firmwareVersions = ((NoFirmwareEntryFoundForHwSwVersion)e).getAvailableHwSwVersions();
         return this.getHwSwIncompatibleCompatibilityIssue(hardwareSoftwareVersionBike, namedProductCode, firmwareVersions);
      } else if (e instanceof MoreThanOneFileFound) {
         List<String> firmwareVersions = ((MoreThanOneFileFound)e).getAvailableHwSwVersions();
         return this.getHwSwIncompatibleCompatibilityIssue(hardwareSoftwareVersionBike, namedProductCode, firmwareVersions);
      } else {
         return new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, Bindings.format(this.translation.errorUnavailableSoftware().get(), namedProductCode));
      }
   }

   @NotNull
   private CompatibilityIssue getHwSwIncompatibleCompatibilityIssue(
      Semver hardwareSoftwareVersionBike, StringExpression namedProductCode, List<String> firmwareVersions
   ) {
      String hardwareSoftwareVersionContainer = String.join(", ", firmwareVersions);
      return !hardwareSoftwareVersionContainer.isEmpty()
         ? new CompatibilityIssue(
            CompatibilityIssue.Severity.ERROR,
            Bindings.format(
               this.translation.errorIncompatibleHardwareSoftwareVersion().get(),
               namedProductCode,
               hardwareSoftwareVersionContainer,
               hardwareSoftwareVersionBike
            )
         )
         : new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, Bindings.format(this.translation.errorUnavailableSoftware().get(), namedProductCode));
   }

   @NotNull
   private CompatibilityIssue translateProductionContainerFlashError(
      Semver softwareVersionBike,
      Semver bootloaderVersionBike,
      StringExpression namedProductCode,
      com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Errors e
   ) {
      if (e instanceof BlMissing blMissing) { {
            Semver minimumRequiredBlVersion = blMissing.getMinimumRequiredBlVersion();
            return new CompatibilityIssue(
               CompatibilityIssue.Severity.ERROR,
               Bindings.format(this.translation.errorBootloaderRequiredButMissing().get(), namedProductCode, minimumRequiredBlVersion, bootloaderVersionBike)
            );
         }
      } else if (e instanceof BlDowngrade blDowngrade) { {
            Semver targetVersion = blDowngrade.getTargetSwVersion();
            return new CompatibilityIssue(
               CompatibilityIssue.Severity.ERROR,
               Bindings.format(this.translation.errorIncompatibleBootloaderSoftwareVersion().get(), namedProductCode, targetVersion, bootloaderVersionBike)
            );
         }
      } else if (e instanceof BlIncompatibleBlOutdated blIncompatibleBlOutdated) { {
            Semver minimumRequiredBlVersion = blIncompatibleBlOutdated.getMinimumRequiredBlVersion();
            return new CompatibilityIssue(
               CompatibilityIssue.Severity.ERROR,
               Bindings.format(this.translation.errorIncompatibleBootloaderVersion().get(), namedProductCode, minimumRequiredBlVersion, bootloaderVersionBike)
            );
         }
      } else if (e instanceof SwIncompatibleBlOutdated swIncompatibleBlOutdated) { {
            Semver minimumRequiredBlVersion = swIncompatibleBlOutdated.getMinimumRequiredBlVersion();
            return new CompatibilityIssue(
               CompatibilityIssue.Severity.ERROR,
               Bindings.format(this.translation.errorIncompatibleBootloaderVersion().get(), namedProductCode, minimumRequiredBlVersion, bootloaderVersionBike)
            );
         }
      } else if (e instanceof SwDowngrade swDowngrade) { {
            Semver targetVersion = swDowngrade.getTargetSwVersion();
            return new CompatibilityIssue(
               CompatibilityIssue.Severity.ERROR,
               Bindings.format(this.translation.errorIncompatibleSoftwareVersion().get(), namedProductCode, targetVersion, softwareVersionBike)
            );
         }
      } else {
            return new CompatibilityIssue(CompatibilityIssue.Severity.ERROR, this.translation.errorIncompatibleConfiguration());
      }
   }

   public Either<ErrorResult, ProductionConfiguration> fromConfiguration(Configuration configuration) {
      return ConfigurationDetailsHelper.fromConfiguration(configuration, this.bus).mapRight(configurationDetails -> {
         ProductionConfiguration data = new ProductionConfiguration(configurationDetails);
         data.setExcludedFromProduction(this.bus.read(configuration.getDataPoints().getExcludedFromProduction()));
         return data;
      });
   }
}
