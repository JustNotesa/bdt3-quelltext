package com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.ComponentSoftwareUpdateDetails;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.SoftwareUpdateResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.SoftwareUpdateDetails;
import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.BikeCategory;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.BikeInformation;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.Client;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetails;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetailsSoftwareUpdate;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookApplicationUpdateDetails;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookApplicationUpdateDetailsVersion;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookAssistModeUpdateDetails;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookSoftwareUpdateDetails;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookSwUpdateBike;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookSwUpdateBikeUpdatedApplications;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookSwUpdateBikeUpdatedComponents;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookSwUpdateReleaseSet;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordResponseItem;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.Client.Type;
import com.bosch.ebike.diagnostic.data.softwareupdate.ApplicationUpdateDetails;
import com.bosch.ebike.diagnostic.data.softwareupdate.AssistModeUpdateDetails;
import com.bosch.ebike.diagnostic.data.softwareupdate.SoftwareUpdateBikeInfo;
import com.bosch.ebike.diagnostic.data.softwareupdate.SoftwareUpdateGeneralInfo;
import com.bosch.ebike.diagnostic.data.softwareupdate.SoftwareUpdateSource;
import com.bosch.ebike.diagnostic.data.softwareupdate.SoftwareUpdateVersions;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.Given;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.NotAvailable;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00aa\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001CB\u0005\u00a2\u0006\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ>\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000eH\u0002J\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020#H\u0014J\u0012\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'J\u0012\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0010H\u0002J\u0010\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.J\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\u0010\u0010/\u001a\u0002002\u0006\u0010\u0019\u001a\u000203H\u0002J\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u001dH\u0002J\u0012\u00107\u001a\u0004\u0018\u00010'2\b\u00108\u001a\u0004\u0018\u00010%J\u0012\u00109\u001a\u0004\u0018\u00010\u00172\b\u0010:\u001a\u0004\u0018\u00010\u0010J\u000e\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020 J.\u0010>\u001a\u00020?2\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016J\u0014\u0010@\u001a\u0004\u0018\u00010\u00102\b\u0010*\u001a\u0004\u0018\u00010)H\u0002J\u000e\u0010A\u001a\u0002032\u0006\u0010B\u001a\u000200\u00a8\u0006D",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/SoftwareUpdateDetailsConverter;",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/DetailsConverter;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$SoftwareUpdateDetails;",
         "()V",
         "applicationVersionToSemver",
         "Lcom/vdurmont/semver4j/Semver;",
         "assistModeVersion",
         "",
         "(Ljava/lang/Integer;)Lcom/vdurmont/semver4j/Semver;",
         "buildObcApplications",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateBikeUpdatedApplications;",
         "updateResult",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/SoftwareUpdateResult;",
         "buildSoftwareUpdate",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsSoftwareUpdate;",
         "bdpVersion",
         "",
         "brandName",
         "oemBikeId",
         "info",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateGeneralInfo;",
         "entryDetails",
         "bikeCategorySB",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/BikeCategory;",
         "semverToApplicationVersion",
         "version",
         "(Lcom/vdurmont/semver4j/Semver;)Ljava/lang/Integer;",
         "toBdpAssistModes",
         "",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/AssistModeUpdateDetails;",
         "softwareUpdate",
         "toBdpComponentUpdate",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/ComponentSoftwareUpdateDetails;",
         "toBdpDetailsFromVersionOne",
         "item",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordResponseItem;",
         "toBdpDuApplication",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/ApplicationUpdateDetails;",
         "app",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetails;",
         "toBdpProductName",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "productName",
         "toBdpSource",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateSource;",
         "clientType",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/Client$Type;",
         "toBdpVersion",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;",
         "obcVersion",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookApplicationUpdateDetailsVersion;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSoftwareUpdateDetails;",
         "toObcAppAssistMode",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookAssistModeUpdateDetails;",
         "assistModeUpdateDetails",
         "toObcApplication",
         "appDetails",
         "toObcBikeCategory",
         "bikeCategoryStr",
         "toObcComponent",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateBikeUpdatedComponents;",
         "details",
         "toObcDetails",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;",
         "toObcProductName",
         "toObcVersion",
         "bdpVersions",
         "Companion",
         "bdp-communication-adapter"
   }
)
@ExperimentalUnsignedTypes
public final class SoftwareUpdateDetailsConverter extends DetailsConverter<SoftwareUpdateDetails> {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] clientTypeMapping = new int[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.Client.Type.values().length];
         clientTypeMapping[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.Client.Type.bdp.ordinal()] = 1;
         clientTypeMapping[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.Client.Type.flowMinusAndroid.ordinal()] = 2;
         clientTypeMapping[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.Client.Type.flowMinusIos.ordinal()] = 3;
         $EnumSwitchMapping$0 = clientTypeMapping;
      }
   }

   @NotNull
   public static final SoftwareUpdateDetailsConverter.Companion Companion = new SoftwareUpdateDetailsConverter.Companion(null);
   private static final Logger LOGGER = LoggerFactory.getLogger(SoftwareUpdateDetailsConverter.class);

   @NotNull
   public EntryDetails toObcDetails(
      @NotNull SoftwareUpdateDetails entryDetails, @Nullable String bdpVersion, @Nullable String brandName, @Nullable String oemBikeId
   ) {
      Intrinsics.checkNotNullParameter(entryDetails, "entryDetails");
      SoftwareUpdateGeneralInfo info = entryDetails.getSoftwareUpdateResult().getSoftwareUpdateGeneralInfo();
      SoftwareUpdateBikeInfo bikeInfo = info.getBikeInfo();
      BikeCategory bikeCategorySB = this.toObcBikeCategory(bikeInfo.getBikeCategory());
      EntryDetailsSoftwareUpdate softwareUpdate = this.buildSoftwareUpdate(bdpVersion, brandName, oemBikeId, info, entryDetails, bikeCategorySB);
      return new EntryDetails(2, bdpVersion, new BikeInformation(oemBikeId, brandName), null, null, softwareUpdate, null, null, null, 472, null);
   }

   @NotNull
   public final EntryDetailsSoftwareUpdate buildSoftwareUpdate(
      @Nullable String bdpVersion,
      @Nullable String brandName,
      @Nullable String oemBikeId,
      @NotNull SoftwareUpdateGeneralInfo info,
      @NotNull SoftwareUpdateDetails entryDetails,
      @Nullable BikeCategory bikeCategorySB
   ) {
      Intrinsics.checkNotNullParameter(info, "info");
      Intrinsics.checkNotNullParameter(entryDetails, "entryDetails");
      Client client;
      String clientVersion = bdpVersion;
      if (bdpVersion == null) {
         clientVersion = "";
      }

      client = new Client(Type.bdp, clientVersion);
      UUID uuidValue = info.getBikeInfo().getSystemId();
      ServiceBookSwUpdateBikeUpdatedApplications updatedApplications = this.buildObcApplications(entryDetails.getSoftwareUpdateResult());
      Iterable $this$map$iv = entryDetails.getSoftwareUpdateResult().getComponentUpdateDetails();
      Client clientCopy = client;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         ComponentSoftwareUpdateDetails c = (ComponentSoftwareUpdateDetails)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(this.toObcComponent(c));
      }

      List componentUpdates = (List)destination$iv$iv;
      ServiceBookSwUpdateBike swUpdateBike = new ServiceBookSwUpdateBike(brandName, oemBikeId, uuidValue, bikeCategorySB, updatedApplications, componentUpdates);
      uuidValue = info.getReleaseSetId();
      String releaseSetName = info.getReleaseSetName();
      ServiceBookSwUpdateReleaseSet releaseSet = new ServiceBookSwUpdateReleaseSet(releaseSetName, uuidValue, null);
      Boolean forcedUpdate = info.getForcedUpdate();
      ServiceBookSwUpdateReleaseSet releaseSetArg = releaseSet;
      ServiceBookSwUpdateBike bikeArg = swUpdateBike;
      Client clientArg = clientCopy;
      return new EntryDetailsSoftwareUpdate(clientArg, bikeArg, releaseSetArg, forcedUpdate);
   }

   @NotNull
   public final ServiceBookSwUpdateBikeUpdatedApplications buildObcApplications(@NotNull SoftwareUpdateResult updateResult) {
      Intrinsics.checkNotNullParameter(updateResult, "updateResult");
      ServiceBookApplicationUpdateDetails productApplication = this.toObcApplication(updateResult.getProduct());
      ServiceBookApplicationUpdateDetails gearShiftApplication = this.toObcApplication(updateResult.getGearShift());
      ServiceBookApplicationUpdateDetails speedRegionApplication = this.toObcApplication(updateResult.getSpeedRegion());
      Iterable $this$map$iv = updateResult.getAssistModeUpdateDetails();
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         AssistModeUpdateDetails it = (AssistModeUpdateDetails)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(this.toObcAppAssistMode(it));
      }

      List assistModeApplications = (List)destination$iv$iv;
      return new ServiceBookSwUpdateBikeUpdatedApplications(assistModeApplications, productApplication, gearShiftApplication, speedRegionApplication);
   }

   @Nullable
   public final ServiceBookApplicationUpdateDetails toObcApplication(@Nullable ApplicationUpdateDetails appDetails) {
      ServiceBookApplicationUpdateDetails applicationDetails;
      if (appDetails == null) {
         applicationDetails = null;
      } else {
         String appId = appDetails.getAppId();
         String longName = appDetails.getLongName();
         ServiceBookApplicationUpdateDetailsVersion version = new ServiceBookApplicationUpdateDetailsVersion(
            this.semverToApplicationVersion(appDetails.getVersions().getBefore()),
            this.semverToApplicationVersion(appDetails.getVersions().getAfter()),
            appDetails.getVersions().getLocalizedReleaseNotes()
         );
         applicationDetails = new ServiceBookApplicationUpdateDetails(version, appId, longName);
      }

      return applicationDetails;
   }

   private final ServiceBookAssistModeUpdateDetails toObcAppAssistMode(AssistModeUpdateDetails assistModeUpdateDetails) {
      String appId = assistModeUpdateDetails.getAppId();
      String longName = assistModeUpdateDetails.getLongName();
      Boolean active = assistModeUpdateDetails.isActive();
      ServiceBookApplicationUpdateDetailsVersion version = new ServiceBookApplicationUpdateDetailsVersion(
         this.semverToApplicationVersion(assistModeUpdateDetails.getVersions().getBefore()),
         this.semverToApplicationVersion(assistModeUpdateDetails.getVersions().getAfter()),
         assistModeUpdateDetails.getVersions().getLocalizedReleaseNotes()
      );
      return new ServiceBookAssistModeUpdateDetails(version, appId, longName, active);
   }

   @Nullable
   public final BikeCategory toObcBikeCategory(@Nullable String bikeCategoryStr) {
      Object[] $this$firstOrNull$iv = BikeCategory.values();
      int index = 0;
      int size = $this$firstOrNull$iv.length;

      Object matchingCategory;
      while (true) {
         if (index >= size) {
            matchingCategory = null;
            break;
         }

         Object element$iv = $this$firstOrNull$iv[index];
         BikeCategory it = (BikeCategory)element$iv;
         if (Intrinsics.areEqual(it.getValue(), bikeCategoryStr)) {
            matchingCategory = element$iv;
            break;
         }

         index++;
      }

      return (BikeCategory)matchingCategory;
   }

   @NotNull
   public final ServiceBookSwUpdateBikeUpdatedComponents toObcComponent(@NotNull ComponentSoftwareUpdateDetails details) {
      Intrinsics.checkNotNullParameter(details, "details");
      String productCode = details.getProductCode();
      String serialNumber = details.getSerialNumber();
      ServiceBookSoftwareUpdateDetails firmwareVersions = this.toObcVersion(details.getFirmwareVersions());
      Semver semverValue = details.getHardwareVersion();
      String hardwareVersion = semverValue != null ? semverValue.toString() : null;
      semverValue = details.getHardwareSoftwareVersion();
      String hardwareSoftwareVersion = semverValue != null ? semverValue.toString() : null;
      ServiceBookSoftwareUpdateDetails bootloaderVersions = this.toObcVersion(details.getBootloaderVersions());
      String partNumber = details.getPartNumber();
      String localizedReleaseNotes = details.getFirmwareVersions().getLocalizedReleaseNotes();
      String productName = this.toObcProductName(details.getProductName());
      return new ServiceBookSwUpdateBikeUpdatedComponents(productCode, serialNumber, bootloaderVersions, firmwareVersions, productName, partNumber, hardwareVersion, hardwareSoftwareVersion, localizedReleaseNotes);
   }

   private final String toObcProductName(ProductName productName) {
      return productName instanceof Given ? ((Given)productName).getName() : (String)null;
   }

   @NotNull
   public final ServiceBookSoftwareUpdateDetails toObcVersion(@NotNull SoftwareUpdateVersions bdpVersions) {
      Intrinsics.checkNotNullParameter(bdpVersions, "bdpVersions");
      Semver beforeVersion = bdpVersions.getBefore();
      String oldVersion = beforeVersion != null ? beforeVersion.getValue() : null;
      Semver afterVersion = bdpVersions.getAfter();
      return new ServiceBookSoftwareUpdateDetails(oldVersion, afterVersion != null ? afterVersion.getValue() : null, bdpVersions.getLocalizedReleaseNotes());
   }

   @NotNull
   public final Semver applicationVersionToSemver(@Nullable Integer assistModeVersion) {
      return SemverUtils.parse(assistModeVersion);
   }

   @Nullable
   public final Integer semverToApplicationVersion(@Nullable Semver version) {
      return version != null ? version.getMajor() : null;
   }

   @NotNull
   protected SoftwareUpdateDetails toBdpDetailsFromVersionOne(@NotNull ServiceRecordResponseItem item) {
      EntryDetailsSoftwareUpdate softwareUpdate;
      UUID systemId;
      Long odometer;
      String brandName;
      String oemBikeId;
      String bikeCategoryValue;
      label83: {
         Intrinsics.checkNotNullParameter(item, "item");
         softwareUpdate = item.getAttributes().getDetails().getSoftwareUpdate();
         systemId = item.getAttributes().getBikeId();
         odometer = item.getAttributes().getOdometerValue();
         BikeInformation bikeInfo = item.getAttributes().getDetails().getBike();
         brandName = bikeInfo != null ? bikeInfo.getBrandId() : null;
         BikeInformation oemBikeInfo = item.getAttributes().getDetails().getBike();
         oemBikeId = oemBikeInfo != null ? oemBikeInfo.getOemBikeId() : null;
         if (softwareUpdate != null) {
            ServiceBookSwUpdateBike swUpdateBike = softwareUpdate.getBike();
            if (swUpdateBike != null) {
               BikeCategory bikeCategory = swUpdateBike.getBikeCategory();
               if (bikeCategory != null) {
                  bikeCategoryValue = bikeCategory.getValue();
                  break label83;
               }
            }
         }

         bikeCategoryValue = null;
      }

      String bikeCategorySB;
      boolean forcedUpdateValue;
      label77: {
         bikeCategorySB = bikeCategoryValue;
         if (softwareUpdate != null) {
            Boolean forcedUpdateFlag = softwareUpdate.isForcedUpdate();
            if (forcedUpdateFlag != null) {
               forcedUpdateValue = forcedUpdateFlag;
               break label77;
            }
         }

         forcedUpdateValue = false;
      }

      boolean forcedUpdate;
      List componentUpdates;
      List assistModeUpdates;
      Type clientType;
      label72: {
         forcedUpdate = forcedUpdateValue;
         componentUpdates = this.toBdpComponentUpdate(softwareUpdate);
         assistModeUpdates = this.toBdpAssistModes(softwareUpdate);
         if (softwareUpdate != null) {
            Client client = softwareUpdate.getClient();
            if (client != null) {
               clientType = client.getType();
               break label72;
            }
         }

         clientType = null;
      }

      SoftwareUpdateSource updateSource;
      ServiceBookSwUpdateBikeUpdatedApplications updatedApplicationsValue;
      label67: {
         updateSource = this.toBdpSource(clientType);
         if (softwareUpdate != null) {
            ServiceBookSwUpdateBike swUpdateBike = softwareUpdate.getBike();
            if (swUpdateBike != null) {
               updatedApplicationsValue = swUpdateBike.getUpdatedApplications();
               break label67;
            }
         }

         updatedApplicationsValue = null;
      }

      ServiceBookSwUpdateBikeUpdatedApplications updatedApplications;
      UUID releaseSetId;
      SoftwareUpdateGeneralInfo generalInfoRaw;
      label62: {
         updatedApplications = updatedApplicationsValue;


         if (softwareUpdate != null) {
            ServiceBookSwUpdateReleaseSet releaseSet = softwareUpdate.getReleaseSet();
            if (releaseSet != null) {
               releaseSetId = releaseSet.getId();
               break label62;
            }
         }

         releaseSetId = null;
      }

      String releaseSetName;
      label57: {
         if (softwareUpdate != null) {
            ServiceBookSwUpdateReleaseSet releaseSetForName = softwareUpdate.getReleaseSet();
            if (releaseSetForName != null) {
               releaseSetName = releaseSetForName.getName();
               break label57;
            }
         }

         releaseSetName = null;
      }

      generalInfoRaw = new SoftwareUpdateGeneralInfo(
         releaseSetId, releaseSetName, updateSource, new SoftwareUpdateBikeInfo(systemId, oemBikeId, brandName, bikeCategorySB, odometer), forcedUpdate
      );
      SoftwareUpdateGeneralInfo generalInfo = generalInfoRaw;
      ApplicationUpdateDetails gearApplication = this.toBdpDuApplication(updatedApplications != null ? updatedApplications.getGear() : null);
      ApplicationUpdateDetails speedApplication = this.toBdpDuApplication(updatedApplications != null ? updatedApplications.getSpeed() : null);
      ApplicationUpdateDetails productApplication = this.toBdpDuApplication(updatedApplications != null ? updatedApplications.getProduct() : null);
      SoftwareUpdateDetails softwareUpdateDetails = new SoftwareUpdateDetails(new SoftwareUpdateResult(generalInfo, assistModeUpdates, componentUpdates, gearApplication, productApplication, speedApplication));
      return softwareUpdateDetails;
   }

   private final SoftwareUpdateVersions toBdpVersion(ServiceBookSoftwareUpdateDetails version) {
      return new SoftwareUpdateVersions(
         SemverUtils.tryParseVersion(version.getOld()), SemverUtils.tryParseVersion(version.getNew()), version.getLocalizedReleaseNotes()
      );
   }

   @Nullable
   public final ApplicationUpdateDetails toBdpDuApplication(@Nullable ServiceBookApplicationUpdateDetails app) {
      return app == null ? null : new ApplicationUpdateDetails(app.getLongName(), app.getId(), this.toBdpVersion(app.getVersion()));
   }

   @NotNull
   public final SoftwareUpdateSource toBdpSource(@Nullable Type clientType) {
      return switch (clientType == null ? -1 : SoftwareUpdateDetailsConverter.WhenMappings.$EnumSwitchMapping$0[clientType.ordinal()]) {
         case -1 -> {
            LOGGER.warn("ClientType as update source shouldn't be null, either BDP or Flow App. Falling back to BDP.");
            yield SoftwareUpdateSource.BDP;
         }
         default -> throw new NoWhenBranchMatchedException();
         case 1 -> SoftwareUpdateSource.BDP;
         case 2 -> SoftwareUpdateSource.FLOW_ANDROID;
         case 3 -> SoftwareUpdateSource.FLOW_IOS;
      };
   }

   private final List<ComponentSoftwareUpdateDetails> toBdpComponentUpdate(EntryDetailsSoftwareUpdate softwareUpdate) {
      if (softwareUpdate != null) {
         ServiceBookSwUpdateBike swUpdateBike = softwareUpdate.getBike();
         if (swUpdateBike != null) {
            List updatedComponents = swUpdateBike.getUpdatedComponents();
            if (updatedComponents != null) {
               Iterable $this$map$iv = updatedComponents;
               Iterable $this$mapTo$iv$iv = $this$map$iv;
               var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

               for (Object item$iv$iv : $this$mapTo$iv$iv) {
                  ServiceBookSwUpdateBikeUpdatedComponents it = (ServiceBookSwUpdateBikeUpdatedComponents)item$iv$iv;
                  Collection destination = destination$iv$iv;
                  String serialNumber = it.getSerialNumber();
                  String partNumber = it.getPartNumber();
                  ProductName productName = this.toBdpProductName(it.getProductName());
                  String productCode = it.getProductCode();
                  SoftwareUpdateVersions softwareVersions = this.toBdpVersion(it.getSoftwareVersion());
                  Semver hardwareVersion = SemverUtils.tryParseVersion(it.getHardwareVersion());
                  Semver hardwareSoftwareVersion = SemverUtils.tryParseVersion(it.getHardwareSoftwareVersion());
                  SoftwareUpdateVersions bootloaderVersions = this.toBdpVersion(it.getBootloaderVersion());
                  destination.add(new ComponentSoftwareUpdateDetails(serialNumber, partNumber, productName, productCode, softwareVersions, bootloaderVersions, hardwareVersion, hardwareSoftwareVersion));
               }

               return (List<ComponentSoftwareUpdateDetails>)destination$iv$iv;
            }
         }
      }

      return CollectionsKt.emptyList();
   }

   private final ProductName toBdpProductName(String productName) {
      return productName == null ? NotAvailable.INSTANCE : new Given(productName);
   }

   private final List<AssistModeUpdateDetails> toBdpAssistModes(EntryDetailsSoftwareUpdate softwareUpdate) {
      if (softwareUpdate != null) {
         ServiceBookSwUpdateBike swUpdateBike = softwareUpdate.getBike();
         if (swUpdateBike != null) {
            ServiceBookSwUpdateBikeUpdatedApplications updatedApplications = swUpdateBike.getUpdatedApplications();
            if (updatedApplications != null) {
               List assistModes = updatedApplications.getAssistModes();
               if (assistModes != null) {
                  Iterable $this$map$iv = assistModes;
                  Iterable $this$mapTo$iv$iv = $this$map$iv;
                  var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

                  for (Object item$iv$iv : $this$mapTo$iv$iv) {
                     ServiceBookAssistModeUpdateDetails it = (ServiceBookAssistModeUpdateDetails)item$iv$iv;
                     Collection destination = destination$iv$iv;
                     destination.add(new AssistModeUpdateDetails(it.getLongName(), it.getId(), this.toBdpVersion(it.getVersion()), it.isActive()));
                  }

                  return (List<AssistModeUpdateDetails>)destination$iv$iv;
               }
            }
         }
      }

      return CollectionsKt.emptyList();
   }

   private final SoftwareUpdateVersions toBdpVersion(ServiceBookApplicationUpdateDetailsVersion obcVersion) {
      return new SoftwareUpdateVersions(
         this.applicationVersionToSemver(obcVersion.getOld()), this.applicationVersionToSemver(obcVersion.getNew()), obcVersion.getLocalizedReleaseNotes()
      );
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/SoftwareUpdateDetailsConverter$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-communication-adapter"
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
