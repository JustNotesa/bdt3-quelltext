package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data;

import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u00a7\u0001\u001a\u00030\u00a8\u00012\u0007\u0010\u00a9\u0001\u001a\u00020\u0000H\u0004R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u0004\u0018\u00010$X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010*\u001a\u0004\u0018\u00010\tX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u000b\"\u0004\b,\u0010\rR\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u00103\u001a\u0004\u0018\u000104X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u00109\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u0010:\u001a\u0004\u0018\u00010;X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010@\u001a\u000204X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010D\u001a\u0004\u0018\u00010EX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001e\u0010J\u001a\u0004\u0018\u000104X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u00109\u001a\u0004\bK\u00106\"\u0004\bL\u00108R\u001e\u0010M\u001a\u0004\u0018\u000104X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u00109\u001a\u0004\bN\u00106\"\u0004\bO\u00108R\u001e\u0010P\u001a\u0004\u0018\u00010$X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u0010)\u001a\u0004\bQ\u0010&\"\u0004\bR\u0010(R\u001c\u0010S\u001a\u0004\u0018\u00010TX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001e\u0010Y\u001a\u0004\u0018\u000104X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u00109\u001a\u0004\bZ\u00106\"\u0004\b[\u00108R\u001c\u0010\\\u001a\u0004\u0018\u00010;X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b]\u0010=\"\u0004\b^\u0010?R\u001e\u0010_\u001a\u0004\u0018\u00010$X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u0010)\u001a\u0004\b`\u0010&\"\u0004\ba\u0010(R\u001e\u0010b\u001a\u0004\u0018\u00010$X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u0010)\u001a\u0004\bc\u0010&\"\u0004\bd\u0010(R\u001c\u0010e\u001a\u0004\u0018\u00010.X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bf\u00100\"\u0004\bg\u00102R\u001e\u0010h\u001a\u0004\u0018\u00010$X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u0010)\u001a\u0004\bi\u0010&\"\u0004\bj\u0010(R\u001e\u0010k\u001a\u0004\u0018\u000104X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u00109\u001a\u0004\bl\u00106\"\u0004\bm\u00108R\u001c\u0010n\u001a\u0004\u0018\u00010oX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001c\u0010t\u001a\u0004\u0018\u00010\tX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bu\u0010\u000b\"\u0004\bv\u0010\rR\u001c\u0010w\u001a\u0004\u0018\u00010\tX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bx\u0010\u000b\"\u0004\by\u0010\rR\u001c\u0010z\u001a\u0004\u0018\u00010\tX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b{\u0010\u000b\"\u0004\b|\u0010\rR\u001e\u0010}\u001a\u0004\u0018\u000104X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u00109\u001a\u0004\b~\u00106\"\u0004\b\u007f\u00108R!\u0010\u0080\u0001\u001a\u0004\u0018\u00010$X\u0096\u000e\u00a2\u0006\u0012\n\u0002\u0010)\u001a\u0005\b\u0081\u0001\u0010&\"\u0005\b\u0082\u0001\u0010(R\"\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u0001X\u0096\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R\"\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0084\u0001X\u0096\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u008a\u0001\u0010\u0086\u0001\"\u0006\b\u008b\u0001\u0010\u0088\u0001R\"\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u0001X\u0096\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R!\u0010\u0092\u0001\u001a\u0004\u0018\u000104X\u0096\u000e\u00a2\u0006\u0012\n\u0002\u00109\u001a\u0005\b\u0093\u0001\u00106\"\u0005\b\u0094\u0001\u00108R\"\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0096\u0001X\u0096\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R!\u0010\u009b\u0001\u001a\u0004\u0018\u000104X\u0096\u000e\u00a2\u0006\u0012\n\u0002\u00109\u001a\u0005\b\u009c\u0001\u00106\"\u0005\b\u009d\u0001\u00108R!\u0010\u009e\u0001\u001a\u0004\u0018\u000104X\u0096\u000e\u00a2\u0006\u0012\n\u0002\u00109\u001a\u0005\b\u009f\u0001\u00106\"\u0005\b\u00a0\u0001\u00108R!\u0010\u00a1\u0001\u001a\u0004\u0018\u00010$X\u0096\u000e\u00a2\u0006\u0012\n\u0002\u0010)\u001a\u0005\b\u00a2\u0001\u0010&\"\u0005\b\u00a3\u0001\u0010(R!\u0010\u00a4\u0001\u001a\u0004\u0018\u00010$X\u0096\u000e\u00a2\u0006\u0012\n\u0002\u0010)\u001a\u0005\b\u00a5\u0001\u0010&\"\u0005\b\u00a6\u0001\u0010(\u00a8\u0006\u00aa\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BikeConfigurationData;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/HasDirty;",
         "()V",
         "assistModes",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistModeMut;",
         "getAssistModes",
         "()Ljava/util/Set;",
         "batteryKeyLockNumber",
         "",
         "getBatteryKeyLockNumber",
         "()Ljava/lang/String;",
         "setBatteryKeyLockNumber",
         "(Ljava/lang/String;)V",
         "bduProductCode",
         "getBduProductCode",
         "setBduProductCode",
         "bikeCategory",
         "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
         "getBikeCategory",
         "()Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
         "setBikeCategory",
         "(Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;)V",
         "bikeId",
         "Ljava/util/UUID;",
         "getBikeId",
         "()Ljava/util/UUID;",
         "setBikeId",
         "(Ljava/util/UUID;)V",
         "connectModuleReadiness",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/EConnectModuleReadiness;",
         "getConnectModuleReadiness",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/EConnectModuleReadiness;",
         "setConnectModuleReadiness",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/EConnectModuleReadiness;)V",
         "curAdjustedWheelCircumference",
         "",
         "getCurAdjustedWheelCircumference",
         "()Ljava/lang/Double;",
         "setCurAdjustedWheelCircumference",
         "(Ljava/lang/Double;)V",
         "Ljava/lang/Double;",
         "displayLanguage",
         "getDisplayLanguage",
         "setDisplayLanguage",
         "gearshiftType",
         "Lcom/bosch/ebike/bes3/messagebus/IdentifierAvailableApplication;",
         "getGearshiftType",
         "()Lcom/bosch/ebike/bes3/messagebus/IdentifierAvailableApplication;",
         "setGearshiftType",
         "(Lcom/bosch/ebike/bes3/messagebus/IdentifierAvailableApplication;)V",
         "highPowerPortConfigurableIbd",
         "",
         "getHighPowerPortConfigurableIbd",
         "()Ljava/lang/Boolean;",
         "setHighPowerPortConfigurableIbd",
         "(Ljava/lang/Boolean;)V",
         "Ljava/lang/Boolean;",
         "highPowerPortStatus",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$PowerPortStatus;",
         "getHighPowerPortStatus",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$PowerPortStatus;",
         "setHighPowerPortStatus",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration$PowerPortStatus;)V",
         "isDirty",
         "()Z",
         "setDirty",
         "(Z)V",
         "lengthUnit",
         "Lcom/bosch/ebike/bes3/messagebus/UnitEnumType$UnitEnum;",
         "getLengthUnit",
         "()Lcom/bosch/ebike/bes3/messagebus/UnitEnumType$UnitEnum;",
         "setLengthUnit",
         "(Lcom/bosch/ebike/bes3/messagebus/UnitEnumType$UnitEnum;)V",
         "lightAttached",
         "getLightAttached",
         "setLightAttached",
         "lightConfigurableIbd",
         "getLightConfigurableIbd",
         "setLightConfigurableIbd",
         "lightPower",
         "getLightPower",
         "setLightPower",
         "lightStatus",
         "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationEnumType$BikeLightConfigurationEnum;",
         "getLightStatus",
         "()Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationEnumType$BikeLightConfigurationEnum;",
         "setLightStatus",
         "(Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationEnumType$BikeLightConfigurationEnum;)V",
         "lowPowerPortConfigurableIbd",
         "getLowPowerPortConfigurableIbd",
         "setLowPowerPortConfigurableIbd",
         "lowPowerPortStatus",
         "getLowPowerPortStatus",
         "setLowPowerPortStatus",
         "maxAdjustedWheelCircumference",
         "getMaxAdjustedWheelCircumference",
         "setMaxAdjustedWheelCircumference",
         "maxGearRatio",
         "getMaxGearRatio",
         "setMaxGearRatio",
         "maxSpeed",
         "getMaxSpeed",
         "setMaxSpeed",
         "minAdjustedWheelCircumference",
         "getMinAdjustedWheelCircumference",
         "setMinAdjustedWheelCircumference",
         "multiPurposePortConfigurableIbd",
         "getMultiPurposePortConfigurableIbd",
         "setMultiPurposePortConfigurableIbd",
         "multiPurposePortStatus",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus;",
         "getMultiPurposePortStatus",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus;",
         "setMultiPurposePortStatus",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus;)V",
         "oemBikeId",
         "getOemBikeId",
         "setOemBikeId",
         "productApplicationId",
         "getProductApplicationId",
         "setProductApplicationId",
         "productLine",
         "getProductLine",
         "setProductLine",
         "rangeExtenderReadiness",
         "getRangeExtenderReadiness",
         "setRangeExtenderReadiness",
         "rearWheelCircumferenceOem",
         "getRearWheelCircumferenceOem",
         "setRearWheelCircumferenceOem",
         "secondSpeedSource",
         "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
         "getSecondSpeedSource",
         "()Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
         "setSecondSpeedSource",
         "(Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;)V",
         "speedSource",
         "getSpeedSource",
         "setSpeedSource",
         "startupAssistMode",
         "Lcom/bosch/ebike/bes3/messagebus/StartAssistModePositionEnumType$StartAssistModePositionEnum;",
         "getStartupAssistMode",
         "()Lcom/bosch/ebike/bes3/messagebus/StartAssistModePositionEnumType$StartAssistModePositionEnum;",
         "setStartupAssistMode",
         "(Lcom/bosch/ebike/bes3/messagebus/StartAssistModePositionEnumType$StartAssistModePositionEnum;)V",
         "startupAssistModeConfigurable",
         "getStartupAssistModeConfigurable",
         "setStartupAssistModeConfigurable",
         "timeFormat",
         "Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumType$TimeFormatEnum;",
         "getTimeFormat",
         "()Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumType$TimeFormatEnum;",
         "setTimeFormat",
         "(Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumType$TimeFormatEnum;)V",
         "walkAssistanceAllowed",
         "getWalkAssistanceAllowed",
         "setWalkAssistanceAllowed",
         "walkAssistanceEnabled",
         "getWalkAssistanceEnabled",
         "setWalkAssistanceEnabled",
         "walkAssistanceMaximumSpeed",
         "getWalkAssistanceMaximumSpeed",
         "setWalkAssistanceMaximumSpeed",
         "walkAssistanceSpeed",
         "getWalkAssistanceSpeed",
         "setWalkAssistanceSpeed",
         "copyFrom",
         "",
         "other",
         "domain-framework"
   }
)
public class BikeConfigurationData implements HasDirty {
   private boolean isDirty;
   @Nullable
   private Configuration.PowerPortStatus lowPowerPortStatus;
   @Nullable
   private Configuration.PowerPortStatus highPowerPortStatus;
   @Nullable
   private Boolean lowPowerPortConfigurableIbd;
   @Nullable
   private Boolean highPowerPortConfigurableIbd;
   @Nullable
   private MultiPurposePortStatus multiPurposePortStatus;
   @Nullable
   private Boolean multiPurposePortConfigurableIbd;
   @Nullable
   private Boolean lightAttached;
   @Nullable
   private BikeLightConfigurationEnum lightStatus;
   @Nullable
   private Double lightPower;
   @Nullable
   private Boolean lightConfigurableIbd;
   @Nullable
   private String displayLanguage;
   @Nullable
   private TimeFormatEnum timeFormat;
   @Nullable
   private UnitEnum lengthUnit;
   @Nullable
   private EConnectModuleReadiness connectModuleReadiness;
   @Nullable
   private Boolean rangeExtenderReadiness;
   @Nullable
   private UUID bikeId;
   @Nullable
   private String oemBikeId;
   @Nullable
   private String productLine;
   @Nullable
   private String productApplicationId;
   @Nullable
   private BikeCategoryEnum bikeCategory;
   @Nullable
   private IdentifierAvailableApplication gearshiftType;
   @Nullable
   private Double maxGearRatio;
   @Nullable
   private IdentifierAvailableApplication maxSpeed;
   @Nullable
   private Double rearWheelCircumferenceOem;
   @Nullable
   private SpeedSourceConfigurationEnum speedSource;
   @Nullable
   private SpeedSourceConfigurationEnum secondSpeedSource;
   @Nullable
   private String batteryKeyLockNumber;
   @Nullable
   private Boolean walkAssistanceAllowed;
   @Nullable
   private Boolean walkAssistanceEnabled;
   @Nullable
   private Double walkAssistanceMaximumSpeed;
   @Nullable
   private Double walkAssistanceSpeed;
   @Nullable
   private Double curAdjustedWheelCircumference;
   @Nullable
   private Double minAdjustedWheelCircumference;
   @Nullable
   private Double maxAdjustedWheelCircumference;
   @NotNull
   private final Set<IbdAssistModeMut> assistModes = new LinkedHashSet<>();
   @Nullable
   private StartAssistModePositionEnum startupAssistMode;
   @Nullable
   private Boolean startupAssistModeConfigurable;
   @Nullable
   private String bduProductCode;

