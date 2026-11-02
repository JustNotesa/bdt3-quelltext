package com.bosch.ebike.diagnostic.feature.softwareupdate;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.BduApplications;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.BikeInformation;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BduApplication;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.ComponentSoftwareUpdateDetails;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.SoftwareUpdateResult;
import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.data.softwareupdate.ApplicationUpdateDetails;
import com.bosch.ebike.diagnostic.data.softwareupdate.AssistModeUpdateDetails;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateResultInfo;
import com.bosch.ebike.diagnostic.data.softwareupdate.SoftwareUpdateBikeInfo;
import com.bosch.ebike.diagnostic.data.softwareupdate.SoftwareUpdateGeneralInfo;
import com.bosch.ebike.diagnostic.data.softwareupdate.SoftwareUpdateSource;
import com.bosch.ebike.diagnostic.data.softwareupdate.SoftwareUpdateVersions;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes3;
import com.bosch.ebike.diagnostic.feature.serviceinspection.data.BikeIdentifier;
import com.bosch.ebike.diagnostic.service.bes3.bikesession.BikeSessionService;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J4\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0014J#\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002\u00a2\u0006\u0002\u0010\u001cJ\u001c\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\n2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0&J0\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u000e0.J \u00100\u001a\u0004\u0018\u00010\u000b2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u00102\u001a\u0004\u0018\u00010\"J\u0010\u00103\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00066",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/softwareupdate/SoftwareUpdateResultSourceBes3;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bikeSessionService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSessionService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSessionService;)V",
         "createComponentSoftwareUpdateDetail",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/ComponentSoftwareUpdateDetails;",
         "identificationData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "updatedBootloader",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfoBes3;",
         "updatedFirmware",
         "productName",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "createSoftwareUpdateResult",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/SoftwareUpdateResult;",
         "updateSet",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;",
         "resultInfo",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateResultInfo;",
         "doInit",
         "",
         "getAppDetail",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/ApplicationUpdateDetails;",
         "application",
         "configVersion",
         "",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfoBes3;Ljava/lang/Integer;)Lcom/bosch/ebike/diagnostic/data/softwareupdate/ApplicationUpdateDetails;",
         "getAssistModeFormerVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "applications",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/BduApplications;",
         "id",
         "",
         "getAssistModesAndApplications",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/AssistModeUpdateDetails;",
         "getBikeIdentifier",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;",
         "getComponentSoftwareUpdateDetails",
         "bikeInformation",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BikeInformation;",
         "releaseSet",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
         "productNames",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "getVersionEntryForProductCode",
         "list",
         "productCode",
         "parseMinorVersion",
         "version",
         "Companion",
         "bdp-feature"
   }
)
public final class SoftwareUpdateResultSourceBes3 extends AbstractService {
   @NotNull
   public static final SoftwareUpdateResultSourceBes3.Companion Companion = new SoftwareUpdateResultSourceBes3.Companion(null);
   @NotNull
   private final BikeSessionService bikeSessionService;
   private static final Logger LOGGER = LoggerFactory.getLogger(SoftwareUpdateResultSourceBes3.class);

