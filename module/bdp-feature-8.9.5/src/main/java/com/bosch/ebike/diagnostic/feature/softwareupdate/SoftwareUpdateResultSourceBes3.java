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
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return (Flow)new SoftwareUpdateResultSourceBes3$getBikeIdentifier$$inlined$map$1($this$unsafeTransform$iv$iv);
   }

   @NotNull
   public final SoftwareUpdateResult createSoftwareUpdateResult(@NotNull IbdUpdateReleaseSetInfoBes3 updateSet, @NotNull BikeUpdateResultInfo resultInfo) {
      SoftwareUpdateGeneralInfo generalInfo;
      List components;
      BduApplications applications;
      Integer var21;
      IbdVersionInfoBes3 var10001;
      label34: {
         Intrinsics.checkNotNullParameter(updateSet, "updateSet");
         Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
         LOGGER.info("Creating software update (forced={}) result with details: {}", resultInfo.getForcedUpdate(), updateSet.getBikeInformation().toString());
         UUID systemBikeId = updateSet.getBikeInformation().getBikeId();
         String oemBikeId = updateSet.getBikeInformation().getOemBikeId();
         String brandName = updateSet.getBikeInformation().getOemBrandIdentifier();
         BikeCategoryEnum var10000 = updateSet.getBikeInformation().getBikeCategory();
         String bikeCategory = var10000 != null ? var10000.name() : null;
         SoftwareUpdateSource componentsx = SoftwareUpdateSource.BDP;
         UUID applicationsx = updateSet.getReleaseSet().getId();
         String gearShiftApp = updateSet.getReleaseSet().getName();
         SoftwareUpdateBikeInfo productApp = new SoftwareUpdateBikeInfo(systemBikeId, oemBikeId, brandName, bikeCategory, resultInfo.getOdometer());
         boolean speedRegionApp = resultInfo.getForcedUpdate();
         generalInfo = new SoftwareUpdateGeneralInfo(applicationsx, gearShiftApp, componentsx, productApp, speedRegionApp);
         components = this.getComponentSoftwareUpdateDetails(updateSet.getBikeInformation(), updateSet.getReleaseSet(), updateSet.getProductNames());
         applications = updateSet.getBikeInformation().getApplications();
         var10001 = updateSet.getReleaseSet().getDuGearshift();
         if (applications != null) {
            BduApplication var10002 = applications.getGearshift();
            if (var10002 != null) {
               var21 = var10002.getConfigVersion();
               break label34;
            }
         }

         var21 = null;
      }

      ApplicationUpdateDetails gearShiftApp;
      label29: {
         gearShiftApp = this.getAppDetail(var10001, var21);
         var10001 = updateSet.getReleaseSet().getDuProduct();
         if (applications != null) {
            BduApplication var22 = applications.getProduct();
            if (var22 != null) {
               var21 = var22.getConfigVersion();
               break label29;
            }
         }

         var21 = null;
      }

      ApplicationUpdateDetails productApp;
      label24: {
         productApp = this.getAppDetail(var10001, var21);
         var10001 = updateSet.getReleaseSet().getDuSpeedRegion();
         if (applications != null) {
            BduApplication var24 = applications.getSpeedRegion();
            if (var24 != null) {
               var21 = var24.getConfigVersion();
               break label24;
            }
         }

         var21 = null;
      }

      ApplicationUpdateDetails speedRegionApp = this.getAppDetail(var10001, var21);
      List assistModes = this.getAssistModesAndApplications(updateSet);
      return new SoftwareUpdateResult(generalInfo, assistModes, components, gearShiftApp, productApp, speedRegionApp);
   }

   @NotNull
   public final List<AssistModeUpdateDetails> getAssistModesAndApplications(@NotNull IbdUpdateReleaseSetInfoBes3 updateSet) {
      Intrinsics.checkNotNullParameter(updateSet, "updateSet");
      Iterable $this$map$iv = updateSet.getReleaseSet().getDuAssistModes();
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         IbdVersionInfoBes3 it = (IbdVersionInfoBes3)item$iv$iv;
         Collection var11 = destination$iv$iv;
         int $i$a$$map$SoftwareUpdateResultSourceBes3$getAssistModesAndApplications$1 = 0;
         var11.add(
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
      Integer var12;
      label30: {
         LOGGER.debug("Looking for assist mode with id {} in assistModes {}", id, applications != null ? applications.getAssistModes() : null);
         if (applications != null) {
            Set var10000 = applications.getAssistModes();
            if (var10000 != null) {
               Iterable $this$firstOrNull$iv = var10000;
               int $i$f$firstOrNull = 0;
               Iterator var6 = $this$firstOrNull$iv.iterator();

               Object var10;
               while (true) {
                  if (!var6.hasNext()) {
                     var10 = null;
                     break;
                  }

                  Object element$iv = var6.next();
                  BduApplication it = (BduApplication)element$iv;
                  int $i$a$$firstOrNull$SoftwareUpdateResultSourceBes3$getAssistModeFormerVersion$version$1 = 0;
                  if (Intrinsics.areEqual(it.getConfigId(), id)) {
                     var10 = element$iv;
                     break;
                  }
               }

               BduApplication var11 = (BduApplication)var10;
               if ((BduApplication)var10 != null) {
                  var12 = var11.getConfigVersion();
                  break label30;
               }
            }
         }

         var12 = null;
      }

      Integer version = var12;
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
      int $i$f$map = 0;
      Map $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList($this$map$iv.size());
      int $i$f$mapTo = 0;

      for (Object item$iv$iv$o : $this$mapTo$iv$iv.entrySet()) {
         Entry item$iv$iv = (Entry)item$iv$iv$o;
         Entry entry = item$iv$iv;
         Collection var13 = destination$iv$iv;
         int $i$a$$map$SoftwareUpdateResultSourceBes3$getComponentSoftwareUpdateDetails$1 = 0;
         var13.add(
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
      SoftwareUpdateVersions var10000;
      Semver var10002;
      Semver var10003;
      label29: {
         Intrinsics.checkNotNullParameter(identificationData, "identificationData");
         Intrinsics.checkNotNullParameter(updatedBootloader, "updatedBootloader");
         Intrinsics.checkNotNullParameter(updatedFirmware, "updatedFirmware");
         firmwareVersionInfo = this.getVersionEntryForProductCode(updatedFirmware, identificationData.getProductCode());

         var10002 = identificationData.getSoftwareVersion();
         if (firmwareVersionInfo != null) {
            var10003 = firmwareVersionInfo.getVersion();
            if (var10003 != null) {
               break label29;
            }
         }

         var10003 = identificationData.getSoftwareVersion();
      }

      SoftwareUpdateVersions softwareVersion;
      IbdVersionInfoBes3 bootloaderVersionInfo;
      label23: {
         var10000 = new SoftwareUpdateVersions(
            var10002, var10003, firmwareVersionInfo != null ? firmwareVersionInfo.getLocalizedReleaseNotes() : null
         );
         softwareVersion = var10000;
         bootloaderVersionInfo = this.getVersionEntryForProductCode(updatedBootloader, identificationData.getProductCode());

         var10002 = identificationData.getBootloaderVersion();
         if (bootloaderVersionInfo != null) {
            var10003 = bootloaderVersionInfo.getVersion();
            if (var10003 != null) {
               break label23;
            }
         }

         var10003 = identificationData.getBootloaderVersion();
      }

      var10000 = new SoftwareUpdateVersions(
         var10002, var10003, bootloaderVersionInfo != null ? bootloaderVersionInfo.getLocalizedReleaseNotes() : null
      );
      SoftwareUpdateVersions bootloaderVersion = var10000;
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
      int $i$f$firstOrNull = 0;
      Iterator var5 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var5.hasNext()) {
            Object element$iv = var5.next();
            IbdVersionInfoBes3 it = (IbdVersionInfoBes3)element$iv;
            int $i$a$$firstOrNull$SoftwareUpdateResultSourceBes3$getVersionEntryForProductCode$1 = 0;
            if (!Intrinsics.areEqual(it.getProductCodePattern(), productCode)) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      return (IbdVersionInfoBes3)var10000;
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
