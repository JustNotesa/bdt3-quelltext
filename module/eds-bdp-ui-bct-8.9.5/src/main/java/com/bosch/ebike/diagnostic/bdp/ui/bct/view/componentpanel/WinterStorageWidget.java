package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import java.text.MessageFormat;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeType;
import javafx.scene.text.TextAlignment;

public class WinterStorageWidget extends Pane {
   public static final double DEFAULT_WIDTH = 400.0;
   private static final double BATTERY_BOX_LEFT_AND_RIGHT_INSET = 10.0;
   private static final double BATTERY_BOX_TOP_INSET = 5.0;
   public static final Paint COLOR_BATTERY = BdColor.GRAY_80.get();
   public static final Paint COLOR_BATTERY_SWEETSPOT = BdColor.BLUE_90.get();
   public static final Paint COLOR_CHARGE_WARNING = BdColor.WARNING.get();
   public static final Paint COLOR_CHARGE_GOOD = BdColor.OK.get();
   public static final double STROKE_WIDTH_BATTERY = 8.0;
   public static final double BATTERY_BODY_TO_CONTROL_WIDTH_RATION = 0.96;
   public static final int BATTERY_TIP_TO_BATTERY_BODY_RATIO = 16;
   public static final String STYLECLASS_WINTER_STORAGE_WIDGET = "widget-winter-storage";
   public static final String STYLECLASS_SWEETSPOT_LABEL = "sweetspot-label";
   public static final String STYLECLASS_CURRENT_CHARGE_LABEL = "current-charge-label";
   public static final String BD_FONT_WEIGHT_BOLD = "bd-font-weight--bold";
   public static final String WINTERSTORAGE_CURRENT_CHARGE = "txtCurrentCharge";
   private final Rectangle batteryBody = new Rectangle();
   private final Rectangle batteryBodySweetSpot = new Rectangle();
   private final Rectangle batteryBodyCurrentCharge = new Rectangle();
   private final Rectangle batteryTip = new Rectangle();
   private final Line progressIndicator = new Line();
   private final Pane lstBatteryInnerBox = new Pane();
   private final StackPane lstBatteryGraphicBox = new StackPane();
   private final VBox lstProgressIndicatorBox = new VBox();
   private final HBox lstSweetspotHeader = new HBox();
   private final BdLabel txtSweetspot = new BdLabel();
   private final BdLabel txtCurrentCharge = new BdLabel();
   private final IntegerProperty currentCapacity = new SimpleIntegerProperty(0);
   private final IntegerProperty sweetspotLowerBoundary = new SimpleIntegerProperty(30);
   private final IntegerProperty sweetspotUpperBoundary = new SimpleIntegerProperty(60);

   public WinterStorageWidget() {
      this.createBatteryGraphicBox();
      this.createBatteryInnerBox();
      this.createSweetspotHeader();
      this.createProgressIndicator();
      this.getChildren().addAll(this.lstBatteryGraphicBox, this.lstSweetspotHeader, this.lstProgressIndicatorBox);
      this.setMaxSize(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY);
      this.getStyleClass().add("widget-winter-storage");
      this.setPrefWidth(400.0);
      this.setMinWidth(400.0);
   }

   private void createBatteryGraphicBox() {
      List.of(this.batteryBody, this.batteryTip).forEach(rec -> {
         rec.setFill(Color.TRANSPARENT);
         rec.setStroke(COLOR_BATTERY);
         rec.setStrokeWidth(8.0);
         rec.setStrokeType(StrokeType.INSIDE);
      });
      StackPane.setAlignment(this.batteryBody, Pos.CENTER_LEFT);
      StackPane.setAlignment(this.batteryTip, Pos.CENTER_RIGHT);
      this.batteryBody.widthProperty().bind(this.prefWidthProperty().multiply(0.96).subtract(20.0));
      this.batteryBody.heightProperty().bind(this.batteryBody.widthProperty().divide(5));
      this.batteryTip.widthProperty().bind(this.batteryBody.widthProperty().divide(16));
      this.batteryTip.heightProperty().bind(this.batteryBody.heightProperty().divide(2));
      this.lstBatteryInnerBox.prefWidthProperty().bind(this.batteryBody.widthProperty().subtract(this.batteryBody.strokeWidthProperty().multiply(4)));
      this.lstBatteryInnerBox.prefHeightProperty().bind(this.batteryBody.heightProperty().subtract(this.batteryBody.strokeWidthProperty().multiply(4)));
      this.lstBatteryInnerBox.setMaxSize(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY);
      StackPane batteryBodyWrapper = new StackPane(this.lstBatteryInnerBox, this.batteryBody);
      batteryBodyWrapper.setMaxSize(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY);
      StackPane.setAlignment(batteryBodyWrapper, Pos.CENTER_LEFT);
      batteryBodyWrapper.prefWidthProperty().bind(this.batteryBody.widthProperty());
      Pane stackPaneStretchDummy = new Pane();
      stackPaneStretchDummy.prefWidthProperty()
         .bind(this.batteryBody.widthProperty().add(this.batteryTip.widthProperty()).subtract(this.batteryTip.strokeWidthProperty()));
      this.lstBatteryGraphicBox.getChildren().addAll(stackPaneStretchDummy, batteryBodyWrapper, this.batteryTip);
      this.lstBatteryGraphicBox.setMaxSize(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY);
      this.lstBatteryGraphicBox.setPadding(new Insets(5.0, 10.0, 0.0, 10.0));
      this.lstBatteryGraphicBox.layoutYProperty().bind(this.lstSweetspotHeader.heightProperty());
   }

