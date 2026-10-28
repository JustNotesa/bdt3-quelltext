package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.oemconfiguration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.util.ProductCodeUtils;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.bikeconnected.BikeConnectedTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.BikeConfigurationDetails;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import de.saxsys.mvvmfx.utils.mapping.ModelWrapper;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javax.inject.Inject;

public class OemConfigurationViewModel implements BdViewModel {
   private static final String PATTERN_BDU3X8X = "BDU3x8x";
   private final BdPropertiesFactory propertiesFactory;
   private final BdPopupProvider popupProvider;
   final UiParticipantMixin uiParticipantMixin;
   private final LanguageWrapper language;
   private OemConfigurationViewText textProperties;
   private final SharedProperties sharedProperties;
   private final BikeConnectedTexts bikeConnectedTexts;
   private final OemConfigurationModel oemConfigurationModel;
   private final BooleanProperty loggedInProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty showSecondSpeedSource = new SimpleBooleanProperty(false);
   private final ModelWrapper<BikeConfigurationData> wrapper = new ModelWrapper<>();
   private final ObjectProperty<BikeConfigurationDetails> configurationDetailsProperty = new SimpleObjectProperty<>();
   private final BdButtonProperty btnEditProperty = new BdButtonProperty();
   private final BdButtonProperty btnUpdateProperty = new BdButtonProperty();
   private final ObjectProperty<EConnectedState> brcConnectionState = new SimpleObjectProperty<>();

   public ObjectProperty<BikeConfigurationDetails> configurationDetailsProperty() {
      return this.configurationDetailsProperty;
   }

   @Inject
   public OemConfigurationViewModel(
      SharedProperties sharedProperties,
      BdPropertiesFactory propertiesFactory,
      BdPopupProvider popupProvider,
      UiParticipantMixin uiParticipantMixin,
      LanguageWrapper language,
      OemConfigurationModel oemConfigurationModel
   ) {
      this.sharedProperties = sharedProperties;
      this.propertiesFactory = propertiesFactory;
      this.bikeConnectedTexts = propertiesFactory.createTextProperties(BikeConnectedTexts.class);
      this.popupProvider = popupProvider;
      this.uiParticipantMixin = uiParticipantMixin;
      this.language = language;
      this.oemConfigurationModel = oemConfigurationModel;
   }

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(OemConfigurationViewText.class);
      this.bindTexts();
      this.initButtonActions();
   }

   private void bindTexts() {
      this.btnEditProperty.labelTextProperty().bind(this.textProperties.btnEdit());
      this.btnEditProperty.deactivationTextProperty().bind(this.createRemoteConfigButtonsDeactivationBinding());
      this.btnEditProperty.visibleProperty().bind(this.oemConfigurationModel.getMayRequestRemoteConfigChange());
      this.btnUpdateProperty.labelTextProperty().bind(this.textProperties.btnRefresh());
      this.btnUpdateProperty.deactivationTextProperty().bind(this.createRemoteConfigButtonsDeactivationBinding());
      this.btnUpdateProperty.visibleProperty().bind(this.oemConfigurationModel.getMayRequestRemoteConfigChange());
   }

   private void initButtonActions() {
      this.btnEditProperty.setOnAction(e -> this.showConfigurationChangePopup());
      this.btnUpdateProperty.setOnAction(e -> this.showUpdateRequestPopup());
   }

   public boolean isShowSecondSpeedSource() {
      return this.showSecondSpeedSource.get();
   }

   public BooleanProperty showSecondSpeedSourceProperty() {
      return this.showSecondSpeedSource;
   }

   @Override
   public void load() {
      this.uiParticipantMixin.subscribeToDataPointAndReadFromUi(IsLoggedIn.INSTANCE, this.loggedInProperty::set);
      this.uiParticipantMixin.subscribeToDataPointAndReadFromUi(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), this.brcConnectionState::set);
      this.uiParticipantMixin
         .subscribeToDataPointAndReadFromUi(
            DriveUnit.INSTANCE.getDataPoints().getProductCode(),
            productCode -> this.showSecondSpeedSource.setValue(ProductCodeUtils.matches("BDU3x8x", productCode))
         );
      this.oemConfigurationModel.startSubscriptions();
   }

   @Override
   public void unload() {
      this.uiParticipantMixin.getAllOpenSubscriptions().forEach(this.uiParticipantMixin::unsubscribeAll);
      this.oemConfigurationModel.stopSubscriptions();
   }

   public void setModel(BikeConfigurationDetails model) {
      this.wrapper.set(model);
      this.wrapper.reload();
      this.configurationDetailsProperty.set(model);
   }

   public void reloadModel() {
      this.wrapper.reload();
   }

   public void resetModel() {
      this.wrapper.reset();
   }

   public void saveModel() {
      this.wrapper.commit();
   }

   public ModelWrapper<BikeConfigurationData> wrapper() {
      return this.wrapper;
   }

   public OemConfigurationViewText textProperties() {
      return this.textProperties;
   }

   public void showConfigurationChangePopup() {
      BdPopupControl<Void> popup = this.popupProvider.getConfigurationChange();
      popup.show();
      this.uiParticipantMixin.subscribeToDataPointAndReadFromUi(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), state -> {
         if (!EConnectedState.isConnected(state)) {
            popup.close(null);
         }
      });
   }

   public void showUpdateRequestPopup() {
      BdPopupControl<Void> popup = this.popupProvider.getUpdateRequest();
      popup.show();
   }

   private StringBinding createRemoteConfigButtonsDeactivationBinding() {
      return Bindings.createStringBinding(() -> {
         if (Boolean.FALSE.equals(this.loggedInProperty.get())) {
            return this.sharedProperties.getTextProperty().userNotLoggedInTooltip().get();
         } else if (this.brcConnectionState.get() == EConnectedState.BOOTLOADER) {
            return this.bikeConnectedTexts.bikeBootloader().get();
         } else {
            return !EConnectedState.isConnected(this.brcConnectionState.get()) ? this.bikeConnectedTexts.bikeNotConnected().get() : null;
         }
      }, this.language.selectedLanguageProperty(), this.loggedInProperty, this.brcConnectionState);
   }

   public BdButtonProperty btnEditProperty() {
      return this.btnEditProperty;
   }

   public BdButtonProperty btnUpdateProperty() {
      return this.btnUpdateProperty;
   }
}
