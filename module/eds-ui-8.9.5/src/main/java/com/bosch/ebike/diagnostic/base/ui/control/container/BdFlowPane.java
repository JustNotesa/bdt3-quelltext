package com.bosch.ebike.diagnostic.base.ui.control.container;

import java.util.ArrayList;
import java.util.List;
import javafx.css.CssMetaData;
import javafx.css.SimpleStyleableDoubleProperty;
import javafx.css.SimpleStyleableIntegerProperty;
import javafx.css.SimpleStyleableObjectProperty;
import javafx.css.Styleable;
import javafx.css.StyleableDoubleProperty;
import javafx.css.StyleableIntegerProperty;
import javafx.css.StyleableObjectProperty;
import javafx.css.StyleablePropertyFactory;
import javafx.geometry.HPos;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdFlowPane extends Pane {
   protected static final Logger LOGGER = LoggerFactory.getLogger(BdFlowPane.class);
   private static final StyleablePropertyFactory<BdFlowPane> propertyFactory = new StyleablePropertyFactory<>(Pane.getClassCssMetaData());
   protected static final Pos DEFAULT_ALIGNMENT = Pos.TOP_LEFT;
   private static final CssMetaData<BdFlowPane, Pos> alignmentCssMetaData = propertyFactory.createEnumCssMetaData(
      Pos.class, "-fx-alignment", s -> s.alignmentProperty
   );
   private final StyleableObjectProperty<Pos> alignmentProperty = new SimpleStyleableObjectProperty<>(
      alignmentCssMetaData, this, "alignmentProperty", DEFAULT_ALIGNMENT
   );
   protected static final int DEFAULT_MAX_COLUMNS = Integer.MAX_VALUE;
   private static final CssMetaData<BdFlowPane, Number> maxColumnsCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-max-columns", s -> s.maxColumnsProperty
   );
   private final StyleableIntegerProperty maxColumnsProperty = new SimpleStyleableIntegerProperty(
      maxColumnsCssMetaData, this, "maxColumnsProperty", Integer.MAX_VALUE
   );
   protected static final double DEFAULT_MIN_HOR_SPACING = 0.0;
   private static final CssMetaData<BdFlowPane, Number> minHorSpacingCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-min-hor-spacing", s -> s.minHorSpacingProperty
   );
   private final StyleableDoubleProperty minHorSpacingProperty = new SimpleStyleableDoubleProperty(minHorSpacingCssMetaData, this, "minHorSpacingProperty", 0.0);
   protected static final double DEFAULT_MAX_HOR_SPACING = Double.MAX_VALUE;
   private static final CssMetaData<BdFlowPane, Number> maxHorSpacingCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-max-hor-spacing", s -> s.maxHorSpacingProperty
   );
   private final StyleableDoubleProperty maxHorSpacingProperty = new SimpleStyleableDoubleProperty(
      maxHorSpacingCssMetaData, this, "maxHorSpacingProperty", Double.MAX_VALUE
   );
   protected static final double DEFAULT_VER_BUNDLE_SPACING = 0.0;
   private static final CssMetaData<BdFlowPane, Number> verBundleSpacingCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-ver-bundle-spacing", s -> s.verBundleSpacingProperty
   );
   private final StyleableDoubleProperty verBundleSpacingProperty = new SimpleStyleableDoubleProperty(
      verBundleSpacingCssMetaData, this, "verBundleSpacingProperty", 0.0
   );
   protected static final double DEFAULT_VER_DETAIL_SPACING = 0.0;
   private static final CssMetaData<BdFlowPane, Number> verDetailSpacingCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-ver-detail-spacing", s -> s.verDetailSpacingProperty
   );
   private final StyleableDoubleProperty verDetailSpacingProperty = new SimpleStyleableDoubleProperty(
      verDetailSpacingCssMetaData, this, "verDetailSpacingProperty", 0.0
   );
   protected static final double DEFAULT_MIN_COL_WIDTH = -1.0;
   private static final CssMetaData<BdFlowPane, Number> minColWidthCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-min-col-width", s -> s.minColWidthProperty
   );
   private final StyleableDoubleProperty minColWidthProperty = new SimpleStyleableDoubleProperty(minColWidthCssMetaData, this, "minColWidthProperty", -1.0);
   protected static final double DEFAULT_MAX_COL_WIDTH = -1.0;
   private static final CssMetaData<BdFlowPane, Number> maxColWidthCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-max-col-width", s -> s.maxColWidthProperty
   );
   private final StyleableDoubleProperty maxColWidthProperty = new SimpleStyleableDoubleProperty(maxColWidthCssMetaData, this, "maxColWidthProperty", -1.0);
   protected static final double DEFAULT_MIN_ROW_HEIGHT = -1.0;
   private static final CssMetaData<BdFlowPane, Number> minRowHeightCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-min-row-height", s -> s.minRowHeightProperty
   );
   private final StyleableDoubleProperty minRowHeightProperty = new SimpleStyleableDoubleProperty(minRowHeightCssMetaData, this, "minRowHeightProperty", -1.0);
   protected List<Runnable> postLayoutActions = new ArrayList<>();

   public BdFlowPane() {
      this.alignmentProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.maxColumnsProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.minHorSpacingProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.maxHorSpacingProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.verBundleSpacingProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.verDetailSpacingProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.minColWidthProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.maxColWidthProperty().addListener((obs, prev, curr) -> this.requestLayout());
      this.minRowHeightProperty().addListener((obs, prev, curr) -> this.requestLayout());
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

   public final StyleableIntegerProperty maxColumnsProperty() {
      return this.maxColumnsProperty;
   }

   public final void setMaxColumns(int maxColumns) {
      this.maxColumnsProperty.set(maxColumns);
   }

   public final int getMaxColumns() {
      return this.maxColumnsProperty.get();
   }

   public final StyleableDoubleProperty minHorSpacingProperty() {
      return this.minHorSpacingProperty;
   }

   public final void setMinHorSpacing(double minHorSpacing) {
      this.minHorSpacingProperty.set(minHorSpacing);
   }

   public final double getMinHorSpacing() {
      return this.minHorSpacingProperty.get();
   }

   public final StyleableDoubleProperty maxHorSpacingProperty() {
      return this.maxHorSpacingProperty;
   }

   public final void setMaxHorSpacing(double maxHorSpacing) {
      this.maxHorSpacingProperty.set(maxHorSpacing);
   }

   public final double getMaxHorSpacing() {
      return this.maxHorSpacingProperty.get();
   }

   public final StyleableDoubleProperty verBundleSpacingProperty() {
      return this.verBundleSpacingProperty;
   }

   public final void setVerBundleSpacing(double verBundleSpacing) {
      this.verBundleSpacingProperty.set(verBundleSpacing);
   }

   public final double getVerBundleSpacing() {
      return this.verBundleSpacingProperty.get();
   }

   public final StyleableDoubleProperty verDetailSpacingProperty() {
      return this.verDetailSpacingProperty;
   }

   public final void setVerDetailSpacing(double verDetailsSpacing) {
      this.verDetailSpacingProperty.set(verDetailsSpacing);
   }

   public final double getVerDetailSpacing() {
      return this.verDetailSpacingProperty.get();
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

   public void addPostLayoutAction(Runnable postLayoutAction) {
      this.postLayoutActions.add(postLayoutAction);
   }

   public void removePostLayoutAction(Runnable postLayoutAction) {
      this.postLayoutActions.remove(postLayoutAction);
   }

   public static void setBundleId(Node childNode, int bundleId) {
      BdBundleGrid.setBundleId(childNode, bundleId);
   }

   public static int getBundleId(Node childNode) {
      return BdBundleGrid.getBundleId(childNode);
   }

   public static boolean inSameBundle(Node node1, Node node2) {
      return getBundleId(node1) == getBundleId(node2);
   }

   @Override
   public Orientation getContentBias() {
      return Orientation.HORIZONTAL;
   }

   protected int calcMaxCols(double minColWidth, double width) {
      double colArea = width - this.snappedRightInset() - this.snappedLeftInset();
      return Math.min((int)Math.floor((colArea + this.getMinHorSpacing()) / (minColWidth + this.getMinHorSpacing())), this.getMaxColumns());
   }

   protected double calcColWidth(double computedMinColWidth, double width, int cols) {
      double colWidth = 0.0;
      if (0 < cols) {
         double maxColsArea = width - this.snappedRightInset() - this.snappedLeftInset();
         colWidth = (maxColsArea + this.getMinHorSpacing()) / cols - this.getMinHorSpacing();
         if (-1.0 != this.getMaxColWidth()) {
            colWidth = Math.min(colWidth, this.getMaxColWidth());
         }

         if (-1.0 != this.getMinColWidth()) {
            colWidth = Math.max(this.getMinColWidth(), colWidth);
         }

         colWidth = Math.max(colWidth, computedMinColWidth);
      }

      return colWidth;
   }

   protected double calcHorSpacing(double width, int cols, double colWidth) {
      double horSpacing = 0.0;
      if (1 < cols) {
         double maxColsArea = width - this.snappedRightInset() - this.snappedLeftInset();
         horSpacing = (maxColsArea - colWidth * cols) / (cols - 1);
         horSpacing = Math.min(horSpacing, this.getMaxHorSpacing());
         if (horSpacing < this.getMinHorSpacing()) {
            LOGGER.debug("CAUTION: estimated hor spacing is smaller than the configured minimum");
            horSpacing = this.getMinHorSpacing();
         }
      }

      return horSpacing;
   }

   protected double calcGridMinHeight(List<List<Node>> grid, double colWidth) {
      double height = 0.0;

      for (List<Node> colNodes : grid) {
         double colHeight = 0.0;
         Node prevNode = null;

         for (int idx = 0; idx < colNodes.size(); idx++) {
            Node node = colNodes.get(idx);
            double nodeHeight = node.minHeight(colWidth);
            colHeight += nodeHeight;
            if (0 < idx) {
               colHeight += !inSameBundle(prevNode, node) ? this.getVerBundleSpacing() : this.getVerDetailSpacing();
            }

            prevNode = node;
         }

         if (height < colHeight) {
            height = colHeight;
         }
      }

      return height;
   }

   protected double computeMinColWidth() {
      Double minColWidth = null;
      if (-1.0 != this.getMinColWidth()) {
         minColWidth = this.getMinColWidth();
      }

      for (Node childNode : this.getManagedChildren()) {
         if (Orientation.VERTICAL != childNode.getContentBias()) {
            double colMinWidth = childNode.minWidth(-1.0);
            minColWidth = null != minColWidth ? Math.max(minColWidth, colMinWidth) : colMinWidth;
         } else {
            LOGGER.debug("CAUTION: adding this child should have thrown an exception");
         }
      }

      return null != minColWidth ? minColWidth : 0.0;
   }

   @Override
   protected double computeMinWidth(double forHeight) {
      return this.snappedLeftInset() + this.computeMinColWidth() + this.snappedRightInset();
   }

   @Override
   protected double computeMinHeight(double forWidth) {
      double minColWidth = this.computeMinColWidth();
      int maxCols = this.calcMaxCols(minColWidth, forWidth);
      List<List<Node>> grid = this.estimateLayoutGrid(maxCols, this.getManagedChildren());
      int cols = grid.size();
      double colWidth = this.calcColWidth(minColWidth, forWidth, cols);
      double gridMinHeight = this.calcGridMinHeight(grid, colWidth);
      return this.snappedTopInset() + gridMinHeight + this.snappedBottomInset();
   }

   @Override
   protected double computePrefWidth(double forHeight) {
      return this.computeMinWidth(forHeight);
   }

   @Override
   protected double computePrefHeight(double forWidth) {
      return this.computeMinHeight(forWidth);
   }

   List<List<Node>> estimateLayoutGrid(int maxCols, List<Node> nodes) {
      BdBundleGrid bundleGrid = new BdBundleGrid(this.getChildren(), maxCols);
      return bundleGrid.get();
   }

   @Override
   protected void layoutChildren() {
      synchronized (this) {
         double width = this.getWidth();
         double minColWidth = this.computeMinColWidth();
         int maxCols = this.calcMaxCols(minColWidth, width);
         List<List<Node>> grid = this.estimateLayoutGrid(maxCols, this.getManagedChildren());
         int cols = grid.size();
         double colWidth = this.calcColWidth(minColWidth, width, cols);
         double horSpacing = this.calcHorSpacing(width, cols, colWidth);
         double colsWidth = (colWidth + horSpacing) * cols - horSpacing;
         double posX = this.calcPosX(width, colsWidth);
         double startPosY = this.calcStartPosY(grid, colWidth);

         for (List<Node> colNodes : grid) {
            double posY = startPosY;

            for (int idx = 0; idx < colNodes.size(); idx++) {
               Node node = colNodes.get(idx);
               double nodeHeight = this.getNodeHeight(colWidth, node);
               node.resizeRelocate(posX, posY, colWidth, nodeHeight);
               posY += nodeHeight;
               posY = this.getPosY(colNodes, posY, idx);
            }

            posX += colWidth + horSpacing;
         }

         this.postLayoutActions.forEach(Runnable::run);
      }
   }

   private double getPosY(List<Node> colNodes, double posY, int idx) {
      if (idx + 1 < colNodes.size()) {
         if (!inSameBundle(colNodes.get(idx), colNodes.get(idx + 1))) {
            posY += this.getVerBundleSpacing();
         } else {
            posY += this.getVerDetailSpacing();
         }
      }

      return posY;
   }

   private double getNodeHeight(double colWidth, Node node) {
      double nodeHeight;
      if (node instanceof Region) {
         nodeHeight = node.prefHeight(colWidth);
      } else {
         nodeHeight = node.minHeight(colWidth);
      }

      return nodeHeight;
   }

   private double calcStartPosY(List<List<Node>> grid, double colWidth) {
      double startPosY = this.snappedTopInset();
      if (VPos.CENTER == this.getAlignment().getVpos()) {
         double gridMinHeight = this.calcGridMinHeight(grid, colWidth);
         startPosY = (this.getHeight() - gridMinHeight) * 0.5;
      } else if (VPos.BOTTOM == this.getAlignment().getVpos()) {
         double gridMinHeight = this.calcGridMinHeight(grid, colWidth);
         startPosY = this.getHeight() - this.snappedBottomInset() - gridMinHeight;
      }

      return startPosY;
   }

   private double calcPosX(double width, double colsWidth) {
      double posX = this.snappedLeftInset();
      if (HPos.CENTER == this.getAlignment().getHpos()) {
         posX = (width - colsWidth) * 0.5;
      } else if (HPos.RIGHT == this.getAlignment().getHpos()) {
         posX = width - this.snappedRightInset() - colsWidth;
      }

      return posX;
   }
}
