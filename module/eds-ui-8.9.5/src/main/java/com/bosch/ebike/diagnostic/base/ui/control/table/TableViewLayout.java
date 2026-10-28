package com.bosch.ebike.diagnostic.base.ui.control.table;

import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.sun.javafx.collections.ObservableListWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import javafx.application.Platform;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;
import javafx.geometry.Orientation;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.IndexedCell;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.skin.NestedTableColumnHeader;
import javafx.scene.control.skin.TableColumnHeader;
import javafx.scene.control.skin.TableHeaderRow;
import javafx.scene.control.skin.VirtualFlow;
import javafx.scene.layout.GridPane;
import javafx.scene.shape.Rectangle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TableViewLayout {
   private static final Logger LOGGER = LoggerFactory.getLogger(TableViewLayout.class);
   private static final String NESTED_COLUMN_HEADER = ".nested-column-header";

   private TableViewLayout() {
   }

   public static void runLayoutSafe(TableView<?> tableView, Runnable runnable) {
      try {
         runnable.run();
      } catch (TableViewLayout.LayoutException e) {
         ReadOnlyObjectProperty<Scene> sceneProperty = tableView.sceneProperty();
         BdListenerUtils.onceValueNotNull(sceneProperty, scene -> {
            Runnable performPostLayoutPulse = () -> scene.addPostLayoutPulseListener(new Runnable() {
               @Override
               public void run() {
                  scene.removePostLayoutPulseListener(this);

                  try {
                     runnable.run();
                  } catch (Exception ex) {
                     TableViewLayout.LOGGER.error("detected layout issue ", ex);
                  }
               }
            });
            if (tableView.isNeedsLayout()) {
               if (Platform.isFxApplicationThread()) {
                  performPostLayoutPulse.run();
               } else {
                  Platform.runLater(performPostLayoutPulse);
               }
            } else {
               try {
                  runnable.run();
               } catch (Exception ex) {
                  LOGGER.error("layout issue detected ", ex);
               }
            }
         });
      }
   }

   public static void refreshLayout(TableView<?> tableView) {
      Platform.runLater(() -> {
         try {
            for (TableRow<?> row : getTableRows(tableView)) {
               row.requestLayout();
            }

            for (TableColumnHeader columnHeader : relevantColumnHeaders(tableView)) {
               columnHeader.requestLayout();
            }
         } catch (TableViewLayout.LayoutException e) {
            LOGGER.error("Refresh of Table not possible ", e);
         }
      });
   }

   public static TableHeaderRow getTableHeaderRow(TableView<?> tableView) throws TableViewLayout.LayoutException {
      Node tableHeaderRowNode = tableView.lookup(".column-header-background");
      if (tableHeaderRowNode instanceof TableHeaderRow) {
         return (TableHeaderRow)tableHeaderRowNode;
      }

      logTableView(tableView);
      throw new TableViewLayout.LayoutException("unable to extract table header row");
   }

   public static NestedTableColumnHeader getNestedTableColumnHeader(TableView<?> tableView) throws TableViewLayout.LayoutException {
      Node nestedColumnHeaderNode = tableView.lookup(".nested-column-header");
      if (nestedColumnHeaderNode instanceof NestedTableColumnHeader) {
         return (NestedTableColumnHeader)nestedColumnHeaderNode;
      }

      logTableView(tableView);
      throw new TableViewLayout.LayoutException("unable to extract nested table column header");
   }

   public static <T> VirtualFlow<? extends IndexedCell<T>> getVirtualFlow(TableView<T> tableView) throws TableViewLayout.LayoutException {
      Node virtualFlowNode = tableView.lookup(".virtual-flow");
      if (virtualFlowNode instanceof VirtualFlow) {
         return (VirtualFlow<? extends IndexedCell<T>>)virtualFlowNode;
      }

      logTableView(tableView);
      throw new TableViewLayout.LayoutException("unable to extract virtual flow");
   }

   public static <T> List<TableRow<T>> getTableRows(TableView<T> tableView) throws TableViewLayout.LayoutException {
      return tableRowNodes(tableView);
   }

   public static <T> ObservableList<Node> tableRowNodes(TableView<T> tableView) throws TableViewLayout.LayoutException {
      Node sheet = tableView.lookup(".sheet");
      if (sheet instanceof Group) {
         return ((Group)sheet).getChildrenUnmodifiable();
      } else {
         throw new TableViewLayout.LayoutException("unable to extract table rows");
      }
   }

   public static <T> List<TableRow<T>> getIrrelevantRows(TableView<T> tableView) throws TableViewLayout.LayoutException {
      List<TableRow<T>> relevantRows = getRelevantRows(tableView);
      List<TableRow<T>> allRows = getTableRows(tableView);
      return allRows.stream().filter(it -> !relevantRows.contains(it)).collect(Collectors.toList());
   }

   public static <T> List<TableRow<T>> getRelevantRows(TableView<T> tableView) throws TableViewLayout.LayoutException {
      ArrayList<TableRow<T>> relevantRows = new ArrayList<>();
      VirtualFlow<? extends IndexedCell<T>> virtualFlow = getVirtualFlow(tableView);

      for (int i = 0; i < virtualFlow.getCellCount(); i++) {
         IndexedCell<T> cell = (IndexedCell<T>)virtualFlow.getCell(i);
         if (!cell.isEmpty()) {
            relevantRows.add((TableRow<T>)cell);
         }
      }

      return relevantRows;
   }

   public static <T> ObservableList<TableRow<T>> relevantRows(final TableView<T> tableView) throws TableViewLayout.LayoutException {
      return new ObservableListWrapper<TableRow<T>>(new ArrayList()) {
         final Consumer<Node> onRowNodeAdded;
         final Consumer<Node> onRowNodeRemoved;
         ObservableList<Node> rowNodes = null;

         {
            this.onRowNodeAdded = addedRowNode -> {
               TableRow<T> addedRow = (TableRow<T>)addedRowNode;
               if (this.rowNodes != null) {
                  WeakReference<<unrepresentable>> weakThis = new WeakReference<>(this);
                  WeakReference<TableRow<T>> weakRow = new WeakReference<>(addedRow);
                  ListenerHandle.<Boolean>createReadableFor(addedRow.emptyProperty(), empty -> {
                     TableRow<T> rowRef = weakRow.get();
                     var thisRef = (<unrepresentable>)weakThis.get();
                     if (thisRef != null && rowRef != null) {
                        if (empty) {
                           thisRef.remove(rowRef);
                        } else {
                           thisRef.add(rowRef);
                        }
                     }
                  }).readAndSubscribeUntilObjectRemoved(this.rowNodes, addedRowNode);
               }
            };
            this.onRowNodeRemoved = removedRowNode -> {
               TableRow<T> addedRow = (TableRow<T>)removedRowNode;
               this.remove(addedRow);
            };
            TableViewLayout.runLayoutSafe(tableView, () -> {
               this.rowNodes = TableViewLayout.tableRowNodes(tableView);
               ListenerHandle.createWeakReadableFor(this.rowNodes, this.onRowNodeAdded, this.onRowNodeRemoved).readAndSubscribe();
            });
         }
      };
   }

   public static <T> List<TableColumn<T, ?>> getRelevantColumns(TableView<T> tableView) {
      List<TableColumn<T, ?>> visibleCols = new ArrayList<>();

      for (TableColumn<T, ?> column : tableView.getColumns()) {
         if (column.isVisible()) {
            visibleCols.add(column);
         }
      }

      return visibleCols;
   }

   public static <T> ObservableList<TableColumn<T, ?>> relevantColumns(final TableView<T> tableView) {
      return new ObservableListWrapper<TableColumn<T, ?>>(new ArrayList()) {
         final Consumer<TableColumn<T, ?>> onColumnAdded = column -> {
            ObservableList<TableColumn<T, ?>> tableColumns = tableView.getColumns();
            WeakReference<<unrepresentable>> weakThis = new WeakReference<>(this);
            WeakReference<? extends TableColumn<T, ?>> weakColumn = new WeakReference<>(column);
            ListenerHandle.<Boolean>createReadableFor(column.visibleProperty(), visible -> {
               var thisRef = (<unrepresentable>)weakThis.get();
               TableColumn<T, ?> columnRef = (TableColumn<T, ?>)weakColumn.get();
               if (thisRef != null && columnRef != null) {
                  if (visible) {
                     thisRef.add(columnRef);
                  } else {
                     thisRef.remove(columnRef);
                  }
               }
            }).readAndSubscribeUntilObjectRemoved(tableColumns, column);
         };
         final Consumer<TableColumn<T, ?>> onColumnRemoved = this::remove;

         {
            ListenerHandle.createWeakReadableFor(tableView.getColumns(), this.onColumnAdded, this.onColumnRemoved).readAndSubscribe();
         }
      };
   }

   public static <T> List<TableColumnHeader> getRelevantColumnHeaders(TableView<T> tableView) throws TableViewLayout.LayoutException {
      Parent nestedColumnHeaderNode = (Parent)tableView.lookup(".nested-column-header");
      if (null == nestedColumnHeaderNode) {
         logTableView(tableView);
         throw new TableViewLayout.LayoutException("unable to extract relevant column headers");
      }

      ObservableList<Node> columnHeaderNodes = nestedColumnHeaderNode.getChildrenUnmodifiable();
      List<TableColumnHeader> relevantColumnHeaders = new ArrayList<>();

      for (Node columnHeaderNode : columnHeaderNodes) {
         if (columnHeaderNode instanceof TableColumnHeader && columnHeaderNode.getStyleClass().contains("table-column") && columnHeaderNode.isVisible()) {
            relevantColumnHeaders.add((TableColumnHeader)columnHeaderNode);
         }
      }

      return relevantColumnHeaders;
   }

   public static <T> ObservableList<TableColumnHeader> relevantColumnHeaders(TableView<T> tableView) throws TableViewLayout.LayoutException {
      final Parent nestedColumnHeaderNode = (Parent)tableView.lookup(".nested-column-header");
      if (null == nestedColumnHeaderNode) {
         logTableView(tableView);
         throw new TableViewLayout.LayoutException("unable to extract relevant column header");
      } else {
         return new ObservableListWrapper<TableColumnHeader>(new ArrayList()) {
            final Consumer<Node> onColumnHeaderNodeAdded;
            final Consumer<Node> onColumnHeaderNodeRemoved;

            {
               ObservableList<Node> columnHeaders = nestedColumnHeaderNode.getChildrenUnmodifiable();
               this.onColumnHeaderNodeAdded = addedColumnHeaderNode -> {
                  if (addedColumnHeaderNode instanceof TableColumnHeader && addedColumnHeaderNode.getStyleClass().contains("table-column")) {
                     WeakReference<<unrepresentable>> weakThis = new WeakReference<>(this);
                     ListenerHandle.<Boolean>createReadableFor(addedColumnHeaderNode.visibleProperty(), visible -> {
                        var thisRef = (<unrepresentable>)weakThis.get();
                        if (thisRef != null) {
                           if (visible) {
                              thisRef.add((TableColumnHeader)addedColumnHeaderNode);
                           } else {
                              thisRef.remove(addedColumnHeaderNode);
                           }
                        }
                     }).readAndSubscribeUntilObjectRemoved(columnHeaders, addedColumnHeaderNode);
                  }
               };
               this.onColumnHeaderNodeRemoved = this::remove;
               ListenerHandle.createWeakReadableFor(columnHeaders, this.onColumnHeaderNodeAdded, this.onColumnHeaderNodeRemoved).readAndSubscribe();
            }
         };
      }
   }

   public static <T> TableColumnHeader getColumnHeader(TableColumn<T, ?> column) {
      TableView<T> tableView = column.getTableView();
      Parent nestedColumnHeaderNode = (Parent)tableView.lookup(".nested-column-header");
      if (null != nestedColumnHeaderNode) {
         for (Node columnHeaderNode : nestedColumnHeaderNode.getChildrenUnmodifiable()) {
            if (columnHeaderNode instanceof TableColumnHeader columnHeader && Objects.equals(columnHeader.getTableColumn(), column)) {
               return columnHeader;
            }
         }
      }

      logTableView(tableView);
      throw new TableViewLayout.LayoutException("unable to extract column header");
   }

   public static <T> ReadOnlyObjectProperty<TableColumnHeader> columnHeaderProperty(TableColumn<T, ?> column) {
      final WeakReference<? extends TableColumn<T, ?>> weakColumn = new WeakReference<>(column);
      final Parent nestedColumnHeaderNode = (Parent)column.getTableView().lookup(".nested-column-header");
      if (null == nestedColumnHeaderNode) {
         throw new TableViewLayout.LayoutException("unable to extract nested column header");
      } else {
         return new SimpleObjectProperty<TableColumnHeader>() {
            {
               ListenerHandle.<Node>createReadableFor(nestedColumnHeaderNode.getChildrenUnmodifiable(), addedColumnHeaderNode -> {
                  if (addedColumnHeaderNode instanceof TableColumnHeader columnHeader && Objects.equals(columnHeader.getTableColumn(), weakColumn.get())) {
                     this.set(columnHeader);
                  }
               }, removedColumnHeaderNode -> {
                  if (removedColumnHeaderNode instanceof TableColumnHeader columnHeader && Objects.equals(columnHeader.getTableColumn(), weakColumn.get())) {
                     this.set(null);
                  }
               }).readAndSubscribe();
            }
         };
      }
   }

   public static Label getColumnHeaderLabel(TableColumnHeader columnHeader) throws TableViewLayout.LayoutException {
      return columnHeader.getChildrenUnmodifiable()
         .stream()
         .filter(Label.class::isInstance)
         .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
            if (1 < list.size()) {
               throw new TableViewLayout.LayoutException("unable to extract column header label");
            } else {
               return 1 == list.size() ? (Label)list.get(0) : null;
            }
         }));
   }

   public static ReadOnlyObjectProperty<Label> columnHeaderLabelProperty(final ReadOnlyObjectProperty<TableColumnHeader> columnHeaderProperty) throws TableViewLayout.LayoutException {
      return new SimpleObjectProperty<Label>() {
         {
            ListenerHandle.<TableColumnHeader>createReadableFor(
                  columnHeaderProperty, columnHeader -> this.set(columnHeader != null ? TableViewLayout.getColumnHeaderLabel(columnHeader) : null)
               )
               .readAndSubscribe();
         }
      };
   }

   public static <T> Node getColumnResizeNode(TableColumn<T, ?> column) throws TableViewLayout.LayoutException {
      NestedTableColumnHeader nestedColumnHeader = getNestedTableColumnHeader(column.getTableView());
      TableColumnHeader columnHeader = getColumnHeader(column);
      double columnRightX = columnHeader.getBoundsInParent().getMaxX();
      Rectangle closestRectangleOnRightHandSide = null;

      for (Node child : nestedColumnHeader.getChildrenUnmodifiable()) {
         if (child instanceof Rectangle) {
            if (closestRectangleOnRightHandSide != null) {
               double distX = child.getBoundsInParent().getMinX() - columnRightX;
               double currDistX = closestRectangleOnRightHandSide.getBoundsInParent().getMinX() - columnRightX;
               if (0.0 < distX && distX < currDistX) {
                  closestRectangleOnRightHandSide = (Rectangle)child;
               }
            } else {
               closestRectangleOnRightHandSide = (Rectangle)child;
            }
         }
      }

      if (closestRectangleOnRightHandSide != null) {
         return closestRectangleOnRightHandSide;
      } else {
         throw new TableViewLayout.LayoutException("unable to extract column resize node");
      }
   }

   public static <T> GridPane getColumnHeaderSortNode(TableColumn<T, ?> column) throws TableViewLayout.LayoutException {
      return getColumnHeaderSortNode(getColumnHeader(column));
   }

   public static GridPane getColumnHeaderSortNode(TableColumnHeader columnHeader) throws TableViewLayout.LayoutException {
      return columnHeader.getChildrenUnmodifiable()
         .stream()
         .filter(GridPane.class::isInstance)
         .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
            if (1 < list.size()) {
               throw new TableViewLayout.LayoutException("unable to extract column header sort node");
            } else {
               return 1 == list.size() ? (GridPane)list.get(0) : null;
            }
         }));
   }

   public static ReadOnlyObjectProperty<GridPane> columnHeaderSortNodeProperty(final ReadOnlyObjectProperty<TableColumnHeader> columnHeaderProperty) throws TableViewLayout.LayoutException {
      return new SimpleObjectProperty<GridPane>() {
         {
            ListenerHandle.<TableColumnHeader>createReadableFor(
                  columnHeaderProperty,
                  columnHeader -> {
                     if (columnHeader != null) {
                        ListenerHandle.<Node>createReadableFor(
                              columnHeader.getChildrenUnmodifiable(), () -> this.set(TableViewLayout.getColumnHeaderSortNode(columnHeader))
                           )
                           .readAndSubscribeUntilChangeOf(columnHeaderProperty);
                     } else {
                        this.set(null);
                     }
                  }
               )
               .readAndSubscribe();
         }
      };
   }

   public static <T> TableCell<T, ?> getTableCell(TableRow<T> row, TableColumn<T, ?> column) throws TableViewLayout.LayoutException {
      for (Node cell : row.getChildrenUnmodifiable()) {
         if (cell instanceof TableCell<T, ?> currCell && currCell.getTableColumn().equals(column)) {
            return currCell;
         }
      }

      throw new TableViewLayout.LayoutException("unable to extract table cell");
   }

   public static <T> ObjectProperty<TableCell<?, ?>> tableCellProperty(final TableRow<T> row, final TableColumn<T, ?> column) throws TableViewLayout.LayoutException {
      return new SimpleObjectProperty<TableCell<?, ?>>() {
         Runnable update = () -> {
            TableCell<?, ?> tableCell = null;

            for (Node cell : row.getChildrenUnmodifiable()) {
               if (cell instanceof TableCell<?, ?> currCell && currCell.getTableColumn().equals(column)) {
                  tableCell = currCell;
                  break;
               }
            }

            this.set(tableCell);
         };

         {
            ListenerHandle.createWeakReadableFor(row.getChildrenUnmodifiable(), this.update).readAndSubscribe();
         }
      };
   }

   public static <T> ScrollBar getScrollBar(TableView<T> tableView, Orientation orientation) throws TableViewLayout.LayoutException {
      return (ScrollBar)getVirtualFlow(tableView)
         .getChildrenUnmodifiable()
         .stream()
         .filter(child -> child instanceof ScrollBar && ((ScrollBar)child).getOrientation() == orientation)
         .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
            if (1 < list.size()) {
               logTableView(tableView);
               throw new TableViewLayout.LayoutException("unable to extract scroll bar");
            } else {
               return 1 == list.size() ? list.get(0) : null;
            }
         }));
   }

   public static <T> ObjectProperty<ScrollBar> scrollBarProperty(final TableView<T> tableView, final Orientation orientation) throws TableViewLayout.LayoutException {
      return new SimpleObjectProperty<ScrollBar>() {
         final Runnable update = () -> this.set(TableViewLayout.getScrollBar(tableView, orientation));

         {
            ListenerHandle.createWeakReadableFor(TableViewLayout.getVirtualFlow(tableView).getChildrenUnmodifiable(), this.update).readAndSubscribe();
         }
      };
   }

   public static <T> boolean isSorted(TableColumn<T, ?> column) throws TableViewLayout.LayoutException {
      TableView<T> tableView = column.getTableView();
      if (null != tableView) {
         return tableView.getSortOrder().contains(column);
      } else {
         throw new TableViewLayout.LayoutException("unable to extract sorted info");
      }
   }

   private static void logTableView(TableView<?> tableView) {
      StringBuilder logInfo = new StringBuilder("TABLE LAYOUT PROBLEM");
      logInfo.append("\n\ttableViewId: ")
         .append(null != tableView.getId() ? tableView.getId() : "unknown")
         .append("\n\thasScene: ")
         .append(null != tableView.getScene());
      if (tableView.getParent() != null) {
         logInfo.append("\n\tParents:");
         addParentToStringBuilder(tableView.getParent(), logInfo);
      }

      LOGGER.info(logInfo.toString());
   }

   private static void addParentToStringBuilder(Parent parent, StringBuilder stringBuilder) {
      if (parent != null) {
         stringBuilder.append(", ").append(parent.getId() != null ? parent.getId() : "?");
         addParentToStringBuilder(parent.getParent(), stringBuilder);
      }
   }

   public static class LayoutException extends RuntimeException {
      private static final long serialVersionUID = 4577890853065640626L;

      public LayoutException(String message) {
         super(message);
      }
   }
}
