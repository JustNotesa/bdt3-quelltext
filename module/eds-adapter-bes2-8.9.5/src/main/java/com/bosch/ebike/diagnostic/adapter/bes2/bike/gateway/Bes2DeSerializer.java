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
      Bes2UdsDataType var3 = typeEnum;
      byte[] var10000;
      if (var3 instanceof Bes2UdsDataType.UdsString) {
         Bes2UdsDataType.UdsString var10001 = (Bes2UdsDataType.UdsString)typeEnum;
         int $i$f$cast = 0;
         var10000 = this.serializeString(var10001, (String)value);
      } else if (var3 instanceof Bes2UdsDataType.Session) {
         int $i$f$cast = 0;
         byte it = ((UdsSession)value).getId();
         int $i$a$$let$Bes2DeSerializer$serialize$1 = 0;
         byte[] $i$f$castx = new byte[]{it};
         var10000 = $i$f$castx;
      } else if (var3 instanceof Bes2UdsDataType.Void) {
         var10000 = new byte[0];
      } else if (var3 instanceof Bes2UdsDataType.Version) {
         Bes2UdsDataType this_$iv = Bes2UdsDataType.Version.INSTANCE;
         int $i$f$cast = 0;
         var10000 = this.encodeSemver((Semver)value);
      } else if (var3 instanceof Bes2UdsDataType.ManufactureDate) {
         Bes2UdsDataType this_$iv = Bes2UdsDataType.ManufactureDate.INSTANCE;
         int $i$f$cast = 0;
         var10000 = this.encodeManufactureDate((LocalDate)value);
      } else if (var3 instanceof Bes2UdsDataType.UdsBoolean) {
         int $i$f$cast = 0;
         if ((Boolean)value) {
            byte[] var9 = new byte[]{1};
            var10000 = var9;
         } else {
            byte[] var10 = new byte[]{0};
            var10000 = var10;
         }
      } else if (var3 instanceof Bes2UdsDataType.UdsI8) {
         byte[] var11 = new byte[1];
         int $i$f$cast = 0;
         var11[0] = ((Number)value).byteValue();
         var10000 = var11;
      } else if (var3 instanceof Bes2UdsDataType.DecimalString) {
         Bes2UdsDataType this_$iv = Bes2UdsDataType.DecimalString.INSTANCE;
         int $i$f$cast = 0;
         var10000 = this.encodeBcd((String)value);
      } else if (var3 instanceof Bes2UdsDataType.ComponentType) {
         byte[] var13 = new byte[1];
         int $i$f$cast = 0;
         var13[0] = ((Bes2ComponentType)value).getId();
         var10000 = var13;
      } else if (var3 instanceof Bes2UdsDataType.ComponentContext) {
         byte[] var14 = new byte[1];
         int $i$f$cast = 0;
         var14[0] = ((Bes2ComponentContext)value).getId();
         var10000 = var14;
      } else if (var3 instanceof Bes2UdsDataType.BaudRate) {
         byte[] var15 = new byte[1];
         int $i$f$cast = 0;
         var15[0] = ((Bes2CanBaudRate)value).getId();
         var10000 = var15;
      } else if (var3 instanceof Bes2UdsDataType.UdsAccessLevelSeedRequest) {
         byte[] var16 = new byte[1];
         int $i$f$cast = 0;
         var16[0] = ((AccessLevel)value).getSeedRequestValue();
         var10000 = var16;
      } else if (var3 instanceof Bes2UdsDataType.UdsSeedResponse) {
         byte[] var17 = new byte[1];
         int $i$f$cast = 0;
         var17[0] = ((SeedResponse)value).getLevel().getSeedRequestValue();
         int $i$f$castx = 0;
         var10000 = ArraysKt.plus(var17, ((SeedResponse)value).getSeed());
      } else if (var3 instanceof Bes2UdsDataType.UdsAccessLevelKeyResponse) {
         byte[] var18 = new byte[1];
         int $i$f$cast = 0;
         var18[0] = ((KeyResponse)value).getLevel().getKeyResponseValue();
         int $i$f$castx = 0;
         var10000 = ArraysKt.plus(var18, ((KeyResponse)value).getKey());
      } else if (var3 instanceof Bes2UdsDataType.VendorId) {
         byte[] var19 = new byte[1];
         int $i$f$cast = 0;
         var19[0] = ((Bes2VendorId)value).getId();
         var10000 = var19;
      } else if (var3 instanceof Bes2UdsDataType.GearboxType) {
         byte[] var20 = new byte[1];
         int $i$f$cast = 0;
         var20[0] = ((Bes2GearboxType)value).getId();
         var10000 = var20;
      } else if (var3 instanceof Bes2UdsDataType.DuProductLine) {
         byte[] var21 = new byte[1];
         int $i$f$cast = 0;
         var21[0] = ((Bes2DuProductLine)value).getId();
         var10000 = var21;
      } else if (var3 instanceof Bes2UdsDataType.UdsBytes) {
         int $i$f$cast = 0;
         var10000 = (byte[])value;
      } else if (var3 instanceof Bes2UdsDataType.FixedPoint) {
         Bes2UdsDataType.FixedPoint var87 = (Bes2UdsDataType.FixedPoint)typeEnum;
         int $i$f$cast = 0;
         var10000 = this.serializeFixedPoint(var87, ((Number)value).doubleValue());
      } else if (var3 instanceof Bes2UdsDataType.UdsUI16) {
         ByteBuffer var83 = ByteBuffer.allocate(2);
         int $i$f$cast = 0;
         var10000 = var83.putShort(KotlinBruecke.UShort_unbox$impl((UShort)value)).array();
         Intrinsics.checkNotNullExpressionValue(var10000, "allocate(2).putShort(typ\u2026value).toShort()).array()");
      } else if (var3 instanceof Bes2UdsDataType.UdsUI32) {
         ByteBuffer var84 = ByteBuffer.allocate(4);
         int $i$f$cast = 0;
         var10000 = var84.putInt(KotlinBruecke.UInt_unbox$impl((UInt)value)).array();
         Intrinsics.checkNotNullExpressionValue(var10000, "allocate(4).putInt(typeE\u2026t(value).toInt()).array()");
      } else if (var3 instanceof Bes2UdsDataType.BuiDistanceUnit) {
         byte[] var22 = new byte[1];
         int $i$f$cast = 0;
         var22[0] = ((Bes2BuiDistanceUnit)value).getId();
         var10000 = var22;
      } else if (var3 instanceof Bes2UdsDataType.BuiLanguage) {
         byte[] var23 = new byte[1];
         int $i$f$cast = 0;
         var23[0] = ((Bes2BuiLanguage)value).getId();
         var10000 = var23;
      } else if (var3 instanceof Bes2UdsDataType.BuiDateTime) {
         Bes2UdsDataType this_$iv = Bes2UdsDataType.BuiDateTime.INSTANCE;
         int $i$f$cast = 0;
         var10000 = this.encodeDateTime((Bes2BuiDateTime)value);
      } else if (var3 instanceof Bes2UdsDataType.BuiDateDisplayMode) {
         byte[] var25 = new byte[1];
         int $i$f$cast = 0;
         var25[0] = ((Bes2BuiDateDisplayMode)value).getId();
         var10000 = var25;
      } else if (var3 instanceof Bes2UdsDataType.BuiTimeDisplayMode) {
         byte[] var26 = new byte[1];
         int $i$f$cast = 0;
         var26[0] = ((Bes2BuiTimeDisplayMode)value).getId();
         var10000 = var26;
      } else if (var3 instanceof Bes2UdsDataType.BduModelYear) {
         byte[] var27 = new byte[1];
         int $i$f$cast = 0;
         var27[0] = ((Bes2ModelYear)value).getId();
         var10000 = var27;
      } else if (var3 instanceof Bes2UdsDataType.UdsStatisticComponentCodeArgs) {
         byte[] var28 = new byte[2];
         int $i$f$cast = 0;
         var28[0] = ((StatisticComponentCodeArgs)value).getBlockNum();
         $i$f$cast = 0;
         var28[1] = Bes2DeSerializerKt.access$toByte(((StatisticComponentCodeArgs)value).getPrivacyStatisticBlock());
         var10000 = var28;
      } else if (var3 instanceof Bes2UdsDataType.UdsStatisticComponentCodeResult) {
         int $i$f$cast = 0;
         var10000 = ((StatisticComponentCodeResult)value).getCode();
      } else if (var3 instanceof Bes2UdsDataType.BuiPurionBatteryChargeState) {
         byte[] var29 = new byte[1];
         int $i$f$cast = 0;
         var29[0] = ((Bes2BuiPurionBatteryChargeState)value).getId();
         var10000 = var29;
      } else if (var3 instanceof Bes2UdsDataType.BduAbsVariant) {
         byte[] var30 = new byte[2];
         int $i$f$cast = 0;
         var30[0] = ((Bes2BduAbsVariantData)value).getCode$w2LRezQ();
         $i$f$cast = 0;
         var30[1] = ((Bes2BduAbsVariantData)value).getChecksum$w2LRezQ();
         var10000 = var30;
      } else if (var3 instanceof Bes2UdsDataType.BduBikeLightSwitching) {
         byte[] var31 = new byte[2];
         int $i$f$cast = 0;
         var31[0] = Bes2DeSerializerKt.access$toByte(((Bes2BduLightSwitching)value).getAutoSwitching());
         $i$f$cast = 0;
         var31[1] = Bes2DeSerializerKt.access$toByte(((Bes2BduLightSwitching)value).getDriverSwitchingAllowed());
         var10000 = var31;
      } else if (var3 instanceof Bes2UdsDataType.BduBikeType) {
         byte[] var32 = new byte[1];
         int $i$f$cast = 0;
         var32[0] = ((Bes2BikeCategory)value).getId();
         var10000 = var32;
      } else if (var3 instanceof Bes2UdsDataType.BduLightConfigurable) {
         byte[] var33 = new byte[]{0, 0, 0, 0};
         int $i$f$cast = 0;
         var33[3] = Bes2DeSerializerKt.access$toByte((Boolean)value);
         var10000 = var33;
      } else if (var3 instanceof Bes2UdsDataType.BduLightPower) {
         byte[] var34 = new byte[1];
         int $i$f$cast = 0;
         var34[0] = ((Bes2BduLightOutput)value).getId();
         var10000 = var34;
      } else if (var3 instanceof Bes2UdsDataType.BduRearWheelCircumference) {
         ByteBuffer var85 = ByteBuffer.allocate(4);
         int $i$f$cast = 0;
         ByteBuffer var86 = var85.putShort(((Bes2BduRearWheelCircumferenceData)value).getValue$Mh2AYeg());
         int $i$f$castx = 0;
         UShort var88 = ((Bes2BduRearWheelCircumferenceData)value).getChecksum$XRpZGF0();
         byte[] var35 = var86.putShort(var88 != null ? KotlinBruecke.UShort_unbox$impl(var88) : 0).array();
         Intrinsics.checkNotNullExpressionValue(var35, "allocate(4)\n        .put\u2026() ?: 0)\n        .array()");
         var10000 = var35;
      } else if (var3 instanceof Bes2UdsDataType.BduLockStatus) {
         int $i$f$cast = 0;
         var10000 = this.serializeLockStatus((Bes2LockStatus)value);
      } else if (var3 instanceof Bes2UdsDataType.BasSpeedEventCounter) {
         int $i$f$cast = 0;
         var10000 = this.encodeSpeedEventCounter((Bes2AbsSpeedCounter)value);
      } else if (var3 instanceof Bes2UdsDataType.BasWssTestStatus) {
         byte[] var36 = new byte[2];
         int $i$f$cast = 0;
         var36[0] = ((Bes2AbsWssTestData)value).getWssTestFront().getBes2Repr();
         $i$f$cast = 0;
         var36[1] = ((Bes2AbsWssTestData)value).getWssTestBack().getBes2Repr();
         var10000 = var36;
      } else if (var3 instanceof Bes2UdsDataType.UdsDtcResponse) {
         int $i$f$cast = 0;
         var10000 = this.encodeErrorMemory((List<DtcResponse>)value);
      } else {
         if (!(var3 instanceof Bes2UdsDataType.Bui330FlashState)) {
            throw new NoWhenBranchMatchedException();
         }

         var10000 = new byte[0];
      }

      return var10000;
   }

   private final byte[] serializeString(Bes2UdsDataType.UdsString typeEnum, String value) {
      Object bytes = null;
      byte[] var10000 = value.getBytes(Charsets.ISO_8859_1);
      Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String).getBytes(charset)");
      bytes = var10000;
      Integer var7 = typeEnum.getSize();
      if (var7 != null) {
         int it = var7.intValue();
         int $i$a$$let$Bes2DeSerializer$serializeString$1 = 0;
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

      byte[] var6 = (switch (Bes2DeSerializer.WhenMappings.$EnumSwitchMapping$0[typeEnum.getWidth().ordinal()]) {
         case 1 -> ByteBuffer.allocate(1).put((byte)denormalizedValue);
         case 2 -> ByteBuffer.allocate(2).putShort((short)denormalizedValue);
         case 3 -> ByteBuffer.allocate(4).putInt((int)denormalizedValue);
         case 4 -> ByteBuffer.allocate(8).putLong(denormalizedValue);
         case 5 -> ByteBuffer.allocate(1).put((byte)denormalizedValue);
         case 6 -> ByteBuffer.allocate(2).putShort((short)denormalizedValue);
         case 7 -> ByteBuffer.allocate(4).putInt((int)denormalizedValue);
         default -> throw new NoWhenBranchMatchedException();
      }).array();
      Intrinsics.checkNotNullExpressionValue(var6, "when (typeEnum.width) {\n\u2026ue.toInt())\n    }.array()");
      return var6;
   }

   private final byte[] encodeSemver(Semver value) {
      ByteBuffer buf = ByteBuffer.allocate(4);
      buf.put((byte)value.getMajor().intValue());
      buf.put((byte)value.getMinor().intValue());
      buf.put((byte)value.getPatch().intValue());
      String var10001 = value.getBuild();
      buf.put(var10001 != null ? Byte.parseByte(var10001) : 0);
      byte[] var10000 = buf.array();
      Intrinsics.checkNotNullExpressionValue(var10000, "buf.array()");
      return var10000;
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
      byte[] var10000 = buf.array();
      Intrinsics.checkNotNullExpressionValue(var10000, "buf.array()");
      return var10000;
   }

   private final byte[] encodeBcd(String value) {
      byte[] buf;
      try {
         buf = new byte[value.length()];
         int i = 0;

         for (int var4 = value.length(); i < var4; i++) {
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
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         byte it = KotlinBruecke.UByte_unbox$impl((UByte)element$iv);
         int $i$a$$forEach$Bes2DeSerializer$encodeSpeedEventCounter$1 = 0;
         byteBuffer.put(it);
      }

      $this$forEach$iv = KotlinBruecke.UShortArray_box$impl(speedCounter.getWscEvents$amswpOA());
      $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         short it = KotlinBruecke.UShort_unbox$impl((UShort)element$iv);
         int $i$a$$forEach$Bes2DeSerializer$encodeSpeedEventCounter$2 = 0;
         byteBuffer.putShort(it);
      }

      byteBuffer.position(52);
      $this$forEach$iv = KotlinBruecke.UShortArray_box$impl(speedCounter.getRlcEvents$amswpOA());
      $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         short it = KotlinBruecke.UShort_unbox$impl((UShort)element$iv);
         int $i$a$$forEach$Bes2DeSerializer$encodeSpeedEventCounter$3 = 0;
         byteBuffer.putShort(it);
      }

      byte[] var10000 = byteBuffer.array();
      Intrinsics.checkNotNullExpressionValue(var10000, "byteBuffer.array()");
      return var10000;
   }

   private final byte[] encodeErrorMemory(List<DtcResponse> dtcList) {
      ByteBuffer byteBuffer = ByteBuffer.allocate(dtcList.size() * 4);
      Iterable $this$forEach$iv = dtcList;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         DtcResponse it = (DtcResponse)element$iv;
         int $i$a$$forEach$Bes2DeSerializer$encodeErrorMemory$1 = 0;
         byteBuffer.put(it.getCode());
         byteBuffer.put(it.getStatus());
      }

      byte[] var10000 = byteBuffer.array();
      Intrinsics.checkNotNullExpressionValue(var10000, "byteBuffer.array()");
      return var10000;
   }

   @NotNull
   public final <T> Either<ErrorResult, T> deserialize(@NotNull Bes2UdsDataType<T> typeEnum, @NotNull byte[] data) {
      Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
      Intrinsics.checkNotNullParameter(data, "data");

      Either var3;
      try {
         Bes2UdsDataType this_$iv = typeEnum;
         Object var97;
         if (!(this_$iv instanceof Bes2UdsDataType.UdsString)) {
            if (this_$iv instanceof Bes2UdsDataType.Session) {
               Object value$iv = UdsSession.EXTENDED_SESSION;
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.Void) {
               Object value$iv = Unit.INSTANCE;
               int $i$f$typeCheck = 0;
               var97 = Unit.INSTANCE;
            } else if (this_$iv instanceof Bes2UdsDataType.Version) {
               Object value$iv = this.decodeSemver(data);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.ManufactureDate) {
               Object value$iv = this.decodeManufactureDate(data);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsBoolean) {
               Object value$iv = data[0] == 1;
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsI8) {
               Object value$iv = data[0];
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.DecimalString) {
               Object value$iv = this.decodeBcd(data);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.ComponentType) {
               var97 = Bes2ComponentType.Companion.fromId(data[data.length - 1]);
            } else if (this_$iv instanceof Bes2UdsDataType.ComponentContext) {
               var97 = Bes2ComponentContext.Companion.fromId(data[0]);
            } else if (this_$iv instanceof Bes2UdsDataType.BaudRate) {
               Object value$iv = Bes2CanBaudRate.Companion.fromId(data[0]);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsAccessLevelSeedRequest) {
               Object value$iv = this.decodeAccessLevel(data[0]);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsSeedResponse) {
               Object value$iv = this.decodeSeedResponse(data);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsAccessLevelKeyResponse) {
               Object value$iv = this.decodeKeyResponse(data);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.VendorId) {
               Object value$iv = Bes2VendorId.Companion.fromId(data[0]);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.GearboxType) {
               Object value$iv = Bes2GearboxType.Companion.fromId(data[0]);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.DuProductLine) {
               Object value$iv = Bes2DuProductLine.Companion.fromId(data[data.length - 1]);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BduModelYear) {
               Object value$iv = Bes2ModelYear.Companion.fromId(data[0]);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.FixedPoint) {
               Object value$iv = this.deserializeFixedPoint((Bes2UdsDataType.FixedPoint)typeEnum, data);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsBytes) {
               int $i$f$typeCheck = 0;
               var97 = data;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsUI32) {
               UInt var37 = KotlinBruecke.UInt_box$impl(KotlinBruecke.UInt_constructor$impl(ByteBuffer.wrap(data).getInt()));
               int $i$f$typeCheck = 0;
               var97 = var37;
            } else if (this_$iv instanceof Bes2UdsDataType.BuiDistanceUnit) {
               Object value$iv = Bes2BuiDistanceUnit.Companion.fromId(data[0]);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BuiLanguage) {
               Object value$iv = Bes2BuiLanguage.Companion.fromId(data[0]);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BuiDateTime) {
               Object value$iv = this.decodeDateTime(data);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BuiDateDisplayMode) {
               Object value$iv = Bes2BuiDateDisplayMode.Companion.fromId(data[0]);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BuiTimeDisplayMode) {
               Object value$iv = Bes2BuiTimeDisplayMode.Companion.fromId(data[0]);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsUI16) {
               UShort var43 = KotlinBruecke.UShort_box$impl(KotlinBruecke.UShort_constructor$impl(ByteBuffer.wrap(data).getShort()));
               int $i$f$typeCheck = 0;
               var97 = var43;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsStatisticComponentCodeArgs) {
               StatisticComponentCodeArgs var44 = new StatisticComponentCodeArgs(data[0], Bes2DeSerializerKt.access$toBoolean(data[1]));
               int $i$f$typeCheck = 0;
               var97 = var44;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsStatisticComponentCodeResult) {
               Object value$iv = new StatisticComponentCodeResult(data);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BuiPurionBatteryChargeState) {
               Bes2BuiPurionBatteryChargeState var46 = Bes2BuiPurionBatteryChargeState.Companion.fromId(data[0]);
               int $i$f$typeCheck = 0;
               var97 = var46;
            } else if (this_$iv instanceof Bes2UdsDataType.BduAbsVariant) {
               Bes2BduAbsVariantData var47 = new Bes2BduAbsVariantData(
                  KotlinBruecke.UByte_constructor$impl(data[0]), KotlinBruecke.UByte_constructor$impl(data[1]), null
               );
               int $i$f$typeCheck = 0;
               var97 = var47;
            } else if (this_$iv instanceof Bes2UdsDataType.BduBikeLightSwitching) {
               Bes2BduLightSwitching var48 = new Bes2BduLightSwitching(
                  Bes2DeSerializerKt.access$toBoolean(data[0]), Bes2DeSerializerKt.access$toBoolean(data[1])
               );
               int $i$f$typeCheck = 0;
               var97 = var48;
            } else if (this_$iv instanceof Bes2UdsDataType.BduBikeType) {
               Object value$iv = Bes2BikeCategory.Companion.fromId(data[data.length - 1]);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BduLightConfigurable) {
               Object value$iv = ByteBuffer.wrap(data).getInt() % 2 == 1;
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BduLightPower) {
               Object value$iv = Bes2BduLightOutput.Companion.fromId(data[0]);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BduRearWheelCircumference) {
               Object value$iv = this.deserializeRearWheelCircumference(data);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BduLockStatus) {
               Object value$iv = this.deserializeLockStatus(data);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BasSpeedEventCounter) {
               Object value$iv = this.decodeSpeedEventCounter(data);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else if (this_$iv instanceof Bes2UdsDataType.BasWssTestStatus) {
               Bes2AbsWssTestData var55 = new Bes2AbsWssTestData(
                  AbsWssTestStatus.Companion.fromBes2Repr(data[0]), AbsWssTestStatus.Companion.fromBes2Repr(data[1])
               );
               int $i$f$typeCheck = 0;
               var97 = var55;
            } else if (this_$iv instanceof Bes2UdsDataType.UdsDtcResponse) {
               Object value$iv = this.decodeErrorMemory(data);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            } else {
               if (!(this_$iv instanceof Bes2UdsDataType.Bui330FlashState)) {
                  throw new NoWhenBranchMatchedException();
               }

               Object value$iv = this.decodeBui330FlashState(data);
               int $i$f$typeCheck = 0;
               var97 = value$iv;
            }
         } else {
            String value$iv = new String(data, Charsets.ISO_8859_1);
            int $i$f$trim = 0;
            CharSequence $this$trim$iv$iv = value$iv;
            int $i$f$trimx = 0;
            int startIndex$iv$iv = 0;
            int endIndex$iv$iv = $this$trim$iv$iv.length() - 1;
            boolean startFound$iv$iv = false;

            while (startIndex$iv$iv <= endIndex$iv$iv) {
               int index$iv$iv = !startFound$iv$iv ? startIndex$iv$iv : endIndex$iv$iv;
               char it = $this$trim$iv$iv.charAt(index$iv$iv);
               int $i$a$$trim$Bes2DeSerializer$deserialize$value$1 = 0;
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
            $i$f$trim = 0;
            var97 = value$iv;
         }

         Object value = var97;
         int $i$f$cast = 0;
         var3 = Either.right(value);
         Intrinsics.checkNotNullExpressionValue(var3, "{\n      val value: Any =\u2026peEnum.cast(value))\n    }");
         var3 = var3;
      } catch (Exception e) {
         Either var10000 = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.left(Erro\u2026ExceptionThrown(e))\n    }");
         var3 = var10000;
      }

      return var3;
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
      AccessLevel[] var2 = AccessLevel.values();
      int var3 = 0;
      int var4 = var2.length;

      AccessLevel var10000;
      while (true) {
         if (var3 >= var4) {
            var10000 = null;
            break;
         }

         AccessLevel var5 = var2[var3];
         AccessLevel it = var5;
         int $i$a$$find$Bes2DeSerializer$decodeAccessLevel$1 = 0;
         if (it.getSeedRequestValue() == data || it.getKeyResponseValue() == data) {
            var10000 = var5;
            break;
         }

         var3++;
      }

      Intrinsics.checkNotNull(var10000);
      return var10000;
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
      LocalDate var10000;
      switch (data.length) {
         case 2: {
            int inputShort = KotlinBruecke.UInt_constructor$impl(ByteBuffer.wrap(data).getShort());
            int year = KotlinBruecke.UInt_constructor$impl(inputShort & 127) + 2000;
            int month = RangesKt.coerceIn(KotlinBruecke.UInt_constructor$impl(KotlinBruecke.UInt_constructor$impl(inputShort >>> 7) & 15), new IntRange(1, 12));
            int day = RangesKt.coerceIn(KotlinBruecke.UInt_constructor$impl(KotlinBruecke.UInt_constructor$impl(inputShort >>> 11) & 31), new IntRange(1, 31));
            var10000 = LocalDate.of(year, month, day);
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n        val inputShort\u2026year, month, day)\n      }");
            break;
         }
         case 3: {
            int year = data[0] + 2000;
            int month = data[1];
            int day = data[2];
            var10000 = LocalDate.of(year, month, day);
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n        val year = dat\u2026year, month, day)\n      }");
            break;
         }
         case 4: {
            ByteBuffer buf = ByteBuffer.wrap(data);
            int day = buf.get();
            int month = buf.get();
            int year = buf.getShort();
            var10000 = LocalDate.of(year, month, day);
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n        val buf = Byte\u2026year, month, day)\n      }");
            break;
         }
         default:
            var10000 = LocalDate.of(1, 1, 1);
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n        LocalDate.of(1, 1, 1)\n      }");
      }

      return var10000;
   }

   private final String decodeBcd(byte[] data) {
      String bcdString = "";
      int var3 = 0;

      for (int var4 = data.length; var3 < var4; var3++) {
         byte byte_ = data[var3];
         bcdString = bcdString + byte_;
      }

      return bcdString;
   }

   private final Bes2BuiDateTime decodeDateTime(byte[] data) {
      LocalDate var10002 = LocalDate.of(data[0] + 2000, data[1], data[2]);
      Intrinsics.checkNotNullExpressionValue(var10002, "of(data[0].toInt() + 200\u2026toInt(), data[2].toInt())");
      LocalTime var10003 = LocalTime.of(data[3], data[4]);
      Intrinsics.checkNotNullExpressionValue(var10003, "of(data[3].toInt(), data[4].toInt())");
      return new Bes2BuiDateTime(var10002, var10003);
   }

   private final Bes2AbsSpeedCounter decodeSpeedEventCounter(byte[] data) {
      int freezeTime = KotlinBruecke.UInt_constructor$impl(ByteBuffer.wrap(data).getInt());
      byte[] var5 = data;
      byte rlcEvents = 4;
      byte it = 8;
      byte[] var10000 = ArraysKt.copyOfRange(var5, rlcEvents, it);
      var10000 = Arrays.copyOf(var10000, var10000.length);
      Intrinsics.checkNotNullExpressionValue(var10000, "copyOf(this, size)");
      byte[] generals = KotlinBruecke.UByteArray_constructor$impl(var10000);
      short[] var13 = new short[11];
      short[] itx = var13;
      int $i$a$$also$Bes2DeSerializer$decodeSpeedEventCounter$wscEvents$1 = 0;
      byte[] $i$a$$also$Bes2DeSerializer$decodeSpeedEventCounter$rlcEvents$1 = data;
      byte var9 = 8;
      byte var10 = 30;
      ByteBuffer.wrap(ArraysKt.copyOfRange($i$a$$also$Bes2DeSerializer$decodeSpeedEventCounter$rlcEvents$1, var9, var10)).asShortBuffer().get(itx);
      short[] wscEvents = KotlinBruecke.UShortArray_constructor$impl(var13);
      short[] var16 = new short[11];
      short[] itxx = var16;
      int $i$a$$also$Bes2DeSerializer$decodeSpeedEventCounter$rlcEvents$1x = 0;
      byte[] var19 = data;
      var10 = 52;
      byte var11 = 74;
      ByteBuffer.wrap(ArraysKt.copyOfRange(var19, var10, var11)).asShortBuffer().get(itxx);
      short[] rlcEventsx = KotlinBruecke.UShortArray_constructor$impl(var16);
      return new Bes2AbsSpeedCounter(freezeTime, generals, wscEvents, rlcEventsx, null);
   }

   private final List<DtcResponse> decodeErrorMemory(byte[] data) {
      List result = new ArrayList();
      int var3 = data.length + -1;
      int i = 0;
      int var5 = ProgressionUtilKt.getProgressionLastElement(0, var3, 4);
      if (i <= var5) {
         while (true) {
            byte var10002 = data[i + 3];
            byte[] var7 = data;
            int var8 = i + 3;
            DtcResponse dtc = new DtcResponse(var10002, ArraysKt.copyOfRange((byte[])var7, i, var8));
            result.add(dtc);
            if (i == var5) {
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
         int[] var0 = new int[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.values().length];
         var0[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.I8.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.I16.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.I32.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.I64.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.U8.ordinal()] = 5;
         var0[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.U16.ordinal()] = 6;
         var0[com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType.FixedPointRepr.U32.ordinal()] = 7;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
