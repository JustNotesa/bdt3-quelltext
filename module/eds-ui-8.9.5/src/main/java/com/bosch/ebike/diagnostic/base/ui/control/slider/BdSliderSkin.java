package com.bosch.ebike.diagnostic.base.ui.control.slider;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Optional;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.collections.ListChangeListener;
import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.Slider;
import javafx.scene.control.skin.SliderSkin;
import javafx.scene.layout.StackPane;
import org.apache.commons.lang3.StringUtils;

public class BdSliderSkin extends SliderSkin {
   private static final int VERTICAL_DISTANCE_LABELS = 10;
   private StackPane thumb;
   private StackPane track;
   private StackPane leftTrack;
   private BdText txtValue;
   private BdText txtMinValue;
   private BdText txtMaxValue;
   private BdSlider bdSlider;
   private final StringBinding value;
   private final StringBinding minValue;
   private final StringBinding maxValue;
   private double leftTextOffset = 0.0;
   private double rightTextOffset = 0.0;

   protected BdSliderSkin(Slider control, BdSlider bdSlider) {
      super(control);
      this.bdSlider = bdSlider;
      this.value = Bindings.createStringBinding(
         () -> this.concatTextValueAndUnit(bdSlider.valueProperty()), bdSlider.valueProperty(), bdSlider.unitProperty(), bdSlider.decimalProperty()
      );
      this.minValue = Bindings.createStringBinding(
         () -> this.concatTextValueAndUnit(bdSlider.minValueProperty()), bdSlider.minValueProperty(), bdSlider.unitProperty(), bdSlider.decimalProperty()
      );
      this.maxValue = Bindings.createStringBinding(
         () -> this.concatTextValueAndUnit(bdSlider.maxValueProperty()), bdSlider.maxValueProperty(), bdSlider.unitProperty(), bdSlider.decimalProperty()
      );
      this.initialize(this.value, this.minValue, this.maxValue);
   }

   private void initialize(StringBinding value, StringBinding minValue, StringBinding maxValue) {
      this.leftTrack = new StackPane();
      this.txtValue = this.createLabel("txtSliderValue", value, this.bdSlider.valueLabelVisibleProperty());
      this.txtMinValue = this.createLabel("txtSliderMinValue", minValue, this.bdSlider.minValueLabelVisibleProperty());
      this.txtMaxValue = this.createLabel("txtSliderMaxValue", maxValue, this.bdSlider.maxValueLabelVisibleProperty());
      this.leftTrack.getStyleClass().setAll("left-track");
      Optional<Node> optionalTrack = this.getChildByCssClass("track");
      if (optionalTrack.isPresent()) {
         this.track = (StackPane)optionalTrack.get();
      }

      Optional<Node> optionalThumb = this.getChildByCssClass("thumb");
      if (optionalThumb.isPresent()) {
         this.thumb = (StackPane)optionalThumb.get();
      }

      this.leftTrack.setMouseTransparent(true);
      ListChangeListener<? super Node> childChangeListener = c -> {
         if (this.getChildByCssClass("left-track").isEmpty()) {
            this.getChildren().add(this.getChildren().indexOf(this.track) + 1, this.leftTrack);
         }

         if (!this.getChildren().contains(this.txtValue)) {
            this.getChildren().add(this.txtValue);
         }

         if (!this.getChildren().contains(this.txtMinValue)) {
            this.getChildren().add(this.txtMinValue);
         }

         if (!this.getChildren().contains(this.txtMaxValue)) {
            this.getChildren().add(this.txtMaxValue);
         }
      };
      this.getChildren().addListener(childChangeListener);
      childChangeListener.onChanged(null);
   }

   private Optional<Node> getChildByCssClass(String cssClassName) {
      return this.getChildren().stream().filter(node -> node.getStyleClass().contains(cssClassName)).findFirst();
   }

