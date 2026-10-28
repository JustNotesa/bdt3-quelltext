package com.bosch.ebike.diagnostic.base.ui.control.progresscircle;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import java.util.List;
import javafx.animation.FadeTransition;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.css.CssMetaData;
import javafx.css.PseudoClass;
import javafx.css.SimpleStyleableDoubleProperty;
import javafx.css.SimpleStyleableIntegerProperty;
import javafx.css.SimpleStyleableObjectProperty;
import javafx.css.Styleable;
import javafx.css.StyleableDoubleProperty;
import javafx.css.StyleableIntegerProperty;
import javafx.css.StyleableObjectProperty;
import javafx.css.StyleablePropertyFactory;
import javafx.geometry.Bounds;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.scene.shape.StrokeType;
import javafx.util.Duration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdProgressCircle extends Pane {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdProgressCircle.class);
   private static final StyleablePropertyFactory<BdProgressCircle> propertyFactory = new StyleablePropertyFactory<>(Pane.getClassCssMetaData());
   private static final BdProgressCircle.State DEFAULT_STATE = BdProgressCircle.State.PASSIVE;
   private static final PseudoClass ACTIVE_PSEUDO_CLASS = PseudoClass.getPseudoClass("ACTIVE");
   private static final PseudoClass PASSIVE_PSEUDO_CLASS = PseudoClass.getPseudoClass("PASSIVE");
   private static final PseudoClass ERRONEOUS_PSEUDO_CLASS = PseudoClass.getPseudoClass("ERRONEOUS");
   private static final PseudoClass COMPLETE_PSEUDO_CLASS = PseudoClass.getPseudoClass("COMPLETE");
   private static final PseudoClass WARNING_PSEUDO_CLASS = PseudoClass.getPseudoClass("WARNING");
   private static final CssMetaData<BdProgressCircle, BdProgressCircle.State> stateCssMetaData = propertyFactory.createEnumCssMetaData(
      BdProgressCircle.State.class, "-fx-state", obj -> obj.stateProperty
   );
   protected final StyleableObjectProperty<BdProgressCircle.State> stateProperty = new SimpleStyleableObjectProperty<>(
      stateCssMetaData, this, "stateProperty", DEFAULT_STATE
   );
   public static final int DEFAULT_PERCENT_SIZE = -1;
   private static final CssMetaData<BdProgressCircle, Number> percentSizeCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-percent-size", obj -> obj.percentSizeProperty
   );
   protected final StyleableIntegerProperty percentSizeProperty = new SimpleStyleableIntegerProperty(percentSizeCssMetaData, this, "percentSizeProperty", -1);
   private static final double DEFAULT_RADIUS = 100.0;
   private static final CssMetaData<BdProgressCircle, Number> radiusCssMetaData = propertyFactory.createSizeCssMetaData("-fx-radius", obj -> obj.radiusProperty);
   protected final StyleableDoubleProperty radiusProperty = new SimpleStyleableDoubleProperty(radiusCssMetaData, this, "radiusProperty", 100.0);
   private final IntegerProperty progressProperty = new SimpleIntegerProperty(0);
   private final FadeTransition pulseAnimation = new FadeTransition();
   final BdText progressText = new BdText();
   final Circle backgroundCircle = new Circle();
   final Arc progressArc = new Arc();
   final Circle innerCircle = new Circle();

   public static List<CssMetaData<? extends Styleable, ?>> getClassCssMetaData() {
      return propertyFactory.getCssMetaData();
   }

   @Override
   public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
      return getClassCssMetaData();
   }

   public StyleableObjectProperty<BdProgressCircle.State> stateProperty() {
      return this.stateProperty;
   }

   public StyleableIntegerProperty percentSizeProperty() {
      return this.percentSizeProperty;
   }

   public final StyleableDoubleProperty radiusProperty() {
      return this.radiusProperty;
   }

   public double getRadius() {
      return this.radiusProperty.get();
   }

   public void setRadius(double radius) {
      this.radiusProperty.set(radius);
   }

   public IntegerProperty progressProperty() {
      return this.progressProperty;
   }

   public BdProgressCircle() {
      String styleClass = "bd-progress-circle";
      this.getStyleClass().add(styleClass);
      this.backgroundCircle.getStyleClass().add("stroke-color");
      this.getChildren().add(this.backgroundCircle);
      this.progressArc.getStyleClass().add("progress-color");
      this.progressArc.setLength(0.0);
      this.progressArc.setStartAngle(90.0);
      this.progressArc.setStrokeWidth(0.0);
      this.progressArc.setType(ArcType.ROUND);
      this.progressArc.setStrokeType(StrokeType.INSIDE);
      this.getChildren().add(this.progressArc);
      this.pulseAnimation.setDuration(Duration.millis(500.0));
      this.pulseAnimation.setFromValue(1.0);
      this.pulseAnimation.setToValue(0.4);
      this.pulseAnimation.setCycleCount(-1);
      this.pulseAnimation.setAutoReverse(true);
      this.pulseAnimation.setNode(this.progressArc);
      this.innerCircle.getStyleClass().add("inner-color");
      this.getChildren().add(this.innerCircle);
      this.progressText.setId("txtProgress");
      this.progressText.getStyleClass().add("text-color");
      this.progressText.getStyleClass().add("bd-font-weight--bold");
      this.getChildren().add(this.progressText);
      this.adaptSize();
      this.setProgress(0);
      this.setPseudoClassStates();
      this.widthProperty().addListener((obj, old, width) -> this.adaptSize());
      this.heightProperty().addListener((obj, old, height) -> this.adaptSize());
      this.radiusProperty().addListener((obj, old, radius) -> this.adaptSize());
      this.percentSizeProperty().addListener((obj, old, percentSize) -> this.adaptSize());
      this.progressProperty().addListener((obj, old, progress) -> this.setProgress((Integer)progress));
      this.stateProperty().addListener((obj, old, state) -> this.setPseudoClassStates());
      this.stateProperty().addListener((obj, old, state) -> {
         if (state == BdProgressCircle.State.ACTIVE) {
            this.pulseAnimation.play();
         } else {
            this.pulseAnimation.stop();
            this.pulseAnimation.getNode().setOpacity(1.0);
         }
      });
   }

   void setProgress(int progress) {
      if (progress < 0) {
         LOGGER.debug("Progress is set to less than 0% and thus limited");
         progress = 0;
      }

      if (100 < progress) {
         LOGGER.debug("Progress is set to more than 100% and thus limited");
         progress = 100;
      }

      this.progressText.setText(String.format("%d %%", progress));
      double arcLength = 360.0 * (progress / 100.0);
      this.progressArc.setLength(-arcLength);
   }

   void adaptSize() {
      double radius = this.radiusProperty.get();
      int percentSize = this.percentSizeProperty().get();
      if (-1 != percentSize) {
         double size = Math.min(this.getWidth(), this.getHeight());
         radius = size * percentSize / 200.0;
      }

      this.backgroundCircle.setRadius(radius);
      this.progressArc.setRadiusX(radius);
      this.progressArc.setRadiusY(radius);
      this.innerCircle.setRadius(radius * 0.9);
      double fontSize = radius * 0.55;
      this.progressText.setStyle("-fx-font-size: " + (int)fontSize);
      this.applyCss();
   }

   void setPseudoClassStates() {
      BdProgressCircle.State state = this.stateProperty().get();
      this.pseudoClassStateChanged(ACTIVE_PSEUDO_CLASS, BdProgressCircle.State.ACTIVE.equals(state));
      this.pseudoClassStateChanged(PASSIVE_PSEUDO_CLASS, BdProgressCircle.State.PASSIVE.equals(state));
      this.pseudoClassStateChanged(ERRONEOUS_PSEUDO_CLASS, state != null && state.getSeverity() != BdProgressCircle.Severity.NONE);
      this.pseudoClassStateChanged(COMPLETE_PSEUDO_CLASS, BdProgressCircle.State.COMPLETE.equals(state));
      this.pseudoClassStateChanged(WARNING_PSEUDO_CLASS, BdProgressCircle.State.WARNING.equals(state));
   }

   @Override
   public void layoutChildren() {
      double sizeX = this.getWidth();
      double sizeY = this.getHeight();
      double centerX = sizeX * 0.5;
      double centerY = sizeY * 0.5;
      Circle circle = this.backgroundCircle;
      double radius = circle.getRadius();
      circle.relocate(centerX - radius, centerY - radius);
      circle = this.innerCircle;
      radius = circle.getRadius();
      circle.relocate(centerX - radius, centerY - radius);
      Arc arc = this.progressArc;
      Bounds bounds = arc.getLayoutBounds();
      double radiusX = arc.getRadiusX();
      double radiusY = arc.getRadiusY();
      double arcLength = arc.getLength();
      if (-180.0 <= arcLength) {
         arc.relocate(centerX, centerY - radiusY);
      } else {
         arc.relocate(centerX + radiusX - bounds.getWidth(), centerY - radiusY);
      }

      BdText text = this.progressText;
      bounds = text.getLayoutBounds();
      text.relocate(centerX - bounds.getWidth() * 0.5, centerY - bounds.getHeight() * 0.5);
   }

   public enum Severity {
      NONE,
      WARNING,
      ERROR;
   }

   public enum State {
      ACTIVE(BdProgressCircle.Severity.NONE),
      PASSIVE(BdProgressCircle.Severity.NONE),
      LOW_BBP_CHARGE(BdProgressCircle.Severity.WARNING),
      LOW_BRC_CHARGE(BdProgressCircle.Severity.WARNING),
      WARNING(BdProgressCircle.Severity.NONE),
      ERRONEOUS(BdProgressCircle.Severity.ERROR),
      COMPLETE(BdProgressCircle.Severity.NONE);

      private final BdProgressCircle.Severity severity;

      State(BdProgressCircle.Severity severity) {
         this.severity = severity;
      }

      public BdProgressCircle.Severity getSeverity() {
         return this.severity;
      }
   }
}
