package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLinkProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.util.ExternalSystemUrlResolver;
import com.bosch.ebike.diagnostic.bdp.ui.view.serviceclient.TeamViewerServiceClient;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TicketingViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(TicketingViewModel.class);
   private final BdButtonProperty closeButtonProperty = new BdButtonProperty();
   private final BdLinkProperty serviceCaseStateLink = new BdLinkProperty();
   private final BdButtonProperty createServiceCaseButtonProperty = new BdButtonProperty();
   private final BdButtonProperty editServiceCaseButtonProperty = new BdButtonProperty();
   private final BdLinkProperty startTeamViewerLink = new BdLinkProperty();
   private final ExternalSystemUrlResolver externalSystemUrlResolver;
   private final TicketingModel ticketingModel;
   private Runnable serviceCaseStateAction;
   private Runnable startTeamViewerAction;
   private final TicketingViewTexts ticketingViewTexts;
   private final TxtProperties sharedTexts;
   private final TeamViewerServiceClient teamViewerServiceClient;

   @Inject
   public TicketingViewModel(
      BdPropertiesFactory propertiesFactory,
      TeamViewerServiceClient teamViewerServiceClient,
      CreateNewServiceCaseAction createServiceCaseAction,
      EditServiceCaseAction editServiceCaseAction,
      ExternalSystemUrlResolver externalSystemUrlResolver,
      TicketingModel ticketingModel
   ) {
      this.ticketingViewTexts = propertiesFactory.createTextProperties(TicketingViewTexts.class);
      this.sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
      this.teamViewerServiceClient = teamViewerServiceClient;
      this.externalSystemUrlResolver = externalSystemUrlResolver;
      this.ticketingModel = ticketingModel;
      this.createServiceCaseButtonProperty.setOnAction(event -> createServiceCaseAction.action());
      this.editServiceCaseButtonProperty.setOnAction(event -> editServiceCaseAction.action());
   }

   @Override
   public void init() {
      this.ticketingModel.startSubscriptions();
      this.serviceCaseStateLink.textProperty().bind(this.ticketingViewTexts.serviceCaseState());
      this.serviceCaseStateLink.visibleProperty().bind(this.ticketingModel.getMayViewServiceCasesLink());
      this.serviceCaseStateLink.managedProperty().bind(this.serviceCaseStateLink.visibleProperty());
      this.serviceCaseStateLink.disableProperty().bind(this.ticketingModel.isLoggedIn().not());
      this.serviceCaseStateAction = () -> {
         LOGGER.info("Open service case state action triggered.");
         this.externalSystemUrlResolver.openUrlInBrowser(ExternalSystemUrl.DEALER_PORTAL_TICKET_OVERVIEW);
      };
      this.createServiceCaseButtonProperty.labelTextProperty().bind(this.sharedTexts.createNewServiceCase());
      this.createServiceCaseButtonProperty.visibleProperty().bind(this.ticketingModel.getMayCreateServiceCase());
      this.createServiceCaseButtonProperty.managedProperty().bind(this.createServiceCaseButtonProperty.visibleProperty());
      this.createServiceCaseButtonProperty
         .deactivationTextProperty()
         .bind(this.deactivationBindingCreateServiceCase(this.sharedTexts.userNotLoggedInTooltip(), this.sharedTexts.notAvailable()));
      this.editServiceCaseButtonProperty.labelTextProperty().bind(this.sharedTexts.editServiceCase());
      this.editServiceCaseButtonProperty.visibleProperty().bind(this.ticketingModel.getMayUpdateServiceCase());
      this.editServiceCaseButtonProperty.managedProperty().bind(this.editServiceCaseButtonProperty.visibleProperty());
      this.editServiceCaseButtonProperty.deactivationTextProperty().bind(this.deactivationBindingUpdateServiceCase(this.sharedTexts.userNotLoggedInTooltip()));
      this.startTeamViewerLink.visibleProperty().bind(this.ticketingModel.getMayUseServiceScreenShare().and(this.ticketingModel.isInWorkerMode().not()));
      this.startTeamViewerLink.textProperty().bind(this.ticketingViewTexts.startTeamViewer());
      this.startTeamViewerLink.disableProperty().bind(this.ticketingModel.isLoggedIn().not());
      this.startTeamViewerAction = () -> {
         LOGGER.info("Start TeamViewer action triggered.");
         this.teamViewerServiceClient.runTeamViewer();
      };
   }

   @Override
   public void unload() {
      this.ticketingModel.stopSubscriptions();
   }

   private StringBinding deactivationBindingCreateServiceCase(StringBinding notLoggedInText, StringBinding notAvailableText) {
      return Bindings.createStringBinding(() -> {
         if (Boolean.FALSE.equals(this.ticketingModel.isIbd().get())) {
            return notAvailableText.get();
         } else {
            return Boolean.FALSE.equals(this.ticketingModel.isLoggedIn().get()) ? notLoggedInText.get() : null;
         }
      }, this.ticketingModel.isLoggedIn(), this.ticketingModel.isIbd(), notLoggedInText, notAvailableText);
   }

   private StringBinding deactivationBindingUpdateServiceCase(StringBinding notLoggedInText) {
      return Bindings.createStringBinding(
         () -> Boolean.FALSE.equals(this.ticketingModel.isLoggedIn().get()) ? notLoggedInText.get() : null, this.ticketingModel.isLoggedIn(), notLoggedInText
      );
   }

   StringExpression headingText() {
      return this.ticketingViewTexts.headlineBoschServices();
   }

   BdLinkProperty serviceCaseStateLinkProperty() {
      return this.serviceCaseStateLink;
   }

   Runnable serviceCaseStateAction() {
      return this.serviceCaseStateAction;
   }

   BdButtonProperty createServiceCaseButtonProperty() {
      return this.createServiceCaseButtonProperty;
   }

   BdButtonProperty editServiceCaseButtonProperty() {
      return this.editServiceCaseButtonProperty;
   }

   BdLinkProperty startTeamViewerLinkProperty() {
      return this.startTeamViewerLink;
   }

   Runnable startTeamViewerAction() {
      return this.startTeamViewerAction;
   }

   BdButtonProperty closeButtonProperty() {
      return this.closeButtonProperty;
   }
}
