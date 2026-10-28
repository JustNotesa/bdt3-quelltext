package com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.downloadbikeconfiguration;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.ResolveIdConflictImages;
import com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.ResolveIdConflictText;
import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javax.inject.Inject;

public class DownloadBikeConfigurationViewModel implements BdViewModel {
   public static final int MAX_NUMBER_OF_MONTHS_SERVICE_BOOK_ENTRIES_DEACTIVATED = 24;
   private final BdCheckboxProperty userAgreementProperty = new BdCheckboxProperty();
   private final BdButtonProperty startTransferProperty = new BdButtonProperty();
   private final BooleanProperty serviceBookWillBeTransferred = new SimpleBooleanProperty(false);
   private final BooleanProperty serviceBookWillBeDeactivated = new SimpleBooleanProperty(false);
   private final BdCalloutProperty serviceBookDeactivationCalloutProperty = new BdCalloutProperty();
   private final ResolveIdConflictText textProperties;
   private final ResolveIdConflictImages imageProperties;
   private Runnable transferClicked = () -> {};

   @Inject
   public DownloadBikeConfigurationViewModel(BdPropertiesFactory propertiesFactory) {
      this.textProperties = propertiesFactory.createTextProperties(ResolveIdConflictText.class);
      this.imageProperties = propertiesFactory.createImageProperties(ResolveIdConflictImages.class);
      this.configureStartButton();
      this.configureServiceBookCallouts();
   }

   private void configureStartButton() {
      this.startTransferProperty.labelTextProperty().bind(this.textProperties.buttonTransfer());
      this.startTransferProperty.setOnAction(e -> this.onTransferButtonClicked());
      this.startTransferProperty.disableProperty().bind(this.userAgreementProperty.selectedProperty().not());
   }

   private void configureServiceBookCallouts() {
      this.serviceBookDeactivationCalloutProperty.typeProperty().set(CalloutType.ERROR);
      this.serviceBookDeactivationCalloutProperty.labelTextProperty().bind(Bindings.format(this.textProperties.serviceBookDeactivationWarning().get(), 24));
      this.serviceBookDeactivationCalloutProperty.visibleProperty().bind(this.serviceBookWillBeDeactivated);
      this.serviceBookDeactivationCalloutProperty.managedProperty().bind(this.serviceBookDeactivationCalloutProperty.visibleProperty());
   }

   public BdCheckboxProperty userAgreementProperty() {
      return this.userAgreementProperty;
   }

   public BdButtonProperty startTransferProperty() {
      return this.startTransferProperty;
   }

   public ResolveIdConflictText getTextProperties() {
      return this.textProperties;
   }

   public ResolveIdConflictImages getImageProperties() {
      return this.imageProperties;
   }

   public void onTransferButtonClicked() {
      this.transferClicked.run();
   }

   public void setTransferAction(Runnable action) {
      this.transferClicked = action;
   }

   public BooleanProperty serviceBookWillBeTransferred() {
      return this.serviceBookWillBeTransferred;
   }

   public BooleanProperty serviceBookWillBeDeactivated() {
      return this.serviceBookWillBeDeactivated;
   }

   public BdCalloutProperty serviceBookDeactivationCalloutProperty() {
      return this.serviceBookDeactivationCalloutProperty;
   }
}
