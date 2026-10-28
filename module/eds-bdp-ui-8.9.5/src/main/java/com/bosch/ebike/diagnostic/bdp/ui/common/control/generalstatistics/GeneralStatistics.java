package com.bosch.ebike.diagnostic.bdp.ui.common.control.generalstatistics;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsViewProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import java.util.List;
import javafx.beans.binding.StringBinding;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class GeneralStatistics extends StackPane {
   private final GeneralStatisticsProperty property;
   private final GeneralStatisticsTexts textProperties;
   private final SharedProperties.TxtProperties sharedTexts;
   private final KilometerMilesUnitSystemWrapper unitSystem;
   public static final String TXT_TOTAL_DISTANCE_DETAIL_VALUE = "txtTotalDistance";
   public static final String TXT_POWER_ON_TIME_DETAIL_VALUE = "txtPowerOnTime";
   public static final String TXT_POWER_ON_TIME_WITHOUT_DRIVEUNIT_DETAIL_VALUE = "txtPowerOnTimeWithDriveUnit";
   public static final String TXT_MANIPULATION_DETECTION_COUNTER_VALUE = "txtManipulationDetectionCounter";

   public GeneralStatistics(GeneralStatisticsProperty property, BdPropertiesFactory propertiesFactory, KilometerMilesUnitSystemWrapper unitSystem) {
      this.property = property;
      this.textProperties = propertiesFactory.createTextProperties(GeneralStatisticsTexts.class);
      this.sharedTexts = propertiesFactory.createTextProperties(SharedProperties.TxtProperties.class);
      this.unitSystem = unitSystem;
      BdLabel headingLabel = new BdLabel(this.textProperties.header());
      headingLabel.getStyleClass().add("bd-font-size--module-section-heading");
      headingLabel.setId("txtTitle");
      BdDetailsViewProperty detailsViewProperty = new BdDetailsViewProperty(List.of(this.createDetailBundle()));
      BdDetailsView detailsView = new BdDetailsView();
      BdControlPropertyBinder.bind(detailsView, detailsViewProperty);
      detailsView.getStyleClass().add("general-statistic-table");
      detailsView.getStylesheets()
         .addAll(this.getClass().getResource("GeneralStatistics.css").toExternalForm(), this.getClass().getResource("/css/main.css").toExternalForm());
      VBox moduleSection = new VBox(headingLabel, detailsView);
      moduleSection.getStyleClass().add("bd-spacing--module-section");
      this.setPrefWidth(900.0);
      this.getChildren().add(moduleSection);
   }

   private BdDetailsView.DetailBundle createDetailBundle() {
      StringBinding odometerBinding = this.unitSystem
         .getFormattedLongBinding(this.property.totalDistanceProperty(), 1000.0, this.sharedTexts.notAvailable().get());
      BdDetail<Long> totalDistanceDetail = new BdDetail<>(
         this.textProperties.totalDistance(), this.property.totalDistanceProperty(), odometerBinding, "txtTotalDistance"
      );
      BdDetail<String> powerOnTimeDetail = new BdDetail<>(
         this.textProperties.powerOnTime(), this.property.powerOnTimeProperty(), this.property.powerOnTimeProperty(), "txtPowerOnTime"
      );
      BdDetail<String> powerOnTimeWithDriveUnitDetail = new BdDetail<>(
         this.textProperties.powerOnTimeWithDriveUnit(),
         this.property.powerOnTimeWithDriveUnitProperty(),
         this.property.powerOnTimeWithDriveUnitProperty(),
         "txtPowerOnTimeWithDriveUnit"
      );
      BdDetail<String> manipulationDetectionCounterDetail = new BdDetail<>(
         this.textProperties.manipulationDetectionCounter(),
         this.property.manipulationDetectionCounterProperty(),
         this.property.manipulationDetectionCounterProperty(),
         "txtManipulationDetectionCounter"
      );
      manipulationDetectionCounterDetail.visibleProperty().bind(this.property.manipulationDetectionCounterVisibleProperty());
      manipulationDetectionCounterDetail.managedProperty().bind(this.property.manipulationDetectionCounterVisibleProperty());
      BdDetailsView.DetailBundle detailBundle = new BdDetailsView.DetailBundle();
      detailBundle.getDetailList().addAll(totalDistanceDetail, powerOnTimeDetail, powerOnTimeWithDriveUnitDetail, manipulationDetectionCounterDetail);
      return detailBundle;
   }
}
