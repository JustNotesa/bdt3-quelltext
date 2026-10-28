package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.contextmenu.BdContextMenu;
import com.bosch.ebike.diagnostic.base.ui.control.contextmenu.BdContextMenuItem;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.BrandItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeCellActions;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.FilterItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.FolderItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ReleaseSetItem;
import com.bosch.ebike.diagnostic.bdp.ui.popup.provider.ErrorDialogPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationDragboard;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.ObjectBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.css.PseudoClass;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Bounds;
import javafx.scene.AccessibleAction;
import javafx.scene.Cursor;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TreeCell;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.HBox;

public class ConfigurationTreeCell extends TreeCell<ConfigurationTreeItem> implements ConfigurationTreeCellActions {
   private static final String CONFIGURATION_TREE_CELL_ELEMENT = "configuration-tree-cell--element";
   protected final ConfigurationTreeViewTexts translation;
   protected final ErrorDialogPopup.DeleteBrandErrorTexts deleteBrandErrorTexts;
   protected BdIconView arrowIcon = new BdIconView();
   protected BdIconView typeIcon = new BdIconView();
   protected BdLabel nameLabel = new BdLabel();
   protected BdLabelText nameEditField = new BdLabelText();
   protected final ObjectProperty<ConfigurationTreeCell.ItemType> itemTypeProperty = new SimpleObjectProperty<>(null);
   protected final BooleanProperty renameModeProperty = new SimpleBooleanProperty(false);
   protected final BooleanProperty clippedProperty = new SimpleBooleanProperty(false);
   protected final BooleanProperty leafProperty = new SimpleBooleanProperty(false);
   protected final BdContextMenu menu = new BdContextMenu();
   protected final BdTooltip pastingDisabledTooltip = new BdTooltip();
   protected final BdContextMenuItem renameMenuItem = new BdContextMenuItem();
   protected final BdContextMenuItem copyMenuItem = new BdContextMenuItem();
   protected final BdContextMenuItem cutMenuItem = new BdContextMenuItem();
   protected final BdContextMenuItem pasteMenuItem = new BdContextMenuItem();
   protected final BdContextMenuItem exportMenuItem = new BdContextMenuItem();
   protected final BdContextMenuItem propertiesMenuItem = new BdContextMenuItem();
   protected final BdContextMenuItem deleteMenuItem = new BdContextMenuItem();
   protected final BdContextMenuItem releaseForProductionMenuItem = new BdContextMenuItem();
   protected final BdContextMenuItem retractFromProductionMenuItem = new BdContextMenuItem();
   protected final BdContextMenuItem newFolderItem = new BdContextMenuItem();
   protected final BooleanProperty hasVisibleMenuItems = new SimpleBooleanProperty(false);
   protected static final PseudoClass RENAMING = PseudoClass.getPseudoClass("renaming");
   protected static final PseudoClass CLIPPED = PseudoClass.getPseudoClass("clipped");
   protected static final PseudoClass LEAF = PseudoClass.getPseudoClass("leaf");
   protected boolean wasSelectedWhenMousePressed = false;
   private final BooleanProperty treeViewAdaptable = new SimpleBooleanProperty(false);
   private final BooleanProperty clipboardEmpty = new SimpleBooleanProperty(false);
   private final ObjectProperty<TreeItem<ConfigurationTreeItem>> treeViewSelectedItem = new SimpleObjectProperty<>(null);
   private final BooleanBinding cellIsValid = this.treeViewProperty().isNotNull().and(this.treeItemProperty().isNotNull()).and(this.itemProperty().isNotNull());
   private final BooleanBinding cellIsValidAndClipboardIsNotEmpty = this.cellIsValid.and(this.clipboardEmpty.not());
   private final BooleanProperty newFolderFeatureVisible = new SimpleBooleanProperty(false);
   private final BooleanBinding selfIsAdaptable = this.itemTypeProperty
      .isEqualTo(ConfigurationTreeCell.ItemType.BRAND)
      .or(this.itemTypeProperty.isEqualTo(ConfigurationTreeCell.ItemType.RELEASE_SET))
      .or(this.itemTypeProperty.isEqualTo(ConfigurationTreeCell.ItemType.FOLDER))
      .and(this.treeViewAdaptable);
   private final BooleanBinding enableContextMenu = this.emptyProperty()
      .not()
      .and(this.selfIsAdaptable)
      .and(this.renameModeProperty.not())
      .and(this.hasVisibleMenuItems);
   private final ObjectBinding<BdContextMenu> contextMenuOrNull = Bindings.when(this.enableContextMenu).then(this.menu).otherwise((BdContextMenu)null);