   protected final void copyFrom(@NotNull BikeConfigurationData other) {
      Intrinsics.checkNotNullParameter(other, "other");
      this.setDirty(other.isDirty());
      this.setLowPowerPortStatus(other.getLowPowerPortStatus());
      this.setHighPowerPortStatus(other.getHighPowerPortStatus());
      this.setLowPowerPortConfigurableIbd(other.getLowPowerPortConfigurableIbd());
      this.setHighPowerPortConfigurableIbd(other.getHighPowerPortConfigurableIbd());
      this.setMultiPurposePortStatus(other.getMultiPurposePortStatus());
      this.setMultiPurposePortConfigurableIbd(other.getMultiPurposePortConfigurableIbd());
      this.setLightAttached(other.getLightAttached());
      this.setLightStatus(other.getLightStatus());
      this.setLightPower(other.getLightPower());
      this.setLightConfigurableIbd(other.getLightConfigurableIbd());
      this.setDisplayLanguage(other.getDisplayLanguage());
      this.setTimeFormat(other.getTimeFormat());
      this.setLengthUnit(other.getLengthUnit());
      this.setBikeId(other.getBikeId());
      this.setOemBikeId(other.getOemBikeId());
      this.setProductLine(other.getProductLine());
      this.setBikeCategory(other.getBikeCategory());
      this.setGearshiftType(other.getGearshiftType());
      this.setMaxGearRatio(other.getMaxGearRatio());
      this.setRearWheelCircumferenceOem(other.getRearWheelCircumferenceOem());
      this.setMaxSpeed(other.getMaxSpeed());
      this.setSpeedSource(other.getSpeedSource());
      this.setSecondSpeedSource(other.getSecondSpeedSource());
      this.setBatteryKeyLockNumber(other.getBatteryKeyLockNumber());
      this.setWalkAssistanceAllowed(other.getWalkAssistanceAllowed());
      this.setWalkAssistanceEnabled(other.getWalkAssistanceEnabled());
      this.setWalkAssistanceMaximumSpeed(other.getWalkAssistanceMaximumSpeed());
      this.setWalkAssistanceSpeed(other.getWalkAssistanceSpeed());
      this.setCurAdjustedWheelCircumference(other.getCurAdjustedWheelCircumference());
      this.setMinAdjustedWheelCircumference(other.getMinAdjustedWheelCircumference());
      this.setMaxAdjustedWheelCircumference(other.getMaxAdjustedWheelCircumference());
      this.assistModes.clear();
      CollectionsKt.addAll(this.assistModes, other.assistModes);
      this.setStartupAssistMode(other.getStartupAssistMode());
      this.setStartupAssistModeConfigurable(other.getStartupAssistModeConfigurable());
      this.setBduProductCode(other.getBduProductCode());
   }

