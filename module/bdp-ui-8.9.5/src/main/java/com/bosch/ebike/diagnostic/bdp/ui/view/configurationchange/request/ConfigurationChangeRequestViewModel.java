package com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.request;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.IbdToOemPayload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.UserName;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.control.textarea.BdTextAreaProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.ConfigurationChangeManager;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.common.base.Strings;
import java.io.File;
import java.nio.file.Files;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javax.inject.Inject;
import org.apache.commons.validator.routines.EmailValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationChangeRequestViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationChangeRequestViewModel.class);
   public static final int INTERNAL_REFERENCE_MAX_LENGTH = 100;
   private final Bus bus;
   private final ConfigurationChangeManager configurationChangeManager;
   private final BdPropertiesFactory propertiesFactory;
   private ConfigurationChangeRequestViewTexts textProperties;
   private final BdButtonProperty abortButtonProperty = new BdButtonProperty();
   private final BdButtonProperty submitButtonProperty = new BdButtonProperty();
   private final BdTextAreaProperty requestDetailsTextAreaProperty = new BdTextAreaProperty();
   private final BdCalloutProperty errorCalloutProperty = new BdCalloutProperty(CalloutType.ERROR);
   private final BdCalloutProperty bikeValidationErrorCalloutProperty = new BdCalloutProperty(CalloutType.ERROR);
   private final BdCalloutProperty bikeValidationWarningCalloutProperty = new BdCalloutProperty(CalloutType.WARNING);
   private final BdLabelTextProperty internalReferenceLabelTextProperty = new BdLabelTextProperty();
   private final BdLabelTextProperty eMailAddressLabelTextProperty = new BdLabelTextProperty();
   private final BdLabelTextProperty eMailAddressOemLabelTextProperty = new BdLabelTextProperty();
   private final BooleanProperty submitButtonEnabledProperty = new SimpleBooleanProperty(false);
   private final BdCheckboxProperty disclaimerCheckboxProperty = new BdCheckboxProperty();
   private Runnable switchToTransmissionSuccessCommand = () -> {};
   private Runnable errorCommand = () -> {};
   private Runnable closeCommand = () -> {};
   private String serviceCaseId;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private Settings settings;
   @Inject
   private EmailValidator emailValidator;
   @Inject
   ParticipantMixin mixin;
   final BooleanProperty driveUnitInApplicationMode = new SimpleBooleanProperty(false);
   final BooleanProperty absConfigured = new SimpleBooleanProperty(false);
   final BooleanProperty absInApplicationMode = new SimpleBooleanProperty(false);
   final BooleanExpression absConfiguredAndNotConnected = this.absConfigured.and(this.absInApplicationMode.not());
   private final BooleanBinding internalReferenceInvalid = this.internalReferenceLabelTextProperty.textProperty().length().greaterThan(100);

   @Inject
   public ConfigurationChangeRequestViewModel(Bus bus, ConfigurationChangeManager configurationChangeManager, BdPropertiesFactory propertiesFactory) {
      this.bus = bus;
      this.configurationChangeManager = configurationChangeManager;
      this.propertiesFactory = propertiesFactory;
   }

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(ConfigurationChangeRequestViewTexts.class);
      this.requestDetailsTextAreaProperty.labelTextProperty().bind(this.textProperties.detailsTextAreaHeader());
      this.internalReferenceLabelTextProperty.labelTextProperty().bind(this.textProperties.internalReferenceHeader());
      this.eMailAddressLabelTextProperty.labelTextProperty().bind(this.textProperties.eMailTextFieldHeader());
      this.eMailAddressOemLabelTextProperty.labelTextProperty().bind(this.textProperties.eMailOemTextFieldHeader());
      this.disclaimerCheckboxProperty.labelTextProperty().bind(this.textProperties.chbDisclaimerText());
      this.disclaimerCheckboxProperty.setMaxLines(0);
      this.submitButtonEnabledProperty
         .bind(
            this.requestDetailsTextAreaProperty
               .textProperty()
               .isNotEmpty()
               .and(this.eMailAddressLabelTextProperty.errorProperty().not())
               .and(this.eMailAddressOemLabelTextProperty.errorProperty().not())
               .and(this.disclaimerCheckboxProperty.selectedProperty())
               .and(this.bikeValidationErrorCalloutProperty.visibleProperty().not())
               .and(this.internalReferenceInvalid.not())
         );
      this.eMailAddressLabelTextProperty.textProperty().set(this.bus.read(UserName.INSTANCE));
      this.bindEmailLabelTextProperty(this.eMailAddressLabelTextProperty, false);
      this.bindEmailLabelTextProperty(this.eMailAddressOemLabelTextProperty, true);
      this.bindButtonProperties();
      this.errorCalloutProperty.managedProperty().bind(this.errorCalloutProperty.visibleProperty());
      this.errorCalloutProperty.visibleProperty().set(false);
      this.configureBikeValidationErrorCallout();
      this.configureBikeValidationWarning();
      this.configureInternalReferenceValidation();
   }

   private void configureInternalReferenceValidation() {
      this.internalReferenceLabelTextProperty
         .errorTextProperty()
         .bind(Bindings.when(this.internalReferenceInvalid).then(this.textProperties.internalReferenceTooLong()).otherwise((String)null));
   }

   private void configureBikeValidationErrorCallout() {
      this.bikeValidationErrorCalloutProperty.managedProperty().bind(this.bikeValidationErrorCalloutProperty.visibleProperty());
      this.bikeValidationErrorCalloutProperty.visibleProperty().bind(this.driveUnitInApplicationMode.not());
      this.bikeValidationErrorCalloutProperty.labelTextProperty().bind(this.textProperties.driveUnitNotConnectedError());
   }

   private void configureBikeValidationWarning() {
      this.bikeValidationWarningCalloutProperty.managedProperty().bind(this.bikeValidationWarningCalloutProperty.visibleProperty());
      this.bikeValidationWarningCalloutProperty.visibleProperty().bind(this.absConfiguredAndNotConnected);
      BdText bdText = new BdText();
      bdText.textProperty().bind(this.textProperties.absNotConnectedWarning());
      this.bikeValidationWarningCalloutProperty.labelTextProperty().bind(this.textProperties.absNotConnectedWarning());
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.mixin
         .subscribeToDataPointAndRead(
            DriveUnit.INSTANCE.getDataPoints().getConnectedState(),
            (Consumer<EConnectedState>)(bduConnectedState) -> this.driveUnitInApplicationMode.set(bduConnectedState == EConnectedState.APPLICATION)
         );
      this.mixin
         .subscribeToDataPointAndRead(
            AntiLockBrakeSystem.INSTANCE.getDataPoints().getConnectedState(),
            (Consumer<EConnectedState>)(absConnectedState) -> this.absInApplicationMode.set(absConnectedState == EConnectedState.APPLICATION)
         );
      this.mixin
         .subscribeToDataPointAndRead(
            DriveUnit.INSTANCE.getDataPoints().getFrontAntiLockBrakeSystemAssembled(),
            (Consumer<Boolean>)(absConfiguredNewValue) -> this.absConfigured.set(Boolean.TRUE.equals(absConfiguredNewValue))
         );
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
   }

   public ConfigurationChangeRequestViewTexts getTextProperties() {
      return this.textProperties;
   }

   private void bindButtonProperties() {
      this.abortButtonProperty.labelTextProperty().bind(this.textProperties.abortButton());
      this.submitButtonProperty.labelTextProperty().bind(this.textProperties.submitButton());
      this.submitButtonProperty.disableProperty().bind(this.submitButtonEnabledProperty.not());
   }

   private void bindEmailLabelTextProperty(BdLabelTextProperty eMailAddressLabelTextProperty, boolean mayBeEmpty) {
      ListenerHandle.<String>createReadableFor(eMailAddressLabelTextProperty.textProperty(), nv -> {
         if ((!Strings.isNullOrEmpty(nv) || !mayBeEmpty) && !this.emailValidator.isValid(nv)) {
            eMailAddressLabelTextProperty.errorTextProperty().bind(this.textProperties.emailValidationFailure());
         } else {
            eMailAddressLabelTextProperty.errorTextProperty().unbind();
            eMailAddressLabelTextProperty.errorTextProperty().set(null);
         }
      }).readAndSubscribe();
   }

   public BdCalloutProperty errorCalloutProperty() {
      return this.errorCalloutProperty;
   }

   public BdCalloutProperty bikeValidationErrorCalloutProperty() {
      return this.bikeValidationErrorCalloutProperty;
   }

   public BdCalloutProperty bikeValidationWarningCalloutProperty() {
      return this.bikeValidationWarningCalloutProperty;
   }

   public BdLabelTextProperty internalReferenceLabelTextProperty() {
      return this.internalReferenceLabelTextProperty;
   }

   public BdLabelTextProperty eMailAddressLabelTextProperty() {
      return this.eMailAddressLabelTextProperty;
   }

   public BdLabelTextProperty eMailAddressOemLabelTextProperty() {
      return this.eMailAddressOemLabelTextProperty;
   }

   public BdButtonProperty abortButtonProperty() {
      return this.abortButtonProperty;
   }

   public BdButtonProperty submitButtonProperty() {
      return this.submitButtonProperty;
   }

   public BdTextAreaProperty requestDetailsTextAreaProperty() {
      return this.requestDetailsTextAreaProperty;
   }

   public void onAbortButtonClicked() {
      this.closeCommand.run();
   }

   public void onSubmitButtonClicked() {
      this.errorCalloutProperty.visibleProperty().set(false);
      this.configurationChangeManager.composeRequestData().handle(ex -> {
         EitherUtils.log(LOGGER, ex, "Error reading bike data");
         this.switchToError(this.textProperties.errorReadingBikeData());
      }, this::onDataComposed);
   }

   private void onDataComposed(IbdToOemPayload payload) {
      File fileToPrintJson = null;
      if (this.settings.get(Setting.DebugSaveJsonToDisk)) {
         try {
            fileToPrintJson = Files.createTempFile("crIbdToOem", ".json").toFile();
         } catch (Exception e) {
            LOGGER.warn("Error saving configuration change request ibd to oem as json to file", e);
         }
      }

      CompletableFuture<Either<ErrorResult, String>> progressFuture = this.configurationChangeManager
         .uploadConfigurationAndCreateTicket(
            this.requestDetailsTextAreaProperty.textProperty().get(),
            this.internalReferenceLabelTextProperty.textProperty().get(),
            this.eMailAddressLabelTextProperty.textProperty().get(),
            this.eMailAddressOemLabelTextProperty.textProperty().get(),
            this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOemBikeId()),
            payload,
            fileToPrintJson
         );
      SubscribableProgress progress = SubscribableProgress.fromEitherFuture(progressFuture);
      BdPopupControl<Void> popup = this.popupProvider.getConfigurationProgressSpinner(new ProgressSpinnerTexts() {
         @Override
         public StringBinding header() {
            return ConfigurationChangeRequestViewModel.this.textProperties.uploadingHeader();
         }

         @Override
         public StringBinding progress() {
            return ConfigurationChangeRequestViewModel.this.textProperties.uploadingBody();
         }
      }, progress);
      popup.show();
      progressFuture.whenComplete((result, t) -> result.handle(ex -> {
         EitherUtils.log(LOGGER, ex, "Uploading eBike configuration to OBC failed!");
         this.uiExecutor.execute(() -> this.switchToError(this.textProperties.errorUploadingRequest()));
      }, caseId -> {
         this.serviceCaseId = caseId;
         this.uiExecutor.execute(this.switchToTransmissionSuccessCommand);
      }));
   }

   private void switchToError(StringBinding errorMessage) {
      this.errorCalloutProperty.labelTextProperty().bind(errorMessage);
      this.errorCalloutProperty.visibleProperty().set(true);
      this.errorCommand.run();
   }

   public String getServiceCaseId() {
      return this.serviceCaseId;
   }

   public void setSwitchToTransmissionSuccessAction(Runnable switchToTransmissionSuccessAction) {
      this.switchToTransmissionSuccessCommand = switchToTransmissionSuccessAction;
   }

   public void setErrorAction(Runnable errorAction) {
      this.errorCommand = errorAction;
   }

   public void setCloseAction(Runnable closeAction) {
      this.closeCommand = closeAction;
   }

   public BooleanProperty getSubmitButtonEnabledProperty() {
      return this.submitButtonEnabledProperty;
   }

   public BdCheckboxProperty getDisclaimerCheckboxProperty() {
      return this.disclaimerCheckboxProperty;
   }
}
