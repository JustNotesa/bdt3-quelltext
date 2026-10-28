package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.style.BdFontWeight;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class SystemOverviewTile extends HBox {
   public static final String SYSTEM_OVERVIEW_TILE_ID = "systemOverviewTile";
   public static final String SYSTEM_OVERVIEW_TILE_ODOMETER_ID = "systemTileOdometer";
   public static final String SYSTEM_OVERVIEW_TILE_STYLECLASS = "system-overview-tile";
   public static final String SYSTEM_OVERVIEW_TILE_TITLE_STYLECLASS = "title";
   public static final String SYSTEM_OVERVIEW_TILE_SUBTITLE_STYLECLASS = "subtitle";
   public static final String SYSTEM_OVERVIEW_TILE_ICON_STYLECLASS = "update-icon";
   private final BdLabel txtTitle = new BdLabel();
   private final BdLabel txtSubtitle = new BdLabel();
   private final BdIconView icoUpdate = new BdIconView(BdIcon.COMPONENT_UPDATE_WARNING_COLOR, "update-icon");
   private final VBox lstTitlesBox = new VBox(this.txtTitle, this.txtSubtitle);

   public SystemOverviewTile() {
      this.setId("systemOverviewTile");
      this.txtTitle.getStyleClass().addAll("title", BdFontWeight.LIGHT.getStyleClass());
      this.txtSubtitle.getStyleClass().addAll("subtitle", BdFontWeight.LIGHT.getStyleClass());
      this.txtSubtitle.setId("systemTileOdometer");
      this.getStyleClass().add("system-overview-tile");
      this.getStylesheets().add(this.getClass().getResource("systemOverviewTile.css").toExternalForm());
      this.icoUpdate.setVisible(false);
      Pane stretchPane = new Pane();
      HBox.setHgrow(stretchPane, Priority.ALWAYS);
      this.getChildren().addAll(this.lstTitlesBox, stretchPane, this.icoUpdate);
   }

   public StringProperty titleTextProperty() {
      return this.txtTitle.textProperty();
   }

   public StringProperty subtitleTextProperty() {
      return this.txtSubtitle.textProperty();
   }

   public BooleanProperty isUpdateIconVisibleProperty() {
      return this.icoUpdate.visibleProperty();
   }
}