   @Inject
   public SoftwareUpdateResultSourceBes3(@NotNull BikeSessionService bikeSessionService) {
      super(CollectionsKt.listOf(bikeSessionService));
      Intrinsics.checkNotNullParameter(bikeSessionService, "bikeSessionService");
      this.bikeSessionService = bikeSessionService;
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   public final Flow<BikeIdentifier> getBikeIdentifier() {
      Flow $this$map$iv = this.bikeSessionService.getBikeSessionFlow();
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      return (Flow)new SoftwareUpdateResultSourceBes3$getBikeIdentifier$$inlined$map$1($this$unsafeTransform$iv$iv);
   }

   @NotNull
   public final SoftwareUpdateResult createSoftwareUpdateResult(@NotNull IbdUpdateReleaseSetInfoBes3 updateSet, @NotNull BikeUpdateResultInfo resultInfo) {
      SoftwareUpdateGeneralInfo generalInfo;
      List components;
      BduApplications applications;
      Integer configVersion;
      IbdVersionInfoBes3 applicationVersionInfo;
      label34: {
         Intrinsics.checkNotNullParameter(updateSet, "updateSet");
         Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
         LOGGER.info("Creating software update (forced={}) result with details: {}", resultInfo.getForcedUpdate(), updateSet.getBikeInformation().toString());
         UUID systemBikeId = updateSet.getBikeInformation().getBikeId();
         String oemBikeId = updateSet.getBikeInformation().getOemBikeId();
         String brandName = updateSet.getBikeInformation().getOemBrandIdentifier();
         BikeCategoryEnum bikeCategoryEnum = updateSet.getBikeInformation().getBikeCategory();
         String bikeCategory = bikeCategoryEnum != null ? bikeCategoryEnum.name() : null;
         SoftwareUpdateSource componentsx = SoftwareUpdateSource.BDP;
         UUID applicationsx = updateSet.getReleaseSet().getId();
         String gearShiftApp = updateSet.getReleaseSet().getName();
         SoftwareUpdateBikeInfo productApp = new SoftwareUpdateBikeInfo(systemBikeId, oemBikeId, brandName, bikeCategory, resultInfo.getOdometer());
         boolean speedRegionApp = resultInfo.getForcedUpdate();
         generalInfo = new SoftwareUpdateGeneralInfo(applicationsx, gearShiftApp, componentsx, productApp, speedRegionApp);
         components = this.getComponentSoftwareUpdateDetails(updateSet.getBikeInformation(), updateSet.getReleaseSet(), updateSet.getProductNames());
         applications = updateSet.getBikeInformation().getApplications();
         applicationVersionInfo = updateSet.getReleaseSet().getDuGearshift();
         if (applications != null) {
            BduApplication gearshiftApplication = applications.getGearshift();
            if (gearshiftApplication != null) {
               configVersion = gearshiftApplication.getConfigVersion();
               break label34;
            }
         }

         configVersion = null;
      }

      ApplicationUpdateDetails gearShiftApp;
      label29: {
         gearShiftApp = this.getAppDetail(applicationVersionInfo, configVersion);
         applicationVersionInfo = updateSet.getReleaseSet().getDuProduct();
         if (applications != null) {
            BduApplication productApplication = applications.getProduct();
            if (productApplication != null) {
               configVersion = productApplication.getConfigVersion();
               break label29;
            }
         }

         configVersion = null;
      }

      ApplicationUpdateDetails productApp;
      label24: {
         productApp = this.getAppDetail(applicationVersionInfo, configVersion);
         applicationVersionInfo = updateSet.getReleaseSet().getDuSpeedRegion();
         if (applications != null) {
            BduApplication speedRegionApplication = applications.getSpeedRegion();
            if (speedRegionApplication != null) {
               configVersion = speedRegionApplication.getConfigVersion();
               break label24;
            }
         }

         configVersion = null;
      }

      ApplicationUpdateDetails speedRegionApp = this.getAppDetail(applicationVersionInfo, configVersion);
      List assistModes = this.getAssistModesAndApplications(updateSet);
      return new SoftwareUpdateResult(generalInfo, assistModes, components, gearShiftApp, productApp, speedRegionApp);
   }

   @NotNull
   public final List<AssistModeUpdateDetails> getAssistModesAndApplications(@NotNull IbdUpdateReleaseSetInfoBes3 updateSet) {
      Intrinsics.checkNotNullParameter(updateSet, "updateSet");
      Iterable $this$map$iv = updateSet.getReleaseSet().getDuAssistModes();
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         IbdVersionInfoBes3 it = (IbdVersionInfoBes3)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(
            new AssistModeUpdateDetails(
               it.getName(),
               it.getId(),
               new SoftwareUpdateVersions(
                  this.getAssistModeFormerVersion(updateSet.getBikeInformation().getApplications(), it.getId()),
                  this.parseMinorVersion(it.getVersion()),
                  it.getLocalizedReleaseNotes()
               ),
               null,
               8,
               null
            )
         );
      }

      return CollectionsKt.toMutableList(destination$iv$iv);
   }

   private final Semver parseMinorVersion(Semver version) {
      return SemverUtils.parse(version.getMinor());
   }

   private final ApplicationUpdateDetails getAppDetail(IbdVersionInfoBes3 application, Integer configVersion) {
      return application != null
         ? new ApplicationUpdateDetails(
            application.getName(),
            application.getId(),
            new SoftwareUpdateVersions(
               SemverUtils.parse(configVersion), this.parseMinorVersion(application.getVersion()), application.getLocalizedReleaseNotes()
            )
         )
         : null;
   }

   private final Semver getAssistModeFormerVersion(BduApplications applications, String id) {
      Integer configVersion;
      label30: {
         LOGGER.debug("Looking for assist mode with id {} in assistModes {}", id, applications != null ? applications.getAssistModes() : null);
         if (applications != null) {
            Set assistModes = applications.getAssistModes();
            if (assistModes != null) {
               Iterable $this$firstOrNull$iv = assistModes;
               Iterator iterator = $this$firstOrNull$iv.iterator();

               Object matchingApplication;
               while (true) {
                  if (!iterator.hasNext()) {
                     matchingApplication = null;
                     break;
                  }

                  Object element$iv = iterator.next();
                  BduApplication it = (BduApplication)element$iv;
                  if (Intrinsics.areEqual(it.getConfigId(), id)) {
                     matchingApplication = element$iv;
                     break;
                  }
               }

               BduApplication application = (BduApplication)matchingApplication;
               if ((BduApplication)matchingApplication != null) {
                  configVersion = application.getConfigVersion();
                  break label30;
               }
            }
         }

         configVersion = null;
      }

      Integer version = configVersion;
      return SemverUtils.parse(version);
   }

