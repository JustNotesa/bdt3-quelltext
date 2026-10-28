package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.google.inject.Inject;
import java.util.ArrayList;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ObservableBooleanValue;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;

public class DriveUnitSupportModeTileViewModel implements BdViewModel {
   private static final long MAX_ALLOWED_SELECTED_MODES = 12L;
   private final BdSwitchProperty lockSupportModes = new BdSwitchProperty(false);
   private final ObservableList<AssistModeCheckboxProperty> assistModes = FXCollections.observableList(new ArrayList<>());
   private final DriveUnitSupportModeTileTextProperties textProperties;
   private final BooleanProperty limitedViewActive = new SimpleBooleanProperty(false);

   @Inject
   public DriveUnitSupportModeTileViewModel(BdPropertiesFactory propertiesFactory) {
      this.textProperties = propertiesFactory.createTextProperties(DriveUnitSupportModeTileTextProperties.class);
   }

   @Override
   public void init() {
      this.registerOptionalModesListChanges();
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
      this.limitedViewActive.addListener((p, ov, nv) -> this.refreshOptionalModesDisableState());
   }

   private void refreshOptionalModesDisableState() {
      long numberOfSelectedModes = this.assistModes.stream().map(BdCheckboxProperty::selectedProperty).filter(ObservableBooleanValue::get).count();
      this.assistModes.forEach(item -> {
         if (this.shouldAssistModeBeDisabled(numberOfSelectedModes, item)) {
            item.deactivationTextProperty().bind(item.infoTextProperty());
         } else {
            item.deactivationTextProperty().unbind();
            item.deactivationTextProperty().set(null);
         }
      });
   }

   private boolean shouldAssistModeBeDisabled(long numberOfSelectedModes, AssistModeCheckboxProperty item) {
      if (this.isLimitedViewActive() || item.isDefaultProperty().get()) {
         return true;
      } else {
         return numberOfSelectedModes >= 12L ? !item.selectedProperty().get() : false;
      }
   }

   public boolean isLimitedViewActive() {
      return this.limitedViewActive.get();
   }

   public BooleanProperty limitedViewActiveProperty() {
      return this.limitedViewActive;
   }

   public void setLimitedViewActive(boolean limitedViewActive) {
      this.limitedViewActive.set(limitedViewActive);
   }

   public DriveUnitSupportModeTileTextProperties textProperties() {
      return this.textProperties;
   }

   public ObservableList<AssistModeCheckboxProperty> assistModes() {
      return this.assistModes;
   }

   public BdSwitchProperty getLockSupportModes() {
      return this.lockSupportModes;
   }
}
