package com.bosch.ebike.diagnostic.base.ui.control.container.helper;

import com.bosch.ebike.diagnostic.base.ui.control.container.BdTilesPane;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdTileGrid {
   protected static final Logger LOGGER = LoggerFactory.getLogger(BdTileGrid.class);
   private int cols;
   private double colWidth;
   private double colsWidth;
   private double minRowsHeight;
   private List<List<Node>> grid;
   private List<Double> minRowHeights;
   private BdTileGrid.GridBaseProps baseProps;

   public int getRows() {
      return this.minRowHeights.size();
   }

   public double calcMinHeight() {
      return this.baseProps.insets.getTop() + this.minRowsHeight + this.baseProps.insets.getBottom();
   }

   public BdTileGrid(BdTileGrid.GridBaseProps baseProps, int cols, List<Node> tileNodes) {
      this.baseProps = baseProps;
      this.cols = cols;
      this.colWidth = baseProps.calcColWidth(cols);
      this.colsWidth = (this.colWidth + baseProps.hgap) * cols - baseProps.hgap;
      this.grid = new ArrayList<>();
      if (0 < cols) {
         this.addToGrid(this.grid, tileNodes);
      }

      this.minRowsHeight = 0.0;
      this.minRowHeights = new ArrayList<>();

      for (List<Node> rowTileNodes : this.grid) {
         double maxMinTileHeight = baseProps.minRowHeight;

         for (Node rowTileNode : rowTileNodes) {
            int colspan = BdTilesPane.getColumnSpan(rowTileNode);
            double tileWidth = (this.colWidth + baseProps.hgap) * colspan - baseProps.hgap;
            maxMinTileHeight = Math.max(maxMinTileHeight, rowTileNode.minHeight(tileWidth));
         }

         this.minRowHeights.add(maxMinTileHeight);
         this.minRowsHeight += maxMinTileHeight;
      }

      int rows = this.grid.size();
      if (0 < rows) {
         this.minRowsHeight = this.minRowsHeight + (rows - 1) * baseProps.vgap;
      }
   }

   public void layoutChildren(Pos alignment, double height) {
      double x = this.baseProps.insets.getLeft();
      if (HPos.CENTER == alignment.getHpos()) {
         x = (this.baseProps.maxGridWidth - this.colsWidth) * 0.5;
      } else if (HPos.RIGHT == alignment.getHpos()) {
         x = this.baseProps.maxGridWidth - this.baseProps.insets.getRight() - this.colsWidth;
      }

      double rowsHeight = 0.0;
      List<Double> rowHeights = this.minRowHeights;

      for (double rowHeight : rowHeights) {
         rowsHeight += rowHeight;
      }

      int rows = this.grid.size();
      if (0 < rows) {
         rowsHeight += (rows - 1) * this.baseProps.vgap;
      }

      double y = this.baseProps.insets.getTop();
      if (VPos.CENTER == alignment.getVpos()) {
         y = (height - rowsHeight) * 0.5;
      } else if (VPos.BOTTOM == alignment.getVpos()) {
         y = height - this.baseProps.insets.getBottom() - rowsHeight;
      }

      double posY = y;

      for (int rowIdx = 0; rowIdx < this.grid.size(); rowIdx++) {
         double posX = x;
         double rowHeight = rowHeights.get(rowIdx);

         for (Node rowTileNode : this.grid.get(rowIdx)) {
            int colspan = BdTilesPane.getColumnSpan(rowTileNode);
            double tileWidth = (this.colWidth + this.baseProps.hgap) * colspan - this.baseProps.hgap;
            rowTileNode.resizeRelocate(posX, posY, tileWidth, rowHeight);
            posX += tileWidth + this.baseProps.hgap;
         }

         posY += rowHeight + this.baseProps.vgap;
      }
   }

   void addToGrid(List<List<Node>> grid, List<Node> tileNodes) {
      for (Node tileNode : tileNodes) {
         this.addToGrid(grid, tileNode);
      }
   }

   void addToGrid(List<List<Node>> grid, Node tileNode) {
      for (List<Node> rowTileNodes : grid) {
         int emptyCols = this.cols - this.coveredCols(rowTileNodes);
         int colspan = BdTilesPane.getColumnSpan(tileNode);
         if (colspan <= emptyCols) {
            rowTileNodes.add(tileNode);
            return;
         }

         if (0 < emptyCols) {
            List<Node> removedTiles = this.removeLatestTilesToFreeColspan(rowTileNodes, emptyCols, colspan);
            if (0 < removedTiles.size()) {
               rowTileNodes.add(tileNode);
               this.addToGrid(grid, removedTiles);
               return;
            }
         }
      }

      List<Node> row = new ArrayList<>();
      row.add(tileNode);
      grid.add(row);
   }

   int coveredCols(List<Node> tileNodes) {
      int coveredCols = 0;

      for (Node tileNode : tileNodes) {
         coveredCols += BdTilesPane.getColumnSpan(tileNode);
      }

      return coveredCols;
   }

   List<Node> removeLatestTilesToFreeColspan(List<Node> tileNodes, int emptyCols, int requiredColspan) {
      int freedCols = 0;
      int colsToFree = requiredColspan - emptyCols;
      List<Node> replacedTiles = new ArrayList<>();
      ListIterator<Node> reverseIter = tileNodes.listIterator(tileNodes.size());

      while (reverseIter.hasPrevious()) {
         Node tileNode = reverseIter.previous();
         int colspan = BdTilesPane.getColumnSpan(tileNode);
         if (colspan < requiredColspan && freedCols + colspan <= colsToFree) {
            replacedTiles.add(tileNode);
            freedCols += colspan;
         }

         if (freedCols == colsToFree) {
            tileNodes.removeAll(replacedTiles);
            Collections.reverse(replacedTiles);
            return replacedTiles;
         }
      }

      return new ArrayList<>();
   }

   public double getColsWidth() {
      return this.colsWidth;
   }

   public static class GridBaseProps {
      private double maxGridWidth;
      private Insets insets;
      private double hgap;
      private double vgap;
      private double minColWidth;
      private double maxColWidth;
      private double minRowHeight;

      public GridBaseProps(double maxGridWidth, Insets insets, double hgap, double vgap, double minColWidth, double maxColWidth, double minRowHeight) {
         this.maxGridWidth = maxGridWidth;
         this.insets = insets;
         this.hgap = hgap;
         this.vgap = vgap;
         this.minColWidth = minColWidth;
         this.maxColWidth = maxColWidth;
         this.minRowHeight = minRowHeight;
      }

      public int calcMaxCols() {
         double colArea = this.maxGridWidth - this.insets.getRight() - this.insets.getLeft();
         return (int)Math.floor((colArea + this.hgap) / (this.minColWidth + this.hgap));
      }

      public double calcMinWidth() {
         return this.insets.getLeft() + this.minColWidth + this.insets.getRight();
      }

      public double calcColWidth(int cols) {
         double maxColArea = this.maxGridWidth - this.insets.getRight() - this.insets.getLeft();
         double colWidth = (maxColArea + this.hgap) / cols - this.hgap;
         return Math.max(this.minColWidth, Math.min(colWidth, this.maxColWidth));
      }
   }
}
