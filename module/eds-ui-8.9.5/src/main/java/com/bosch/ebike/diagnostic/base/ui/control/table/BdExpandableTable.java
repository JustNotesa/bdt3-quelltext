package com.bosch.ebike.diagnostic.base.ui.control.table;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLayout;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.event.EventHandler;
import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import kotlin.Pair;

public class BdExpandableTable<T> extends BdTable<T> {
   public static final String BD_EXPANDABLE_TABLE_ROW = "bdExpandableTableRow";
   private static final String TOGGLE_TABLE_DETAILS_COLUMN = "toggleTableDetailsColumn";
   public static final PseudoClass PSEUDO_CLASS_EXPANDED = PseudoClass.getPseudoClass("expanded");
   public static final PseudoClass PSEUDO_CLASS_CLICKABLE = PseudoClass.getPseudoClass("clickable");
   public static final PseudoClass PSEUDO_CLASS_NO_ROW_HOVER = PseudoClass.getPseudoClass("no_row_hover");
   protected TableColumn<T, BdExpandableTable.ExpansionData> expandActionColumn;
   protected Map<T, BdExpandableTable.ExpansionData> expansionDataMap = new HashMap<>();
   protected Consumer<T> removeExpansionData = this.expansionDataMap::remove;
   private final Consumer<ObservableList<T>> manageExpansionData = currItems -> {
      this.expansionDataMap.clear();
      if (currItems != null) {
         ListenerHandle.createWeakReadableFor(currItems, null, this.removeExpansionData).subscribeUntilChangeOf(this.itemsProperty());
      }
   };
   protected final BooleanProperty singleRowExpansionOnly = new SimpleBooleanProperty(true);
   protected Runnable secondaryClickAction = null;
   protected Runnable doubleClickAction = null;
   protected final DoubleProperty verticalScrollBarWidth = new SimpleDoubleProperty(0.0);
   protected final BooleanProperty compensateVerticalScrollBarWidth = new SimpleBooleanProperty();
   Runnable refreshLater = this::refreshLater;

   public void showExpandActionColumn(boolean show) {
      this.expandActionColumn.setVisible(show);
   }

   protected BdExpandableTable.ExpansionData getExpansionData(T item) {
      return item != null ? this.expansionDataMap.computeIfAbsent(item, ignore -> new BdExpandableTable.ExpansionData()) : null;
   }

   protected List<T> getExpandedItems() {
      return this.expansionDataMap.entrySet().stream().filter(entry -> entry.getValue().expandedProperty.get()).map(Entry::getKey).toList();
   }

   public BooleanProperty compensateVerticalScrollBarWidth() {
      return this.compensateVerticalScrollBarWidth;
   }

   public static double compensateVerticalScrollBarWidth(double availableWidth, double verticalScrollBarWidth) {
      return availableWidth - verticalScrollBarWidth - 2.0;
   }

   public BdExpandableTable() {
      this.expandActionColumn = this.createExpandActionColumn();
      this.getColumns().add(this.expandActionColumn);
      this.addKeyListener();
      this.addFocusListener();
      this.addExpansionDataCleaner();
      ListenerHandle.createWeakReadableFor(this.itemsProperty(), this.refreshLater).subscribe();
   }

   public void setExpansionNodeSupplier(T item, Supplier<Node> supplier) {
      this.getExpansionData(item).setExpansionNodeSupplier(supplier);
   }

   public BooleanProperty singleRowExpansionOnlyProperty() {
      return this.singleRowExpansionOnly;
   }

   public void setSecondaryClickAction(Runnable action) {
      this.secondaryClickAction = action;
   }

   public void setDoubleClickAction(Runnable action) {
      this.doubleClickAction = action;
   }

   private void addFocusListener() {
      this.focusedProperty()
         .addListener(
            (observable, oldValue, newValue) -> {
               if (Boolean.TRUE.equals(newValue)
                  && this.getSelectionModel().getSelectedItems().isEmpty()
                  && this.getSelectionModel().getSelectedItem() == null
                  && !this.getItems().isEmpty()) {
                  this.getSelectionModel().select(0);
               }
            }
         );
   }

   private void addExpansionDataCleaner() {
      ListenerHandle.createWeakReadableFor(this.itemsProperty(), this.manageExpansionData).readAndSubscribe();
   }

