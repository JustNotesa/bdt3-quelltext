package com.bosch.ebike.diagnostic.base.ui.control.badge;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlInfoBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlLabelBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlTooltipBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlTooltipImpl;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.css.CssMetaData;
import javafx.css.SimpleStyleableDoubleProperty;
import javafx.css.Styleable;
import javafx.css.StyleableDoubleProperty;
import javafx.css.StyleablePropertyFactory;
import javafx.geometry.Bounds;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.shape.Circle;

public class BdBadge extends Group implements BdBadgeBase, ControlTooltipImpl {
   final BdText badgeText = new BdText();
   final Circle badgeCircle = new Circle();
   final BooleanProperty showingProperty = new SimpleBooleanProperty();
   final IntegerProperty counterProperty = new SimpleIntegerProperty(0);
   final BooleanProperty suppressProperty = new SimpleBooleanProperty(false);
   private final ControlTooltipBehavior tooltipData;
   private final ControlInfoBehavior infoData;
   private final ControlLabelBehavior labelData;
   private static final StyleablePropertyFactory<BdBadge> propertyFactory = new StyleablePropertyFactory<>(Group.getClassCssMetaData());
   private static final CssMetaData<BdBadge, Number> indentXCssMetaData = propertyFactory.createSizeCssMetaData("-bd-indent-x", s -> s.indentXProperty);
   private final StyleableDoubleProperty indentXProperty = new SimpleStyleableDoubleProperty(indentXCssMetaData, this, "indentXProperty", 0.0);
   private static final CssMetaData<BdBadge, Number> indentYCssMetaData = propertyFactory.createSizeCssMetaData("-bd-indent-y", s -> s.indentYProperty);
   private final StyleableDoubleProperty indentYProperty = new SimpleStyleableDoubleProperty(indentYCssMetaData, this, "indentYProperty", 0.0);
   private static final CssMetaData<BdBadge, Number> radiusPaddingCssMetaData = propertyFactory.createSizeCssMetaData(
      "-bd-radius-padding", s -> s.radiusPaddingProperty
   );
   private final StyleableDoubleProperty radiusPaddingProperty = new SimpleStyleableDoubleProperty(radiusPaddingCssMetaData, this, "radiusPaddingProperty", 2.0);

   public BdBadge() {
      this.setManaged(false);
      this.getStyleClass().add("bd-badge");
      this.tooltipData = new ControlTooltipBehavior(this);
      this.infoData = new ControlInfoBehavior(this);
      this.labelData = new ControlLabelBehavior(this);
      ControlBehavior.installSingleStateTooltipBehavior(this, this.tooltipData);
      this.badgeText.getStyleClass().add("badge-text");
      this.badgeText.textProperty().bind(ControlBehavior.createLabelTextBinding(this));
      this.badgeCircle.getStyleClass().add("badge-circle");
      this.getChildren().addAll(this.badgeCircle, this.badgeText);
      this.badgeText.visibleProperty().bind(ControlBehavior.createLabelVisibilityBinding(this));
      this.badgeCircle.visibleProperty().bind(this.badgeText.visibleProperty());
      this.labelTextProperty().bind(Bindings.convert(this.counterProperty()));
      this.showingProperty.bind(this.counterProperty.greaterThan(0).and(this.suppressProperty.not()));
      this.visibleProperty().bind(this.showingProperty);
      ListenerHandle.createReadableFor(this.radiusPaddingProperty(), this::requestLayout).subscribe();
      ListenerHandle.createReadableFor(this.badgeText.baselineOffsetProperty(), this::requestLayout).subscribe();
      ListenerHandle.<Bounds>createFor(this.badgeText.layoutBoundsProperty(), (prevBounds, bounds) -> {
         if (prevBounds == null || prevBounds.getWidth() != bounds.getWidth() || prevBounds.getHeight() != bounds.getHeight()) {
            this.requestLayout();
         }
      }).subscribe();
      ListenerHandle.createReadableFor(this.indentXProperty, this::updatePosition).subscribe();
      ListenerHandle.createReadableFor(this.indentYProperty, this::updatePosition).subscribe();
      ListenerHandle.createReadableFor(this.badgeCircle.radiusProperty(), this::updatePosition).subscribe();
      ListenerHandle.createReadableFor(this.parentProperty(), Node::layoutBoundsProperty, this::updatePosition).subscribe();
   }

