package com.bosch.ebike.diagnostic.bdp.ui.common.util.translation;

import com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.ImageProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import javafx.beans.binding.Bindings;
import org.apache.commons.lang3.StringUtils;
import javafx.beans.binding.StringBinding;
import javafx.scene.image.Image;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class SharedProperties {
   private static final Logger LOGGER = LoggerFactory.getLogger(SharedProperties.class);
   private final BdPropertiesFactory propertiesFactory;
   private SharedProperties.TxtProperties txtProps;
   private SharedProperties.ProductImages productImages;
   private SharedProperties.ActuatorTestImages actuatorTestImages;

   @Inject
   public SharedProperties(BdPropertiesFactory propertiesFactory) {
      this.propertiesFactory = propertiesFactory;
   }

   @Inject
   public void init() {
      this.txtProps = this.propertiesFactory.createTextProperties(SharedProperties.TxtProperties.class);
      this.productImages = this.propertiesFactory.createImageProperties(SharedProperties.ProductImages.class);
      this.actuatorTestImages = this.propertiesFactory.createImageProperties(SharedProperties.ActuatorTestImages.class);
   }

   public SharedProperties.ActuatorTestImages getActuatorTestImages() {
      return this.actuatorTestImages;
   }

   public SharedProperties.TxtProperties getTextProperty() {
      return this.txtProps;
   }

   public SharedProperties.ProductImages productImages() {
      return this.productImages;
   }

   public StringBinding typeToProperty(@Nullable TYPE_VARIANT typeVariant) {
      if (typeVariant == null) {
         return this.txtProps.unknown();
      }

      return switch (typeVariant.getType()) {
         case BATTERY -> this.txtProps.battery();
         case DRIVE_UNIT -> this.txtProps.driveUnit();
         case DISPLAY -> this.txtProps.display();
         case REMOTE_CONTROL -> this.txtProps.remoteControl();
         case ANTI_LOCK_BRAKE_SYSTEM -> this.txtProps.antiLockBrakeSystem();
         case CONNECT_MODULE -> this.txtProps.connectModule();
         case BOSCH_BLE_DEVICE -> this.bleTypeToProperty(typeVariant);
         case THIRD_PARTY_DEVICE -> this.thirdPartyTypeToProperty(typeVariant);
         case BES2_DISPLAY -> this.txtProps.display();
         case BES2_MOTOR -> this.txtProps.driveUnit();
         case BES2_BATTERY -> this.txtProps.battery();
         case BES2_ANTI_LOCK_BRAKE_SYSTEM -> this.txtProps.antiLockBrakeSystem();
      };
   }

   public StringBinding typeToProperty(@Nullable TYPE type) {
      // REKONSTRUIERT aus Bytecode: Enum-Switch (SwitchMap SharedProperties$1), null -> unknown()
      if (type == null) {
         return this.txtProps.unknown();
      }
      return switch (type) {
         case BATTERY -> this.txtProps.battery();
         case DRIVE_UNIT -> this.txtProps.driveUnit();
         case DISPLAY -> this.txtProps.display();
         case REMOTE_CONTROL -> this.txtProps.remoteControl();
         case ANTI_LOCK_BRAKE_SYSTEM -> this.txtProps.antiLockBrakeSystem();
         case CONNECT_MODULE -> this.txtProps.connectModule();
         case BOSCH_BLE_DEVICE -> {
            LOGGER.error("Illegal argument for typeToProperty: BOSCH_BLE_DEVICE", new Exception());
            yield this.txtProps.unknown();
         }
         case THIRD_PARTY_DEVICE -> this.txtProps.unknown();
         case BES2_DISPLAY -> this.txtProps.display();
         case BES2_MOTOR -> this.txtProps.driveUnit();
         case BES2_BATTERY -> this.txtProps.battery();
         case BES2_ANTI_LOCK_BRAKE_SYSTEM -> this.txtProps.antiLockBrakeSystem();
      };
   }

   public StringBinding componentToProperty(@Nullable Component component) {
      if (component instanceof RemoteControl ignored) {
         return this.txtProps.remoteControl();
      }
      if (component instanceof Battery ignored) {
         return this.txtProps.battery();
      }
      if (component instanceof DriveUnit ignored) {
         return this.txtProps.driveUnit();
      }
      if (component instanceof HeadUnit ignored) {
         return this.txtProps.display();
      }
      if (component instanceof AntiLockBrakeSystem ignored) {
         return this.txtProps.antiLockBrakeSystem();
      }
      if (component instanceof ConnectModule ignored) {
         return this.txtProps.connectModule();
      }
      return this.txtProps.unknown();
   }

   private StringBinding bleTypeToProperty(@NotNull TYPE_VARIANT typeVariant) {
      return switch (typeVariant) {
         case BOSCH_BLE_DEVICE_BHU3200 -> this.txtProps.display();
         case BOSCH_BLE_DEVICE_BRC3300, BOSCH_BLE_DEVICE_BRC3310 -> this.txtProps.remoteControl();
         case BLE_E_SHIFT_DEVICE -> this.txtProps.eShift();
         default -> this.txtProps.unknown();
      };
   }

   private StringBinding thirdPartyTypeToProperty(TYPE_VARIANT typeVariant) {
      return switch (typeVariant) {
         case CAN_E_SHIFT_DEVICE -> this.txtProps.eShift();
         default -> this.txtProps.unknown();
      };
   }

   @NotNull
   public StringBinding productCodeToComponentPseudoName(String productCode) {
      StringBinding result = this.productCodeToComponentPseudoNameOrNull(productCode);
      return result == null ? Bindings.createStringBinding(() -> productCode) : result;
   }

   @Nullable
   public StringBinding productCodeToComponentPseudoNameOrNull(String productCode) {
      if (productCode.startsWith("BRC")) {
         return this.txtProps.remoteControl();
      } else if (productCode.startsWith("BDU")) {
         return this.txtProps.driveUnit();
      } else if (productCode.startsWith("BBP")) {
         return this.txtProps.battery();
      } else if (productCode.startsWith("BHU")) {
         return this.txtProps.display();
      } else if (productCode.startsWith("BAS")) {
         return this.txtProps.antiLockBrakeSystem();
      } else {
         return productCode.startsWith("BCM") ? this.txtProps.connectModule() : null;
      }
   }

   public Image typeVariantToIcon(@Nullable TYPE_VARIANT typeVariant) {
      // REKONSTRUIERT aus Bytecode: Enum-Switch (SwitchMap SharedProperties$1), null -> unknownIcon()
      String imagePath;
      if (typeVariant == null) {
         imagePath = this.productImages.unknownIcon();
      } else {
         imagePath = switch (typeVariant) {
            case BOSCH_BLE_DEVICE_BHU3200 -> this.productImages.boschBleDeviceBHU3200();
            case BOSCH_BLE_DEVICE_BRC3300 -> this.productImages.boschBleDeviceBRC3300();
            case BOSCH_BLE_DEVICE_BRC3310 -> this.productImages.boschBleDeviceBRC3310();
            case BLE_E_SHIFT_DEVICE -> this.productImages.eShift();
            case CAN_E_SHIFT_DEVICE -> this.productImages.eShift();
            case REMOTE_CONTROL_BRC3100 -> this.productImages.remoteControlBRC3100();
            case REMOTE_CONTROL_BRC3800 -> this.productImages.remoteControlBRC3800();
            case REMOTE_CONTROL_BRC3600 -> this.productImages.remoteControlBRC3600();
            case REMOTE_CONTROL_UNKNOWN -> this.productImages.transparent();
            case DRIVE_UNIT_ACTIVE_LINE_BDU332X -> this.productImages.driveUnitActiveLineBDU332X();
            case DRIVE_UNIT_ACTIVE_LINE_PLUS_BDU334X -> this.productImages.driveUnitActiveLinePlusBDU334X();
            case DRIVE_UNIT_PERFORMANCE_LINE_SX_BDU314X -> this.productImages.driveUnitPerformanceLineSxBDU314X();
            case DRIVE_UNIT_PERFORMANCE_LINE_SPRINT_BDU318X -> this.productImages.driveUnitPerformanceLineSprintBDU318X();
            case DRIVE_UNIT_PERFORMANCE_LINE_BDU336X -> this.productImages.driveUnitPerformanceLineBDU336X();
            case DRIVE_UNIT_PERFORMANCE_LINE_SPORT_BDU338X -> this.productImages.driveUnitPerformanceLineSportBDU338X();
            case DRIVE_UNIT_CARGO_LINE_BDU374X -> this.productImages.driveUnitCargoLineBDU374X();
            case DRIVE_UNIT_CARGO_LINE_BDU384X -> this.productImages.driveUnitCargoLineBDU384X();
            case DRIVE_UNIT_PERFORMANCE_LINE_CX_BDU374X -> this.productImages.driveUnitPerformanceLineCxBDU374X();
            case DRIVE_UNIT_PERFORMANCE_LINE_CX_BDU384X -> this.productImages.driveUnitPerformanceLineCxBDU384X();
            case DRIVE_UNIT_PERFORMANCE_LINE_CX_RACE_BDU376X -> this.productImages.driveUnitPerformanceLineCxRaceBDU376X();
            case DRIVE_UNIT_PERFORMANCE_LINE_SPEED_BDU388X -> this.productImages.driveUnitPerformanceLineSpeedBDU388X();
            case DRIVE_UNIT_SPEED_BDU378X -> this.productImages.driveUnitSpeedBDU378X();
            case DRIVE_UNIT_BDU374X_UNKNOWN_PRODUCT_ID -> this.productImages.driveUnitNoLabel();
            case DRIVE_UNIT_BDU384X_UNKNOWN_PRODUCT_ID -> this.productImages.driveUnitNoLabel();
            case DRIVE_UNIT_UNKNOWN -> this.productImages.transparent();
            case DISPLAY_KIOX_300_BHU3600 -> this.productImages.displayKiox300BHU3600();
            case DISPLAY_KIOX_500_BHU3700 -> this.productImages.displayKiox500BHU3700();
            case DISPLAY_PURION_400_BHU3500 -> this.productImages.displayPurion400BHU3500();
            case DISPLAY_UNKNOWN -> this.productImages.transparent();
            case BATTERY_POWER_PACK_RACK_400_BBP334X -> this.productImages.batteryPowerPack400RackBBP334X();
            case BATTERY_POWER_PACK_RACK_500_BBP335X -> this.productImages.batteryPowerPack500RackBBP335X();
            case BATTERY_POWER_PACK_RACK_UNKNOWN -> this.productImages.transparent();
            case BATTERY_POWER_TUBE_750_BBP377X -> this.productImages.batteryPowerTube750BBP377X();
            case BATTERY_POWER_TUBE_625_BBP376X -> this.productImages.batteryPowerTube625BBP376X();
            case BATTERY_POWER_TUBE_500_BBP375X -> this.productImages.batteryPowerTube500BBP375X();
            case BATTERY_POWER_TUBE_21700_600_BBP386X -> this.productImages.batteryPowerTube600BBP386X();
            case BATTERY_POWER_TUBE_21700_800_BBP388X -> this.productImages.batteryPowerTube800BBP388X();
            case BATTERY_POWER_TUBE_UNKNOWN -> this.productImages.transparent();
            case BATTERY_POWER_PACK_400_FRAME_BBP354X -> this.productImages.batteryPowerPack400FrameBBP354X();
            case BATTERY_POWER_PACK_500_FRAME_BBP355X -> this.productImages.batteryPowerPack500FrameBBP355X();
            case BATTERY_POWER_PACK_600_FRAME_BBP356X -> this.productImages.batteryPowerPack600FrameBBP356X();
            case BATTERY_POWER_PACK_725_FRAME_BBP357X -> this.productImages.batteryPowerPack725FrameBBP357X();
            case BATTERY_POWER_PACK_800_FRAME_BBP358X -> this.productImages.batteryPowerPack800FrameBBP358X();
            case BATTERY_POWER_PACK_FRAME_UNKNOWN -> this.productImages.transparent();
            case BATTERY_COMPACT_TUBE_400_BBP324X -> this.productImages.batteryCompactTube400BBP324X();
            case BATTERY_POWER_MORE_250_BBP362X -> this.productImages.batteryPowerMore250BBP362X();
            case BATTERY_UNKNOWN -> this.productImages.transparent();
            case ANTI_LOCK_BRAKE_SYSTEM_BAS32XX -> this.productImages.antiLockBrakeSystemBAS32XX();
            case ANTI_LOCK_BRAKE_SYSTEM_BAS33XX -> this.productImages.antiLockBrakeSystemBAS32XX();
            case ANTI_LOCK_BRAKE_SYSTEM_UNKNOWN -> this.productImages.antiLockBrakeSystemBAS32XX();
            case CONNECT_MODULE_BCM31XX -> this.productImages.connectModule();
            case CONNECT_MODULE_UNKNOWN -> this.productImages.connectModule();
            case CONNECT_MODULE -> this.productImages.transparent();
            case BOSCH_BLE_DEVICE_UNKNOWN -> this.productImages.transparent();
            case THIRD_PARTY_DEVICE_UNKNOWN -> this.productImages.transparent();
            case BES2_DISPLAY_BUI210_PURION -> this.productImages.bes2DisplayBui21xPurion();
            case BES2_DISPLAY_BUI215_PURION -> this.productImages.bes2DisplayBui21xPurion();
            case BES2_DISPLAY_BUI250_INTUVIA -> this.productImages.bes2DisplayBui250Intuvia();
            case BES2_DISPLAY_BUI251_INTUVIA -> this.productImages.bes2DisplayBui251Intuvia();
            case BES2_DISPLAY_BUI255_INTUVIA -> this.productImages.bes2DisplayBui255Intuvia();
            case BES2_DISPLAY_BUI270_NYON -> this.productImages.bes2DisplayBui27xNyon();
            case BES2_DISPLAY_BUI275_NYON -> this.productImages.bes2DisplayBui27xNyon();
            case BES2_DISPLAY_BUI330_KIOX -> this.productImages.bes2DisplayBui330Kiox();
            case BES2_DISPLAY_BUI350_NYON -> this.productImages.bes2DisplayBui350Nyon();
            case BES2_DISPLAY_CUI100_COBI -> this.productImages.bes2DisplayCui100Cobi();
            case BES2_DISPLAY_UNKNOWN -> this.productImages.transparent();
            case BES2_MOTOR_UNKNOWN -> this.productImages.transparent();
            case BES2_MOTOR_PERFORMANCE_LINE_BDU250 -> this.productImages.bes2MotorPerformanceLineGen2();
            case BES2_MOTOR_PERFORMANCE_LINE_BDU280 -> this.productImages.bes2MotorPerformanceLineGen2();
            case BES2_MOTOR_PERFORMANCE_LINE_BDU290 -> this.productImages.bes2MotorPerformanceLineGen2();
            case BES2_MOTOR_PERFORMANCE_LINE_BDU365 -> this.productImages.bes2MotorPerformanceLineGen3();
            case BES2_MOTOR_PERFORMANCE_LINE_BDU385 -> this.productImages.bes2MotorPerformanceLineGen3();
            case BES2_MOTOR_PERFORMANCE_LINE_BDU386 -> this.productImages.bes2MotorPerformanceLineGen3();
            case BES2_MOTOR_PERFORMANCE_LINE_CX_BDU250 -> this.productImages.bes2MotorPerformanceLineCxGen2();
            case BES2_MOTOR_PERFORMANCE_LINE_CX_BDU280 -> this.productImages.bes2MotorPerformanceLineCxGen2();
            case BES2_MOTOR_PERFORMANCE_LINE_CX_BDU450 -> this.productImages.bes2MotorPerformanceLineCxGen4();
            case BES2_MOTOR_PERFORMANCE_LINE_CX_BDU480 -> this.productImages.bes2MotorPerformanceLineCxGen4();
            case BES2_MOTOR_PERFORMANCE_LINE_SPEED_BDU490 -> this.productImages.bes2MotorPerformanceLineGen4();
            case BES2_MOTOR_ACTIVE_LINE_BDU250 -> this.productImages.bes2MotorActiveLineGen2();
            case BES2_MOTOR_ACTIVE_LINE_BDU255 -> this.productImages.bes2MotorActiveLineGen2();
            case BES2_MOTOR_ACTIVE_LINE_BDU280 -> this.productImages.bes2MotorActiveLineGen2();
            case BES2_MOTOR_ACTIVE_LINE_BDU310 -> this.productImages.bes2MotorActiveLineGen3();
            case BES2_MOTOR_ACTIVE_LINE_BDU330 -> this.productImages.bes2MotorActiveLineGen3();
            case BES2_MOTOR_ACTIVE_LINE_PLUS_BDU350 -> this.productImages.bes2MotorActiveLinePlusGen3();
            case BES2_MOTOR_ACTIVE_LINE_PLUS_BDU380 -> this.productImages.bes2MotorActiveLinePlusGen3();
            case BES2_BATTERY_RACK_400_PERFORMANCE_LINE -> this.productImages.bes2BatteryRack400PerformanceLine();
            case BES2_BATTERY_FRAME_400_PERFORMANCE_LINE -> this.productImages.bes2BatteryFrame400PerformanceLine();
            case BES2_BATTERY_POWER_TUBE_500_HORIZONTAL -> this.productImages.bes2BatteryPowerTube500Horizontal();
            case BES2_BATTERY_POWER_TUBE_500_VERTICAL -> this.productImages.bes2BatteryPowerTube500Vertical();
            case BES2_BATTERY_POWER_TUBE_600_HORIZONTAL -> this.productImages.bes2BatteryPowerTube600Horizontal();
            case BES2_BATTERY_POWER_TUBE_600_VERTICAL -> this.productImages.bes2BatteryPowerTube600Vertical();
            case BES2_BATTERY_UNKNOWN -> this.productImages.transparent();
            case BES2_ANTI_LOCK_BRAKE_SYSTEM_BAS100 -> this.productImages.bes2Abs();
            case BES2_ANTI_LOCK_BRAKE_SYSTEM_UNKNOWN -> this.productImages.transparent();
         };
      }

      return new Image(StringUtils.getIfEmpty(imagePath, () -> this.productImages.unknownIcon()));
   }

   public StringBinding connectionStateToProperty(boolean isConnected) {
      return isConnected ? this.txtProps.connected() : this.txtProps.disconnected();
   }

   public EConnectedState getConnectedStateForBleConnectedState(BleConnectionStateEnum bleConnectionStateEnum) {
      return BleConnectionStateEnum.BLE_CONNECTED.equals(bleConnectionStateEnum) ? EConnectedState.APPLICATION : EConnectedState.DISCONNECTED;
   }

   public Image getBatteryUnknownImage() {
      return new Image(this.productImages.batteryUnknown());
   }

   @Bundle(tag = "image", prefix = "ActuatorTest")
   public interface ActuatorTestImages extends ImageProperties {
      String absWss120();

      String absWss320();

      String bbp35xxButtons120();

      String bbp35xxButtons320();

      String bbp35xxLed120();

      String bbp35xxLed320();

      String bbpButtons120();

      String bbpButtons320();

      String bbpLed120();

      String bbpLed320();

      String brc3100AmbientLight120();

      String brc3100AmbientLight320();

      String brc3100Buttons120();

      String brc3100Buttons320();

      String brc3100Led120();

      String brc3100Led320();

      String brc3300Buttons120();

      String brc3300Buttons320();

      String brcAmbientLight120();

      String brcAmbientLight320();

      String brc3800AmbientLight120();

      String brc3800AmbientLight320();

      String brc3800Buttons120();

      String brc3800Buttons320();

      String brc3800Lcd120();

      String brc3800Lcd320();

      String brcButtons120();

      String brcButtons320();

      String brcLed120();

      String brcLed320();

      String lightConnection120();

      String lightConnection320();

      String speedSensor120();

      String speedSensor320();
   }

   @Bundle(tag = "image", prefix = "ProductImage")
   public interface ProductImages extends ImageProperties {
      String smartSystem();

      String driveUnitActiveLineBDU332X();

      String driveUnitActiveLinePlusBDU334X();

      String driveUnitPerformanceLineSxBDU314X();

      String driveUnitPerformanceLineSprintBDU318X();

      String driveUnitPerformanceLineBDU336X();

      String driveUnitPerformanceLineSportBDU338X();

      String driveUnitPerformanceLineCxBDU374X();

      String driveUnitPerformanceLineCxBDU384X();

      String driveUnitCargoLineBDU374X();

      String driveUnitCargoLineBDU384X();

      String driveUnitPerformanceLineCxRaceBDU376X();

      String driveUnitPerformanceLineSpeedBDU388X();

      String driveUnitSpeedBDU378X();

      String driveUnitNoLabel();

      String batteryCompactTube400BBP324X();

      String batteryPowerMore250BBP362X();

      String batteryPowerTube750BBP377X();

      String batteryPowerTube625BBP376X();

      String batteryPowerTube500BBP375X();

      String batteryPowerTube600BBP386X();

      String batteryPowerTube800BBP388X();

      String batteryPowerPack400FrameBBP354X();

      String batteryPowerPack500FrameBBP355X();

      String batteryPowerPack600FrameBBP356X();

      String batteryPowerPack725FrameBBP357X();

      String batteryPowerPack800FrameBBP358X();

      String batteryPowerPack500RackBBP335X();

      String batteryPowerPack400RackBBP334X();

      String batteryUnknown();

      String remoteControlBRC3600();

      String remoteControlBRC3100();

      String remoteControlBRC3800();

      String boschBleDeviceBRC3300();

      String boschBleDeviceBRC3310();

      String displayKiox300BHU3600();

      String displayKiox500BHU3700();

      String displayPurion400BHU3500();

      String boschBleDeviceBHU3200();

      String eShift();

      String antiLockBrakeSystemBAS32XX();

      String connectModule();

      String capacityTesterBCT3990();

      String bes2BatteryRack400PerformanceLine();

      String bes2BatteryFrame400PerformanceLine();

      String bes2BatteryPowerTube500Horizontal();

      String bes2BatteryPowerTube500Vertical();

      String bes2BatteryPowerTube600Horizontal();

      String bes2BatteryPowerTube600Vertical();

      String bes2DisplayBui21xPurion();

      String bes2DisplayBui250Intuvia();

      String bes2DisplayBui251Intuvia();

      String bes2DisplayBui255Intuvia();

      String bes2DisplayBui27xNyon();

      String bes2DisplayBui330Kiox();

      String bes2DisplayBui350Nyon();

      String bes2DisplayCui100Cobi();

      String bes2MotorPerformanceLineGen2();

      String bes2MotorPerformanceLineGen3();

      String bes2MotorPerformanceLineGen4();

      String bes2MotorPerformanceLineCxGen2();

      String bes2MotorPerformanceLineCxGen4();

      String bes2MotorActiveLineGen2();

      String bes2MotorActiveLineGen3();

      String bes2MotorActiveLinePlusGen3();

      String bes2Abs();

      String unknownIcon();

      String transparent();
   }

   @Bundle(tag = "shared", prefix = "SharedProperties")
   public interface TxtProperties extends TextProperties {
      StringBinding bct();

      StringBinding bct3990();

      StringBinding battery();

      StringBinding batteryInfo();

      StringBinding code();

      StringBinding diagnostic();

      StringBinding display();

      StringBinding deleteAllEntries();

      StringBinding deleteNotPossible();

      StringBinding description();

      StringBinding details();

      StringBinding driveUnit();

      StringBinding remoteControl();

      StringBinding antiLockBrakeSystem();

      StringBinding connectModule();

      StringBinding eShift();

      StringBinding title();

      StringBinding unknown();

      StringBinding unknownName();

      StringBinding unknownErrorDescription();

      StringBinding connected();

      StringBinding disconnected();

      StringBinding deactivatedComponent();

      StringBinding manufacturerInformation();

      StringBinding componentInformation();

      StringBinding yes();

      StringBinding no();

      StringBinding cancel();

      StringBinding available();

      StringBinding nominalCapacity();

      StringBinding nominalValue();

      StringBinding notAvailable();

      StringBinding enabled();

      StringBinding disabled();

      StringBinding ok();

      StringBinding close();

      StringBinding notOk();

      StringBinding max();

      StringBinding kwh();

      StringBinding lockedByManufacturerTooltip();

      StringBinding userNotLoggedInTooltip();

      StringBinding supportModeModified();

      StringBinding ready();

      StringBinding notReady();

      StringBinding invalidInput();

      StringBinding reloadData();

      StringBinding savedData();

      StringBinding noData();

      StringBinding active();

      StringBinding inactive();

      StringBinding save();

      StringBinding updateSet();

      StringBinding components();

      StringBinding cancelProcess();

      StringBinding remaining();

      StringBinding finished();

      StringBinding information();

      StringBinding permissionNotGranted();

      StringBinding disconnectBike();

      StringBinding partNumber();

      StringBinding productCode();

      StringBinding serialNumber();

      StringBinding swVersion();

      StringBinding hwVersion();

      StringBinding blSwVersion();

      StringBinding dateOfManufacture();

      StringBinding occurrencePossibilityLabel();

      StringBinding lastOccurrenceLabel();

      StringBinding noMeasuresAvailable();

      StringBinding noContentPlaceholder();

      StringBinding suggestedSolutionsAndActions();

      StringBinding createNewServiceCase();

      StringBinding editServiceCase();
   }
}
