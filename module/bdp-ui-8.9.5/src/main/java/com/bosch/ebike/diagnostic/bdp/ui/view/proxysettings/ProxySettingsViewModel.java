package com.bosch.ebike.diagnostic.bdp.ui.view.proxysettings;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelPasswordTextProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdRadioButtonProperty;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.data.ProxyMode;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.bosch.ebike.diagnostic.domain.persistence.Proxy;
import com.bosch.ebike.diagnostic.domain.persistence.ProxyState;
import com.bosch.ebike.diagnostic.domain.persistence.Proxy.DataPoints.State;
import com.bosch.ebike.diagnostic.domain.persistence.Proxy.Methods.SetState;
import com.google.common.primitives.Ints;
import com.google.inject.Provider;
import com.google.inject.name.Named;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.net.ProxySelector;
import java.util.Objects;
import java.util.Optional;
import javafx.beans.value.ChangeListener;
import javafx.scene.control.ToggleGroup;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProxySettingsViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProxySettingsViewModel.class);
   private final ProxySettingsText textProperty;
   private final Provider<ProxySelector> defaultProxySelectorProvider;
   private final Bus bus;
   private final BdRadioButtonProperty noProxyRadioButtonProperty = new BdRadioButtonProperty();
   private final BdRadioButtonProperty manuelProxyRadioButtonProperty = new BdRadioButtonProperty();
   private final BdRadioButtonProperty systemProxyRadioButtonProperty = new BdRadioButtonProperty();
   private final ToggleGroup proxyToggleGroup = new ToggleGroup();
   private final BdLabelTextProperty textLabelAddressProperty = new BdLabelTextProperty();
   private final BdLabelTextProperty textLabelPortProperty = new BdLabelTextProperty();
   private final BdLabelTextProperty textLabelUserProperty = new BdLabelTextProperty();
   private final BdLabelPasswordTextProperty textLabelPasswordProperty = new BdLabelPasswordTextProperty();
   private Optional<Command> cancelButtonCommand = Optional.empty();
   private Optional<Command> saveButtonCommand = Optional.empty();
   private ProxyState currentProxyState;

   @Inject
   public ProxySettingsViewModel(
      @Named("defaultProxySelector") Provider<ProxySelector> defaultProxySelectorProvider, BdPropertiesFactory propertiesFactory, Bus bus
   ) {
      this.defaultProxySelectorProvider = defaultProxySelectorProvider;
      this.textProperty = propertiesFactory.createTextProperties(ProxySettingsText.class);
      this.bus = bus;
      this.initProxyRadioButtonProperties();
   }

   private void initProxyRadioButtonProperties() {
      this.manuelProxyRadioButtonProperty.labelTextProperty().bind(this.textProperty.checkboxManualProxy());
      this.systemProxyRadioButtonProperty.labelTextProperty().bind(this.textProperty.checkboxSystemProxy());
      this.noProxyRadioButtonProperty.labelTextProperty().bind(this.textProperty.checkboxNoProxy());
      this.systemProxyRadioButtonProperty.toggleGroupProperty().set(this.proxyToggleGroup);
      this.manuelProxyRadioButtonProperty.toggleGroupProperty().set(this.proxyToggleGroup);
      this.noProxyRadioButtonProperty.toggleGroupProperty().set(this.proxyToggleGroup);
      this.manuelProxyRadioButtonProperty.selectedProperty().addListener(this.getRadioButtonChangeListener());
      this.systemProxyRadioButtonProperty.selectedProperty().addListener(this.getRadioButtonChangeListener());
      this.noProxyRadioButtonProperty.selectedProperty().addListener(this.getRadioButtonChangeListener());
   }

   private ChangeListener<Boolean> getRadioButtonChangeListener() {
      return (observable, oldValue, newValue) -> {
         if (this.systemProxyRadioButtonProperty.selectedProperty().get()) {
            this.emptyProxyTexts();
         } else {
            this.setLabelTextsIfNoSystemProxySelected();
         }

         this.disableCustomProxySettings(
            this.noProxyRadioButtonProperty.selectedProperty().get() || this.systemProxyRadioButtonProperty.selectedProperty().get()
         );
      };
   }

   private void emptyProxyTexts() {
      this.textLabelAddressProperty.textProperty().set("");
      this.textLabelPortProperty.textProperty().set("");
      this.textLabelUserProperty.textProperty().set("");
      this.textLabelPasswordProperty.textProperty().set("");
   }

   private void disableCustomProxySettings(boolean enable) {
      this.getTextLabelAddressProperty().disableProperty().set(enable);
      this.getTextLabelPortProperty().disableProperty().set(enable);
      this.getTextLabelUserProperty().disableProperty().set(enable);
      this.getTextLabelPasswordProperty().disableProperty().set(enable);
   }

   protected void writeProxySettings() {
      String user = this.textLabelUserProperty.textProperty().get();
      String pw = this.textLabelPasswordProperty.textProperty().get();
      Credentials credentials = Proxy.mkCredentials(user, pw);
      LOGGER.info(
         "Writing proxy settings: address {}, port {}, user {}",
         this.textLabelAddressProperty.textProperty().get(),
         this.textLabelPortProperty.textProperty().get(),
         user
      );
      ProxyState proxyState = new ProxyState(
         this.defaultProxySelectorProvider,
         this.determineSelectedProxyState(),
         this.textLabelAddressProperty.textProperty().get(),
         Ints.tryParse(this.textLabelPortProperty.textProperty().get()),
         credentials
      );
      this.bus.rpcSync(SetState.INSTANCE, proxyState).handleLeft(EitherUtils.log(LOGGER, "Error setting proxy state"));
   }

   protected void readProxySettingsAndSetProperties() {
      this.currentProxyState = this.bus.read(State.INSTANCE);
      this.setRadioButtonPropertySelection();
      this.setLabelTextsIfNoSystemProxySelected();
   }

   public void setCancelCommand(Action action) {
      this.cancelButtonCommand = Optional.of(new DelegateCommand(() -> action));
   }

   public void onCancel() {
      this.cancelButtonCommand.ifPresent(Command::execute);
   }

   public void setSaveCommand(Action action) {
      this.saveButtonCommand = Optional.of(new DelegateCommand(() -> action));
   }

   public void onSaveClicked() {
      this.saveButtonCommand.ifPresent(Command::execute);
   }

   private void setLabelTextsIfNoSystemProxySelected() {
      if (!this.systemProxyRadioButtonProperty.selectedProperty().get()) {
         this.textLabelAddressProperty.textProperty().set(this.currentProxyState.getCustomProxyAddress());
         this.textLabelPortProperty.textProperty().set(Objects.toString(this.currentProxyState.getCustomProxyPort(), ""));
         this.textLabelUserProperty
            .textProperty()
            .set(this.currentProxyState.getCustomCredentials() == null ? "" : this.currentProxyState.getCustomCredentials().getUsername());
         this.textLabelPasswordProperty
            .textProperty()
            .set(this.currentProxyState.getCustomCredentials() == null ? "" : new String(this.currentProxyState.getCustomCredentials().getPassword()));
      }
   }

   private void setRadioButtonPropertySelection() {
      if (this.currentProxyState.getProxyMode() == ProxyMode.DISABLE) {
         this.noProxyRadioButtonProperty.selectedProperty().set(true);
      } else if (this.currentProxyState.getProxyMode() == ProxyMode.CUSTOM) {
         this.manuelProxyRadioButtonProperty.selectedProperty().set(true);
      } else if (this.currentProxyState.getProxyMode() == ProxyMode.SYSTEM) {
         this.systemProxyRadioButtonProperty.selectedProperty().set(true);
      }
   }

   private ProxyMode determineSelectedProxyState() {
      ProxyMode mode;
      if (this.noProxyRadioButtonProperty.selectedProperty().get()) {
         mode = ProxyMode.DISABLE;
      } else if (this.manuelProxyRadioButtonProperty.selectedProperty().get()) {
         mode = ProxyMode.CUSTOM;
      } else if (this.systemProxyRadioButtonProperty.selectedProperty().get()) {
         mode = ProxyMode.SYSTEM;
      } else {
         mode = ProxyMode.DISABLE;
      }

      return mode;
   }

   public ProxySettingsText getTextProperty() {
      return this.textProperty;
   }

   public BdRadioButtonProperty getNoProxyRadioButtonProperty() {
      return this.noProxyRadioButtonProperty;
   }

   public BdRadioButtonProperty getManuelProxyRadioButtonProperty() {
      return this.manuelProxyRadioButtonProperty;
   }

   public BdRadioButtonProperty getSystemProxyRadioButtonProperty() {
      return this.systemProxyRadioButtonProperty;
   }

   public BdLabelTextProperty getTextLabelAddressProperty() {
      return this.textLabelAddressProperty;
   }

   public BdLabelTextProperty getTextLabelPortProperty() {
      return this.textLabelPortProperty;
   }

   public BdLabelTextProperty getTextLabelUserProperty() {
      return this.textLabelUserProperty;
   }

   public BdLabelPasswordTextProperty getTextLabelPasswordProperty() {
      return this.textLabelPasswordProperty;
   }
}
