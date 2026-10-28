package com.bosch.ebike.diagnostic.feature.releaseset;

import kotlin.jvm.internal.PropertyReference1Impl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.BduApplications;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.BikeInformation;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BduApplication;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BaseBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010&\n\u0000\n\u0002\u0010#\n\u0002\b\u0006\u0018\u0000 ;2\u00020\u0001:\u0001;B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u00a2\u0006\u0002\u0010\rJ\"\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001e2\b\u0010\"\u001a\u0004\u0018\u00010#J.\u0010$\u001a \u0012\u0004\u0012\u00020\u001f\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\n0\u001e2\u0006\u0010%\u001a\u00020&H\u0017J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020#0(H\u0016J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060(2\u0006\u0010*\u001a\u00020+2\u0006\u0010%\u001a\u00020&H\u0002J\u0014\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00000\u001eH\u0016J\u0014\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00000\u001eH\u0016JL\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020/0\u001e2\u0006\u00100\u001a\u00020\u00062\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u0006022\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020+042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000606H\u0002J\u001c\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020&0\u001e2\u0006\u00100\u001a\u00020\u0006H\u0002J$\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020&0\u001e2\u0006\u00109\u001a\u00020+2\u0006\u00100\u001a\u00020\u0006H\u0002J \u0010:\u001a\u00020&2\u0006\u00100\u001a\u00020\u00062\u0006\u0010%\u001a\u00020&2\u0006\u0010*\u001a\u00020+H\u0002R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\u0016X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006<",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
         "releaseSet",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
         "artifacts",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfoBes3;",
         "bikeInformation",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BikeInformation;",
         "productNames",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;Ljava/util/List;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BikeInformation;Ljava/util/Map;)V",
         "getArtifacts",
         "()Ljava/util/List;",
         "getBikeInformation",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BikeInformation;",
         "consideredComponents",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "getConsideredComponents",
         "generation",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGenerationStatic;",
         "getGeneration",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/BikeGenerationStatic;",
         "getProductNames",
         "()Ljava/util/Map;",
         "getReleaseSet",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
         "getBduApplicationById",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Ljava/util/Optional;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BduApplication;",
         "applicationConfigId",
         "",
         "getComponentClassification",
         "withSamegradeOrInBootloader",
         "",
         "getPkiStrings",
         "",
         "getVersionInfosForComponent",
         "componentIdentificationData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "getWithoutSamegradesExceptComponentInBootloaderMode",
         "getWithoutUnknownApplications",
         "handleVersionInfo",
         "",
         "versionInfo",
         "filteredVersionInfos",
         "",
         "entry",
         "",
         "fwBlVersionInfos",
         "",
         "targetVersionGreaterAndBduApplicationPresent",
         "targetVersionGreaterOrComponentInBootloader",
         "identificationData",
         "versionInfoMatches",
         "Companion",
         "bdp-feature"
   }
)
public final class IbdUpdateReleaseSetInfoBes3 implements IbdUpdateReleaseSetInfo {
   @NotNull
   public static final IbdUpdateReleaseSetInfoBes3.Companion Companion = new IbdUpdateReleaseSetInfoBes3.Companion(null);
   @NotNull
   private final IbdUpdateReleaseSetBes3 releaseSet;
   @NotNull
   private final List<IbdVersionInfoBes3> artifacts;
   @NotNull
   private final BikeInformation bikeInformation;
   @NotNull
   private final Map<Component, ProductName> productNames;
   @NotNull
   private final BikeGenerationStatic generation;
   @NotNull
   private static final Logger LOGGER;

   public IbdUpdateReleaseSetInfoBes3(
      @NotNull IbdUpdateReleaseSetBes3 releaseSet,
      @NotNull List<? extends IbdVersionInfoBes3> artifacts,
      @NotNull BikeInformation bikeInformation,
      @NotNull Map<Component, ? extends ProductName> productNames
   ) {
      super();
      Intrinsics.checkNotNullParameter(releaseSet, "releaseSet");
      Intrinsics.checkNotNullParameter(artifacts, "artifacts");
      Intrinsics.checkNotNullParameter(bikeInformation, "bikeInformation");
      Intrinsics.checkNotNullParameter(productNames, "productNames");
      this.releaseSet = releaseSet;
      this.artifacts = (List)artifacts;
      this.bikeInformation = bikeInformation;
      this.productNames = (Map)productNames;
      this.generation = BikeGenerationStatic.BES3;
   }