   @Override
   public boolean isDirty() {
      return this.isDirty;
   }

   @Override
   public void setDirty(boolean $set$$$) {
      this.isDirty = $set$$$;
   }

   @Nullable
   public Configuration.PowerPortStatus getLowPowerPortStatus() {
      return this.lowPowerPortStatus;
   }

   public void setLowPowerPortStatus(@Nullable Configuration.PowerPortStatus $set$$$) {
      this.lowPowerPortStatus = $set$$$;
   }

   @Nullable
   public Configuration.PowerPortStatus getHighPowerPortStatus() {
      return this.highPowerPortStatus;
   }

   public void setHighPowerPortStatus(@Nullable Configuration.PowerPortStatus $set$$$) {
      this.highPowerPortStatus = $set$$$;
   }

   @Nullable
   public Boolean getLowPowerPortConfigurableIbd() {
      return this.lowPowerPortConfigurableIbd;
   }

   public void setLowPowerPortConfigurableIbd(@Nullable Boolean $set$$$) {
      this.lowPowerPortConfigurableIbd = $set$$$;
   }

   @Nullable
   public Boolean getHighPowerPortConfigurableIbd() {
      return this.highPowerPortConfigurableIbd;
   }

   public void setHighPowerPortConfigurableIbd(@Nullable Boolean $set$$$) {
      this.highPowerPortConfigurableIbd = $set$$$;
   }

