package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.articlenumber;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.InputValidationResult;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepOwner;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.apache.commons.lang3.StringUtils;

public class ArticleNumberStepViewModel extends ProductionStepViewModel {
   @Inject
   private Settings settings;
   private final ObservableList<String> articleNumbersList = FXCollections.observableList(new ArrayList<>());
   private final BdLabelTextProperty articleNumberValueProperty = new BdLabelTextProperty();
   private final BooleanProperty availableByConfiguration = new SimpleBooleanProperty();
   @Inject
   private Bus bus;
   private final ProductionViewTexts translation;

   @Inject
   protected ArticleNumberStepViewModel(@Assisted ProductionViewTexts translation, @Assisted ProductionStepOwner owner) {
      super(
         new ProductionStepProperty(
            owner, ProductionStepProperty.ProductionStep.ARTICLE_NUMBER, translation.oemBikeModelIdLabel(), translation.oemBikeModelIdHint()
         ),
         owner
      );
      this.translation = translation;
   }

   @Override
   public void init() {
      super.init();
      this.getStepProperty().setOptional(true);
      this.articleNumberValueProperty.disableProperty().bind(this.inputDisabledProperty());
      this.availableByConfiguration.addListener((observable, oldValue, newValue) -> this.reset(true));
      this.reset(true);
   }

   @Override
   public void load() {
      super.load();
      if (this.isPopupInConfigurationBrowser()) {
         String bikeValue = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOemBikeModelId());
         if (StringUtils.isNotEmpty(bikeValue)) {
            if (!this.articleNumbersList.contains(bikeValue)) {
               this.articleNumbersList.add(0, bikeValue);
            }

            this.articleNumberValueProperty.textProperty().set(bikeValue);
         } else if (this.articleNumbersList.size() == 1) {
            this.articleNumberValueProperty.textProperty().set(this.articleNumbersList.get(0));
         }
      }

      if (this.articleNumberValueProperty.textProperty().get() != null) {
         this.owner.stepDone(ProductionStepProperty.ProductionStep.ARTICLE_NUMBER);
      }
   }

   @Override
   public List<String> getInputs() {
      ArrayList<String> result = new ArrayList<>();
      result.add(this.articleNumberInputProperty().get());
      return result;
   }

   @Override
   public InputValidationResult onAnyInputChanged(List<String> allInputs, ProductionStepProperty.ProductionStep focussedProductionStep) {
      this.configurationIssues.clear();
      this.configurationWarnings.clear();
      String articleNumber = this.articleNumberInputProperty().get();
      ProductionStepProperty articleNumberProperty = this.getStepProperty();
      this.evaluateArticleNumberErrors();
      boolean articleNumberExists = StringUtils.isNotEmpty(articleNumber);
      articleNumberProperty.setInputExists(articleNumberExists);
      articleNumberProperty.setInputInvalid(!this.configurationIssues.isEmpty());
      articleNumberProperty.updateStepState(focussedProductionStep);
      if (articleNumberExists && this.isPopupInConfigurationBrowser()) {
         this.compareArticleNumberWithBike(articleNumber);
      }

      return new InputValidationResult(new ArrayList<>(this.configurationIssues), new ArrayList<>(this.configurationWarnings));
   }

   private void compareArticleNumberWithBike(String configValue) {
      String bikeValue = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOemBikeModelId());
      if (StringUtils.isNotEmpty(bikeValue) && !StringUtils.equals(configValue, bikeValue)) {
         this.configurationWarnings.add(BindingUtils.format(this.translation.warningDifferentOemBikeModelId(), bikeValue));
      }
   }

   void evaluateArticleNumberErrors() {
      if (this.settings.get(Setting.ExpandConfigurationSearchByArticleNumber)) {
         String articleNumberInput = Strings.nullToEmpty(this.articleNumberInputProperty().get());
         if (articleNumberInput.length() > 100) {
            this.configurationIssues.add(this.translation.errorOemBikeModelIdTooLong());
         }

         if (!this.isPopupInConfigurationBrowser()) {
            if (StringUtils.isEmpty(articleNumberInput) && this.articleNumbersList.size() == 0) {
               return;
            }

            if (StringUtils.isEmpty(articleNumberInput) || !this.articleNumbersList.contains(articleNumberInput)) {
               this.configurationIssues.add(this.translation.errorOemBikeModelIdNotUnique());
            }
         }
      }
   }

   @Override
   public void reset(boolean forceReset) {
      Boolean keepConfiguration = this.settings.get(Setting.KeepConfigurationSelectionAfterTransfer);
      if (!keepConfiguration || Boolean.TRUE.equals(forceReset)) {
         this.articleNumberValueProperty.textProperty().set(null);
         this.configurationIssues.clear();
         this.configurationWarnings.clear();
         this.getStepProperty().setInputExists(false);
      }

      if (Boolean.TRUE.equals(this.availableByConfiguration.get())) {
         this.getStepProperty().setState(ProductionStepProperty.ProductionStepState.MANDATORY);
      } else {
         this.getStepProperty().setState(ProductionStepProperty.ProductionStepState.INVISIBLE);
      }
   }

   public BdLabelTextProperty getArticleNumberValueProperty() {
      return this.articleNumberValueProperty;
   }

   public ObservableList<String> articleNumbersList() {
      return this.articleNumbersList;
   }

   public BooleanProperty availableByConfigurationProperty() {
      return this.availableByConfiguration;
   }

   public StringProperty articleNumberInputProperty() {
      return this.articleNumberValueProperty.textProperty();
   }

   public interface Factory {
      ArticleNumberStepViewModel get(ProductionViewTexts translation, ProductionStepOwner owner);
   }
}