   public ConfigurationTreeCell(ConfigurationTreeViewTexts translation, ErrorDialogPopup.DeleteBrandErrorTexts deleteBrandErrorTexts) {
      this.translation = translation;
      this.deleteBrandErrorTexts = deleteBrandErrorTexts;
      this.composeMenu();
      this.composeMenuItems();
      this.composeLayout();
      this.configureLayoutInteraction();
      this.configureRenamingBehavior();
      this.evaluateProperties();
      this.configureReactions();
      this.treeViewProperty().addListener((obs, ov, nv) -> this.onTreeViewChanged((TreeView<ConfigurationTreeItem>)nv));
      this.itemProperty().addListener((obs, ov, nv) -> this.onItemChanged(ov, nv));
   }

   private void onTreeViewChanged(TreeView<ConfigurationTreeItem> newValue) {
      if (newValue instanceof ConfigurationTreeView configurationTreeView) {
         this.setDisclosureNode(null);
         this.treeViewAdaptable.bind(configurationTreeView.adaptableProperty());
         this.clipboardEmpty.bind(((ConfigurationTreeView)newValue).getClipboard().emptyProperty());
         this.treeViewSelectedItem.bind(newValue.getSelectionModel().selectedItemProperty());
      } else {
         this.treeViewAdaptable.unbind();
         this.treeViewAdaptable.set(false);
         this.clipboardEmpty.unbind();
         this.clipboardEmpty.set(false);
         this.treeViewSelectedItem.unbind();
         this.treeViewSelectedItem.set(null);
      }
   }

   private void onItemChanged(ConfigurationTreeItem oldValue, ConfigurationTreeItem newValue) {
      if (oldValue != null) {
         oldValue.setCellActions(null);
      }

      if (newValue != null) {
         newValue.setCellActions(this);
         this.setId(newValue.toNodeId());
         this.nameLabel.textProperty().bind(newValue.nameProperty());
         this.clippedProperty.bind(newValue.cutProperty());
      } else {
         this.setId("");
         this.nameLabel.textProperty().unbind();
         this.nameLabel.textProperty().set("");
         this.clippedProperty.unbind();
         this.clippedProperty.set(false);
      }

      TreeItem<ConfigurationTreeItem> selectedTreeItem = this.getTreeView().getSelectionModel().getSelectedItem();
      this.setRenameMode(newValue != null && newValue.isRenameMode() && selectedTreeItem != null && selectedTreeItem.getValue() == newValue);
   }

   protected void composeMenu() {
      ListenerHandle.createReadableFor(this.itemTypeProperty, this::updateMenuComposition).subscribe();
      ListenerHandle.createReadableFor(this.newFolderFeatureVisible, this::updateMenuComposition).subscribe();
      this.contextMenuProperty().bind(this.contextMenuOrNull);
   }

   private void computeAndSetHasVisibleMenuItems() {
      synchronized (this) {
         List<MenuItem> visibleMenuItems = this.menu.getItems().stream().filter(MenuItem::isVisible).toList();
         this.hasVisibleMenuItems.set(!visibleMenuItems.isEmpty());
      }
   }

   private synchronized void updateMenuComposition() {
      // REKONSTRUIERT aus Bytecode: ConfigurationTreeCell.updateMenuComposition
      // $SwitchMap: BRAND=1, RELEASE_SET=2, FOLDER=3, FILTER=4
      this.menu.getItems().clear();
      ConfigurationTreeCell.ItemType itemType = this.itemTypeProperty.get();
      if (itemType == ConfigurationTreeCell.ItemType.BRAND) {
         this.menu.getItems().add(this.deleteMenuItem);
      } else if (itemType == ConfigurationTreeCell.ItemType.RELEASE_SET) {
         this.menu.getItems().add(this.pasteMenuItem);
         this.menu.getItems().add(this.exportMenuItem);
         this.menu.getItems().add(this.retractFromProductionMenuItem);
         this.menu.getItems().add(this.releaseForProductionMenuItem);
         this.menu.getItems().add(this.propertiesMenuItem);
         if (this.newFolderFeatureVisible.get()) {
            this.menu.getItems().add(this.newFolderItem);
         }

         this.menu.getItems().add(this.deleteMenuItem);
      } else if (itemType == ConfigurationTreeCell.ItemType.FOLDER) {
         this.menu.getItems().add(this.renameMenuItem);
         this.menu.getItems().add(this.copyMenuItem);
         this.menu.getItems().add(this.cutMenuItem);
         this.menu.getItems().add(this.pasteMenuItem);
         this.menu.getItems().add(this.exportMenuItem);
         this.menu.getItems().add(this.retractFromProductionMenuItem);
         this.menu.getItems().add(this.releaseForProductionMenuItem);
         if (this.newFolderFeatureVisible.get()) {
            this.menu.getItems().add(this.newFolderItem);
         }

         this.menu.getItems().add(this.deleteMenuItem);
      }

      this.computeAndSetHasVisibleMenuItems();
   }