   @Nullable
   public MultiPurposePortStatus getMultiPurposePortStatus() {
      return this.multiPurposePortStatus;
   }

   public void setMultiPurposePortStatus(@Nullable MultiPurposePortStatus $set$$$) {
      this.multiPurposePortStatus = $set$$$;
   }

   @Nullable
   public Boolean getMultiPurposePortConfigurableIbd() {
      return this.multiPurposePortConfigurableIbd;
   }

   public void setMultiPurposePortConfigurableIbd(@Nullable Boolean $set$$$) {
      this.multiPurposePortConfigurableIbd = $set$$$;
   }

   @Nullable
   public Boolean getLightAttached() {
      return this.lightAttached;
   }

   public void setLightAttached(@Nullable Boolean $set$$$) {
      this.lightAttached = $set$$$;
   }

   @Nullable
   public BikeLightConfigurationEnum getLightStatus() {
      return this.lightStatus;
   }

   public void setLightStatus(@Nullable BikeLightConfigurationEnum $set$$$) {
      this.lightStatus = $set$$$;
   }

   @Nullable
   public Double getLightPower() {
      return this.lightPower;
   }

   public void setLightPower(@Nullable Double $set$$$) {
      this.lightPower = $set$$$;
   }

   @Nullable
   public Boolean getLightConfigurableIbd() {
      return this.lightConfigurableIbd;
   }