   @NotNull
   public final List<ComponentSoftwareUpdateDetails> getComponentSoftwareUpdateDetails(
      @NotNull BikeInformation bikeInformation, @NotNull IbdUpdateReleaseSetBes3 releaseSet, @NotNull Map<Component, ? extends ProductName> productNames
   ) {
      Intrinsics.checkNotNullParameter(bikeInformation, "bikeInformation");
      Intrinsics.checkNotNullParameter(releaseSet, "releaseSet");
      Intrinsics.checkNotNullParameter(productNames, "productNames");
      Map $this$map$iv = bikeInformation.getIdentificationData();
      Map $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList($this$map$iv.size());

      for (Object item$iv$iv$o : $this$mapTo$iv$iv.entrySet()) {
         Entry item$iv$iv = (Entry)item$iv$iv$o;
         Entry entry = item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(
            this.createComponentSoftwareUpdateDetail(
               (IdentificationData)entry.getValue(), releaseSet.getBootloaders(), releaseSet.getFirmwares(), (ProductName)productNames.get(entry.getKey())
            )
         );
      }

      return CollectionsKt.toList(destination$iv$iv);
   }

   @NotNull
   public final ComponentSoftwareUpdateDetails createComponentSoftwareUpdateDetail(
      @NotNull IdentificationData identificationData,
      @NotNull List<? extends IbdVersionInfoBes3> updatedBootloader,
      @NotNull List<? extends IbdVersionInfoBes3> updatedFirmware,
      @Nullable ProductName productName
   ) {
      IbdVersionInfoBes3 firmwareVersionInfo;
      SoftwareUpdateVersions versions;
      Semver before;
      Semver after;
      label29: {
         Intrinsics.checkNotNullParameter(identificationData, "identificationData");
         Intrinsics.checkNotNullParameter(updatedBootloader, "updatedBootloader");
         Intrinsics.checkNotNullParameter(updatedFirmware, "updatedFirmware");
         firmwareVersionInfo = this.getVersionEntryForProductCode(updatedFirmware, identificationData.getProductCode());

         before = identificationData.getSoftwareVersion();
         if (firmwareVersionInfo != null) {
            after = firmwareVersionInfo.getVersion();
            if (after != null) {
               break label29;
            }
         }

         after = identificationData.getSoftwareVersion();
      }

      SoftwareUpdateVersions softwareVersion;
      IbdVersionInfoBes3 bootloaderVersionInfo;
      label23: {
         versions = new SoftwareUpdateVersions(
            before, after, firmwareVersionInfo != null ? firmwareVersionInfo.getLocalizedReleaseNotes() : null
         );
         softwareVersion = versions;
         bootloaderVersionInfo = this.getVersionEntryForProductCode(updatedBootloader, identificationData.getProductCode());

         before = identificationData.getBootloaderVersion();
         if (bootloaderVersionInfo != null) {
            after = bootloaderVersionInfo.getVersion();
            if (after != null) {
               break label23;
            }
         }

         after = identificationData.getBootloaderVersion();
      }

      versions = new SoftwareUpdateVersions(
         before, after, bootloaderVersionInfo != null ? bootloaderVersionInfo.getLocalizedReleaseNotes() : null
      );
      SoftwareUpdateVersions bootloaderVersion = versions;
      return new ComponentSoftwareUpdateDetails(
         identificationData.getSerialNumber(),
         identificationData.getPartNumber(),
         productName,
         identificationData.getProductCode(),
         softwareVersion,
         bootloaderVersion,
         identificationData.getHardwareVersion(),
         identificationData.getHardwareSoftwareVersion()
      );
   }

   @Nullable
   public final IbdVersionInfoBes3 getVersionEntryForProductCode(@NotNull List<? extends IbdVersionInfoBes3> list, @Nullable String productCode) {
      Intrinsics.checkNotNullParameter(list, "list");
      Iterable $this$firstOrNull$iv = list;
      Iterator iterator = $this$firstOrNull$iv.iterator();

      Object matchingEntry;
      while (true) {
         if (iterator.hasNext()) {
            Object element$iv = iterator.next();
            IbdVersionInfoBes3 it = (IbdVersionInfoBes3)element$iv;
            if (!Intrinsics.areEqual(it.getProductCodePattern(), productCode)) {
               continue;
            }

            matchingEntry = element$iv;
            break;
         }

         matchingEntry = null;
         break;
      }

      return (IbdVersionInfoBes3)matchingEntry;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/softwareupdate/SoftwareUpdateResultSourceBes3$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-feature"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
