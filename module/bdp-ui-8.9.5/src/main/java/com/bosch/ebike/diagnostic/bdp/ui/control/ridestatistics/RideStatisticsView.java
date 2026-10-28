package com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartLegendTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartWithLegend;
import javafx.geometry.Insets;
import javafx.scene.layout.VBox;

public class RideStatisticsView extends VBox {
   public RideStatisticsView(
      RideStatisticsTableProperty rideStatisticsTableProperty,
      SupportModeChartProperty supportModeChartProperty,
      BdPropertiesFactory propertiesFactory,
      LanguageWrapper languageWrapper
   ) {
      RideStatisticsTable rideStatisticsTable = new RideStatisticsTable(rideStatisticsTableProperty, propertiesFactory, languageWrapper);
      rideStatisticsTable.setPadding(new Insets(0.0, 0.0, 15.0, 0.0));
      SupportModeChartWithLegend supportModeChart = new SupportModeChartWithLegend(
         supportModeChartProperty, propertiesFactory.createTextProperties(SupportModeChartLegendTexts.class)
      );
      this.getChildren().addAll(rideStatisticsTable, supportModeChart);
   }
}
