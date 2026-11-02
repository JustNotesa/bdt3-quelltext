package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared;

import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.HasDirty;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SystemLanguage;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SystemLanguageStringConverter;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.Wrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system.SystemTileViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Comparator;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringBinding;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class SystemController<M extends HasDirty, W extends Wrapper<M> & System> extends BaseController<M, W> {
   protected final SystemTileViewModel model;
   @Inject
   protected ConfigurationDetailsI18n configurationDetailsI18n;

   @Inject
   protected SystemController(@Assisted SystemTileViewModel model) {
      this.model = model;
   }

   @Override
   protected List<BaseController<M, W>> getChildren() {
      return List.of();
   }

   @Override
   public void initBindings() {
      super.initBindings();
      this.bindLanguage();
      this.bindTimeFormat();
      this.bindLengthUnit();
      this.bindConnectModuleReadiness();
      this.bindRangeExtenderReadiness();
      this.bindIsValid();
   }

   private void bindIsValid() {
      BooleanExpression languageValidation = this.addInvalidInputListener(
         this.getModel().languageDropDownProperty(),
         this.getModel().languageDropDownProperty().valueProperty().isNotNull(),
         this.getModel().getTextProperties().mustNotBeEmpty()
      );
      BooleanExpression timeFormatValidation = this.addInvalidInputListener(
         this.getModel().timeFormatDropDownProperty(), this.getWrapper().timeFormatProperty().isNotNull(), this.getModel().getTextProperties().mustNotBeEmpty()
      );
      BooleanExpression unitFormatValidation = this.addInvalidInputListener(
         this.getModel().unitOfMeasureDropDownProperty(),
         this.getWrapper().lengthUnitProperty().isNotNull(),
         this.getModel().getTextProperties().mustNotBeEmpty()
      );
      BooleanBinding rangeExtenderReadinessValidation = this.addInvalidInputListener(
            this.getModel().rangeExtenderReadinessDropDownProperty(),
            this.getWrapper().rangeExtenderReadinessProperty().isNotNull(),
            this.getModel().getTextProperties().mustNotBeEmpty()
         )
         .or(this.model.rangeExtenderReadinessDropDownProperty().visibleProperty().not());
      this.selfIsValid
         .bind(BindingUtils.createAndBinding(List.of(languageValidation, timeFormatValidation, unitFormatValidation, rangeExtenderReadinessValidation)));
   }

   private void bindLengthUnit() {
      ObservableList<UnitEnum> values = FXCollections.observableArrayList(UnitEnum.values());
      values.remove(UnitEnum.UNRECOGNIZED);
      this.model.unitOfMeasureDropDownProperty().itemsProperty().setValue(values);
      this.model.unitOfMeasureDropDownProperty().setItemTranslator(this.configurationDetailsI18n::translate);
      this.model.unitOfMeasureDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().lengthUnitProperty());
   }

   private void bindTimeFormat() {
      ObservableList<TimeFormatEnum> values = FXCollections.observableArrayList(TimeFormatEnum.values());
      values.remove(TimeFormatEnum.UNRECOGNIZED);
      this.model.timeFormatDropDownProperty().setItemTranslator(this.configurationDetailsI18n::translate);
      this.model.timeFormatDropDownProperty().itemsProperty().setValue(values);
      this.model.timeFormatDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().timeFormatProperty());
   }

   private void bindLanguage() {
      this.model.languageDropDownProperty().automaticallyAddUnknownValuesProperty().set(true);
      this.model.languageDropDownProperty().itemsProperty().set(FXCollections.observableArrayList(SystemLanguage.values()));
      this.model.languageDropDownProperty().setItemTranslator(this.configurationDetailsI18n::translate);
      this.model
         .languageDropDownProperty()
         .itemsProperty()
         .get()
         .sort(
            Comparator.comparing(
               this.model.languageDropDownProperty().itemTranslatorProperty().get().andThen(StringBinding::get), String.CASE_INSENSITIVE_ORDER
            )
         );
      SystemLanguageStringConverter converter = new SystemLanguageStringConverter();
      String language = this.getWrapper().displayLanguageProperty().get();
      Bindings.bindBidirectional(this.getWrapper().displayLanguageProperty(), this.model.languageDropDownProperty().valueProperty(), converter);
      this.getWrapper().displayLanguageProperty().set(language);
   }

   private void bindConnectModuleReadiness() {
      this.model.connectModuleReadinessDropDownProperty().visibleProperty().bind(this.model.isIbdModeProperty().not());
      this.model.connectModuleReadinessDropDownProperty().managedProperty().bind(this.model.connectModuleReadinessDropDownProperty().visibleProperty());
   }

   private void bindRangeExtenderReadiness() {
      this.model.rangeExtenderReadinessDropDownProperty().itemsProperty().set(FXCollections.observableArrayList(Boolean.FALSE, Boolean.TRUE));
      this.model.rangeExtenderReadinessDropDownProperty().setItemTranslator(this.configurationDetailsI18n::translateBooleanToReadyNotReady);
      this.model.rangeExtenderReadinessDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().rangeExtenderReadinessProperty());
      this.model.rangeExtenderReadinessDropDownProperty().visibleProperty().bind(this.model.isIbdModeProperty().not());
      this.model.rangeExtenderReadinessDropDownProperty().managedProperty().bind(this.model.rangeExtenderReadinessDropDownProperty().visibleProperty());
   }

   public SystemTileViewModel getModel() {
      return this.model;
   }

   public void resetLanguageListAndDeselectUnknownLanguage() {
      SystemLanguage selectedLanguage = this.model.languageDropDownProperty().valueProperty().get();
      if (selectedLanguage != null && !selectedLanguage.isKnownValue()) {
         this.model.languageDropDownProperty().valueProperty().set(null);
      }

      this.model.languageDropDownProperty().itemsProperty().set(FXCollections.observableArrayList(SystemLanguage.values()));
   }

   public interface Factory<M extends HasDirty, W extends Wrapper<M> & System> {
      SystemController<M, W> get(SystemTileViewModel model);
   }
}
