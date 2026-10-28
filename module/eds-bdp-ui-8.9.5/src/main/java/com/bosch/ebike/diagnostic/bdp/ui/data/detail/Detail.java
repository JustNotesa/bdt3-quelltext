package com.bosch.ebike.diagnostic.bdp.ui.data.detail;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration.PowerPortStatus;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00d4\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \f*\u0004\b\u0000\u0010\u00012\u00020\u0002:2\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./012345B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u000116789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdef\u00a8\u0006g",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
         "T",
         "",
         "()V",
         "AbsBuiltIn",
         "AbsCalibration",
         "ArticleNumber",
         "AssistModesConfigurableIbd",
         "BatteryKeyLockNumber",
         "BikeCategory",
         "BikeId",
         "Brand",
         "Companion",
         "ConnectModuleReadiness",
         "DisplayLanguage",
         "FrontBrakeDiscCalliper",
         "FrontBrakeDiscDiameter",
         "FrontWheelCircumference",
         "FullPath",
         "GearshiftType",
         "GearshiftTypeId",
         "HighPowerPortConfigurableIbd",
         "HighPowerPortStatus",
         "LengthUnit",
         "LightAttached",
         "LightConfigurableIbd",
         "LightPower",
         "LightStatus",
         "LowPowerPortConfigurableIbd",
         "LowPowerPortStatus",
         "MaxGearRatio",
         "MaxSpeed",
         "MaxSpeedId",
         "MultiPurposePortConfigurableIbd",
         "MultiPurposePortStatus",
         "Name",
         "NumberOfBleDevices",
         "OemBikeId",
         "ProductLine",
         "ProductLineId",
         "ProductionDate",
         "ProductionSite",
         "RangeExtenderReadiness",
         "RearWheelCircumferenceCorrected",
         "RearWheelCircumferenceOem",
         "ReleaseSet",
         "SecondSpeedSource",
         "SpeedSource",
         "StartupAssistMode",
         "StartupAssistModeConfigurableIbd",
         "TimeFormat",
         "WalkAssistanceConfigurableIbd",
         "WalkAssistanceEnabled",
         "WalkAssistanceSpeed",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$AbsBuiltIn;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$AbsCalibration;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ArticleNumber;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$AssistModesConfigurableIbd;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$BatteryKeyLockNumber;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$BikeCategory;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$BikeId;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$Brand;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ConnectModuleReadiness;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$DisplayLanguage;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$FrontBrakeDiscCalliper;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$FrontBrakeDiscDiameter;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$FrontWheelCircumference;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$FullPath;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$GearshiftType;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$GearshiftTypeId;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$HighPowerPortConfigurableIbd;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$HighPowerPortStatus;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LengthUnit;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LightAttached;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LightConfigurableIbd;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LightPower;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LightStatus;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LowPowerPortConfigurableIbd;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LowPowerPortStatus;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$MaxGearRatio;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$MaxSpeed;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$MaxSpeedId;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$MultiPurposePortConfigurableIbd;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$MultiPurposePortStatus;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$Name;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$NumberOfBleDevices;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$OemBikeId;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ProductLine;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ProductLineId;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ProductionDate;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ProductionSite;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$RangeExtenderReadiness;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$RearWheelCircumferenceCorrected;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$RearWheelCircumferenceOem;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ReleaseSet;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$SecondSpeedSource;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$SpeedSource;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$StartupAssistMode;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$StartupAssistModeConfigurableIbd;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$TimeFormat;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$WalkAssistanceConfigurableIbd;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$WalkAssistanceEnabled;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$WalkAssistanceSpeed;",
         "eds-bdp-ui"
   }
)
public abstract sealed class Detail<T>
   permits Detail.AbsBuiltIn,
   Detail.AbsCalibration,
   Detail.ArticleNumber,
   Detail.AssistModesConfigurableIbd,
   Detail.BatteryKeyLockNumber,
   Detail.BikeCategory,
   Detail.BikeId,
   Detail.Brand,
   Detail.ConnectModuleReadiness,
   Detail.DisplayLanguage,
   Detail.FrontBrakeDiscCalliper,
   Detail.FrontBrakeDiscDiameter,
   Detail.FrontWheelCircumference,
   Detail.FullPath,
   Detail.GearshiftType,
   Detail.GearshiftTypeId,
   Detail.HighPowerPortConfigurableIbd,
   Detail.HighPowerPortStatus,
   Detail.LengthUnit,
   Detail.LightAttached,
   Detail.LightConfigurableIbd,
   Detail.LightPower,
   Detail.LightStatus,
   Detail.LowPowerPortConfigurableIbd,
   Detail.LowPowerPortStatus,
   Detail.MaxGearRatio,
   Detail.MaxSpeed,
   Detail.MaxSpeedId,
   Detail.MultiPurposePortConfigurableIbd,
   Detail.MultiPurposePortStatus,
   Detail.Name,
   Detail.NumberOfBleDevices,
   Detail.OemBikeId,
   Detail.ProductLine,
   Detail.ProductLineId,
   Detail.ProductionDate,
   Detail.ProductionSite,
   Detail.RangeExtenderReadiness,
   Detail.RearWheelCircumferenceCorrected,
   Detail.RearWheelCircumferenceOem,
   Detail.ReleaseSet,
   Detail.SecondSpeedSource,
   Detail.SpeedSource,
   Detail.StartupAssistMode,
   Detail.StartupAssistModeConfigurableIbd,
   Detail.TimeFormat,
   Detail.WalkAssistanceConfigurableIbd,
   Detail.WalkAssistanceEnabled,
   Detail.WalkAssistanceSpeed {
   @NotNull
   public static final Detail.Companion Companion = new Detail.Companion(null);

   private Detail() {
   }

   public Detail(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$AbsBuiltIn;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class AbsBuiltIn extends Detail<Boolean> {
      @NotNull
      public static final Detail.AbsBuiltIn INSTANCE = new Detail.AbsBuiltIn();

      private AbsBuiltIn() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$AbsCalibration;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class AbsCalibration extends Detail<String> {
      @NotNull
      public static final Detail.AbsCalibration INSTANCE = new Detail.AbsCalibration();

      private AbsCalibration() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ArticleNumber;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class ArticleNumber extends Detail<String> {
      @NotNull
      public static final Detail.ArticleNumber INSTANCE = new Detail.ArticleNumber();

      private ArticleNumber() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$AssistModesConfigurableIbd;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class AssistModesConfigurableIbd extends Detail<Boolean> {
      @NotNull
      public static final Detail.AssistModesConfigurableIbd INSTANCE = new Detail.AssistModesConfigurableIbd();

      private AssistModesConfigurableIbd() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$BatteryKeyLockNumber;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class BatteryKeyLockNumber extends Detail<String> {
      @NotNull
      public static final Detail.BatteryKeyLockNumber INSTANCE = new Detail.BatteryKeyLockNumber();

      private BatteryKeyLockNumber() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$BikeCategory;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class BikeCategory extends Detail<BikeCategoryEnum> {
      @NotNull
      public static final Detail.BikeCategory INSTANCE = new Detail.BikeCategory();

      private BikeCategory() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$BikeId;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "Ljava/util/UUID;",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class BikeId extends Detail<UUID> {
      @NotNull
      public static final Detail.BikeId INSTANCE = new Detail.BikeId();

      private BikeId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {"Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$Brand;", "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;", "", "()V", "eds-bdp-ui"}
   )
   public static final class Brand extends Detail<String> {
      @NotNull
      public static final Detail.Brand INSTANCE = new Detail.Brand();

      private Brand() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$Companion;",
            "",
            "()V",
            "values",
            "",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "eds-bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final List<Detail<?>> values() {
         Iterable $this$mapNotNull$iv = Reflection.getOrCreateKotlinClass(Detail.class).getNestedClasses();
         int $i$f$mapNotNull = 0;
         Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$mapNotNullTo = 0;
         Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
         int $i$f$forEach = 0;

         for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
            Object element$iv$iv = element$iv$iv$iv;
            int $i$a$$forEach$CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = 0;
            KClass it = (KClass)element$iv$iv;
            int $i$a$$mapNotNull$Detail$Companion$values$1 = 0;
            Object var14 = it.getObjectInstance();
            Detail var10000 = var14 instanceof Detail ? (Detail)var14 : null;
            if ((var14 instanceof Detail ? (Detail)var14 : null) != null) {
               Object it$iv$iv = var10000;
               int $i$a$$let$CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = 0;
               destination$iv$iv.add(it$iv$iv);
            }
         }

         return (List<Detail<?>>)destination$iv$iv;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ConnectModuleReadiness;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/EConnectModuleReadiness;",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class ConnectModuleReadiness extends Detail<EConnectModuleReadiness> {
      @NotNull
      public static final Detail.ConnectModuleReadiness INSTANCE = new Detail.ConnectModuleReadiness();

      private ConnectModuleReadiness() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$DisplayLanguage;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class DisplayLanguage extends Detail<String> {
      @NotNull
      public static final Detail.DisplayLanguage INSTANCE = new Detail.DisplayLanguage();

      private DisplayLanguage() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$FrontBrakeDiscCalliper;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class FrontBrakeDiscCalliper extends Detail<String> {
      @NotNull
      public static final Detail.FrontBrakeDiscCalliper INSTANCE = new Detail.FrontBrakeDiscCalliper();

      private FrontBrakeDiscCalliper() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$FrontBrakeDiscDiameter;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class FrontBrakeDiscDiameter extends Detail<Integer> {
      @NotNull
      public static final Detail.FrontBrakeDiscDiameter INSTANCE = new Detail.FrontBrakeDiscDiameter();

      private FrontBrakeDiscDiameter() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$FrontWheelCircumference;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class FrontWheelCircumference extends Detail<Double> {
      @NotNull
      public static final Detail.FrontWheelCircumference INSTANCE = new Detail.FrontWheelCircumference();

      private FrontWheelCircumference() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$FullPath;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class FullPath extends Detail<String> {
      @NotNull
      public static final Detail.FullPath INSTANCE = new Detail.FullPath();

      private FullPath() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$GearshiftType;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class GearshiftType extends Detail<String> {
      @NotNull
      public static final Detail.GearshiftType INSTANCE = new Detail.GearshiftType();

      private GearshiftType() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$GearshiftTypeId;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class GearshiftTypeId extends Detail<String> {
      @NotNull
      public static final Detail.GearshiftTypeId INSTANCE = new Detail.GearshiftTypeId();

      private GearshiftTypeId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$HighPowerPortConfigurableIbd;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class HighPowerPortConfigurableIbd extends Detail<Boolean> {
      @NotNull
      public static final Detail.HighPowerPortConfigurableIbd INSTANCE = new Detail.HighPowerPortConfigurableIbd();

      private HighPowerPortConfigurableIbd() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$HighPowerPortStatus;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$PowerPortStatus;",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class HighPowerPortStatus extends Detail<PowerPortStatus> {
      @NotNull
      public static final Detail.HighPowerPortStatus INSTANCE = new Detail.HighPowerPortStatus();

      private HighPowerPortStatus() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LengthUnit;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "Lcom/bosch/ebike/bes3/messagebus/UnitEnumType$UnitEnum;",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class LengthUnit extends Detail<UnitEnum> {
      @NotNull
      public static final Detail.LengthUnit INSTANCE = new Detail.LengthUnit();

      private LengthUnit() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LightAttached;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class LightAttached extends Detail<Boolean> {
      @NotNull
      public static final Detail.LightAttached INSTANCE = new Detail.LightAttached();

      private LightAttached() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LightConfigurableIbd;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class LightConfigurableIbd extends Detail<Boolean> {
      @NotNull
      public static final Detail.LightConfigurableIbd INSTANCE = new Detail.LightConfigurableIbd();

      private LightConfigurableIbd() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LightPower;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class LightPower extends Detail<Double> {
      @NotNull
      public static final Detail.LightPower INSTANCE = new Detail.LightPower();

      private LightPower() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LightStatus;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationEnumType$BikeLightConfigurationEnum;",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class LightStatus extends Detail<BikeLightConfigurationEnum> {
      @NotNull
      public static final Detail.LightStatus INSTANCE = new Detail.LightStatus();

      private LightStatus() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LowPowerPortConfigurableIbd;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class LowPowerPortConfigurableIbd extends Detail<Boolean> {
      @NotNull
      public static final Detail.LowPowerPortConfigurableIbd INSTANCE = new Detail.LowPowerPortConfigurableIbd();

      private LowPowerPortConfigurableIbd() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$LowPowerPortStatus;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$PowerPortStatus;",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class LowPowerPortStatus extends Detail<PowerPortStatus> {
      @NotNull
      public static final Detail.LowPowerPortStatus INSTANCE = new Detail.LowPowerPortStatus();

      private LowPowerPortStatus() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$MaxGearRatio;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class MaxGearRatio extends Detail<Double> {
      @NotNull
      public static final Detail.MaxGearRatio INSTANCE = new Detail.MaxGearRatio();

      private MaxGearRatio() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$MaxSpeed;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class MaxSpeed extends Detail<String> {
      @NotNull
      public static final Detail.MaxSpeed INSTANCE = new Detail.MaxSpeed();

      private MaxSpeed() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$MaxSpeedId;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class MaxSpeedId extends Detail<String> {
      @NotNull
      public static final Detail.MaxSpeedId INSTANCE = new Detail.MaxSpeedId();

      private MaxSpeedId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$MultiPurposePortConfigurableIbd;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class MultiPurposePortConfigurableIbd extends Detail<Boolean> {
      @NotNull
      public static final Detail.MultiPurposePortConfigurableIbd INSTANCE = new Detail.MultiPurposePortConfigurableIbd();

      private MultiPurposePortConfigurableIbd() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$MultiPurposePortStatus;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus;",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class MultiPurposePortStatus
      extends Detail<com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus> {
      @NotNull
      public static final Detail.MultiPurposePortStatus INSTANCE = new Detail.MultiPurposePortStatus();

      private MultiPurposePortStatus() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {"Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$Name;", "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;", "", "()V", "eds-bdp-ui"}
   )
   public static final class Name extends Detail<String> {
      @NotNull
      public static final Detail.Name INSTANCE = new Detail.Name();

      private Name() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$NumberOfBleDevices;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class NumberOfBleDevices extends Detail<Short> {
      @NotNull
      public static final Detail.NumberOfBleDevices INSTANCE = new Detail.NumberOfBleDevices();

      private NumberOfBleDevices() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$OemBikeId;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class OemBikeId extends Detail<String> {
      @NotNull
      public static final Detail.OemBikeId INSTANCE = new Detail.OemBikeId();

      private OemBikeId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ProductLine;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class ProductLine extends Detail<String> {
      @NotNull
      public static final Detail.ProductLine INSTANCE = new Detail.ProductLine();

      private ProductLine() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ProductLineId;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class ProductLineId extends Detail<String> {
      @NotNull
      public static final Detail.ProductLineId INSTANCE = new Detail.ProductLineId();

      private ProductLineId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ProductionDate;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "Ljava/time/LocalDate;",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class ProductionDate extends Detail<LocalDate> {
      @NotNull
      public static final Detail.ProductionDate INSTANCE = new Detail.ProductionDate();

      private ProductionDate() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ProductionSite;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class ProductionSite extends Detail<String> {
      @NotNull
      public static final Detail.ProductionSite INSTANCE = new Detail.ProductionSite();

      private ProductionSite() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$RangeExtenderReadiness;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class RangeExtenderReadiness extends Detail<Boolean> {
      @NotNull
      public static final Detail.RangeExtenderReadiness INSTANCE = new Detail.RangeExtenderReadiness();

      private RangeExtenderReadiness() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$RearWheelCircumferenceCorrected;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class RearWheelCircumferenceCorrected extends Detail<Double> {
      @NotNull
      public static final Detail.RearWheelCircumferenceCorrected INSTANCE = new Detail.RearWheelCircumferenceCorrected();

      private RearWheelCircumferenceCorrected() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$RearWheelCircumferenceOem;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class RearWheelCircumferenceOem extends Detail<Double> {
      @NotNull
      public static final Detail.RearWheelCircumferenceOem INSTANCE = new Detail.RearWheelCircumferenceOem();

      private RearWheelCircumferenceOem() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$ReleaseSet;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class ReleaseSet extends Detail<String> {
      @NotNull
      public static final Detail.ReleaseSet INSTANCE = new Detail.ReleaseSet();

      private ReleaseSet() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$SecondSpeedSource;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class SecondSpeedSource extends Detail<SpeedSourceConfigurationEnum> {
      @NotNull
      public static final Detail.SecondSpeedSource INSTANCE = new Detail.SecondSpeedSource();

      private SecondSpeedSource() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$SpeedSource;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class SpeedSource extends Detail<SpeedSourceConfigurationEnum> {
      @NotNull
      public static final Detail.SpeedSource INSTANCE = new Detail.SpeedSource();

      private SpeedSource() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$StartupAssistMode;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "Lcom/bosch/ebike/bes3/messagebus/StartAssistModePositionEnumType$StartAssistModePositionEnum;",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class StartupAssistMode extends Detail<StartAssistModePositionEnum> {
      @NotNull
      public static final Detail.StartupAssistMode INSTANCE = new Detail.StartupAssistMode();

      private StartupAssistMode() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$StartupAssistModeConfigurableIbd;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class StartupAssistModeConfigurableIbd extends Detail<Boolean> {
      @NotNull
      public static final Detail.StartupAssistModeConfigurableIbd INSTANCE = new Detail.StartupAssistModeConfigurableIbd();

      private StartupAssistModeConfigurableIbd() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$TimeFormat;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumType$TimeFormatEnum;",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class TimeFormat extends Detail<TimeFormatEnum> {
      @NotNull
      public static final Detail.TimeFormat INSTANCE = new Detail.TimeFormat();

      private TimeFormat() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$WalkAssistanceConfigurableIbd;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class WalkAssistanceConfigurableIbd extends Detail<Boolean> {
      @NotNull
      public static final Detail.WalkAssistanceConfigurableIbd INSTANCE = new Detail.WalkAssistanceConfigurableIbd();

      private WalkAssistanceConfigurableIbd() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$WalkAssistanceEnabled;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class WalkAssistanceEnabled extends Detail<Boolean> {
      @NotNull
      public static final Detail.WalkAssistanceEnabled INSTANCE = new Detail.WalkAssistanceEnabled();

      private WalkAssistanceEnabled() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail$WalkAssistanceSpeed;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/detail/Detail;",
            "",
            "()V",
            "eds-bdp-ui"
      }
   )
   public static final class WalkAssistanceSpeed extends Detail<Double> {
      @NotNull
      public static final Detail.WalkAssistanceSpeed INSTANCE = new Detail.WalkAssistanceSpeed();

      private WalkAssistanceSpeed() {
         super(null);
      }
   }
}
