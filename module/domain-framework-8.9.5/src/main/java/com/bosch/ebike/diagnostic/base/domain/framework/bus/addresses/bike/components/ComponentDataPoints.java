package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.VersionInfo;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.WritableDataPoint;
import com.vdurmont.semver4j.Semver;
import java.net.URI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\tR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0017X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\t\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints;",
         "c",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;)V",
         "BootloaderSoftwareVersion",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
         "Lcom/vdurmont/semver4j/Semver;",
         "getBootloaderSoftwareVersion",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
         "BootloaderUpdateAvailable",
         "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/VersionInfo;",
         "getBootloaderUpdateAvailable",
         "()Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
         "HardwareSoftwareVersion",
         "getHardwareSoftwareVersion",
         "HardwareVersion",
         "getHardwareVersion",
         "IsSampleSoftware",
         "",
         "getIsSampleSoftware",
         "Issues",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
         "getIssues",
         "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "IssuesReadOut",
         "getIssuesReadOut",
         "SoftwareUpdateAvailable",
         "getSoftwareUpdateAvailable",
         "SoftwareVersion",
         "getSoftwareVersion",
         "domain-framework"
   }
)
public class ComponentDataPoints extends ProductDataPoints {
   @NotNull
   private final BikeDataPoint<Semver> SoftwareVersion;
   @NotNull
   private final BikeDataPoint<Semver> HardwareSoftwareVersion;
   @NotNull
   private final BikeDataPoint<Semver> HardwareVersion;
   @NotNull
   private final BikeDataPoint<Semver> BootloaderSoftwareVersion;
   @NotNull
   private final BikeDataPoint<Boolean> IsSampleSoftware;
   @NotNull
   private final WritableDataPoint<VersionInfo> SoftwareUpdateAvailable;
   @NotNull
   private final WritableDataPoint<VersionInfo> BootloaderUpdateAvailable;
   @NotNull
   private final DataPoint<List<BikeComponentIssue>> Issues;
   @NotNull
   private final DataPoint<Boolean> IssuesReadOut;

   public ComponentDataPoints(@NotNull Component c) {
      super(c);
      Intrinsics.checkNotNullParameter(c, "c");
      this.SoftwareVersion = new ComponentDataPoints.SoftwareVersion$1(c);
      this.HardwareSoftwareVersion = new ComponentDataPoints.HardwareSoftwareVersion$1(c);
      this.HardwareVersion = new ComponentDataPoints.HardwareVersion$1(c);
      this.BootloaderSoftwareVersion = new ComponentDataPoints.BootloaderSoftwareVersion$1(c);
      this.IsSampleSoftware = new ComponentDataPoints.IsSampleSoftware$1(c);
      this.SoftwareUpdateAvailable = new ComponentDataPoints.SoftwareUpdateAvailable$1(c);
      this.BootloaderUpdateAvailable = new ComponentDataPoints.BootloaderUpdateAvailable$1(c);
      this.Issues = (DataPoint)(new ComponentDataPoints.Issues$1(c));
      this.IssuesReadOut = new ComponentDataPoints.IssuesReadOut$1(c);
   }

   @NotNull
   public BikeDataPoint<Semver> getSoftwareVersion() {
      return this.SoftwareVersion;
   }

   @NotNull
   public BikeDataPoint<Semver> getHardwareSoftwareVersion() {
      return this.HardwareSoftwareVersion;
   }

   @NotNull
   public BikeDataPoint<Semver> getHardwareVersion() {
      return this.HardwareVersion;
   }

   @NotNull
   public BikeDataPoint<Semver> getBootloaderSoftwareVersion() {
      return this.BootloaderSoftwareVersion;
   }

   @NotNull
   public BikeDataPoint<Boolean> getIsSampleSoftware() {
      return this.IsSampleSoftware;
   }

   @NotNull
   public WritableDataPoint<VersionInfo> getSoftwareUpdateAvailable() {
      return this.SoftwareUpdateAvailable;
   }

   @NotNull
   public WritableDataPoint<VersionInfo> getBootloaderUpdateAvailable() {
      return this.BootloaderUpdateAvailable;
   }

   @NotNull
   public DataPoint<List<BikeComponentIssue>> getIssues() {
      return this.Issues;
   }

   @NotNull
   public DataPoint<Boolean> getIssuesReadOut() {
      return this.IssuesReadOut;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints$BootloaderSoftwareVersion$1",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
            "Lcom/vdurmont/semver4j/Semver;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class BootloaderSoftwareVersion$1 extends BikeDataPoint<Semver> {
      private final URI baseAddress;

      BootloaderSoftwareVersion$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("BootloaderSoftwareVersion/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints$BootloaderUpdateAvailable$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/VersionInfo;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class BootloaderUpdateAvailable$1 extends WritableDataPoint<VersionInfo> {
      private final URI baseAddress;

      BootloaderUpdateAvailable$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("BootloaderUpdateAvailable/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints$HardwareSoftwareVersion$1",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
            "Lcom/vdurmont/semver4j/Semver;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class HardwareSoftwareVersion$1 extends BikeDataPoint<Semver> {
      private final URI baseAddress;

      HardwareSoftwareVersion$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("HardwareSoftwareVersion/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints$HardwareVersion$1",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
            "Lcom/vdurmont/semver4j/Semver;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class HardwareVersion$1 extends BikeDataPoint<Semver> {
      private final URI baseAddress;

      HardwareVersion$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("HardwareVersion/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints$IsSampleSoftware$1",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
            "",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class IsSampleSoftware$1 extends BikeDataPoint<Boolean> {
      private final URI baseAddress;

      IsSampleSoftware$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("IsSampleSoftware/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints$Issues$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class Issues$1 extends DataPoint<List<? extends BikeComponentIssue>> {
      private final URI baseAddress;

      Issues$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("Issues/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints$IssuesReadOut$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class IssuesReadOut$1 extends DataPoint<Boolean> {
      private final URI baseAddress;

      IssuesReadOut$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("IssuesReadOut/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints$SoftwareUpdateAvailable$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/VersionInfo;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class SoftwareUpdateAvailable$1 extends WritableDataPoint<VersionInfo> {
      private final URI baseAddress;

      SoftwareUpdateAvailable$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("SoftwareUpdateAvailable/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints$SoftwareVersion$1",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
            "Lcom/vdurmont/semver4j/Semver;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class SoftwareVersion$1 extends BikeDataPoint<Semver> {
      private final URI baseAddress;

      SoftwareVersion$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("SoftwareVersion/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }
}
