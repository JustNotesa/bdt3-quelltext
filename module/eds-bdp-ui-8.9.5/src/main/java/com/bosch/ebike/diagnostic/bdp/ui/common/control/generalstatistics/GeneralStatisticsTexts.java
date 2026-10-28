package com.bosch.ebike.diagnostic.bdp.ui.common.control.generalstatistics;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "GeneralStatistics")
public interface GeneralStatisticsTexts extends TextProperties {
   StringBinding header();

   StringBinding manipulationDetectionCounter();

   StringBinding totalDistance();

   StringBinding powerOnTime();

   StringBinding powerOnTimeWithDriveUnit();
}
