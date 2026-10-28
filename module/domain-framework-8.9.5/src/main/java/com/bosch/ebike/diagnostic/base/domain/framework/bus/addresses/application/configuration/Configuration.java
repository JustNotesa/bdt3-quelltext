package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DbChildClientAddressBook;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DbClientAddressBook;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.bus.WritableDataPoint;
import java.net.URI;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001d\u001e\u001fB\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\t\u0010\u0013\u001a\u00020\u0004H\u00c6\u0003J\u0013\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u001b\u0010\u0006\u001a\u00020\u00078VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
         "id",
         "",
         "(J)V",
         "DataPoints",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints;",
         "getDataPoints",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints;",
         "DataPoints$delegate",
         "Lkotlin/Lazy;",
         "Methods",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationMethods;",
         "getMethods",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationMethods;",
         "Methods$delegate",
         "getId",
         "()J",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "",
         "ConfigurationDataPoints",
         "ConfigurationMethods",
         "PowerPortStatus",
         "domain-framework"
   }
)
public final class Configuration extends DbChildClientAddressBook<ConfigurationData> {
   private final long id;
   @NotNull
   private final Lazy DataPoints$delegate;
   @NotNull
   private final Lazy Methods$delegate;

   public Configuration(long id) {
      super(id);
      this.id = id;
      this.DataPoints$delegate = LazyKt.lazy(new Configuration.DataPoints$2(this));
      this.Methods$delegate = LazyKt.lazy(new Configuration.Methods$2(this));
   }

   @Override
   public long getId() {
      return this.id;
   }

   @NotNull
   public Configuration.ConfigurationDataPoints getDataPoints() {
      Lazy var1 = this.DataPoints$delegate;
      return (Configuration.ConfigurationDataPoints)var1.getValue();
   }

   @NotNull
   public Configuration.ConfigurationMethods getMethods() {
      Lazy var1 = this.Methods$delegate;
      return (Configuration.ConfigurationMethods)var1.getValue();
   }

   public final long component1() {
      return this.getId();
   }

   @NotNull
   public final Configuration copy(long id) {
      return new Configuration(id);
   }

   public static Configuration copy$default(Configuration var0, long var1, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.getId();
      }

