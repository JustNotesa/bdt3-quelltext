package com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds;

import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentContext;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel;
import com.fasterxml.jackson.core.type.TypeReference;
import com.vdurmont.semver4j.Semver;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0017\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\nR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\nR\u001d\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\nR\u001d\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\nR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0016R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0016R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0016R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\nR\u001d\u00101\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\nR \u00104\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\nR\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\b0#\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u001d\u00108\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010\nR\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020-0\u0013X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0016R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0016R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u0013X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010\u0016R\u0012\u0010A\u001a\u00020(X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bB\u0010CR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020(0\u0013X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0016R\u001d\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010\nR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020(0\u0013X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0016R#\u0010J\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0K0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u0010\nR \u0010N\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bO\u0010\nR \u0010P\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010\nR\u001d\u0010R\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\bU\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u001d\u0010X\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u0010\nR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\b0\u0013X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\\\u0010\u0016R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020-0\u0013X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b^\u0010\u0016R\u001d\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b`\u0010\nR\u001d\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\bb\u0010\nR\u001d\u0010c\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\bd\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\be\u0010W\u0082\u0001\u0004fghi\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006j",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
         "",
         "txId",
         "",
         "rxId",
         "(SS)V",
         "checkMemory",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$CallableDp;",
         "",
         "getCheckMemory",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$CallableDp;",
         "checkProgrammingDependencies",
         "",
         "getCheckProgrammingDependencies",
         "checkProgrammingPreconditions",
         "getCheckProgrammingPreconditions",
         "clearErrorMemory",
         "getClearErrorMemory",
         "componentType",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "getComponentType",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
         "context",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentContext;",
         "getContext",
         "disableRxAndTx",
         "getDisableRxAndTx",
         "dtcSettingOff",
         "getDtcSettingOff",
         "dtcSettingOn",
         "getDtcSettingOn",
         "eepromComponentType",
         "getEepromComponentType",
         "eepromManagerId",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$WritableDp;",
         "Lkotlin/UShort;",
         "getEepromManagerId",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$WritableDp;",
         "eepromPartNumber",
         "",
         "getEepromPartNumber",
         "eepromSerialNumber",
         "getEepromSerialNumber",
         "eepromVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "getEepromVersion",
         "enableRxAndTx",
         "getEnableRxAndTx",
         "enterSession",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/UdsSession;",
         "getEnterSession",
         "eraseMemory",
         "getEraseMemory",
         "fingerprint",
         "getFingerprint",
         "hardReset",
         "getHardReset",
         "hardwareVersion",
         "getHardwareVersion",
         "isSampleSoftware",
         "",
         "manufacturingDate",
         "Ljava/time/LocalDate;",
         "getManufacturingDate",
         "name",
         "getName",
         "()Ljava/lang/String;",
         "partNumber",
         "getPartNumber",
         "prepareProgramming",
         "getPrepareProgramming",
         "productCode",
         "getProductCode",
         "readErrorMemory",
         "",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/DtcResponse;",
         "getReadErrorMemory",
         "requestDownload",
         "getRequestDownload",
         "requestDownloadEncrypted",
         "getRequestDownloadEncrypted",
         "requestSeed",
         "Lcom/bosch/ebike/diagnostic/service/bes2/security/api/AccessLevel;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/SeedResponse;",
         "getRequestSeed",
         "getRxId",
         "()S",
         "sendKey",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/KeyResponse;",
         "getSendKey",
         "serialNumber",
         "getSerialNumber",
         "softwareVersion",
         "getSoftwareVersion",
         "testerPresent",
         "getTesterPresent",
         "transferData",
         "getTransferData",
         "transferExit",
         "getTransferExit",
         "getTxId",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BAS;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BDU;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BUI;",
         "eds-adapter-bes2"
   }
)
public abstract sealed class Bes2ComponentAddresses permits Bes2Uds.BAS, Bes2Uds.BBP, Bes2Uds.BDU, Bes2Uds.BUI {
   private final short txId;
   private final short rxId;
   @NotNull
   private final Bes2UdsDataPoint.ReadableDp<Bes2ComponentType> componentType;
   @NotNull
   private final Bes2UdsDataPoint.ReadableDp<byte[]> serialNumber;
   @NotNull
   private final Bes2UdsDataPoint.ReadableDp<Bes2ComponentContext> context;
   @NotNull
   private final Bes2UdsDataPoint.ReadableDp<String> productCode;
   @NotNull
   private final Bes2UdsDataPoint.ReadableDp<String> partNumber;
   @NotNull
   private final Bes2UdsDataPoint.ReadableDp<Semver> hardwareVersion;
   @NotNull
   private final Bes2UdsDataPoint.ReadableDp<Semver> softwareVersion;
   @NotNull
   private final Bes2UdsDataPoint.ReadableDp<LocalDate> manufacturingDate;
   @NotNull
   private final Bes2UdsDataPoint.ReadableDp<Boolean> isSampleSoftware;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<UdsSession, Unit> enterSession;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<Unit, Unit> testerPresent;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<AccessLevel, SeedResponse> requestSeed;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<KeyResponse, Unit> sendKey;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<Unit, Unit> dtcSettingOn;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<Unit, Unit> dtcSettingOff;
   @NotNull
   private final Bes2UdsDataPoint.WritableDp<UShort> eepromManagerId;
   @NotNull
   private final Bes2UdsDataPoint.ReadableDp<Semver> eepromVersion;
   @NotNull
   private final Bes2UdsDataPoint.ReadableDp<byte[]> eepromSerialNumber;
   @NotNull
   private final Bes2UdsDataPoint.ReadableDp<String> eepromPartNumber;
   @NotNull
   private final Bes2UdsDataPoint.ReadableDp<Bes2ComponentType> eepromComponentType;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<Unit, List<DtcResponse>> readErrorMemory;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<Unit, Unit> clearErrorMemory;
   @NotNull
   private final Bes2UdsDataPoint.WritableDp<byte[]> fingerprint;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<byte[], Unit> eraseMemory;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<byte[], byte[]> requestDownload;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<byte[], byte[]> requestDownloadEncrypted;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<byte[], Unit> transferData;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<Unit, Unit> transferExit;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<byte[], byte[]> checkMemory;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<Unit, Unit> checkProgrammingDependencies;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<Unit, Unit> hardReset;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<Unit, Unit> enableRxAndTx;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<Unit, Unit> disableRxAndTx;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<Unit, Unit> prepareProgramming;
   @NotNull
   private final Bes2UdsDataPoint.CallableDp<Unit, Unit> checkProgrammingPreconditions;

