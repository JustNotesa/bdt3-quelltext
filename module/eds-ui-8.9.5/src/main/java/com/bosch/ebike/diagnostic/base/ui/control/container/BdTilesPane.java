package com.bosch.ebike.diagnostic.base.ui.control.container;

import com.bosch.ebike.diagnostic.base.ui.control.container.helper.BdTileGrid;
import java.util.List;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.css.CssMetaData;
import javafx.css.SimpleStyleableDoubleProperty;
import javafx.css.SimpleStyleableObjectProperty;
import javafx.css.Styleable;
import javafx.css.StyleableDoubleProperty;
import javafx.css.StyleableObjectProperty;
import javafx.css.StyleablePropertyFactory;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.layout.Pane;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdTilesPane extends Pane {
   protected static final Logger LOGGER = LoggerFactory.getLogger(BdTilesPane.class);
   BdTileGrid tileGrid;
   private static final StyleablePropertyFactory<BdTilesPane> propertyFactory = new StyleablePropertyFactory<>(Pane.getClassCssMetaData());
   protected static final Pos DEFAULT_ALIGNMENT = Pos.TOP_LEFT;
   private static final CssMetaData<BdTilesPane, Pos> alignmentCssMetaData = propertyFactory.createEnumCssMetaData(
      Pos.class, "-fx-alignment", s -> s.alignmentProperty
   );
   private final StyleableObjectProperty<Pos> alignmentProperty = new SimpleStyleableObjectProperty<>(
      alignmentCssMetaData, this, "alignmentProperty", DEFAULT_ALIGNMENT
   );
   protected static final BdTilesPane.WrappingConcept DEFAULT_WRAPPING_CONCEPT = BdTilesPane.WrappingConcept.FLOW;
   private static final CssMetaData<BdTilesPane, BdTilesPane.WrappingConcept> wrappingConceptCssMetaData = propertyFactory.createEnumCssMetaData(
      BdTilesPane.WrappingConcept.class, "-fx-wrapping-concept", s -> s.wrappingConceptProperty
   );
   private final StyleableObjectProperty<BdTilesPane.WrappingConcept> wrappingConceptProperty = new SimpleStyleableObjectProperty<>(
      wrappingConceptCssMetaData, this, "wrappingConceptProperty", DEFAULT_WRAPPING_CONCEPT
   );
   protected static final double DEFAULT_HGAP = 0.0;
   private static final CssMetaData<BdTilesPane, Number> hgapCssMetaData = propertyFactory.createSizeCssMetaData("-fx-hgap", s -> s.hgapProperty);
   private final StyleableDoubleProperty hgapProperty = new SimpleStyleableDoubleProperty(hgapCssMetaData, this, "hgapProperty", 0.0);
   protected static final double DEFAULT_VGAP = 0.0;
   private static final CssMetaData<BdTilesPane, Number> vgapCssMetaData = propertyFactory.createSizeCssMetaData("-fx-vgap", s -> s.vgapProperty);
   private final StyleableDoubleProperty vgapProperty = new SimpleStyleableDoubleProperty(vgapCssMetaData, this, "vgapProperty", 0.0);
   protected static final double DEFAULT_MIN_COL_WIDTH = -1.0;
   private static final CssMetaData<BdTilesPane, Number> minColWidthCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-min-col-width", s -> s.minColWidthProperty
   );
   private final StyleableDoubleProperty minColWidthProperty = new SimpleStyleableDoubleProperty(minColWidthCssMetaData, this, "minColWidthProperty", -1.0);
   protected static final double DEFAULT_MAX_COL_WIDTH = -1.0;
   private static final CssMetaData<BdTilesPane, Number> maxColWidthCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-max-col-width", s -> s.maxColWidthProperty
   );
   private final StyleableDoubleProperty maxColWidthProperty = new SimpleStyleableDoubleProperty(maxColWidthCssMetaData, this, "maxColWidthProperty", -1.0);
   protected static final double DEFAULT_MIN_ROW_HEIGHT = -1.0;
   private static final CssMetaData<BdTilesPane, Number> minRowHeightCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-min-row-height", s -> s.minRowHeightProperty
   );
   private final StyleableDoubleProperty minRowHeightProperty = new SimpleStyleableDoubleProperty(minRowHeightCssMetaData, this, "minRowHeightProperty", -1.0);
   private static final String COLUMN_SPAN_CONSTRAINT = "bd-tiles-pane-column-span";
   private DoubleProperty colsWidthProperty = new SimpleDoubleProperty(0.0);

   public BdTilesPane() {
      this.alignmentProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.wrappingConceptProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.hgapProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.vgapProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.minColWidthProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.maxColWidthProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.minRowHeightProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.getChildren().addListener((javafx.collections.ListChangeListener<Node>) change -> {
         while (change.next()) {
            for (Node addedNode : change.getAddedSubList()) {
               if (Orientation.VERTICAL == addedNode.getContentBias()) {
                  LOGGER.warn("CAUTION: A BdTilesPane does only accept nodes configured for HORIZONTAL content bias");
               }
            }
         }
      });
   }

   public static List<CssMetaData<? extends Styleable, ?>> getClassCssMetaData() {
      return propertyFactory.getCssMetaData();
   }

   @Override
   public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
      return getClassCssMetaData();
   }

   public final StyleableObjectProperty<Pos> alignmentProperty() {
      return this.alignmentProperty;
   }

   public final void setAlignment(Pos alignment) {
      this.alignmentProperty.set(alignment);
   }

   public final Pos getAlignment() {
      return this.alignmentProperty.get();
   }

   public final StyleableObjectProperty<BdTilesPane.WrappingConcept> wrappingConceptProperty() {
      return this.wrappingConceptProperty;
   }

   public final void setWrappingConcept(BdTilesPane.WrappingConcept wrappingConcept) {
      this.wrappingConceptProperty.set(wrappingConcept);
   }

   public final BdTilesPane.WrappingConcept getWrappingConcept() {
      return this.wrappingConceptProperty.get();
   }

   public final StyleableDoubleProperty hgapProperty() {
      return this.hgapProperty;
   }

   public final void setHgap(double hgap) {
      this.hgapProperty.set(hgap);
   }

   public final double getHgap() {
      return this.hgapProperty.get();
   }

   public final StyleableDoubleProperty vgapProperty() {
      return this.vgapProperty;
   }

   public final void setVgap(double vgap) {
      this.vgapProperty.set(vgap);
   }

   public final double getVgap() {
      return this.vgapProperty.get();
   }

   public final StyleableDoubleProperty minColWidthProperty() {
      return this.minColWidthProperty;
   }

   public final void setMinColWidth(double minColWidth) {
      this.minColWidthProperty.set(minColWidth);
   }

   public final double getMinColWidth() {
      return this.minColWidthProperty.get();
   }

   public final StyleableDoubleProperty maxColWidthProperty() {
      return this.maxColWidthProperty;
   }

   public final void setMaxColWidth(double maxColWidth) {
      this.maxColWidthProperty.set(maxColWidth);
   }

   public final double getMaxColWidth() {
      return this.maxColWidthProperty.get();
   }

   public final StyleableDoubleProperty minRowHeightProperty() {
      return this.minRowHeightProperty;
   }

   public final void setMinRowHeight(double childMinHeight) {
      this.minRowHeightProperty.set(childMinHeight);
   }

   public final double getMinRowHeight() {
      return this.minRowHeightProperty.get();
   }

   public static void setColumnSpan(Node childNode, Integer colSpan) {
      if (colSpan < 1) {
         throw new IllegalArgumentException("colSpan must be greater or equal to 1, but was " + colSpan);
      }

      childNode.getProperties().put("bd-tiles-pane-column-span", colSpan);
      if (childNode.getParent() != null) {
         childNode.getParent().requestLayout();
      }
   }

   public static Integer getColumnSpan(Node childNode) {
      if (childNode.hasProperties()) {
         Object value = childNode.getProperties().get("bd-tiles-pane-column-span");
         if (value != null) {
            return (Integer)value;
         }
      }

      return 1;
   }

   public void add(Node node, int columnSpan) {
      setColumnSpan(node, columnSpan);
      this.getChildren().add(node);
   }

   @Override
   public Orientation getContentBias() {
      return Orientation.HORIZONTAL;
   }

   protected double computeMinColWidth() {
      Double minColWidth = null;
      if (-1.0 != this.getMinColWidth()) {
         minColWidth = this.getMinColWidth();
      }

      for (Node childNode : this.getManagedChildren()) {
         if (Orientation.VERTICAL != childNode.getContentBias()) {
            int colSpan = getColumnSpan(childNode);
            double tileMinWidth = (childNode.minWidth(-1.0) - this.getHgap() * (colSpan - 1)) / colSpan;
            minColWidth = null != minColWidth ? Math.max(minColWidth, tileMinWidth) : tileMinWidth;
         } else {
            LOGGER.debug("CAUTION: adding this child should have thrown an exception");
         }
      }

      return null != minColWidth ? minColWidth : 0.0;
   }

   protected double computeMaxColWidth() {
      Double maxColWidth = null;
      if (-1.0 != this.getMaxColWidth()) {
         maxColWidth = this.getMaxColWidth();
      }

      for (Node childNode : this.getManagedChildren()) {
         if (Orientation.VERTICAL != childNode.getContentBias()) {
            int colSpan = getColumnSpan(childNode);
            double tileMaxWidth = (childNode.maxWidth(-1.0) - this.getHgap() * (colSpan - 1)) / colSpan;
            maxColWidth = null != maxColWidth ? Math.min(maxColWidth, tileMaxWidth) : tileMaxWidth;
         } else {
            LOGGER.debug("CAUTION: adding this child should have thrown an exception");
         }
      }

      return null != maxColWidth ? maxColWidth : 0.0;
   }

   protected BdTileGrid.GridBaseProps computeGridBaseProps(double width) {
      double minColWidth = this.computeMinColWidth();
      double maxColWidth = this.computeMaxColWidth();
      if (minColWidth > maxColWidth) {
         LOGGER.debug("CAUTION: configured max col width limit ({}) is exceeded ({})", maxColWidth, minColWidth);
         maxColWidth = minColWidth;
      }

      double maxGridWidth = -1.0 != width ? width : Double.MAX_VALUE;
      double minRowHeight = -1.0 != this.getMinRowHeight() ? this.getMinRowHeight() : 0.0;
      return new BdTileGrid.GridBaseProps(
         maxGridWidth,
         new Insets(this.snappedTopInset(), this.snappedRightInset(), this.snappedBottomInset(), this.snappedLeftInset()),
         this.getHgap(),
         this.getVgap(),
         minColWidth,
         maxColWidth,
         minRowHeight
      );
   }

   protected int calcMinCols() {
      int minCols = 1;

      for (Node node : this.getManagedChildren()) {
         minCols = Math.max(minCols, getColumnSpan(node));
      }

      return minCols;
   }

   protected BdTileGrid estimateTileGrid(BdTileGrid.GridBaseProps gridBaseProps, boolean minimizeHeight) {
      int cells = 0;

      for (Node node : this.getManagedChildren()) {
         cells += getColumnSpan(node);
      }

      if (0 == cells) {
         return null;
      }

      int cols = this.calcNumberOfRowsBasedOnWrappingConcept(cells);
      int minCols = this.calcMinCols();
      int maxCols = gridBaseProps.calcMaxCols();
      cols = Math.max(minCols, Math.min(cols, maxCols));
      BdTileGrid currTilesGrid = new BdTileGrid(gridBaseProps, cols, this.getManagedChildren());
      if (minimizeHeight || this.getHeight() < currTilesGrid.calcMinHeight()) {
         for (int increasedCols = cols + 1; increasedCols <= cells && increasedCols < maxCols; increasedCols++) {
            BdTileGrid increasedColsGrid = new BdTileGrid(gridBaseProps, increasedCols, this.getManagedChildren());
            if (increasedColsGrid.getRows() < currTilesGrid.getRows()) {
               currTilesGrid = increasedColsGrid;
            }

            if (!minimizeHeight && currTilesGrid.calcMinHeight() < this.getHeight()) {
               break;
            }
         }
      }

      return currTilesGrid;
   }

   private int calcNumberOfRowsBasedOnWrappingConcept(int cells) {
      int cols = 0;
      if (BdTilesPane.WrappingConcept.COMPACT == this.getWrappingConcept()) {
         int rows = (int)Math.floor(Math.sqrt(cells));
         cols = (int)Math.ceil((double)cells / rows);
      }

      if (BdTilesPane.WrappingConcept.UNIFORM == this.getWrappingConcept()) {
         cols = (int)Math.ceil(Math.sqrt(cells));
      }

      if (BdTilesPane.WrappingConcept.FLOW == this.getWrappingConcept()) {
         cols = cells;
      }

      return cols;
   }

   @Override
   protected double computeMinWidth(double forHeight) {
      int minCols = this.calcMinCols();
      double minColWidth = this.computeMinColWidth();
      return this.snappedLeftInset() + (minColWidth + this.getHgap()) * minCols - this.getHgap() + this.snappedRightInset();
   }

   @Override
   protected double computeMinHeight(double forWidth) {
      BdTileGrid.GridBaseProps gridBaseProps = this.computeGridBaseProps(forWidth);
      BdTileGrid tmpTileGrid = this.estimateTileGrid(gridBaseProps, true);
      double minHeight = null != tmpTileGrid ? tmpTileGrid.calcMinHeight() : 0.0;
      return this.snappedTopInset() + minHeight + this.snappedBottomInset();
   }

   @Override
   protected double computePrefWidth(double forHeight) {
      return this.computeMinWidth(forHeight);
   }

   @Override
   protected double computePrefHeight(double forWidth) {
      return this.computeMinHeight(forWidth);
   }

   public ReadOnlyDoubleProperty colsWidthProperty() {
      return this.colsWidthProperty;
   }

   @Override
   protected void layoutChildren() {
      BdTileGrid.GridBaseProps gridBaseProps = this.computeGridBaseProps(this.getWidth());
      this.tileGrid = this.estimateTileGrid(gridBaseProps, false);
      if (null != this.tileGrid) {
         this.colsWidthProperty.set(this.tileGrid.getColsWidth());
         this.tileGrid.layoutChildren(this.getAlignment(), this.getHeight());
      }
   }

   public enum WrappingConcept {
      FLOW,
      UNIFORM,
      COMPACT;
   }
}
