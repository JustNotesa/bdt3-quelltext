package com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryType;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceAction;
import com.google.inject.Inject;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javafx.beans.binding.StringBinding;

public class InspectionActions {
   private final EnumMap<ServiceAction, StringBinding> serviceActionToTextMap;
   private final InspectionActionTexts translation;
   private final List<ServiceAction> serviceActionsBlackList;

   @Inject
   public InspectionActions(BdPropertiesFactory propertiesFactory) {
      this.translation = propertiesFactory.create(InspectionActionTexts.class);
      this.serviceActionToTextMap = new EnumMap<>(ServiceAction.class);
      this.serviceActionsBlackList = this.createBlackList();
      this.initServiceActionToTextMap();
   }

   private void initServiceActionToTextMap() {
      this.serviceActionToTextMap.put(ServiceAction.HEAD_UNIT_CHECK_BUTTONS, this.translation.headUnitCheckButtons());
      this.serviceActionToTextMap.put(ServiceAction.HEAD_UNIT_CHECK_CABLES, this.translation.headUnitCheckCables());
      this.serviceActionToTextMap.put(ServiceAction.HEAD_UNIT_CHECK_CONTACTS, this.translation.headUnitCheckContacts());
      this.serviceActionToTextMap.put(ServiceAction.HEAD_UNIT_CHECK_DESIGN_COVER, this.translation.headUnitCheckDesignCover());
      this.serviceActionToTextMap.put(ServiceAction.HEAD_UNIT_CHECK_MOUNTING, this.translation.headUnitCheckMounting());
      this.serviceActionToTextMap.put(ServiceAction.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE, this.translation.headUnitCheckTurnOnOffBike());
      this.serviceActionToTextMap.put(ServiceAction.REMOTE_CONTROL_CHECK_BUTTONS, this.translation.remoteControlCheckButtons());
      this.serviceActionToTextMap.put(ServiceAction.REMOTE_CONTROL_CHECK_CABLES, this.translation.remoteControlCheckCables());
      this.serviceActionToTextMap.put(ServiceAction.REMOTE_CONTROL_CHECK_MOUNTING, this.translation.remoteControlCheckMounting());
      this.serviceActionToTextMap.put(ServiceAction.REMOTE_CONTROL_CHECK_DESIGN_COVER, this.translation.remoteControlDesignCoverCheck());
      this.serviceActionToTextMap.put(ServiceAction.REMOTE_CONTROL_TURN_ON_OFF, this.translation.remoteControlTurnOnAndOff());
      this.serviceActionToTextMap.put(ServiceAction.BATTERY_CHECK_CABLES_AND_CONTACTS, this.translation.batteryCheckCablesAndContacts());
      this.serviceActionToTextMap.put(ServiceAction.BATTERY_CHECK_COVER_CAP, this.translation.batteryCheckCoverCap());
      this.serviceActionToTextMap.put(ServiceAction.BATTERY_CHECK_HOUSING, this.translation.batteryCheckHousing());
      this.serviceActionToTextMap.put(ServiceAction.BATTERY_CHECK_MOUNTING_AND_LOCK, this.translation.batteryCheckMountingAndLock());
      this.serviceActionToTextMap.put(ServiceAction.BATTERY_CHECK_TURN_ON_OFF_BIKE, this.translation.batteryCheckTurnOnOffBike());
      this.serviceActionToTextMap.put(ServiceAction.DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE, this.translation.driveUnitCheckBearingAndUpgrade());
      this.serviceActionToTextMap.put(ServiceAction.DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS, this.translation.driveUnitCheckCablesAndContacts());
      this.serviceActionToTextMap.put(ServiceAction.DRIVE_UNIT_CHECK_CHAINRING_DAMAGED, this.translation.driveUnitCheckChainringDemaged());
      this.serviceActionToTextMap
         .put(ServiceAction.DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING, this.translation.driveUnitCheckChainringIntakeAndLockring());
      this.serviceActionToTextMap.put(ServiceAction.DRIVE_UNIT_CHECK_CRANK_GUIDES, this.translation.driveUnitCheckCrankGuides());
      this.serviceActionToTextMap.put(ServiceAction.DRIVE_UNIT_CHECK_DESIGN_COVER, this.translation.driveUnitCheckDesignCover());
      this.serviceActionToTextMap.put(ServiceAction.DRIVE_UNIT_CHECK_MOUNTING, this.translation.driveUnitCheckMounting());
      this.serviceActionToTextMap
         .put(ServiceAction.DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION, this.translation.driveUnitCheckSpeedSensorAndMagnetPosition());
      this.serviceActionToTextMap
         .put(ServiceAction.ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE, this.translation.absCheckBrakeSystemWaterproofErosionNoise());
      this.serviceActionToTextMap.put(ServiceAction.ABS_CHECK_CABLES, this.translation.absCheckCables());
      this.serviceActionToTextMap.put(ServiceAction.ABS_CHECK_CONTROL_UNIT_DAMAGED, this.translation.absCheckControlUnitDamaged());
      this.serviceActionToTextMap.put(ServiceAction.ABS_CHECK_CONTROL_UNIT_MOUNTING, this.translation.absCheckControlUnitMounting());
      this.serviceActionToTextMap.put(ServiceAction.ABS_CHECK_INDICATOR_LAMP_WORKING, this.translation.absCheckIndicatorLampWorking());
      this.serviceActionToTextMap.put(ServiceAction.ABS_CHECK_SPEED_SENSORS, this.translation.absCheckSpeedSensors());
      this.serviceActionToTextMap.put(ServiceAction.BCM_CHECK_HOUSING, this.translation.bcmCheckHousing());
      this.serviceActionToTextMap.put(ServiceAction.BCM_CHECK_MOUNTING, this.translation.bcmCheckMounting());
      this.serviceActionToTextMap.put(ServiceAction.BCM_CHECK_CABLES, this.translation.bcmCheckCables());
      this.serviceActionToTextMap.put(ServiceAction.BCM_CHECK_CONNECTIONS, this.translation.bcmCheckConnections());
      this.serviceActionToTextMap.put(ServiceAction.BHU3200_CHECK_HOUSING, this.translation.headUnitCheckDesignCover());
      this.serviceActionToTextMap.put(ServiceAction.BHU3200_CHECK_CONTACTS, this.translation.headUnitCheckContacts());
      this.serviceActionToTextMap.put(ServiceAction.BHU3200_CHECK_MOUNTING, this.translation.headUnitCheckMounting());
      this.serviceActionToTextMap.put(ServiceAction.BRC3300_CHECK_BUTTONS, this.translation.remoteControlCheckButtons());
      this.serviceActionToTextMap.put(ServiceAction.BRC3300_CHECK_MOUNTING, this.translation.remoteControlCheckMounting());
      this.serviceActionToTextMap.put(ServiceAction.BRC3300_CHECK_CABLES, this.translation.remoteControlCheckCables());
      this.serviceActionToTextMap.put(ServiceAction.MISC_CHECK_WALK_ASSIST_AND_LIGHT, this.translation.miscCheckWalkAssistAndLight());
      this.serviceActionToTextMap.put(ServiceAction.MISC_PERFORM_TEST_DRIVE, this.translation.miscPerformTestDrive());
      this.serviceActionToTextMap.put(ServiceAction.MISC_CHECK_LIGHT, this.translation.miscLightCheck());
      this.serviceActionToTextMap.put(ServiceAction.MISC_UPDATE_SERVICE_INTERVAL, this.translation.miscServiceInterval());
      this.serviceActionToTextMap.put(ServiceAction.MISC_UPDATE_SOFTWARE, this.translation.miscSoftwareUpdate());
   }