   @Override
   protected void layoutChildren(double x, double y, double w, double h) {
      super.layoutChildren(x, y, w, h);
      this.leftTextOffset = this.track.getLayoutX() - x;
      this.rightTextOffset = w - this.leftTextOffset - this.track.getWidth();
      this.relocateYposTrackAndThumb(Math.round(this.getYPosOffsetTracksAndThumb()));
      this.resizeRelocateLeftTrack();
      this.relocateValue();
      this.relocateMinValue();
      this.relocateMaxValue();
   }

   private double getYPosOffsetTracksAndThumb() {
      if (this.txtValue.isVisible() || !this.txtMaxValue.isVisible() && !this.txtMinValue.isVisible()) {
         return this.txtValue.isVisible() && !this.txtMaxValue.isVisible() && !this.txtMinValue.isVisible() ? this.calculateYoffsetCorrection() : 0.0;
      } else {
         return -this.calculateYoffsetCorrection();
      }
   }

   private double calculateYoffsetCorrection() {
      return (Math.max(this.txtValue.getHeight(), Math.max(this.txtMinValue.getHeight(), this.txtMaxValue.getHeight())) + 10.0) / 2.0;
   }

   private void relocateYposTrackAndThumb(double yOffset) {
      if (yOffset != 0.0) {
         this.track.relocate(this.track.getLayoutX(), this.track.getLayoutY() + yOffset);
         this.thumb.relocate(this.thumb.getLayoutX(), this.thumb.getLayoutY() + yOffset);
      }
   }

   private void relocateMaxValue() {
      double x = this.track.getLayoutX() + this.track.getWidth() - this.txtMaxValue.getWidth();
      double y = this.thumb.getLayoutY() + this.thumb.getHeight() + 10.0;
      this.txtMaxValue.relocate(x, y);
   }

   private void relocateMinValue() {
      double x = this.track.getLayoutX();
      double y = this.thumb.getLayoutY() + this.thumb.getHeight() + 10.0;
      this.txtMinValue.relocate(x, y);
   }

   private void relocateValue() {
      double minX = this.track.getLayoutX();
      double maxX = this.track.getLayoutX() + this.track.getWidth() - this.txtValue.getWidth();
      double centerThumbX = this.thumb.getLayoutX() + this.thumb.getWidth() / 2.0;
      double x = centerThumbX - this.txtValue.getWidth() / 2.0;
      x = Math.max(minX, Math.min(maxX, x));
      double y = this.thumb.getLayoutY() - this.txtValue.getHeight() - 10.0;
      this.txtValue.relocate(x, y);
   }

   private void resizeRelocateLeftTrack() {
      double leftTrackWidth = this.thumb.getLayoutX() + this.thumb.getWidth() / 2.0 - this.track.getLayoutX();
      double leftTrackHeight = this.leftTrack.prefHeight(-1.0);
      double leftTrackY = this.track.getLayoutY();
      double trackHeight = this.track.prefHeight(-1.0);
      if (leftTrackHeight < trackHeight) {
         leftTrackY += (int)((trackHeight - leftTrackHeight) / 2.0);
      } else {
         leftTrackY -= (int)((leftTrackHeight - trackHeight) / 2.0);
      }

      this.leftTrack.resizeRelocate(this.track.getLayoutX(), leftTrackY, leftTrackWidth, leftTrackHeight);
   }

   private BdText createLabel(String id, StringBinding text, BooleanProperty visibleProperty) {
      BdText label = new BdText();
      label.setId(id);
      label.textProperty().bind(text);
      label.getStyleClass().add("sliderlabel");
      label.getStyleClass().add("bd-font-size--10");
      label.visibleProperty().bind(visibleProperty);
      label.managedProperty().bind(visibleProperty);
      return label;
   }

   private String concatTextValueAndUnit(DoubleProperty valueProperty) {
      NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.getDefault());
      numberFormat.setMinimumFractionDigits(this.bdSlider.decimalProperty().get());
      numberFormat.setMaximumFractionDigits(this.bdSlider.decimalProperty().get());
      String result = numberFormat.format(valueProperty.get());
      if (StringUtils.isNotEmpty(this.bdSlider.unitProperty().get())) {
         result = result + " " + this.bdSlider.unitProperty().get();
      }

