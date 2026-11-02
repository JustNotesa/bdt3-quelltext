package com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.DtcResponse;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.KeyResponse;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.SeedResponse;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.StatisticComponentCodeArgs;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.StatisticComponentCodeResult;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.UdsSession;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.Bes2UdsAdapterImpl;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.data.AbsWssTestStatus;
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
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentContext;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2GearboxType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2LockStatus;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ModelYear;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2VendorId;
import com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel;
import com.vdurmont.semver4j.Semver;
import java.nio.ByteBuffer;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\fH\u0002J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\b\u001a\u00020\fH\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\fH\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\fH\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\fH\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\fH\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\fH\u0002J2\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u0002H!0\u001f\"\b\b\u0000\u0010!*\u00020\u00012\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H!0#2\u0006\u0010\b\u001a\u00020\fJ\u0018\u0010$\u001a\u00020%2\u0006\u0010\"\u001a\u00020&2\u0006\u0010\b\u001a\u00020\fH\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010\b\u001a\u00020\fH\u0002J\u0010\u0010)\u001a\u00020*2\u0006\u0010\b\u001a\u00020\fH\u0002J\u0010\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u000bH\u0002J\u0010\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u0010H\u0002J\u0016\u0010/\u001a\u00020\f2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0010\u00101\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u0017H\u0002J\u0010\u00102\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u001bH\u0002J\u0010\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\u001dH\u0002J+\u00105\u001a\u00020\f\"\b\b\u0000\u0010!*\u00020\u00012\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H!0#2\u0006\u0010,\u001a\u0002H!\u00a2\u0006\u0002\u00106J\u0018\u00107\u001a\u00020\f2\u0006\u0010\"\u001a\u00020&2\u0006\u0010,\u001a\u00020%H\u0002J\u0010\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020(H\u0002J\u0018\u0010:\u001a\u00020\f2\u0006\u0010\"\u001a\u00020;2\u0006\u0010,\u001a\u00020\u000bH\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006<",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2DeSerializer;",
         "",
         "()V",
         "LOGGER",
         "Lorg/slf4j/Logger;",
         "kotlin.jvm.PlatformType",
         "decodeAccessLevel",
         "Lcom/bosch/ebike/diagnostic/service/bes2/security/api/AccessLevel;",
         "data",
         "",
         "decodeBcd",
         "",
         "",
         "decodeBui330FlashState",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Bui330FlashState;",
         "decodeDateTime",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDateTime;",
         "decodeErrorMemory",
         "",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/DtcResponse;",
         "decodeKeyResponse",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/KeyResponse;",
         "decodeManufactureDate",
         "Ljava/time/LocalDate;",
         "decodeSeedResponse",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/SeedResponse;",
         "decodeSemver",
         "Lcom/vdurmont/semver4j/Semver;",
         "decodeSpeedEventCounter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSpeedCounter;",
         "deserialize",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "T",
         "typeEnum",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
         "deserializeFixedPoint",
         "",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$FixedPoint;",
         "deserializeLockStatus",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2LockStatus;",
         "deserializeRearWheelCircumference",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduRearWheelCircumferenceData;",
         "encodeBcd",
         "value",
         "encodeDateTime",
         "dateTime",
         "encodeErrorMemory",
         "dtcList",
         "encodeManufactureDate",
         "encodeSemver",
         "encodeSpeedEventCounter",
         "speedCounter",
         "serialize",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;Ljava/lang/Object;)[B",
         "serializeFixedPoint",
         "serializeLockStatus",
         "status",
         "serializeString",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsString;",
         "eds-adapter-bes2"
   }
)
public final class Bes2DeSerializer {
   @NotNull
   public static final Bes2DeSerializer INSTANCE = new Bes2DeSerializer();
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2UdsAdapterImpl.class);

   private Bes2DeSerializer() {
   }

   @NotNull
   public final <T> byte[] serialize(@NotNull Bes2UdsDataType<T> typeEnum, @NotNull T value) {
      Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
      Intrinsics.checkNotNullParameter(value, "value");
      Bes2UdsDataType dataType = typeEnum;
      byte[] serializedBytes;
      if (dataType instanceof Bes2UdsDataType.UdsString) {
         Bes2UdsDataType.UdsString stringType = (Bes2UdsDataType.UdsString)typeEnum;
         serializedBytes = this.serializeString(stringType, (String)value);
      } else if (dataType instanceof Bes2UdsDataType.Session) {
         byte it = ((UdsSession)value).getId();
         byte[] $i$f$castx = new byte[]{it};
         serializedBytes = $i$f$castx;
      } else if (dataType instanceof Bes2UdsDataType.Void) {
         serializedBytes = new byte[0];
      } else if (dataType instanceof Bes2UdsDataType.Version) {
         Bes2UdsDataType this_$iv = Bes2UdsDataType.Version.INSTANCE;
         serializedBytes = this.encodeSemver((Semver)value);
      } else if (dataType instanceof Bes2UdsDataType.ManufactureDate) {
         Bes2UdsDataType this_$iv = Bes2UdsDataType.ManufactureDate.INSTANCE;
         serializedBytes = this.encodeManufactureDate((LocalDate)value);
      } else if (dataType instanceof Bes2UdsDataType.UdsBoolean) {
         if ((Boolean)value) {
            byte[] trueBytes = new byte[]{1};
            serializedBytes = trueBytes;
         } else {
            byte[] falseBytes = new byte[]{0};
            serializedBytes = falseBytes;
         }
      } else if (dataType instanceof Bes2UdsDataType.UdsI8) {
         byte[] i8Bytes = new byte[1];
         i8Bytes[0] = ((Number)value).byteValue();
         serializedBytes = i8Bytes;
      } else if (dataType instanceof Bes2UdsDataType.DecimalString) {
         Bes2UdsDataType this_$iv = Bes2UdsDataType.DecimalString.INSTANCE;
         serializedBytes = this.encodeBcd((String)value);
      } else if (dataType instanceof Bes2UdsDataType.ComponentType) {
         byte[] componentTypeBytes = new byte[1];
         componentTypeBytes[0] = ((Bes2ComponentType)value).getId();
         serializedBytes = componentTypeBytes;
      } else if (dataType instanceof Bes2UdsDataType.ComponentContext) {
         byte[] componentContextBytes = new byte[1];
         componentContextBytes[0] = ((Bes2ComponentContext)value).getId();
         serializedBytes = componentContextBytes;
      } else if (dataType instanceof Bes2UdsDataType.BaudRate) {
         byte[] baudRateBytes = new byte[1];
         baudRateBytes[0] = ((Bes2CanBaudRate)value).getId();
         serializedBytes = baudRateBytes;
      } else if (dataType instanceof Bes2UdsDataType.UdsAccessLevelSeedRequest) {
         byte[] seedRequestBytes = new byte[1];
         seedRequestBytes[0] = ((AccessLevel)value).getSeedRequestValue();
         serializedBytes = seedRequestBytes;
      } else if (dataType instanceof Bes2UdsDataType.UdsSeedResponse) {
         byte[] seedResponseBytes = new byte[1];
         seedResponseBytes[0] = ((SeedResponse)value).getLevel().getSeedRequestValue();
         int $i$f$castx = 0;
         serializedBytes = ArraysKt.plus(seedResponseBytes, ((SeedResponse)value).getSeed());
      } else if (dataType instanceof Bes2UdsDataType.UdsAccessLevelKeyResponse) {
         byte[] keyResponseBytes = new byte[1];
         keyResponseBytes[0] = ((KeyResponse)value).getLevel().getKeyResponseValue();
         int $i$f$castx = 0;
         serializedBytes = ArraysKt.plus(keyResponseBytes, ((KeyResponse)value).getKey());
      } else if (dataType instanceof Bes2UdsDataType.VendorId) {
         byte[] vendorIdBytes = new byte[1];
         vendorIdBytes[0] = ((Bes2VendorId)value).getId();
         serializedBytes = vendorIdBytes;
      } else if (dataType instanceof Bes2UdsDataType.GearboxType) {
         byte[] gearboxTypeBytes = new byte[1];
         gearboxTypeBytes[0] = ((Bes2GearboxType)value).getId();
         serializedBytes = gearboxTypeBytes;
      } else if (dataType instanceof Bes2UdsDataType.DuProductLine) {
         byte[] duProductLineBytes = new byte[1];
         duProductLineBytes[0] = ((Bes2DuProductLine)value).getId();
         serializedBytes = duProductLineBytes;
      } else if (dataType instanceof Bes2UdsDataType.UdsBytes) {
         serializedBytes = (byte[])value;
      } else if (dataType instanceof Bes2UdsDataType.FixedPoint) {
         Bes2UdsDataType.FixedPoint fixedPointType = (Bes2UdsDataType.FixedPoint)typeEnum;
         serializedBytes = this.serializeFixedPoint(fixedPointType, ((Number)value).doubleValue());
      } else if (dataType instanceof Bes2UdsDataType.UdsUI16) {
         ByteBuffer ui16Buffer = ByteBuffer.allocate(2);
         serializedBytes = ui16Buffer.putShort(KotlinBruecke.UShort_unbox$impl((UShort)value)).array();
         Intrinsics.checkNotNullExpressionValue(serializedBytes, "allocate(2).putShort(typ\u2026value).toShort()).array()");
      } else if (dataType instanceof Bes2UdsDataType.UdsUI32) {
         ByteBuffer ui32Buffer = ByteBuffer.allocate(4);
         serializedBytes = ui32Buffer.putInt(KotlinBruecke.UInt_unbox$impl((UInt)value)).array();
         Intrinsics.checkNotNullExpressionValue(serializedBytes, "allocate(4).putInt(typeE\u2026t(value).toInt()).array()");
      } else if (dataType instanceof Bes2UdsDataType.BuiDistanceUnit) {
         byte[] distanceUnitBytes = new byte[1];
         distanceUnitBytes[0] = ((Bes2BuiDistanceUnit)value).getId();
         serializedBytes = distanceUnitBytes;
      } else if (dataType instanceof Bes2UdsDataType.BuiLanguage) {
         byte[] languageBytes = new byte[1];
         languageBytes[0] = ((Bes2BuiLanguage)value).getId();
         serializedBytes = languageBytes;
      } else if (dataType instanceof Bes2UdsDataType.BuiDateTime) {
         Bes2UdsDataType this_$iv = Bes2UdsDataType.BuiDateTime.INSTANCE;
         serializedBytes = this.encodeDateTime((Bes2BuiDateTime)value);
      } else if (dataType instanceof Bes2UdsDataType.BuiDateDisplayMode) {
         byte[] dateDisplayModeBytes = new byte[1];
         dateDisplayModeBytes[0] = ((Bes2BuiDateDisplayMode)value).getId();
         serializedBytes = dateDisplayModeBytes;
      } else if (dataType instanceof Bes2UdsDataType.BuiTimeDisplayMode) {
         byte[] timeDisplayModeBytes = new byte[1];
         timeDisplayModeBytes[0] = ((Bes2BuiTimeDisplayMode)value).getId();
         serializedBytes = timeDisplayModeBytes;
      } else if (dataType instanceof Bes2UdsDataType.BduModelYear) {
         byte[] modelYearBytes = new byte[1];
         modelYearBytes[0] = ((Bes2ModelYear)value).getId();
         serializedBytes = modelYearBytes;
      } else if (dataType instanceof Bes2UdsDataType.UdsStatisticComponentCodeArgs) {
         byte[] statisticArgsBytes = new byte[2];
         statisticArgsBytes[0] = ((StatisticComponentCodeArgs)value).getBlockNum();
         statisticArgsBytes[1] = Bes2DeSerializerKt.access$toByte(((StatisticComponentCodeArgs)value).getPrivacyStatisticBlock());
         serializedBytes = statisticArgsBytes;
      } else if (dataType instanceof Bes2UdsDataType.UdsStatisticComponentCodeResult) {
         serializedBytes = ((StatisticComponentCodeResult)value).getCode();
      } else if (dataType instanceof Bes2UdsDataType.BuiPurionBatteryChargeState) {
         byte[] batteryChargeStateBytes = new byte[1];
         batteryChargeStateBytes[0] = ((Bes2BuiPurionBatteryChargeState)value).getId();
         serializedBytes = batteryChargeStateBytes;
      } else if (dataType instanceof Bes2UdsDataType.BduAbsVariant) {
         byte[] absVariantBytes = new byte[2];
         absVariantBytes[0] = ((Bes2BduAbsVariantData)value).getCode$w2LRezQ();
         absVariantBytes[1] = ((Bes2BduAbsVariantData)value).getChecksum$w2LRezQ();
         serializedBytes = absVariantBytes;
      } else if (dataType instanceof Bes2UdsDataType.BduBikeLightSwitching) {
         byte[] lightSwitchingBytes = new byte[2];
         lightSwitchingBytes[0] = Bes2DeSerializerKt.access$toByte(((Bes2BduLightSwitching)value).getAutoSwitching());
         lightSwitchingBytes[1] = Bes2DeSerializerKt.access$toByte(((Bes2BduLightSwitching)value).getDriverSwitchingAllowed());
         serializedBytes = lightSwitchingBytes;
      } else if (dataType instanceof Bes2UdsDataType.BduBikeType) {
         byte[] bikeTypeBytes = new byte[1];
         bikeTypeBytes[0] = ((Bes2BikeCategory)value).getId();
         serializedBytes = bikeTypeBytes;
      } else if (dataType instanceof Bes2UdsDataType.BduLightConfigurable) {
         byte[] lightConfigurableBytes = new byte[]{0, 0, 0, 0};
         lightConfigurableBytes[3] = Bes2DeSerializerKt.access$toByte((Boolean)value);
         serializedBytes = lightConfigurableBytes;
      } else if (dataType instanceof Bes2UdsDataType.BduLightPower) {
         byte[] lightPowerBytes = new byte[1];
         lightPowerBytes[0] = ((Bes2BduLightOutput)value).getId();
         serializedBytes = lightPowerBytes;
      } else if (dataType instanceof Bes2UdsDataType.BduRearWheelCircumference) {
         ByteBuffer rearWheelBuffer = ByteBuffer.allocate(4);
         ByteBuffer rearWheelBufferWithValue = rearWheelBuffer.putShort(((Bes2BduRearWheelCircumferenceData)value).getValue$Mh2AYeg());
         int $i$f$castx = 0;
         UShort checksum = ((Bes2BduRearWheelCircumferenceData)value).getChecksum$XRpZGF0();
         byte[] circumferenceBytes = rearWheelBufferWithValue.putShort(checksum != null ? KotlinBruecke.UShort_unbox$impl(checksum) : 0).array();
         Intrinsics.checkNotNullExpressionValue(circumferenceBytes, "allocate(4)\n        .put\u2026() ?: 0)\n        .array()");
         serializedBytes = circumferenceBytes;
      } else if (dataType instanceof Bes2UdsDataType.BduLockStatus) {
         serializedBytes = this.serializeLockStatus((Bes2LockStatus)value);
      } else if (dataType instanceof Bes2UdsDataType.BasSpeedEventCounter) {
         serializedBytes = this.encodeSpeedEventCounter((Bes2AbsSpeedCounter)value);
      } else if (dataType instanceof Bes2UdsDataType.BasWssTestStatus) {
         byte[] wssTestStatusBytes = new byte[2];
         wssTestStatusBytes[0] = ((Bes2AbsWssTestData)value).getWssTestFront().getBes2Repr();
         wssTestStatusBytes[1] = ((Bes2AbsWssTestData)value).getWssTestBack().getBes2Repr();
         serializedBytes = wssTestStatusBytes;
      } else if (dataType instanceof Bes2UdsDataType.UdsDtcResponse) {
         serializedBytes = this.encodeErrorMemory((List<DtcResponse>)value);
      } else {
         if (!(dataType instanceof Bes2UdsDataType.Bui330FlashState)) {
            throw new NoWhenBranchMatchedException();
         }

         serializedBytes = new byte[0];
      }

      return serializedBytes;
   }

   private final byte[] serializeString(Bes2UdsDataType.UdsString typeEnum, String value) {
      Object bytes = null;
      byte[] encodedBytes = value.getBytes(Charsets.ISO_8859_1);
      Intrinsics.checkNotNullExpressionValue(encodedBytes, "this as java.lang.String).getBytes(charset)");
      bytes = encodedBytes;
      Integer size = typeEnum.getSize();
      if (size != null) {
         int it = size.intValue();
         bytes = ArraysKt.plus((byte[])bytes, new byte[typeEnum.getSize() - ((Object[])bytes).length]);
      }

      return (byte[])bytes;
   }

   private final byte[] serializeLockStatus(Bes2LockStatus status) {
      return new byte[]{
         0,
         (byte)(
            (byte)(
                  Bes2DeSerializerKt.access$toByte(status.getLockingEnabled())
                     | Bes2DeSerializerKt.access$shl(Bes2DeSerializerKt.access$toByte(status.getLocked()), 1)
               )
               | Bes2DeSerializerKt.access$shl(Bes2DeSerializerKt.access$toByte(status.getSoundEnabled()), 2)
         )
      };
   }

   private final byte[] serializeFixedPoint(Bes2UdsDataType.FixedPoint typeEnum, double value) {
      long denormalizedValue = MathKt.roundToLong(value * typeEnum.getDivisor());

      byte[] bytes = (switch (Bes2DeSerializer.WhenMappings.$EnumSwitchMapping$0[typeEnum.getWidth().ordinal()]) {
         case 1 -> ByteBuffer.allocate(1).put((byte)denormalizedValue);
         case 2 -> ByteBuffer.allocate(2).putShort((short)denormalizedValue);
         case 3 -> ByteBuffer.allocate(4).putInt((int)denormalizedValue);
         case 4 -> ByteBuffer.allocate(8).putLong(denormalizedValue);
         case 5 -> ByteBuffer.allocate(1).put((byte)denormalizedValue);
         case 6 -> ByteBuffer.allocate(2).putShort((short)denormalizedValue);
         case 7 -> ByteBuffer.allocate(4).putInt((int)denormalizedValue);
         default -> throw new NoWhenBranchMatchedException();
      }).array();
      Intrinsics.checkNotNullExpressionValue(bytes, "when (typeEnum.width) {\n\u2026ue.toInt())\n    }.array()");
      return bytes;
   }

   private final byte[] encodeSemver(Semver value) {
      ByteBuffer buf = ByteBuffer.allocate(4);
      buf.put((byte)value.getMajor().intValue());
      buf.put((byte)value.getMinor().intValue());
      buf.put((byte)value.getPatch().intValue());
      String build = value.getBuild();
      buf.put(build != null ? Byte.parseByte(build) : 0);
      byte[] bytes = buf.array();
      Intrinsics.checkNotNullExpressionValue(bytes, "buf.array()");
      return bytes;
   }

   private final byte[] encodeManufactureDate(LocalDate value) {
      ByteBuffer buf = ByteBuffer.allocate(2);
      short yearBits = KotlinBruecke.UShort_constructor$impl(
         (short)KotlinBruecke.UInt_constructor$impl(KotlinBruecke.UInt_constructor$impl(value.getYear() % 2000) & 127)
      );
      short monthBits = KotlinBruecke.UShort_constructor$impl((short)(RangesKt.coerceIn(value.getMonthValue(), new IntRange(1, 12)) << 7));
      short dayBits = KotlinBruecke.UShort_constructor$impl((short)(RangesKt.coerceIn(value.getDayOfMonth(), new IntRange(1, 31)) << 11));
      short resultShort = KotlinBruecke.UShort_constructor$impl((short)(KotlinBruecke.UShort_constructor$impl((short)(yearBits | monthBits)) | dayBits));
      buf.putShort(resultShort);
      byte[] bytes = buf.array();
      Intrinsics.checkNotNullExpressionValue(bytes, "buf.array()");
      return bytes;
   }

   private final byte[] encodeBcd(String value) {
      byte[] buf;
      try {
         buf = new byte[value.length()];
         int i = 0;

         for (int length = value.length(); i < length; i++) {
            buf[i] = (byte)CharsKt.digitToInt(value.charAt(i));
         }

         buf = buf;
      } catch (NumberFormatException e) {
         LOGGER.error("Error converting value to BCD", e);
         buf = new byte[0];
      }

      return buf;
   }

   private final byte[] encodeDateTime(Bes2BuiDateTime dateTime) {
      return new byte[]{
         (byte)(dateTime.getDate().getYear() - 2000),
         (byte)dateTime.getDate().getMonthValue(),
         (byte)dateTime.getDate().getDayOfMonth(),
         (byte)dateTime.getTime().getHour(),
         (byte)dateTime.getTime().getMinute()
      };
   }

   private final byte[] encodeSpeedEventCounter(Bes2AbsSpeedCounter speedCounter) {
      ByteBuffer byteBuffer = ByteBuffer.allocate(74);
      byteBuffer.putInt(speedCounter.getFreezeTime$pVg5ArA());
      Iterable $this$forEach$iv = KotlinBruecke.UByteArray_box$impl(speedCounter.getGenerals$TcUX1vc());

      for (Object element$iv : $this$forEach$iv) {
         byte it = KotlinBruecke.UByte_unbox$impl((UByte)element$iv);
         byteBuffer.put(it);
      }

      $this$forEach$iv = KotlinBruecke.UShortArray_box$impl(speedCounter.getWscEvents$amswpOA());

      for (Object element$iv : $this$forEach$iv) {
         short it = KotlinBruecke.UShort_unbox$impl((UShort)element$iv);
         byteBuffer.putShort(it);
      }

      byteBuffer.position(52);
      $this$forEach$iv = KotlinBruecke.UShortArray_box$impl(speedCounter.getRlcEvents$amswpOA());

      for (Object element$iv : $this$forEach$iv) {
         short it = KotlinBruecke.UShort_unbox$impl((UShort)element$iv);
         byteBuffer.putShort(it);
      }

      byte[] bytes = byteBuffer.array();
      Intrinsics.checkNotNullExpressionValue(bytes, "byteBuffer.array()");
      return bytes;
   }

   private final byte[] encodeErrorMemory(List<DtcResponse> dtcList) {
      ByteBuffer byteBuffer = ByteBuffer.allocate(dtcList.size() * 4);
      Iterable $this$forEach$iv = dtcList;

      for (Object element$iv : $this$forEach$iv) {
         DtcResponse it = (DtcResponse)element$iv;
         byteBuffer.put(it.getCode());
         byteBuffer.put(it.getStatus());
      }

      byte[] bytes = byteBuffer.array();
      Intrinsics.checkNotNullExpressionValue(bytes, "byteBuffer.array()");
      return bytes;
   }

   @NotNull
   public final <T> Either<ErrorResult, T> deserialize(@NotNull Bes2UdsDataType<T> typeEnum, @NotNull byte[] data) {
      Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
      Intrinsics.checkNotNullParameter(data, "data");

      Either result;
      try {
         Bes2UdsDataType this_$iv = typeEnum;
         Object deserializedValue;
         if (!(this_$iv instanceof Bes2UdsDataType.UdsString)) {
            if (this_$iv instanceof Bes2UdsDataType.Session) {
               Object value$iv = UdsSession.EXTENDED_SESSION;
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.Void) {
               Object value$iv = Unit.INSTANCE;
               deserializedValue = Unit.INSTANCE;
            } else if (this_$iv instanceof Bes2UdsDataType.Version) {
               Object value$iv = this.decodeSemver(data);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.ManufactureDate) {
               Object value$iv = this.decodeManufactureDate(data);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsBoolean) {
               Object value$iv = data[0] == 1;
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsI8) {
               Object value$iv = data[0];
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.DecimalString) {
               Object value$iv = this.decodeBcd(data);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.ComponentType) {
               deserializedValue = Bes2ComponentType.Companion.fromId(data[data.length - 1]);
            } else if (this_$iv instanceof Bes2UdsDataType.ComponentContext) {
               deserializedValue = Bes2ComponentContext.Companion.fromId(data[0]);
            } else if (this_$iv instanceof Bes2UdsDataType.BaudRate) {
               Object value$iv = Bes2CanBaudRate.Companion.fromId(data[0]);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsAccessLevelSeedRequest) {
               Object value$iv = this.decodeAccessLevel(data[0]);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsSeedResponse) {
               Object value$iv = this.decodeSeedResponse(data);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsAccessLevelKeyResponse) {
               Object value$iv = this.decodeKeyResponse(data);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.VendorId) {
               Object value$iv = Bes2VendorId.Companion.fromId(data[0]);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.GearboxType) {
               Object value$iv = Bes2GearboxType.Companion.fromId(data[0]);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.DuProductLine) {
               Object value$iv = Bes2DuProductLine.Companion.fromId(data[data.length - 1]);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BduModelYear) {
               Object value$iv = Bes2ModelYear.Companion.fromId(data[0]);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.FixedPoint) {
               Object value$iv = this.deserializeFixedPoint((Bes2UdsDataType.FixedPoint)typeEnum, data);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsBytes) {
               deserializedValue = data;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsUI32) {
               UInt ui32Value = KotlinBruecke.UInt_box$impl(KotlinBruecke.UInt_constructor$impl(ByteBuffer.wrap(data).getInt()));
               deserializedValue = ui32Value;
            } else if (this_$iv instanceof Bes2UdsDataType.BuiDistanceUnit) {
               Object value$iv = Bes2BuiDistanceUnit.Companion.fromId(data[0]);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BuiLanguage) {
               Object value$iv = Bes2BuiLanguage.Companion.fromId(data[0]);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BuiDateTime) {
               Object value$iv = this.decodeDateTime(data);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BuiDateDisplayMode) {
               Object value$iv = Bes2BuiDateDisplayMode.Companion.fromId(data[0]);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BuiTimeDisplayMode) {
               Object value$iv = Bes2BuiTimeDisplayMode.Companion.fromId(data[0]);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsUI16) {
               UShort ui16Value = KotlinBruecke.UShort_box$impl(KotlinBruecke.UShort_constructor$impl(ByteBuffer.wrap(data).getShort()));
               deserializedValue = ui16Value;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsStatisticComponentCodeArgs) {
               StatisticComponentCodeArgs statisticArgs = new StatisticComponentCodeArgs(data[0], Bes2DeSerializerKt.access$toBoolean(data[1]));
               deserializedValue = statisticArgs;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsStatisticComponentCodeResult) {
               Object value$iv = new StatisticComponentCodeResult(data);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BuiPurionBatteryChargeState) {
               Bes2BuiPurionBatteryChargeState batteryChargeState = Bes2BuiPurionBatteryChargeState.Companion.fromId(data[0]);
               deserializedValue = batteryChargeState;
            } else if (this_$iv instanceof Bes2UdsDataType.BduAbsVariant) {
               Bes2BduAbsVariantData absVariantData = new Bes2BduAbsVariantData(
                  KotlinBruecke.UByte_constructor$impl(data[0]), KotlinBruecke.UByte_constructor$impl(data[1]), null
               );
               deserializedValue = absVariantData;
            } else if (this_$iv instanceof Bes2UdsDataType.BduBikeLightSwitching) {
               Bes2BduLightSwitching lightSwitching = new Bes2BduLightSwitching(
                  Bes2DeSerializerKt.access$toBoolean(data[0]), Bes2DeSerializerKt.access$toBoolean(data[1])
               );
               deserializedValue = lightSwitching;
            } else if (this_$iv instanceof Bes2UdsDataType.BduBikeType) {
               Object value$iv = Bes2BikeCategory.Companion.fromId(data[data.length - 1]);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BduLightConfigurable) {
               Object value$iv = ByteBuffer.wrap(data).getInt() % 2 == 1;
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BduLightPower) {
               Object value$iv = Bes2BduLightOutput.Companion.fromId(data[0]);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BduRearWheelCircumference) {
               Object value$iv = this.deserializeRearWheelCircumference(data);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BduLockStatus) {
               Object value$iv = this.deserializeLockStatus(data);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BasSpeedEventCounter) {
               Object value$iv = this.decodeSpeedEventCounter(data);
               deserializedValue = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BasWssTestStatus) {
               Bes2AbsWssTestData wssTestData = new Bes2AbsWssTestData(
                  AbsWssTestStatus.Companion.fromBes2Repr(data[0]), AbsWssTestStatus.Companion.fromBes2Repr(data[1])
               );
               deserializedValue = wssTestData;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsDtcResponse) {
               Object value$iv = this.decodeErrorMemory(data);
               deserializedValue = value$iv;
            } else {
               if (!(this_$iv instanceof Bes2UdsDataType.Bui330FlashState)) {
                  throw new NoWhenBranchMatchedException();
               }

               Object value$iv = this.decodeBui330FlashState(data);
               deserializedValue = value$iv;
            }
         } else {
            String value$iv = new String(data, Charsets.ISO_8859_1);
            CharSequence $this$trim$iv$iv = value$iv;
            int startIndex$iv$iv = 0;
            int endIndex$iv$iv = $this$trim$iv$iv.length() - 1;
            boolean startFound$iv$iv = false;

            while (startIndex$iv$iv <= endIndex$iv$iv) {
               int index$iv$iv = !startFound$iv$iv ? startIndex$iv$iv : endIndex$iv$iv;
               char it = $this$trim$iv$iv.charAt(index$iv$iv);
               boolean match$iv$iv = it == 0;
               if (!startFound$iv$iv) {
                  if (!match$iv$iv) {
                     startFound$iv$iv = true;
                  } else {
                     startIndex$iv$iv++;
                  }
               } else {
                  if (!match$iv$iv) {
                     break;
                  }

                  endIndex$iv$iv--;
               }
            }

            value$iv = $this$trim$iv$iv.subSequence(startIndex$iv$iv, endIndex$iv$iv + 1).toString();
            deserializedValue = value$iv;
         }

         Object value = deserializedValue;
         result = Either.right(value);
         Intrinsics.checkNotNullExpressionValue(result, "{\n      val value: Any =\u2026peEnum.cast(value))\n    }");
         result = result;
      } catch (Exception e) {
         Either errorResult = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(errorResult, "{\n      Either.left(Erro\u2026ExceptionThrown(e))\n    }");
         result = errorResult;
      }

      return result;
   }

   private final Bes2LockStatus deserializeLockStatus(byte[] data) {
      byte firstByte = data[1];
      byte lockingEnabled = (byte)(firstByte & 1);
      byte locked = (byte)(firstByte & 2);
      byte soundEnabled = (byte)(firstByte & 4);
      return new Bes2LockStatus(
         Bes2DeSerializerKt.access$toBoolean(lockingEnabled), Bes2DeSerializerKt.access$toBoolean(locked), Bes2DeSerializerKt.access$toBoolean(soundEnabled)
      );
   }

   private final Bes2BduRearWheelCircumferenceData deserializeRearWheelCircumference(byte[] data) {
      ByteBuffer buf = ByteBuffer.wrap(data);
      return new Bes2BduRearWheelCircumferenceData(
         KotlinBruecke.UShort_constructor$impl(buf.getShort()), KotlinBruecke.UShort_box$impl(KotlinBruecke.UShort_constructor$impl(buf.getShort())), null
      );
   }

   private final double deserializeFixedPoint(Bes2UdsDataType.FixedPoint typeEnum, byte[] data) {
      ByteBuffer buf = ByteBuffer.wrap(data);

      long denormalizedValue = switch (Bes2DeSerializer.WhenMappings.$EnumSwitchMapping$0[typeEnum.getWidth().ordinal()]) {
         case 1 -> buf.get();
         case 2 -> buf.getShort();
         case 3 -> buf.getInt();
         case 4 -> buf.getLong();
         case 5 -> KotlinBruecke.UByte_constructor$impl(buf.get()) & 255L;
         case 6 -> KotlinBruecke.UShort_constructor$impl(buf.getShort()) & 65535L;
         case 7 -> KotlinBruecke.UInt_constructor$impl(buf.getInt()) & 4294967295L;
         default -> throw new NoWhenBranchMatchedException();
      };
      return (double)denormalizedValue / typeEnum.getDivisor();
   }

   private final KeyResponse decodeKeyResponse(byte[] data) {
      AccessLevel level = this.decodeAccessLevel(data[0]);
      byte[] key = CollectionsKt.toByteArray(ArraysKt.slice((byte[])data, RangesKt.until((int)1, (int)data.length)));
      return new KeyResponse(level, key);
   }

   private final SeedResponse decodeSeedResponse(byte[] data) {
      AccessLevel level = this.decodeAccessLevel(data[0]);
      byte[] seed = CollectionsKt.toByteArray(ArraysKt.slice((byte[])data, RangesKt.until((int)1, (int)data.length)));
      return new SeedResponse(level, seed);
   }

   private final AccessLevel decodeAccessLevel(byte data) {
      AccessLevel[] levels = AccessLevel.values();
      int index = 0;
      int length = levels.length;

      AccessLevel level;
      while (true) {
         if (index >= length) {
            level = null;
            break;
         }

         AccessLevel candidate = levels[index];
         AccessLevel it = candidate;
         if (it.getSeedRequestValue() == data || it.getKeyResponseValue() == data) {
            level = candidate;
            break;
         }

         index++;
      }

      Intrinsics.checkNotNull(level);
      return level;
   }

   private final Semver decodeSemver(byte[] data) {
      ByteBuffer buf = ByteBuffer.wrap(data);
      byte major = KotlinBruecke.UByte_constructor$impl(buf.get());
      byte minor = KotlinBruecke.UByte_constructor$impl(buf.get());
      byte bugfix = KotlinBruecke.UByte_constructor$impl(buf.get());
      byte internal = KotlinBruecke.UByte_constructor$impl(buf.get());
      return new Semver(
         KotlinBruecke.UByte_toString$impl(major)
            + "."
            + KotlinBruecke.UByte_toString$impl(minor)
            + "."
            + KotlinBruecke.UByte_toString$impl(bugfix)
            + "+"
            + KotlinBruecke.UByte_toString$impl(internal)
      );
   }

   private final LocalDate decodeManufactureDate(byte[] data) {
      LocalDate date;
      switch (data.length) {
         case 2: {
            int inputShort = KotlinBruecke.UInt_constructor$impl(ByteBuffer.wrap(data).getShort());
            int year = KotlinBruecke.UInt_constructor$impl(inputShort & 127) + 2000;
            int month = RangesKt.coerceIn(KotlinBruecke.UInt_constructor$impl(KotlinBruecke.UInt_constructor$impl(inputShort >>> 7) & 15), new IntRange(1, 12));
            int day = RangesKt.coerceIn(KotlinBruecke.UInt_constructor$impl(KotlinBruecke.UInt_constructor$impl(inputShort >>> 11) & 31), new IntRange(1, 31));
            date = LocalDate.of(year, month, day);
            Intrinsics.checkNotNullExpressionValue(date, "{\n        val inputShort\u2026year, month, day)\n      }");
            break;
         }
         case 3: {
            int year = data[0] + 2000;
            int month = data[1];
            int day = data[2];
            date = LocalDate.of(year, month, day);
            Intrinsics.checkNotNullExpressionValue(date, "{\n        val year = dat\u2026year, month, day)\n      }");
            break;
         }
         case 4: {
            ByteBuffer buf = ByteBuffer.wrap(data);
            int day = buf.get();
            int month = buf.get();
            int year = buf.getShort();
            date = LocalDate.of(year, month, day);
            Intrinsics.checkNotNullExpressionValue(date, "{\n        val buf = Byte\u2026year, month, day)\n      }");
            break;
         }
         default:
            date = LocalDate.of(1, 1, 1);
            Intrinsics.checkNotNullExpressionValue(date, "{\n        LocalDate.of(1, 1, 1)\n      }");
      }

      return date;
   }

   private final String decodeBcd(byte[] data) {
      String bcdString = "";
      int index = 0;

      for (int length = data.length; index < length; index++) {
         byte byte_ = data[index];
         bcdString = bcdString + byte_;
      }

      return bcdString;
   }

   private final Bes2BuiDateTime decodeDateTime(byte[] data) {
      LocalDate date = LocalDate.of(data[0] + 2000, data[1], data[2]);
      Intrinsics.checkNotNullExpressionValue(date, "of(data[0].toInt() + 200\u2026toInt(), data[2].toInt())");
      LocalTime time = LocalTime.of(data[3], data[4]);
      Intrinsics.checkNotNullExpressionValue(time, "of(data[3].toInt(), data[4].toInt())");
      return new Bes2BuiDateTime(date, time);
   }

   private final Bes2AbsSpeedCounter decodeSpeedEventCounter(byte[] data) {
      int freezeTime = KotlinBruecke.UInt_constructor$impl(ByteBuffer.wrap(data).getInt());
      byte[] generalsSource = data;
      byte rlcEvents = 4;
      byte it = 8;
      byte[] generalsBytes = ArraysKt.copyOfRange(generalsSource, rlcEvents, it);
      generalsBytes = Arrays.copyOf(generalsBytes, generalsBytes.length);
      Intrinsics.checkNotNullExpressionValue(generalsBytes, "copyOf(this, size)");
      byte[] generals = KotlinBruecke.UByteArray_constructor$impl(generalsBytes);
      short[] wscEventsBuffer = new short[11];
      short[] itx = wscEventsBuffer;
      byte[] $i$a$$also$Bes2DeSerializer$decodeSpeedEventCounter$rlcEvents$1 = data;
      byte wscEventsStart = 8;
      byte rangeBound = 30;
      ByteBuffer.wrap(ArraysKt.copyOfRange($i$a$$also$Bes2DeSerializer$decodeSpeedEventCounter$rlcEvents$1, wscEventsStart, rangeBound)).asShortBuffer().get(itx);
      short[] wscEvents = KotlinBruecke.UShortArray_constructor$impl(wscEventsBuffer);
      short[] rlcEventsBuffer = new short[11];
      short[] itxx = rlcEventsBuffer;
      byte[] rlcEventsSource = data;
      rangeBound = 52;
      byte rlcEventsEnd = 74;
      ByteBuffer.wrap(ArraysKt.copyOfRange(rlcEventsSource, rangeBound, rlcEventsEnd)).asShortBuffer().get(itxx);
      short[] rlcEventsx = KotlinBruecke.UShortArray_constructor$impl(rlcEventsBuffer);
      return new Bes2AbsSpeedCounter(freezeTime, generals, wscEvents, rlcEventsx, null);
   }

   private final List<DtcResponse> decodeErrorMemory(byte[] data) {
      List result = new ArrayList();
      int lastIndex = data.length + -1;
      int i = 0;
      int lastProgressionIndex = ProgressionUtilKt.getProgressionLastElement(0, lastIndex, 4);
      if (i <= lastProgressionIndex) {
         while (true) {
            byte status = data[i + 3];
            byte[] dataArray = data;
            int statusIndex = i + 3;
            DtcResponse dtc = new DtcResponse(status, ArraysKt.copyOfRange((byte[])dataArray, i, statusIndex));
            result.add(dtc);
            if (i == lastProgressionIndex) {
               break;
            }

            i += 4;
         }
      }

      return result;
   }

   private final Bes2Bui330FlashState decodeBui330FlashState(byte[] data) {
      return new Bes2Bui330FlashState(Bes2DeSerializerKt.access$toBoolean(data[0]), data[1], data[2]);
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      private WhenMappings() {
      }

      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.values().length];
         mapping[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.I8.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.I16.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.I32.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.I64.ordinal()] = 4;
         mapping[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.U8.ordinal()] = 5;
         mapping[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.U16.ordinal()] = 6;
         mapping[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.U32.ordinal()] = 7;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
