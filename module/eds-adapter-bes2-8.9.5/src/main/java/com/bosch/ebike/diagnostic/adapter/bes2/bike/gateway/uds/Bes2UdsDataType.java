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
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentContext;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2GearboxType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2LockStatus;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ModelYear;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2VendorId;
import com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel;
import com.vdurmont.semver4j.Semver;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00b4\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:*\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./01B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0002H\u0086\b\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0086\b\u00a2\u0006\u0002\u0010\u0006\u0082\u0001)23456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ\u00a8\u0006[",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
         "T",
         "",
         "()V",
         "cast",
         "value",
         "(Ljava/lang/Object;)Ljava/lang/Object;",
         "typeCheck",
         "BasSpeedEventCounter",
         "BasWssTestStatus",
         "BaudRate",
         "BduAbsVariant",
         "BduBikeLightSwitching",
         "BduBikeType",
         "BduLightConfigurable",
         "BduLightPower",
         "BduLockStatus",
         "BduModelYear",
         "BduRearWheelCircumference",
         "Bui330FlashState",
         "BuiDateDisplayMode",
         "BuiDateTime",
         "BuiDistanceUnit",
         "BuiLanguage",
         "BuiPurionBatteryChargeState",
         "BuiTimeDisplayMode",
         "ComponentContext",
         "ComponentType",
         "DecimalString",
         "DuProductLine",
         "FixedPoint",
         "FixedPointRepr",
         "GearboxType",
         "ManufactureDate",
         "Session",
         "UdsAccessLevelKeyResponse",
         "UdsAccessLevelSeedRequest",
         "UdsBoolean",
         "UdsBytes",
         "UdsDtcResponse",
         "UdsI8",
         "UdsSeedResponse",
         "UdsStatisticComponentCodeArgs",
         "UdsStatisticComponentCodeResult",
         "UdsString",
         "UdsUI16",
         "UdsUI32",
         "VendorId",
         "Version",
         "Void",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BasSpeedEventCounter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BasWssTestStatus;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BaudRate;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduAbsVariant;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduBikeLightSwitching;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduBikeType;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduLightConfigurable;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduLightPower;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduLockStatus;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduModelYear;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduRearWheelCircumference;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$Bui330FlashState;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BuiDateDisplayMode;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BuiDateTime;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BuiDistanceUnit;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BuiLanguage;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BuiPurionBatteryChargeState;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BuiTimeDisplayMode;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$ComponentContext;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$ComponentType;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$DecimalString;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$DuProductLine;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$FixedPoint;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$GearboxType;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$ManufactureDate;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$Session;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsAccessLevelKeyResponse;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsAccessLevelSeedRequest;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsBoolean;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsBytes;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsDtcResponse;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsI8;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsSeedResponse;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsStatisticComponentCodeArgs;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsStatisticComponentCodeResult;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsString;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsUI16;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsUI32;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$VendorId;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$Version;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$Void;",
         "eds-adapter-bes2"
   }
)
public abstract sealed class Bes2UdsDataType<T>
   permits Bes2UdsDataType.BasSpeedEventCounter,
   Bes2UdsDataType.BasWssTestStatus,
   Bes2UdsDataType.BaudRate,
   Bes2UdsDataType.BduAbsVariant,
   Bes2UdsDataType.BduBikeLightSwitching,
   Bes2UdsDataType.BduBikeType,
   Bes2UdsDataType.BduLightConfigurable,
   Bes2UdsDataType.BduLightPower,
   Bes2UdsDataType.BduLockStatus,
   Bes2UdsDataType.BduModelYear,
   Bes2UdsDataType.BduRearWheelCircumference,
   Bes2UdsDataType.Bui330FlashState,
   Bes2UdsDataType.BuiDateDisplayMode,
   Bes2UdsDataType.BuiDateTime,
   Bes2UdsDataType.BuiDistanceUnit,
   Bes2UdsDataType.BuiLanguage,
   Bes2UdsDataType.BuiPurionBatteryChargeState,
   Bes2UdsDataType.BuiTimeDisplayMode,
   Bes2UdsDataType.ComponentContext,
   Bes2UdsDataType.ComponentType,
   Bes2UdsDataType.DecimalString,
   Bes2UdsDataType.DuProductLine,
   Bes2UdsDataType.FixedPoint,
   Bes2UdsDataType.GearboxType,
   Bes2UdsDataType.ManufactureDate,
   Bes2UdsDataType.Session,
   Bes2UdsDataType.UdsAccessLevelKeyResponse,
   Bes2UdsDataType.UdsAccessLevelSeedRequest,
   Bes2UdsDataType.UdsBoolean,
   Bes2UdsDataType.UdsBytes,
   Bes2UdsDataType.UdsDtcResponse,
   Bes2UdsDataType.UdsI8,
   Bes2UdsDataType.UdsSeedResponse,
   Bes2UdsDataType.UdsStatisticComponentCodeArgs,
   Bes2UdsDataType.UdsStatisticComponentCodeResult,
   Bes2UdsDataType.UdsString,
   Bes2UdsDataType.UdsUI16,
   Bes2UdsDataType.UdsUI32,
   Bes2UdsDataType.VendorId,
   Bes2UdsDataType.Version,
   Bes2UdsDataType.Void {
   private Bes2UdsDataType() {
   }

   public final T cast(@NotNull Object value) {
      Intrinsics.checkNotNullParameter(value, "value");
      int $i$f$cast = 0;
      return (T)value;
   }

   public final T typeCheck(T value) {
      int $i$f$typeCheck = 0;
      return (T)value;
   }

   public Bes2UdsDataType(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BasSpeedEventCounter;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSpeedCounter;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BasSpeedEventCounter extends Bes2UdsDataType<Bes2AbsSpeedCounter> {
      @NotNull
      public static final Bes2UdsDataType.BasSpeedEventCounter INSTANCE = new Bes2UdsDataType.BasSpeedEventCounter();

      private BasSpeedEventCounter() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BasWssTestStatus;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsWssTestData;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BasWssTestStatus extends Bes2UdsDataType<Bes2AbsWssTestData> {
      @NotNull
      public static final Bes2UdsDataType.BasWssTestStatus INSTANCE = new Bes2UdsDataType.BasWssTestStatus();

      private BasWssTestStatus() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BaudRate;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2CanBaudRate;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BaudRate extends Bes2UdsDataType<Bes2CanBaudRate> {
      @NotNull
      public static final Bes2UdsDataType.BaudRate INSTANCE = new Bes2UdsDataType.BaudRate();

      private BaudRate() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduAbsVariant;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduAbsVariantData;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BduAbsVariant extends Bes2UdsDataType<Bes2BduAbsVariantData> {
      @NotNull
      public static final Bes2UdsDataType.BduAbsVariant INSTANCE = new Bes2UdsDataType.BduAbsVariant();

      private BduAbsVariant() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduBikeLightSwitching;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightSwitching;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BduBikeLightSwitching extends Bes2UdsDataType<Bes2BduLightSwitching> {
      @NotNull
      public static final Bes2UdsDataType.BduBikeLightSwitching INSTANCE = new Bes2UdsDataType.BduBikeLightSwitching();

      private BduBikeLightSwitching() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduBikeType;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BduBikeType extends Bes2UdsDataType<Bes2BikeCategory> {
      @NotNull
      public static final Bes2UdsDataType.BduBikeType INSTANCE = new Bes2UdsDataType.BduBikeType();

      private BduBikeType() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduLightConfigurable;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BduLightConfigurable extends Bes2UdsDataType<Boolean> {
      @NotNull
      public static final Bes2UdsDataType.BduLightConfigurable INSTANCE = new Bes2UdsDataType.BduLightConfigurable();

      private BduLightConfigurable() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduLightPower;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BduLightPower extends Bes2UdsDataType<Bes2BduLightOutput> {
      @NotNull
      public static final Bes2UdsDataType.BduLightPower INSTANCE = new Bes2UdsDataType.BduLightPower();

      private BduLightPower() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduLockStatus;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2LockStatus;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BduLockStatus extends Bes2UdsDataType<Bes2LockStatus> {
      @NotNull
      public static final Bes2UdsDataType.BduLockStatus INSTANCE = new Bes2UdsDataType.BduLockStatus();

      private BduLockStatus() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduModelYear;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ModelYear;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BduModelYear extends Bes2UdsDataType<Bes2ModelYear> {
      @NotNull
      public static final Bes2UdsDataType.BduModelYear INSTANCE = new Bes2UdsDataType.BduModelYear();

      private BduModelYear() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BduRearWheelCircumference;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduRearWheelCircumferenceData;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BduRearWheelCircumference extends Bes2UdsDataType<Bes2BduRearWheelCircumferenceData> {
      @NotNull
      public static final Bes2UdsDataType.BduRearWheelCircumference INSTANCE = new Bes2UdsDataType.BduRearWheelCircumference();

      private BduRearWheelCircumference() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$Bui330FlashState;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Bui330FlashState;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class Bui330FlashState extends Bes2UdsDataType<Bes2Bui330FlashState> {
      @NotNull
      public static final Bes2UdsDataType.Bui330FlashState INSTANCE = new Bes2UdsDataType.Bui330FlashState();

      private Bui330FlashState() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BuiDateDisplayMode;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDateDisplayMode;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BuiDateDisplayMode extends Bes2UdsDataType<Bes2BuiDateDisplayMode> {
      @NotNull
      public static final Bes2UdsDataType.BuiDateDisplayMode INSTANCE = new Bes2UdsDataType.BuiDateDisplayMode();

      private BuiDateDisplayMode() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BuiDateTime;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDateTime;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BuiDateTime extends Bes2UdsDataType<Bes2BuiDateTime> {
      @NotNull
      public static final Bes2UdsDataType.BuiDateTime INSTANCE = new Bes2UdsDataType.BuiDateTime();

      private BuiDateTime() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BuiDistanceUnit;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDistanceUnit;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BuiDistanceUnit extends Bes2UdsDataType<Bes2BuiDistanceUnit> {
      @NotNull
      public static final Bes2UdsDataType.BuiDistanceUnit INSTANCE = new Bes2UdsDataType.BuiDistanceUnit();

      private BuiDistanceUnit() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BuiLanguage;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BuiLanguage extends Bes2UdsDataType<Bes2BuiLanguage> {
      @NotNull
      public static final Bes2UdsDataType.BuiLanguage INSTANCE = new Bes2UdsDataType.BuiLanguage();

      private BuiLanguage() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BuiPurionBatteryChargeState;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiPurionBatteryChargeState;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BuiPurionBatteryChargeState extends Bes2UdsDataType<Bes2BuiPurionBatteryChargeState> {
      @NotNull
      public static final Bes2UdsDataType.BuiPurionBatteryChargeState INSTANCE = new Bes2UdsDataType.BuiPurionBatteryChargeState();

      private BuiPurionBatteryChargeState() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$BuiTimeDisplayMode;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiTimeDisplayMode;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class BuiTimeDisplayMode extends Bes2UdsDataType<Bes2BuiTimeDisplayMode> {
      @NotNull
      public static final Bes2UdsDataType.BuiTimeDisplayMode INSTANCE = new Bes2UdsDataType.BuiTimeDisplayMode();

      private BuiTimeDisplayMode() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$ComponentContext;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentContext;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class ComponentContext extends Bes2UdsDataType<Bes2ComponentContext> {
      @NotNull
      public static final Bes2UdsDataType.ComponentContext INSTANCE = new Bes2UdsDataType.ComponentContext();

      private ComponentContext() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$ComponentType;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class ComponentType extends Bes2UdsDataType<Bes2ComponentType> {
      @NotNull
      public static final Bes2UdsDataType.ComponentType INSTANCE = new Bes2UdsDataType.ComponentType();

      private ComponentType() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$DecimalString;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class DecimalString extends Bes2UdsDataType<String> {
      @NotNull
      public static final Bes2UdsDataType.DecimalString INSTANCE = new Bes2UdsDataType.DecimalString();

      private DecimalString() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$DuProductLine;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class DuProductLine extends Bes2UdsDataType<Bes2DuProductLine> {
      @NotNull
      public static final Bes2UdsDataType.DuProductLine INSTANCE = new Bes2UdsDataType.DuProductLine();

      private DuProductLine() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0004H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0006H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$FixedPoint;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "",
            "width",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$FixedPointRepr;",
            "divisor",
            "",
            "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$FixedPointRepr;I)V",
            "getDivisor",
            "()I",
            "getWidth",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$FixedPointRepr;",
            "component1",
            "component2",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "toString",
            "",
            "eds-adapter-bes2"
      }
   )
   public static final class FixedPoint extends Bes2UdsDataType<Double> {
      @NotNull
      private final Bes2UdsDataType.FixedPointRepr width;
      private final int divisor;

      public FixedPoint(@NotNull Bes2UdsDataType.FixedPointRepr width, int divisor) {
         super(null);
         Intrinsics.checkNotNullParameter(width, "width");
         this.width = width;
         this.divisor = divisor;
      }

      @NotNull
      public final Bes2UdsDataType.FixedPointRepr getWidth() {
         return this.width;
      }

      public final int getDivisor() {
         return this.divisor;
      }

      @NotNull
      public final Bes2UdsDataType.FixedPointRepr component1() {
         return this.width;
      }

      public final int component2() {
         return this.divisor;
      }

      @NotNull
      public final Bes2UdsDataType.FixedPoint copy(@NotNull Bes2UdsDataType.FixedPointRepr width, int divisor) {
         Intrinsics.checkNotNullParameter(width, "width");
         return new Bes2UdsDataType.FixedPoint(width, divisor);
      }

      public static Bes2UdsDataType.FixedPoint copy$default(
         Bes2UdsDataType.FixedPoint var0, Bes2UdsDataType.FixedPointRepr var1, int var2, int var3, Object var4
      ) {
         if ((var3 & 1) != 0) {
            var1 = var0.width;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.divisor;
         }

         return var0.copy(var1, var2);
      }

      @NotNull
      @Override
      public String toString() {
         return "FixedPoint(width=" + this.width + ", divisor=" + this.divisor + ")";
      }

      @Override
      public int hashCode() {
         int result = this.width.hashCode();
         return result * 31 + Integer.hashCode(this.divisor);
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Bes2UdsDataType.FixedPoint var2)) {
            return false;
         } else {
            return this.width != var2.width ? false : this.divisor == var2.divisor;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$FixedPointRepr;",
            "",
            "(Ljava/lang/String;I)V",
            "I8",
            "I16",
            "I32",
            "I64",
            "U8",
            "U16",
            "U32",
            "eds-adapter-bes2"
      }
   )
   public enum FixedPointRepr {
      I8,
      I16,
      I32,
      I64,
      U8,
      U16,
      U32;

      private static final Bes2UdsDataType.FixedPointRepr[] $VALUES = $values();

      private static final Bes2UdsDataType.FixedPointRepr[] $values() {
         return new Bes2UdsDataType.FixedPointRepr[]{I8, I16, I32, I64, U8, U16, U32};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$GearboxType;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2GearboxType;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class GearboxType extends Bes2UdsDataType<Bes2GearboxType> {
      @NotNull
      public static final Bes2UdsDataType.GearboxType INSTANCE = new Bes2UdsDataType.GearboxType();

      private GearboxType() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$ManufactureDate;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Ljava/time/LocalDate;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class ManufactureDate extends Bes2UdsDataType<LocalDate> {
      @NotNull
      public static final Bes2UdsDataType.ManufactureDate INSTANCE = new Bes2UdsDataType.ManufactureDate();

      private ManufactureDate() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$Session;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/UdsSession;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class Session extends Bes2UdsDataType<UdsSession> {
      @NotNull
      public static final Bes2UdsDataType.Session INSTANCE = new Bes2UdsDataType.Session();

      private Session() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsAccessLevelKeyResponse;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/KeyResponse;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class UdsAccessLevelKeyResponse extends Bes2UdsDataType<KeyResponse> {
      @NotNull
      public static final Bes2UdsDataType.UdsAccessLevelKeyResponse INSTANCE = new Bes2UdsDataType.UdsAccessLevelKeyResponse();

      private UdsAccessLevelKeyResponse() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsAccessLevelSeedRequest;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/security/api/AccessLevel;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class UdsAccessLevelSeedRequest extends Bes2UdsDataType<AccessLevel> {
      @NotNull
      public static final Bes2UdsDataType.UdsAccessLevelSeedRequest INSTANCE = new Bes2UdsDataType.UdsAccessLevelSeedRequest();

      private UdsAccessLevelSeedRequest() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsBoolean;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class UdsBoolean extends Bes2UdsDataType<Boolean> {
      @NotNull
      public static final Bes2UdsDataType.UdsBoolean INSTANCE = new Bes2UdsDataType.UdsBoolean();

      private UdsBoolean() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsBytes;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class UdsBytes extends Bes2UdsDataType<byte[]> {
      @NotNull
      public static final Bes2UdsDataType.UdsBytes INSTANCE = new Bes2UdsDataType.UdsBytes();

      private UdsBytes() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsDtcResponse;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/DtcResponse;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class UdsDtcResponse extends Bes2UdsDataType<List<? extends DtcResponse>> {
      @NotNull
      public static final Bes2UdsDataType.UdsDtcResponse INSTANCE = new Bes2UdsDataType.UdsDtcResponse();

      private UdsDtcResponse() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsI8;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class UdsI8 extends Bes2UdsDataType<Byte> {
      @NotNull
      public static final Bes2UdsDataType.UdsI8 INSTANCE = new Bes2UdsDataType.UdsI8();

      private UdsI8() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsSeedResponse;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/SeedResponse;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class UdsSeedResponse extends Bes2UdsDataType<SeedResponse> {
      @NotNull
      public static final Bes2UdsDataType.UdsSeedResponse INSTANCE = new Bes2UdsDataType.UdsSeedResponse();

      private UdsSeedResponse() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsStatisticComponentCodeArgs;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/StatisticComponentCodeArgs;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class UdsStatisticComponentCodeArgs extends Bes2UdsDataType<StatisticComponentCodeArgs> {
      @NotNull
      public static final Bes2UdsDataType.UdsStatisticComponentCodeArgs INSTANCE = new Bes2UdsDataType.UdsStatisticComponentCodeArgs();

      private UdsStatisticComponentCodeArgs() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsStatisticComponentCodeResult;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/StatisticComponentCodeResult;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class UdsStatisticComponentCodeResult extends Bes2UdsDataType<StatisticComponentCodeResult> {
      @NotNull
      public static final Bes2UdsDataType.UdsStatisticComponentCodeResult INSTANCE = new Bes2UdsDataType.UdsStatisticComponentCodeResult();

      private UdsStatisticComponentCodeResult() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0004H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0002H\u00d6\u0001R\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsString;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "",
            "size",
            "",
            "(Ljava/lang/Integer;)V",
            "getSize",
            "()Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "component1",
            "copy",
            "(Ljava/lang/Integer;)Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsString;",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "toString",
            "eds-adapter-bes2"
      }
   )
   public static final class UdsString extends Bes2UdsDataType<String> {
      @Nullable
      private final Integer size;

      public UdsString(@Nullable Integer size) {
         super(null);
         this.size = size;
      }

      public UdsString(Integer var1, int var2, DefaultConstructorMarker var3) {
         if ((var2 & 1) != 0) {
            var1 = null;
         }

         this(var1);
      }

      @Nullable
      public final Integer getSize() {
         return this.size;
      }

      @Nullable
      public final Integer component1() {
         return this.size;
      }

      @NotNull
      public final Bes2UdsDataType.UdsString copy(@Nullable Integer size) {
         return new Bes2UdsDataType.UdsString(size);
      }

      public static Bes2UdsDataType.UdsString copy$default(Bes2UdsDataType.UdsString var0, Integer var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.size;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "UdsString(size=" + this.size + ")";
      }

      @Override
      public int hashCode() {
         return this.size == null ? 0 : this.size.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof Bes2UdsDataType.UdsString var2) ? false : Intrinsics.areEqual(this.size, var2.size);
         }
      }

      public UdsString() {
         this(null, 1, null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00f8\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsUI16;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lkotlin/UShort;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class UdsUI16 extends Bes2UdsDataType<UShort> {
      @NotNull
      public static final Bes2UdsDataType.UdsUI16 INSTANCE = new Bes2UdsDataType.UdsUI16();

      private UdsUI16() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00f8\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$UdsUI32;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lkotlin/UInt;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class UdsUI32 extends Bes2UdsDataType<UInt> {
      @NotNull
      public static final Bes2UdsDataType.UdsUI32 INSTANCE = new Bes2UdsDataType.UdsUI32();

      private UdsUI32() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$VendorId;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2VendorId;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class VendorId extends Bes2UdsDataType<Bes2VendorId> {
      @NotNull
      public static final Bes2UdsDataType.VendorId INSTANCE = new Bes2UdsDataType.VendorId();

      private VendorId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$Version;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "Lcom/vdurmont/semver4j/Semver;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class Version extends Bes2UdsDataType<Semver> {
      @NotNull
      public static final Bes2UdsDataType.Version INSTANCE = new Bes2UdsDataType.Version();

      private Version() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType$Void;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class Void extends Bes2UdsDataType<Unit> {
      @NotNull
      public static final Bes2UdsDataType.Void INSTANCE = new Bes2UdsDataType.Void();

      private Void() {
         super(null);
      }
   }
}