   protected EventHandler<ActionEvent> wrapIfCellIsValid(BiConsumer<ConfigurationTreeView, TreeItem<ConfigurationTreeItem>> action) {
      return e -> {
         TreeView<ConfigurationTreeItem> tv = this.getTreeView();
         TreeItem<ConfigurationTreeItem> ti = this.getTreeItem();
         ConfigurationTreeItem i = this.getItem();
         if (tv instanceof ConfigurationTreeView configurationTreeView && ti != null && i != null) {
            action.accept(configurationTreeView, ti);
         }
      };
   }

   protected void composeMenuItems() {
      this.composeMenuItem(this.renameMenuItem, "RENAME", BdIcon.DOCUMENT_EDIT, this.translation.renameItem());
      this.composeMenuItem(this.copyMenuItem, "COPY", BdIcon.DOCUMENT_COPY, this.translation.copyItem());
      this.composeMenuItem(this.cutMenuItem, "CUT", BdIcon.SCISSORS, this.translation.cutItem());
      this.composeMenuItem(this.pasteMenuItem, "PASTE", BdIcon.CLIPBOARD, this.translation.pasteItem());
      this.composeMenuItem(this.exportMenuItem, "EXPORT", BdIcon.EXPORT, this.translation.exportItem());
      this.composeMenuItem(this.propertiesMenuItem, "PROPERTIES", BdIcon.ALERT_INFO, this.translation.propertiesItem());
      this.composeMenuItem(this.deleteMenuItem, "DELETE", BdIcon.DELETE, this.translation.deleteItem());
      this.composeMenuItem(this.releaseForProductionMenuItem, "RELEASE", BdIcon.WATCH_ON, this.translation.releaseForProductionItem());
      this.composeMenuItem(this.retractFromProductionMenuItem, "RETRACT", BdIcon.WATCH_OFF_DISABLED_LIGHT, this.translation.retractFromProductionItem());
      this.composeMenuItem(this.newFolderItem, "NEWFOLDER", BdIcon.FOLDER, this.translation.newFolder());
      this.renameMenuItem.setOnAction(this.wrapIfCellIsValid((tv, ti) -> this.setRenameMode(true)));
      this.copyMenuItem.setOnAction(this.wrapIfCellIsValid(ConfigurationTreeView::copyToClipboard));
      this.cutMenuItem.setOnAction(this.wrapIfCellIsValid(ConfigurationTreeView::cutToClipboard));
      this.exportMenuItem.setOnAction(this.wrapIfCellIsValid(ConfigurationTreeView::exportItem));
      this.propertiesMenuItem.setOnAction(this.wrapIfCellIsValid(ConfigurationTreeView::showProperties));
      this.deleteMenuItem.setOnAction(this.wrapIfCellIsValid(ConfigurationTreeView::deleteItem));
      this.releaseForProductionMenuItem.setOnAction(this.wrapIfCellIsValid(ConfigurationTreeView::releaseForProduction));
      this.retractFromProductionMenuItem.setOnAction(this.wrapIfCellIsValid(ConfigurationTreeView::retractFromProduction));
      this.newFolderItem.setOnAction(this.wrapIfCellIsValid(ConfigurationTreeView::addNewFolder));
      this.pasteMenuItem.setOnAction(this.wrapIfCellIsValid((tv, ti) -> {
         if (!tv.isClipboardEmpty()) {
            tv.pasteClipboardContentAsyncAndShowPopup(ti);
         }
      }));
      this.renameMenuItem.visibleProperty().bind(this.cellIsValid);
      this.copyMenuItem.visibleProperty().bind(this.cellIsValid);
      this.cutMenuItem.visibleProperty().bind(this.cellIsValid);
      this.exportMenuItem.visibleProperty().bind(this.cellIsValid);
      this.propertiesMenuItem.visibleProperty().bind(this.cellIsValid);
      this.deleteMenuItem.visibleProperty().bind(this.cellIsValid);
      this.releaseForProductionMenuItem.visibleProperty().bind(this.cellIsValid);
      this.retractFromProductionMenuItem.visibleProperty().bind(this.cellIsValid);
      this.newFolderItem.visibleProperty().bind(this.cellIsValid);
      this.pasteMenuItem.visibleProperty().bind(this.cellIsValidAndClipboardIsNotEmpty);
      this.deleteMenuItem
         .disableProperty()
         .bind(
            Bindings.createBooleanBinding(
               () -> this.itemProperty().get() instanceof BrandItem brandItem && !brandItem.getReleaseSetItemsCopy().isEmpty(), this.itemProperty()
            )
         );
      this.deleteMenuItem
         .tooltipTextProperty()
         .bind(
            Bindings.createStringBinding(
               () -> this.itemProperty().get() instanceof BrandItem brandItem && !brandItem.getReleaseSetItemsCopy().isEmpty()
                  ? this.deleteBrandErrorTexts.description().get()
                  : null,
               this.itemProperty()
            )
         );
   }

