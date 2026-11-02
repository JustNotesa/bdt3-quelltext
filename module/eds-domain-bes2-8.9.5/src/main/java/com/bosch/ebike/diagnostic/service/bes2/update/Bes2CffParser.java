package com.bosch.ebike.diagnostic.service.bes2.update;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffApplicationInfo;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffBinaryInfo;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffContainer;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffFirmwareInfo;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashBlock;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashDataSet;
import com.vdurmont.semver4j.Semver;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.FileSystem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0002+,B\u0005\u00a2\u0006\u0002\u0010\u0002JB\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J2\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ2\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ,\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J$\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J2\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ4\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J4\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J \u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J0\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\u00042\u0006\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0#H\u0002J\u0010\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\fH\u0002\u00a8\u0006-",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2CffParser;",
         "",
         "()V",
         "getApplicationWithFlashDriver",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;",
         "cff",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffContainer;",
         "type",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "swVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "allowSameVersion",
         "",
         "productLine",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "parameterId",
         "",
         "getBasFirmware",
         "getBuiFirmware",
         "getCompatibleApplication",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffApplicationInfo;",
         "getCompatibleFirmware",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffFirmwareInfo;",
         "getCompatibleFlashDriver",
         "getFirmwareWithFlashDriver",
         "getFlashDataSetWithChecksum",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;",
         "info",
         "getFlashDataSetWithSignature",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffBinaryInfo;",
         "isVersionApplicable",
         "cffVersion",
         "parseIntelHexBinary",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashBlock;",
         "data",
         "",
         "blockSizes",
         "",
         "softwareVersionCorrected",
         "version",
         "Companion",
         "Errors",
         "eds-domain-bes2"
   }
)
public final class Bes2CffParser {
   @NotNull
   public static final Bes2CffParser.Companion Companion = new Bes2CffParser.Companion(null);
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2CffParser.class);
   @NotNull
   private static final String NO_COMPATIBLE_DATA = "No compatible data found";
   @NotNull
   private static final String NO_NEW_FIRMWARE = "No newer firmware found";

   @NotNull
   public final Either<ErrorResult, Bes2FlashData> getBuiFirmware(
      @NotNull CffContainer cff, @NotNull Bes2ComponentType type, @NotNull Semver swVersion, boolean allowSameVersion
   ) {
      Intrinsics.checkNotNullParameter(cff, "cff");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(swVersion, "swVersion");
      Either flashDataResult = this.getCompatibleFirmware(cff, type).andThen(lp$0 -> Bes2CffParser.getBuiFirmware$lambda$1(this, cff, swVersion, allowSameVersion, (com.bosch.ebike.diagnostic.service.bes2.container.cff.CffFirmwareInfo)lp$0));
      Intrinsics.checkNotNullExpressionValue(flashDataResult, "getCompatibleFirmware(cf\u2026Data = it))\n      }\n    }");
      return flashDataResult;
   }

   @NotNull
   public final Either<ErrorResult, Bes2FlashData> getBasFirmware(
      @NotNull CffContainer cff, @NotNull Bes2ComponentType type, @NotNull Semver swVersion, boolean allowSameVersion
   ) {
      Intrinsics.checkNotNullParameter(cff, "cff");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(swVersion, "swVersion");
      Either flashDataResult = this.getCompatibleFirmware(cff, type).andThen(lp$0 -> Bes2CffParser.getBasFirmware$lambda$3(this, cff, swVersion, allowSameVersion, (com.bosch.ebike.diagnostic.service.bes2.container.cff.CffFirmwareInfo)lp$0));
      Intrinsics.checkNotNullExpressionValue(flashDataResult, "getCompatibleFirmware(cf\u2026Data = it))\n      }\n    }");
      return flashDataResult;
   }

   @NotNull
   public final Either<ErrorResult, Bes2FlashData> getFirmwareWithFlashDriver(
      @NotNull CffContainer cff, @NotNull Bes2ComponentType type, @NotNull Semver swVersion, boolean allowSameVersion
   ) {
      Intrinsics.checkNotNullParameter(cff, "cff");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(swVersion, "swVersion");
      Either flashDataResult = this.getCompatibleFlashDriver(cff, type).andThen(lp$0 -> Bes2CffParser.getFirmwareWithFlashDriver$lambda$6(this, cff, swVersion, allowSameVersion, type, (com.bosch.ebike.diagnostic.service.bes2.container.cff.CffFirmwareInfo)lp$0));
      Intrinsics.checkNotNullExpressionValue(flashDataResult, "getCompatibleFlashDriver\u2026)\n        }\n      }\n    }");
      return flashDataResult;
   }

   @NotNull
   public final Either<ErrorResult, Bes2FlashData> getApplicationWithFlashDriver(
      @NotNull CffContainer cff,
      @NotNull Bes2ComponentType type,
      @NotNull Semver swVersion,
      boolean allowSameVersion,
      @NotNull Bes2DuProductLine productLine,
      @NotNull String parameterId
   ) {
      Intrinsics.checkNotNullParameter(cff, "cff");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(swVersion, "swVersion");
      Intrinsics.checkNotNullParameter(productLine, "productLine");
      Intrinsics.checkNotNullParameter(parameterId, "parameterId");
      Either flashDataResult = this.getCompatibleFlashDriver(cff, type).andThen(lp$0 -> Bes2CffParser.getApplicationWithFlashDriver$lambda$9(this, cff, swVersion, allowSameVersion, productLine, parameterId, (com.bosch.ebike.diagnostic.service.bes2.container.cff.CffFirmwareInfo)lp$0));
      Intrinsics.checkNotNullExpressionValue(flashDataResult, "getCompatibleFlashDriver\u2026)\n        }\n      }\n    }");
      return flashDataResult;
   }

   private final Either<ErrorResult, Bes2FlashDataSet> getFlashDataSetWithChecksum(
      CffContainer cff, CffFirmwareInfo info, Semver swVersion, boolean allowSameVersion
   ) {
      if (this.isVersionApplicable(info.getSoftwareVersion(), swVersion, allowSameVersion)) {
         Either flashDataSetResult = cff.openContainer(new Bes2CffParser.getFlashDataSetWithChecksum$1(cff, info))
            .andThen(lp$0 -> Bes2CffParser.getFlashDataSetWithChecksum$lambda$10(this, info, (byte[])lp$0))
            .andThen(lp$0 -> Bes2CffParser.getFlashDataSetWithChecksum$lambda$11(info, (java.util.List)lp$0));
         Intrinsics.checkNotNullExpressionValue(flashDataSetResult, "cff: CffContainer, info:\u2026nfo.isEncrypted))\n      }");
         return flashDataSetResult;
      } else {
         LOGGER.info("No newer firmware found");
         Either leftResult = Either.left(Bes2CffParser.Errors.NoNewerFirmwareFound.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(leftResult, "left(Errors.NoNewerFirmwareFound)");
         return leftResult;
      }
   }

   private final Either<ErrorResult, Bes2FlashDataSet> getFlashDataSetWithSignature(
      CffContainer cff, CffBinaryInfo info, Semver swVersion, boolean allowSameVersion
   ) {
      if (this.isVersionApplicable(info.getSoftwareVersion(), swVersion, allowSameVersion)) {
         Either flashDataSetResult = cff.openContainer(new Bes2CffParser.getFlashDataSetWithSignature$1(cff, info))
            .andThen(lp$0 -> Bes2CffParser.getFlashDataSetWithSignature$lambda$12(this, info, (byte[])lp$0))
            .andThen(lp$0 -> Bes2CffParser.getFlashDataSetWithSignature$lambda$13(info, (java.util.List)lp$0));
         Intrinsics.checkNotNullExpressionValue(flashDataSetResult, "cff: CffContainer, info:\u2026nfo.isEncrypted))\n      }");
         return flashDataSetResult;
      } else {
         LOGGER.info("No newer firmware found");
         Either leftResult = Either.left(Bes2CffParser.Errors.NoNewerFirmwareFound.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(leftResult, "left(Errors.NoNewerFirmwareFound)");
         return leftResult;
      }
   }

   private final Either<ErrorResult, CffFirmwareInfo> getCompatibleFirmware(CffContainer cff, Bes2ComponentType type) {
      for (CffFirmwareInfo info : cff.getAllFirmwareData()) {
         if (info.isCompatible(type)) {
            Either rightResult = Either.right(info);
            Intrinsics.checkNotNullExpressionValue(rightResult, "right(info)");
            return rightResult;
         }
      }

      LOGGER.error("No compatible data found");
      Either leftResult = Either.left(Bes2CffParser.Errors.NoCompatibleFirmwareFound.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(leftResult, "left(Errors.NoCompatibleFirmwareFound)");
      return leftResult;
   }

   private final Either<ErrorResult, CffFirmwareInfo> getCompatibleFlashDriver(CffContainer cff, Bes2ComponentType type) {
      for (CffFirmwareInfo info : cff.getAllFlashDriverData()) {
         if (info.isCompatible(type)) {
            Either rightResult = Either.right(info);
            Intrinsics.checkNotNullExpressionValue(rightResult, "right(info)");
            return rightResult;
         }
      }

      LOGGER.error("No compatible data found");
      Either leftResult = Either.left(Bes2CffParser.Errors.NoCompatibleFirmwareFound.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(leftResult, "left(Errors.NoCompatibleFirmwareFound)");
      return leftResult;
   }

   private final Either<ErrorResult, CffApplicationInfo> getCompatibleApplication(CffContainer cff, Bes2DuProductLine productLine, String parameterId) {
      for (CffApplicationInfo info : cff.getAllApplicationData()) {
         if (info.getProductLine() == productLine && Intrinsics.areEqual(info.getParameterId(), parameterId)) {
            Either rightResult = Either.right(info);
            Intrinsics.checkNotNullExpressionValue(rightResult, "right(info)");
            return rightResult;
         }
      }

      LOGGER.error("No compatible data found");
      Either leftResult = Either.left(Bes2CffParser.Errors.NoCompatibleFirmwareFound.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(leftResult, "left(Errors.NoCompatibleFirmwareFound)");
      return leftResult;
   }

   private final Either<ErrorResult, List<Bes2FlashBlock>> parseIntelHexBinary(byte[] data, List<Integer> blockSizes) {
      String hexFile = new String(data, Charsets.UTF_8);

      Either flashBlocksResult;
      try {
         List flashBlocks = IntelHexReader.readHexFile(hexFile, blockSizes);
         Either rightResult = Either.right(flashBlocks);
         Intrinsics.checkNotNullExpressionValue(rightResult, "{\n      val flashBlocks \u2026.right(flashBlocks)\n    }");
         flashBlocksResult = rightResult;
      } catch (IOException e) {
         LOGGER.error("Parsing hex firmware date failed", e);
         Either leftResult = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(leftResult, "{\n      LOGGER.error(\"Pa\u2026ExceptionThrown(e))\n    }");
         flashBlocksResult = leftResult;
      }

      return flashBlocksResult;
   }

   private final Semver softwareVersionCorrected(Semver version) {
      String versionText = version.toString();
      Intrinsics.checkNotNullExpressionValue(versionText, "version.toString()");
      return new Semver(KotlinBruecke.StringsKt_replace$default(versionText, "+", ".", false, 4, null));
   }

   private final boolean isVersionApplicable(Semver cffVersion, Semver swVersion, boolean allowSameVersion) {
      Semver componentVersion = this.softwareVersionCorrected(swVersion);
      return cffVersion.compareTo(componentVersion) > 0 || allowSameVersion && Intrinsics.areEqual(cffVersion, componentVersion);
   }

   private static final Either getBuiFirmware$lambda$1$lambda$0(Bes2FlashDataSet it) {
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return Either.right(new Bes2FlashData(null, it));
   }

   private static final Either getBuiFirmware$lambda$1(
      Bes2CffParser this$0, CffContainer $cff, Semver $swVersion, boolean $allowSameVersion, CffFirmwareInfo firmwareInfo
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($cff, "$cff");
      Intrinsics.checkNotNullParameter($swVersion, "$swVersion");
      Intrinsics.checkNotNullExpressionValue(firmwareInfo, "firmwareInfo");
      return this$0.getFlashDataSetWithChecksum($cff, firmwareInfo, $swVersion, $allowSameVersion).andThen(Bes2CffParser::getBuiFirmware$lambda$1$lambda$0);
   }

   private static final Either getBasFirmware$lambda$3$lambda$2(Bes2FlashDataSet it) {
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return Either.right(new Bes2FlashData(null, it));
   }

   private static final Either getBasFirmware$lambda$3(
      Bes2CffParser this$0, CffContainer $cff, Semver $swVersion, boolean $allowSameVersion, CffFirmwareInfo appInfo
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($cff, "$cff");
      Intrinsics.checkNotNullParameter($swVersion, "$swVersion");
      Intrinsics.checkNotNullExpressionValue(appInfo, "appInfo");
      return this$0.getFlashDataSetWithSignature($cff, appInfo, $swVersion, $allowSameVersion).andThen(Bes2CffParser::getBasFirmware$lambda$3$lambda$2);
   }

   private static final Either getFirmwareWithFlashDriver$lambda$6$lambda$5$lambda$4(
      Bes2CffParser this$0, CffContainer $cff, Semver $swVersion, boolean $allowSameVersion, CffFirmwareInfo appInfo
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($cff, "$cff");
      Intrinsics.checkNotNullParameter($swVersion, "$swVersion");
      Intrinsics.checkNotNullExpressionValue(appInfo, "appInfo");
      return this$0.getFlashDataSetWithSignature($cff, appInfo, $swVersion, $allowSameVersion);
   }

   private static final Either getFirmwareWithFlashDriver$lambda$6$lambda$5(
      Bes2CffParser this$0, CffContainer $cff, Bes2ComponentType $type, Semver $swVersion, boolean $allowSameVersion, Bes2FlashDataSet fblData
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($cff, "$cff");
      Intrinsics.checkNotNullParameter($type, "$type");
      Intrinsics.checkNotNullParameter($swVersion, "$swVersion");
      Either appData = this$0.getCompatibleFirmware($cff, $type).andThen(lp$0 -> Bes2CffParser.getFirmwareWithFlashDriver$lambda$6$lambda$5$lambda$4(this$0, $cff, $swVersion, $allowSameVersion, (com.bosch.ebike.diagnostic.service.bes2.container.cff.CffFirmwareInfo)lp$0));
      Either flashDataResult;
      if (appData.isRight()) {
         Object appDataSetRaw = appData.getRight();
         Intrinsics.checkNotNullExpressionValue(appDataSetRaw, "appData.right");
         flashDataResult = Either.right(new Bes2FlashData(fblData, (Bes2FlashDataSet)appDataSetRaw));
      } else {
         flashDataResult = Either.left(appData.getLeft());
      }

      return flashDataResult;
   }

   private static final Either getFirmwareWithFlashDriver$lambda$6(
      Bes2CffParser this$0, CffContainer $cff, Semver $swVersion, boolean $allowSameVersion, Bes2ComponentType $type, CffFirmwareInfo fblInfo
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($cff, "$cff");
      Intrinsics.checkNotNullParameter($swVersion, "$swVersion");
      Intrinsics.checkNotNullParameter($type, "$type");
      Intrinsics.checkNotNullExpressionValue(fblInfo, "fblInfo");
      return this$0.getFlashDataSetWithSignature($cff, fblInfo, $swVersion, $allowSameVersion)
         .andThen(lp$0 -> Bes2CffParser.getFirmwareWithFlashDriver$lambda$6$lambda$5(this$0, $cff, $type, $swVersion, $allowSameVersion, (com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashDataSet)lp$0));
   }

   private static final Either getApplicationWithFlashDriver$lambda$9$lambda$8$lambda$7(
      Bes2CffParser this$0, CffContainer $cff, Semver $swVersion, boolean $allowSameVersion, CffApplicationInfo appInfo
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($cff, "$cff");
      Intrinsics.checkNotNullParameter($swVersion, "$swVersion");
      Intrinsics.checkNotNullExpressionValue(appInfo, "appInfo");
      return this$0.getFlashDataSetWithSignature($cff, appInfo, $swVersion, $allowSameVersion);
   }

   private static final Either getApplicationWithFlashDriver$lambda$9$lambda$8(
      Bes2CffParser this$0,
      CffContainer $cff,
      Bes2DuProductLine $productLine,
      String $parameterId,
      Semver $swVersion,
      boolean $allowSameVersion,
      Bes2FlashDataSet fblData
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($cff, "$cff");
      Intrinsics.checkNotNullParameter($productLine, "$productLine");
      Intrinsics.checkNotNullParameter($parameterId, "$parameterId");
      Intrinsics.checkNotNullParameter($swVersion, "$swVersion");
      Either appData = this$0.getCompatibleApplication($cff, $productLine, $parameterId)
         .andThen(lp$0 -> Bes2CffParser.getApplicationWithFlashDriver$lambda$9$lambda$8$lambda$7(this$0, $cff, $swVersion, $allowSameVersion, (com.bosch.ebike.diagnostic.service.bes2.container.cff.CffApplicationInfo)lp$0));
      Either flashDataResult;
      if (appData.isRight()) {
         Object appDataSetRaw = appData.getRight();
         Intrinsics.checkNotNullExpressionValue(appDataSetRaw, "appData.right");
         flashDataResult = Either.right(new Bes2FlashData(fblData, (Bes2FlashDataSet)appDataSetRaw));
      } else {
         flashDataResult = Either.left(appData.getLeft());
      }

      return flashDataResult;
   }

   private static final Either getApplicationWithFlashDriver$lambda$9(
      Bes2CffParser this$0,
      CffContainer $cff,
      Semver $swVersion,
      boolean $allowSameVersion,
      Bes2DuProductLine $productLine,
      String $parameterId,
      CffFirmwareInfo fblInfo
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($cff, "$cff");
      Intrinsics.checkNotNullParameter($swVersion, "$swVersion");
      Intrinsics.checkNotNullParameter($productLine, "$productLine");
      Intrinsics.checkNotNullParameter($parameterId, "$parameterId");
      Intrinsics.checkNotNullExpressionValue(fblInfo, "fblInfo");
      return this$0.getFlashDataSetWithSignature($cff, fblInfo, $swVersion, $allowSameVersion)
         .andThen(lp$0 -> Bes2CffParser.getApplicationWithFlashDriver$lambda$9$lambda$8(this$0, $cff, $productLine, $parameterId, $swVersion, $allowSameVersion, (com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashDataSet)lp$0));
   }

   private static final Either getFlashDataSetWithChecksum$lambda$10(Bes2CffParser this$0, CffFirmwareInfo $info, byte[] bin) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($info, "$info");
      Intrinsics.checkNotNullExpressionValue(bin, "bin");
      return this$0.parseIntelHexBinary(bin, $info.getBlockSizes());
   }

   private static final Either getFlashDataSetWithChecksum$lambda$11(CffFirmwareInfo $info, List flashBlocks) {
      Intrinsics.checkNotNullParameter($info, "$info");
      Semver softwareVersion = $info.getSoftwareVersion();
      Intrinsics.checkNotNullExpressionValue(flashBlocks, "flashBlocks");
      return Either.right(new Bes2FlashDataSet(softwareVersion, flashBlocks, ByteBuffer.allocate(4).putInt($info.getChecksum$pVg5ArA()).array(), $info.isEncrypted()));
   }

   private static final Either getFlashDataSetWithSignature$lambda$12(Bes2CffParser this$0, CffBinaryInfo $info, byte[] bin) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($info, "$info");
      Intrinsics.checkNotNullExpressionValue(bin, "bin");
      return this$0.parseIntelHexBinary(bin, $info.getBlockSizes());
   }

   private static final Either getFlashDataSetWithSignature$lambda$13(CffBinaryInfo $info, List flashBlocks) {
      Intrinsics.checkNotNullParameter($info, "$info");
      List flashBlocksWithSize = new ArrayList();
      Iterator iterator = flashBlocks.iterator();
      int index = 0;

      while (iterator.hasNext()) {
         int n = index++;
         Bes2FlashBlock flashBlock = (Bes2FlashBlock)iterator.next();
         if (n < $info.getBlockSizes().size()) {
            flashBlocksWithSize.add(new Bes2FlashBlock(flashBlock.getAddress(), flashBlock.getData(), $info.getBlockSizes().get(n).intValue()));
         } else {
            flashBlocksWithSize.add(flashBlock);
         }
      }

      return Either.right(new Bes2FlashDataSet($info.getSoftwareVersion(), flashBlocksWithSize, $info.getCryptoInfo().getFblSignature(), $info.isEncrypted()));
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2CffParser$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "NO_COMPATIBLE_DATA",
            "",
            "NO_NEW_FIRMWARE",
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

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2CffParser$Errors;",
            "",
            "()V",
            "NoCompatibleFirmwareFound",
            "NoNewerFirmwareFound",
            "eds-domain-bes2"
      }
   )
   public abstract static class Errors {
      private Errors() {
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2CffParser$Errors$NoCompatibleFirmwareFound;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "eds-domain-bes2"
         }
      )
      public static final class NoCompatibleFirmwareFound extends ErrorResult {
         @NotNull
         public static final Bes2CffParser.Errors.NoCompatibleFirmwareFound INSTANCE = new Bes2CffParser.Errors.NoCompatibleFirmwareFound();

         private NoCompatibleFirmwareFound() {
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2CffParser$Errors$NoNewerFirmwareFound;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "eds-domain-bes2"
         }
      )
      public static final class NoNewerFirmwareFound extends ErrorResult {
         @NotNull
         public static final Bes2CffParser.Errors.NoNewerFirmwareFound INSTANCE = new Bes2CffParser.Errors.NoNewerFirmwareFound();

         private NoNewerFirmwareFound() {
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "fs", "Ljava/nio/file/FileSystem;", "invoke"}
   )
   static final class getFlashDataSetWithChecksum$1 extends Lambda<byte[]> implements Function1<FileSystem, byte[]> {
      final CffContainer $cff;
      final CffFirmwareInfo $info;

      getFlashDataSetWithChecksum$1(CffContainer $cff, CffFirmwareInfo $info) {
         super(1);
         this.$cff = $cff;
         this.$info = $info;
      }

      @NotNull
      public final byte[] invoke(@NotNull FileSystem fs) {
         Intrinsics.checkNotNullParameter(fs, "fs");
         return this.$cff.getBinaryData(fs, this.$info);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "fs", "Ljava/nio/file/FileSystem;", "invoke"}
   )
   static final class getFlashDataSetWithSignature$1 extends Lambda<byte[]> implements Function1<FileSystem, byte[]> {
      final CffContainer $cff;
      final CffBinaryInfo $info;

      getFlashDataSetWithSignature$1(CffContainer $cff, CffBinaryInfo $info) {
         super(1);
         this.$cff = $cff;
         this.$info = $info;
      }

      @NotNull
      public final byte[] invoke(@NotNull FileSystem fs) {
         Intrinsics.checkNotNullParameter(fs, "fs");
         return this.$cff.getBinaryData(fs, this.$info);
      }
   }
}
