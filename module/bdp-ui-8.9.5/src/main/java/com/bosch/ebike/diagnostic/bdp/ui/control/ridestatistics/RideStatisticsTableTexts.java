package com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "RideStatisticsTable")
public interface RideStatisticsTableTexts extends TextProperties {
   StringBinding header();

   StringBinding headerHintSince();

   StringBinding distance();

   StringBinding energy();

   StringBinding energyWithoutDriveUnit();

   StringBinding energyWithDriveUnit();

   StringBinding averageRiderCadence();
}