      return var0.copy(var1);
   }

   @NotNull
   @Override
   public String toString() {
      return "Configuration(id=" + this.getId() + ")";
   }

   @Override
   public int hashCode() {
      return Long.hashCode(this.getId());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof Configuration var2) ? false : this.getId() == var2.getId();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u00a2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010z\u001a\u00020\u0003H\u00c2\u0003J\u0013\u0010{\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010|\u001a\u00020\u00072\b\u0010}\u001a\u0004\u0018\u00010~H\u00d6\u0003J\t\u0010\u007f\u001a\u00020\u001eH\u00d6\u0001J\n\u0010\u0080\u0001\u001a\u00020\u000bH\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\tR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\tR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\tR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\tR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\tR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\tR\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\tR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\tR\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\tR\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\tR\u0017\u00101\u001a\b\u0012\u0004\u0012\u0002020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\tR\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\tR\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010\tR\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010\tR\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\tR\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\tR\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010\tR\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010\tR\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u0010\tR\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010\tR\u001d\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\u00110\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bJ\u0010\tR\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020L0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u0010\tR\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bO\u0010\tR\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010\tR\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020=0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u0010\tR\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020U0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bV\u0010\tR\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bX\u0010\tR\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020F0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u0010\tR\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020=0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\\\u0010\tR\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b^\u0010\tR\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020`0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\ba\u0010\tR\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bc\u0010\tR\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\be\u0010\tR\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bg\u0010\tR\u0017\u0010h\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bi\u0010\tR\u0017\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bk\u0010\tR\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bm\u0010\tR\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020=0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bo\u0010\tR\u0017\u0010p\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bq\u0010\tR\u0017\u0010r\u001a\b\u0012\u0004\u0012\u00020s0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bt\u0010\tR\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020s0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bv\u0010\tR\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020x0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\by\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0081\u0001",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook$DbChildClientDataPoints;",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration;)V",
            "AbsBuiltIn",
            "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "",
            "getAbsBuiltIn",
            "()Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "AbsCalibration",
            "",
            "getAbsCalibration",
            "AbsCalibrationChecksum",
            "",
            "getAbsCalibrationChecksum",
            "AssistModes",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/AssistModeData;",
            "getAssistModes",
            "AssistModesConfigurableIbd",
            "getAssistModesConfigurableIbd",
            "BdpVersion",
            "getBdpVersion",
            "BikeCategory",
            "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
            "getBikeCategory",
            "BikeCategoryChecksum",
            "getBikeCategoryChecksum",
            "BrakeHoseLengthFromCaliper",
            "",
            "getBrakeHoseLengthFromCaliper",
            "BrakeHoseLengthFromCaliperChecksum",
            "getBrakeHoseLengthFromCaliperChecksum",
            "BrakeHoseLengthFromMasterCylinder",
            "getBrakeHoseLengthFromMasterCylinder",
            "BrakeHoseLengthFromMasterCylinderChecksum",
            "getBrakeHoseLengthFromMasterCylinderChecksum",
            "ConnectBleDevices",
            "getConnectBleDevices",
            "ConnectModuleReadiness",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/EConnectModuleReadiness;",
            "getConnectModuleReadiness",
            "DisplayLanguage",
            "getDisplayLanguage",
            "DongleId",
            "getDongleId",
            "ExcludedFromProduction",
            "getExcludedFromProduction",
            "FolderId",
            "",
            "getFolderId",
            "FrontBrakeDiscCalliper",
            "getFrontBrakeDiscCalliper",
            "FrontBrakeDiscCalliperChecksum",
            "getFrontBrakeDiscCalliperChecksum",
            "FrontBrakeDiscDiameter",
            "getFrontBrakeDiscDiameter",
            "FrontBrakeDiscDiameterChecksum",
            "getFrontBrakeDiscDiameterChecksum",
            "FrontWheelCircumference",
            "",
            "getFrontWheelCircumference",
            "FrontWheelCircumferenceChecksum",
            "getFrontWheelCircumferenceChecksum",
            "GearshiftTypeId",
            "getGearshiftTypeId",
            "HighPowerPortConfigurableIbd",
            "getHighPowerPortConfigurableIbd",
            "HighPowerPortStatus",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$PowerPortStatus;",
            "getHighPowerPortStatus",
            "ItemNumbers",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ItemNumber;",
            "getItemNumbers",
            "LengthUnit",
            "Lcom/bosch/ebike/bes3/messagebus/UnitEnumType$UnitEnum;",
            "getLengthUnit",
            "LightAttached",
            "getLightAttached",
            "LightConfigurableIbd",
            "getLightConfigurableIbd",
            "LightPower",
            "getLightPower",
            "LightStatus",
            "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationEnumType$BikeLightConfigurationEnum;",
            "getLightStatus",
            "LowPowerPortConfigurableIbd",
            "getLowPowerPortConfigurableIbd",
            "LowPowerPortStatus",
            "getLowPowerPortStatus",
            "MaxGearTransmissionRatio",
            "getMaxGearTransmissionRatio",
            "MultiPurposePortConfigurableIbd",
            "getMultiPurposePortConfigurableIbd",
            "MultiPurposePortStatus",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus;",
            "getMultiPurposePortStatus",
            "Name",
            "getName",
            "NumberOfBleDevices",
            "getNumberOfBleDevices",
            "ProductApplicationId",
            "getProductApplicationId",
            "ProductionSite",
            "getProductionSite",
            "RangeExtenderReadiness",
            "getRangeExtenderReadiness",
            "RearWheelCircumferenceChecksum",
            "getRearWheelCircumferenceChecksum",
            "RearWheelCircumferenceOem",
            "getRearWheelCircumferenceOem",
            "RegioSpeedId",
            "getRegioSpeedId",
            "SecondSpeedSource",
            "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
            "getSecondSpeedSource",
            "SpeedSource",
            "getSpeedSource",
            "TimeFormat",
            "Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumType$TimeFormatEnum;",
            "getTimeFormat",
            "component1",
            "copy",
            "equals",
            "other",
            "",
            "hashCode",
            "toString",
            "domain-framework"
      }
   )
   public static final class ConfigurationDataPoints extends DbChildClientAddressBook.DbChildClientDataPoints {
      @NotNull
      private final Configuration base;
      @NotNull
      private final WritableDataPoint<Boolean> AbsBuiltIn;
      @NotNull
      private final WritableDataPoint<String> AbsCalibration;
      @NotNull
      private final WritableDataPoint<Short> AbsCalibrationChecksum;
      @NotNull
      private final WritableDataPoint<Set<AssistModeData>> AssistModes;
      @NotNull
      private final WritableDataPoint<Boolean> AssistModesConfigurableIbd;
      @NotNull
      private final WritableDataPoint<BikeCategoryEnum> BikeCategory;
      @NotNull
      private final WritableDataPoint<Short> BikeCategoryChecksum;
      @NotNull
      private final WritableDataPoint<Integer> BrakeHoseLengthFromCaliper;
      @NotNull
      private final WritableDataPoint<Short> BrakeHoseLengthFromCaliperChecksum;
      @NotNull
      private final WritableDataPoint<Integer> BrakeHoseLengthFromMasterCylinder;
      @NotNull
      private final WritableDataPoint<Short> BrakeHoseLengthFromMasterCylinderChecksum;
      @NotNull
      private final WritableDataPoint<EConnectModuleReadiness> ConnectModuleReadiness;
      @NotNull
      private final WritableDataPoint<Boolean> RangeExtenderReadiness;
      @NotNull
      private final WritableDataPoint<String> DisplayLanguage;
      @NotNull
      private final WritableDataPoint<Boolean> ExcludedFromProduction;
      @NotNull
      private final WritableDataPoint<Long> FolderId;
      @NotNull
      private final WritableDataPoint<String> FrontBrakeDiscCalliper;
      @NotNull
      private final WritableDataPoint<Short> FrontBrakeDiscCalliperChecksum;
      @NotNull
      private final WritableDataPoint<Integer> FrontBrakeDiscDiameter;
      @NotNull
      private final WritableDataPoint<Short> FrontBrakeDiscDiameterChecksum;
      @NotNull
      private final WritableDataPoint<Double> FrontWheelCircumference;
      @NotNull
      private final WritableDataPoint<Short> FrontWheelCircumferenceChecksum;
      @NotNull
      private final WritableDataPoint<String> GearshiftTypeId;
      @NotNull
      private final WritableDataPoint<Configuration.PowerPortStatus> HighPowerPortStatus;
      @NotNull
      private final WritableDataPoint<Boolean> HighPowerPortConfigurableIbd;
      @NotNull
      private final WritableDataPoint<Set<ItemNumber>> ItemNumbers;
      @NotNull
      private final WritableDataPoint<UnitEnum> LengthUnit;
      @NotNull
      private final WritableDataPoint<Boolean> LightAttached;
      @NotNull
      private final WritableDataPoint<Double> LightPower;
      @NotNull
      private final WritableDataPoint<BikeLightConfigurationEnum> LightStatus;
      @NotNull
      private final WritableDataPoint<Boolean> LightConfigurableIbd;
      @NotNull
      private final WritableDataPoint<Configuration.PowerPortStatus> LowPowerPortStatus;
      @NotNull
      private final WritableDataPoint<Boolean> LowPowerPortConfigurableIbd;
      @NotNull
      private final WritableDataPoint<MultiPurposePortStatus> MultiPurposePortStatus;
      @NotNull
      private final WritableDataPoint<Boolean> MultiPurposePortConfigurableIbd;
      @NotNull
      private final WritableDataPoint<Double> MaxGearTransmissionRatio;
      @NotNull
      private final WritableDataPoint<String> RegioSpeedId;
      @NotNull
      private final WritableDataPoint<String> Name;
      @NotNull
      private final WritableDataPoint<String> ProductionSite;
      @NotNull
      private final WritableDataPoint<String> ProductApplicationId;
      @NotNull
      private final WritableDataPoint<Double> RearWheelCircumferenceOem;
      @NotNull
      private final WritableDataPoint<Short> RearWheelCircumferenceChecksum;
      @NotNull
      private final WritableDataPoint<SpeedSourceConfigurationEnum> SpeedSource;
      @NotNull
      private final WritableDataPoint<SpeedSourceConfigurationEnum> SecondSpeedSource;
      @NotNull
      private final WritableDataPoint<TimeFormatEnum> TimeFormat;
      @NotNull
      private final WritableDataPoint<String> BdpVersion;
      @NotNull
      private final WritableDataPoint<String> DongleId;
      @NotNull
      private final WritableDataPoint<Boolean> ConnectBleDevices;
      @NotNull
      private final WritableDataPoint<Short> NumberOfBleDevices;

      public ConfigurationDataPoints(@NotNull Configuration base) {
         super(base);
         Intrinsics.checkNotNullParameter(base, "base");
         this.base = base;
         this.AbsBuiltIn = new Configuration.ConfigurationDataPoints.AbsBuiltIn$1(this);
         this.AbsCalibration = new Configuration.ConfigurationDataPoints.AbsCalibration$1(this);
         this.AbsCalibrationChecksum = new Configuration.ConfigurationDataPoints.AbsCalibrationChecksum$1(this);
         this.AssistModes = new Configuration.ConfigurationDataPoints.AssistModes$1(this);
         this.AssistModesConfigurableIbd = new Configuration.ConfigurationDataPoints.AssistModesConfigurableIbd$1(this);
         this.BikeCategory = new Configuration.ConfigurationDataPoints.BikeCategory$1(this);
         this.BikeCategoryChecksum = new Configuration.ConfigurationDataPoints.BikeCategoryChecksum$1(this);
         this.BrakeHoseLengthFromCaliper = new Configuration.ConfigurationDataPoints.BrakeHoseLengthFromCaliper$1(this);
         this.BrakeHoseLengthFromCaliperChecksum = new Configuration.ConfigurationDataPoints.BrakeHoseLengthFromCaliperChecksum$1(this);
         this.BrakeHoseLengthFromMasterCylinder = new Configuration.ConfigurationDataPoints.BrakeHoseLengthFromMasterCylinder$1(this);
         this.BrakeHoseLengthFromMasterCylinderChecksum = new Configuration.ConfigurationDataPoints.BrakeHoseLengthFromMasterCylinderChecksum$1(this);
         this.ConnectModuleReadiness = new Configuration.ConfigurationDataPoints.ConnectModuleReadiness$1(this);
         this.RangeExtenderReadiness = new Configuration.ConfigurationDataPoints.RangeExtenderReadiness$1(this);
         this.DisplayLanguage = new Configuration.ConfigurationDataPoints.DisplayLanguage$1(this);
         this.ExcludedFromProduction = new Configuration.ConfigurationDataPoints.ExcludedFromProduction$1(this);
         this.FolderId = new Configuration.ConfigurationDataPoints.FolderId$1(this);
         this.FrontBrakeDiscCalliper = new Configuration.ConfigurationDataPoints.FrontBrakeDiscCalliper$1(this);
         this.FrontBrakeDiscCalliperChecksum = new Configuration.ConfigurationDataPoints.FrontBrakeDiscCalliperChecksum$1(this);
         this.FrontBrakeDiscDiameter = new Configuration.ConfigurationDataPoints.FrontBrakeDiscDiameter$1(this);
         this.FrontBrakeDiscDiameterChecksum = new Configuration.ConfigurationDataPoints.FrontBrakeDiscDiameterChecksum$1(this);
         this.FrontWheelCircumference = new Configuration.ConfigurationDataPoints.FrontWheelCircumference$1(this);
         this.FrontWheelCircumferenceChecksum = new Configuration.ConfigurationDataPoints.FrontWheelCircumferenceChecksum$1(this);
         this.GearshiftTypeId = new Configuration.ConfigurationDataPoints.GearshiftTypeId$1(this);
         this.HighPowerPortStatus = new Configuration.ConfigurationDataPoints.HighPowerPortStatus$1(this);
         this.HighPowerPortConfigurableIbd = new Configuration.ConfigurationDataPoints.HighPowerPortConfigurableIbd$1(this);
         this.ItemNumbers = new Configuration.ConfigurationDataPoints.ItemNumbers$1(this);
         this.LengthUnit = new Configuration.ConfigurationDataPoints.LengthUnit$1(this);
         this.LightAttached = new Configuration.ConfigurationDataPoints.LightAttached$1(this);
         this.LightPower = new Configuration.ConfigurationDataPoints.LightPower$1(this);
         this.LightStatus = new Configuration.ConfigurationDataPoints.LightStatus$1(this);
         this.LightConfigurableIbd = new Configuration.ConfigurationDataPoints.LightConfigurableIbd$1(this);
         this.LowPowerPortStatus = new Configuration.ConfigurationDataPoints.LowPowerPortStatus$1(this);
         this.LowPowerPortConfigurableIbd = new Configuration.ConfigurationDataPoints.LowPowerPortConfigurableIbd$1(this);
         this.MultiPurposePortStatus = new Configuration.ConfigurationDataPoints.MultiPurposePortStatus$1(this);
         this.MultiPurposePortConfigurableIbd = new Configuration.ConfigurationDataPoints.MultiPurposePortConfigurableIbd$1(this);
         this.MaxGearTransmissionRatio = new Configuration.ConfigurationDataPoints.MaxGearTransmissionRatio$1(this);
         this.RegioSpeedId = new Configuration.ConfigurationDataPoints.RegioSpeedId$1(this);
         this.Name = new Configuration.ConfigurationDataPoints.Name$1(this);
         this.ProductionSite = new Configuration.ConfigurationDataPoints.ProductionSite$1(this);
         this.ProductApplicationId = new Configuration.ConfigurationDataPoints.ProductApplicationId$1(this);
         this.RearWheelCircumferenceOem = new Configuration.ConfigurationDataPoints.RearWheelCircumferenceOem$1(this);
         this.RearWheelCircumferenceChecksum = new Configuration.ConfigurationDataPoints.RearWheelCircumferenceChecksum$1(this);
         this.SpeedSource = new Configuration.ConfigurationDataPoints.SpeedSource$1(this);
         this.SecondSpeedSource = new Configuration.ConfigurationDataPoints.SecondSpeedSource$1(this);
         this.TimeFormat = new Configuration.ConfigurationDataPoints.TimeFormat$1(this);
         this.BdpVersion = new Configuration.ConfigurationDataPoints.BdpVersion$1(this);
         this.DongleId = new Configuration.ConfigurationDataPoints.DongleId$1(this);
         this.ConnectBleDevices = new Configuration.ConfigurationDataPoints.ConnectBleDevices$1(this);
         this.NumberOfBleDevices = new Configuration.ConfigurationDataPoints.NumberOfBleDevices$1(this);
      }

      @NotNull
      public final WritableDataPoint<Boolean> getAbsBuiltIn() {
         return this.AbsBuiltIn;
      }

      @NotNull
      public final WritableDataPoint<String> getAbsCalibration() {
         return this.AbsCalibration;
      }

      @NotNull
      public final WritableDataPoint<Short> getAbsCalibrationChecksum() {
         return this.AbsCalibrationChecksum;
      }

      @NotNull
      public final WritableDataPoint<Set<AssistModeData>> getAssistModes() {
         return this.AssistModes;
      }

      @NotNull
      public final WritableDataPoint<Boolean> getAssistModesConfigurableIbd() {
         return this.AssistModesConfigurableIbd;
      }

      @NotNull
      public final WritableDataPoint<BikeCategoryEnum> getBikeCategory() {
         return this.BikeCategory;
      }

      @NotNull
      public final WritableDataPoint<Short> getBikeCategoryChecksum() {
         return this.BikeCategoryChecksum;
      }

      @NotNull
      public final WritableDataPoint<Integer> getBrakeHoseLengthFromCaliper() {
         return this.BrakeHoseLengthFromCaliper;
      }

      @NotNull
      public final WritableDataPoint<Short> getBrakeHoseLengthFromCaliperChecksum() {
         return this.BrakeHoseLengthFromCaliperChecksum;
      }

      @NotNull
      public final WritableDataPoint<Integer> getBrakeHoseLengthFromMasterCylinder() {
         return this.BrakeHoseLengthFromMasterCylinder;
      }

      @NotNull
      public final WritableDataPoint<Short> getBrakeHoseLengthFromMasterCylinderChecksum() {
         return this.BrakeHoseLengthFromMasterCylinderChecksum;
      }

      @NotNull
      public final WritableDataPoint<EConnectModuleReadiness> getConnectModuleReadiness() {
         return this.ConnectModuleReadiness;
      }

      @NotNull
      public final WritableDataPoint<Boolean> getRangeExtenderReadiness() {
         return this.RangeExtenderReadiness;
      }

      @NotNull
      public final WritableDataPoint<String> getDisplayLanguage() {
         return this.DisplayLanguage;
      }

      @NotNull
      public final WritableDataPoint<Boolean> getExcludedFromProduction() {
         return this.ExcludedFromProduction;
      }

      @NotNull
      public final WritableDataPoint<Long> getFolderId() {
         return this.FolderId;
      }

      @NotNull
      public final WritableDataPoint<String> getFrontBrakeDiscCalliper() {
         return this.FrontBrakeDiscCalliper;
      }

      @NotNull
      public final WritableDataPoint<Short> getFrontBrakeDiscCalliperChecksum() {
         return this.FrontBrakeDiscCalliperChecksum;
      }

      @NotNull
      public final WritableDataPoint<Integer> getFrontBrakeDiscDiameter() {
         return this.FrontBrakeDiscDiameter;
      }

      @NotNull
      public final WritableDataPoint<Short> getFrontBrakeDiscDiameterChecksum() {
         return this.FrontBrakeDiscDiameterChecksum;
      }

      @NotNull
      public final WritableDataPoint<Double> getFrontWheelCircumference() {
         return this.FrontWheelCircumference;
      }

      @NotNull
      public final WritableDataPoint<Short> getFrontWheelCircumferenceChecksum() {
         return this.FrontWheelCircumferenceChecksum;
      }

      @NotNull
      public final WritableDataPoint<String> getGearshiftTypeId() {
         return this.GearshiftTypeId;
      }

      @NotNull
      public final WritableDataPoint<Configuration.PowerPortStatus> getHighPowerPortStatus() {
         return this.HighPowerPortStatus;
      }

      @NotNull
      public final WritableDataPoint<Boolean> getHighPowerPortConfigurableIbd() {
         return this.HighPowerPortConfigurableIbd;
      }

      @NotNull
      public final WritableDataPoint<Set<ItemNumber>> getItemNumbers() {
         return this.ItemNumbers;
      }

      @NotNull
      public final WritableDataPoint<UnitEnum> getLengthUnit() {
         return this.LengthUnit;
      }

      @NotNull
      public final WritableDataPoint<Boolean> getLightAttached() {
         return this.LightAttached;
      }

      @NotNull
      public final WritableDataPoint<Double> getLightPower() {
         return this.LightPower;
      }

      @NotNull
      public final WritableDataPoint<BikeLightConfigurationEnum> getLightStatus() {
         return this.LightStatus;
      }

      @NotNull
      public final WritableDataPoint<Boolean> getLightConfigurableIbd() {
         return this.LightConfigurableIbd;
      }

      @NotNull
      public final WritableDataPoint<Configuration.PowerPortStatus> getLowPowerPortStatus() {
         return this.LowPowerPortStatus;
      }

      @NotNull
      public final WritableDataPoint<Boolean> getLowPowerPortConfigurableIbd() {
         return this.LowPowerPortConfigurableIbd;
      }

      @NotNull
      public final WritableDataPoint<MultiPurposePortStatus> getMultiPurposePortStatus() {
         return this.MultiPurposePortStatus;
      }

      @NotNull
      public final WritableDataPoint<Boolean> getMultiPurposePortConfigurableIbd() {
         return this.MultiPurposePortConfigurableIbd;
      }

      @NotNull
      public final WritableDataPoint<Double> getMaxGearTransmissionRatio() {
         return this.MaxGearTransmissionRatio;
      }

      @NotNull
      public final WritableDataPoint<String> getRegioSpeedId() {
         return this.RegioSpeedId;
      }

      @NotNull
      public final WritableDataPoint<String> getName() {
         return this.Name;
      }

      @NotNull
      public final WritableDataPoint<String> getProductionSite() {
         return this.ProductionSite;
      }

      @NotNull
      public final WritableDataPoint<String> getProductApplicationId() {
         return this.ProductApplicationId;
      }

      @NotNull
      public final WritableDataPoint<Double> getRearWheelCircumferenceOem() {
         return this.RearWheelCircumferenceOem;
      }

      @NotNull
      public final WritableDataPoint<Short> getRearWheelCircumferenceChecksum() {
         return this.RearWheelCircumferenceChecksum;
      }

      @NotNull
      public final WritableDataPoint<SpeedSourceConfigurationEnum> getSpeedSource() {
         return this.SpeedSource;
      }

      @NotNull
      public final WritableDataPoint<SpeedSourceConfigurationEnum> getSecondSpeedSource() {
         return this.SecondSpeedSource;
      }

      @NotNull
      public final WritableDataPoint<TimeFormatEnum> getTimeFormat() {
         return this.TimeFormat;
      }

      @NotNull
      public final WritableDataPoint<String> getBdpVersion() {
         return this.BdpVersion;
      }

      @NotNull
      public final WritableDataPoint<String> getDongleId() {
         return this.DongleId;
      }

      @NotNull
      public final WritableDataPoint<Boolean> getConnectBleDevices() {
         return this.ConnectBleDevices;
      }

      @NotNull
      public final WritableDataPoint<Short> getNumberOfBleDevices() {
         return this.NumberOfBleDevices;
      }

      private final Configuration component1() {
         return this.base;
      }

      @NotNull
      public final Configuration.ConfigurationDataPoints copy(@NotNull Configuration base) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new Configuration.ConfigurationDataPoints(base);
      }

      public static Configuration.ConfigurationDataPoints copy$default(Configuration.ConfigurationDataPoints var0, Configuration var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.base;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "ConfigurationDataPoints(base=" + this.base + ")";
      }

      @Override
      public int hashCode() {
         return this.base.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof Configuration.ConfigurationDataPoints var2) ? false : Intrinsics.areEqual(this.base, var2.base);
         }
      }

      public static final Configuration access$getBase$p(Configuration.ConfigurationDataPoints $this) {
         return $this.base;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$AbsBuiltIn$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class AbsBuiltIn$1 extends WritableDataPoint<Boolean> {
         private final URI baseAddress;

         AbsBuiltIn$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("AbsBuiltIn/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$AbsCalibration$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class AbsCalibration$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         AbsCalibration$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("AbsCalibration/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$AbsCalibrationChecksum$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class AbsCalibrationChecksum$1 extends WritableDataPoint<Short> {
         private final URI baseAddress;

         AbsCalibrationChecksum$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("AbsCalibrationChecksum/");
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
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$AssistModes$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/AssistModeData;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class AssistModes$1 extends WritableDataPoint<Set<AssistModeData>> {
         private final URI baseAddress;

         AssistModes$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("AssistModes/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$AssistModesConfigurableIbd$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class AssistModesConfigurableIbd$1 extends WritableDataPoint<Boolean> {
         private final URI baseAddress;

         AssistModesConfigurableIbd$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("AssistModesConfigurableIbd/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$BdpVersion$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class BdpVersion$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         BdpVersion$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("BdpVersion/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$BikeCategory$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class BikeCategory$1 extends WritableDataPoint<BikeCategoryEnum> {
         private final URI baseAddress;

         BikeCategory$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("BikeCategory/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$BikeCategoryChecksum$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class BikeCategoryChecksum$1 extends WritableDataPoint<Short> {
         private final URI baseAddress;

         BikeCategoryChecksum$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("BikeCategoryChecksum/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$BrakeHoseLengthFromCaliper$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class BrakeHoseLengthFromCaliper$1 extends WritableDataPoint<Integer> {
         private final URI baseAddress;

         BrakeHoseLengthFromCaliper$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("BrakeHoseLengthFromCaliper/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$BrakeHoseLengthFromCaliperChecksum$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class BrakeHoseLengthFromCaliperChecksum$1 extends WritableDataPoint<Short> {
         private final URI baseAddress;

         BrakeHoseLengthFromCaliperChecksum$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("BrakeHoseLengthFromCaliperChecksum/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$BrakeHoseLengthFromMasterCylinder$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class BrakeHoseLengthFromMasterCylinder$1 extends WritableDataPoint<Integer> {
         private final URI baseAddress;

         BrakeHoseLengthFromMasterCylinder$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("BrakeHoseLengthFromMasterCylinder/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$BrakeHoseLengthFromMasterCylinderChecksum$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class BrakeHoseLengthFromMasterCylinderChecksum$1 extends WritableDataPoint<Short> {
         private final URI baseAddress;

         BrakeHoseLengthFromMasterCylinderChecksum$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver)
               .getAddress()
               .resolve("BrakeHoseLengthFromMasterCylinderChecksum/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$ConnectBleDevices$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ConnectBleDevices$1 extends WritableDataPoint<Boolean> {
         private final URI baseAddress;

         ConnectBleDevices$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("ConnectBleDevices/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$ConnectModuleReadiness$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/EConnectModuleReadiness;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ConnectModuleReadiness$1 extends WritableDataPoint<EConnectModuleReadiness> {
         private final URI baseAddress;

         ConnectModuleReadiness$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("ConnectModuleReadiness/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$DisplayLanguage$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class DisplayLanguage$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         DisplayLanguage$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("DisplayLanguage/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$DongleId$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class DongleId$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         DongleId$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("DongleId/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$ExcludedFromProduction$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ExcludedFromProduction$1 extends WritableDataPoint<Boolean> {
         private final URI baseAddress;

         ExcludedFromProduction$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("ExcludedFromProduction/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$FolderId$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class FolderId$1 extends WritableDataPoint<Long> {
         private final URI baseAddress;

         FolderId$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("FolderId/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$FrontBrakeDiscCalliper$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class FrontBrakeDiscCalliper$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         FrontBrakeDiscCalliper$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("FrontBrakeDiscCalliper/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$FrontBrakeDiscCalliperChecksum$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class FrontBrakeDiscCalliperChecksum$1 extends WritableDataPoint<Short> {
         private final URI baseAddress;

         FrontBrakeDiscCalliperChecksum$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("FrontBrakeDiscCalliperChecksum/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$FrontBrakeDiscDiameter$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class FrontBrakeDiscDiameter$1 extends WritableDataPoint<Integer> {
         private final URI baseAddress;

         FrontBrakeDiscDiameter$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("FrontBrakeDiscDiameter/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$FrontBrakeDiscDiameterChecksum$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class FrontBrakeDiscDiameterChecksum$1 extends WritableDataPoint<Short> {
         private final URI baseAddress;

         FrontBrakeDiscDiameterChecksum$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("FrontBrakeDiscDiameterChecksum/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$FrontWheelCircumference$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class FrontWheelCircumference$1 extends WritableDataPoint<Double> {
         private final URI baseAddress;

         FrontWheelCircumference$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("FrontWheelCircumference/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$FrontWheelCircumferenceChecksum$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class FrontWheelCircumferenceChecksum$1 extends WritableDataPoint<Short> {
         private final URI baseAddress;

         FrontWheelCircumferenceChecksum$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("FrontWheelCircumferenceChecksum/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$GearshiftTypeId$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class GearshiftTypeId$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         GearshiftTypeId$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("GearshiftTypeID/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$HighPowerPortConfigurableIbd$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class HighPowerPortConfigurableIbd$1 extends WritableDataPoint<Boolean> {
         private final URI baseAddress;

         HighPowerPortConfigurableIbd$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("HighPowerPortConfigurableIbd/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$HighPowerPortStatus$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$PowerPortStatus;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class HighPowerPortStatus$1 extends WritableDataPoint<Configuration.PowerPortStatus> {
         private final URI baseAddress;

         HighPowerPortStatus$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("HighPowerPortStatus/");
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
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$ItemNumbers$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ItemNumber;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ItemNumbers$1 extends WritableDataPoint<Set<ItemNumber>> {
         private final URI baseAddress;

         ItemNumbers$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("ItemNumbers/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$LengthUnit$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "Lcom/bosch/ebike/bes3/messagebus/UnitEnumType$UnitEnum;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class LengthUnit$1 extends WritableDataPoint<UnitEnum> {
         private final URI baseAddress;

         LengthUnit$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("LengthUnit/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$LightAttached$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class LightAttached$1 extends WritableDataPoint<Boolean> {
         private final URI baseAddress;

         LightAttached$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("LightAttached/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$LightConfigurableIbd$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class LightConfigurableIbd$1 extends WritableDataPoint<Boolean> {
         private final URI baseAddress;

         LightConfigurableIbd$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("LightConfigurableIbd/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$LightPower$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class LightPower$1 extends WritableDataPoint<Double> {
         private final URI baseAddress;

         LightPower$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("LightPower/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$LightStatus$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationEnumType$BikeLightConfigurationEnum;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class LightStatus$1 extends WritableDataPoint<BikeLightConfigurationEnum> {
         private final URI baseAddress;

         LightStatus$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("BikeLightConfigurationEnum/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$LowPowerPortConfigurableIbd$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class LowPowerPortConfigurableIbd$1 extends WritableDataPoint<Boolean> {
         private final URI baseAddress;

         LowPowerPortConfigurableIbd$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("LowPowerPortConfigurableIbd/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$LowPowerPortStatus$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$PowerPortStatus;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class LowPowerPortStatus$1 extends WritableDataPoint<Configuration.PowerPortStatus> {
         private final URI baseAddress;

         LowPowerPortStatus$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("LowPowerPortStatus/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$MaxGearTransmissionRatio$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class MaxGearTransmissionRatio$1 extends WritableDataPoint<Double> {
         private final URI baseAddress;

         MaxGearTransmissionRatio$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("MaxGearTransmissionRatio/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$MultiPurposePortConfigurableIbd$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class MultiPurposePortConfigurableIbd$1 extends WritableDataPoint<Boolean> {
         private final URI baseAddress;

         MultiPurposePortConfigurableIbd$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("MultiPurposePortConfigurableIbd/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$MultiPurposePortStatus$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class MultiPurposePortStatus$1 extends WritableDataPoint<MultiPurposePortStatus> {
         private final URI baseAddress;

         MultiPurposePortStatus$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("MultiPurposePortStatus/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$Name$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class Name$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         Name$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("Name/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$NumberOfBleDevices$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class NumberOfBleDevices$1 extends WritableDataPoint<Short> {
         private final URI baseAddress;

         NumberOfBleDevices$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("NumberOfBleDevices/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$ProductApplicationId$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ProductApplicationId$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         ProductApplicationId$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("ProductLineID/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$ProductionSite$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ProductionSite$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         ProductionSite$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("ProductionSite/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$RangeExtenderReadiness$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class RangeExtenderReadiness$1 extends WritableDataPoint<Boolean> {
         private final URI baseAddress;

         RangeExtenderReadiness$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("RangeExtenderReadiness/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$RearWheelCircumferenceChecksum$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class RearWheelCircumferenceChecksum$1 extends WritableDataPoint<Short> {
         private final URI baseAddress;

         RearWheelCircumferenceChecksum$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("RearWheelCircumferenceChecksum/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$RearWheelCircumferenceOem$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class RearWheelCircumferenceOem$1 extends WritableDataPoint<Double> {
         private final URI baseAddress;

         RearWheelCircumferenceOem$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("RearWheelCircumferenceOem/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$RegioSpeedId$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class RegioSpeedId$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         RegioSpeedId$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("MaxSpeedID/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$SecondSpeedSource$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class SecondSpeedSource$1 extends WritableDataPoint<SpeedSourceConfigurationEnum> {
         private final URI baseAddress;

         SecondSpeedSource$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("SecondSpeedSource/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$SpeedSource$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class SpeedSource$1 extends WritableDataPoint<SpeedSourceConfigurationEnum> {
         private final URI baseAddress;

         SpeedSource$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("SpeedSource/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints$TimeFormat$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumType$TimeFormatEnum;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class TimeFormat$1 extends WritableDataPoint<TimeFormatEnum> {
         private final URI baseAddress;

         TimeFormat$1(Configuration.ConfigurationDataPoints $receiver) {
            this.baseAddress = Configuration.ConfigurationDataPoints.access$getBase$p($receiver).getAddress().resolve("TimeFormat/");
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\t\u0010\u0014\u001a\u00020\u0004H\u00c2\u0003J\u0013\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\bH\u00d6\u0001R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationMethods;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientMethods;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration;)V",
            "AddItemNumber",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ItemNumber;",
            "getAddItemNumber",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "AddOrUpdateAssistMode",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/AssistModeData;",
            "",
            "getAddOrUpdateAssistMode",
            "RemoveAssistMode",
            "getRemoveAssistMode",
            "RemoveItemNumber",
            "getRemoveItemNumber",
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
   public static final class ConfigurationMethods extends DbClientAddressBook.DbClientMethods<ConfigurationData> {
      @NotNull
      private final Configuration base;
      @NotNull
      private final Method<String, ItemNumber> AddItemNumber;
      @NotNull
      private final Method<ItemNumber, Unit> RemoveItemNumber;
      @NotNull
      private final Method<AssistModeData, Unit> AddOrUpdateAssistMode;
      @NotNull
      private final Method<AssistModeData, Unit> RemoveAssistMode;

      public ConfigurationMethods(@NotNull Configuration base) {
         super(base);
         Intrinsics.checkNotNullParameter(base, "base");
         this.base = base;
         this.AddItemNumber = new Configuration.ConfigurationMethods.AddItemNumber$1(this);
         this.RemoveItemNumber = new Configuration.ConfigurationMethods.RemoveItemNumber$1(this);
         this.AddOrUpdateAssistMode = new Configuration.ConfigurationMethods.AddOrUpdateAssistMode$1(this);
         this.RemoveAssistMode = new Configuration.ConfigurationMethods.RemoveAssistMode$1(this);
      }

      @NotNull
      public final Method<String, ItemNumber> getAddItemNumber() {
         return this.AddItemNumber;
      }

      @NotNull
      public final Method<ItemNumber, Unit> getRemoveItemNumber() {
         return this.RemoveItemNumber;
      }

      @NotNull
      public final Method<AssistModeData, Unit> getAddOrUpdateAssistMode() {
         return this.AddOrUpdateAssistMode;
      }

      @NotNull
      public final Method<AssistModeData, Unit> getRemoveAssistMode() {
         return this.RemoveAssistMode;
      }

      private final Configuration component1() {
         return this.base;
      }

      @NotNull
      public final Configuration.ConfigurationMethods copy(@NotNull Configuration base) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new Configuration.ConfigurationMethods(base);
      }

      public static Configuration.ConfigurationMethods copy$default(Configuration.ConfigurationMethods var0, Configuration var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.base;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "ConfigurationMethods(base=" + this.base + ")";
      }

      @Override
      public int hashCode() {
         return this.base.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof Configuration.ConfigurationMethods var2) ? false : Intrinsics.areEqual(this.base, var2.base);
         }
      }

      public static final Configuration access$getBase$p(Configuration.ConfigurationMethods $this) {
         return $this.base;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationMethods$AddItemNumber$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ItemNumber;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class AddItemNumber$1 extends Method<String, ItemNumber> {
         private final URI baseAddress;

         AddItemNumber$1(Configuration.ConfigurationMethods $receiver) {
            this.baseAddress = Configuration.ConfigurationMethods.access$getBase$p($receiver).getAddress().resolve("AddItemNumber/");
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
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationMethods$AddOrUpdateAssistMode$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/AssistModeData;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class AddOrUpdateAssistMode$1 extends Method<AssistModeData, Unit> {
         private final URI baseAddress;

         AddOrUpdateAssistMode$1(Configuration.ConfigurationMethods $receiver) {
            this.baseAddress = Configuration.ConfigurationMethods.access$getBase$p($receiver).getAddress().resolve("AddAssistMode/");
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
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationMethods$RemoveAssistMode$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/AssistModeData;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class RemoveAssistMode$1 extends Method<AssistModeData, Unit> {
         private final URI baseAddress;

         RemoveAssistMode$1(Configuration.ConfigurationMethods $receiver) {
            this.baseAddress = Configuration.ConfigurationMethods.access$getBase$p($receiver).getAddress().resolve("RemoveAssistMode/");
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
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationMethods$RemoveItemNumber$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ItemNumber;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class RemoveItemNumber$1 extends Method<ItemNumber, Unit> {
         private final URI baseAddress;

         RemoveItemNumber$1(Configuration.ConfigurationMethods $receiver) {
            this.baseAddress = Configuration.ConfigurationMethods.access$getBase$p($receiver).getAddress().resolve("RemoveItemNumber/");
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationDataPoints;",
            "invoke"
      }
   )
   static final class DataPoints$2 extends Lambda<Configuration.ConfigurationDataPoints> implements Function0<Configuration.ConfigurationDataPoints> {
      final Configuration this$0;

      DataPoints$2(Configuration $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Configuration.ConfigurationDataPoints invoke() {
         return new Configuration.ConfigurationDataPoints(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$ConfigurationMethods;",
            "invoke"
      }
   )
   static final class Methods$2 extends Lambda<Configuration.ConfigurationMethods> implements Function0<Configuration.ConfigurationMethods> {
      final Configuration this$0;

      Methods$2(Configuration $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Configuration.ConfigurationMethods invoke() {
         return new Configuration.ConfigurationMethods(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$PowerPortStatus;",
            "",
            "value",
            "",
            "(Ljava/lang/String;IZ)V",
            "getValue",
            "()Z",
            "ACTIVE",
            "DEACTIVATED",
            "Companion",
            "domain-framework"
      }
   )
   public enum PowerPortStatus {
      ACTIVE(true),
      DEACTIVATED(false);

      @NotNull
      public static final Configuration.PowerPortStatus.Companion Companion = new Configuration.PowerPortStatus.Companion(null);
      private final boolean value;
      private static final Configuration.PowerPortStatus[] $VALUES = $values();

      PowerPortStatus(boolean value) {
         this.value = value;
      }

      public final boolean getValue() {
         return this.value;
      }

      private static final Configuration.PowerPortStatus[] $values() {
         return new Configuration.PowerPortStatus[]{ACTIVE, DEACTIVATED};
      }

      @JvmStatic
      @NotNull
      public static final Configuration.PowerPortStatus of(@Nullable Boolean b) {
         return Companion.of(b);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$PowerPortStatus$Companion;",
               "",
               "()V",
               "of",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$PowerPortStatus;",
               "b",
               "",
               "(Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$PowerPortStatus;",
               "domain-framework"
         }
      )
      public static final class Companion {
         private Companion() {
         }

         @JvmStatic
         @NotNull
         public final Configuration.PowerPortStatus of(@Nullable Boolean b) {
            return Intrinsics.areEqual(true, b) ? Configuration.PowerPortStatus.ACTIVE : Configuration.PowerPortStatus.DEACTIVATED;
         }

         public Companion(DefaultConstructorMarker $constructor_marker) {
            this();
         }
      }
   }
}
