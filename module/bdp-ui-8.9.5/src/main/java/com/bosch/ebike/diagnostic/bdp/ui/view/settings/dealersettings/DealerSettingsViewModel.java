package com.bosch.ebike.diagnostic.bdp.ui.view.settings.dealersettings;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.SystemAliasFromCloud;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Methods.GetCurrentSystemAliasFromCloud;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Methods.UpdateSystemAlias;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.util.ExternalSystemUrlResolver;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.SubSettingsViewModel;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.common.base.Strings;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import java.util.function.Consumer;
import javax.inject.Inject;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DealerSettingsViewModel extends SubSettingsViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(DealerSettingsViewModel.class);
   private final DealerSettingsTexts textProperties;
   private final ExternalSystemUrlResolver externalSystemUrlResolver;
   private final BdLabelTextProperty deviceNameLabelTextProperty = new BdLabelTextProperty();
   private final BdButtonProperty sendToPortalButtonProperty = new BdButtonProperty();
   private final StringProperty deviceNameProperty = new SimpleStringProperty();
   private final BooleanProperty authenticatedProperty = new SimpleBooleanProperty();
   private final StringProperty settingsSaveButtonDeactivationText = new SimpleStringProperty();
   private final UiThreadDispatcher<String> deviceNameSetter;
   private final BooleanExpression deviceNameModificationOngoing;

   @Inject
   public DealerSettingsViewModel(
      BdPropertiesFactory propertiesFactory, ExternalSystemUrlResolver externalSystemUrlResolver, UiThreadDispatcher<String> deviceNameSetter
   ) {
      this.textProperties = propertiesFactory.createTextProperties(DealerSettingsTexts.class);
      this.externalSystemUrlResolver = externalSystemUrlResolver;
      this.deviceNameModificationOngoing = this.deviceNameProperty.isNotEqualTo(this.deviceNameLabelTextProperty.textProperty());
      this.deviceNameSetter = deviceNameSetter;
      deviceNameSetter.setCallback(deviceName -> {
         this.deviceNameProperty.set(deviceName);
         this.deviceNameLabelTextProperty.textProperty().set(deviceName);
      });
      this.initDeviceNameLabelText();
      this.initSendToPortalButton();
   }

   @Override
   public void load() {
      this.getParticipant().subscribeToDataPointAndReadFromUi(IsLoggedIn.INSTANCE, value -> this.authenticatedProperty.set(Boolean.TRUE.equals(value)));
   }

   @Override
   public void unload() {
      this.getParticipant().unsubscribeAllFromDataPoint(IsLoggedIn.INSTANCE);
   }

   void initDeviceNameLabelText() {
      this.deviceNameLabelTextProperty.labelTextProperty().bind(this.textProperties.deviceName());
      this.deviceNameLabelTextProperty.infoTextProperty().bind(this.textProperties.deviceNameInfo());
      ListenerHandle.<Boolean>createReadableFor(this.authenticatedProperty, authenticated -> {
         if (!Boolean.TRUE.equals(authenticated)) {
            this.deviceNameLabelTextProperty.textProperty().set(this.deviceNameProperty.get());
            this.deviceNameLabelTextProperty.deactivationTextProperty().bind(this.textProperties.deviceNameDeactivationWithoutLogin());
         } else {
            this.deviceNameLabelTextProperty.deactivationTextProperty().unbind();
            this.deviceNameLabelTextProperty.setDeactivationText(null);
         }
      }).readAndSubscribe();
      ListenerHandle.createReadableFor(this.deviceNameLabelTextProperty.textProperty(), this::clearVerification).subscribe();
      ListenerHandle.<Boolean>createReadableFor(this.deviceNameModificationOngoing, ongoing -> {
         if (Boolean.TRUE.equals(ongoing)) {
            this.deviceNameLabelTextProperty.setButton(BdIcon.CLOSE, () -> this.deviceNameLabelTextProperty.textProperty().set(this.deviceNameProperty.get()));
            this.settingsSaveButtonDeactivationText.bind(this.textProperties.saveButtonDeactivationReason());
         } else {
            this.deviceNameLabelTextProperty.buttonProperties().set(null);
            this.settingsSaveButtonDeactivationText.unbind();
            this.settingsSaveButtonDeactivationText.set(null);
         }
      }).readAndSubscribe();
      this.deviceNameLabelTextProperty.onEnterPressedProperty().set(() -> {
         if (!this.sendToPortalButtonProperty.isDisabled()) {
            this.sendToPortalButtonProperty.fireEvent(new ActionEvent());
         }
      });
      this.deviceNameLabelTextProperty.onEscapePressedProperty().set(() -> this.deviceNameLabelTextProperty.textProperty().set(this.deviceNameProperty.get()));
   }

   void initSendToPortalButton() {
      this.sendToPortalButtonProperty
         .disableProperty()
         .bind(this.deviceNameModificationOngoing.not().or(this.deviceNameLabelTextProperty.textProperty().isEmpty()));
      this.sendToPortalButtonProperty.labelTextProperty().bind(this.textProperties.sendToDealerPortal());
      this.sendToPortalButtonProperty.setOnAction(event -> {
         String newDeviceName = this.deviceNameLabelTextProperty.textProperty().get();
         this.sendDeviceNameToDealerPortal(newDeviceName);
      });
   }

   void loadSystemAliasFromCloud(Runnable postAction) {
      String alias = this.getParticipant().getBus().rpcSync(GetCurrentSystemAliasFromCloud.INSTANCE).orElse("");
      this.deviceNameSetter.callOnThread(alias);
      if (postAction != null) {
         postAction.run();
      }
   }

   private void loadSystemAliasFromDatapointFallbackToCloud() {
      String alias = this.getParticipant().getBus().read(SystemAliasFromCloud.INSTANCE);
      if (!Strings.isNullOrEmpty(alias)) {
         this.deviceNameSetter.callOnThread(alias);
      } else {
         LOGGER.warn("System alias was empty -- will update it from cloud");
         this.getParticipant()
            .getBus()
            .rpcAsync(
               GetCurrentSystemAliasFromCloud.INSTANCE,
               Unit.INSTANCE,
               (Consumer<Either<ErrorResult, String>>) result -> result.handle(EitherUtils.log(LOGGER, "Could not determine system alias from cloud"), this.deviceNameSetter::callOnThread)
            );
      }
   }

   void sendDeviceNameToDealerPortal(String newDeviceName) {
      this.getParticipant().getBus().rpcAsync(UpdateSystemAlias.INSTANCE, newDeviceName, (Consumer<Either<ErrorResult, IbdLicense.UpdateSystemAlias>>) result -> result.handle(error -> {
         LOGGER.error("Could not update system alias: {}", error);
         this.clearVerification();
         this.deviceNameLabelTextProperty.errorTextProperty().bind(this.textProperties.deviceNameError());
      }, updateSystemAlias -> {
         this.clearVerification();
         switch (updateSystemAlias) {
            case SYSTEM_ALIAS_UPDATED:
               this.loadSystemAliasFromCloud(() -> this.deviceNameLabelTextProperty.verifiedTextProperty().bind(this.textProperties.deviceNameAdapted()));
               break;
            case SYSTEM_ALIAS_CONFLICT:
               this.deviceNameLabelTextProperty.errorTextProperty().bind(this.textProperties.deviceNameConflict());
         }
      }));
   }

   void clearVerification() {
      this.deviceNameLabelTextProperty.errorTextProperty().unbind();
      this.deviceNameLabelTextProperty.setErrorText(null);
      this.deviceNameLabelTextProperty.verifiedTextProperty().unbind();
      this.deviceNameLabelTextProperty.setVerifiedText(null);
   }

   @Override
   public void onSave() {
   }

   @Override
   public void onCancel() {
      this.clearVerification();
      this.loadSystemAliasFromDatapointFallbackToCloud();
   }

   @Override
   public void onClose() {
      this.onCancel();
      super.onClose();
   }

   StringExpression dealerSettingsSectionText() {
      return this.textProperties.dealerSettings();
   }

   StringExpression licenseAssignmentText() {
      return this.textProperties.license();
   }

   BdLabelTextProperty deviceNameLabelTextProperty() {
      return this.deviceNameLabelTextProperty;
   }

   BdButtonProperty sendToPortalButtonProperty() {
      return this.sendToPortalButtonProperty;
   }

   StringExpression dealerPortalInfoText() {
      return this.textProperties.dealerPortalInformation();
   }

   StringExpression dealerPortalLinkText() {
      return this.textProperties.dealerPortal();
   }

   void goToDealerPortal() {
      this.externalSystemUrlResolver.openUrlInBrowser(ExternalSystemUrl.DEALER_PORTAL_LICENSING);
   }

   public StringExpression settingsSaveButtonDeactivationText() {
      return this.settingsSaveButtonDeactivationText;
   }

   public BooleanProperty isOnlineIbdProperty() {
      return this.authenticatedProperty;
   }
}
