package com.bosch.ebike.diagnostic.base.ui.control.icon;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.ComputedSizeProperties;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.HasComputedSizePropertiesImpl;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.base.ui.style.BdFont;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.ObjectProperty;
import javafx.css.CssMetaData;
import javafx.css.SimpleStyleableDoubleProperty;
import javafx.css.SimpleStyleableObjectProperty;
import javafx.css.Styleable;
import javafx.css.StyleableDoubleProperty;
import javafx.css.StyleableObjectProperty;
import javafx.css.StyleablePropertyFactory;
import javafx.geometry.VPos;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class BdIconView extends StackPane implements BdIconViewBase, HasComputedSizePropertiesImpl {
   public static final String STYLE_CASS = "bd-icon-view";
   public static final String LAYER_STYLE_CASS = "bd-icon-view-layer";
   private static final StyleablePropertyFactory<BdIconView> propertyFactory = new StyleablePropertyFactory<>(StackPane.getClassCssMetaData());
   private static final Paint DEFAULT_FILL = BdColor.BLACK.get();
   private static final CssMetaData<BdIconView, Paint> fillCssMetaData = propertyFactory.createPaintCssMetaData("-fx-fill", obj -> obj.fillProperty);
   protected final StyleableObjectProperty<Paint> fillProperty = new SimpleStyleableObjectProperty<>(fillCssMetaData, this, "fillProperty", DEFAULT_FILL);
   private static final Font DEFAULT_FONT = Font.getDefault();
   private static final CssMetaData<BdIconView, Font> fontCssMetaData = propertyFactory.createFontCssMetaData("-fx-font", obj -> obj.fontProperty);
   protected final StyleableObjectProperty<Font> fontProperty = new SimpleStyleableObjectProperty<>(fontCssMetaData, this, "fontProperty", DEFAULT_FONT);
   private static final CssMetaData<BdIconView, BdIcon> iconCssMetaData = propertyFactory.createEnumCssMetaData(BdIcon.class, "-bd-icon", s -> s.iconProperty);
   protected final StyleableObjectProperty<BdIcon> iconProperty = new SimpleStyleableObjectProperty<>(iconCssMetaData, this, "iconProperty", null);
   private static final Double DEFAULT_SVG_REF_SIZE = 192.0;
   private static final CssMetaData<BdIconView, Number> svgRefSizeCssMetaData = propertyFactory.createSizeCssMetaData(
      "-bd-svg-ref-size", obj -> obj.svgRefSizeProperty
   );
   final StyleableDoubleProperty svgRefSizeProperty = new SimpleStyleableDoubleProperty(
      svgRefSizeCssMetaData, this, "svgBaseSizeProperty", DEFAULT_SVG_REF_SIZE
   );
   final Text text = new Text();
   final SVGPath shape = new SVGPath();
   final List<BdIconView> layerNodes = new ArrayList<>();
   private final ComputedSizeProperties computedSizeProperties;

   public static List<CssMetaData<? extends Styleable, ?>> getClassCssMetaData() {
      return propertyFactory.getCssMetaData();
   }

   @Override
   public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
      return getClassCssMetaData();
   }

   @Override
   public ObjectProperty<Paint> fillProperty() {
      return this.fillProperty;
   }

   @Override
   public void setFill(Paint fill) {
      this.fillProperty.set(fill);
   }

   @Override
   public Paint getFill() {
      return this.fillProperty.get();
   }

   public StyleableObjectProperty<Font> fontProperty() {
      return this.fontProperty;
   }

   @Override
   public double getSize() {
      return this.fontProperty.get().getSize();
   }

   @Override
   public final ObjectProperty<BdIcon> iconProperty() {
      return this.iconProperty;
   }

   @Override
   public void setIcon(BdIcon text) {
      this.iconProperty.set(text);
   }

   @Override
   public BdIcon getIcon() {
      return this.iconProperty.get();
   }

   public StyleableDoubleProperty svgRefSizeProperty() {
      return this.svgRefSizeProperty;
   }

   @Override
   public void setSvgRefSize(double svgRefSize) {
      this.svgRefSizeProperty.set(svgRefSize);
   }

   @Override
   public double getSvgRefSize() {
      return this.svgRefSizeProperty.get();
   }

   public BdIconView() {
      this.getStyleClass().add("bd-icon-view");
      this.text.setTextOrigin(VPos.TOP);
      this.text.getStyleClass().addAll("bd-font-family--icon", "bd-font-style--normal");
      this.text.fillProperty().bind(this.fillProperty);
      this.shape.fillProperty().bind(this.fillProperty);
      this.computedSizeProperties = new ComputedSizeProperties(
         this,
         x$0 -> this.computeMinWidth(x$0),
         x$0 -> this.computeMinHeight(x$0),
         x$0 -> this.computePrefWidth(x$0),
         x$0 -> this.computePrefHeight(x$0),
         x$0 -> this.computeMaxWidth(x$0),
         x$0 -> this.computeMaxHeight(x$0)
      );
      this.setupListeners();
   }

   public BdIconView(BdIcon icon) {
      this();
      this.setIcon(icon);
   }

   public BdIconView(String... styles) {
      this();
      this.getStyleClass().addAll(styles);
   }

   public BdIconView(BdIcon icon, String... styles) {
      this();
      this.setIcon(icon);
      this.getStyleClass().addAll(styles);
   }

   private void setupListeners() {
      ListenerHandle.<BdIcon>createReadableFor(this.iconProperty, icon -> {
         this.updateCode(icon != null ? icon.getCode() : null);
         this.updatePath(icon != null ? icon.getPath() : null);
         this.updateLayers(icon != null ? icon.getLayers() : null);
         this.updateLayout();
      }).subscribe();
      ListenerHandle.createReadableFor(this.fontProperty(), this::updateLayout).subscribe();
      ListenerHandle.createReadableFor(this.insetsProperty(), this::updateLayout).subscribe();
      ListenerHandle.createReadableFor(this.svgRefSizeProperty(), this::updateLayout).subscribe();
   }

   protected void updateCode(String code) {
      this.text.setText(code);
      if (code != null) {
         if (!this.getChildren().contains(this.text)) {
            BdFont.BOSCH_ICON.load();
            this.getChildren().add(0, this.text);
         }
      } else {
         this.getChildren().remove(this.text);
      }
   }

   protected void updatePath(String path) {
      this.getChildren().removeAll(this.layerNodes);
      this.shape.setContent(path);
      if (path != null) {
         if (!this.getChildren().contains(this.shape)) {
            this.getChildren().add(0, this.shape);
         }
      } else {
         this.getChildren().remove(this.shape);
      }
   }

   protected void updateLayers(List<BdIcon.IconLayerRepr> layers) {
      this.getChildren().removeAll(this.layerNodes);
      if (layers != null) {
         for (int i = 0; i < layers.size(); i++) {
            BdIcon.IconLayerRepr layer = layers.get(i);
            BdIconView layerNode = new BdIconView(layer.icon());
            layerNode.getStyleClass().remove("bd-icon-view");
            layerNode.getStyleClass().add("bd-icon-view-layer");
            layerNode.setScaleX(layer.scale());
            layerNode.setScaleY(layer.scale());
            this.getChildren().add(i, layerNode);
            layerNode.setFill(layer.color().get());
            this.layerNodes.add(layerNode);
         }
      }
   }

   private void updateLayout() {
      double width = this.fontProperty.get().getSize();
      double height = this.fontProperty.get().getSize();
      if (this.getChildren().contains(this.shape)) {
         double size = this.fontProperty.get().getSize();
         double svgRefSize = this.svgRefSizeProperty.get();
         double scale = size / svgRefSize;
         this.shape.setScaleX(scale);
         this.shape.setScaleY(scale);
         double shapeWidth = this.shape.getLayoutBounds().getMaxX() * scale;
         double shapeHeight = this.shape.getLayoutBounds().getMaxY() * scale;
         this.shape.resize(shapeWidth, shapeHeight);
         this.shape.setLayoutX(this.insetsProperty().get().getLeft() + this.shape.getLayoutBounds().getCenterX() * (scale - 1.0));
         this.shape.setLayoutY(this.insetsProperty().get().getTop() + this.shape.getLayoutBounds().getCenterY() * (scale - 1.0));
         this.shape.setManaged(false);
         width = Math.max(width, shapeWidth);
         height = Math.max(height, shapeHeight);
      }

      width = this.snappedLeftInset() + width + this.snappedRightInset();
      height = this.snappedTopInset() + height + this.snappedBottomInset();
      this.setMinSize(width, height);
      this.setPrefSize(width, height);
      this.setMaxSize(width, height);
   }

   @Override
   public ComputedSizeProperties getComputedSizeProperties() {
      return this.computedSizeProperties;
   }
}
