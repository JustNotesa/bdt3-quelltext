package com.bosch.ebike.diagnostic.bdp.ui.view.production.step;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public abstract class ProductionStepViewModel implements BdViewModel {
   protected final ProductionStepProperty stepProperty;
   protected final ProductionStepOwner owner;
   protected final ObservableList<StringExpression> configurationIssues = FXCollections.observableArrayList();
   protected final ObservableList<StringExpression> configurationWarnings = FXCollections.observableArrayList();
   private final BooleanProperty popupInConfigurationBrowser = new SimpleBooleanProperty(false);
   private final BooleanProperty inputDisabled = new SimpleBooleanProperty(false);

   protected static boolean containsOnlyValidCharacters(String valueToCheck) {
      return valueToCheck == null || valueToCheck.length() == valueToCheck.getBytes(StandardCharsets.UTF_8).length;
   }

   public static <T> boolean containsAtLeastTwice(List<T> toCheckAgainst, T itemToCheck) {
      return toCheckAgainst.stream().filter(it -> Objects.equals(it, itemToCheck)).count() > 1L;
   }

   protected ProductionStepViewModel(ProductionStepProperty stepProperty, ProductionStepOwner owner) {
      this.stepProperty = stepProperty;
      this.owner = owner;
   }

   public ProductionStepProperty getStepProperty() {
      return this.stepProperty;
   }

   public ObservableList<StringExpression> getConfigurationIssues() {
      return this.configurationIssues;
   }

   public boolean isPopupInConfigurationBrowser() {
      return this.popupInConfigurationBrowser.get();
   }

   public BooleanProperty popupInConfigurationBrowserProperty() {
      return this.popupInConfigurationBrowser;
   }

   public void setPopupInConfigurationBrowser(boolean popupInConfigurationBrowser) {
      this.popupInConfigurationBrowser.set(popupInConfigurationBrowser);
   }

   public abstract void reset(boolean forceReset);

   public abstract List<String> getInputs();

   public abstract InputValidationResult onAnyInputChanged(List<String> allInputs, ProductionStepProperty.ProductionStep focussedProductionStep);

   public ProductionStepOwner getOwner() {
      return this.owner;
   }

   public BooleanProperty inputDisabledProperty() {
      return this.inputDisabled;
   }
}
