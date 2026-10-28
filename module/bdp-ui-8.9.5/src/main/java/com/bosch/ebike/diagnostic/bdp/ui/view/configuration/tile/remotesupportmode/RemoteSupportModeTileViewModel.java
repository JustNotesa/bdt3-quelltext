package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode;

import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.MultiUserGroupConfigurationTileViewModel;
import com.google.inject.Inject;
import java.util.ArrayList;
import javafx.beans.value.ObservableBooleanValue;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;

public class RemoteSupportModeTileViewModel extends MultiUserGroupConfigurationTileViewModel implements BdViewModel {
   private static final int MAX_ALLOWED_SELECTED_MODES = 4;
   private final ObservableList<BdCheckboxProperty> assistModes = FXCollections.observableList(new ArrayList<>());
   private final RemoteSupportModeTileTextProperties textProperties;
   private final StartupSupportModeTexts startAssistModeProperties;
   private final BdDropDownProperty<StartAssistModePositionEnum> startupAssistMode = new BdDropDownProperty<>();
   private final BdLabelProperty oneToFourLabel = new BdLabelProperty();

   @Inject
   public RemoteSupportModeTileViewModel(BdPropertiesFactory propertiesFactory) {
      this.textProperties = propertiesFactory.createTextProperties(RemoteSupportModeTileTextProperties.class);
      this.startAssistModeProperties = propertiesFactory.create(StartupSupportModeTexts.class);
   }

   @Override
   public void init() {
      this.oneToFourLabel.textProperty().bind(this.textProperties().activateModesText());
      this.registerOptionalModesListChanges();
      this.bindRoleVisibility();
   }

   private void registerOptionalModesListChanges() {
      ListChangeListener<? super BdCheckboxProperty> listener = change -> {
         while (change.next()) {
            change.getAddedSubList()
               .forEach(item -> item.selectedProperty().addListener((observable, oldValue, newValue) -> this.refreshOptionalModesDisableState()));
         }

         this.refreshOptionalModesDisableState();
      };
      this.assistModes.addListener(listener);
   }

   private void bindRoleVisibility() {
      this.startupAssistMode.visibleProperty().bind(this.isIbdModeProperty);
      this.startupAssistMode.managedProperty().bind(this.isIbdModeProperty);
   }

   private void refreshOptionalModesDisableState() {
      long numberOfSelectedModes = this.assistModes.stream().map(BdCheckboxProperty::selectedProperty).filter(ObservableBooleanValue::get).count();
      if (numberOfSelectedModes >= 4L) {
         this.assistModes
            .stream()
            .filter(item -> !item.selectedProperty().get())
            .forEach(item -> item.deactivationTextProperty().bind(item.infoTextProperty()));
      } else {
         this.assistModes.forEach(item -> {
            item.deactivationTextProperty().unbind();
            item.setDeactivationText(null);
         });
      }
   }

   public ObservableList<BdCheckboxProperty> getAssistModes() {
      return this.assistModes;
   }

   public RemoteSupportModeTileTextProperties textProperties() {
      return this.textProperties;
   }

   public StartupSupportModeTexts getStartAssistModeProperties() {
      return this.startAssistModeProperties;
   }

   public BdDropDownProperty<StartAssistModePositionEnum> getStartupAssistMode() {
      return this.startupAssistMode;
   }

   public BdLabelProperty getOneToFourLabel() {
      return this.oneToFourLabel;
   }
}
