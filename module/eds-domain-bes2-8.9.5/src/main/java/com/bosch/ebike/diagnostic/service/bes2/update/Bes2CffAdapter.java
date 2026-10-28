package com.bosch.ebike.diagnostic.service.bes2.update;

import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BasAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BbpAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BduAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BuiAdapter;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffContainer;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdatePackage;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep;
import com.google.inject.name.Named;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ&\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J&\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J&\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J&\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2CffAdapter;",
         "",
         "buiAdapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BuiAdapter;",
         "bbp1Adapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpAdapter;",
         "bbp2Adapter",
         "bduAdapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BduAdapter;",
         "basAdapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BasAdapter;",
         "cffParser",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2CffParser;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BuiAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BduAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BasAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2CffParser;)V",
         "addBasUpdatePackage",
         "",
         "cff",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffContainer;",
         "forceFlash",
         "",
         "updatePackages",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdatePackage;",
         "addBbpUpdatePackage",
         "addBduUpdatePackages",
         "addBuiUpdatePackage",
         "getUpdatePackages",
         "",
         "Companion",
         "eds-domain-bes2"
   }
)
public final class Bes2CffAdapter {
   @NotNull
   public static final Bes2CffAdapter.Companion Companion = new Bes2CffAdapter.Companion(null);
   @NotNull
   private final Bes2BuiAdapter buiAdapter;
   @NotNull
   private final Bes2BbpAdapter bbp1Adapter;
   @NotNull
   private final Bes2BbpAdapter bbp2Adapter;
   @NotNull
   private final Bes2BduAdapter bduAdapter;
   @NotNull
   private final Bes2BasAdapter basAdapter;
   @NotNull
   private final Bes2CffParser cffParser;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2CffAdapter.class);

   @Inject
   public Bes2CffAdapter(
      @NotNull Bes2BuiAdapter buiAdapter,
      @Named("BBP1") @NotNull Bes2BbpAdapter bbp1Adapter,
      @Named("BBP2") @NotNull Bes2BbpAdapter bbp2Adapter,
      @NotNull Bes2BduAdapter bduAdapter,
      @NotNull Bes2BasAdapter basAdapter,
      @NotNull Bes2CffParser cffParser
   ) {
      super();
      Intrinsics.checkNotNullParameter(buiAdapter, "buiAdapter");
      Intrinsics.checkNotNullParameter(bbp1Adapter, "bbp1Adapter");
      Intrinsics.checkNotNullParameter(bbp2Adapter, "bbp2Adapter");
      Intrinsics.checkNotNullParameter(bduAdapter, "bduAdapter");
      Intrinsics.checkNotNullParameter(basAdapter, "basAdapter");
      Intrinsics.checkNotNullParameter(cffParser, "cffParser");
      this.buiAdapter = buiAdapter;
      this.bbp1Adapter = bbp1Adapter;
      this.bbp2Adapter = bbp2Adapter;
      this.bduAdapter = bduAdapter;
      this.basAdapter = basAdapter;
      this.cffParser = cffParser;
   }

   @NotNull
   public final List<Bes2UpdatePackage> getUpdatePackages(@NotNull CffContainer cff, boolean forceFlash) {
      Intrinsics.checkNotNullParameter(cff, "cff");
      List updatePackages = new ArrayList();
      this.addBuiUpdatePackage(cff, forceFlash, updatePackages);
      this.addBbpUpdatePackage(cff, forceFlash, updatePackages);
      this.addBasUpdatePackage(cff, forceFlash, updatePackages);
      this.addBduUpdatePackages(cff, forceFlash, updatePackages);
      return updatePackages;
   }

   private final void addBuiUpdatePackage(CffContainer cff, boolean forceFlash, List<Bes2UpdatePackage> updatePackages) {
      Bes2ComponentType type = this.buiAdapter.getComponentType().getValue();
      Semver version = this.buiAdapter.getSoftwareVersion().getValue();
      if (type != null && version != null) {
         this.cffParser.getBuiFirmware(cff, type, version, forceFlash).handle(EitherUtils.log(LOGGER), lp$0 -> Bes2CffAdapter.addBuiUpdatePackage$lambda$0(updatePackages, type, version, (com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData)lp$0));
      }
   }

   private final void addBbpUpdatePackage(CffContainer cff, boolean forceFlash, List<Bes2UpdatePackage> updatePackages) {
      Bes2ComponentType type = this.bbp1Adapter.getComponentType().getValue();
      Semver version = this.bbp1Adapter.getSoftwareVersion().getValue();
      if (type != null && version != null) {
         Bes2ComponentType var10000;
         if (type == Bes2ComponentType.COMP_UNSPECIFIED) {
            LOGGER.warn("BES2 battery component type not readable, set to COMP_BBP200 as fallback");
            var10000 = Bes2ComponentType.COMP_BBP200;
         } else {
            var10000 = type;
         }

         Bes2ComponentType bbpType = var10000;
         this.cffParser
            .getFirmwareWithFlashDriver(cff, bbpType, version, forceFlash)
            .handle(EitherUtils.log(LOGGER), lp$0 -> Bes2CffAdapter.addBbpUpdatePackage$lambda$1(updatePackages, bbpType, version, (com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData)lp$0));
      }
   }

   private final void addBasUpdatePackage(CffContainer cff, boolean forceFlash, List<Bes2UpdatePackage> updatePackages) {
      Bes2ComponentType type = this.basAdapter.getComponentType().getValue();
      Semver version = this.basAdapter.getSoftwareVersion().getValue();
      if (type != null && version != null) {
         this.cffParser.getBasFirmware(cff, type, version, forceFlash).handle(EitherUtils.log(LOGGER), lp$0 -> Bes2CffAdapter.addBasUpdatePackage$lambda$2(updatePackages, type, version, (com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData)lp$0));
      }
   }

   private final void addBduUpdatePackages(CffContainer cff, boolean forceFlash, List<Bes2UpdatePackage> updatePackages) {
      Bes2ComponentType type = this.bduAdapter.getComponentType().getValue();
      Semver version = this.bduAdapter.getSoftwareVersion().getValue();
      if (type != null && version != null) {
         this.cffParser
            .getFirmwareWithFlashDriver(cff, type, version, forceFlash)
            .handle(EitherUtils.log(LOGGER), lp$0 -> Bes2CffAdapter.addBduUpdatePackages$lambda$3(updatePackages, type, version, (com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData)lp$0));
         Bes2DuProductLine productLine = this.bduAdapter.getProductLine().getValue();
         String applicationId = this.bduAdapter.getApplicationId().getValue();
         if (productLine != null && applicationId != null) {
            this.cffParser
               .getApplicationWithFlashDriver(cff, type, version, forceFlash, productLine, applicationId)
               .handle(EitherUtils.log(LOGGER), lp$0 -> Bes2CffAdapter.addBduUpdatePackages$lambda$4(updatePackages, type, version, productLine, applicationId, (com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData)lp$0));
         }
      }
   }

   private static final void addBuiUpdatePackage$lambda$0(List $updatePackages, Bes2ComponentType $type, Semver $version, Bes2FlashData data) {
      Intrinsics.checkNotNullParameter($updatePackages, "$updatePackages");
      LOGGER.info("BES2 bike update - add BUI firmware package");
      Bes2UpdateStep var10003 = Bes2UpdateStep.BUI_FIRMWARE;
      Intrinsics.checkNotNullExpressionValue(data, "data");
      $updatePackages.add(new Bes2UpdatePackage(var10003, $type, $version, data, null, null, 48, null));
   }

   private static final void addBbpUpdatePackage$lambda$1(List $updatePackages, Bes2ComponentType $bbpType, Semver $version, Bes2FlashData data) {
      Intrinsics.checkNotNullParameter($updatePackages, "$updatePackages");
      Intrinsics.checkNotNullParameter($bbpType, "$bbpType");
      LOGGER.info("BES2 bike update - add BBP firmware package");
      Bes2UpdateStep var10003 = Bes2UpdateStep.BBP_ONE_FIRMWARE;
      Intrinsics.checkNotNullExpressionValue(data, "data");
      $updatePackages.add(new Bes2UpdatePackage(var10003, $bbpType, $version, data, null, null, 48, null));
   }

   private static final void addBasUpdatePackage$lambda$2(List $updatePackages, Bes2ComponentType $type, Semver $version, Bes2FlashData data) {
      Intrinsics.checkNotNullParameter($updatePackages, "$updatePackages");
      LOGGER.info("BES2 bike update - add BAS firmware package");
      Bes2UpdateStep var10003 = Bes2UpdateStep.BAS_FIRMWARE;
      Intrinsics.checkNotNullExpressionValue(data, "data");
      $updatePackages.add(new Bes2UpdatePackage(var10003, $type, $version, data, null, null, 48, null));
   }

   private static final void addBduUpdatePackages$lambda$3(List $updatePackages, Bes2ComponentType $type, Semver $version, Bes2FlashData data) {
      Intrinsics.checkNotNullParameter($updatePackages, "$updatePackages");
      LOGGER.info("BES2 bike update - add BDU firmware package");
      Bes2UpdateStep var10003 = Bes2UpdateStep.BDU_FIRMWARE;
      Intrinsics.checkNotNullExpressionValue(data, "data");
      $updatePackages.add(new Bes2UpdatePackage(var10003, $type, $version, data, null, null, 48, null));
   }

   private static final void addBduUpdatePackages$lambda$4(
      List $updatePackages, Bes2ComponentType $type, Semver $version, Bes2DuProductLine $productLine, String $applicationId, Bes2FlashData data
   ) {
      Intrinsics.checkNotNullParameter($updatePackages, "$updatePackages");
      LOGGER.info("BES2 bike update - add BDU application package");
      Bes2UpdateStep var10003 = Bes2UpdateStep.BDU_APPLICATION;
      Intrinsics.checkNotNullExpressionValue(data, "data");
      $updatePackages.add(new Bes2UpdatePackage(var10003, $type, $version, data, $productLine, $applicationId));
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2CffAdapter$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-domain-bes2"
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