   protected void composeMenuItem(BdContextMenuItem menuItem, String id, BdIcon icon, StringExpression textExpression) {
      menuItem.setId(id);
      menuItem.setIcon(icon);
      menuItem.labelTextProperty().bind(textExpression);
      ListenerHandle.createReadableFor(menuItem.visibleProperty(), this::computeAndSetHasVisibleMenuItems).subscribe();
   }

   protected void composeLayout() {
      this.getStyleClass().add("configuration-tree-cell");
      HBox hBox = new HBox();
      hBox.getStyleClass().add("configuration-tree-cell--elements");
      this.arrowIcon.getStyleClass().add("configuration-tree-cell--element");
      this.arrowIcon.getStyleClass().add("configuration-tree-cell--arrow-icon");
      this.arrowIcon.visibleProperty().bind(this.arrowIcon.iconProperty().isNotNull());
      this.arrowIcon.managedProperty().bind(this.arrowIcon.visibleProperty());
      hBox.getChildren().add(this.arrowIcon);
      this.typeIcon.getStyleClass().add("configuration-tree-cell--element");
      this.typeIcon.getStyleClass().add("configuration-tree-cell--type-icon");
      this.typeIcon.visibleProperty().bind(this.typeIcon.iconProperty().isNotNull());
      this.typeIcon.managedProperty().bind(this.typeIcon.visibleProperty());
      hBox.getChildren().add(this.typeIcon);
      this.nameLabel.getStyleClass().add("configuration-tree-cell--element");
      this.nameLabel.getStyleClass().add("configuration-tree-cell--label");
      this.nameLabel.visibleProperty().bind(this.nameEditField.visibleProperty().not());
      this.nameLabel.managedProperty().bind(this.nameLabel.visibleProperty());
      this.nameLabel.setMaxLines(1);
      hBox.getChildren().add(this.nameLabel);
      this.nameEditField.setVisible(false);
      this.nameEditField.getStyleClass().add("configuration-tree-cell--element");
      this.nameEditField.getStyleClass().add("configuration-tree-cell--edit-field");
      this.nameEditField.managedProperty().bind(this.nameEditField.visibleProperty());
      hBox.getChildren().add(this.nameEditField);
      this.setGraphic(hBox);
   }

   protected void configureLayoutInteraction() {
      this.arrowIcon.addEventHandler(MouseEvent.MOUSE_RELEASED, mouseEvent -> {
         ConfigurationTreeItem item = this.getItem();
         if (null != item) {
            item.setExpanded(!item.isExpanded());
         }
      });
   }

   protected void configureReactions() {
      ListenerHandle.<ConfigurationTreeCell.ItemType>createFor(this.itemTypeProperty, (prevItemType, currItemType) -> {
         if (prevItemType != null) {
            this.pseudoClassStateChanged(prevItemType.getPseudoClass(), false);
         }

         if (currItemType != null) {
            this.pseudoClassStateChanged(currItemType.getPseudoClass(), true);
         }
      }).subscribe();
      ListenerHandle.<Boolean>createReadableFor(this.clippedProperty, clipped -> this.pseudoClassStateChanged(CLIPPED, clipped)).subscribe();
      ListenerHandle.<Boolean>createReadableFor(this.leafProperty, leaf -> this.pseudoClassStateChanged(LEAF, leaf)).subscribe();
   }