   public void setLightConfigurableIbd(@Nullable Boolean $set$$$) {
      this.lightConfigurableIbd = $set$$$;
   }

   @Nullable
   public String getDisplayLanguage() {
      return this.displayLanguage;
   }

   public void setDisplayLanguage(@Nullable String $set$$$) {
      this.displayLanguage = $set$$$;
   }

   @Nullable
   public TimeFormatEnum getTimeFormat() {
      return this.timeFormat;
   }

   public void setTimeFormat(@Nullable TimeFormatEnum $set$$$) {
      this.timeFormat = $set$$$;
   }

   @Nullable
   public UnitEnum getLengthUnit() {
      return this.lengthUnit;
   }

   public void setLengthUnit(@Nullable UnitEnum $set$$$) {
      this.lengthUnit = $set$$$;
   }

   @Nullable
   public EConnectModuleReadiness getConnectModuleReadiness() {
      return this.connectModuleReadiness;
   }

   public void setConnectModuleReadiness(@Nullable EConnectModuleReadiness $set$$$) {
      this.connectModuleReadiness = $set$$$;
   }

   @Nullable
   public Boolean getRangeExtenderReadiness() {
      return this.rangeExtenderReadiness;
   }

   public void setRangeExtenderReadiness(@Nullable Boolean $set$$$) {
      this.rangeExtenderReadiness = $set$$$;
   }

   @Nullable
   public UUID getBikeId() {
      return this.bikeId;
   }

   public void setBikeId(@Nullable UUID $set$$$) {
      this.bikeId = $set$$$;
   }

   @Nullable
   public String getOemBikeId() {
      return this.oemBikeId;
   }

   public void setOemBikeId(@Nullable String $set$$$) {
      this.oemBikeId = $set$$$;
   }

   @Nullable
   public String getProductLine() {
      return this.productLine;
   }

   public void setProductLine(@Nullable String $set$$$) {
      this.productLine = $set$$$;
   }

   @Nullable
   public String getProductApplicationId() {
      return this.productApplicationId;
   }

   public void setProductApplicationId(@Nullable String $set$$$) {
      this.productApplicationId = $set$$$;
   }

   @Nullable
   public BikeCategoryEnum getBikeCategory() {
      return this.bikeCategory;
   }

   public void setBikeCategory(@Nullable BikeCategoryEnum $set$$$) {
      this.bikeCategory = $set$$$;
   }

   @Nullable
   public IdentifierAvailableApplication getGearshiftType() {
      return this.gearshiftType;
   }

   public void setGearshiftType(@Nullable IdentifierAvailableApplication $set$$$) {
      this.gearshiftType = $set$$$;
   }

