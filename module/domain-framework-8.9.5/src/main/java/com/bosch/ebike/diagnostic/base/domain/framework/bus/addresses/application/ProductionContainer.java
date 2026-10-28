package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Bootloader;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasPath;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerFile;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import java.net.URI;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0005\u0007\b\t\n\u000bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "ComponentResources",
         "Errors",
         "Methods",
         "ProductionContainerRepr",
         "WithResource",
         "domain-framework"
   }
)
public final class ProductionContainer extends AddressBook {
   @NotNull
   public static final ProductionContainer INSTANCE = new ProductionContainer();
   @NotNull
   private static final URI address = uri$init("/ProductionContainer/");

   private ProductionContainer() {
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
      d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\b\u00a2\u0006\u0002\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\bH\u00c6\u0003JA\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\bH\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001c0\u001b0\u001aJ\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e\u00a8\u0006\u001f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ComponentResources;",
            "",
            "firmware",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$WithResource;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Firmware;",
            "bootloader",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Bootloader;",
            "applications",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$WithResource;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$WithResource;Ljava/util/List;)V",
            "getApplications",
            "()Ljava/util/List;",
            "getBootloader",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$WithResource;",
            "getFirmware",
            "component1",
            "component2",
            "component3",
            "copy",
            "equals",
            "",
            "other",
            "hashCode",
            "",
            "stream",
            "Ljava/util/stream/Stream;",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
            "toString",
            "",
            "domain-framework"
      }
   )
   public static final class ComponentResources {
      @NotNull
      private final ProductionContainer.WithResource<Firmware> firmware;
      @Nullable
      private final ProductionContainer.WithResource<Bootloader> bootloader;
      @NotNull
      private final List<ProductionContainer.WithResource<HasPath>> applications;

      public ComponentResources(
         @NotNull ProductionContainer.WithResource<Firmware> firmware,
         @Nullable ProductionContainer.WithResource<Bootloader> bootloader,
         @NotNull List<ProductionContainer.WithResource<HasPath>> applications
      ) {
         super();
         Intrinsics.checkNotNullParameter(firmware, "firmware");
         Intrinsics.checkNotNullParameter(applications, "applications");
         this.firmware = firmware;
         this.bootloader = bootloader;
         this.applications = applications;
      }

      @NotNull
      public final ProductionContainer.WithResource<Firmware> getFirmware() {
         return this.firmware;
      }

      @Nullable
      public final ProductionContainer.WithResource<Bootloader> getBootloader() {
         return this.bootloader;
      }

      @NotNull
      public final List<ProductionContainer.WithResource<HasPath>> getApplications() {
         return this.applications;
      }

      @NotNull
      public final Stream<Pair<HasPath, Resource>> stream() {
         Stream[] var1 = new Stream[]{
            Stream.of(TuplesKt.to(this.firmware.getSelf(), this.firmware.getResource())),
            Stream.ofNullable(this.bootloader).map(ProductionContainer.ComponentResources::stream$lambda$0),
            this.applications.stream().map(ProductionContainer.ComponentResources::stream$lambda$1)
         };
         Stream var10000 = Stream.of(var1).flatMap(ProductionContainer.ComponentResources::stream$lambda$2);
         Intrinsics.checkNotNullExpressionValue(var10000, "of(Stream.of(firmware.se\u2026 })\n      .flatMap { it }");
         return var10000;
      }

      @NotNull
      public final ProductionContainer.WithResource<Firmware> component1() {
         return this.firmware;
      }

      @Nullable
      public final ProductionContainer.WithResource<Bootloader> component2() {
         return this.bootloader;
      }

      @NotNull
      public final List<ProductionContainer.WithResource<HasPath>> component3() {
         return this.applications;
      }

      @NotNull
      public final ProductionContainer.ComponentResources copy(
         @NotNull ProductionContainer.WithResource<Firmware> firmware,
         @Nullable ProductionContainer.WithResource<Bootloader> bootloader,
         @NotNull List<ProductionContainer.WithResource<HasPath>> applications
      ) {
         Intrinsics.checkNotNullParameter(firmware, "firmware");
         Intrinsics.checkNotNullParameter(applications, "applications");
         return new ProductionContainer.ComponentResources(firmware, bootloader, applications);
      }

      public static ProductionContainer.ComponentResources copy$default(
         ProductionContainer.ComponentResources var0,
         ProductionContainer.WithResource var1,
         ProductionContainer.WithResource var2,
         List var3,
         int var4,
         Object var5
      ) {
         if ((var4 & 1) != 0) {
            var1 = var0.firmware;
         }

         if ((var4 & 2) != 0) {
            var2 = var0.bootloader;
         }

         if ((var4 & 4) != 0) {
            var3 = var0.applications;
         }

         return var0.copy(var1, var2, var3);
      }

      @NotNull
      @Override
      public String toString() {
         return "ComponentResources(firmware=" + this.firmware + ", bootloader=" + this.bootloader + ", applications=" + this.applications + ")";
      }

      @Override
      public int hashCode() {
         int result = this.firmware.hashCode();
         result = result * 31 + (this.bootloader == null ? 0 : this.bootloader.hashCode());
         return result * 31 + this.applications.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ProductionContainer.ComponentResources var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.firmware, var2.firmware)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.bootloader, var2.bootloader) ? false : Intrinsics.areEqual(this.applications, var2.applications);
         }
      }

      private static final Pair stream$lambda$0(ProductionContainer.WithResource it) {
         Intrinsics.checkNotNull(it);
         return TuplesKt.to(it.getSelf(), it.getResource());
      }

      private static final Pair stream$lambda$1(ProductionContainer.WithResource it) {
         return TuplesKt.to(it.getSelf(), it.getResource());
      }

      private static final Stream stream$lambda$2(Stream it) {
         return it;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "IncompatibleHwSwVersion",
            "InvalidContainerData",
            "MoreRecentSoftware",
            "MoreThanOneFileFound",
            "NoContainerData",
            "NoFirmwareEntryFoundForHwSwVersion",
            "NoFirmwareEntryFoundForProductCode",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$IncompatibleHwSwVersion;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$InvalidContainerData;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$MoreRecentSoftware;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$MoreThanOneFileFound;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$NoContainerData;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$NoFirmwareEntryFoundForHwSwVersion;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$NoFirmwareEntryFoundForProductCode;",
            "domain-framework"
      }
   )
   public abstract static sealed class Errors
      extends ErrorResult
      permits ProductionContainer.Errors.IncompatibleHwSwVersion,
      ProductionContainer.Errors.InvalidContainerData,
      ProductionContainer.Errors.MoreRecentSoftware,
      ProductionContainer.Errors.MoreThanOneFileFound,
      ProductionContainer.Errors.NoContainerData,
      ProductionContainer.Errors.NoFirmwareEntryFoundForHwSwVersion,
      ProductionContainer.Errors.NoFirmwareEntryFoundForProductCode {
      private Errors() {
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$IncompatibleHwSwVersion;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors;",
               "actualVersion",
               "",
               "(Ljava/lang/String;)V",
               "getActualVersion",
               "()Ljava/lang/String;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "domain-framework"
         }
      )
      public static final class IncompatibleHwSwVersion extends ProductionContainer.Errors {
         @Nullable
         private final String actualVersion;

         public IncompatibleHwSwVersion(@Nullable String actualVersion) {
            super(null);
            this.actualVersion = actualVersion;
         }

         @Nullable
         public final String getActualVersion() {
            return this.actualVersion;
         }

         @Nullable
         public final String component1() {
            return this.actualVersion;
         }

         @NotNull
         public final ProductionContainer.Errors.IncompatibleHwSwVersion copy(@Nullable String actualVersion) {
            return new ProductionContainer.Errors.IncompatibleHwSwVersion(actualVersion);
         }

         public static ProductionContainer.Errors.IncompatibleHwSwVersion copy$default(
            ProductionContainer.Errors.IncompatibleHwSwVersion var0, String var1, int var2, Object var3
         ) {
            if ((var2 & 1) != 0) {
               var1 = var0.actualVersion;
            }

            return var0.copy(var1);
         }

         @NotNull
         @Override
         public String toString() {
            return "IncompatibleHwSwVersion(actualVersion=" + this.actualVersion + ")";
         }

         @Override
         public int hashCode() {
            return this.actualVersion == null ? 0 : this.actualVersion.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ProductionContainer.Errors.IncompatibleHwSwVersion var2)
                  ? false
                  : Intrinsics.areEqual(this.actualVersion, var2.actualVersion);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$InvalidContainerData;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class InvalidContainerData extends ProductionContainer.Errors {
         @NotNull
         public static final ProductionContainer.Errors.InvalidContainerData INSTANCE = new ProductionContainer.Errors.InvalidContainerData();

         private InvalidContainerData() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$MoreRecentSoftware;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors;",
               "actualVersion",
               "",
               "availableVersion",
               "(Ljava/lang/String;Ljava/lang/String;)V",
               "getActualVersion",
               "()Ljava/lang/String;",
               "getAvailableVersion",
               "component1",
               "component2",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "domain-framework"
         }
      )
      public static final class MoreRecentSoftware extends ProductionContainer.Errors {
         @Nullable
         private final String actualVersion;
         @Nullable
         private final String availableVersion;

         public MoreRecentSoftware(@Nullable String actualVersion, @Nullable String availableVersion) {
            super(null);
            this.actualVersion = actualVersion;
            this.availableVersion = availableVersion;
         }

         @Nullable
         public final String getActualVersion() {
            return this.actualVersion;
         }

         @Nullable
         public final String getAvailableVersion() {
            return this.availableVersion;
         }

         @Nullable
         public final String component1() {
            return this.actualVersion;
         }

         @Nullable
         public final String component2() {
            return this.availableVersion;
         }

         @NotNull
         public final ProductionContainer.Errors.MoreRecentSoftware copy(@Nullable String actualVersion, @Nullable String availableVersion) {
            return new ProductionContainer.Errors.MoreRecentSoftware(actualVersion, availableVersion);
         }

         public static ProductionContainer.Errors.MoreRecentSoftware copy$default(
            ProductionContainer.Errors.MoreRecentSoftware var0, String var1, String var2, int var3, Object var4
         ) {
            if ((var3 & 1) != 0) {
               var1 = var0.actualVersion;
            }

            if ((var3 & 2) != 0) {
               var2 = var0.availableVersion;
            }

            return var0.copy(var1, var2);
         }

         @NotNull
         @Override
         public String toString() {
            return "MoreRecentSoftware(actualVersion=" + this.actualVersion + ", availableVersion=" + this.availableVersion + ")";
         }

         @Override
         public int hashCode() {
            int result = this.actualVersion == null ? 0 : this.actualVersion.hashCode();
            return result * 31 + (this.availableVersion == null ? 0 : this.availableVersion.hashCode());
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else if (!(other instanceof ProductionContainer.Errors.MoreRecentSoftware var2)) {
               return false;
            } else {
               return !Intrinsics.areEqual(this.actualVersion, var2.actualVersion) ? false : Intrinsics.areEqual(this.availableVersion, var2.availableVersion);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$MoreThanOneFileFound;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors;",
               "availableHwSwVersions",
               "",
               "",
               "(Ljava/util/List;)V",
               "getAvailableHwSwVersions",
               "()Ljava/util/List;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "domain-framework"
         }
      )
      public static final class MoreThanOneFileFound extends ProductionContainer.Errors {
         @NotNull
         private final List<String> availableHwSwVersions;

         public MoreThanOneFileFound(@NotNull List<String> availableHwSwVersions) {
            super(null);
            Intrinsics.checkNotNullParameter(availableHwSwVersions, "availableHwSwVersions");
            this.availableHwSwVersions = availableHwSwVersions;
         }

         @NotNull
         public final List<String> getAvailableHwSwVersions() {
            return this.availableHwSwVersions;
         }

         @NotNull
         public final List<String> component1() {
            return this.availableHwSwVersions;
         }

         @NotNull
         public final ProductionContainer.Errors.MoreThanOneFileFound copy(@NotNull List<String> availableHwSwVersions) {
            Intrinsics.checkNotNullParameter(availableHwSwVersions, "availableHwSwVersions");
            return new ProductionContainer.Errors.MoreThanOneFileFound(availableHwSwVersions);
         }

         public static ProductionContainer.Errors.MoreThanOneFileFound copy$default(
            ProductionContainer.Errors.MoreThanOneFileFound var0, List var1, int var2, Object var3
         ) {
            if ((var2 & 1) != 0) {
               var1 = var0.availableHwSwVersions;
            }

            return var0.copy(var1);
         }

         @NotNull
         @Override
         public String toString() {
            return "MoreThanOneFileFound(availableHwSwVersions=" + this.availableHwSwVersions + ")";
         }

         @Override
         public int hashCode() {
            return this.availableHwSwVersions.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ProductionContainer.Errors.MoreThanOneFileFound var2)
                  ? false
                  : Intrinsics.areEqual(this.availableHwSwVersions, var2.availableHwSwVersions);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$NoContainerData;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class NoContainerData extends ProductionContainer.Errors {
         @NotNull
         public static final ProductionContainer.Errors.NoContainerData INSTANCE = new ProductionContainer.Errors.NoContainerData();

         private NoContainerData() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$NoFirmwareEntryFoundForHwSwVersion;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors;",
               "availableHwSwVersions",
               "",
               "",
               "(Ljava/util/List;)V",
               "getAvailableHwSwVersions",
               "()Ljava/util/List;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "domain-framework"
         }
      )
      public static final class NoFirmwareEntryFoundForHwSwVersion extends ProductionContainer.Errors {
         @NotNull
         private final List<String> availableHwSwVersions;

         public NoFirmwareEntryFoundForHwSwVersion(@NotNull List<String> availableHwSwVersions) {
            super(null);
            Intrinsics.checkNotNullParameter(availableHwSwVersions, "availableHwSwVersions");
            this.availableHwSwVersions = availableHwSwVersions;
         }

         @NotNull
         public final List<String> getAvailableHwSwVersions() {
            return this.availableHwSwVersions;
         }

         @NotNull
         public final List<String> component1() {
            return this.availableHwSwVersions;
         }

         @NotNull
         public final ProductionContainer.Errors.NoFirmwareEntryFoundForHwSwVersion copy(@NotNull List<String> availableHwSwVersions) {
            Intrinsics.checkNotNullParameter(availableHwSwVersions, "availableHwSwVersions");
            return new ProductionContainer.Errors.NoFirmwareEntryFoundForHwSwVersion(availableHwSwVersions);
         }

         public static ProductionContainer.Errors.NoFirmwareEntryFoundForHwSwVersion copy$default(
            ProductionContainer.Errors.NoFirmwareEntryFoundForHwSwVersion var0, List var1, int var2, Object var3
         ) {
            if ((var2 & 1) != 0) {
               var1 = var0.availableHwSwVersions;
            }

            return var0.copy(var1);
         }

         @NotNull
         @Override
         public String toString() {
            return "NoFirmwareEntryFoundForHwSwVersion(availableHwSwVersions=" + this.availableHwSwVersions + ")";
         }

         @Override
         public int hashCode() {
            return this.availableHwSwVersions.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ProductionContainer.Errors.NoFirmwareEntryFoundForHwSwVersion var2)
                  ? false
                  : Intrinsics.areEqual(this.availableHwSwVersions, var2.availableHwSwVersions);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors$NoFirmwareEntryFoundForProductCode;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class NoFirmwareEntryFoundForProductCode extends ProductionContainer.Errors {
         @NotNull
         public static final ProductionContainer.Errors.NoFirmwareEntryFoundForProductCode INSTANCE = new ProductionContainer.Errors.NoFirmwareEntryFoundForProductCode();

         private NoFirmwareEntryFoundForProductCode() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\r\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\r\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"\u00a8\u0006#",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
            "ArgType",
            "RetType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "DeleteProductionContainer",
            "ExportConfigurations",
            "FindProductionContainer",
            "GetAbsConfigData",
            "GetBootloaderData",
            "GetFirmwareData",
            "GetProductionContainerData",
            "GetResourcesForComponent",
            "GetResourcesInContainer",
            "ImportParsedProductionContainer",
            "ImportProductionContainerDirect",
            "LoadProductionContainer",
            "ParseContainer",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$DeleteProductionContainer;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$ExportConfigurations;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$FindProductionContainer;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$GetAbsConfigData;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$GetBootloaderData;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$GetFirmwareData;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$GetProductionContainerData;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$GetResourcesForComponent;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$GetResourcesInContainer;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$ImportParsedProductionContainer;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$ImportProductionContainerDirect;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$LoadProductionContainer;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$ParseContainer;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<ArgType, RetType>
      extends Method<ArgType, RetType>
      permits ProductionContainer.Methods.DeleteProductionContainer,
      ProductionContainer.Methods.ExportConfigurations,
      ProductionContainer.Methods.FindProductionContainer,
      ProductionContainer.Methods.GetAbsConfigData,
      ProductionContainer.Methods.GetBootloaderData,
      ProductionContainer.Methods.GetFirmwareData,
      ProductionContainer.Methods.GetProductionContainerData,
      ProductionContainer.Methods.GetResourcesForComponent,
      ProductionContainer.Methods.GetResourcesInContainer,
      ProductionContainer.Methods.ImportParsedProductionContainer,
      ProductionContainer.Methods.ImportProductionContainerDirect,
      ProductionContainer.Methods.LoadProductionContainer,
      ProductionContainer.Methods.ParseContainer {
      @NotNull
      private final URI baseAddress = ProductionContainer.INSTANCE.getAddress();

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
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$DeleteProductionContainer;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
               "",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class DeleteProductionContainer extends ProductionContainer.Methods<Long, Unit> {
         @NotNull
         public static final ProductionContainer.Methods.DeleteProductionContainer INSTANCE = new ProductionContainer.Methods.DeleteProductionContainer();

         private DeleteProductionContainer() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002&\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0002\u0012\u0004\u0012\u00020\u00070\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$ExportConfigurations;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
               "Lkotlin/Triple;",
               "Ljava/nio/file/Path;",
               "",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class ExportConfigurations
         extends ProductionContainer.Methods<Triple<? extends Path, ? extends Long, ? extends List<? extends ConfigurationData>>, Unit> {
         @NotNull
         public static final ProductionContainer.Methods.ExportConfigurations INSTANCE = new ProductionContainer.Methods.ExportConfigurations();

         private ExportConfigurations() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$FindProductionContainer;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
               "Lkotlin/Pair;",
               "",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class FindProductionContainer extends ProductionContainer.Methods<Pair<? extends String, ? extends String>, Long> {
         @NotNull
         public static final ProductionContainer.Methods.FindProductionContainer INSTANCE = new ProductionContainer.Methods.FindProductionContainer();

         private FindProductionContainer() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$GetAbsConfigData;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/abs/AbsConfigData;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetAbsConfigData extends ProductionContainer.Methods<Long, AbsConfigData> {
         @NotNull
         public static final ProductionContainer.Methods.GetAbsConfigData INSTANCE = new ProductionContainer.Methods.GetAbsConfigData();

         private GetAbsConfigData() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$GetBootloaderData;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
               "Lkotlin/Pair;",
               "",
               "",
               "Ljava/util/stream/Stream;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Bootloader;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetBootloaderData extends ProductionContainer.Methods<Pair<? extends Long, ? extends String>, Stream<Bootloader>> {
         @NotNull
         public static final ProductionContainer.Methods.GetBootloaderData INSTANCE = new ProductionContainer.Methods.GetBootloaderData();

         private GetBootloaderData() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$GetFirmwareData;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
               "Lkotlin/Pair;",
               "",
               "",
               "Ljava/util/stream/Stream;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Firmware;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetFirmwareData extends ProductionContainer.Methods<Pair<? extends Long, ? extends String>, Stream<Firmware>> {
         @NotNull
         public static final ProductionContainer.Methods.GetFirmwareData INSTANCE = new ProductionContainer.Methods.GetFirmwareData();

         private GetFirmwareData() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$GetProductionContainerData;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetProductionContainerData extends ProductionContainer.Methods<Long, ProductionContainerData> {
         @NotNull
         public static final ProductionContainer.Methods.GetProductionContainerData INSTANCE = new ProductionContainer.Methods.GetProductionContainerData();

         private GetProductionContainerData() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$GetResourcesForComponent;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
               "Lkotlin/Pair;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ComponentResources;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetResourcesForComponent
         extends ProductionContainer.Methods<Pair<? extends Long, ? extends IdentificationData>, ProductionContainer.ComponentResources> {
         @NotNull
         public static final ProductionContainer.Methods.GetResourcesForComponent INSTANCE = new ProductionContainer.Methods.GetResourcesForComponent();

         private GetResourcesForComponent() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$GetResourcesInContainer;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
               "",
               "Ljava/util/stream/Stream;",
               "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetResourcesInContainer extends ProductionContainer.Methods<Long, Stream<Resource>> {
         @NotNull
         public static final ProductionContainer.Methods.GetResourcesInContainer INSTANCE = new ProductionContainer.Methods.GetResourcesInContainer();

         private GetResourcesInContainer() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$ImportParsedProductionContainer;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
               "Lkotlin/Pair;",
               "Ljava/nio/file/Path;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ProductionContainerRepr;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class ImportParsedProductionContainer
         extends ProductionContainer.Methods<Pair<? extends Path, ? extends ProductionContainer.ProductionContainerRepr>, Long> {
         @NotNull
         public static final ProductionContainer.Methods.ImportParsedProductionContainer INSTANCE = new ProductionContainer.Methods.ImportParsedProductionContainer();

         private ImportParsedProductionContainer() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$ImportProductionContainerDirect;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
               "Lkotlin/Pair;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerFile;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ProductionContainerRepr;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class ImportProductionContainerDirect
         extends ProductionContainer.Methods<Pair<? extends ProductionContainerFile, ? extends ProductionContainer.ProductionContainerRepr>, Long> {
         @NotNull
         public static final ProductionContainer.Methods.ImportProductionContainerDirect INSTANCE = new ProductionContainer.Methods.ImportProductionContainerDirect();

         private ImportProductionContainerDirect() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$LoadProductionContainer;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class LoadProductionContainer extends ProductionContainer.Methods<ProductionContainerData, Unit> {
         @NotNull
         public static final ProductionContainer.Methods.LoadProductionContainer INSTANCE = new ProductionContainer.Methods.LoadProductionContainer();

         private LoadProductionContainer() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods$ParseContainer;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$Methods;",
               "Ljava/nio/file/Path;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ProductionContainerRepr;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ParseContainer extends ProductionContainer.Methods<Path, ProductionContainer.ProductionContainerRepr> {
         @NotNull
         public static final ProductionContainer.Methods.ParseContainer INSTANCE = new ProductionContainer.Methods.ParseContainer();

         private ParseContainer() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ProductionContainerRepr;",
            "",
            "data",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
            "absData",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/abs/AbsConfigData;",
            "configs",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/abs/AbsConfigData;Ljava/util/List;)V",
            "getAbsData",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/abs/AbsConfigData;",
            "getConfigs",
            "()Ljava/util/List;",
            "getData",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
            "component1",
            "component2",
            "component3",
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
   public static final class ProductionContainerRepr {
      @NotNull
      private final ProductionContainerData data;
      @NotNull
      private final AbsConfigData absData;
      @NotNull
      private final List<ConfigurationData> configs;

      public ProductionContainerRepr(@NotNull ProductionContainerData data, @NotNull AbsConfigData absData, @NotNull List<? extends ConfigurationData> configs) {
         super();
         Intrinsics.checkNotNullParameter(data, "data");
         Intrinsics.checkNotNullParameter(absData, "absData");
         Intrinsics.checkNotNullParameter(configs, "configs");
         this.data = data;
         this.absData = absData;
         this.configs = (List)configs;
      }

      @NotNull
      public final ProductionContainerData getData() {
         return this.data;
      }

      @NotNull
      public final AbsConfigData getAbsData() {
         return this.absData;
      }

      @NotNull
      public final List<ConfigurationData> getConfigs() {
         return this.configs;
      }

      @NotNull
      public final ProductionContainerData component1() {
         return this.data;
      }

      @NotNull
      public final AbsConfigData component2() {
         return this.absData;
      }

      @NotNull
      public final List<ConfigurationData> component3() {
         return this.configs;
      }

      @NotNull
      public final ProductionContainer.ProductionContainerRepr copy(
         @NotNull ProductionContainerData data, @NotNull AbsConfigData absData, @NotNull List<? extends ConfigurationData> configs
      ) {
         Intrinsics.checkNotNullParameter(data, "data");
         Intrinsics.checkNotNullParameter(absData, "absData");
         Intrinsics.checkNotNullParameter(configs, "configs");
         return new ProductionContainer.ProductionContainerRepr(data, absData, configs);
      }

      public static ProductionContainer.ProductionContainerRepr copy$default(
         ProductionContainer.ProductionContainerRepr var0, ProductionContainerData var1, AbsConfigData var2, List var3, int var4, Object var5
      ) {
         if ((var4 & 1) != 0) {
            var1 = var0.data;
         }

         if ((var4 & 2) != 0) {
            var2 = var0.absData;
         }

         if ((var4 & 4) != 0) {
            var3 = var0.configs;
         }

         return var0.copy(var1, var2, var3);
      }

      @NotNull
      @Override
      public String toString() {
         return "ProductionContainerRepr(data=" + this.data + ", absData=" + this.absData + ", configs=" + this.configs + ")";
      }

      @Override
      public int hashCode() {
         int result = this.data.hashCode();
         result = result * 31 + this.absData.hashCode();
         return result * 31 + this.configs.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ProductionContainer.ProductionContainerRepr var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.data, var2.data)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.absData, var2.absData) ? false : Intrinsics.areEqual(this.configs, var2.configs);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0000H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u000e\u001a\u00020\u0006H\u00c6\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0017J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00028\u0000\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u001a",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$WithResource;",
            "T",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;",
            "",
            "self",
            "resource",
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;Lcom/bosch/ebike/diagnostic/common/common/file/Resource;)V",
            "getResource",
            "()Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
            "getSelf",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;",
            "component1",
            "component2",
            "copy",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;Lcom/bosch/ebike/diagnostic/common/common/file/Resource;)Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$WithResource;",
            "equals",
            "",
            "other",
            "hashCode",
            "",
            "toPair",
            "Lkotlin/Pair;",
            "toString",
            "",
            "domain-framework"
      }
   )
   public static final class WithResource<T extends HasPath> {
      @NotNull
      private final T self;
      @NotNull
      private final Resource resource;

      public WithResource(@NotNull T self, @NotNull Resource resource) {
         super();
         Intrinsics.checkNotNullParameter(self, "self");
         Intrinsics.checkNotNullParameter(resource, "resource");
         this.self = (T)self;
         this.resource = resource;
      }

      @NotNull
      public final T getSelf() {
         return this.self;
      }

      @NotNull
      public final Resource getResource() {
         return this.resource;
      }

      @NotNull
      public final Pair<T, Resource> toPair() {
         return new Pair<>(this.self, this.resource);
      }

      @NotNull
      public final T component1() {
         return this.self;
      }

      @NotNull
      public final Resource component2() {
         return this.resource;
      }

      @NotNull
      public final ProductionContainer.WithResource<T> copy(@NotNull T self, @NotNull Resource resource) {
         Intrinsics.checkNotNullParameter(self, "self");
         Intrinsics.checkNotNullParameter(resource, "resource");
         return new ProductionContainer.WithResource<>((T)self, resource);
      }

      public static ProductionContainer.WithResource copy$default(ProductionContainer.WithResource var0, HasPath var1, Resource var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.self;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.resource;
         }

         return var0.copy(var1, var2);
      }

      @NotNull
      @Override
      public String toString() {
         return "WithResource(self=" + this.self + ", resource=" + this.resource + ")";
      }

      @Override
      public int hashCode() {
         int result = this.self.hashCode();
         return result * 31 + this.resource.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ProductionContainer.WithResource var2)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.self, var2.self) ? false : Intrinsics.areEqual(this.resource, var2.resource);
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
