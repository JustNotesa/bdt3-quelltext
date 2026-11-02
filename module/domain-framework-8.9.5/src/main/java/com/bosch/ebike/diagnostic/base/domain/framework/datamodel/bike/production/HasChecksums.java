package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.production;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;

public interface HasChecksums {
   BikeCategoryEnum getBikeCategory();

   void setBikeCategoryChecksum(Short value);

   Double getRearWheelCircumferenceOem();

   void setRearWheelCircumferenceChecksum(Short value);

   boolean isAbsBuiltIn();

   String getAbsCalibration();

   void setAbsCalibrationChecksum(Short value);

   String getFrontBrakeDiscCalliper();

   void setFrontBrakeDiscCalliperChecksum(Short value);

   Integer getFrontBrakeDiscDiameter();

   void setFrontBrakeDiscDiameterChecksum(Short value);

   Double getFrontWheelCircumference();

   void setFrontWheelCircumferenceChecksum(Short value);

   Integer getBrakeHoseLengthFromCaliper();

   void setBrakeHoseLengthFromCaliperChecksum(Short value);

   Integer getBrakeHoseLengthFromMasterCylinder();

   void setBrakeHoseLengthFromMasterCylinderChecksum(Short value);
}