   private Bes2ComponentAddresses(short txId, short rxId) {
      this.txId = txId;
      this.rxId = rxId;
      Bes2UdsDataPoint.Companion this_$iv = Bes2UdsDataPoint.Companion;
      Bes2ComponentAddresses $this$CallableDp$iv = this;
      String name$iv = "componentType";
      short address$iv = 608;
      Bes2UdsDataType type$iv = Bes2UdsDataType.ComponentType.INSTANCE;
      int $i$f$jacksonTypeRef = 0;
      this.componentType = new Bes2UdsDataPoint.ReadableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$ReadableDp$DZ5xr6s$1(), 0, 32, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "serialNumber";
      address$iv = 578;
      type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      this.serialNumber = new Bes2UdsDataPoint.ReadableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$ReadableDp$DZ5xr6s$2(), 0, 32, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "context";
      address$iv = 1281;
      type$iv = Bes2UdsDataType.ComponentContext.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      this.context = new Bes2UdsDataPoint.ReadableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$ReadableDp$DZ5xr6s$3(), 0, 32, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "productCode";
      address$iv = 23420;
      type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
      $i$f$jacksonTypeRef = 0;
      this.productCode = new Bes2UdsDataPoint.ReadableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$ReadableDp$DZ5xr6s$4(), 0, 32, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "partNumber";
      address$iv = 562;
      type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
      $i$f$jacksonTypeRef = 0;
      this.partNumber = new Bes2UdsDataPoint.ReadableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$ReadableDp$DZ5xr6s$5(), 0, 32, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "hardwareVersion";
      address$iv = 545;
      type$iv = Bes2UdsDataType.Version.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      this.hardwareVersion = new Bes2UdsDataPoint.ReadableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$ReadableDp$DZ5xr6s$6(), 0, 32, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "softwareVersion";
      address$iv = 544;
      type$iv = Bes2UdsDataType.Version.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      this.softwareVersion = new Bes2UdsDataPoint.ReadableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$ReadableDp$DZ5xr6s$7(), 0, 32, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "manufacturingDate";
      address$iv = 546;
      type$iv = Bes2UdsDataType.ManufactureDate.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      this.manufacturingDate = new Bes2UdsDataPoint.ReadableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$ReadableDp$DZ5xr6s$8(), 0, 32, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "isSampleSoftware";
      address$iv = -8555;
      type$iv = Bes2UdsDataType.UdsBoolean.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      this.isSampleSoftware = new Bes2UdsDataPoint.ReadableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$ReadableDp$DZ5xr6s$9(), 0, 32, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "enterSession";
      byte[] enterSessionAddressRaw = new byte[]{16};
      byte[] enterSessionAddress = enterSessionAddressRaw;
      type$iv = Bes2UdsDataType.Session.INSTANCE;
      Bes2UdsDataType retType$iv = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      TypeReference typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$1();
      this.enterSession = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, enterSessionAddress, type$iv, typeReference, retType$iv, new Bes2ComponentAddresses$special$$inlined$CallableDp$2(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "testerPresent";
      byte[] testerPresentAddressRaw = new byte[]{62, 0};
      byte[] testerPresentAddress = testerPresentAddressRaw;
      type$iv = Bes2UdsDataType.Void.INSTANCE;
      Bes2UdsDataType retType$ivx = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$3();
      this.testerPresent = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, testerPresentAddress, type$iv, typeReference, retType$ivx, new Bes2ComponentAddresses$special$$inlined$CallableDp$4(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "requestSeed";
      byte[] requestSeedAddressRaw = new byte[]{39};
      byte[] requestSeedAddress = requestSeedAddressRaw;
      type$iv = Bes2UdsDataType.UdsAccessLevelSeedRequest.INSTANCE;
      Bes2UdsDataType requestSeedReturnType = Bes2UdsDataType.UdsSeedResponse.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$5();
      this.requestSeed = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, requestSeedAddress, type$iv, typeReference, requestSeedReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$6(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "sendKey";
      byte[] sendKeyAddressRaw = new byte[]{39};
      byte[] sendKeyAddress = sendKeyAddressRaw;
      type$iv = Bes2UdsDataType.UdsAccessLevelKeyResponse.INSTANCE;
      Bes2UdsDataType sendKeyReturnType = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$7();
      this.sendKey = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, sendKeyAddress, type$iv, typeReference, sendKeyReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$8(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "dtcSettingOn";
      byte[] dtcSettingOnAddressRaw = new byte[]{-123, 1, -1, -1, -1};
      byte[] dtcSettingOnAddress = dtcSettingOnAddressRaw;
      type$iv = Bes2UdsDataType.Void.INSTANCE;
      Bes2UdsDataType dtcSettingOnReturnType = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$9();
      this.dtcSettingOn = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, dtcSettingOnAddress, type$iv, typeReference, dtcSettingOnReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$10(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "dtcSettingOff";
      byte[] dtcSettingOffAddressRaw = new byte[]{-123, 2, -1, -1, -1};
      byte[] dtcSettingOffAddress = dtcSettingOffAddressRaw;
      type$iv = Bes2UdsDataType.Void.INSTANCE;
      Bes2UdsDataType dtcSettingOffReturnType = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$11();
      this.dtcSettingOff = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, dtcSettingOffAddress, type$iv, typeReference, dtcSettingOffReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$12(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "eepromManagerId";
      address$iv = 391;
      type$iv = Bes2UdsDataType.UdsUI16.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      this.eepromManagerId = new Bes2UdsDataPoint.WritableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$WritableDp$DZ5xr6s$1(), null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "eepromVersion";
      address$iv = 392;
      type$iv = Bes2UdsDataType.Version.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      this.eepromVersion = new Bes2UdsDataPoint.ReadableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$ReadableEepromManagerDp$DZ5xr6s$1(), 4, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "eepromSerialNumber";
      address$iv = 392;
      type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      this.eepromSerialNumber = new Bes2UdsDataPoint.ReadableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$ReadableEepromManagerDp$DZ5xr6s$2(), 4, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "eepromPartNumber";
      address$iv = 392;
      type$iv = new Bes2UdsDataType.UdsString(null, 1, null);
      $i$f$jacksonTypeRef = 0;
      this.eepromPartNumber = new Bes2UdsDataPoint.ReadableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$ReadableEepromManagerDp$DZ5xr6s$3(), 4, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "eepromComponentType";
      address$iv = 392;
      type$iv = Bes2UdsDataType.ComponentType.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      this.eepromComponentType = new Bes2UdsDataPoint.ReadableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$ReadableEepromManagerDp$DZ5xr6s$4(), 4, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "readErrorMemory";
      byte[] readErrorMemoryAddressRaw = new byte[]{25, 2, 8};
      byte[] readErrorMemoryAddress = readErrorMemoryAddressRaw;
      type$iv = Bes2UdsDataType.Void.INSTANCE;
      Bes2UdsDataType readErrorMemoryReturnType = Bes2UdsDataType.UdsDtcResponse.INSTANCE;
      $i$f$jacksonTypeRef = 3;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$13();
      this.readErrorMemory = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, readErrorMemoryAddress, type$iv, typeReference, readErrorMemoryReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$14(), $i$f$jacksonTypeRef
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "clearErrorMemory";
      byte[] clearErrorMemoryAddressRaw = new byte[]{20, -1, -1, -1};
      byte[] clearErrorMemoryAddress = clearErrorMemoryAddressRaw;
      type$iv = Bes2UdsDataType.Void.INSTANCE;
      Bes2UdsDataType retType$ivxx = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$15();
      this.clearErrorMemory = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, clearErrorMemoryAddress, type$iv, typeReference, retType$ivxx, new Bes2ComponentAddresses$special$$inlined$CallableDp$16(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "fingerprint";
      address$iv = -3750;
      type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      this.fingerprint = new Bes2UdsDataPoint.WritableDp<>(
         name$iv, $this$CallableDp$iv, address$iv, type$iv, new Bes2ComponentAddresses$special$$inlined$WritableDp$DZ5xr6s$2(), null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "eraseMemory";
      byte[] eraseMemoryAddressRaw = new byte[]{49, 1, -1, 0, 68};
      byte[] eraseMemoryAddress = eraseMemoryAddressRaw;
      type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
      Bes2UdsDataType eraseMemoryReturnType = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$17();
      this.eraseMemory = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, eraseMemoryAddress, type$iv, typeReference, eraseMemoryReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$18(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "requestDownload";
      byte[] requestDownloadAddressRaw = new byte[]{52, 0, 68};
      byte[] requestDownloadAddress = requestDownloadAddressRaw;
      type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
      Bes2UdsDataType requestDownloadReturnType = Bes2UdsDataType.UdsBytes.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$19();
      this.requestDownload = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, requestDownloadAddress, type$iv, typeReference, requestDownloadReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$20(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "requestDownloadEncrypted";
      byte[] requestDownloadEncryptedAddressRaw = new byte[]{52, 1, 68};
      byte[] requestDownloadEncryptedAddress = requestDownloadEncryptedAddressRaw;
      type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
      Bes2UdsDataType requestDownloadEncryptedReturnType = Bes2UdsDataType.UdsBytes.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$21();
      this.requestDownloadEncrypted = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, requestDownloadEncryptedAddress, type$iv, typeReference, requestDownloadEncryptedReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$22(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "transferData";
      byte[] transferDataAddressRaw = new byte[]{54};
      byte[] transferDataAddress = transferDataAddressRaw;
      type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
      Bes2UdsDataType retType$ivxxx = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$23();
      this.transferData = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, transferDataAddress, type$iv, typeReference, retType$ivxxx, new Bes2ComponentAddresses$special$$inlined$CallableDp$24(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "transferExit";
      byte[] transferExitAddressRaw = new byte[]{55};
      byte[] transferExitAddress = transferExitAddressRaw;
      type$iv = Bes2UdsDataType.Void.INSTANCE;
      Bes2UdsDataType retType$ivxxxx = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$25();
      this.transferExit = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, transferExitAddress, type$iv, typeReference, retType$ivxxxx, new Bes2ComponentAddresses$special$$inlined$CallableDp$26(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "checkMemory";
      byte[] checkMemoryAddressRaw = new byte[]{49, 1, 2, 2};
      byte[] checkMemoryAddress = checkMemoryAddressRaw;
      type$iv = Bes2UdsDataType.UdsBytes.INSTANCE;
      Bes2UdsDataType checkMemoryReturnType = Bes2UdsDataType.UdsBytes.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$27();
      this.checkMemory = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, checkMemoryAddress, type$iv, typeReference, checkMemoryReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$28(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "checkProgrammingDependencies";
      byte[] checkProgrammingDependenciesAddressRaw = new byte[]{49, 1, -1, 1};
      byte[] checkProgrammingDependenciesAddress = checkProgrammingDependenciesAddressRaw;
      type$iv = Bes2UdsDataType.Void.INSTANCE;
      Bes2UdsDataType checkProgrammingDependenciesReturnType = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$29();
      this.checkProgrammingDependencies = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, checkProgrammingDependenciesAddress, type$iv, typeReference, checkProgrammingDependenciesReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$30(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "hardReset";
      byte[] hardResetAddressRaw = new byte[]{17, 1};
      byte[] hardResetAddress = hardResetAddressRaw;
      type$iv = Bes2UdsDataType.Void.INSTANCE;
      Bes2UdsDataType retType$ivxxxxx = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$31();
      this.hardReset = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, hardResetAddress, type$iv, typeReference, retType$ivxxxxx, new Bes2ComponentAddresses$special$$inlined$CallableDp$32(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "enableRxAndTx";
      byte[] enableRxAndTxAddressRaw = new byte[]{40, 0, 3};
      byte[] enableRxAndTxAddress = enableRxAndTxAddressRaw;
      type$iv = Bes2UdsDataType.Void.INSTANCE;
      Bes2UdsDataType enableRxAndTxReturnType = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$33();
      this.enableRxAndTx = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, enableRxAndTxAddress, type$iv, typeReference, enableRxAndTxReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$34(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "disableRxAndTx";
      byte[] disableRxAndTxAddressRaw = new byte[]{40, 3, 3};
      byte[] disableRxAndTxAddress = disableRxAndTxAddressRaw;
      type$iv = Bes2UdsDataType.Void.INSTANCE;
      Bes2UdsDataType disableRxAndTxReturnType = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$35();
      this.disableRxAndTx = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, disableRxAndTxAddress, type$iv, typeReference, disableRxAndTxReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$36(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "prepareProgramming";
      byte[] prepareProgrammingAddressRaw = new byte[]{49, 1, -30, 2};
      byte[] prepareProgrammingAddress = prepareProgrammingAddressRaw;
      type$iv = Bes2UdsDataType.Void.INSTANCE;
      Bes2UdsDataType prepareProgrammingReturnType = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$37();
      this.prepareProgramming = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, prepareProgrammingAddress, type$iv, typeReference, prepareProgrammingReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$38(), 0, 128, null
      );
      this_$iv = Bes2UdsDataPoint.Companion;
      $this$CallableDp$iv = this;
      name$iv = "checkProgrammingPreconditions";
      byte[] checkProgrammingPreconditionsAddressRaw = new byte[]{49, 1, 2, 3};
      byte[] checkProgrammingPreconditionsAddress = checkProgrammingPreconditionsAddressRaw;
      type$iv = Bes2UdsDataType.Void.INSTANCE;
      Bes2UdsDataType checkProgrammingPreconditionsReturnType = Bes2UdsDataType.Void.INSTANCE;
      $i$f$jacksonTypeRef = 0;
      typeReference = new Bes2ComponentAddresses$special$$inlined$CallableDp$39();
      this.checkProgrammingPreconditions = new Bes2UdsDataPoint.CallableDp<>(
         name$iv, $this$CallableDp$iv, checkProgrammingPreconditionsAddress, type$iv, typeReference, checkProgrammingPreconditionsReturnType, new Bes2ComponentAddresses$special$$inlined$CallableDp$40(), 0, 128, null
      );
   }

   public final short getTxId() {
      return this.txId;
   }

   public final short getRxId() {
      return this.rxId;
   }

   @NotNull
   public abstract String getName();

   @NotNull
   public Bes2UdsDataPoint.ReadableDp<Bes2ComponentType> getComponentType() {
      return this.componentType;
   }

   @NotNull
   public Bes2UdsDataPoint.ReadableDp<byte[]> getSerialNumber() {
      return this.serialNumber;
   }

   @NotNull
   public Bes2UdsDataPoint.ReadableDp<Bes2ComponentContext> getContext() {
      return this.context;
   }

   @NotNull
   public Bes2UdsDataPoint.ReadableDp<String> getProductCode() {
      return this.productCode;
   }

   @NotNull
   public Bes2UdsDataPoint.ReadableDp<String> getPartNumber() {
      return this.partNumber;
   }

   @NotNull
   public Bes2UdsDataPoint.ReadableDp<Semver> getHardwareVersion() {
      return this.hardwareVersion;
   }

   @NotNull
   public Bes2UdsDataPoint.ReadableDp<Semver> getSoftwareVersion() {
      return this.softwareVersion;
   }

   @NotNull
   public Bes2UdsDataPoint.ReadableDp<LocalDate> getManufacturingDate() {
      return this.manufacturingDate;
   }

   @NotNull
   public final Bes2UdsDataPoint.ReadableDp<Boolean> isSampleSoftware() {
      return this.isSampleSoftware;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<UdsSession, Unit> getEnterSession() {
      return this.enterSession;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<Unit, Unit> getTesterPresent() {
      return this.testerPresent;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<AccessLevel, SeedResponse> getRequestSeed() {
      return this.requestSeed;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<KeyResponse, Unit> getSendKey() {
      return this.sendKey;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<Unit, Unit> getDtcSettingOn() {
      return this.dtcSettingOn;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<Unit, Unit> getDtcSettingOff() {
      return this.dtcSettingOff;
   }

   @NotNull
   public final Bes2UdsDataPoint.WritableDp<UShort> getEepromManagerId() {
      return this.eepromManagerId;
   }

   @NotNull
   public final Bes2UdsDataPoint.ReadableDp<Semver> getEepromVersion() {
      return this.eepromVersion;
   }

   @NotNull
   public final Bes2UdsDataPoint.ReadableDp<byte[]> getEepromSerialNumber() {
      return this.eepromSerialNumber;
   }

   @NotNull
   public final Bes2UdsDataPoint.ReadableDp<String> getEepromPartNumber() {
      return this.eepromPartNumber;
   }

   @NotNull
   public final Bes2UdsDataPoint.ReadableDp<Bes2ComponentType> getEepromComponentType() {
      return this.eepromComponentType;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<Unit, List<DtcResponse>> getReadErrorMemory() {
      return this.readErrorMemory;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<Unit, Unit> getClearErrorMemory() {
      return this.clearErrorMemory;
   }

   @NotNull
   public final Bes2UdsDataPoint.WritableDp<byte[]> getFingerprint() {
      return this.fingerprint;
   }

   @NotNull
   public Bes2UdsDataPoint.CallableDp<byte[], Unit> getEraseMemory() {
      return this.eraseMemory;
   }

   @NotNull
   public Bes2UdsDataPoint.CallableDp<byte[], byte[]> getRequestDownload() {
      return this.requestDownload;
   }

   @NotNull
   public Bes2UdsDataPoint.CallableDp<byte[], byte[]> getRequestDownloadEncrypted() {
      return this.requestDownloadEncrypted;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<byte[], Unit> getTransferData() {
      return this.transferData;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<Unit, Unit> getTransferExit() {
      return this.transferExit;
   }

   @NotNull
   public Bes2UdsDataPoint.CallableDp<byte[], byte[]> getCheckMemory() {
      return this.checkMemory;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<Unit, Unit> getCheckProgrammingDependencies() {
      return this.checkProgrammingDependencies;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<Unit, Unit> getHardReset() {
      return this.hardReset;
   }

   @NotNull
   public Bes2UdsDataPoint.CallableDp<Unit, Unit> getEnableRxAndTx() {
      return this.enableRxAndTx;
   }

   @NotNull
   public Bes2UdsDataPoint.CallableDp<Unit, Unit> getDisableRxAndTx() {
      return this.disableRxAndTx;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<Unit, Unit> getPrepareProgramming() {
      return this.prepareProgramming;
   }

   @NotNull
   public final Bes2UdsDataPoint.CallableDp<Unit, Unit> getCheckProgrammingPreconditions() {
      return this.checkProgrammingPreconditions;
   }

   public Bes2ComponentAddresses(short txId, short rxId, DefaultConstructorMarker $constructor_marker) {
      this(txId, rxId);
   }
}
