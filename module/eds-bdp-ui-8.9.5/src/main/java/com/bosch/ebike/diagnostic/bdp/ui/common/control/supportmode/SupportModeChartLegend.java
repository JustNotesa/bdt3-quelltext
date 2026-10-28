package com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import javafx.beans.binding.StringBinding;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class SupportModeChartLegend extends VBox {
   private static final double BULLET_SIDE_SIZE = 7.0;

   public SupportModeChartLegend(SupportModeChartLegendTexts supportModeChartLegendTexts) {
      Node energyItem = this.createLegendItem("energy-bullet", supportModeChartLegendTexts.energyItemDescription());
      Node distanceItem = this.createLegendItem("distance-bullet", supportModeChartLegendTexts.distanceItemDescription());
      this.setSpacing(10.0);
      this.getStylesheets().add(this.getClass().getResource("SupportModeChartLegend.css").toExternalForm());
      this.getChildren().addAll(energyItem, distanceItem);
   }

   private Node createLegendItem(String cssStyleClass, StringBinding textProperty) {
      Pane bullet = new Pane();
      bullet.setMinSize(7.0, 7.0);
      bullet.setPrefSize(7.0, 7.0);
      bullet.setMaxSize(7.0, 7.0);
      bullet.getStyleClass().add(cssStyleClass);
      BdText text = new BdText();
      text.textProperty().bind(textProperty);
      HBox container = new HBox(10.0, bullet, text);
      container.setAlignment(Pos.CENTER_LEFT);
      return container;
   }
}