   private List<ServiceAction> createBlackList() {
      return List.of(ServiceAction.HEAD_UNIT_CHECK_BUTTONS, ServiceAction.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE);
   }

   private Map<ServiceAction, InspectionAction> getChecklistForCategory(InspectionCategoryType inspectionCategoryType) {
      EnumMap<ServiceAction, InspectionAction> subList = new EnumMap<>(ServiceAction.class);
      this.serviceActionToTextMap.forEach((serviceAction, stringBinding) -> {
         if (serviceAction.getInspectionCategoryType() == inspectionCategoryType && !this.serviceActionsBlackList.contains(serviceAction)) {
            InspectionAction inspectionAction = new InspectionAction(stringBinding);
            subList.put(serviceAction, inspectionAction);
         }
      });
      return subList;
   }

   public Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> getChecklistForCategories(List<InspectionCategoryModel> inspectionCategories) {
      Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> list = new LinkedHashMap<>();

      for (InspectionCategoryModel category : inspectionCategories) {
         list.put(category, this.getChecklistForCategory(category.getType()));
      }

      return list;
   }

   public InspectionAction getInspectionAction(ServiceAction serviceAction) {
      StringBinding binding = this.serviceActionToTextMap.get(serviceAction);
      return new InspectionAction(binding);
   }
}