   @Override
   public ControlTooltip getTooltipImpl() {
      return this.tooltipData;
   }

   @Override
   public ControlInfo getInfoImpl() {
      return this.infoData;
   }

   @Override
   public ControlLabel getLabelImpl() {
      return this.labelData;
   }

   public static List<CssMetaData<? extends Styleable, ?>> getClassCssMetaData() {
      return propertyFactory.getCssMetaData();
   }

   @Override
   public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
      return getClassCssMetaData();
   }

   public final StyleableDoubleProperty indentXProperty() {
      return this.indentXProperty;
   }

   @Override
   public final void setIndentX(double value) {
      this.indentXProperty.set(value);
   }

   @Override
   public final double getIndentX() {
      return this.indentXProperty.get();
   }

   public final StyleableDoubleProperty indentYProperty() {
      return this.indentYProperty;
   }

   @Override
   public final void setIndentY(double value) {
      this.indentYProperty.set(value);
   }

   @Override
   public final double getIndentY() {
      return this.indentYProperty.get();
   }

   public final StyleableDoubleProperty radiusPaddingProperty() {
      return this.radiusPaddingProperty;
   }

   @Override
   public final void setRadiusPadding(double value) {
      this.radiusPaddingProperty.set(value);
   }

   @Override
   public final double getRadiusPadding() {
      return this.radiusPaddingProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty showingProperty() {
      return this.showingProperty;
   }

   @Override
   public boolean isShowing() {
      return this.showingProperty.get();
   }

   public final BooleanProperty suppressProperty() {
      return this.suppressProperty;
   }

   public void setSuppress(boolean suppress) {
      this.suppressProperty.set(suppress);
   }

   public final IntegerProperty counterProperty() {
      return this.counterProperty;
   }

   public void setCounter(int value) {
      this.counterProperty.set(value);
   }

   public int getCounter() {
      return this.counterProperty.get();
   }

   @Override
   protected void layoutChildren() {
      Bounds textBounds = this.badgeText.getLayoutBounds();
      if (textBounds != null && 0.0 < textBounds.getWidth() && 0.0 < textBounds.getHeight()) {
         double textWidth = textBounds.getWidth();
         double textHeight = textBounds.getHeight();
         this.badgeText.setLayoutX(-textWidth * 0.5);
         this.badgeText.setLayoutY(textHeight - this.badgeText.getBaselineOffset());
         double textRadius = Math.sqrt(textWidth * textWidth + textHeight * textHeight) * 0.5;
         double circleRadius = textRadius + this.getRadiusPadding();
         this.badgeCircle.setRadius(circleRadius);
      }
   }

   void updatePosition() {
      double radius = this.badgeCircle.getRadius();
      if (0.0 != radius && null != this.getParent()) {
         Bounds layoutBounds = this.getParent().getLayoutBounds();
         if (0.0 < layoutBounds.getWidth() && 0.0 < layoutBounds.getHeight()) {
            double minX = layoutBounds.getMaxX() + this.getIndentX();
            double maxY = layoutBounds.getMinY() + this.getIndentY();
            double sin45 = 0.7071067811865476;
            double circleMinX = minX - sin45 * radius;
            double cos45 = 0.7071067811865476;
            double circleMinY = maxY - (radius + cos45 * radius);
            this.setLayoutX(radius + circleMinX);
            this.setLayoutY(radius + circleMinY);
         }
      }
   }

   public void updateBadgeTooltip(StringBinding tooltip) {
      this.infoTextProperty().bind(tooltip);
   }
}
