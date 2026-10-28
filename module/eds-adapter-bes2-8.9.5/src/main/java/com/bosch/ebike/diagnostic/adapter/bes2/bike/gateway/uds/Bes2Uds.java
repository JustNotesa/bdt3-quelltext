package com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds;

import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsSpeedCounter;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsWssTestData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduAbsVariantData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightOutput;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightSwitching;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduRearWheelCircumferenceData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Bui330FlashState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDateDisplayMode;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDateTime;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDistanceUnit;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiLanguage;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiPurionBatteryChargeState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiTimeDisplayMode;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2CanBaudRate;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2GearboxType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2LockStatus;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ModelYear;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2VendorId;
import com.fasterxml.jackson.core.type.TypeReference;
import com.vdurmont.semver4j.Semver;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\t",
   d2 = {"Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds;", "", "()V", "BAS", "BBP", "BBP1", "BBP2", "BDU", "BUI", "eds-adapter-bes2"}
)
public final class Bes2Uds {
   @NotNull
   public static final Bes2Uds INSTANCE = new Bes2Uds();

   private Bes2Uds() {
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0007R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0014\u0010 \u001a\u00020!X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0007R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020!0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0007R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020!0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0007R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\fR \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\fR\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0007R\u0017\u00101\u001a\b\u0012\u0004\u0012\u0002020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007R\u0017\u00106\u001a\b\u0012\u0004\u0012\u0002020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0007R\u0017\u00108\u001a\b\u0012\u0004\u0012\u0002090\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006;",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BAS;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "()V",
            "absVariant",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduAbsVariantData;",
            "getAbsVariant",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
            "checkMemory",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$CallableDp;",
            "",
            "getCheckMemory",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$CallableDp;",
            "componentType",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "getComponentType",
            "disableRxAndTx",
            "",
            "getDisableRxAndTx",
            "enableRxAndTx",
            "getEnableRxAndTx",
            "eraseMemory",
            "getEraseMemory",
            "eventCounterSpeed",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSpeedCounter;",
            "getEventCounterSpeed",
            "hardwareVersion",
            "Lcom/vdurmont/semver4j/Semver;",
            "getHardwareVersion",
            "manufacturingDate",
            "Ljava/time/LocalDate;",
            "getManufacturingDate",
            "name",
            "",
            "getName",
            "()Ljava/lang/String;",
            "numberOfSoftwareUpdates",
            "Lkotlin/UShort;",
            "getNumberOfSoftwareUpdates",
            "partNumberHydraulicUnit",
            "getPartNumberHydraulicUnit",
            "partNumberKit",
            "getPartNumberKit",
            "requestDownload",
            "getRequestDownload",
            "requestDownloadEncrypted",
            "getRequestDownloadEncrypted",
            "serialNumber",
            "getSerialNumber",
            "silaOffOccurred",
            "",
            "getSilaOffOccurred",
            "softwareVersion",
            "getSoftwareVersion",
            "wssMountingTestResult",
            "getWssMountingTestResult",
            "wssTestStatus",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsWssTestData;",
            "getWssTestStatus",
            "eds-adapter-bes2"
      }
   )
   public static final class BAS extends Bes2ComponentAddresses {
      @NotNull
      public static final Bes2Uds.BAS INSTANCE = new Bes2Uds.BAS();
      @NotNull
      private static final String name = "BAS";
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<LocalDate> manufacturingDate;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<String> partNumberKit;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<String> partNumberHydraulicUnit;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2ComponentType> componentType;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<byte[]> serialNumber;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Semver> hardwareVersion;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Semver> softwareVersion;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2AbsSpeedCounter> eventCounterSpeed;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Boolean> silaOffOccurred;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Boolean> wssMountingTestResult;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UShort> numberOfSoftwareUpdates;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2BduAbsVariantData> absVariant;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2AbsWssTestData> wssTestStatus;
      @NotNull
      private static final Bes2UdsDataPoint.CallableDp<Unit, Unit> enableRxAndTx;
      @NotNull
      private static final Bes2UdsDataPoint.CallableDp<Unit, Unit> disableRxAndTx;
      @NotNull
      private static final Bes2UdsDataPoint.CallableDp<byte[], Unit> eraseMemory;
      @NotNull
      private static final Bes2UdsDataPoint.CallableDp<byte[], byte[]> requestDownload;
      @NotNull
      private static final Bes2UdsDataPoint.CallableDp<byte[], byte[]> requestDownloadEncrypted;
      @NotNull
      private static final Bes2UdsDataPoint.CallableDp<byte[], byte[]> checkMemory;

      private BAS() {
         super((short)44, (short)45, null);
      }

      @NotNull
      @Override
      public String getName() {
         return name;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<LocalDate> getManufacturingDate() {
         return manufacturingDate;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<String> getPartNumberKit() {
         return partNumberKit;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<String> getPartNumberHydraulicUnit() {
         return partNumberHydraulicUnit;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<Bes2ComponentType> getComponentType() {
         return componentType;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<byte[]> getSerialNumber() {
         return serialNumber;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<Semver> getHardwareVersion() {
         return hardwareVersion;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<Semver> getSoftwareVersion() {
         return softwareVersion;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2AbsSpeedCounter> getEventCounterSpeed() {
         return eventCounterSpeed;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getSilaOffOccurred() {
         return silaOffOccurred;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getWssMountingTestResult() {
         return wssMountingTestResult;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UShort> getNumberOfSoftwareUpdates() {
         return numberOfSoftwareUpdates;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2BduAbsVariantData> getAbsVariant() {
         return absVariant;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2AbsWssTestData> getWssTestStatus() {
         return wssTestStatus;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.CallableDp<Unit, Unit> getEnableRxAndTx() {
         return enableRxAndTx;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.CallableDp<Unit, Unit> getDisableRxAndTx() {
         return disableRxAndTx;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.CallableDp<byte[], Unit> getEraseMemory() {
         return eraseMemory;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.CallableDp<byte[], byte[]> getRequestDownload() {
         return requestDownload;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.CallableDp<byte[], byte[]> getRequestDownloadEncrypted() {
         return requestDownloadEncrypted;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.CallableDp<byte[], byte[]> getCheckMemory() {
         return checkMemory;
      }

      static {
         Bes2UdsDataPoint.Companion this_$iv = Bes2UdsDataPoint.Companion;
         Bes2ComponentAddresses $this$CallableDp$iv = INSTANCE;
         String name$iv = "manufacturingDate";
         short address$iv = 153;
         Bes2UdsDataType type$iv = Bes2UdsDataType.ManufactureDate.INSTANCE;
         int $i$f$ReadableDp$DZ5xr6s = 0;
         int $i$f$jacksonTypeRef = 0;
         manufacturingDate = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2Uds$BAS$special$$inlined$ReadableDp$DZ5xr6s$1(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "partNumberKit";
         address$iv = 20498;
         type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         partNumberKit = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2Uds$BAS$special$$inlined$ReadableDp$DZ5xr6s$2(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "partNumberHydraulicUnit";
         address$iv = 20482;
         type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         partNumberHydraulicUnit = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2Uds$BAS$special$$inlined$ReadableDp$DZ5xr6s$3(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "componentType";
         short var64 = 55;
         type$iv = Bes2UdsDataType.ComponentType.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         componentType = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var64, type$iv, new Bes2Uds$BAS$special$$inlined$ReadableDp$DZ5xr6s$4(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "serialNumber";
         var64 = 20481;
         type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         serialNumber = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var64, type$iv, new Bes2Uds$BAS$special$$inlined$ReadableDp$DZ5xr6s$5(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "hardwareVersion";
         short var66 = 49;
         type$iv = Bes2UdsDataType.Version.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         hardwareVersion = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var66, type$iv, new Bes2Uds$BAS$special$$inlined$ReadableDp$DZ5xr6s$6(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "softwareVersion";
         var66 = (byte)53;
         type$iv = Bes2UdsDataType.Version.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         softwareVersion = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var66, type$iv, new Bes2Uds$BAS$special$$inlined$ReadableDp$DZ5xr6s$7(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "eventCounterSpeed";
         var66 = (byte)66;
         type$iv = Bes2UdsDataType.BasSpeedEventCounter.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         eventCounterSpeed = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var66, type$iv, new Bes2Uds$BAS$special$$inlined$ReadableDp$DZ5xr6s$8(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "silaOffOccurred";
         var66 = 4101;
         type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         silaOffOccurred = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var66, type$iv, new Bes2Uds$BAS$special$$inlined$ReadableDp$DZ5xr6s$9(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "wssMountingTestResult";
         var66 = 4100;
         type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         wssMountingTestResult = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var66, type$iv, new Bes2Uds$BAS$special$$inlined$ReadableDp$DZ5xr6s$10(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "numberOfSoftwareUpdates";
         var66 = 265;
         type$iv = Bes2UdsDataType.UdsUI16.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         numberOfSoftwareUpdates = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var66, type$iv, new Bes2Uds$BAS$special$$inlined$ReadableDp$DZ5xr6s$11(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "absVariant";
         var66 = 8208;
         type$iv = Bes2UdsDataType.BduAbsVariant.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         absVariant = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var66, type$iv, new Bes2Uds$BAS$special$$inlined$ReadableDp$DZ5xr6s$12(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "wssTestStatus";
         var66 = 8256;
         type$iv = Bes2UdsDataType.BasWssTestStatus.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         wssTestStatus = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var66, type$iv, new Bes2Uds$BAS$special$$inlined$ReadableDp$DZ5xr6s$13(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "enableRxAndTx";
         byte[] var74 = new byte[]{40, 0, 1};
         byte[] var75 = var74;
         type$iv = Bes2UdsDataType.Void.INSTANCE;
         Bes2UdsDataType var116 = Bes2UdsDataType.Void.INSTANCE;
         $i$f$jacksonTypeRef = 0;
         int $i$f$jacksonTypeRefx = 0;
         TypeReference var10006 = new Bes2Uds$BAS$special$$inlined$CallableDp$1();
         $i$f$jacksonTypeRefx = 0;
         enableRxAndTx = new Bes2UdsDataPoint.CallableDp<>(
            name$iv, $this$CallableDp$iv, var75, type$iv, var10006, var116, new Bes2Uds$BAS$special$$inlined$CallableDp$2(), 0, 128, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "disableRxAndTx";
         byte[] var76 = new byte[]{40, 3, 1};
         byte[] var77 = var76;
         type$iv = Bes2UdsDataType.Void.INSTANCE;
         Bes2UdsDataType var117 = Bes2UdsDataType.Void.INSTANCE;
         $i$f$jacksonTypeRef = 0;
         $i$f$jacksonTypeRefx = 0;
         var10006 = new Bes2Uds$BAS$special$$inlined$CallableDp$3();
         $i$f$jacksonTypeRefx = 0;
         disableRxAndTx = new Bes2UdsDataPoint.CallableDp<>(
            name$iv, $this$CallableDp$iv, var77, type$iv, var10006, var117, new Bes2Uds$BAS$special$$inlined$CallableDp$4(), 0, 128, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "eraseMemory";
         byte[] var78 = new byte[]{49, 1, -1, 0, 1, 1};
         byte[] var79 = var78;
         type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
         Bes2UdsDataType var118 = Bes2UdsDataType.Void.INSTANCE;
         $i$f$jacksonTypeRef = 0;
         $i$f$jacksonTypeRefx = 0;
         var10006 = new Bes2Uds$BAS$special$$inlined$CallableDp$5();
         $i$f$jacksonTypeRefx = 0;
         eraseMemory = new Bes2UdsDataPoint.CallableDp<>(
            name$iv, $this$CallableDp$iv, var79, type$iv, var10006, var118, new Bes2Uds$BAS$special$$inlined$CallableDp$6(), 0, 128, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "requestDownload";
         byte[] var80 = new byte[]{52, 0, 65, 1};
         byte[] var81 = var80;
         type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
         Bes2UdsDataType var119 = Bes2UdsDataType.UdsBytes.INSTANCE;
         $i$f$jacksonTypeRef = 0;
         $i$f$jacksonTypeRefx = 0;
         var10006 = new Bes2Uds$BAS$special$$inlined$CallableDp$7();
         $i$f$jacksonTypeRefx = 0;
         requestDownload = new Bes2UdsDataPoint.CallableDp<>(
            name$iv, $this$CallableDp$iv, var81, type$iv, var10006, var119, new Bes2Uds$BAS$special$$inlined$CallableDp$8(), 0, 128, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "requestDownloadEncrypted";
         byte[] var82 = new byte[]{52, 1, 65, 1};
         byte[] var83 = var82;
         type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
         Bes2UdsDataType var120 = Bes2UdsDataType.UdsBytes.INSTANCE;
         $i$f$jacksonTypeRef = 0;
         $i$f$jacksonTypeRefx = 0;
         var10006 = new Bes2Uds$BAS$special$$inlined$CallableDp$9();
         $i$f$jacksonTypeRefx = 0;
         requestDownloadEncrypted = new Bes2UdsDataPoint.CallableDp<>(
            name$iv, $this$CallableDp$iv, var83, type$iv, var10006, var120, new Bes2Uds$BAS$special$$inlined$CallableDp$10(), 0, 128, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "checkMemory";
         byte[] var84 = new byte[]{49, 1, 2, 2, 17, 1, 4};
         byte[] var85 = var84;
         type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
         Bes2UdsDataType var121 = Bes2UdsDataType.UdsBytes.INSTANCE;
         $i$f$jacksonTypeRef = 0;
         $i$f$jacksonTypeRefx = 0;
         var10006 = new Bes2Uds$BAS$special$$inlined$CallableDp$11();
         $i$f$jacksonTypeRefx = 0;
         checkMemory = new Bes2UdsDataPoint.CallableDp<>(
            name$iv, $this$CallableDp$iv, var85, type$iv, var10006, var121, new Bes2Uds$BAS$special$$inlined$CallableDp$12(), 0, 128, null
         );
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\nR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\nR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\nR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\nR\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\nR\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\nR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\nR\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0007\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\nR\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\nR\u001a\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0007\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\nR\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002040\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\nR\u0017\u00106\u001a\b\u0012\u0004\u0012\u0002040\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010\nR\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002040\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010\nR\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\nR\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010\nR\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010\nR\u0017\u0010@\u001a\b\u0012\u0004\u0012\u0002040\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010\nR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010\nR\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00190\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010\nR\u001d\u0010F\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020I0G\u00a2\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00190\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006N",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "txId",
            "",
            "rxId",
            "(SS)V",
            "batteryCode",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
            "",
            "getBatteryCode",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
            "batteryDeactivation",
            "",
            "getBatteryDeactivation",
            "bmsCellDebalanceThresholdVoltage",
            "",
            "getBmsCellDebalanceThresholdVoltage",
            "chargeCycleCountOff",
            "getChargeCycleCountOff",
            "chargeCycleCountOn",
            "getChargeCycleCountOn",
            "componentType",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "getComponentType",
            "externalStateOfCharge",
            "",
            "getExternalStateOfCharge",
            "hardwareVersion",
            "Lcom/vdurmont/semver4j/Semver;",
            "getHardwareVersion",
            "internalBatteryVoltage",
            "getInternalBatteryVoltage",
            "manufacturingDate",
            "Ljava/time/LocalDate;",
            "getManufacturingDate",
            "maxChargeCurrentMarketingValue",
            "getMaxChargeCurrentMarketingValue",
            "maxPackTemperatureKelvin",
            "getMaxPackTemperatureKelvin",
            "minCellVoltagePowerCycle",
            "getMinCellVoltagePowerCycle",
            "minPackTemperatureKelvin",
            "getMinPackTemperatureKelvin",
            "nominalMarketingEnergyValue",
            "Lkotlin/UShort;",
            "getNominalMarketingEnergyValue",
            "packTemperatureKelvin",
            "getPackTemperatureKelvin",
            "packThermalProtectionDuration",
            "Lkotlin/UInt;",
            "getPackThermalProtectionDuration",
            "partNumber",
            "",
            "getPartNumber",
            "partNumber12Digits",
            "getPartNumber12Digits",
            "productCode",
            "getProductCode",
            "providedChargeTotal",
            "getProvidedChargeTotal",
            "providedChargeTotalV2",
            "getProvidedChargeTotalV2",
            "serialNumber",
            "getSerialNumber",
            "serialNumberLabel",
            "getSerialNumberLabel",
            "softwareVersion",
            "getSoftwareVersion",
            "stateOfCharge",
            "getStateOfCharge",
            "statisticComponentCode",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$CallableDp;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/StatisticComponentCodeArgs;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/StatisticComponentCodeResult;",
            "getStatisticComponentCode",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$CallableDp;",
            "statisticComponentCodeBlockCount",
            "getStatisticComponentCodeBlockCount",
            "eds-adapter-bes2"
      }
   )
   public abstract static non-sealed class BBP extends Bes2ComponentAddresses {
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Bes2ComponentType> componentType;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<byte[]> serialNumber;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<String> serialNumberLabel;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<String> productCode;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<String> partNumber;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<String> partNumber12Digits;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Semver> hardwareVersion;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Semver> softwareVersion;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<LocalDate> manufacturingDate;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Double> chargeCycleCountOff;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Double> chargeCycleCountOn;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Double> maxPackTemperatureKelvin;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Double> minPackTemperatureKelvin;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<UInt> packThermalProtectionDuration;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<byte[]> batteryCode;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Double> providedChargeTotal;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Double> providedChargeTotalV2;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Double> internalBatteryVoltage;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Double> minCellVoltagePowerCycle;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Double> packTemperatureKelvin;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Byte> stateOfCharge;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Byte> externalStateOfCharge;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Boolean> batteryDeactivation;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Double> bmsCellDebalanceThresholdVoltage;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Double> maxChargeCurrentMarketingValue;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<Byte> statisticComponentCodeBlockCount;
      @NotNull
      private final Bes2UdsDataPoint.CallableDp<StatisticComponentCodeArgs, StatisticComponentCodeResult> statisticComponentCode;
      @NotNull
      private final Bes2UdsDataPoint.ReadableDp<UShort> nominalMarketingEnergyValue;

      public BBP(short txId, short rxId) {
         super(txId, rxId, null);
         Bes2UdsDataPoint.Companion this_$iv = Bes2UdsDataPoint.Companion;
         Bes2ComponentAddresses $this$ReadableDp_u2dDZ5xr6s$iv = this;
         String name$iv = "componentType";
         short address$iv = 289;
         Bes2UdsDataType type$iv = Bes2UdsDataType.ComponentType.INSTANCE;
         int $i$f$ReadableDp$DZ5xr6s = 0;
         int $i$f$jacksonTypeRef = 0;
         this.componentType = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$1(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "serialNumber";
         address$iv = 291;
         type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.serialNumber = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$2(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "serialNumberLabel";
         address$iv = 336;
         type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.serialNumberLabel = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$3(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "productCode";
         address$iv = 23420;
         type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.productCode = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$4(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "partNumber";
         address$iv = 290;
         type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.partNumber = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$5(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "partNumber12Digits";
         address$iv = -8574;
         type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.partNumber12Digits = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$6(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "hardwareVersion";
         address$iv = 260;
         type$iv = Bes2UdsDataType.Version.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.hardwareVersion = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$7(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "softwareVersion";
         address$iv = 259;
         type$iv = Bes2UdsDataType.Version.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.softwareVersion = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$8(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "manufacturingDate";
         address$iv = 288;
         type$iv = Bes2UdsDataType.ManufactureDate.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.manufacturingDate = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$9(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "chargeCycleCountOff";
         address$iv = 787;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.I16, 10);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.chargeCycleCountOff = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$10(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "chargeCycleCountOn";
         address$iv = 786;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.I16, 10);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.chargeCycleCountOn = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$11(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "maxPackTemperatureKelvin";
         address$iv = 546;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.I16, 100);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.maxPackTemperatureKelvin = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$12(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "minPackTemperatureKelvin";
         address$iv = 548;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.I16, 100);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.minPackTemperatureKelvin = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$13(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "packThermalProtectionDuration";
         address$iv = 559;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.packThermalProtectionDuration = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$14(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "batteryCode";
         address$iv = 637;
         type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.batteryCode = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$15(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "providedChargeTotal";
         address$iv = 789;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.I16, 10);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.providedChargeTotal = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$16(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "providedChargeTotalV2";
         address$iv = 793;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.I32, 10);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.providedChargeTotalV2 = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$17(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "internalBatteryVoltage";
         address$iv = 1043;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.U16, 1000);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.internalBatteryVoltage = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$18(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "minCellVoltagePowerCycle";
         address$iv = 1953;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.U8, 50);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.minCellVoltagePowerCycle = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$19(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "packTemperatureKelvin";
         address$iv = 1075;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.I16, 100);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.packTemperatureKelvin = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$20(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "stateOfCharge";
         address$iv = 1045;
         type$iv = Bes2UdsDataType.UdsI8.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.stateOfCharge = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$21(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "externalStateOfCharge";
         address$iv = 1296;
         type$iv = Bes2UdsDataType.UdsI8.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.externalStateOfCharge = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$22(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "batteryDeactivation";
         address$iv = 612;
         type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.batteryDeactivation = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$23(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "bmsCellDebalanceThresholdVoltage";
         address$iv = 528;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.I16, 1000);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.bmsCellDebalanceThresholdVoltage = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$24(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "maxChargeCurrentMarketingValue";
         address$iv = 16897;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.I32, 1000);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.maxChargeCurrentMarketingValue = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$25(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "statisticComponentCodeBlockCount";
         address$iv = 627;
         type$iv = Bes2UdsDataType.UdsI8.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         this.statisticComponentCodeBlockCount = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$26(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "statisticComponentCode";
         byte[] var118 = new byte[]{49, 1, 3, 62};
         byte[] var119 = var118;
         type$iv = Bes2UdsDataType.UdsStatisticComponentCodeArgs.INSTANCE;
         Bes2UdsDataType var173 = Bes2UdsDataType.UdsStatisticComponentCodeResult.INSTANCE;
         int $i$f$jacksonTypeRefx = 4;
         int $i$f$CallableDp = 0;
         int $i$f$jacksonTypeRefxx = 0;
         TypeReference var10007 = new Bes2Uds$BBP$special$$inlined$CallableDp$1();
         $i$f$jacksonTypeRefxx = 0;
         this.statisticComponentCode = new Bes2UdsDataPoint.CallableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, var119, type$iv, var10007, var173, new Bes2Uds$BBP$special$$inlined$CallableDp$2(), $i$f$jacksonTypeRefx
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableDp_u2dDZ5xr6s$iv = this;
         name$iv = "nominalMarketingEnergyValue";
         address$iv = 672;
         type$iv = Bes2UdsDataType.UdsUI16.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRefx = 0;
         this.nominalMarketingEnergyValue = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BBP$special$$inlined$ReadableDp$DZ5xr6s$27(), 0, 32, null
         );
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<Bes2ComponentType> getComponentType() {
         return this.componentType;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<byte[]> getSerialNumber() {
         return this.serialNumber;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<String> getSerialNumberLabel() {
         return this.serialNumberLabel;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<String> getProductCode() {
         return this.productCode;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<String> getPartNumber() {
         return this.partNumber;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<String> getPartNumber12Digits() {
         return this.partNumber12Digits;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<Semver> getHardwareVersion() {
         return this.hardwareVersion;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<Semver> getSoftwareVersion() {
         return this.softwareVersion;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<LocalDate> getManufacturingDate() {
         return this.manufacturingDate;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getChargeCycleCountOff() {
         return this.chargeCycleCountOff;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getChargeCycleCountOn() {
         return this.chargeCycleCountOn;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getMaxPackTemperatureKelvin() {
         return this.maxPackTemperatureKelvin;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getMinPackTemperatureKelvin() {
         return this.minPackTemperatureKelvin;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getPackThermalProtectionDuration() {
         return this.packThermalProtectionDuration;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<byte[]> getBatteryCode() {
         return this.batteryCode;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getProvidedChargeTotal() {
         return this.providedChargeTotal;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getProvidedChargeTotalV2() {
         return this.providedChargeTotalV2;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getInternalBatteryVoltage() {
         return this.internalBatteryVoltage;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getMinCellVoltagePowerCycle() {
         return this.minCellVoltagePowerCycle;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getPackTemperatureKelvin() {
         return this.packTemperatureKelvin;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Byte> getStateOfCharge() {
         return this.stateOfCharge;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Byte> getExternalStateOfCharge() {
         return this.externalStateOfCharge;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getBatteryDeactivation() {
         return this.batteryDeactivation;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getBmsCellDebalanceThresholdVoltage() {
         return this.bmsCellDebalanceThresholdVoltage;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getMaxChargeCurrentMarketingValue() {
         return this.maxChargeCurrentMarketingValue;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Byte> getStatisticComponentCodeBlockCount() {
         return this.statisticComponentCodeBlockCount;
      }

      @NotNull
      public final Bes2UdsDataPoint.CallableDp<StatisticComponentCodeArgs, StatisticComponentCodeResult> getStatisticComponentCode() {
         return this.statisticComponentCode;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UShort> getNominalMarketingEnergyValue() {
         return this.nominalMarketingEnergyValue;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP1;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP;",
            "()V",
            "name",
            "",
            "getName",
            "()Ljava/lang/String;",
            "eds-adapter-bes2"
      }
   )
   public static final class BBP1 extends Bes2Uds.BBP {
      @NotNull
      public static final Bes2Uds.BBP1 INSTANCE = new Bes2Uds.BBP1();
      @NotNull
      private static final String name = "BBP1";

      private BBP1() {
         super((short)34, (short)35);
      }

      @NotNull
      @Override
      public String getName() {
         return name;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP2;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP;",
            "()V",
            "name",
            "",
            "getName",
            "()Ljava/lang/String;",
            "eds-adapter-bes2"
      }
   )
   public static final class BBP2 extends Bes2Uds.BBP {
      @NotNull
      public static final Bes2Uds.BBP2 INSTANCE = new Bes2Uds.BBP2();
      @NotNull
      private static final String name = "BBP2";

      private BBP2() {
         super((short)36, (short)37);
      }

      @NotNull
      @Override
      public String getName() {
         return name;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u00c0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\u0013R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0007R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0007R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0007R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0007R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0007R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0007R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0007R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0007R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0007R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0007R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0007R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0007R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010\u0007R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0007R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020D0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0007R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010\u0007R\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020G0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0007R\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020G0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bL\u0010\u0007R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020G0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0007R\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020G0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bP\u0010\u0007R\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020G0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bR\u0010\u0007R\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020G0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bT\u0010\u0007R\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020G0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bV\u0010\u0007R \u0010W\u001a\b\u0012\u0004\u0012\u00020X0\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\u0013R \u0010[\u001a\b\u0012\u0004\u0012\u00020 0\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0007\"\u0004\b]\u0010\u0013R \u0010^\u001a\b\u0012\u0004\u0012\u00020 0\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\u0013R \u0010a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\u0013R \u0010d\u001a\b\u0012\u0004\u0012\u00020e0\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0007\"\u0004\bg\u0010\u0013R \u0010h\u001a\b\u0012\u0004\u0012\u00020X0\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0007\"\u0004\bj\u0010\u0013R \u0010k\u001a\b\u0012\u0004\u0012\u00020l0\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bm\u0010\u0007\"\u0004\bn\u0010\u0013R \u0010o\u001a\b\u0012\u0004\u0012\u00020p0\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0007\"\u0004\br\u0010\u0013R\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020X0\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bt\u0010\u0007R\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bv\u0010\u0007R\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bx\u0010\u0007R\u0017\u0010y\u001a\b\u0012\u0004\u0012\u00020z0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b{\u0010\u0007R\u0017\u0010|\u001a\b\u0012\u0004\u0012\u00020G0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b}\u0010\u0007R\u0017\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\u0007R\u001a\u0010\u0080\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010\u0007R\u0019\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010\u0007R\u001d\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u0004X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0007R\u0019\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020G0\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0089\u0001\u0010\u0007R\u0019\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020G0\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008b\u0001\u0010\u0007R\u0019\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020G0\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010\u0007R\u001a\u0010\u008e\u0001\u001a\t\u0012\u0005\u0012\u00030\u008f\u00010\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0090\u0001\u0010\u0007R\u0017\u0010\u0091\u0001\u001a\u00020\nX\u0096D\u00a2\u0006\n\n\u0000\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001c\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010\u0007R\u0019\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010\u0007R\u001a\u0010\u0098\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0007R\u0019\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009b\u0001\u0010\u0007R\u001c\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u0004X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009d\u0001\u0010\u0007R\u0019\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009f\u0001\u0010\u0007R\u0019\u0010\u00a0\u0001\u001a\b\u0012\u0004\u0012\u00020D0\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a1\u0001\u0010\u0007R\u001d\u0010\u00a2\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a3\u00010\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a4\u0001\u0010\u0007R\u001d\u0010\u00a5\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a3\u00010\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a6\u0001\u0010\u0007R\u001a\u0010\u00a7\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a8\u00010\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a9\u0001\u0010\u0007R\u001c\u0010\u00aa\u0001\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ab\u0001\u0010\u0007R#\u0010\u00ac\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u00ae\u0001\u0012\u0005\u0012\u00030\u00ae\u00010\u00ad\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00af\u0001\u0010\u00b0\u0001R\u001c\u0010\u00b1\u0001\u001a\b\u0012\u0004\u0012\u00020e0\u0004X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b2\u0001\u0010\u0007R\u0019\u0010\u00b3\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b4\u0001\u0010\u0007R\u001c\u0010\u00b5\u0001\u001a\b\u0012\u0004\u0012\u00020X0\u0004X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b6\u0001\u0010\u0007R\u001c\u0010\u00b7\u0001\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b8\u0001\u0010\u0007R\u001c\u0010\u00b9\u0001\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ba\u0001\u0010\u0007R\u0019\u0010\u00bb\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00bc\u0001\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u00bd\u0001",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BDU;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "()V",
            "absVariant",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduAbsVariantData;",
            "getAbsVariant",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
            "applicationIdIbd",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableWritableDp;",
            "",
            "getApplicationIdIbd",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableWritableDp;",
            "applicationIdOem",
            "getApplicationIdOem",
            "autoDownShiftActive",
            "",
            "getAutoDownShiftActive",
            "setAutoDownShiftActive",
            "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;)V",
            "autoGearEnable",
            "getAutoGearEnable",
            "setAutoGearEnable",
            "batteryLockNumber",
            "getBatteryLockNumber",
            "bikeType",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory;",
            "getBikeType",
            "componentType",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "getComponentType",
            "defaultStartGear",
            "",
            "getDefaultStartGear",
            "setDefaultStartGear",
            "detectedManipulationsCounter",
            "getDetectedManipulationsCounter",
            "disablerFunction",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2LockStatus;",
            "getDisablerFunction",
            "distanceInEcoMode",
            "Lkotlin/UInt;",
            "getDistanceInEcoMode",
            "distanceInSportOrEMtbMode",
            "getDistanceInSportOrEMtbMode",
            "distanceInTourMode",
            "getDistanceInTourMode",
            "distanceInTurboMode",
            "getDistanceInTurboMode",
            "distanceInUdam1",
            "getDistanceInUdam1",
            "distanceInUdam2",
            "getDistanceInUdam2",
            "distanceInUdam3",
            "getDistanceInUdam3",
            "distanceInUdam4",
            "getDistanceInUdam4",
            "distanceWithoutAssistance",
            "getDistanceWithoutAssistance",
            "driveOffEnabled",
            "getDriveOffEnabled",
            "eMtbModeEnabled",
            "getEMtbModeEnabled",
            "eepromApplicationId",
            "getEepromApplicationId",
            "eepromBikeType",
            "getEepromBikeType",
            "eepromProductLine",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
            "getEepromProductLine",
            "energyInEcoMode",
            "",
            "getEnergyInEcoMode",
            "energyInSportOrEMtbMode",
            "getEnergyInSportOrEMtbMode",
            "energyInTourMode",
            "getEnergyInTourMode",
            "energyInTurboMode",
            "getEnergyInTurboMode",
            "energyInUdam1",
            "getEnergyInUdam1",
            "energyInUdam2",
            "getEnergyInUdam2",
            "energyInUdam3",
            "getEnergyInUdam3",
            "energyInUdam4",
            "getEnergyInUdam4",
            "gearBoxHardwareVersion",
            "Lcom/vdurmont/semver4j/Semver;",
            "getGearBoxHardwareVersion",
            "setGearBoxHardwareVersion",
            "gearBoxNumberOfGears",
            "getGearBoxNumberOfGears",
            "setGearBoxNumberOfGears",
            "gearBoxProductId",
            "getGearBoxProductId",
            "setGearBoxProductId",
            "gearBoxPropertiesReceived",
            "getGearBoxPropertiesReceived",
            "setGearBoxPropertiesReceived",
            "gearBoxSerialNumber",
            "",
            "getGearBoxSerialNumber",
            "setGearBoxSerialNumber",
            "gearBoxSoftwareVersion",
            "getGearBoxSoftwareVersion",
            "setGearBoxSoftwareVersion",
            "gearBoxType",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2GearboxType;",
            "getGearBoxType",
            "setGearBoxType",
            "gearBoxVendorId",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2VendorId;",
            "getGearBoxVendorId",
            "setGearBoxVendorId",
            "hardwareVersion",
            "getHardwareVersion",
            "hppEnabled",
            "getHppEnabled",
            "lightConfigurable",
            "getLightConfigurable",
            "lightOutput",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;",
            "getLightOutput",
            "lightPower",
            "getLightPower",
            "lightSupported",
            "getLightSupported",
            "lightSwitching",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightSwitching;",
            "getLightSwitching",
            "manipulationDetected",
            "getManipulationDetected",
            "manufacturingDate",
            "Ljava/time/LocalDate;",
            "getManufacturingDate",
            "maxGearRatio",
            "getMaxGearRatio",
            "maxSpeedForAssistance",
            "getMaxSpeedForAssistance",
            "minGearRatio",
            "getMinGearRatio",
            "modelYear",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ModelYear;",
            "getModelYear",
            "name",
            "getName",
            "()Ljava/lang/String;",
            "odometer",
            "getOdometer",
            "oemBikeId",
            "getOemBikeId",
            "oemManufactureDate",
            "getOemManufactureDate",
            "oemManufactureLocation",
            "getOemManufactureLocation",
            "partNumber",
            "getPartNumber",
            "partNumber_12Digits",
            "getPartNumber_12Digits",
            "productLine",
            "getProductLine",
            "rearWheelCircumference",
            "Lkotlin/UShort;",
            "getRearWheelCircumference",
            "rearWheelCircumferenceCorrection",
            "getRearWheelCircumferenceCorrection",
            "rearWheelCircumferenceWithChecksum",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduRearWheelCircumferenceData;",
            "getRearWheelCircumferenceWithChecksum",
            "recoveryIdentifier",
            "getRecoveryIdentifier",
            "resetAllStatistics",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$CallableDp;",
            "",
            "getResetAllStatistics",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$CallableDp;",
            "serialNumber",
            "getSerialNumber",
            "serialNumberLabel",
            "getSerialNumberLabel",
            "softwareVersion",
            "getSoftwareVersion",
            "totalMotorOnTime",
            "getTotalMotorOnTime",
            "totalPowerOnTime",
            "getTotalPowerOnTime",
            "walkAssistEnabled",
            "getWalkAssistEnabled",
            "eds-adapter-bes2"
      }
   )
   public static final class BDU extends Bes2ComponentAddresses {
      @NotNull
      public static final Bes2Uds.BDU INSTANCE = new Bes2Uds.BDU();
      @NotNull
      private static final String name = "BDU";
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> odometer;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> totalMotorOnTime;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> totalPowerOnTime;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Boolean> manipulationDetected;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Byte> detectedManipulationsCounter;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Boolean> eMtbModeEnabled;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> distanceInTurboMode;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> distanceInSportOrEMtbMode;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> distanceInTourMode;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> distanceInEcoMode;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> distanceWithoutAssistance;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> distanceInUdam1;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> distanceInUdam2;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> distanceInUdam3;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> distanceInUdam4;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> energyInTurboMode;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> energyInSportOrEMtbMode;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> energyInTourMode;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> energyInEcoMode;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> energyInUdam1;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> energyInUdam2;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> energyInUdam3;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> energyInUdam4;
      @NotNull
      private static final Bes2UdsDataPoint.CallableDp<Unit, Unit> resetAllStatistics;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<LocalDate> manufacturingDate;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<String> partNumber;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<String> partNumber_12Digits;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2ComponentType> componentType;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<byte[]> serialNumber;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<String> serialNumberLabel;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Semver> hardwareVersion;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Semver> softwareVersion;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2DuProductLine> productLine;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2LockStatus> disablerFunction;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> recoveryIdentifier;
      @NotNull
      private static Bes2UdsDataPoint.ReadableDp<Boolean> autoGearEnable;
      @NotNull
      private static Bes2UdsDataPoint.ReadableDp<Boolean> autoDownShiftActive;
      @NotNull
      private static Bes2UdsDataPoint.ReadableDp<Byte> defaultStartGear;
      @NotNull
      private static Bes2UdsDataPoint.ReadableDp<Semver> gearBoxHardwareVersion;
      @NotNull
      private static Bes2UdsDataPoint.ReadableDp<Byte> gearBoxProductId;
      @NotNull
      private static Bes2UdsDataPoint.ReadableDp<byte[]> gearBoxSerialNumber;
      @NotNull
      private static Bes2UdsDataPoint.ReadableDp<Semver> gearBoxSoftwareVersion;
      @NotNull
      private static Bes2UdsDataPoint.ReadableDp<Bes2VendorId> gearBoxVendorId;
      @NotNull
      private static Bes2UdsDataPoint.ReadableDp<Bes2GearboxType> gearBoxType;
      @NotNull
      private static Bes2UdsDataPoint.ReadableDp<Byte> gearBoxNumberOfGears;
      @NotNull
      private static Bes2UdsDataPoint.ReadableDp<Boolean> gearBoxPropertiesReceived;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableWritableDp<String> applicationIdOem;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableWritableDp<String> applicationIdIbd;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<LocalDate> oemManufactureDate;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<String> oemManufactureLocation;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<String> oemBikeId;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<String> batteryLockNumber;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> maxGearRatio;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> minGearRatio;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UShort> rearWheelCircumference;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2BduRearWheelCircumferenceData> rearWheelCircumferenceWithChecksum;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UShort> rearWheelCircumferenceCorrection;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Boolean> lightSupported;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2BduLightOutput> lightOutput;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> lightPower;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Boolean> lightConfigurable;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2BduLightSwitching> lightSwitching;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2BduAbsVariantData> absVariant;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Boolean> hppEnabled;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Boolean> walkAssistEnabled;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Boolean> driveOffEnabled;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2BikeCategory> bikeType;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> maxSpeedForAssistance;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2ModelYear> modelYear;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2DuProductLine> eepromProductLine;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<String> eepromApplicationId;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2BikeCategory> eepromBikeType;

      private BDU() {
         super((short)32, (short)33, null);
      }

      @NotNull
      @Override
      public String getName() {
         return name;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getOdometer() {
         return odometer;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getTotalMotorOnTime() {
         return totalMotorOnTime;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getTotalPowerOnTime() {
         return totalPowerOnTime;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getManipulationDetected() {
         return manipulationDetected;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Byte> getDetectedManipulationsCounter() {
         return detectedManipulationsCounter;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getEMtbModeEnabled() {
         return eMtbModeEnabled;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getDistanceInTurboMode() {
         return distanceInTurboMode;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getDistanceInSportOrEMtbMode() {
         return distanceInSportOrEMtbMode;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getDistanceInTourMode() {
         return distanceInTourMode;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getDistanceInEcoMode() {
         return distanceInEcoMode;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getDistanceWithoutAssistance() {
         return distanceWithoutAssistance;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getDistanceInUdam1() {
         return distanceInUdam1;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getDistanceInUdam2() {
         return distanceInUdam2;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getDistanceInUdam3() {
         return distanceInUdam3;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getDistanceInUdam4() {
         return distanceInUdam4;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getEnergyInTurboMode() {
         return energyInTurboMode;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getEnergyInSportOrEMtbMode() {
         return energyInSportOrEMtbMode;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getEnergyInTourMode() {
         return energyInTourMode;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getEnergyInEcoMode() {
         return energyInEcoMode;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getEnergyInUdam1() {
         return energyInUdam1;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getEnergyInUdam2() {
         return energyInUdam2;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getEnergyInUdam3() {
         return energyInUdam3;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getEnergyInUdam4() {
         return energyInUdam4;
      }

      @NotNull
      public final Bes2UdsDataPoint.CallableDp<Unit, Unit> getResetAllStatistics() {
         return resetAllStatistics;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<LocalDate> getManufacturingDate() {
         return manufacturingDate;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<String> getPartNumber() {
         return partNumber;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<String> getPartNumber_12Digits() {
         return partNumber_12Digits;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<Bes2ComponentType> getComponentType() {
         return componentType;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<byte[]> getSerialNumber() {
         return serialNumber;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<String> getSerialNumberLabel() {
         return serialNumberLabel;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<Semver> getHardwareVersion() {
         return hardwareVersion;
      }

      @NotNull
      @Override
      public Bes2UdsDataPoint.ReadableDp<Semver> getSoftwareVersion() {
         return softwareVersion;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2DuProductLine> getProductLine() {
         return productLine;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2LockStatus> getDisablerFunction() {
         return disablerFunction;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getRecoveryIdentifier() {
         return recoveryIdentifier;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getAutoGearEnable() {
         return autoGearEnable;
      }

      public final void setAutoGearEnable(@NotNull Bes2UdsDataPoint.ReadableDp<Boolean> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         autoGearEnable = $set$$$;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getAutoDownShiftActive() {
         return autoDownShiftActive;
      }

      public final void setAutoDownShiftActive(@NotNull Bes2UdsDataPoint.ReadableDp<Boolean> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         autoDownShiftActive = $set$$$;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Byte> getDefaultStartGear() {
         return defaultStartGear;
      }

      public final void setDefaultStartGear(@NotNull Bes2UdsDataPoint.ReadableDp<Byte> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         defaultStartGear = $set$$$;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Semver> getGearBoxHardwareVersion() {
         return gearBoxHardwareVersion;
      }

      public final void setGearBoxHardwareVersion(@NotNull Bes2UdsDataPoint.ReadableDp<Semver> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         gearBoxHardwareVersion = $set$$$;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Byte> getGearBoxProductId() {
         return gearBoxProductId;
      }

      public final void setGearBoxProductId(@NotNull Bes2UdsDataPoint.ReadableDp<Byte> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         gearBoxProductId = $set$$$;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<byte[]> getGearBoxSerialNumber() {
         return gearBoxSerialNumber;
      }

      public final void setGearBoxSerialNumber(@NotNull Bes2UdsDataPoint.ReadableDp<byte[]> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         gearBoxSerialNumber = $set$$$;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Semver> getGearBoxSoftwareVersion() {
         return gearBoxSoftwareVersion;
      }

      public final void setGearBoxSoftwareVersion(@NotNull Bes2UdsDataPoint.ReadableDp<Semver> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         gearBoxSoftwareVersion = $set$$$;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2VendorId> getGearBoxVendorId() {
         return gearBoxVendorId;
      }

      public final void setGearBoxVendorId(@NotNull Bes2UdsDataPoint.ReadableDp<Bes2VendorId> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         gearBoxVendorId = $set$$$;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2GearboxType> getGearBoxType() {
         return gearBoxType;
      }

      public final void setGearBoxType(@NotNull Bes2UdsDataPoint.ReadableDp<Bes2GearboxType> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         gearBoxType = $set$$$;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Byte> getGearBoxNumberOfGears() {
         return gearBoxNumberOfGears;
      }

      public final void setGearBoxNumberOfGears(@NotNull Bes2UdsDataPoint.ReadableDp<Byte> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         gearBoxNumberOfGears = $set$$$;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getGearBoxPropertiesReceived() {
         return gearBoxPropertiesReceived;
      }

      public final void setGearBoxPropertiesReceived(@NotNull Bes2UdsDataPoint.ReadableDp<Boolean> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         gearBoxPropertiesReceived = $set$$$;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableWritableDp<String> getApplicationIdOem() {
         return applicationIdOem;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableWritableDp<String> getApplicationIdIbd() {
         return applicationIdIbd;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<LocalDate> getOemManufactureDate() {
         return oemManufactureDate;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<String> getOemManufactureLocation() {
         return oemManufactureLocation;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<String> getOemBikeId() {
         return oemBikeId;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<String> getBatteryLockNumber() {
         return batteryLockNumber;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getMaxGearRatio() {
         return maxGearRatio;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getMinGearRatio() {
         return minGearRatio;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UShort> getRearWheelCircumference() {
         return rearWheelCircumference;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2BduRearWheelCircumferenceData> getRearWheelCircumferenceWithChecksum() {
         return rearWheelCircumferenceWithChecksum;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UShort> getRearWheelCircumferenceCorrection() {
         return rearWheelCircumferenceCorrection;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getLightSupported() {
         return lightSupported;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2BduLightOutput> getLightOutput() {
         return lightOutput;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getLightPower() {
         return lightPower;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getLightConfigurable() {
         return lightConfigurable;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2BduLightSwitching> getLightSwitching() {
         return lightSwitching;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2BduAbsVariantData> getAbsVariant() {
         return absVariant;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getHppEnabled() {
         return hppEnabled;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getWalkAssistEnabled() {
         return walkAssistEnabled;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getDriveOffEnabled() {
         return driveOffEnabled;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2BikeCategory> getBikeType() {
         return bikeType;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getMaxSpeedForAssistance() {
         return maxSpeedForAssistance;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2ModelYear> getModelYear() {
         return modelYear;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2DuProductLine> getEepromProductLine() {
         return eepromProductLine;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<String> getEepromApplicationId() {
         return eepromApplicationId;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2BikeCategory> getEepromBikeType() {
         return eepromBikeType;
      }

      static {
         Bes2UdsDataPoint.Companion this_$iv = Bes2UdsDataPoint.Companion;
         Bes2ComponentAddresses $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         String name$iv = "odometer";
         short address$iv = 359;
         Bes2UdsDataType type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         int $i$f$ReadableDp$DZ5xr6s = 0;
         int $i$f$jacksonTypeRef = 0;
         odometer = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$1(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "totalMotorOnTime";
         address$iv = 363;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         totalMotorOnTime = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$2(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "totalPowerOnTime";
         address$iv = 364;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         totalPowerOnTime = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$3(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "manipulationDetected";
         address$iv = 626;
         type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         manipulationDetected = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$4(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "detectedManipulationsCounter";
         address$iv = 628;
         type$iv = Bes2UdsDataType.UdsI8.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         detectedManipulationsCounter = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$5(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "eMtbModeEnabled";
         address$iv = 615;
         type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         eMtbModeEnabled = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$6(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "distanceInTurboMode";
         address$iv = 583;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         distanceInTurboMode = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$7(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "distanceInSportOrEMtbMode";
         address$iv = 552;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         distanceInSportOrEMtbMode = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$8(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "distanceInTourMode";
         address$iv = 551;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         distanceInTourMode = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$9(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "distanceInEcoMode";
         address$iv = 550;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         distanceInEcoMode = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$10(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "distanceWithoutAssistance";
         address$iv = 554;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         distanceWithoutAssistance = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$11(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "distanceInUdam1";
         address$iv = 553;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         distanceInUdam1 = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$12(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "distanceInUdam2";
         address$iv = 576;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         distanceInUdam2 = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$13(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "distanceInUdam3";
         address$iv = 577;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         distanceInUdam3 = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$14(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "distanceInUdam4";
         address$iv = 578;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         distanceInUdam4 = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$15(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "energyInTurboMode";
         address$iv = 582;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.U32, 36);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         energyInTurboMode = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$16(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "energyInSportOrEMtbMode";
         address$iv = 581;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.U32, 36);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         energyInSportOrEMtbMode = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$17(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "energyInTourMode";
         address$iv = 580;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.U32, 36);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         energyInTourMode = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$18(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "energyInEcoMode";
         address$iv = 579;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.U32, 36);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         energyInEcoMode = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$19(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "energyInUdam1";
         address$iv = 584;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.U32, 36);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         energyInUdam1 = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$20(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "energyInUdam2";
         address$iv = 585;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.U32, 36);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         energyInUdam2 = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$21(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "energyInUdam3";
         address$iv = 586;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.U32, 36);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         energyInUdam3 = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$22(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "energyInUdam4";
         address$iv = 587;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.U32, 36);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         energyInUdam4 = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$23(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "resetAllStatistics";
         byte[] var243 = new byte[]{49, 1, 3, 82};
         byte[] var244 = var243;
         type$iv = Bes2UdsDataType.Void.INSTANCE;
         Bes2UdsDataType var386 = Bes2UdsDataType.Void.INSTANCE;
         $i$f$jacksonTypeRef = 0;
         int $i$f$jacksonTypeRefx = 0;
         TypeReference var10006 = new Bes2Uds$BDU$special$$inlined$CallableDp$1();
         $i$f$jacksonTypeRefx = 0;
         resetAllStatistics = new Bes2UdsDataPoint.CallableDp<>(
            name$iv,
            $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv,
            var244,
            type$iv,
            var10006,
            var386,
            new Bes2Uds$BDU$special$$inlined$CallableDp$2(),
            0,
            128,
            null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "manufacturingDate";
         address$iv = 332;
         type$iv = Bes2UdsDataType.ManufactureDate.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         manufacturingDate = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$24(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "partNumber";
         address$iv = 330;
         type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         partNumber = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$25(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "partNumber_12Digits";
         address$iv = -8574;
         type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         partNumber_12Digits = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$26(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "componentType";
         address$iv = 329;
         type$iv = Bes2UdsDataType.ComponentType.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         componentType = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$27(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "serialNumber";
         address$iv = 331;
         type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         serialNumber = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$28(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "serialNumberLabel";
         address$iv = 336;
         type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         serialNumberLabel = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$29(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "hardwareVersion";
         address$iv = 260;
         type$iv = Bes2UdsDataType.Version.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         hardwareVersion = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$30(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "softwareVersion";
         address$iv = 259;
         type$iv = Bes2UdsDataType.Version.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         softwareVersion = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$31(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "productLine";
         address$iv = 344;
         type$iv = Bes2UdsDataType.DuProductLine.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         productLine = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$32(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "disablerFunction";
         address$iv = 557;
         type$iv = Bes2UdsDataType.BduLockStatus.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         disablerFunction = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$33(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "recoveryIdentifier";
         address$iv = 555;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         recoveryIdentifier = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$34(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "autoGearEnable";
         address$iv = 532;
         type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         autoGearEnable = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$35(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "autoDownShiftActive";
         address$iv = 588;
         type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         autoDownShiftActive = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$36(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "defaultStartGear";
         address$iv = 549;
         type$iv = Bes2UdsDataType.UdsI8.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         defaultStartGear = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$37(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "gearBoxHardwareVersion";
         address$iv = 536;
         type$iv = Bes2UdsDataType.Version.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         gearBoxHardwareVersion = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$38(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "gearBoxProductId";
         address$iv = 537;
         type$iv = Bes2UdsDataType.UdsI8.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         gearBoxProductId = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$39(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "gearBoxSerialNumber";
         address$iv = 544;
         type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         gearBoxSerialNumber = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$40(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "gearBoxSoftwareVersion";
         address$iv = 545;
         type$iv = Bes2UdsDataType.Version.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         gearBoxSoftwareVersion = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$41(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "gearBoxVendorId";
         address$iv = 548;
         type$iv = Bes2UdsDataType.VendorId.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         gearBoxVendorId = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$42(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "gearBoxType";
         address$iv = 546;
         type$iv = Bes2UdsDataType.GearboxType.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         gearBoxType = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$43(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "gearBoxNumberOfGears";
         address$iv = 547;
         type$iv = Bes2UdsDataType.UdsI8.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         gearBoxNumberOfGears = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$44(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "gearBoxPropertiesReceived";
         address$iv = 280;
         type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         gearBoxPropertiesReceived = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$45(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "applicationIdOem";
         address$iv = 384;
         type$iv = new Bes2UdsDataType.UdsString(11);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         applicationIdOem = new Bes2UdsDataPoint.ReadableWritableDp<>(
            name$iv,
            $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv,
            address$iv,
            type$iv,
            new Bes2Uds$BDU$special$$inlined$ReadableWritableDp$DZ5xr6s$1(),
            0,
            32,
            null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "applicationIdIbd";
         address$iv = 395;
         type$iv = new Bes2UdsDataType.UdsString(11);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         applicationIdIbd = new Bes2UdsDataPoint.ReadableWritableDp<>(
            name$iv,
            $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv,
            address$iv,
            type$iv,
            new Bes2Uds$BDU$special$$inlined$ReadableWritableDp$DZ5xr6s$2(),
            0,
            32,
            null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "oemManufactureDate";
         address$iv = 386;
         type$iv = Bes2UdsDataType.ManufactureDate.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         oemManufactureDate = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$46(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "oemManufactureLocation";
         address$iv = 389;
         type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         oemManufactureLocation = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$47(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "oemBikeId";
         address$iv = 385;
         type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         oemBikeId = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$48(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "batteryLockNumber";
         address$iv = 535;
         type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         batteryLockNumber = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$49(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "maxGearRatio";
         address$iv = 371;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.U16, 1000);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         maxGearRatio = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$50(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "minGearRatio";
         address$iv = 372;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.U16, 1000);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         minGearRatio = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$51(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "rearWheelCircumference";
         address$iv = 370;
         type$iv = Bes2UdsDataType.UdsUI16.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         rearWheelCircumference = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$52(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "rearWheelCircumferenceWithChecksum";
         address$iv = 4466;
         type$iv = Bes2UdsDataType.BduRearWheelCircumference.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         rearWheelCircumferenceWithChecksum = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$53(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "rearWheelCircumferenceCorrection";
         address$iv = 368;
         type$iv = Bes2UdsDataType.UdsUI16.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         rearWheelCircumferenceCorrection = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$54(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "lightSupported";
         address$iv = 275;
         type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         lightSupported = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$55(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "lightOutput";
         address$iv = 769;
         type$iv = Bes2UdsDataType.BduLightPower.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         lightOutput = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$56(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "lightPower";
         address$iv = 640;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.I16, 10);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         lightPower = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$57(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "lightConfigurable";
         address$iv = 534;
         type$iv = Bes2UdsDataType.BduLightConfigurable.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         lightConfigurable = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$58(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "lightSwitching";
         address$iv = 529;
         type$iv = Bes2UdsDataType.BduBikeLightSwitching.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         lightSwitching = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$59(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "absVariant";
         address$iv = 613;
         type$iv = Bes2UdsDataType.BduAbsVariant.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         absVariant = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$60(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "hppEnabled";
         address$iv = 424;
         type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         hppEnabled = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$61(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "walkAssistEnabled";
         address$iv = 293;
         type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         walkAssistEnabled = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$62(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "driveOffEnabled";
         address$iv = 335;
         type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         driveOffEnabled = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$63(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "bikeType";
         address$iv = 343;
         type$iv = Bes2UdsDataType.BduBikeType.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         bikeType = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$64(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "maxSpeedForAssistance";
         address$iv = 528;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.I16, 100);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         maxSpeedForAssistance = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$65(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "modelYear";
         address$iv = 345;
         type$iv = Bes2UdsDataType.BduModelYear.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         modelYear = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv, address$iv, type$iv, new Bes2Uds$BDU$special$$inlined$ReadableDp$DZ5xr6s$66(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "eepromProductLine";
         address$iv = 392;
         type$iv = Bes2UdsDataType.DuProductLine.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         eepromProductLine = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv,
            $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv,
            address$iv,
            type$iv,
            new Bes2Uds$BDU$special$$inlined$ReadableEepromManagerDp$DZ5xr6s$1(),
            4,
            null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "eepromApplicationId";
         address$iv = 392;
         type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         eepromApplicationId = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv,
            $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv,
            address$iv,
            type$iv,
            new Bes2Uds$BDU$special$$inlined$ReadableEepromManagerDp$DZ5xr6s$2(),
            4,
            null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv = INSTANCE;
         name$iv = "eepromBikeType";
         address$iv = 392;
         type$iv = Bes2UdsDataType.BduBikeType.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         eepromBikeType = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv,
            $this$ReadableEepromManagerDp_u2dDZ5xr6s$iv,
            address$iv,
            type$iv,
            new Bes2Uds$BDU$special$$inlined$ReadableEepromManagerDp$DZ5xr6s$3(),
            4,
            null
         );
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\fR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020$0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020!0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\fR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\fR\u0014\u0010-\u001a\u00020.X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0017\u00101\u001a\b\u0012\u0004\u0012\u0002020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\fR\u0017\u00104\u001a\b\u0012\u0004\u0012\u0002050\t\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\fR\u0017\u00107\u001a\b\u0012\u0004\u0012\u0002080\t\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010\fR\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010\fR\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020+0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\fR\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\t\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006B",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BUI;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "()V",
            "batteryFblPingCounter",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableWritableDp;",
            "Lkotlin/UShort;",
            "getBatteryFblPingCounter",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableWritableDp;",
            "bui330FlashState",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Bui330FlashState;",
            "getBui330FlashState",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
            "bui330StartMassStorageMode",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$CallableDp;",
            "",
            "getBui330StartMassStorageMode",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$CallableDp;",
            "canInterfaceControl",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2CanBaudRate;",
            "getCanInterfaceControl",
            "dateDisplayMode",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDateDisplayMode;",
            "getDateDisplayMode",
            "dateTime",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDateTime;",
            "getDateTime",
            "distanceUnit2xx",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDistanceUnit;",
            "getDistanceUnit2xx",
            "distanceUnit3xx",
            "getDistanceUnit3xx",
            "frontendSoftwareVersion",
            "Lcom/vdurmont/semver4j/Semver;",
            "getFrontendSoftwareVersion",
            "language2xx",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage;",
            "getLanguage2xx",
            "language3xx",
            "getLanguage3xx",
            "mapSoftwareVersion",
            "getMapSoftwareVersion",
            "maxSpeed",
            "",
            "getMaxSpeed",
            "name",
            "",
            "getName",
            "()Ljava/lang/String;",
            "nyonBatteryChargeValue",
            "",
            "getNyonBatteryChargeValue",
            "onBoardCondition",
            "",
            "getOnBoardCondition",
            "purionBatteryChargeState",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiPurionBatteryChargeState;",
            "getPurionBatteryChargeState",
            "timeDisplayMode",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiTimeDisplayMode;",
            "getTimeDisplayMode",
            "tripDistance",
            "getTripDistance",
            "tripTime",
            "Lkotlin/UInt;",
            "getTripTime",
            "eds-adapter-bes2"
      }
   )
   public static final class BUI extends Bes2ComponentAddresses {
      @NotNull
      public static final Bes2Uds.BUI INSTANCE = new Bes2Uds.BUI();
      @NotNull
      private static final String name = "BUI";
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Boolean> onBoardCondition;
      @NotNull
      private static final Bes2UdsDataPoint.CallableDp<Bes2CanBaudRate, Bes2CanBaudRate> canInterfaceControl;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableWritableDp<Bes2BuiDistanceUnit> distanceUnit2xx;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableWritableDp<Bes2BuiDistanceUnit> distanceUnit3xx;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableWritableDp<Bes2BuiLanguage> language2xx;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableWritableDp<Bes2BuiLanguage> language3xx;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2BuiDateTime> dateTime;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2BuiDateDisplayMode> dateDisplayMode;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2BuiTimeDisplayMode> timeDisplayMode;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2BuiPurionBatteryChargeState> purionBatteryChargeState;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Byte> nyonBatteryChargeValue;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableWritableDp<UShort> batteryFblPingCounter;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Semver> frontendSoftwareVersion;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Semver> mapSoftwareVersion;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<UInt> tripTime;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> tripDistance;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Double> maxSpeed;
      @NotNull
      private static final Bes2UdsDataPoint.ReadableDp<Bes2Bui330FlashState> bui330FlashState;
      @NotNull
      private static final Bes2UdsDataPoint.CallableDp<Unit, Unit> bui330StartMassStorageMode;

      private BUI() {
         super((short)58, (short)61, null);
      }

      @NotNull
      @Override
      public String getName() {
         return name;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Boolean> getOnBoardCondition() {
         return onBoardCondition;
      }

      @NotNull
      public final Bes2UdsDataPoint.CallableDp<Bes2CanBaudRate, Bes2CanBaudRate> getCanInterfaceControl() {
         return canInterfaceControl;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableWritableDp<Bes2BuiDistanceUnit> getDistanceUnit2xx() {
         return distanceUnit2xx;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableWritableDp<Bes2BuiDistanceUnit> getDistanceUnit3xx() {
         return distanceUnit3xx;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableWritableDp<Bes2BuiLanguage> getLanguage2xx() {
         return language2xx;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableWritableDp<Bes2BuiLanguage> getLanguage3xx() {
         return language3xx;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2BuiDateTime> getDateTime() {
         return dateTime;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2BuiDateDisplayMode> getDateDisplayMode() {
         return dateDisplayMode;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2BuiTimeDisplayMode> getTimeDisplayMode() {
         return timeDisplayMode;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2BuiPurionBatteryChargeState> getPurionBatteryChargeState() {
         return purionBatteryChargeState;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Byte> getNyonBatteryChargeValue() {
         return nyonBatteryChargeValue;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableWritableDp<UShort> getBatteryFblPingCounter() {
         return batteryFblPingCounter;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Semver> getFrontendSoftwareVersion() {
         return frontendSoftwareVersion;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Semver> getMapSoftwareVersion() {
         return mapSoftwareVersion;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<UInt> getTripTime() {
         return tripTime;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getTripDistance() {
         return tripDistance;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Double> getMaxSpeed() {
         return maxSpeed;
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<Bes2Bui330FlashState> getBui330FlashState() {
         return bui330FlashState;
      }

      @NotNull
      public final Bes2UdsDataPoint.CallableDp<Unit, Unit> getBui330StartMassStorageMode() {
         return bui330StartMassStorageMode;
      }

      static {
         Bes2UdsDataPoint.Companion this_$iv = Bes2UdsDataPoint.Companion;
         Bes2ComponentAddresses $this$CallableDp$iv = INSTANCE;
         String name$iv = "onBoardCondition";
         short address$iv = 625;
         Bes2UdsDataType type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
         int $i$f$ReadableDp$DZ5xr6s = 0;
         int $i$f$jacksonTypeRef = 0;
         onBoardCondition = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableDp$DZ5xr6s$1(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "canInterfaceControl";
         byte[] var62 = new byte[]{47, 2, -112, 3};
         byte[] var63 = var62;
         type$iv = Bes2UdsDataType.BaudRate.INSTANCE;
         Bes2UdsDataType var100 = Bes2UdsDataType.BaudRate.INSTANCE;
         $i$f$jacksonTypeRef = 0;
         int $i$f$jacksonTypeRefx = 0;
         TypeReference var10006 = new Bes2Uds$BUI$special$$inlined$CallableDp$1();
         $i$f$jacksonTypeRefx = 0;
         canInterfaceControl = new Bes2UdsDataPoint.CallableDp<>(
            name$iv, $this$CallableDp$iv, var63, type$iv, var10006, var100, new Bes2Uds$BUI$special$$inlined$CallableDp$2(), 0, 128, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "distanceUnit2xx";
         address$iv = 587;
         type$iv = Bes2UdsDataType.BuiDistanceUnit.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         distanceUnit2xx = new Bes2UdsDataPoint.ReadableWritableDp<>(
            name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableWritableDp$DZ5xr6s$1(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "distanceUnit3xx";
         address$iv = 595;
         type$iv = Bes2UdsDataType.BuiDistanceUnit.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         distanceUnit3xx = new Bes2UdsDataPoint.ReadableWritableDp<>(
            name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableWritableDp$DZ5xr6s$2(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "language2xx";
         address$iv = 586;
         type$iv = Bes2UdsDataType.BuiLanguage.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         language2xx = new Bes2UdsDataPoint.ReadableWritableDp<>(
            name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableWritableDp$DZ5xr6s$3(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "language3xx";
         address$iv = 594;
         type$iv = Bes2UdsDataType.BuiLanguage.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         language3xx = new Bes2UdsDataPoint.ReadableWritableDp<>(
            name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableWritableDp$DZ5xr6s$4(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "dateTime";
         address$iv = 570;
         type$iv = Bes2UdsDataType.BuiDateTime.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         dateTime = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableDp$DZ5xr6s$2(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "dateDisplayMode";
         address$iv = 580;
         type$iv = Bes2UdsDataType.BuiDateDisplayMode.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         dateDisplayMode = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableDp$DZ5xr6s$3(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "timeDisplayMode";
         address$iv = 579;
         type$iv = Bes2UdsDataType.BuiTimeDisplayMode.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         timeDisplayMode = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableDp$DZ5xr6s$4(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "purionBatteryChargeState";
         address$iv = 632;
         type$iv = Bes2UdsDataType.BuiPurionBatteryChargeState.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         purionBatteryChargeState = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableDp$DZ5xr6s$5(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "nyonBatteryChargeValue";
         short var72 = 4;
         type$iv = Bes2UdsDataType.UdsI8.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         nyonBatteryChargeValue = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var72, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableDp$DZ5xr6s$6(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "batteryFblPingCounter";
         var72 = 624;
         type$iv = Bes2UdsDataType.UdsUI16.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         batteryFblPingCounter = new Bes2UdsDataPoint.ReadableWritableDp<>(
            name$iv, $this$CallableDp$iv, var72, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableWritableDp$DZ5xr6s$5(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "frontendSoftwareVersion";
         var72 = 1540;
         type$iv = Bes2UdsDataType.Version.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         frontendSoftwareVersion = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var72, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableDp$DZ5xr6s$7(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "mapSoftwareVersion";
         var72 = 1539;
         type$iv = Bes2UdsDataType.Version.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         mapSoftwareVersion = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var72, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableDp$DZ5xr6s$8(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "tripTime";
         var72 = 577;
         type$iv = Bes2UdsDataType.UdsUI32.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         tripTime = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var72, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableDp$DZ5xr6s$9(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "tripDistance";
         var72 = 582;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.I32, 1000);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         tripDistance = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var72, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableDp$DZ5xr6s$10(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "maxSpeed";
         var72 = 581;
         type$iv = new Bes2UdsDataType.FixedPoint(Bes2UdsDataType.FixedPointRepr.I16, 100);
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         maxSpeed = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var72, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableDp$DZ5xr6s$11(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "bui330FlashState";
         var72 = 1545;
         type$iv = Bes2UdsDataType.Bui330FlashState.INSTANCE;
         $i$f$ReadableDp$DZ5xr6s = 0;
         $i$f$jacksonTypeRef = 0;
         bui330FlashState = new Bes2UdsDataPoint.ReadableDp<>(
            name$iv, $this$CallableDp$iv, var72, type$iv, new Bes2Uds$BUI$special$$inlined$ReadableDp$DZ5xr6s$12(), 0, 32, null
         );
         this_$iv = Bes2UdsDataPoint.Companion;
         $this$CallableDp$iv = INSTANCE;
         name$iv = "startMassStorageMode";
         byte[] var80 = new byte[]{49, 1, 6, 9, 0};
         byte[] var81 = var80;
         type$iv = Bes2UdsDataType.Void.INSTANCE;
         Bes2UdsDataType var117 = Bes2UdsDataType.Void.INSTANCE;
         $i$f$jacksonTypeRef = 0;
         $i$f$jacksonTypeRefx = 0;
         var10006 = new Bes2Uds$BUI$special$$inlined$CallableDp$3();
         $i$f$jacksonTypeRefx = 0;
         bui330StartMassStorageMode = new Bes2UdsDataPoint.CallableDp<>(
            name$iv, $this$CallableDp$iv, var81, type$iv, var10006, var117, new Bes2Uds$BUI$special$$inlined$CallableDp$4(), 0, 128, null
         );
      }
   }
}
