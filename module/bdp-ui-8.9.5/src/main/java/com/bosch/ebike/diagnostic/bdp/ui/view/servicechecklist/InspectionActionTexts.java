package com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "InspectionAction")
public interface InspectionActionTexts extends TextProperties {
   StringBinding headUnitCheckTurnOnOffBike();

   StringBinding headUnitCheckButtons();

   StringBinding headUnitCheckMounting();

   StringBinding headUnitCheckContacts();

   StringBinding headUnitCheckCables();

   StringBinding headUnitCheckDesignCover();

   StringBinding remoteControlCheckMounting();

   StringBinding remoteControlCheckCables();

   StringBinding remoteControlCheckButtons();

   StringBinding remoteControlDesignCoverCheck();

   StringBinding remoteControlTurnOnAndOff();

   StringBinding batteryCheckTurnOnOffBike();

   StringBinding batteryCheckHousing();

   StringBinding batteryCheckMountingAndLock();

   StringBinding batteryCheckCoverCap();

   StringBinding batteryCheckCablesAndContacts();

   StringBinding driveUnitCheckDesignCover();

   StringBinding driveUnitCheckMounting();

   StringBinding driveUnitCheckCrankGuides();

   StringBinding driveUnitCheckCablesAndContacts();

   StringBinding driveUnitCheckChainringIntakeAndLockring();

   StringBinding driveUnitCheckChainringDemaged();

   StringBinding driveUnitCheckBearingAndUpgrade();

   StringBinding driveUnitCheckSpeedSensorAndMagnetPosition();

   StringBinding absCheckIndicatorLampWorking();

   StringBinding absCheckControlUnitMounting();

   StringBinding absCheckControlUnitDamaged();

   StringBinding absCheckSpeedSensors();

   StringBinding absCheckCables();

   StringBinding absCheckBrakeSystemWaterproofErosionNoise();

   StringBinding bcmCheckHousing();

   StringBinding bcmCheckMounting();

   StringBinding bcmCheckCables();

   StringBinding bcmCheckConnections();

   StringBinding miscPerformTestDrive();

   StringBinding miscCheckWalkAssistAndLight();

   StringBinding miscLightCheck();

   StringBinding miscServiceInterval();

   StringBinding miscSoftwareUpdate();
}