   @Nullable
   public Double getMaxGearRatio() {
      return this.maxGearRatio;
   }

   public void setMaxGearRatio(@Nullable Double $set$$$) {
      this.maxGearRatio = $set$$$;
   }

   @Nullable
   public IdentifierAvailableApplication getMaxSpeed() {
      return this.maxSpeed;
   }

   public void setMaxSpeed(@Nullable IdentifierAvailableApplication $set$$$) {
      this.maxSpeed = $set$$$;
   }

   @Nullable
   public Double getRearWheelCircumferenceOem() {
      return this.rearWheelCircumferenceOem;
   }

   public void setRearWheelCircumferenceOem(@Nullable Double $set$$$) {
      this.rearWheelCircumferenceOem = $set$$$;
   }

   @Nullable
   public SpeedSourceConfigurationEnum getSpeedSource() {
      return this.speedSource;
   }

   public void setSpeedSource(@Nullable SpeedSourceConfigurationEnum $set$$$) {
      this.speedSource = $set$$$;
   }

   @Nullable
   public SpeedSourceConfigurationEnum getSecondSpeedSource() {
      return this.secondSpeedSource;
   }

   public void setSecondSpeedSource(@Nullable SpeedSourceConfigurationEnum $set$$$) {
      this.secondSpeedSource = $set$$$;
   }

   @Nullable
   public String getBatteryKeyLockNumber() {
      return this.batteryKeyLockNumber;
   }

   public void setBatteryKeyLockNumber(@Nullable String $set$$$) {
      this.batteryKeyLockNumber = $set$$$;
   }

   @Nullable
   public Boolean getWalkAssistanceAllowed() {
      return this.walkAssistanceAllowed;
   }

   public void setWalkAssistanceAllowed(@Nullable Boolean $set$$$) {
      this.walkAssistanceAllowed = $set$$$;
   }

   @Nullable
   public Boolean getWalkAssistanceEnabled() {
      return this.walkAssistanceEnabled;
   }

   public void setWalkAssistanceEnabled(@Nullable Boolean $set$$$) {
      this.walkAssistanceEnabled = $set$$$;
   }

   @Nullable
   public Double getWalkAssistanceMaximumSpeed() {
      return this.walkAssistanceMaximumSpeed;
   }

   public void setWalkAssistanceMaximumSpeed(@Nullable Double $set$$$) {
      this.walkAssistanceMaximumSpeed = $set$$$;
   }

   @Nullable
   public Double getWalkAssistanceSpeed() {
      return this.walkAssistanceSpeed;
   }

   public void setWalkAssistanceSpeed(@Nullable Double $set$$$) {
      this.walkAssistanceSpeed = $set$$$;
   }

   @Nullable
   public Double getCurAdjustedWheelCircumference() {
      return this.curAdjustedWheelCircumference;
   }

   public void setCurAdjustedWheelCircumference(@Nullable Double $set$$$) {
      this.curAdjustedWheelCircumference = $set$$$;
   }

   @Nullable
   public Double getMinAdjustedWheelCircumference() {
      return this.minAdjustedWheelCircumference;
   }

   public void setMinAdjustedWheelCircumference(@Nullable Double $set$$$) {
      this.minAdjustedWheelCircumference = $set$$$;
   }

   @Nullable
   public Double getMaxAdjustedWheelCircumference() {
      return this.maxAdjustedWheelCircumference;
   }

   public void setMaxAdjustedWheelCircumference(@Nullable Double $set$$$) {
      this.maxAdjustedWheelCircumference = $set$$$;
   }

   @NotNull
   public final Set<IbdAssistModeMut> getAssistModes() {
      return this.assistModes;
   }

   @Nullable
   public StartAssistModePositionEnum getStartupAssistMode() {
      return this.startupAssistMode;
   }

   public void setStartupAssistMode(@Nullable StartAssistModePositionEnum $set$$$) {
      this.startupAssistMode = $set$$$;
   }

   @Nullable
   public Boolean getStartupAssistModeConfigurable() {
      return this.startupAssistModeConfigurable;
   }

   public void setStartupAssistModeConfigurable(@Nullable Boolean $set$$$) {
      this.startupAssistModeConfigurable = $set$$$;
   }

   @Nullable
   public String getBduProductCode() {
      return this.bduProductCode;
   }

   public void setBduProductCode(@Nullable String $set$$$) {
      this.bduProductCode = $set$$$;
   }
}
