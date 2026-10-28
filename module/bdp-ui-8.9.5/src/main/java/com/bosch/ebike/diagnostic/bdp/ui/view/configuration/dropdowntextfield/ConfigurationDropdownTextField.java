package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield;

import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown.ConfigurationDropdownView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown.ConfigurationDropdownViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown.ConfigurationItem;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ListProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.Parent;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;

public class ConfigurationDropdownTextField extends BdLabelText {
   private final ConfigurationDropdownView dropdownView;
   private final ConfigurationDropdownViewModel dropdownViewModel;
   private final BooleanProperty dropdownVisible = new SimpleBooleanProperty();
   private final Parent dropdownActualView;

   public ConfigurationDropdownTextField() {
      ViewTuple<ConfigurationDropdownView, ConfigurationDropdownViewModel> viewTuple = FluentViewLoader.<ConfigurationDropdownView, ConfigurationDropdownViewModel>fxmlView(
            ConfigurationDropdownView.class
         )
         .load();
      this.dropdownActualView = viewTuple.getView();
      this.dropdownView = viewTuple.getCodeBehind();
      this.dropdownViewModel = viewTuple.getViewModel();
      DropShadow dropShadow = new DropShadow();
      dropShadow.setRadius(5.0);
      dropShadow.setOffsetX(3.0);
      dropShadow.setOffsetY(3.0);
      dropShadow.setColor(Color.color(0.4, 0.5, 0.5));
      this.dropdownActualView.setEffect(dropShadow);
      ListenerHandle.<ConfigurationItem>createReadableFor(this.selectedConfigurationProperty(), configItem -> {
         if (null != configItem) {
            this.updateDropdown(true);
         }
      }).subscribe();
      this.initDropdownBehavior();
   }

   private void initDropdownBehavior() {
      ListenerHandle.createReadableFor(this.getTextField().textProperty(), this::updateDropdownForceHideFalse).subscribe();
      ListenerHandle.createReadableFor(this.getTextField().focusedProperty(), this::updateDropdownForceHideFalse).subscribe();
      this.getTextField().setOnMouseClicked(event -> this.updateDropdownForceHideFalse());
      this.dropdownViewModel.searchTextProperty().bindBidirectional(this.getTextField().textProperty());
      this.getTextField().addEventFilter(KeyEvent.KEY_PRESSED, keyEvent -> {
         if (this.dropdownVisible.get() && this.dropdownView.onKeyPressed(keyEvent.getCode())) {
            keyEvent.consume();
         }
      });
      this.getTextField().addEventHandler(KeyEvent.KEY_PRESSED, keyEvent -> {
         if (keyEvent.getCode().equals(KeyCode.DOWN)) {
            this.fireEvent(keyEvent);
         }
      });
   }

   private void updateDropdownForceHideFalse() {
      this.updateDropdown(false);
   }

   private void updateDropdown(boolean forceHide) {
      TextField searchTextField = this.getTextField();
      boolean show = searchTextField.focusedProperty().get() && !forceHide;
      if (show) {
         this.dropdownVisible.set(true);
      } else if (this.dropdownVisible.get()) {
         this.dropdownViewModel.resetFocus();
         this.dropdownVisible.set(false);
      }
   }

   public ObjectProperty<Runnable> onDetailedSearchSelectedProperty() {
      return this.dropdownViewModel.onDetailedSearchSelectedProperty();
   }

   public ReadOnlyObjectProperty<ConfigurationItem> selectedConfigurationProperty() {
      return this.dropdownViewModel.selectedConfigurationProperty();
   }

   public void selectConfiguration(ConfigurationItem configuration) {
      this.dropdownViewModel.selectConfiguration(configuration);
   }

   public ListProperty<ConfigurationItem> availableConfigurationsProperty() {
      return this.dropdownViewModel.availableConfigurationsProperty();
   }

   public boolean isDropdownVisible() {
      return this.dropdownVisible.get();
   }

   public BooleanProperty dropdownVisibleProperty() {
      return this.dropdownVisible;
   }

   public Parent getDropdownActualView() {
      return this.dropdownActualView;
   }
}
