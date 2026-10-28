package com.bosch.ebike.diagnostic.feature.releaseset;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2BikeComponent;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2BikeComponentMotor;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2ComponentFirmware;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2SoftwareComponentType;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.IbdUpdateReleaseSetBes2;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ.\u0010\u001d\u001a \u0012\u0004\u0012\u00020\u001f\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00050 0\u001e2\u0006\u0010\"\u001a\u00020#H\u0016J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0%H\u0016J\u0014\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00000\u001eH\u0016J\u0014\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00000\u001eH\u0016J\u0018\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0006H\u0002J\u0018\u0010,\u001a\u00020#2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0006H\u0002J\u0012\u0010-\u001a\u00020#*\b\u0012\u0004\u0012\u00020*0\u0005H\u0002J\u000e\u0010.\u001a\u0004\u0018\u00010\u0006*\u00020*H\u0002J\u0014\u0010/\u001a\u00020#*\u00020\u00062\u0006\u0010)\u001a\u00020*H\u0002J\u0014\u00100\u001a\u00020#*\u00020\u00062\u0006\u0010)\u001a\u00020*H\u0002J\f\u00101\u001a\u00020#*\u00020\u0006H\u0002R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00058F\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\r\u00a8\u00062",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
         "releaseSet",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateReleaseSetBes2;",
         "bikeInfos",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponent;",
         "requestedApplication",
         "",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateReleaseSetBes2;Ljava/util/List;Ljava/lang/String;)V",
         "artifacts",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo;",
         "getArtifacts",
         "()Ljava/util/List;",
         "getBikeInfos",
         "consideredComponents",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/IbdUpdateComponentIdBes2;",
         "getConsideredComponents",
         "generation",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGenerationStatic;",
         "getGeneration",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/BikeGenerationStatic;",
         "getReleaseSet",
         "()Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateReleaseSetBes2;",
         "getRequestedApplication",
         "()Ljava/lang/String;",
         "requestedComponents",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "getRequestedComponents",
         "getComponentClassification",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "withSamegradeOrInBootloader",
         "",
         "getPkiStrings",
         "",
         "getWithoutSamegradesExceptComponentInBootloaderMode",
         "getWithoutUnknownApplications",
         "isFirmwareNewerOrSamegrade",
         "firmware",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2ComponentFirmware;",
         "bikeComponent",
         "matchesComponentType",
         "containsFirmware",
         "getMatchingBikeComponent",
         "isFirmwareEqual",
         "isFirmwareNewer",
         "isInFbl",
         "bdp-feature"
   }
)
public final class IbdUpdateReleaseSetInfoBes2 implements IbdUpdateReleaseSetInfo {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2SoftwareComponentType.values().length];
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2SoftwareComponentType.FIRMWARE.ordinal()] = 1;
         $EnumSwitchMapping$0 = var0;
      }
   }

   @NotNull
   private final IbdUpdateReleaseSetBes2 releaseSet;
   @NotNull
   private final List<Bes2BikeComponent> bikeInfos;
   @Nullable
   private final String requestedApplication;
   @NotNull
   private final BikeGenerationStatic generation;

   public IbdUpdateReleaseSetInfoBes2(
      @NotNull IbdUpdateReleaseSetBes2 releaseSet, @NotNull List<? extends Bes2BikeComponent> bikeInfos, @Nullable String requestedApplication
   ) {
      super();
      Intrinsics.checkNotNullParameter(releaseSet, "releaseSet");
      Intrinsics.checkNotNullParameter(bikeInfos, "bikeInfos");
      this.releaseSet = releaseSet;
      this.bikeInfos = (List)bikeInfos;
      this.requestedApplication = requestedApplication;
      this.generation = BikeGenerationStatic.BES2;
   }

   @NotNull
   public IbdUpdateReleaseSetBes2 getReleaseSet() {
      return this.releaseSet;
   }

   @NotNull
   public final List<Bes2BikeComponent> getBikeInfos() {
      return this.bikeInfos;
   }

   @Nullable
   public final String getRequestedApplication() {
      return this.requestedApplication;
   }

   @NotNull
   @Override
   public BikeGenerationStatic getGeneration() {
      return this.generation;
   }

   @NotNull
   @Override
   public Either<ErrorResult, IbdUpdateReleaseSetInfoBes2> getWithoutUnknownApplications() {
      Either var10000 = Either.right(this);
      Intrinsics.checkNotNullExpressionValue(var10000, "right(this)");
      return var10000;
   }

   @NotNull
   @Override
   public Either<ErrorResult, IbdUpdateReleaseSetInfoBes2> getWithoutSamegradesExceptComponentInBootloaderMode() {
      List filteredVersionInfos = new ArrayList();
      Iterable $this$forEach$iv = this.getReleaseSet().getComponentUpdates();
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         Bes2ComponentFirmware versionInfo = (Bes2ComponentFirmware)element$iv;
         int $i$a$$forEach$IbdUpdateReleaseSetInfoBes2$getWithoutSamegradesExceptComponentInBootloaderMode$1 = 0;
         if (IbdUpdateReleaseSetInfoBes2.WhenMappings.$EnumSwitchMapping$0[versionInfo.getFirmwareType().ordinal()] == 1) {
            Bes2BikeComponent var10000 = this.getMatchingBikeComponent(versionInfo);
            if (var10000 != null) {
               Bes2BikeComponent it = var10000;
               int $i$a$$let$IbdUpdateReleaseSetInfoBes2$getWithoutSamegradesExceptComponentInBootloaderMode$1$1 = 0;
               if (this.isFirmwareNewer(it, versionInfo) || this.isFirmwareEqual(it, versionInfo) && this.isInFbl(it)) {
                  filteredVersionInfos.add(versionInfo);
               }
            }
         } else {
            filteredVersionInfos.add(versionInfo);
         }
      }

      Either var10 = Either.right(
         new IbdUpdateReleaseSetInfoBes2(
            IbdUpdateReleaseSetBes2.copy$default(this.getReleaseSet(), null, null, null, filteredVersionInfos, null, 23, null),
            this.bikeInfos,
            this.requestedApplication
         )
      );
      Intrinsics.checkNotNullExpressionValue(var10, "right(IbdUpdateReleaseSe\u2026   requestedApplication))");
      return var10;
   }

   private final Bes2BikeComponent getMatchingBikeComponent(Bes2ComponentFirmware $this$getMatchingBikeComponent) {
      Iterable var2 = this.bikeInfos;
      Iterator var3 = var2.iterator();

      Object var10000;
      while (true) {
         if (var3.hasNext()) {
            Object var4 = var3.next();
            Bes2BikeComponent bes2BikeComponent = (Bes2BikeComponent)var4;
            int $i$a$$find$IbdUpdateReleaseSetInfoBes2$getMatchingBikeComponent$1 = 0;
            if (bes2BikeComponent.getComponentType() != $this$getMatchingBikeComponent.getComponentType()) {
               continue;
            }

            var10000 = var4;
            break;
         }

         var10000 = null;
         break;
      }

      return (Bes2BikeComponent)var10000;
   }

   private final boolean isInFbl(Bes2BikeComponent $this$isInFbl) {
      return $this$isInFbl.getConnectedState() == EConnectedState.BOOTLOADER;
   }

   private final boolean isFirmwareNewer(Bes2BikeComponent $this$isFirmwareNewer, Bes2ComponentFirmware firmware) {
      return $this$isFirmwareNewer.getSoftwareVersion().withClearedSuffixAndBuild().compareTo(firmware.getVersion().withClearedSuffixAndBuild()) < 0;
   }

   private final boolean isFirmwareEqual(Bes2BikeComponent $this$isFirmwareEqual, Bes2ComponentFirmware firmware) {
      return Intrinsics.areEqual($this$isFirmwareEqual.getSoftwareVersion().withClearedSuffixAndBuild(), firmware.getVersion().withClearedSuffixAndBuild());
   }

   @NotNull
   @Override
   public Either<ErrorResult, Map<IbdUpdateComponentId, List<IbdVersionInfo>>> getComponentClassification(boolean withSamegradeOrInBootloader) {
      Map componentInformations = new LinkedHashMap();

      for (Bes2BikeComponent bikeComponent : this.bikeInfos) {
         Iterable $this$filter$iv = this.getReleaseSet().getComponentUpdates();
         int $i$f$filter = 0;
         Iterable $i$f$filterx = $this$filter$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterTo = 0;

         for (Object element$iv$iv : $i$f$filterx) {
            Bes2ComponentFirmware updateArtifact = (Bes2ComponentFirmware)element$iv$iv;
            int $i$a$$filter$IbdUpdateReleaseSetInfoBes2$getComponentClassification$firmwareInfos$1 = 0;
            if (this.matchesComponentType(updateArtifact, bikeComponent) && this.isFirmwareNewerOrSamegrade(updateArtifact, bikeComponent)) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         List firmwareInfos = (List)destination$iv$iv;
         if (!firmwareInfos.isEmpty() && this.containsFirmware(firmwareInfos)) {
            List componentVersionInfos = new ArrayList();
            componentVersionInfos.addAll(firmwareInfos);
            if (bikeComponent instanceof Bes2BikeComponentMotor) {
               Iterable var18 = this.getReleaseSet().getDuApplications();
               List var16 = componentVersionInfos;
               int $i$f$filterxx = 0;
               Iterable var20 = var18;
               var destination$iv$ivx = new ArrayList();
               int $i$f$filterTox = 0;

               for (Object element$iv$iv : var20) {
                  Bes2DuApplication it = (Bes2DuApplication)element$iv$iv;
                  int $i$a$$filter$IbdUpdateReleaseSetInfoBes2$getComponentClassification$1 = 0;
                  if (Intrinsics.areEqual(it.getName(), ((Bes2BikeComponentMotor)bikeComponent).getApplicationId())) {
                     destination$iv$ivx.add(element$iv$iv);
                  }
               }

               var16.addAll((Collection & List)destination$iv$ivx);
            }

            componentInformations.put(new IbdUpdateComponentIdBes2(bikeComponent.getBase()), componentVersionInfos);
         }
      }

      Either var10000 = Either.right(componentInformations);
      Intrinsics.checkNotNullExpressionValue(var10000, "right(componentInformations)");
      return var10000;
   }

   private final boolean containsFirmware(List<Bes2ComponentFirmware> $this$containsFirmware) {
      Iterable var2 = $this$containsFirmware;
      Iterator var3 = var2.iterator();

      Object var10000;
      while (true) {
         if (var3.hasNext()) {
            Object var4 = var3.next();
            Bes2ComponentFirmware it = (Bes2ComponentFirmware)var4;
            int $i$a$$find$IbdUpdateReleaseSetInfoBes2$containsFirmware$1 = 0;
            if (it.getFirmwareType() != Bes2SoftwareComponentType.FIRMWARE) {
               continue;
            }

            var10000 = var4;
            break;
         }

         var10000 = null;
         break;
      }

      return var10000 != null;
   }

   private final boolean matchesComponentType(Bes2ComponentFirmware firmware, Bes2BikeComponent bikeComponent) {
      return firmware.getComponentType() == bikeComponent.getComponentType();
   }

   private final boolean isFirmwareNewerOrSamegrade(Bes2ComponentFirmware firmware, Bes2BikeComponent bikeComponent) {
      return firmware.getVersion().withClearedSuffixAndBuild().compareTo(bikeComponent.getSoftwareVersion().withClearedSuffixAndBuild()) >= 0;
   }

   @NotNull
   @Override
   public Set<String> getPkiStrings() {
      return SetsKt.setOf("prod");
   }

   @NotNull
   @Override
   public List<IbdVersionInfo> getArtifacts() {
      return CollectionsKt.plus(this.getReleaseSet().getDuApplications(), this.getReleaseSet().getComponentUpdates());
   }

   @NotNull
   @Override
   public List getConsideredComponents() {
      Iterable $this$map$iv = this.bikeInfos;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes2BikeComponent it = (Bes2BikeComponent)item$iv$iv;
         Collection var10 = destination$iv$iv;
         int $i$a$$map$IbdUpdateReleaseSetInfoBes2$consideredComponents$1 = 0;
         var10.add(new IbdUpdateComponentIdBes2(it.getBase()));
      }

      return (List<IbdUpdateComponentIdBes2>)destination$iv$iv;
   }

   @NotNull
   public final List<Bes2Component> getRequestedComponents() {
      Iterable $this$map$iv = this.bikeInfos;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes2BikeComponent it = (Bes2BikeComponent)item$iv$iv;
         Collection var10 = destination$iv$iv;
         int $i$a$$map$IbdUpdateReleaseSetInfoBes2$requestedComponents$1 = 0;
         var10.add(it.getBase());
      }

      return (List<Bes2Component>)destination$iv$iv;
   }
}
