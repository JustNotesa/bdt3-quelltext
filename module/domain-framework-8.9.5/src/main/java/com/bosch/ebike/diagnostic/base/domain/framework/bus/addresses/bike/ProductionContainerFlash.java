package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasPath;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.vdurmont.semver4j.Semver;
import java.net.URI;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "CollectFilesForTransferArgs",
         "EffectiveVersions",
         "Errors",
         "Methods",
         "domain-framework"
   }
)
public final class ProductionContainerFlash extends AddressBook {
   @NotNull
   public static final ProductionContainerFlash INSTANCE = new ProductionContainerFlash();
   @NotNull
   private static final URI address = uri$init("/ProductionContainerFlash/");

   private ProductionContainerFlash() {
   }

   @NotNull
   @Override
   public URI getAddress() {
      return address;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005\u00a2\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u001b\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005H\u00c6\u0003J/\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR#\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$CollectFilesForTransferArgs;",
            "",
            "bikeProductionData",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
            "components",
            "",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;Ljava/util/List;)V",
            "getBikeProductionData",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
            "getComponents",
            "()Ljava/util/List;",
            "component1",
            "component2",
            "copy",
            "equals",
            "",
            "other",
            "hashCode",
            "",
            "toString",
            "",
            "domain-framework"
      }
   )
   public static final class CollectFilesForTransferArgs {
      @NotNull
      private final BikeProductionData bikeProductionData;
      @NotNull
      private final List<Pair<Component, IdentificationData>> components;

      public CollectFilesForTransferArgs(
         @NotNull BikeProductionData bikeProductionData, @NotNull List<? extends Pair<? extends Component, ? extends IdentificationData>> components
      ) {
         super();
         Intrinsics.checkNotNullParameter(bikeProductionData, "bikeProductionData");
         Intrinsics.checkNotNullParameter(components, "components");
         this.bikeProductionData = bikeProductionData;
         this.components = (List)components;
      }

      @NotNull
      public final BikeProductionData getBikeProductionData() {
         return this.bikeProductionData;
      }

      @NotNull
      public final List<Pair<Component, IdentificationData>> getComponents() {
         return this.components;
      }

      @NotNull
      public final BikeProductionData component1() {
         return this.bikeProductionData;
      }

      @NotNull
      public final List<Pair<Component, IdentificationData>> component2() {
         return this.components;
      }

      @NotNull
      public final ProductionContainerFlash.CollectFilesForTransferArgs copy(
         @NotNull BikeProductionData bikeProductionData, @NotNull List<? extends Pair<? extends Component, ? extends IdentificationData>> components
      ) {
         Intrinsics.checkNotNullParameter(bikeProductionData, "bikeProductionData");
         Intrinsics.checkNotNullParameter(components, "components");
         return new ProductionContainerFlash.CollectFilesForTransferArgs(bikeProductionData, components);
      }

      public static ProductionContainerFlash.CollectFilesForTransferArgs copy$default(
         ProductionContainerFlash.CollectFilesForTransferArgs this$0, BikeProductionData bikeProductionData, List components, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            bikeProductionData = this$0.bikeProductionData;
         }

         if ((mask & 2) != 0) {
            components = this$0.components;
         }

         return this$0.copy(bikeProductionData, components);
      }

      @NotNull
      @Override
      public String toString() {
         return "CollectFilesForTransferArgs(bikeProductionData=" + this.bikeProductionData + ", components=" + this.components + ")";
      }

      @Override
      public int hashCode() {
         int result = this.bikeProductionData.hashCode();
         return result * 31 + this.components.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ProductionContainerFlash.CollectFilesForTransferArgs otherCollectFilesForTransferArgs)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.bikeProductionData, otherCollectFilesForTransferArgs.bikeProductionData) ? false : Intrinsics.areEqual(this.components, otherCollectFilesForTransferArgs.components);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$EffectiveVersions;",
            "",
            "bootloaderSwVersion",
            "Lcom/vdurmont/semver4j/Semver;",
            "swVersion",
            "(Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;)V",
            "getBootloaderSwVersion",
            "()Lcom/vdurmont/semver4j/Semver;",
            "getSwVersion",
            "component1",
            "component2",
            "copy",
            "equals",
            "",
            "other",
            "hashCode",
            "",
            "toString",
            "",
            "domain-framework"
      }
   )
   public static final class EffectiveVersions {
      @NotNull
      private final Semver bootloaderSwVersion;
      @NotNull
      private final Semver swVersion;

      public EffectiveVersions(@NotNull Semver bootloaderSwVersion, @NotNull Semver swVersion) {
         super();
         Intrinsics.checkNotNullParameter(bootloaderSwVersion, "bootloaderSwVersion");
         Intrinsics.checkNotNullParameter(swVersion, "swVersion");
         this.bootloaderSwVersion = bootloaderSwVersion;
         this.swVersion = swVersion;
      }

      @NotNull
      public final Semver getBootloaderSwVersion() {
         return this.bootloaderSwVersion;
      }

      @NotNull
      public final Semver getSwVersion() {
         return this.swVersion;
      }

      @NotNull
      public final Semver component1() {
         return this.bootloaderSwVersion;
      }

      @NotNull
      public final Semver component2() {
         return this.swVersion;
      }

      @NotNull
      public final ProductionContainerFlash.EffectiveVersions copy(@NotNull Semver bootloaderSwVersion, @NotNull Semver swVersion) {
         Intrinsics.checkNotNullParameter(bootloaderSwVersion, "bootloaderSwVersion");
         Intrinsics.checkNotNullParameter(swVersion, "swVersion");
         return new ProductionContainerFlash.EffectiveVersions(bootloaderSwVersion, swVersion);
      }

      public static ProductionContainerFlash.EffectiveVersions copy$default(
         ProductionContainerFlash.EffectiveVersions this$0, Semver bootloaderSwVersion, Semver swVersion, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            bootloaderSwVersion = this$0.bootloaderSwVersion;
         }

         if ((mask & 2) != 0) {
            swVersion = this$0.swVersion;
         }

         return this$0.copy(bootloaderSwVersion, swVersion);
      }

      @NotNull
      @Override
      public String toString() {
         return "EffectiveVersions(bootloaderSwVersion=" + this.bootloaderSwVersion + ", swVersion=" + this.swVersion + ")";
      }

      @Override
      public int hashCode() {
         int result = this.bootloaderSwVersion.hashCode();
         return result * 31 + this.swVersion.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ProductionContainerFlash.EffectiveVersions otherEffectiveVersions)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.bootloaderSwVersion, otherEffectiveVersions.bootloaderSwVersion) ? false : Intrinsics.areEqual(this.swVersion, otherEffectiveVersions.swVersion);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "BlDowngrade",
            "BlIncompatibleBlOutdated",
            "BlMissing",
            "SwDowngrade",
            "SwIncompatibleBlOutdated",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors$BlDowngrade;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors$BlIncompatibleBlOutdated;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors$BlMissing;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors$SwDowngrade;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors$SwIncompatibleBlOutdated;",
            "domain-framework"
      }
   )
   public abstract static sealed class Errors
      extends ErrorResult
      permits ProductionContainerFlash.Errors.BlDowngrade,
      ProductionContainerFlash.Errors.BlIncompatibleBlOutdated,
      ProductionContainerFlash.Errors.BlMissing,
      ProductionContainerFlash.Errors.SwDowngrade,
      ProductionContainerFlash.Errors.SwIncompatibleBlOutdated {
      private Errors() {
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors$BlDowngrade;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors;",
               "targetSwVersion",
               "Lcom/vdurmont/semver4j/Semver;",
               "(Lcom/vdurmont/semver4j/Semver;)V",
               "getTargetSwVersion",
               "()Lcom/vdurmont/semver4j/Semver;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class BlDowngrade extends ProductionContainerFlash.Errors {
         @NotNull
         private final Semver targetSwVersion;

         public BlDowngrade(@NotNull Semver targetSwVersion) {
            super(null);
            Intrinsics.checkNotNullParameter(targetSwVersion, "targetSwVersion");
            this.targetSwVersion = targetSwVersion;
         }

         @NotNull
         public final Semver getTargetSwVersion() {
            return this.targetSwVersion;
         }

         @NotNull
         public final Semver component1() {
            return this.targetSwVersion;
         }

         @NotNull
         public final ProductionContainerFlash.Errors.BlDowngrade copy(@NotNull Semver targetSwVersion) {
            Intrinsics.checkNotNullParameter(targetSwVersion, "targetSwVersion");
            return new ProductionContainerFlash.Errors.BlDowngrade(targetSwVersion);
         }

         public static ProductionContainerFlash.Errors.BlDowngrade copy$default(
            ProductionContainerFlash.Errors.BlDowngrade this$0, Semver targetSwVersion, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               targetSwVersion = this$0.targetSwVersion;
            }

            return this$0.copy(targetSwVersion);
         }

         @NotNull
         @Override
         public String toString() {
            return "BlDowngrade(targetSwVersion=" + this.targetSwVersion + ")";
         }

         @Override
         public int hashCode() {
            return this.targetSwVersion.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ProductionContainerFlash.Errors.BlDowngrade otherBlDowngrade)
                  ? false
                  : Intrinsics.areEqual(this.targetSwVersion, otherBlDowngrade.targetSwVersion);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors$BlIncompatibleBlOutdated;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors;",
               "minimumRequiredBlVersion",
               "Lcom/vdurmont/semver4j/Semver;",
               "(Lcom/vdurmont/semver4j/Semver;)V",
               "getMinimumRequiredBlVersion",
               "()Lcom/vdurmont/semver4j/Semver;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class BlIncompatibleBlOutdated extends ProductionContainerFlash.Errors {
         @NotNull
         private final Semver minimumRequiredBlVersion;

         public BlIncompatibleBlOutdated(@NotNull Semver minimumRequiredBlVersion) {
            super(null);
            Intrinsics.checkNotNullParameter(minimumRequiredBlVersion, "minimumRequiredBlVersion");
            this.minimumRequiredBlVersion = minimumRequiredBlVersion;
         }

         @NotNull
         public final Semver getMinimumRequiredBlVersion() {
            return this.minimumRequiredBlVersion;
         }

         @NotNull
         public final Semver component1() {
            return this.minimumRequiredBlVersion;
         }

         @NotNull
         public final ProductionContainerFlash.Errors.BlIncompatibleBlOutdated copy(@NotNull Semver minimumRequiredBlVersion) {
            Intrinsics.checkNotNullParameter(minimumRequiredBlVersion, "minimumRequiredBlVersion");
            return new ProductionContainerFlash.Errors.BlIncompatibleBlOutdated(minimumRequiredBlVersion);
         }

         public static ProductionContainerFlash.Errors.BlIncompatibleBlOutdated copy$default(
            ProductionContainerFlash.Errors.BlIncompatibleBlOutdated this$0, Semver minimumRequiredBlVersion, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               minimumRequiredBlVersion = this$0.minimumRequiredBlVersion;
            }

            return this$0.copy(minimumRequiredBlVersion);
         }

         @NotNull
         @Override
         public String toString() {
            return "BlIncompatibleBlOutdated(minimumRequiredBlVersion=" + this.minimumRequiredBlVersion + ")";
         }

         @Override
         public int hashCode() {
            return this.minimumRequiredBlVersion.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ProductionContainerFlash.Errors.BlIncompatibleBlOutdated otherBlIncompatibleBlOutdated)
                  ? false
                  : Intrinsics.areEqual(this.minimumRequiredBlVersion, otherBlIncompatibleBlOutdated.minimumRequiredBlVersion);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors$BlMissing;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors;",
               "minimumRequiredBlVersion",
               "Lcom/vdurmont/semver4j/Semver;",
               "(Lcom/vdurmont/semver4j/Semver;)V",
               "getMinimumRequiredBlVersion",
               "()Lcom/vdurmont/semver4j/Semver;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class BlMissing extends ProductionContainerFlash.Errors {
         @NotNull
         private final Semver minimumRequiredBlVersion;

         public BlMissing(@NotNull Semver minimumRequiredBlVersion) {
            super(null);
            Intrinsics.checkNotNullParameter(minimumRequiredBlVersion, "minimumRequiredBlVersion");
            this.minimumRequiredBlVersion = minimumRequiredBlVersion;
         }

         @NotNull
         public final Semver getMinimumRequiredBlVersion() {
            return this.minimumRequiredBlVersion;
         }

         @NotNull
         public final Semver component1() {
            return this.minimumRequiredBlVersion;
         }

         @NotNull
         public final ProductionContainerFlash.Errors.BlMissing copy(@NotNull Semver minimumRequiredBlVersion) {
            Intrinsics.checkNotNullParameter(minimumRequiredBlVersion, "minimumRequiredBlVersion");
            return new ProductionContainerFlash.Errors.BlMissing(minimumRequiredBlVersion);
         }

         public static ProductionContainerFlash.Errors.BlMissing copy$default(
            ProductionContainerFlash.Errors.BlMissing this$0, Semver minimumRequiredBlVersion, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               minimumRequiredBlVersion = this$0.minimumRequiredBlVersion;
            }

            return this$0.copy(minimumRequiredBlVersion);
         }

         @NotNull
         @Override
         public String toString() {
            return "BlMissing(minimumRequiredBlVersion=" + this.minimumRequiredBlVersion + ")";
         }

         @Override
         public int hashCode() {
            return this.minimumRequiredBlVersion.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ProductionContainerFlash.Errors.BlMissing otherBlMissing)
                  ? false
                  : Intrinsics.areEqual(this.minimumRequiredBlVersion, otherBlMissing.minimumRequiredBlVersion);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors$SwDowngrade;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors;",
               "targetSwVersion",
               "Lcom/vdurmont/semver4j/Semver;",
               "(Lcom/vdurmont/semver4j/Semver;)V",
               "getTargetSwVersion",
               "()Lcom/vdurmont/semver4j/Semver;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class SwDowngrade extends ProductionContainerFlash.Errors {
         @NotNull
         private final Semver targetSwVersion;

         public SwDowngrade(@NotNull Semver targetSwVersion) {
            super(null);
            Intrinsics.checkNotNullParameter(targetSwVersion, "targetSwVersion");
            this.targetSwVersion = targetSwVersion;
         }

         @NotNull
         public final Semver getTargetSwVersion() {
            return this.targetSwVersion;
         }

         @NotNull
         public final Semver component1() {
            return this.targetSwVersion;
         }

         @NotNull
         public final ProductionContainerFlash.Errors.SwDowngrade copy(@NotNull Semver targetSwVersion) {
            Intrinsics.checkNotNullParameter(targetSwVersion, "targetSwVersion");
            return new ProductionContainerFlash.Errors.SwDowngrade(targetSwVersion);
         }

         public static ProductionContainerFlash.Errors.SwDowngrade copy$default(
            ProductionContainerFlash.Errors.SwDowngrade this$0, Semver targetSwVersion, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               targetSwVersion = this$0.targetSwVersion;
            }

            return this$0.copy(targetSwVersion);
         }

         @NotNull
         @Override
         public String toString() {
            return "SwDowngrade(targetSwVersion=" + this.targetSwVersion + ")";
         }

         @Override
         public int hashCode() {
            return this.targetSwVersion.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ProductionContainerFlash.Errors.SwDowngrade otherSwDowngrade)
                  ? false
                  : Intrinsics.areEqual(this.targetSwVersion, otherSwDowngrade.targetSwVersion);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors$SwIncompatibleBlOutdated;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Errors;",
               "minimumRequiredBlVersion",
               "Lcom/vdurmont/semver4j/Semver;",
               "(Lcom/vdurmont/semver4j/Semver;)V",
               "getMinimumRequiredBlVersion",
               "()Lcom/vdurmont/semver4j/Semver;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class SwIncompatibleBlOutdated extends ProductionContainerFlash.Errors {
         @NotNull
         private final Semver minimumRequiredBlVersion;

         public SwIncompatibleBlOutdated(@NotNull Semver minimumRequiredBlVersion) {
            super(null);
            Intrinsics.checkNotNullParameter(minimumRequiredBlVersion, "minimumRequiredBlVersion");
            this.minimumRequiredBlVersion = minimumRequiredBlVersion;
         }

         @NotNull
         public final Semver getMinimumRequiredBlVersion() {
            return this.minimumRequiredBlVersion;
         }

         @NotNull
         public final Semver component1() {
            return this.minimumRequiredBlVersion;
         }

         @NotNull
         public final ProductionContainerFlash.Errors.SwIncompatibleBlOutdated copy(@NotNull Semver minimumRequiredBlVersion) {
            Intrinsics.checkNotNullParameter(minimumRequiredBlVersion, "minimumRequiredBlVersion");
            return new ProductionContainerFlash.Errors.SwIncompatibleBlOutdated(minimumRequiredBlVersion);
         }

         public static ProductionContainerFlash.Errors.SwIncompatibleBlOutdated copy$default(
            ProductionContainerFlash.Errors.SwIncompatibleBlOutdated this$0, Semver minimumRequiredBlVersion, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               minimumRequiredBlVersion = this$0.minimumRequiredBlVersion;
            }

            return this$0.copy(minimumRequiredBlVersion);
         }

         @NotNull
         @Override
         public String toString() {
            return "SwIncompatibleBlOutdated(minimumRequiredBlVersion=" + this.minimumRequiredBlVersion + ")";
         }

         @Override
         public int hashCode() {
            return this.minimumRequiredBlVersion.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ProductionContainerFlash.Errors.SwIncompatibleBlOutdated otherSwIncompatibleBlOutdated)
                  ? false
                  : Intrinsics.areEqual(this.minimumRequiredBlVersion, otherSwIncompatibleBlOutdated.minimumRequiredBlVersion);
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0003\t\n\u000bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "CheckCompatibility",
            "CollectFilesForTransfer",
            "StartTransfer",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Methods$CheckCompatibility;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Methods$CollectFilesForTransfer;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Methods$StartTransfer;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<A, R>
      extends Method<A, R>
      permits ProductionContainerFlash.Methods.CheckCompatibility,
      ProductionContainerFlash.Methods.CollectFilesForTransfer,
      ProductionContainerFlash.Methods.StartTransfer {
      @NotNull
      private final URI baseAddress = ProductionContainerFlash.INSTANCE.getAddress();

      private Methods() {
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }

      public Methods(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Methods$CheckCompatibility;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Methods;",
               "Lkotlin/Pair;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
               "",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "domain-framework"
         }
      )
      public static final class CheckCompatibility
         extends ProductionContainerFlash.Methods<Pair<? extends Long, ? extends IdentificationData>, List<? extends ErrorResult>> {
         @NotNull
         public static final ProductionContainerFlash.Methods.CheckCompatibility INSTANCE = new ProductionContainerFlash.Methods.CheckCompatibility();

         private CheckCompatibility() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Methods$CollectFilesForTransfer;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$CollectFilesForTransferArgs;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$WithResource;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;",
               "()V",
               "domain-framework"
         }
      )
      public static final class CollectFilesForTransfer
         extends ProductionContainerFlash.Methods<ProductionContainerFlash.CollectFilesForTransferArgs, Set<? extends ProductionContainer.WithResource<? extends HasPath>>> {
         @NotNull
         public static final ProductionContainerFlash.Methods.CollectFilesForTransfer INSTANCE = new ProductionContainerFlash.Methods.CollectFilesForTransfer();

         private CollectFilesForTransfer() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Methods$StartTransfer;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
               "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
               "()V",
               "domain-framework"
         }
      )
      public static final class StartTransfer extends ProductionContainerFlash.Methods<BikeProductionData, SubscribableProgress> {
         @NotNull
         public static final ProductionContainerFlash.Methods.StartTransfer INSTANCE = new ProductionContainerFlash.Methods.StartTransfer();

         private StartTransfer() {
            super(null);
         }
      }
   }

   // Kotlin kennt keine geprüften Ausnahmen: new URI(...) wirft URISyntaxException unverändert weiter (sneakyThrow)
   private static java.net.URI uri$init(String uri) {
      try {
         return new java.net.URI(uri);
      } catch (java.net.URISyntaxException e) {
         throw uri$sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E uri$sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
