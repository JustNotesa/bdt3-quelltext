package com.bosch.ebike.diagnostic.base.ui.control.contextmenu;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.font.BdFontI18n;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ListChangeListener.Change;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;

public class BdContextMenu extends ContextMenu implements ControlBase {
   private final ObjectProperty<BdBackgroundType> backgroundProperty = new SimpleObjectProperty<>(BdBackgroundType.PRIMARY);
   private final BooleanProperty emptyProperty = new SimpleBooleanProperty(true);

   public BdContextMenu() {
      this.initialize();
      Runnable updateEmptyProperty = () -> this.emptyProperty.set(this.getItems().stream().noneMatch(MenuItem::isVisible));
      ListenerHandle.<MenuItem>createReadableFor(
            this.getItems(),
            addedItem -> ListenerHandle.createReadableFor(addedItem.visibleProperty(), updateEmptyProperty)
               .readAndSubscribeUntilObjectRemoved(this.getItems(), addedItem),
            removedItem -> updateEmptyProperty.run()
         )
         .readAndSubscribe();
   }

   public BdContextMenu(BdBackgroundType backgroundType) {
      this();
      this.backgroundProperty.set(backgroundType);
   }

   private void initialize() {
      this.getStyleClass().addAll("bd-context-menu", BdFontI18n.getStyleClass());
      this.bindBackgroundPropertyWithItems();
      ListenerHandle.<Boolean>createReadableFor(this.focusedProperty(), focused -> {
         if (this.isShowing() && !focused) {
            Platform.runLater(this::requestFocus);
         }
      }).subscribe();
      ListenerHandle.<Boolean>createReadableFor(this.showingProperty(), showing -> {
         if (this.isShowing() && !this.isFocused()) {
            Platform.runLater(this::requestFocus);
         }
      }).subscribe();
   }

   private void bindBackgroundPropertyWithItems() {
      this.getItems().addListener(this::onItemListChanged);
      this.backgroundProperty.addListener((observable, oldValue, newValue) -> this.onBackgroundPropertyChanged(oldValue, newValue));
   }

   private void onItemListChanged(Change<? extends MenuItem> change) {
      while (change.next()) {
         change.getAddedSubList().stream().forEach(item -> item.getStyleClass().add(this.backgroundProperty.get().getStyleClass()));
         change.getRemoved().stream().forEach(item -> item.getStyleClass().remove(this.backgroundProperty.get().getStyleClass()));
      }
   }

   private void onBackgroundPropertyChanged(BdBackgroundType oldValue, BdBackgroundType newValue) {
      this.getItems().stream().forEach(item -> item.getStyleClass().remove(oldValue.getStyleClass()));
      this.getItems().stream().forEach(item -> item.getStyleClass().add(newValue.getStyleClass()));
   }

   @Override
   public ObjectProperty<BdBackgroundType> backgroundTypeProperty() {
      return this.backgroundProperty;
   }

   @Override
   public void setBackgroundType(BdBackgroundType backgroundType) {
      this.backgroundProperty.set(backgroundType);
   }

   @Override
   public BdBackgroundType getBackgroundType() {
      return this.backgroundProperty.get();
   }

   public ReadOnlyBooleanProperty emptyProperty() {
      return this.emptyProperty;
   }
}