   @NotNull
   public IbdUpdateReleaseSetBes3 getReleaseSet() {
      return this.releaseSet;
   }

   @NotNull
   @Override
   public List getArtifacts() {
      return this.artifacts;
   }

   @NotNull
   public final BikeInformation getBikeInformation() {
      return this.bikeInformation;
   }

   @NotNull
   public final Map<Component, ProductName> getProductNames() {
      return this.productNames;
   }

   @NotNull
   @Override
   public BikeGenerationStatic getGeneration() {
      return this.generation;
   }

   @NotNull
   @Override
   public List<IbdUpdateComponentId> getConsideredComponents() {
      Iterable $this$map$iv = this.bikeInformation.getIdentificationData().keySet();
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Component it = (Component)item$iv$iv;
         Collection var10 = destination$iv$iv;
         int $i$a$$map$IbdUpdateReleaseSetInfoBes3$consideredComponents$1 = 0;
         var10.add(new IbdUpdateComponentIdBes3(Bes3BaseBikeInformationService.Companion.toBes3Component(it)));
      }

      return (List<IbdUpdateComponentId>)destination$iv$iv;
   }

   @NotNull
   public final Either<ErrorResult, Optional<BduApplication>> getBduApplicationById(@Nullable String applicationConfigId) {
      if (applicationConfigId != null) {
         BduApplications var10000 = this.bikeInformation.getApplications();
         if (var10000 == null) {
            Either var10 = Either.left(new ErrorMessage("Required BduApplications missing"));
            Intrinsics.checkNotNullExpressionValue(var10, "left(\n        ErrorResul\u2026duApplications missing\"))");
            return var10;
         }

         BduApplications applications = var10000;
         if (Intrinsics.areEqual(applications.getProduct().getConfigId(), applicationConfigId)) {
            Either var9 = Either.right(Optional.of(applications.getProduct()));
            Intrinsics.checkNotNullExpressionValue(var9, "right(Optional.of(applications.product))");
            return var9;
         }

         if (Intrinsics.areEqual(applications.getGearshift().getConfigId(), applicationConfigId)) {
            Either var8 = Either.right(Optional.of(applications.getGearshift()));
            Intrinsics.checkNotNullExpressionValue(var8, "right(Optional.of(applications.gearshift))");
            return var8;
         }

         if (Intrinsics.areEqual(applications.getSpeedRegion().getConfigId(), applicationConfigId)) {
            Either var7 = Either.right(Optional.of(applications.getSpeedRegion()));
            Intrinsics.checkNotNullExpressionValue(var7, "right(Optional.of(applications.speedRegion))");
            return var7;
         }

         for (BduApplication assistMode : applications.getAssistModes()) {
            if (Intrinsics.areEqual(assistMode.getConfigId(), applicationConfigId)) {
               Either var5 = Either.right(Optional.of(assistMode));
               Intrinsics.checkNotNullExpressionValue(var5, "right(Optional.of(assistMode))");
               return var5;
            }
         }
      }

      Either var6 = Either.right(Optional.empty());
      Intrinsics.checkNotNullExpressionValue(var6, "right(Optional.empty())");
      return var6;
   }

   @NotNull
   @Override
   public Either<ErrorResult, IbdUpdateReleaseSetInfoBes3> getWithoutUnknownApplications() {
      List filteredVersionInfos = new ArrayList();

      for (IbdVersionInfoBes3 versionInfo : (List<IbdVersionInfoBes3>)this.getArtifacts()) {
         if (Type.APPLICATION == versionInfo.getType()) {
            Either bduApplicationResult = this.getBduApplicationById(versionInfo.getId());
            if (bduApplicationResult.isLeft()) {
               Either var10000 = Either.left(bduApplicationResult.getLeft());
               Intrinsics.checkNotNullExpressionValue(var10000, "left(bduApplicationResult.left)");
               return var10000;
            }

            if (((Optional)bduApplicationResult.getRight()).isEmpty()) {
               LOGGER.trace("Exclude version info of an application not yet on the bike (id: {}, name: {})", versionInfo.getId(), versionInfo.getName());
               continue;
            }
         }

         filteredVersionInfos.add(versionInfo);
      }

      Either var5 = Either.right(new IbdUpdateReleaseSetInfoBes3(this.getReleaseSet(), filteredVersionInfos, this.bikeInformation, this.productNames));
      Intrinsics.checkNotNullExpressionValue(var5, "right(IbdUpdateReleaseSe\u2026formation, productNames))");
      return var5;
   }

   @NotNull
   @Override
   public Either<ErrorResult, IbdUpdateReleaseSetInfoBes3> getWithoutSamegradesExceptComponentInBootloaderMode() {
      List filteredVersionInfos = new ArrayList();

      for (Entry entry : this.bikeInformation.getIdentificationData().entrySet()) {
         Set fwBlVersionInfos = new LinkedHashSet();

         for (IbdVersionInfoBes3 versionInfo : (List<IbdVersionInfoBes3>)this.getArtifacts()) {
            Regex regex = new Regex(Bike.convertProductCodeToRegex(versionInfo.getProductCodePattern()));
            if (regex.matches(((IdentificationData)entry.getValue()).getProductCode())) {
               Either versionInfoResult = this.handleVersionInfo(versionInfo, filteredVersionInfos, entry, fwBlVersionInfos);
               if (versionInfoResult.isLeft()) {
                  Either var10000 = Either.left(versionInfoResult.getLeft());
                  Intrinsics.checkNotNullExpressionValue(var10000, "left(versionInfoResult.left)");
                  return var10000;
               }
            }
         }

         filteredVersionInfos.addAll(fwBlVersionInfos);
      }

      Either var9 = Either.right(new IbdUpdateReleaseSetInfoBes3(this.getReleaseSet(), filteredVersionInfos, this.bikeInformation, this.productNames));
      Intrinsics.checkNotNullExpressionValue(var9, "right(IbdUpdateReleaseSe\u2026formation, productNames))");
      return var9;
   }

   private final Either<ErrorResult, Unit> handleVersionInfo(
      IbdVersionInfoBes3 versionInfo,
      List<IbdVersionInfoBes3> filteredVersionInfos,
      Entry<? extends Component, ? extends IdentificationData> entry,
      Set<IbdVersionInfoBes3> fwBlVersionInfos
   ) {
      if (Type.APPLICATION == versionInfo.getType()) {
         Either bduAppPresentAndTargetVersionBigger = this.targetVersionGreaterAndBduApplicationPresent(versionInfo);
         if (bduAppPresentAndTargetVersionBigger.isLeft()) {
            Either var7 = Either.left(bduAppPresentAndTargetVersionBigger.getLeft());
            Intrinsics.checkNotNullExpressionValue(var7, "left(bduAppPresentAndTargetVersionBigger.left)");
            return var7;
         }

         Object var10000 = bduAppPresentAndTargetVersionBigger.getRight();
         Intrinsics.checkNotNullExpressionValue(var10000, "bduAppPresentAndTargetVersionBigger.right");
         if ((Boolean)var10000) {
            filteredVersionInfos.add(versionInfo);
         }
      } else {
         Object var8 = ((IdentificationData)entry.getValue()).getHardwareSoftwareVersion().getMajor();
         Semver var10001 = versionInfo.getHardwareSoftwareVersion();
         if (Intrinsics.areEqual(var8, var10001 != null ? var10001.getMajor() : null)) {
            Either isInFblOrTargetVersionBigger = this.targetVersionGreaterOrComponentInBootloader((IdentificationData)entry.getValue(), versionInfo);
            if (isInFblOrTargetVersionBigger.isLeft()) {
               Either var11 = Either.left(isInFblOrTargetVersionBigger.getLeft());
               Intrinsics.checkNotNullExpressionValue(var11, "left(isInFblOrTargetVersionBigger.left)");
               return var11;
            }

            var8 = (Boolean)isInFblOrTargetVersionBigger.getRight();
            Intrinsics.checkNotNullExpressionValue(var8, "isInFblOrTargetVersionBigger.right");
            if ((Boolean)var8) {
               fwBlVersionInfos.add(versionInfo);
            }
         }
      }

      Either var10 = Either.right(Unit.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(var10, "right(Unit)");
      return var10;
   }

   private final Either<ErrorResult, Boolean> targetVersionGreaterAndBduApplicationPresent(IbdVersionInfoBes3 versionInfo) {
      if (this.bikeInformation.getApplications() == null) {
         Either var7 = Either.left(new ErrorMessage("Required BduApplications missing"));
         Intrinsics.checkNotNullExpressionValue(var7, "left(ErrorResult.ErrorMe\u2026duApplications missing\"))");
         return var7;
      }

      Either bduApplicationResult = this.getBduApplicationById(versionInfo.getId());
      if (bduApplicationResult.isLeft()) {
         Either var6 = Either.left(bduApplicationResult.getLeft());
         Intrinsics.checkNotNullExpressionValue(var6, "left(bduApplicationResult.left)");
         return var6;
      }

      int var5;
      label17: {
         Optional optionalBduApplication = (Optional)bduApplicationResult.getRight();
         if (!optionalBduApplication.isEmpty()) {
            var5 = ((BduApplication)optionalBduApplication.get()).getConfigVersion();
            Integer var10001 = versionInfo.getVersion().getMinor();
            Intrinsics.checkNotNullExpressionValue(var10001, "versionInfo.version.minor");
            if (var5 >= var10001.intValue()) {
               var5 = 0;
               break label17;
            }
         }

         var5 = 1;
      }

      Either var4 = Either.right(Boolean.valueOf(var5 != 0));
      Intrinsics.checkNotNullExpressionValue(var4, "right(\n      optionalBdu\u2026ersionInfo.version.minor)");
      return var4;
   }

   private final Either<ErrorResult, Boolean> targetVersionGreaterOrComponentInBootloader(IdentificationData identificationData, IbdVersionInfoBes3 versionInfo) {
      Semver var10000;
      if (Type.FIRMWARE == versionInfo.getType()) {
         var10000 = identificationData.getSoftwareVersion();
      } else {
         if (Type.BOOTLOADER != versionInfo.getType()) {
            Either var6 = Either.left(new ErrorMessage("Unexpected IbdVersionInfo type"));
            Intrinsics.checkNotNullExpressionValue(var6, "left(ErrorResult.ErrorMe\u2026ed IbdVersionInfo type\"))");
            return var6;
         }

         var10000 = identificationData.getBootloaderVersion();
      }

      Semver currentVersion = var10000;
      Semver targetVersion = versionInfo.getVersion().withClearedSuffixAndBuild();
      Either var5 = Either.right(targetVersion.isGreaterThan(currentVersion.withClearedSuffixAndBuild()) || identificationData.getInBootloader());
      Intrinsics.checkNotNullExpressionValue(var5, "right(\n      targetVersi\u2026icationData.inBootloader)");
      return var5;
   }

   @ExperimentalUnsignedTypes
   @NotNull
   @Override
   public Either getComponentClassification(boolean withSamegradeOrInBootloader) {
      Map componentVersionInfos = new LinkedHashMap();

      for (Entry entry : this.bikeInformation.getIdentificationData().entrySet()) {
         Set versionInfosForComponent = this.getVersionInfosForComponent((IdentificationData)entry.getValue(), withSamegradeOrInBootloader);
         if (!versionInfosForComponent.isEmpty()) {
            componentVersionInfos.put(
               new IbdUpdateComponentIdBes3(Bes3BaseBikeInformationService.Companion.toBes3Component((Component)entry.getKey())),
               CollectionsKt.toList(versionInfosForComponent)
            );
         }
      }

      Either var10000 = Either.right(componentVersionInfos);
      Intrinsics.checkNotNullExpressionValue(var10000, "right(componentVersionInfos)");
      return var10000;
   }

   private final Set<IbdVersionInfoBes3> getVersionInfosForComponent(IdentificationData componentIdentificationData, boolean withSamegradeOrInBootloader) {
      Set versionInfosForComponent = new LinkedHashSet();

      for (IbdVersionInfoBes3 versionInfo : (List<IbdVersionInfoBes3>)this.getArtifacts()) {
         Regex regex = new Regex(Bike.convertProductCodeToRegex(versionInfo.getProductCodePattern()));
         if (regex.matches(componentIdentificationData.getProductCode())
            && this.versionInfoMatches(versionInfo, withSamegradeOrInBootloader, componentIdentificationData)) {
            versionInfosForComponent.add(versionInfo);
         }
      }

      return versionInfosForComponent;
   }

   private final boolean versionInfoMatches(IbdVersionInfoBes3 versionInfo, boolean withSamegradeOrInBootloader, IdentificationData componentIdentificationData) {
      if (Type.APPLICATION == versionInfo.getType()) {
         if (withSamegradeOrInBootloader) {
            return true;
         }

         Object var10000 = this.targetVersionGreaterAndBduApplicationPresent(versionInfo).getRight();
         Intrinsics.checkNotNullExpressionValue(var10000, "targetVersionGreaterAndB\u2026resent(versionInfo).right");
         if ((Boolean)var10000) {
            return true;
         }
      } else {
         Integer var4 = componentIdentificationData.getHardwareSoftwareVersion().getMajor();
         Semver var10001 = versionInfo.getHardwareSoftwareVersion();
         if (Intrinsics.areEqual(var4, var10001 != null ? var10001.getMajor() : null)) {
            if (withSamegradeOrInBootloader) {
               return true;
            }

            Object var10002 = this.targetVersionGreaterOrComponentInBootloader(componentIdentificationData, versionInfo).getRight();
            Intrinsics.checkNotNullExpressionValue(var10002, "targetVersionGreaterOrCo\u2026nData, versionInfo).right");
            if ((Boolean)var10002) {
               return true;
            }
         }
      }

      return false;
   }

   @NotNull
   @Override
   public Set<String> getPkiStrings() {
      KProperty1 tmp0 = (KProperty1)IbdUpdateReleaseSetInfoBes3.getPkiStrings$1.INSTANCE;
      Object var10000 = this.getArtifacts().stream().map(($a0) -> getPkiStrings$lambda$1(tmp0, (IbdVersionInfoBes3)$a0)).collect(Collectors.toSet());
      Intrinsics.checkNotNullExpressionValue(var10000, "artifacts.stream().map(I\u2026llect(Collectors.toSet())");
      return (Set<String>)var10000;
   }

   private static final String getPkiStrings$lambda$1(KProperty1 $tmp0, IbdVersionInfoBes3 p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (String)$tmp0.invoke(p0);
   }

   static {
      Logger var10000 = LoggerFactory.getLogger(IbdUpdateReleaseSetInfoBes3.class);
      Intrinsics.checkNotNullExpressionValue(var10000, "getLogger(IbdUpdateReleaseSetInfoBes3::class.java)");
      LOGGER = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J*\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "fromReleaseInformation",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;",
            "releaseInformation",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
            "bikeInformation",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BikeInformation;",
            "productNames",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
            "bdp-feature"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final IbdUpdateReleaseSetInfoBes3 fromReleaseInformation(
         @NotNull IbdUpdateReleaseSetBes3 releaseInformation,
         @NotNull BikeInformation bikeInformation,
         @NotNull Map<Component, ? extends ProductName> productNames
      ) {
         Intrinsics.checkNotNullParameter(releaseInformation, "releaseInformation");
         Intrinsics.checkNotNullParameter(bikeInformation, "bikeInformation");
         Intrinsics.checkNotNullParameter(productNames, "productNames");
         List versionInfoList = new ArrayList();
         versionInfoList.addAll(releaseInformation.getFirmwares());
         versionInfoList.addAll(releaseInformation.getBootloaders());
         Consumer addIfNotNull = ($a0) -> fromReleaseInformation$lambda$0(versionInfoList, (IbdVersionInfoBes3)$a0);
         addIfNotNull.accept(releaseInformation.getDuProduct());
         addIfNotNull.accept(releaseInformation.getDuGearshift());
         addIfNotNull.accept(releaseInformation.getDuSpeedRegion());
         versionInfoList.addAll(releaseInformation.getDuAssistModes());
         return new IbdUpdateReleaseSetInfoBes3(releaseInformation, CollectionsKt.toList(versionInfoList), bikeInformation, productNames);
      }

      private static final void fromReleaseInformation$lambda$0(List $versionInfoList, IbdVersionInfoBes3 versionInfo) {
         Intrinsics.checkNotNullParameter($versionInfoList, "$versionInfoList");
         if (versionInfo != null) {
            $versionInfoList.add(versionInfo);
         }
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   // REKONSTRUIERT aus Bytecode: von Vineflower ausgelassene Kotlin-Property-Referenz IbdVersionInfoBes3::pki
   static final class getPkiStrings$1 extends PropertyReference1Impl {
      public static final IbdUpdateReleaseSetInfoBes3.getPkiStrings$1 INSTANCE = new IbdUpdateReleaseSetInfoBes3.getPkiStrings$1();

      getPkiStrings$1() {
         super(IbdVersionInfoBes3.class, "pki", "getPki()Ljava/lang/String;", 0);
      }

      @Nullable
      @Override
      public Object get(@Nullable Object receiver0) {
         return ((IbdVersionInfoBes3)receiver0).getPki();
      }
   }
}
