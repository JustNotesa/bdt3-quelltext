package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.servicecasedialog;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconViewProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdListProperty;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdList.Size;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdList.Type;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModelBase;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.inject.Inject;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServiceCaseDialogViewModel extends BdSimplePopupViewModelBase {
   public static final String BTN_ABORT = "btnCancel";
   public static final String BTN_CONTINUE = "BtnContinue";
   public static final String CREATE_OR_UPDATE_SERVICE_CASE = "createOrUpdateServiceCase";
   private static final Logger LOGGER = LoggerFactory.getLogger(ServiceCaseDialogViewModel.class);
   private final BdIconViewProperty iconProperty = new BdIconViewProperty();
   private final StringProperty descriptionSplit1 = new SimpleStringProperty();
   private final StringProperty fileName = new SimpleStringProperty();
   private final StringProperty descriptionSplit2 = new SimpleStringProperty();
   private final StringProperty txtConfirmTermsAndConditionsPre = new SimpleStringProperty();
   private final BdListProperty listBlackProperty = new BdListProperty();
   private final BdListProperty listBikeInfoProperty = new BdListProperty();
   private final BdListProperty listBctInfoProperty = new BdListProperty();
   private final BdListProperty listBbpInfoProperty = new BdListProperty();
   private final BdCalloutProperty noBctOrBikeWarningCalloutProperty = new BdCalloutProperty();
   private final BdCalloutProperty noBbpInfoWarningCalloutProperty = new BdCalloutProperty();
   private final BdLabelTextProperty caseIdProperty = new BdLabelTextProperty();
   private StringBinding computerDetails;
   private StringBinding bikeDetails;
   private StringBinding bctDetails;
   private StringBinding bbpDetails;
   private BdButtonProperty continueButtonProperty = new BdButtonProperty();
   private BdButtonProperty abortButtonProperty = new BdButtonProperty();
   private final ServiceCaseDialogTexts textProperties;
   private Runnable onClose = () -> {};
   private Runnable onContinue = () -> {};
   private final LanguageWrapper language;
   private final ParticipantMixin participantMixin;
   private final ServiceCaseDialogModel serviceCaseDialogModel;
   private final TxtProperties sharedTexts;

   @Inject
   public ServiceCaseDialogViewModel(Bus bus, BdPropertiesFactory propertiesFactory, LanguageWrapper language, ServiceCaseDialogModel serviceCaseDialogModel) {
      this.textProperties = propertiesFactory.createTextProperties(ServiceCaseDialogTexts.class);
      this.sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
      this.participantMixin = new ParticipantMixin(bus);
      this.language = language;
      this.serviceCaseDialogModel = serviceCaseDialogModel;
   }

   @Override
   public void extend() {
      this.idProperty().set("createOrUpdateServiceCase");
      this.getIcons().add(this.getPopupIcon());
      this.iconColorProperty().set(BdColor.BLUE_50);
      this.titleTextProperty().bind(this.getPopupTitle());
      this.abortButtonProperty = this.addSecondaryButton(this.sharedTexts.cancel(), null, "btnCancel", this::onCancelButtonClicked);
      this.continueButtonProperty = this.addPrimaryButton(this.textProperties().confirm(), null, "BtnContinue", this::onContinueButtonClicked);
      this.specialSettingsForIBD();
      this.bindTextProperties();
      this.listsBinding();
      this.calloutBinding();
   }

   @Override
   public void unload() {
      super.unload();
      this.serviceCaseDialogModel.stopSubscriptions();
   }

   private void specialSettingsForIBD() {
      this.computerDetails = this.textProperties.attachmentComputerDetails();
      this.bikeDetails = this.textProperties.attachmentBikeDetails();
      this.bctDetails = this.textProperties.attachmentBctDetails();
      this.bbpDetails = this.textProperties.attachmentBbpDetails();
      if (this.serviceCaseDialogModel.getIsSpContext()) {
         this.caseIdProperty.labelTextProperty().bind(this.textProperties().editServiceCaseSpLabel());
         BooleanBinding deactivate = this.caseIdProperty
            .textProperty()
            .isEmpty()
            .or(this.caseIdProperty.textProperty().isNull())
            .or(this.caseIdProperty.getValidationImpl().errorTextProperty().isNotNull());
         Runnable updatePrimaryButton = () -> this.continueButtonProperty
            .deactivationTextProperty()
            .bind(Bindings.createStringBinding(() -> deactivate.get() ? this.textProperties().pleaseEnterCaseNrFirst().get() : null));
         ListenerHandle.createReadableFor(deactivate, updatePrimaryButton).readAndSubscribe();
      } else {
         this.agreementTextProperty().bind(this.textProperties().confirmTermsAndConditions());
         Runnable updatePrimaryButton = () -> {
            boolean deactivate = this.agreementRequestedProperty().get() && !this.agreedProperty().get();
            this.continueButtonProperty
               .deactivationTextProperty()
               .bind(
                  Bindings.createStringBinding(
                     () -> deactivate ? this.textProperties().pleaseDoAgreeFirst().get() : null, this.agreementRequestedProperty(), this.agreedProperty()
                  )
               );
         };
         ListenerHandle.createReadableFor(this.agreedProperty(), updatePrimaryButton).readAndSubscribe();
      }
   }

   private ObservableValue<String> getPopupTitle() {
      return this.textProperties().createNewServiceCaseTitle();
   }

   private BdIcon getPopupIcon() {
      return BdIcon.DOCUMENT_ADD;
   }

   @Override
   public void load() {
      this.ensureBikeDatapointsAreLoaded();
      this.serviceCaseDialogModel.startSubscriptions();
   }

   private void ensureBikeDatapointsAreLoaded() {
      this.switchToDiagnosisMode(this.serviceCaseDialogModel.isBikeConnected().get());
      this.serviceCaseDialogModel.isBikeConnected().addListener((obs, oldVal, isConnected) -> this.switchToDiagnosisMode(isConnected));
   }

   private void switchToDiagnosisMode(Boolean isConnected) {
      if (Boolean.TRUE.equals(isConnected)) {
         this.participantMixin
            .getBus()
            .rpcAsync(
               Bike.INSTANCE.getMethods().getSetMainUseCaseAndWait(),
               MainUseCase.DIAGNOSIS,
               (Consumer<Either<ErrorResult, Unit>>) e -> e.handle(
                  EitherUtils.log(LOGGER, "Could not read out bike for service case."), u -> LOGGER.info("Successfully read out bike for service case.")
               )
            );
      }
   }

   private void bindTextProperties() {
      this.continueButtonProperty.labelTextProperty().bind(this.textProperties.confirm());
      this.abortButtonProperty.labelTextProperty().bind(this.sharedTexts.cancel());
   }

   private void listsBinding() {
      this.language
         .selectedLanguageProperty()
         .addListener(
            (observable, oldValue, newValue) -> this.listBlackProperty.itemsProperty().set(FXCollections.observableArrayList(this.computerDetails.get()))
         );
      this.listBlackProperty.itemsProperty().set(FXCollections.observableArrayList(this.computerDetails.get()));
      this.listBlackProperty.typeProperty().set(Type.UNSORTED);
      this.listBlackProperty.textSizeProperty().set(Size.BIG);
      this.listBikeInfoProperty.itemsProperty().set(FXCollections.observableArrayList(this.bikeDetails.get()));
      this.listBikeInfoProperty.textSizeProperty().set(Size.BIG);
      this.listBikeInfoProperty.visibleProperty().bind(this.serviceCaseDialogModel.isBctConnected().not());
      this.listBikeInfoProperty.managedProperty().bind(this.listBikeInfoProperty.visibleProperty());
      this.serviceCaseDialogModel.isBikeConnected().addListener((obs, o, bikeConnected) -> this.setGreyTypeProperty(this.listBikeInfoProperty, !bikeConnected));
      this.setGreyTypeProperty(this.listBikeInfoProperty, !this.serviceCaseDialogModel.isBikeConnected().get());
      this.listBctInfoProperty.itemsProperty().set(FXCollections.observableArrayList(this.bctDetails.get()));
      this.listBctInfoProperty.textSizeProperty().set(Size.BIG);
      this.listBctInfoProperty.visibleProperty().bind(this.serviceCaseDialogModel.isBikeConnected().not());
      this.listBctInfoProperty.managedProperty().bind(this.listBctInfoProperty.visibleProperty());
      this.serviceCaseDialogModel.isBctConnected().addListener((obs, o, bctConnected) -> this.setGreyTypeProperty(this.listBctInfoProperty, !bctConnected));
      this.setGreyTypeProperty(this.listBctInfoProperty, !this.serviceCaseDialogModel.isBctConnected().get());
      this.listBbpInfoProperty.itemsProperty().set(FXCollections.observableArrayList(this.bbpDetails.get()));
      this.listBbpInfoProperty.textSizeProperty().set(Size.BIG);
      this.listBbpInfoProperty.visibleProperty().bind(this.serviceCaseDialogModel.isBikeConnected().not());
      this.listBbpInfoProperty.managedProperty().bind(this.listBbpInfoProperty.visibleProperty());
      this.serviceCaseDialogModel
         .isBbpInfoAvailable()
         .addListener((obs, o, bbpInfoAvailable) -> this.setGreyTypeProperty(this.listBbpInfoProperty, !bbpInfoAvailable));
      this.setGreyTypeProperty(this.listBbpInfoProperty, !this.serviceCaseDialogModel.isBbpInfoAvailable().get());
   }

   private void setGreyTypeProperty(BdListProperty list, Boolean setGrey) {
      if (setGrey) {
         list.typeProperty().set(Type.UNSORTED_GREY);
      } else {
         list.typeProperty().set(Type.UNSORTED);
      }
   }

   private void calloutBinding() {
      this.noBctOrBikeWarningCalloutProperty
         .visibleProperty()
         .bind(this.serviceCaseDialogModel.isBctConnected().not().and(this.serviceCaseDialogModel.isBikeConnected().not()));
      this.noBctOrBikeWarningCalloutProperty.labelTextProperty().bind(this.textProperties.noBikeOrBctConnected());
      this.noBctOrBikeWarningCalloutProperty.managedProperty().bind(this.noBctOrBikeWarningCalloutProperty.visibleProperty());
      this.noBbpInfoWarningCalloutProperty
         .visibleProperty()
         .bind(this.serviceCaseDialogModel.isBbpInfoAvailable().not().and(this.serviceCaseDialogModel.isBctConnected()));
      this.noBbpInfoWarningCalloutProperty.labelTextProperty().bind(this.textProperties.noBatteryInformationAvailable());
      this.noBbpInfoWarningCalloutProperty.managedProperty().bind(this.noBbpInfoWarningCalloutProperty.visibleProperty());
   }

   public void onContinueButtonClicked() {
      this.onContinue.run();
   }

   public void onCancelButtonClicked() {
      this.onClose.run();
   }

   public void setContinueAction(Runnable continueAction) {
      this.onContinue = continueAction;
   }

   public void setCloseAction(Runnable closeAction) {
      this.onClose = closeAction;
   }

   public void setIconProperty(BdIcon icon) {
      this.iconProperty.setIcon(icon);
   }

   public void setDescriptionSplit1Text(StringBinding descriptionText) {
      this.descriptionSplit1.bind(descriptionText);
   }

   public void setDescriptionSplit2Text(StringBinding descriptionText) {
      if (descriptionText != null) {
         this.descriptionSplit2.bind(descriptionText);
      }
   }

   public void setFileNameText(StringBinding descriptionText) {
      this.fileName.bind(descriptionText);
   }

   public ServiceCaseDialogTexts textProperties() {
      return this.textProperties;
   }

   public StringProperty descriptionSplit1() {
      return this.descriptionSplit1;
   }

   public StringProperty descriptionSplit2() {
      return this.descriptionSplit2;
   }

   public StringProperty fileName() {
      return this.fileName;
   }

   public BdIconViewProperty iconProperty() {
      return this.iconProperty;
   }

   public BdListProperty listBlackProperty() {
      return this.listBlackProperty;
   }

   public BdListProperty listBikeInfoProperty() {
      return this.listBikeInfoProperty;
   }

   public BdListProperty listBctInfoProperty() {
      return this.listBctInfoProperty;
   }

   public BdListProperty listBbpInfoProperty() {
      return this.listBbpInfoProperty;
   }

   public BdCalloutProperty noBctOrBikeWarningCalloutProperty() {
      return this.noBctOrBikeWarningCalloutProperty;
   }

   public BdCalloutProperty noBbpInfoWarningCalloutProperty() {
      return this.noBbpInfoWarningCalloutProperty;
   }

   public void setTxtConfirmTermsAndConditionsPre(StringBinding descriptionText) {
      this.txtConfirmTermsAndConditionsPre.bind(descriptionText);
   }

   public StringProperty txtConfirmTermsAndConditionsPre() {
      return this.txtConfirmTermsAndConditionsPre;
   }

   public Boolean getIsContextSPPropertyNow() {
      return this.serviceCaseDialogModel.getIsSpContext();
   }

   public BdButtonProperty getContinueButtonProperty() {
      return this.continueButtonProperty;
   }

   public BdButtonProperty getAbortButtonProperty() {
      return this.abortButtonProperty;
   }

   public BdLabelTextProperty getCaseIdProperty() {
      return this.caseIdProperty;
   }
}