   private TableColumn<T, BdExpandableTable.ExpansionData> createExpandActionColumn() {
      TableColumn<T, BdExpandableTable.ExpansionData> actionColumn = new TableColumn<>();
      actionColumn.setId("toggleTableDetailsColumn");
      getHeaderLabel(actionColumn);
      actionColumn.setCellFactory(
         createIconCellFactory(
            null,
            (cell, icon, expansionData) -> {
               cell.pseudoClassStateChanged(PSEUDO_CLASS_CLICKABLE, false);
               icon.setId("toggleTableDetails" + cell.getIndex());
               icon.iconProperty().unbind();
               Runnable cleanupAction = null;
               ArrayList<Object> objectsToBeHeldInMemory = new ArrayList<>();
               if (expansionData != null) {
                  icon.iconProperty().bind(expansionData.expansionIconProperty);
                  EventHandler<MouseEvent> consumeEvent = event -> {
                     if (null != expansionData) {
                        event.consume();
                     }
                  };
                  EventHandler<MouseEvent> toggleExpandEvent = event -> {
                     if (null != expansionData) {
                        expansionData.toggleExpanded();
                        event.consume();
                     }
                  };
                  cell.addEventFilter(MouseEvent.MOUSE_PRESSED, consumeEvent);
                  cell.addEventFilter(MouseEvent.MOUSE_RELEASED, consumeEvent);
                  cell.addEventFilter(MouseEvent.MOUSE_CLICKED, toggleExpandEvent);
                  Consumer<Boolean> hoverChangeListener = hovered -> BdListenerUtils.onceValueNotNull(
                     cell.parentProperty(), row -> row.pseudoClassStateChanged(PSEUDO_CLASS_NO_ROW_HOVER, hovered)
                  );
                  Consumer<Boolean> listener = expandable -> {
                     cell.pseudoClassStateChanged(PSEUDO_CLASS_CLICKABLE, expandable);
                     if (Boolean.TRUE.equals(expandable)) {
                        ListenerHandle.createWeakReadableFor(cell.hoverProperty(), hoverChangeListener).readAndSubscribe();
                     }
                  };
                  ListenerHandle.createReadableFor(expansionData.expandableProperty(), listener).readAndSubscribe();
                  objectsToBeHeldInMemory.add(hoverChangeListener);
                  objectsToBeHeldInMemory.add(listener);
                  cleanupAction = () -> {
                     cell.removeEventFilter(MouseEvent.MOUSE_PRESSED, consumeEvent);
                     cell.removeEventFilter(MouseEvent.MOUSE_RELEASED, consumeEvent);
                     cell.removeEventFilter(MouseEvent.MOUSE_CLICKED, toggleExpandEvent);
                  };
               } else {
                  icon.iconProperty().set(null);
               }

               return new Pair<>(cleanupAction, objectsToBeHeldInMemory);
            }
         )
      );
      actionColumn.setCellValueFactory(cellData -> Bindings.createObjectBinding(() -> this.getExpansionData(cellData.getValue())));
      actionColumn.setReorderable(false);
      actionColumn.setResizable(false);
      actionColumn.setSortable(false);
      ReadOnlyDoubleProperty actionColumnMinWidth = this.evaluatedColumnMinWidthProperty(actionColumn);
      actionColumn.minWidthProperty().bind(actionColumnMinWidth);
      actionColumn.prefWidthProperty().bind(actionColumnMinWidth);
      actionColumn.maxWidthProperty().bind(actionColumnMinWidth);
      return actionColumn;
   }

   @Override
   protected BdTableRow<T> createTableRow() {
      return new BdExpandableTable.BdExpandableTableRow();
   }

   private void addKeyListener() {
      this.addEventHandler(KeyEvent.KEY_RELEASED, event -> {
         if (event.getCode() == KeyCode.SPACE) {
            T selected = null;
            if (this.getSelectionModel().getSelectionMode() == SelectionMode.SINGLE) {
               selected = this.getSelectionModel().getSelectedItem();
            } else if (!this.getSelectionModel().getSelectedItems().isEmpty() && this.getSelectionModel().getSelectedItems().size() < 2) {
               selected = (T)this.getSelectionModel().getSelectedItems().get(0);
            }

            if (selected != null) {
               this.getExpansionData(selected).toggleExpanded();
            }

            event.consume();
         }
      });
   }

