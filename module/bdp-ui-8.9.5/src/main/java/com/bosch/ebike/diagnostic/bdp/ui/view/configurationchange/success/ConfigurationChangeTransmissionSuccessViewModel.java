package com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.success;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import javafx.beans.InvalidationListener;
import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationChangeTransmissionSuccessViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationChangeTransmissionSuccessViewModel.class);
   private final BdPropertiesFactory propertiesFactory;
   private ConfigurationChangeTransmissionSuccessViewTexts textProperties;
   private final ListProperty<String> emailAddresses = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final StringProperty eMailAddressTextProperty = new SimpleStringProperty();
   private final StringProperty serviceCaseIdTextProperty = new SimpleStringProperty();
   private Runnable closeCommand = () -> {};
   private final BdButtonProperty btnCopyProperty = new BdButtonProperty();
   private final BdButtonProperty btnCloseProperty = new BdButtonProperty();

   @Inject
   public ConfigurationChangeTransmissionSuccessViewModel(BdPropertiesFactory propertiesFactory) {
      this.propertiesFactory = propertiesFactory;
   }

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(ConfigurationChangeTransmissionSuccessViewTexts.class);
      this.btnCloseProperty.labelTextProperty().bind(this.textProperties.closeButton());
      this.btnCloseProperty.setOnAction(event -> this.onCloseButtonClicked());
      this.btnCopyProperty.infoTextProperty().bind(this.textProperties.copyTransactionId());
      // Bytecode: ListProperty.addListener(InvalidationListener)
      this.emailAddresses.addListener((InvalidationListener) obs -> this.eMailAddressTextProperty().set(String.join("\n", this.emailAddresses)));
   }

   public ConfigurationChangeTransmissionSuccessViewTexts getTextProperties() {
      return this.textProperties;
   }

   public ObservableList<String> getEmailAddresses() {
      return this.emailAddresses.get();
   }

   public ListProperty<String> emailAddressesProperty() {
      return this.emailAddresses;
   }

   public StringProperty eMailAddressTextProperty() {
      return this.eMailAddressTextProperty;
   }

   public StringProperty serviceCaseIdTextProperty() {
      return this.serviceCaseIdTextProperty;
   }

   void onCloseButtonClicked() {
      LOGGER.info("Close button clicked");
      this.closeCommand.run();
   }

   public void setCloseAction(Runnable closeAction) {
      this.closeCommand = closeAction;
   }

   public void injectServiceCaseId(String serviceCaseId) {
      LOGGER.debug("Set displayed service case ID to '{}'", serviceCaseId);
      this.serviceCaseIdTextProperty.set(serviceCaseId);
   }

   public BdButtonProperty copyButtonProperty() {
      return this.btnCopyProperty;
   }

   public BdButtonProperty closeButtonProperty() {
      return this.btnCloseProperty;
   }
}