   protected void configureRenamingBehavior() {
      this.addNameLabelEventListener();
      ListenerHandle.<Boolean>createReadableFor(this.renameModeProperty(), () -> {
         boolean inRenameMode = this.renameModeProperty().get();
         this.pseudoClassStateChanged(RENAMING, inRenameMode);
      }).subscribe();
      this.renameModeProperty().addListener((obs, ov, nv) -> this.showOrHideNameEditFieldAndSetFocus(ov));
      this.visibleProperty().addListener((obs, ov, nv) -> this.showOrHideNameEditFieldAndSetFocus(this.renameModeProperty().get()));
      ListenerHandle.<TreeItem<ConfigurationTreeItem>>createReadableFor(this.treeViewSelectedItem, nv -> {
         if (this.getTreeItem() != nv) {
            this.setRenameMode(false);
         }
      }).readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(this.nameEditField.focusedProperty(), focused -> {
         if (null != this.getItem()) {
            this.startStopRenaming(focused);
         }
      }).subscribe();
      this.nameEditField.setOnKeyReleased(keyEvent -> {
         if (keyEvent.getCode() == KeyCode.ENTER) {
            this.setRenameMode(false);
         }

         if (keyEvent.getCode() == KeyCode.ESCAPE) {
            this.nameEditField.textProperty().set(null);
            this.setRenameMode(false);
         }
      });
   }

   private void showOrHideNameEditFieldAndSetFocus(Boolean oldRenameMode) {
      boolean inRenameMode = this.renameModeProperty().get();
      boolean isVisible = this.visibleProperty().get();
      if (Boolean.TRUE.equals(oldRenameMode) || !inRenameMode || isVisible) {
         if (inRenameMode) {
            this.nameEditField.setVisible(true);
            this.nameEditField.requestFocus();
            this.nameEditField.getTextField().selectAll();
         } else {
            if (this.nameEditField.isFocused()) {
               this.getTreeView().requestFocus();
            }

            this.nameEditField.setVisible(false);
         }
      }
   }

   private void startStopRenaming(Boolean start) {
      String currentName = this.getItem().getName();
      if (Boolean.TRUE.equals(start)) {
         this.nameEditField.textProperty().set(currentName);
      } else {
         String requestedName = this.nameEditField.textProperty().get();
         if (requestedName != null && !requestedName.isBlank() && !Objects.equals(requestedName, currentName)) {
            List<TreeItem<ConfigurationTreeItem>> neighbourItemsOfSameName = this.getTreeItem()
               .getParent()
               .getChildren()
               .stream()
               .filter(i -> i != this.getTreeItem() && i.getValue().getName().equals(requestedName.trim()))
               .toList();
            this.doRenameIfValid(requestedName, neighbourItemsOfSameName);
         }

         this.setRenameMode(false);
      }
   }

   private void doRenameIfValid(String requestedName, List<TreeItem<ConfigurationTreeItem>> neighbourItemsOfSameName) {
      if (neighbourItemsOfSameName.isEmpty() && !requestedName.contains("/")) {
         if (this.getTreeView() instanceof ConfigurationTreeView configurationTreeView) {
            configurationTreeView.renameAsyncAndShowPopup(this.getTreeItem(), requestedName);
         } else {
            this.getItem().setName(this.nameEditField.textProperty().get());
         }
      }
   }

   private void addNameLabelEventListener() {
      this.nameLabel.addEventFilter(MouseEvent.MOUSE_PRESSED, event -> {
         if (MouseButton.PRIMARY == event.getButton() && event.getClickCount() == 1) {
            TreeItem<ConfigurationTreeItem> selectedTreeItem = this.getTreeView().getSelectionModel().getSelectedItem();
            this.wasSelectedWhenMousePressed = selectedTreeItem != null && Objects.equals(selectedTreeItem, this.getTreeItem());
         }
      });
      this.nameLabel
         .addEventHandler(
            MouseEvent.MOUSE_RELEASED,
            event -> {
               if (this.itemTypeProperty.get() == ConfigurationTreeCell.ItemType.FOLDER
                  && MouseButton.PRIMARY == event.getButton()
                  && this.wasSelectedWhenMousePressed
                  && event.getClickCount() == 1) {
                  this.setRenameMode(true);
               }
            }
         );
   }

