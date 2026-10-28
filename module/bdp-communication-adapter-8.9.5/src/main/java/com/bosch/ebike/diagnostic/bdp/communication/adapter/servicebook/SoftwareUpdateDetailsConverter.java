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
         int[] var0 = new int[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.Client.Type.values().length];
         var0[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.Client.Type.bdp.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.Client.Type.flowMinusAndroid.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.Client.Type.flowMinusIos.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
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
      Client var10000;
      String var10003 = bdpVersion;
      if (bdpVersion == null) {
         var10003 = "";
      }

      var10000 = new Client(Type.bdp, var10003);
      UUID var7 = info.getBikeInfo().getSystemId();
      ServiceBookSwUpdateBikeUpdatedApplications var8 = this.buildObcApplications(entryDetails.getSoftwareUpdateResult());
      Iterable $this$map$iv = entryDetails.getSoftwareUpdateResult().getComponentUpdateDetails();
      Client var19 = var10000;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         ComponentSoftwareUpdateDetails c = (ComponentSoftwareUpdateDetails)item$iv$iv;
         Collection var20 = destination$iv$iv;
         int $i$a$$map$SoftwareUpdateDetailsConverter$buildSoftwareUpdate$1 = 0;
         var20.add(this.toObcComponent(c));
      }

      List var9 = (List)destination$iv$iv;
      ServiceBookSwUpdateBike var10001 = new ServiceBookSwUpdateBike(brandName, oemBikeId, var7, bikeCategorySB, var8, var9);
      var7 = info.getReleaseSetId();
      String var26 = info.getReleaseSetName();
      ServiceBookSwUpdateReleaseSet var10002 = new ServiceBookSwUpdateReleaseSet(var26, var7, null);
      Boolean var21 = info.getForcedUpdate();
      ServiceBookSwUpdateReleaseSet var22 = var10002;
      ServiceBookSwUpdateBike var23 = var10001;
      Client var24 = var19;
      return new EntryDetailsSoftwareUpdate(var24, var23, var22, var21);
   }

   @NotNull
   public final ServiceBookSwUpdateBikeUpdatedApplications buildObcApplications(@NotNull SoftwareUpdateResult updateResult) {
      Intrinsics.checkNotNullParameter(updateResult, "updateResult");
      ServiceBookApplicationUpdateDetails var2 = this.toObcApplication(updateResult.getProduct());
      ServiceBookApplicationUpdateDetails var3 = this.toObcApplication(updateResult.getGearShift());
      ServiceBookApplicationUpdateDetails var4 = this.toObcApplication(updateResult.getSpeedRegion());
      Iterable $this$map$iv = updateResult.getAssistModeUpdateDetails();
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         AssistModeUpdateDetails it = (AssistModeUpdateDetails)item$iv$iv;
         Collection var15 = destination$iv$iv;
         int $i$a$$map$SoftwareUpdateDetailsConverter$buildObcApplications$1 = 0;
         var15.add(this.toObcAppAssistMode(it));
      }

      List var5 = (List)destination$iv$iv;
      return new ServiceBookSwUpdateBikeUpdatedApplications(var5, var2, var3, var4);
   }

   @Nullable
   public final ServiceBookApplicationUpdateDetails toObcApplication(@Nullable ApplicationUpdateDetails appDetails) {
      ServiceBookApplicationUpdateDetails var10000;
      if (appDetails == null) {
         var10000 = null;
      } else {
         String var2 = appDetails.getAppId();
         String var3 = appDetails.getLongName();
         ServiceBookApplicationUpdateDetailsVersion var4 = new ServiceBookApplicationUpdateDetailsVersion(
            this.semverToApplicationVersion(appDetails.getVersions().getBefore()),
            this.semverToApplicationVersion(appDetails.getVersions().getAfter()),
            appDetails.getVersions().getLocalizedReleaseNotes()
         );
         var10000 = new ServiceBookApplicationUpdateDetails(var4, var2, var3);
      }

      return var10000;
   }

   private final ServiceBookAssistModeUpdateDetails toObcAppAssistMode(AssistModeUpdateDetails assistModeUpdateDetails) {
      String var2 = assistModeUpdateDetails.getAppId();
      String var3 = assistModeUpdateDetails.getLongName();
      Boolean var4 = assistModeUpdateDetails.isActive();
      ServiceBookApplicationUpdateDetailsVersion var5 = new ServiceBookApplicationUpdateDetailsVersion(
         this.semverToApplicationVersion(assistModeUpdateDetails.getVersions().getBefore()),
         this.semverToApplicationVersion(assistModeUpdateDetails.getVersions().getAfter()),
         assistModeUpdateDetails.getVersions().getLocalizedReleaseNotes()
      );
      return new ServiceBookAssistModeUpdateDetails(var5, var2, var3, var4);
   }

   @Nullable
   public final BikeCategory toObcBikeCategory(@Nullable String bikeCategoryStr) {
      Object[] $this$firstOrNull$iv = BikeCategory.values();
      int $i$f$firstOrNull = 0;
      int var4 = 0;
      int var5 = $this$firstOrNull$iv.length;

      Object var10000;
      while (true) {
         if (var4 >= var5) {
            var10000 = null;
            break;
         }

         Object element$iv = $this$firstOrNull$iv[var4];
         BikeCategory it = (BikeCategory)element$iv;
         int $i$a$$firstOrNull$SoftwareUpdateDetailsConverter$toObcBikeCategory$1 = 0;
         if (Intrinsics.areEqual(it.getValue(), bikeCategoryStr)) {
            var10000 = element$iv;
            break;
         }

         var4++;
      }

      return (BikeCategory)var10000;
   }

   @NotNull
   public final ServiceBookSwUpdateBikeUpdatedComponents toObcComponent(@NotNull ComponentSoftwareUpdateDetails details) {
      Intrinsics.checkNotNullParameter(details, "details");
      String var2 = details.getProductCode();
      String var3 = details.getSerialNumber();
      ServiceBookSoftwareUpdateDetails var4 = this.toObcVersion(details.getFirmwareVersions());
      Semver var10000 = details.getHardwareVersion();
      String var5 = var10000 != null ? var10000.toString() : null;
      var10000 = details.getHardwareSoftwareVersion();
      String var6 = var10000 != null ? var10000.toString() : null;
      ServiceBookSoftwareUpdateDetails var7 = this.toObcVersion(details.getBootloaderVersions());
      String var8 = details.getPartNumber();
      String var9 = details.getFirmwareVersions().getLocalizedReleaseNotes();
      String var10 = this.toObcProductName(details.getProductName());
      return new ServiceBookSwUpdateBikeUpdatedComponents(var2, var3, var7, var4, var10, var8, var5, var6, var9);
   }

   private final String toObcProductName(ProductName productName) {
      return productName instanceof Given ? ((Given)productName).getName() : (String)null;
   }

   @NotNull
   public final ServiceBookSoftwareUpdateDetails toObcVersion(@NotNull SoftwareUpdateVersions bdpVersions) {
      Intrinsics.checkNotNullParameter(bdpVersions, "bdpVersions");
      Semver var10002 = bdpVersions.getBefore();
      String var2 = var10002 != null ? var10002.getValue() : null;
      Semver var10003 = bdpVersions.getAfter();
      return new ServiceBookSoftwareUpdateDetails(var2, var10003 != null ? var10003.getValue() : null, bdpVersions.getLocalizedReleaseNotes());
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
      String var20;
      label83: {
         Intrinsics.checkNotNullParameter(item, "item");
         softwareUpdate = item.getAttributes().getDetails().getSoftwareUpdate();
         systemId = item.getAttributes().getBikeId();
         odometer = item.getAttributes().getOdometerValue();
         BikeInformation var10000 = item.getAttributes().getDetails().getBike();
         brandName = var10000 != null ? var10000.getBrandId() : null;
         BikeInformation var17 = item.getAttributes().getDetails().getBike();
         oemBikeId = var17 != null ? var17.getOemBikeId() : null;
         if (softwareUpdate != null) {
            ServiceBookSwUpdateBike var18 = softwareUpdate.getBike();
            if (var18 != null) {
               BikeCategory var19 = var18.getBikeCategory();
               if (var19 != null) {
                  var20 = var19.getValue();
                  break label83;
               }
            }
         }

         var20 = null;
      }

      String bikeCategorySB;
      boolean var22;
      label77: {
         bikeCategorySB = var20;
         if (softwareUpdate != null) {
            Boolean var21 = softwareUpdate.isForcedUpdate();
            if (var21 != null) {
               var22 = var21;
               break label77;
            }
         }

         var22 = false;
      }

      boolean forcedUpdate;
      List componentUpdates;
      List assistModeUpdates;
      Type var26;
      label72: {
         forcedUpdate = var22;
         componentUpdates = this.toBdpComponentUpdate(softwareUpdate);
         assistModeUpdates = this.toBdpAssistModes(softwareUpdate);
         if (softwareUpdate != null) {
            Client var10001 = softwareUpdate.getClient();
            if (var10001 != null) {
               var26 = var10001.getType();
               break label72;
            }
         }

         var26 = null;
      }

      SoftwareUpdateSource updateSource;
      ServiceBookSwUpdateBikeUpdatedApplications var24;
      label67: {
         updateSource = this.toBdpSource(var26);
         if (softwareUpdate != null) {
            ServiceBookSwUpdateBike var23 = softwareUpdate.getBike();
            if (var23 != null) {
               var24 = var23.getUpdatedApplications();
               break label67;
            }
         }

         var24 = null;
      }

      ServiceBookSwUpdateBikeUpdatedApplications updatedApplications;
      UUID var27;
      SoftwareUpdateGeneralInfo var10002;
      label62: {
         updatedApplications = var24;


         if (softwareUpdate != null) {
            ServiceBookSwUpdateReleaseSet var10004 = softwareUpdate.getReleaseSet();
            if (var10004 != null) {
               var27 = var10004.getId();
               break label62;
            }
         }

         var27 = null;
      }

      String var28;
      label57: {
         if (softwareUpdate != null) {
            ServiceBookSwUpdateReleaseSet var10005 = softwareUpdate.getReleaseSet();
            if (var10005 != null) {
               var28 = var10005.getName();
               break label57;
            }
         }

         var28 = null;
      }

      var10002 = new SoftwareUpdateGeneralInfo(
         var27, var28, updateSource, new SoftwareUpdateBikeInfo(systemId, oemBikeId, brandName, bikeCategorySB, odometer), forcedUpdate
      );
      SoftwareUpdateGeneralInfo var13 = var10002;
      ApplicationUpdateDetails var14 = this.toBdpDuApplication(updatedApplications != null ? updatedApplications.getGear() : null);
      ApplicationUpdateDetails var15 = this.toBdpDuApplication(updatedApplications != null ? updatedApplications.getSpeed() : null);
      ApplicationUpdateDetails var16 = this.toBdpDuApplication(updatedApplications != null ? updatedApplications.getProduct() : null);
      SoftwareUpdateDetails var25 = new SoftwareUpdateDetails(new SoftwareUpdateResult(var13, assistModeUpdates, componentUpdates, var14, var16, var15));
      return var25;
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
         ServiceBookSwUpdateBike var10000 = softwareUpdate.getBike();
         if (var10000 != null) {
            List var20 = var10000.getUpdatedComponents();
            if (var20 != null) {
               Iterable $this$map$iv = var20;
               int $i$f$map = 0;
               Iterable $this$mapTo$iv$iv = $this$map$iv;
               var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
               int $i$f$mapTo = 0;

               for (Object item$iv$iv : $this$mapTo$iv$iv) {
                  ServiceBookSwUpdateBikeUpdatedComponents it = (ServiceBookSwUpdateBikeUpdatedComponents)item$iv$iv;
                  Collection var19 = destination$iv$iv;
                  int $i$a$$map$SoftwareUpdateDetailsConverter$toBdpComponentUpdate$1 = 0;
                  String var11 = it.getSerialNumber();
                  String var12 = it.getPartNumber();
                  ProductName var13 = this.toBdpProductName(it.getProductName());
                  String var14 = it.getProductCode();
                  SoftwareUpdateVersions var15 = this.toBdpVersion(it.getSoftwareVersion());
                  Semver var16 = SemverUtils.tryParseVersion(it.getHardwareVersion());
                  Semver var17 = SemverUtils.tryParseVersion(it.getHardwareSoftwareVersion());
                  SoftwareUpdateVersions var18 = this.toBdpVersion(it.getBootloaderVersion());
                  var19.add(new ComponentSoftwareUpdateDetails(var11, var12, var13, var14, var15, var18, var16, var17));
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
         ServiceBookSwUpdateBike var10000 = softwareUpdate.getBike();
         if (var10000 != null) {
            ServiceBookSwUpdateBikeUpdatedApplications var12 = var10000.getUpdatedApplications();
            if (var12 != null) {
               List var13 = var12.getAssistModes();
               if (var13 != null) {
                  Iterable $this$map$iv = var13;
                  int $i$f$map = 0;
                  Iterable $this$mapTo$iv$iv = $this$map$iv;
                  var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                  int $i$f$mapTo = 0;

                  for (Object item$iv$iv : $this$mapTo$iv$iv) {
                     ServiceBookAssistModeUpdateDetails it = (ServiceBookAssistModeUpdateDetails)item$iv$iv;
                     Collection var11 = destination$iv$iv;
                     int $i$a$$map$SoftwareUpdateDetailsConverter$toBdpAssistModes$1 = 0;
                     var11.add(new AssistModeUpdateDetails(it.getLongName(), it.getId(), this.toBdpVersion(it.getVersion()), it.isActive()));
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
