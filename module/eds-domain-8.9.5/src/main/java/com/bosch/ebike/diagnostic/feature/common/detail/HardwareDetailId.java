package com.bosch.ebike.diagnostic.feature.common.detail;

import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
         "T",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/NamedDetailId;",
         "()V",
         "BootloaderSoftwareVersion",
         "HardwareSoftwareVersion",
         "HardwareVersion",
         "ManufacturingDate",
         "PartNumber",
         "ProductCode",
         "SerialNumber",
         "SoftwareVersion",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$BootloaderSoftwareVersion;",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$HardwareSoftwareVersion;",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$HardwareVersion;",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$ManufacturingDate;",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$PartNumber;",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$ProductCode;",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$SerialNumber;",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$SoftwareVersion;",
         "eds-domain"
   }
)
public abstract sealed class HardwareDetailId<T>
   implements NamedDetailId
   permits HardwareDetailId.BootloaderSoftwareVersion,
   HardwareDetailId.HardwareSoftwareVersion,
   HardwareDetailId.HardwareVersion,
   HardwareDetailId.ManufacturingDate,
   HardwareDetailId.PartNumber,
   HardwareDetailId.ProductCode,
   HardwareDetailId.SerialNumber,
   HardwareDetailId.SoftwareVersion {
   private HardwareDetailId() {
   }

   @NotNull
   @Override
   public String getName() {
      return NamedDetailId.DefaultImpls.getName(this);
   }

   public HardwareDetailId(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$BootloaderSoftwareVersion;",
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
            "Lcom/vdurmont/semver4j/Semver;",
            "()V",
            "eds-domain"
      }
   )
   public static final class BootloaderSoftwareVersion extends HardwareDetailId<Semver> {
      @NotNull
      public static final HardwareDetailId.BootloaderSoftwareVersion INSTANCE = new HardwareDetailId.BootloaderSoftwareVersion();

      private BootloaderSoftwareVersion() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$HardwareSoftwareVersion;",
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
            "Lcom/vdurmont/semver4j/Semver;",
            "()V",
            "eds-domain"
      }
   )
   public static final class HardwareSoftwareVersion extends HardwareDetailId<Semver> {
      @NotNull
      public static final HardwareDetailId.HardwareSoftwareVersion INSTANCE = new HardwareDetailId.HardwareSoftwareVersion();

      private HardwareSoftwareVersion() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$HardwareVersion;",
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
            "Lcom/vdurmont/semver4j/Semver;",
            "()V",
            "eds-domain"
      }
   )
   public static final class HardwareVersion extends HardwareDetailId<Semver> {
      @NotNull
      public static final HardwareDetailId.HardwareVersion INSTANCE = new HardwareDetailId.HardwareVersion();

      private HardwareVersion() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$ManufacturingDate;",
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
            "",
            "()V",
            "eds-domain"
      }
   )
   public static final class ManufacturingDate extends HardwareDetailId<String> {
      @NotNull
      public static final HardwareDetailId.ManufacturingDate INSTANCE = new HardwareDetailId.ManufacturingDate();

      private ManufacturingDate() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$PartNumber;",
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
            "",
            "()V",
            "eds-domain"
      }
   )
   public static final class PartNumber extends HardwareDetailId<String> {
      @NotNull
      public static final HardwareDetailId.PartNumber INSTANCE = new HardwareDetailId.PartNumber();

      private PartNumber() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$ProductCode;",
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
            "",
            "()V",
            "eds-domain"
      }
   )
   public static final class ProductCode extends HardwareDetailId<String> {
      @NotNull
      public static final HardwareDetailId.ProductCode INSTANCE = new HardwareDetailId.ProductCode();

      private ProductCode() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$SerialNumber;",
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
            "",
            "()V",
            "eds-domain"
      }
   )
   public static final class SerialNumber extends HardwareDetailId<String> {
      @NotNull
      public static final HardwareDetailId.SerialNumber INSTANCE = new HardwareDetailId.SerialNumber();

      private SerialNumber() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId$SoftwareVersion;",
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
            "Lcom/vdurmont/semver4j/Semver;",
            "()V",
            "eds-domain"
      }
   )
   public static final class SoftwareVersion extends HardwareDetailId<Semver> {
      @NotNull
      public static final HardwareDetailId.SoftwareVersion INSTANCE = new HardwareDetailId.SoftwareVersion();

      private SoftwareVersion() {
         super(null);
      }
   }
}