   public class BdExpandableTableRow extends BdTableRow<T> {
      private final ObjectProperty<Node> expansionNodeProperty = new SimpleObjectProperty<>();
      private final Consumer<T> handleExpansionNodes = item -> {
         this.expansionNodeProperty.unbind();
         if (item != null) {
            BdExpandableTable.ExpansionData expansionData = BdExpandableTable.this.getExpansionData(item);
            if (expansionData != null) {
               this.expansionNodeProperty.bind(expansionData.expansionNodeProperty);
            }
         }

         if (!this.expansionNodeProperty.isBound()) {
            this.expansionNodeProperty.set(null);
         }
      };
      private final BooleanBinding expandedProperty = this.expansionNodeProperty.isNotNull();

      public BooleanBinding expandedProperty() {
         return this.expandedProperty;
      }

      public Node getExpansionNode() {
         return this.expansionNodeProperty.get();
      }

      public BdExpandableTableRow() {
         this.addOnMouseClickedHandler();
         ListenerHandle.<Boolean>createReadableFor(this.expandedProperty, expanded -> {
            this.pseudoClassStateChanged(BdExpandableTable.PSEUDO_CLASS_EXPANDED, expanded);
            if (Boolean.TRUE.equals(expanded) && BdExpandableTable.this.singleRowExpansionOnly.get()) {
               BdExpandableTable.this.getExpandedItems().forEach(item -> {
                  if (item != this.itemProperty().get()) {
                     BdExpandableTable.this.getExpansionData((T)item).setExpanded(false);
                  }
               });
            }
         }).subscribe();
         ListenerHandle.<Node>createFor(this.expansionNodeProperty, (oldExpansionNode, newExpansionNode) -> {
            if (oldExpansionNode != null) {
               this.getChildren().remove(oldExpansionNode);
            }

            if (newExpansionNode != null) {
               newExpansionNode.setManaged(false);
               this.getChildren().add(this.getChildren().size(), newExpansionNode);
               ListenerHandle.<Boolean>createReadableFor(((Parent)newExpansionNode).needsLayoutProperty(), expansionNeedsLayout -> {
                  if (Boolean.TRUE.equals(expansionNeedsLayout) && !this.isNeedsLayout()) {
                     this.updateLayout();
                  }
               }).readAndSubscribeUntilChangeOf(this.expansionNodeProperty);
               BdExpandableTable.this.addPostLayoutAction(() -> {
                  if (this.getLayoutY() < 0.0) {
                     BdExpandableTable.this.scrollTo(this.getIndex());
                  }
               }, ControlLayout.Frequency.ONCE);
            }

            this.updateLayout();
         }).subscribe();
         ListenerHandle.createWeakReadableFor(this.itemProperty(), this.handleExpansionNodes).subscribe();
         ListenerHandle.<Number>createReadableFor(this.indexProperty(), index -> this.setId("bdExpandableTableRow" + index)).readAndSubscribe();
      }

      private void updateLayout() {
         BdExpandableTable.this.addPostLayoutAction(() -> {
            this.requestLayout();
            if (this.getParent() != null) {
               this.getParent().requestLayout();
               if (this.getParent().getParent() != null) {
                  this.getParent().getParent().requestLayout();
               }
            }
         }, ControlLayout.Frequency.ONCE);
      }

      private void addOnMouseClickedHandler() {
         this.setOnMouseClicked(e -> {
            switch (e.getButton()) {
               case PRIMARY:
                  if (e.getClickCount() == 2 && BdExpandableTable.this.doubleClickAction != null) {
                     BdExpandableTable.this.doubleClickAction.run();
                  }
                  break;
               case SECONDARY:
                  if (BdExpandableTable.this.secondaryClickAction != null) {
                     BdExpandableTable.this.secondaryClickAction.run();
                  }
            }
         });
      }

      protected double compensateVerticalScrollBarWidth(double availableWidth) {
         double compensatedWidth = availableWidth;
         if (BdExpandableTable.this.compensateVerticalScrollBarWidth.get()) {
            ScrollBar scrollBar = TableViewLayout.getScrollBar(this.getTableView(), Orientation.VERTICAL);
            if (scrollBar != null) {
               if (BdExpandableTable.this.verticalScrollBarWidth.get() < scrollBar.getWidth()) {
                  BdExpandableTable.this.verticalScrollBarWidth.set(scrollBar.getWidth());
               }

               compensatedWidth = BdExpandableTable.compensateVerticalScrollBarWidth(compensatedWidth, BdExpandableTable.this.verticalScrollBarWidth.get());
               if (scrollBar.isVisible()) {
                  compensatedWidth += scrollBar.getWidth();
               }
            }
         }

         return compensatedWidth;
      }

