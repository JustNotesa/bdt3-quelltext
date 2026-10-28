package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.delete;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModelBase;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.google.inject.Inject;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ConfigurationDeletePopupViewModel extends BdSimplePopupViewModelBase {
   @Inject
   private BdPropertiesFactory propertiesFactory;
   private final ObjectProperty<Runnable> onDeleteBtnClicked = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onCancelBtnClicked = new SimpleObjectProperty<>();
   private final ObservableList<ProductionConfiguration> configurations = FXCollections.observableArrayList();

   @Override
   public void extend() {
      ConfigurationDeleteViewText textProperties = this.propertiesFactory.createTextProperties(ConfigurationDeleteViewText.class);
      this.getIcons().add(BdIcon.DELETE);
      this.iconColorProperty().set(BdColor.FUCHSIA_TO_VIOLET);
      this.titleTextProperty().bind(textProperties.title());
      BdButtonProperty deleteButtonProperty = new BdButtonProperty();
      deleteButtonProperty.setType(ButtonType.SECONDARY);
      deleteButtonProperty.labelTextProperty().bind(textProperties.delete());
      deleteButtonProperty.disableProperty().bind(this.onDeleteBtnClicked.isNull());
      deleteButtonProperty.setId("btnDelete");
      deleteButtonProperty.setOnAction(e -> {
         if (this.onDeleteBtnClicked.get() != null) {
            this.onDeleteBtnClicked.get().run();
         }
      });
      this.getButtons().add(deleteButtonProperty);
      BdButtonProperty cancelButtonProperty = new BdButtonProperty();
      cancelButtonProperty.setType(ButtonType.PRIMARY);
      cancelButtonProperty.labelTextProperty().bind(textProperties.cancel());
      cancelButtonProperty.disableProperty().bind(this.onCancelBtnClicked.isNull());
      cancelButtonProperty.setId("btnCancel");
      cancelButtonProperty.setOnAction(e -> {
         if (this.onCancelBtnClicked.get() != null) {
            this.onCancelBtnClicked.get().run();
         }
      });
      this.getButtons().add(cancelButtonProperty);
      ListenerHandle.<ProductionConfiguration>createReadableFor(this.configurations, () -> {
         this.descriptionTextProperty().unbind();
         if (this.configurations.isEmpty()) {
            this.descriptionTextProperty().set(null);
         } else if (1 == this.configurations.size()) {
            this.descriptionTextProperty().bind(textProperties.confirmConfiguration());
         } else {
            this.descriptionTextProperty().bind(textProperties.confirmConfigurations());
         }
      }).subscribe();
   }

   public void setOnDeleteBtnClicked(Runnable action) {
      this.onDeleteBtnClicked.set(action);
   }

   public void setOnCancelBtnClicked(Runnable action) {
      this.onCancelBtnClicked.set(action);
   }

   public ObservableList<ProductionConfiguration> configurationsToBeListed() {
      return this.configurations;
   }
}
