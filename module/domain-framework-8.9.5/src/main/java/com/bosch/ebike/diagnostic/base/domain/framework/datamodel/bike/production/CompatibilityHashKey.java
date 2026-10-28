package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.production;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;

public record CompatibilityHashKey(BikeCategoryEnum bikeCategory, String productApplicationId, String gearshiftTypeId, String regioSpeedId) {
}
