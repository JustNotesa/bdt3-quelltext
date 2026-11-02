package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared;

import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.HasDirty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.Wrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.light.LightTileViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringBinding;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class LightController<M extends HasDirty, W extends Wrapper<M> & Light> extends BaseController<M, W> {
   protected final BdPropertiesFactory propertiesFactory;
   @Inject
   protected ConfigurationDetailsI18n configurationDetailsI18n;
   @Inject
   private LanguageWrapper language;
   protected final LightTileViewModel model;
   private final TxtProperties sharedProperties;

   @Inject
   protected LightController(BdPropertiesFactory propertiesFactory, @Assisted LightTileViewModel model) {
      this.propertiesFactory = propertiesFactory;
      this.model = model;
      this.sharedProperties = propertiesFactory.createTextProperties(TxtProperties.class);
   }

   @Override
   protected List<BaseController<M, W>> getChildren() {
      return List.of();
   }

   @Override
   public void initBindings() {
      super.initBindings();
      this.bindLightAttached();
      this.bindBikeLightConfigurationEnum();
      this.bindLightPower();
      this.bindLightConfigurableIbd();
      this.addDisableLogic();
      this.bindIsValid();
      this.syncLightEnabledSettingWithMppConfigurableProperty();
   }

   private void bindIsValid() {
      BooleanExpression lightConfigValidation = this.addInvalidInputListener(
         this.getModel().lightStateDropDownProperty(),
         BindingUtils.createWhenThenBinding(
            this.getWrapper().lightAttachedProperty(),
            BindingUtils.createAndBinding(
               List.of(
                  this.getWrapper().lightStatusProperty().isNotNull(),
                  this.getWrapper().lightStatusProperty().isNotEqualTo(BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF),
                  this.getWrapper().lightStatusProperty().isNotEqualTo(BikeLightConfigurationEnum.UNRECOGNIZED)
               )
            )
         ),
         this.getModel().getTextProperties().mustNotBeEmpty()
      );
      BooleanBinding lightPowerValidation = BindingUtils.createWhenThenBinding(
         this.getWrapper().lightAttachedProperty(), this.getModel().lightPowerProperty().validValueProperty()
      );
      this.selfIsValid.bind(BindingUtils.createAndBinding(List.of(lightConfigValidation, lightPowerValidation)));
   }

   private void bindLightAttached() {
      Bindings.bindBidirectional(this.model.lightBuiltInSwitchProperty().selectedProperty(), this.getWrapper().lightAttachedProperty());
      this.getWrapper().lightAttachedProperty().addListener((observable, oldValue, newValue) -> {
         if (!Boolean.TRUE.equals(newValue)) {
            this.clearValues();
         }
      });
   }

   private void clearValues() {
      this.getWrapper().lightAttachedProperty().set(false);
      this.getWrapper().lightStatusProperty().set(BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF);
      this.getWrapper().lightPowerProperty().setValue(null);
   }

   private void bindBikeLightConfigurationEnum() {
      ObservableList<BikeLightConfigurationEnum> values = FXCollections.observableArrayList(BikeLightConfigurationEnum.values());
      values.remove(BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF);
      values.remove(BikeLightConfigurationEnum.UNRECOGNIZED);
      this.model.lightStateDropDownProperty().itemsProperty().set(values);
      this.model.lightStateDropDownProperty().setItemTranslator(this.configurationDetailsI18n::translate);
      this.model.lightStateDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().lightStatusProperty());
   }

   private void bindLightPower() {
      this.model.lightPowerProperty().valueProperty().bindBidirectional(this.getWrapper().lightPowerProperty());
   }

   private void bindLightConfigurableIbd() {
      Bindings.bindBidirectional(this.model.ibdEnabledSettingSwitchProperty().selectedProperty(), this.getWrapper().lightConfigurableIbdProperty());
      this.getWrapper()
         .multiPurposePortConfigurableIbdProperty()
         .addListener((observable, oldValue, newValue) -> this.model.ibdEnabledSettingSwitchProperty().selectedProperty().setValue(newValue));
      this.productCodeProperty().addListener((observable, oldValue, newValue) -> this.syncLightEnabledSettingWithMppConfigurableProperty());
   }

   private void syncLightEnabledSettingWithMppConfigurableProperty() {
      if (this.hasMultiPurposePort()) {
         this.getWrapper().lightConfigurableIbdProperty().set(this.getWrapper().multiPurposePortConfigurableIbdProperty().get());
      }
   }

   private void addDisableLogic() {
      BooleanBinding isIbdAndNotAllowed = this.model.isOemModeProperty().not().and(this.getWrapper().lightConfigurableIbdProperty().isNotEqualTo(Boolean.TRUE));
      BooleanBinding disableBecauseOfMpp = this.hasMultiPurposePortProperty()
         .and(this.getWrapper().multiPurposePortStatusProperty().isNotEqualTo(MultiPurposePortStatus.LIGHT));
      this.model.lightBuiltInSwitchProperty().deactivationTextProperty().bind(this.createLightSettingDeactivationBinding(isIbdAndNotAllowed));
      this.model.lightStateDropDownProperty().deactivationTextProperty().bind(this.createLightSettingDeactivationBinding(isIbdAndNotAllowed));
      BooleanBinding lightSettingDisabled = this.model
         .lightBuiltInSwitchProperty()
         .selectedProperty()
         .not()
         .and(isIbdAndNotAllowed.not())
         .or(disableBecauseOfMpp);
      this.model.lightBuiltInSwitchProperty().disableProperty().bind(isIbdAndNotAllowed.or(disableBecauseOfMpp));
      this.model.lightPowerProperty().disableProperty().bind(lightSettingDisabled);
      this.model.lightPowerProperty().deactivationTextProperty().bind(this.model.lightStateDropDownProperty().deactivationTextProperty());
      this.model.ibdEnabledSettingSwitchProperty().visibleProperty().bind(this.model.isOemModeProperty());
      this.model.ibdEnabledSettingSwitchProperty().managedProperty().bind(this.model.isOemModeProperty());
      this.model.ibdEnabledSettingSwitchProperty().disableProperty().bind(this.hasMultiPurposePortProperty());
      this.model.lightStateDropDownProperty().disableProperty().bind(lightSettingDisabled);
      this.model.informationLabelProperty().visibleProperty().bind(disableBecauseOfMpp);
      ListenerHandle.<Boolean>createReadableFor(disableBecauseOfMpp, disable -> {
         if (Boolean.TRUE.equals(disable)) {
            this.clearValues();
         }
      }).readAndSubscribe();
   }

   private StringBinding createLightSettingDeactivationBinding(BooleanBinding isIbdAndNotAllowed) {
      return Bindings.when(isIbdAndNotAllowed).then(this.sharedProperties.lockedByManufacturerTooltip()).otherwise((String)null);
   }

   public LightTileViewModel getModel() {
      return this.model;
   }

   public interface Factory<M extends HasDirty, W extends Wrapper<M> & Light> {
      LightController<M, W> get(LightTileViewModel model);
   }
}