   private void createBatteryInnerBox() {
      this.batteryBodySweetSpot.layoutXProperty().bind(this.lstBatteryInnerBox.widthProperty().multiply(this.sweetspotLowerBoundary).divide(100));
      this.batteryBodySweetSpot
         .widthProperty()
         .bind(this.lstBatteryInnerBox.widthProperty().multiply(this.sweetspotUpperBoundary.subtract(this.sweetspotLowerBoundary)).divide(100.0));
      this.batteryBodySweetSpot.heightProperty().bind(this.lstBatteryInnerBox.heightProperty());
      this.batteryBodySweetSpot.setFill(COLOR_BATTERY_SWEETSPOT);
      this.batteryBodyCurrentCharge
         .fillProperty()
         .bind(
            Bindings.createObjectBinding(
               () -> this.currentCapacity
                     .lessThan(this.sweetspotLowerBoundary)
                     .or(this.currentCapacity.greaterThanOrEqualTo(this.sweetspotUpperBoundary))
                     .get()
                  ? COLOR_CHARGE_WARNING
                  : COLOR_CHARGE_GOOD,
               this.currentCapacity
            )
         );
      this.batteryBodyCurrentCharge.heightProperty().bind(this.lstBatteryInnerBox.heightProperty());
      this.batteryBodyCurrentCharge.widthProperty().bind(this.lstBatteryInnerBox.widthProperty().multiply(this.currentCapacity).divide(100));
      this.lstBatteryInnerBox.getChildren().addAll(this.batteryBodySweetSpot, this.batteryBodyCurrentCharge);
   }

   private void createProgressIndicator() {
      this.progressIndicator.setStroke(BdColor.BLACK.get());
      this.progressIndicator.setStrokeWidth(2.0);
      this.progressIndicator.setStrokeLineCap(StrokeLineCap.BUTT);
      this.lstProgressIndicatorBox
         .layoutXProperty()
         .bind(
            this.lstBatteryGraphicBox
               .layoutXProperty()
               .add(this.lstBatteryInnerBox.layoutXProperty())
               .add(this.batteryBodyCurrentCharge.widthProperty())
               .add(10.0)
               .subtract(this.lstProgressIndicatorBox.widthProperty().divide(2))
         );
      this.lstProgressIndicatorBox.layoutYProperty().bind(this.lstBatteryGraphicBox.layoutYProperty().add(this.lstBatteryInnerBox.layoutYProperty()).add(5.0));
      this.progressIndicator.setStartX(0.0);
      this.progressIndicator.setEndX(0.0);
      this.progressIndicator.setStartY(0.0);
      this.progressIndicator.endYProperty().bind(this.batteryBodyCurrentCharge.heightProperty().multiply(1.5));
      this.txtCurrentCharge.textProperty().bind(this.currentCapacity.asString("%d%%"));
      this.txtCurrentCharge.getStyleClass().add("current-charge-label");
      this.txtCurrentCharge.getStyleClass().add("bd-font-weight--bold");
      this.txtCurrentCharge.idProperty().set("txtCurrentCharge");
      this.lstProgressIndicatorBox.setAlignment(Pos.TOP_CENTER);
      this.lstProgressIndicatorBox.getChildren().addAll(this.progressIndicator, this.txtCurrentCharge);
   }

   private void createSweetspotHeader() {
      Rectangle leftSeparator = new Rectangle();
      Rectangle rightSeparator = new Rectangle();
      List.of(leftSeparator, rightSeparator).forEach(sep -> {
         sep.setWidth(1.0);
         sep.setFill(Color.BLACK);
         sep.heightProperty().bind(this.txtSweetspot.computedPrefHeightProperty());
      });
      this.txtSweetspot
         .textProperty()
         .bind(
            Bindings.createStringBinding(
               () -> MessageFormat.format("{0}-{1}%", this.sweetspotLowerBoundary.get(), this.sweetspotUpperBoundary.get()),
               this.sweetspotLowerBoundary,
               this.sweetspotUpperBoundary
            )
         );
      this.txtSweetspot.getStyleClass().add("sweetspot-label");
      this.txtSweetspot.setTextAlignment(TextAlignment.CENTER);
      this.lstSweetspotHeader.prefWidthProperty().bind(this.batteryBodySweetSpot.widthProperty());
      this.lstSweetspotHeader.getChildren().addAll(leftSeparator, this.txtSweetspot, rightSeparator);
      this.txtSweetspot.maxWidthProperty().bind(this.batteryBodySweetSpot.widthProperty());
      HBox.setHgrow(this.txtSweetspot, Priority.SOMETIMES);
      this.lstSweetspotHeader.layoutXProperty().bind(this.lstBatteryInnerBox.layoutXProperty().add(this.batteryBodySweetSpot.layoutXProperty()).add(10.0));
   }

   public int getCurrentCapacity() {
      return this.currentCapacity.get();
   }

   public IntegerProperty currentCapacityProperty() {
      return this.currentCapacity;
   }

   public void setCurrentCapacity(int currentCapacity) {
      this.currentCapacity.set(currentCapacity);
   }

   public int getSweetspotLowerBoundary() {
      return this.sweetspotLowerBoundary.get();
   }

   public IntegerProperty sweetspotLowerBoundaryProperty() {
      return this.sweetspotLowerBoundary;
   }

   public void setSweetspotLowerBoundary(int sweetspotLowerBoundary) {
      this.sweetspotLowerBoundary.set(sweetspotLowerBoundary);
   }

   public int getSweetspotUpperBoundary() {
      return this.sweetspotUpperBoundary.get();
   }

   public IntegerProperty sweetspotUpperBoundaryProperty() {
      return this.sweetspotUpperBoundary;
   }

   public void setSweetspotUpperBoundary(int sweetspotUpperBoundary) {
      this.sweetspotUpperBoundary.set(sweetspotUpperBoundary);
   }
}