   private void updateItemType(ConfigurationTreeItem treeItem) {
      ConfigurationTreeCell.ItemType itemType = null;
      if (treeItem instanceof FilterItem) {
         itemType = ConfigurationTreeCell.ItemType.FILTER;
      } else if (treeItem instanceof BrandItem) {
         itemType = ConfigurationTreeCell.ItemType.BRAND;
      } else if (treeItem instanceof ReleaseSetItem) {
         itemType = ConfigurationTreeCell.ItemType.RELEASE_SET;
      } else if (treeItem instanceof FolderItem) {
         itemType = ConfigurationTreeCell.ItemType.FOLDER;
      }

      this.itemTypeProperty.set(itemType);
   }

   private void evaluateProperties() {
      ListenerHandle.createReadableFor(this.itemProperty(), this::updateItemType).readAndSubscribe();
      this.setEditable(false);
      this.editableProperty().addListener((obs, prev, curr) -> {
         throw new RuntimeException("Please do use adaptable property instead");
      });
      Runnable updateLeaf = () -> this.leafProperty.set(null != this.getTreeItem() && this.getTreeItem().isLeaf());
      ListenerHandle.createReadableFor(this.treeItemProperty(), TreeItem::leafProperty, updateLeaf).readAndSubscribe();
   }

   @Override
   public BooleanBinding adaptableProperty() {
      return this.selfIsAdaptable;
   }

   public BooleanProperty clippedProperty() {
      return this.clippedProperty;
   }

   @Override
   public ReadOnlyBooleanProperty renameModeProperty() {
      return this.renameModeProperty;
   }

   @Override
   public boolean setRenameMode(boolean value) {
      ConfigurationTreeItem item = this.getItem();
      if (item != null) {
         item.setRenameMode(value);
      }

      if (value && !this.selfIsAdaptable.get()) {
         return false;
      }

      this.renameModeProperty.set(value);
      return true;
   }

   @Override
   public ReadOnlyBooleanProperty contextMenuShowingProperty() {
      return this.menu.showingProperty();
   }

   @Override
   public boolean showContextMenu(boolean value) {
      boolean performed = false;
      ContextMenu contextMenu = this.getContextMenu();
      if (contextMenu != null) {
         if (!value) {
            contextMenu.hide();
         } else {
            Bounds itemBoundsInScreen = this.localToScreen(this.nameLabel.getBoundsInParent());
            contextMenu.show(this, itemBoundsInScreen.getMinX(), itemBoundsInScreen.getCenterY());
         }

         performed = true;
      }

      return performed;
   }

   private void configureDragDropCompatibility() {
      this.setOnDragOver(event -> {
         if (event.getDragboard().hasString() && this.getItem() instanceof FolderItem) {
            event.acceptTransferModes(TransferMode.ANY);
         }

         event.consume();
      });
      this.setOnDragEntered(event -> {
         this.executeAccessibleAction(AccessibleAction.EXPAND);
         this.setCursor(Cursor.DEFAULT);
      });
      this.setOnDragDropped(event -> {
         ConfigurationDragboard dragboard = ConfigurationDragboard.getConfigurationDragboard();
         List<ProductionConfiguration> droppedConfigurations = dragboard.getItems("ExpandableItems");
         if (droppedConfigurations != null) {
            switch (event.getAcceptedTransferMode()) {
               case COPY:
                  ((ConfigurationTreeView)this.getTreeView()).copyConfigurationsAsyncAndShowPopup(this.getTreeItem(), droppedConfigurations);
                  break;
               case MOVE:
                  ((ConfigurationTreeView)this.getTreeView()).moveConfigurationsAsyncAndShowPopup(droppedConfigurations, this.getTreeItem());
            }
         }

         dragboard.onDroppedEvent().setValue(this.getItem());
         dragboard.clearClipboard();
         event.setDropCompleted(true);
         event.consume();
      });
   }

   public boolean isNewFolderFeatureVisible() {
      return this.newFolderFeatureVisible.get();
   }

   public BooleanProperty newFolderFeatureVisibleProperty() {
      return this.newFolderFeatureVisible;
   }

   public void setNewFolderFeatureVisible(boolean newFolderFeatureVisible) {
      this.newFolderFeatureVisible.set(newFolderFeatureVisible);
   }

   protected void updateItem(ConfigurationTreeItem item, boolean empty) {
      super.updateItem(item, empty);
   }

   enum ItemType {
      FILTER("filter"),
      BRAND("brand"),
      RELEASE_SET("release-set"),
      FOLDER("folder");

      private final PseudoClass pseudoClass;

      ItemType(String pseudoClassName) {
         this.pseudoClass = PseudoClass.getPseudoClass(pseudoClassName);
      }

      public PseudoClass getPseudoClass() {
         return this.pseudoClass;
      }
   }
}
