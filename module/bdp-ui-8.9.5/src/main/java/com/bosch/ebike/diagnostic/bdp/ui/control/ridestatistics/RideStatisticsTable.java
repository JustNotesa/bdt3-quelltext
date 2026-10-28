package com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView.DetailBundle;
import com.google.common.base.Strings;
import java.util.stream.Stream;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class RideStatisticsTable extends StackPane {
   public static final String TXT_DISTANCE = "txtDistance";
   public static final String TXT_ENERGY = "txtEnergy";
   public static final String TXT_ENERGY_WITH_MOTOR = "txtEnergyWithMotor";
   public static final String TXT_ENERGY_WITHOUT_MOTOR = "txtEnergyWithoutMotor";
   public static final String TXT_AVERAGE_RIDER_CADENCE = "txtAverageRiderCadence";

   public RideStatisticsTable(RideStatisticsTableProperty property, BdPropertiesFactory propertiesFactory, LanguageWrapper languageWrapper) {
      RideStatisticsTableTexts textProperties = propertiesFactory.createTextProperties(RideStatisticsTableTexts.class);
      StringBinding hint = Bindings.createStringBinding(
         () -> Strings.isNullOrEmpty(property.startDateProperty().get())
            ? ""
            : " " + String.format(textProperties.headerHintSince().get(), property.startDateProperty().get()),
         languageWrapper.selectedLanguageProperty(),
         property.startDateProperty()
      );
      StringExpression headingText = Bindings.concat(textProperties.header(), hint);
      BdLabel headingLabel = new BdLabel(headingText);
      headingLabel.getStyleClass().add("bd-font-size--module-section-heading");
      headingLabel.setId("txtTitle");
      DetailBundle detailBundle = new DetailBundle();
      BdDetail<String> distanceTotal = new BdDetail<>(
         textProperties.distance(), property.distanceTotalProperty(), property.distanceTotalProperty(), "txtDistance"
      );
      BdDetail<String> energyTotal = new BdDetail<>(textProperties.energy(), property.energyTotalProperty(), property.energyTotalProperty(), "txtEnergy");
      BdDetail<String> energyWithMotor = new BdDetail<>(
         textProperties.energyWithDriveUnit(), property.energyWithMotorProperty(), property.energyWithMotorProperty(), "txtEnergyWithMotor"
      );
      BdDetail<String> energyWithoutMotor = new BdDetail<>(
         textProperties.energyWithoutDriveUnit(), property.energyWithoutMotorProperty(), property.energyWithoutMotorProperty(), "txtEnergyWithoutMotor"
      );
      BdDetail<String> averageRiderCadence = new BdDetail<>(
         textProperties.averageRiderCadence(), property.averageRiderCadenceProperty(), property.averageRiderCadenceProperty(), "txtAverageRiderCadence"
      );
      Stream.of(distanceTotal, energyTotal, energyWithMotor, energyWithoutMotor, averageRiderCadence).forEach(detail -> {
         detail.visibleProperty().bind(detail.valueProperty().isNotNull());
         detail.managedProperty().bind(detail.visibleProperty());
         detailBundle.getDetailList().add((BdDetail<?>)detail);
      });
      BdDetailsView detailsView = new BdDetailsView();
      ObservableList<DetailBundle> bundleList = FXCollections.observableArrayList(detailBundle);
      detailsView.detailBundlesProperty().set(bundleList);
      detailsView.getStyleClass().add("ride-statistic-table");
      detailsView.getStylesheets()
         .addAll(this.getClass().getResource("RideStatisticsTable.css").toExternalForm(), this.getClass().getResource("/css/main.css").toExternalForm());
      VBox moduleSection = new VBox(headingLabel, detailsView);
      moduleSection.getStyleClass().add("bd-spacing--module-section");
      this.getChildren().add(moduleSection);
   }
}
