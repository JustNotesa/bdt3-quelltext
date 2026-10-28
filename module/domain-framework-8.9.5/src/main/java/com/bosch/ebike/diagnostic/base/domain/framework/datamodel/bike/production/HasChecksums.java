package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.production;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;

public interface HasChecksums {
   BikeCategoryEnum getBikeCategory();

   void setBikeCategoryChecksum(Short var1);

   Double getRearWheelCircumferenceOem();

   void setRearWheelCircumferenceChecksum(Short var1);

   boolean isAbsBuiltIn();

   String getAbsCalibration();

   void setAbsCalibrationChecksum(Short var1);

   String getFrontBrakeDiscCalliper();

   void setFrontBrakeDiscCalliperChecksum(Short var1);

   Integer getFrontBrakeDiscDiameter();

   void setFrontBrakeDiscDiameterChecksum(Short var1);

   Double getFrontWheelCircumference();

   void setFrontWheelCircumferenceChecksum(Short var1);

   Integer getBrakeHoseLengthFromCaliper();

   void setBrakeHoseLengthFromCaliperChecksum(Short var1);

   Integer getBrakeHoseLengthFromMasterCylinder();

   void setBrakeHoseLengthFromMasterCylinderChecksum(Short var1);
}