      @Override
      protected double computeMinHeight(double forWidth) {
         double minHeight = super.computeMinHeight(forWidth);
         Node expansionNode = this.expansionNodeProperty.get();
         if (expansionNode != null) {
            double availableWidth = this.compensateVerticalScrollBarWidth(forWidth - this.snappedLeftInset() - this.snappedRightInset());
            double minExpansionNodeHeight = expansionNode.minHeight(availableWidth);
            minHeight += minExpansionNodeHeight;
         }

         return minHeight;
      }

      @Override
      protected void layoutChildren() {
         super.layoutChildren();
         Node expansionNode = this.expansionNodeProperty.get();
         if (null != expansionNode) {
            double availableWidth = this.compensateVerticalScrollBarWidth(this.getWidth() - this.snappedLeftInset() - this.snappedRightInset());
            double availableHeight = this.getHeight() - super.computeMinHeight(this.getWidth()) - this.snappedTopInset() - this.snappedBottomInset();
            double offsetY = this.getHeight() - this.snappedBottomInset() - availableHeight;
            expansionNode.resizeRelocate(this.snappedLeftInset(), offsetY, availableWidth, availableHeight);
         }
      }
   }

   protected static class ExpansionData {
      protected final ObjectProperty<Supplier<Node>> expansionNodeSupplierProperty = new SimpleObjectProperty<>();
      protected final ObjectProperty<Node> expansionNodeCacheProperty = new SimpleObjectProperty<>();
      protected final ObjectProperty<Node> expansionNodeProperty = new SimpleObjectProperty<>();
      protected final ObjectProperty<BdIcon> expansionIconProperty = new SimpleObjectProperty<>();
      protected final BooleanProperty expandableProperty = new SimpleBooleanProperty();
      protected final BooleanProperty expandedProperty = new SimpleBooleanProperty();
      private final Runnable updateExpansionIcon = () -> {
         if (this.expandableProperty.get()) {
            this.expansionIconProperty.set(this.expandedProperty.get() ? BdIcon.DOWN : BdIcon.FORWARD_RIGHT);
         } else {
            this.expansionIconProperty.set(null);
         }
      };

      public ExpansionData() {
         ListenerHandle.<Supplier<Node>>createReadableFor(this.expansionNodeSupplierProperty, expansionNodeSupplier -> {
            this.expansionNodeCacheProperty.set(null);
            this.expansionNodeProperty.set(null);
            this.expandableProperty.set(expansionNodeSupplier != null);
         }).subscribe();
         ListenerHandle.<Node>createReadableFor(this.expansionNodeProperty, expansionNode -> this.expandedProperty.set(expansionNode != null)).subscribe();
         ListenerHandle.createWeakReadableFor(this.expandedProperty(), this.updateExpansionIcon).subscribe();
         ListenerHandle.createWeakReadableFor(this.expandableProperty(), this.updateExpansionIcon).subscribe();
         this.updateExpansionIcon.run();
      }

      public ObjectProperty<Supplier<Node>> expansionNodeSupplierProperty() {
         return this.expansionNodeSupplierProperty;
      }

      public void setExpansionNodeSupplier(Supplier<Node> supplier) {
         this.expansionNodeSupplierProperty().set(supplier);
      }

      public ReadOnlyObjectProperty<Node> expansionNodeProperty() {
         return this.expansionNodeProperty;
      }

      public ReadOnlyBooleanProperty expandableProperty() {
         return this.expandableProperty;
      }

      public ReadOnlyBooleanProperty expandedProperty() {
         return this.expandedProperty;
      }

      public void setExpanded(boolean expanded) {
         Node expandedNode = null;
         if (expanded) {
            if (this.expansionNodeCacheProperty.get() == null && this.expansionNodeSupplierProperty().get() != null) {
               this.expansionNodeCacheProperty.set(this.expansionNodeSupplierProperty().get().get());
            }

            expandedNode = this.expansionNodeCacheProperty.get();
         }

         this.expansionNodeProperty.set(expandedNode);
      }

      public void toggleExpanded() {
         this.setExpanded(!this.expandedProperty().get());
      }

      public ReadOnlyObjectProperty<BdIcon> expansionIconProperty() {
         return this.expansionIconProperty;
      }
   }
}
