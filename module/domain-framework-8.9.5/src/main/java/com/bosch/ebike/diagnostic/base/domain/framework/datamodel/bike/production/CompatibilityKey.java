package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.production;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;

public interface CompatibilityKey {
   BikeCategoryEnum getBikeCategory();

   String getProductApplicationId();

   String getGearshiftTypeId();

   String getRegioSpeedId();
}
