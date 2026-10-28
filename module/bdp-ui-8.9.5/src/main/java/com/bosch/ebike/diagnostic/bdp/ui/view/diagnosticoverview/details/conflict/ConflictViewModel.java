package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.conflict;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.When;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConflictViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConflictViewModel.class);
   private final BooleanProperty conflictPresent = new SimpleBooleanProperty(false);
   private final BooleanProperty isIbd = new SimpleBooleanProperty(false);
   private final BooleanProperty bduUnconfigured = new SimpleBooleanProperty(false);
   private final StringProperty descriptionTextProperty = new SimpleStringProperty();
   private final BdButtonProperty resolveButtonProperty = new BdButtonProperty();
   private final ConflictViewTexts textProperties;
   private final ConflictViewModel.DiagnosticOverviewSharedTexts diagnosticOverviewSharedTexts;
   private final ConflictModel conflictModel;
   @Inject
   protected ParticipantMixin participantMixin;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private LanguageWrapper languageWrapper;
   @Inject
   private BdPopupProvider popupProvider;

   @Inject
   public ConflictViewModel(BdPropertiesFactory propertiesFactory, ConflictModel conflictModel) {
      this.textProperties = propertiesFactory.createTextProperties(ConflictViewTexts.class);
      this.conflictModel = conflictModel;
      this.diagnosticOverviewSharedTexts = propertiesFactory.createTextProperties(ConflictViewModel.DiagnosticOverviewSharedTexts.class);
   }

   @Override
   public void init() {
      this.conflictModel.startSubscriptions();
      this.resolveButtonProperty
         .labelTextProperty()
         .bind(
            new When(this.bduUnconfigured).then(this.textProperties.buttonResolveUnconfiguredText()).otherwise(this.textProperties.buttonResolveConflictText())
         );
      this.resolveButtonProperty.visibleProperty().bind(this.conflictModel.mayResolveIdConflict());
      this.resolveButtonProperty.setOnAction(e -> this.onResolveButtonClicked());
      StringBinding deactivationTextProperty = Bindings.createStringBinding(
         () -> this.conflictModel.isLoggedIn().get() ? null : this.diagnosticOverviewSharedTexts.txtNotLoggedIn().get(),
         this.conflictModel.isLoggedIn(),
         this.languageWrapper.selectedLanguageProperty()
      );
      this.resolveButtonProperty.deactivationTextProperty().bind(deactivationTextProperty);
      this.descriptionTextProperty.bind(this.createDescriptionTextStringProperty());
   }

   private StringBinding createDescriptionTextStringProperty() {
      StringBinding bduUnconfiguredWhen = this.textProperties.descriptionTextBduUnconfiguredIbd();
      StringBinding bikeConflictWhen = new When(this.isIbd)
         .then(this.textProperties.descriptionTextConflictIbd())
         .otherwise(this.textProperties.descriptionTextConflictOem());
      return new When(this.bduUnconfigured).then(bduUnconfiguredWhen).otherwise(bikeConflictWhen);
   }

   public BooleanProperty isIbdProperty() {
      return this.isIbd;
   }

   private boolean isBduUnconfigured() {
      return this.bduUnconfigured.get();
   }

   public BooleanProperty bduUnconfiguredProperty() {
      return this.bduUnconfigured;
   }

   public void setBduUnconfigured(boolean bduUnconfigured) {
      this.bduUnconfigured.set(bduUnconfigured);
   }

   private boolean isConflictPresent() {
      return this.conflictPresent.get();
   }

   public BooleanProperty conflictPresentProperty() {
      return this.conflictPresent;
   }

   public void setConflictPresent(boolean conflictPresent) {
      this.conflictPresent.set(conflictPresent);
   }

   public StringProperty descriptionTextProperty() {
      return this.descriptionTextProperty;
   }

   BdButtonProperty resolveButtonProperty() {
      return this.resolveButtonProperty;
   }

   public ConflictViewTexts textProperties() {
      return this.textProperties;
   }

   void onResolveButtonClicked() {
      if (this.isBduUnconfigured()) {
         LOGGER.info("Open remote configuration change popup");
         this.popupProvider.getConfigurationChange().show();
      } else if (this.isConflictPresent()) {
         LOGGER.info("Open resolve id conflict popup");
         this.popupProvider.getResolveIssuePopup().show();
      }
   }

   @Bundle(tag = "diagnostic", prefix = "DiagnosticOverviewViewModel")
   public interface DiagnosticOverviewSharedTexts extends TextProperties {
      StringBinding txtNotLoggedIn();
   }
}