      return result;
   }

   @Override
   protected double computeMinWidth(double height, double topInset, double rightInset, double bottomInset, double leftInset) {
      double computeMinWidth = super.computeMinWidth(height, topInset, rightInset, bottomInset, leftInset);
      double labelWidth = 0.0;
      if (this.txtMinValue.isVisible()) {
         labelWidth = this.txtMinValue.minWidth(-1.0) + this.leftTextOffset;
      }

      if (this.txtMaxValue.isVisible()) {
         labelWidth += this.txtMaxValue.minWidth(-1.0) + this.rightTextOffset;
      }

      if (this.txtValue.isVisible()) {
         labelWidth = Math.max(labelWidth, this.txtValue.minWidth(-1.0) + this.leftTextOffset + this.rightTextOffset);
      }

      return Math.max(computeMinWidth, labelWidth + rightInset + leftInset);
   }

   @Override
   protected double computeMinHeight(double width, double topInset, double rightInset, double bottomInset, double leftInset) {
      double computeMinHeight = super.computeMinHeight(width, topInset, rightInset, bottomInset, leftInset);
      double minLabelHeight = 0.0;
      double maxLabelHeight = 0.0;
      double valueLabelHeight = 0.0;
      if (this.txtMinValue.isVisible()) {
         minLabelHeight = this.txtMinValue.minHeight(-1.0) + 10.0;
      }

      if (this.txtMaxValue.isVisible()) {
         maxLabelHeight = this.txtMaxValue.minHeight(-1.0) + 10.0;
      }

      if (this.txtValue.isVisible()) {
         valueLabelHeight = this.txtValue.minHeight(-1.0) + 10.0;
      }

      return computeMinHeight + valueLabelHeight + Math.max(minLabelHeight, maxLabelHeight);
   }

   @Override
   protected double computePrefWidth(double height, double topInset, double rightInset, double bottomInset, double leftInset) {
      double computePrefWidth = super.computePrefWidth(height, topInset, rightInset, bottomInset, leftInset);
      double labelWidth = 0.0;
      if (this.txtMinValue.isVisible()) {
         labelWidth = this.txtMinValue.prefWidth(-1.0) + this.leftTextOffset;
      }

      if (this.txtMaxValue.isVisible()) {
         labelWidth += this.txtMaxValue.prefWidth(-1.0) + this.rightTextOffset;
      }

      if (this.txtValue.isVisible()) {
         labelWidth = Math.max(labelWidth, this.txtValue.prefWidth(-1.0) + this.leftTextOffset + this.rightTextOffset);
      }

      return Math.max(computePrefWidth, labelWidth + rightInset + leftInset);
   }

   @Override
   protected double computePrefHeight(double width, double topInset, double rightInset, double bottomInset, double leftInset) {
      double computePrefHeight = super.computePrefHeight(width, topInset, rightInset, bottomInset, leftInset);
      double minLabelHeight = 0.0;
      double maxLabelHeight = 0.0;
      double valueLabelHeight = 0.0;
      if (this.txtMinValue.isVisible()) {
         minLabelHeight = this.txtMinValue.prefHeight(-1.0) + 10.0;
      }

      if (this.txtMaxValue.isVisible()) {
         maxLabelHeight = this.txtMaxValue.prefHeight(-1.0) + 10.0;
      }

      if (this.txtValue.isVisible()) {
         valueLabelHeight = this.txtValue.prefHeight(-1.0) + 10.0;
      }

      return computePrefHeight + valueLabelHeight + Math.max(minLabelHeight, maxLabelHeight);
   }

   @Override
   protected double computeMaxHeight(double width, double topInset, double rightInset, double bottomInset, double leftInset) {
      return this.getSkinnable().getOrientation() == Orientation.HORIZONTAL ? this.getSkinnable().prefHeight(width) : Double.MAX_VALUE;
   }
}
