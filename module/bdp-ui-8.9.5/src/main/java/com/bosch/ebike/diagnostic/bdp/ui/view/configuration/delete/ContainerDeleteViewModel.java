package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.delete;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.BrandItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ReleaseSetItem;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javax.inject.Inject;

public class ContainerDeleteViewModel implements BdViewModel {
   @Inject
   private BdPropertiesFactory propertiesFactory;
   private ContainerDeleteViewText textProperties;
   private final StringProperty titleText = new SimpleStringProperty();
   private final StringProperty confirmText = new SimpleStringProperty();
   private final StringProperty warningText = new SimpleStringProperty();
   private final StringProperty itemText = new SimpleStringProperty();
   private final BdButtonProperty exportButtonProperty = new BdButtonProperty();
   private final BdButtonProperty deleteButtonProperty = new BdButtonProperty();
   private final BdButtonProperty cancelButtonProperty = new BdButtonProperty();
   private final BdButtonProperty closeButtonProperty = new BdButtonProperty();
   private final ObjectProperty<Runnable> exportAction = new SimpleObjectProperty<>();
   private final ObjectProperty<ConfigurationTreeItem> itemToDelete = new SimpleObjectProperty<>();
   private final BooleanProperty brandItemBooleanProperty = new SimpleBooleanProperty(false);

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(ContainerDeleteViewText.class);
      this.titleText.bind(this.textProperties.deleteContainer());
      this.confirmText.bind(this.textProperties.confirmContainer());
      this.warningText.bind(this.textProperties.warning());
      this.exportButtonProperty.labelTextProperty().bind(this.textProperties.exportContainer());
      this.deleteButtonProperty.labelTextProperty().bind(this.textProperties.delete());
      this.cancelButtonProperty.labelTextProperty().bind(this.textProperties.cancel());
      this.itemToDelete.addListener((observable, oldValue, newValue) -> this.handleItemToDeleteChange());
   }

   private void handleItemToDeleteChange() {
      this.itemText.set(this.itemToDelete.get() != null ? this.itemToDelete.get().toString() : "No item selected");
      this.titleText.unbind();
      this.confirmText.unbind();
      this.exportButtonProperty.labelTextProperty().unbind();
      ConfigurationTreeItem $sw50 = (ConfigurationTreeItem)this.itemToDelete.get();
      java.util.Objects.requireNonNull($sw50);
      if ($sw50 instanceof BrandItem ignored) {
            this.titleText.bind(this.textProperties.deleteBrand());
            this.confirmText.bind(this.textProperties.confirmBrand());
            this.brandItemBooleanProperty.set(true);
            this.exportButtonProperty.visibleProperty().set(false);
      } else if ($sw50 instanceof ReleaseSetItem ignored) {
            this.titleText.bind(this.textProperties.deleteContainer());
            this.confirmText.bind(this.textProperties.confirmContainer());
            this.brandItemBooleanProperty.set(false);
            this.exportButtonProperty.visibleProperty().set(true);
            this.exportButtonProperty.labelTextProperty().bind(this.textProperties.exportContainer());
      } else {
            this.titleText.bind(this.textProperties.deleteFolder());
            this.confirmText.bind(this.textProperties.confirmFolder());
            this.brandItemBooleanProperty.set(false);
            this.exportButtonProperty.visibleProperty().set(true);
            this.exportButtonProperty.labelTextProperty().bind(this.textProperties.exportFolder());
      }
   }

   public ObjectProperty<Runnable> exportActionProperty() {
      return this.exportAction;
   }

   public StringProperty titleTextProperty() {
      return this.titleText;
   }

   public StringProperty confirmTextProperty() {
      return this.confirmText;
   }

   public StringProperty warningTextProperty() {
      return this.warningText;
   }

   public StringProperty itemTextProperty() {
      return this.itemText;
   }

   public BdButtonProperty exportButtonProperty() {
      return this.exportButtonProperty;
   }

   public BdButtonProperty deleteButtonProperty() {
      return this.deleteButtonProperty;
   }

   public BdButtonProperty cancelButtonProperty() {
      return this.cancelButtonProperty;
   }

   public BdButtonProperty closeButtonProperty() {
      return this.closeButtonProperty;
   }

   public BooleanProperty brandItemBooleanProperty() {
      return this.brandItemBooleanProperty;
   }

   public ObjectProperty<ConfigurationTreeItem> itemToDeleteProperty() {
      return this.itemToDelete;
   }
}
