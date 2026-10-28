package com.bosch.ebike.diagnostic.bdp.ui.view.license;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.LogoutParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.Logout;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.LicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.UpdateSystemAlias;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.CurrentLicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.DeviceName;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.util.ApplicationUtils;
import com.bosch.ebike.diagnostic.bdp.ui.util.ExternalSystemUrlResolver;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javax.inject.Inject;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LicensePopUpViewModel extends BdModuleViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(LicensePopUpViewModel.class);
   private final ExternalSystemUrlResolver externalSystemUrlResolver;
   private final List<StringBinding> reasonsList;
   private final LicenseText textProperties;
   private final Bus bus;
   private final BdLabelTextProperty deviceNameLabelProperty = new BdLabelTextProperty();
   private final BooleanProperty hasValidLicense = new SimpleBooleanProperty(false);
   private final BooleanProperty hasSystemAliasDefinedOnCloud = new SimpleBooleanProperty(true);
   private final StringBinding description;
   private final StringBinding subDescription;
   private final BooleanProperty btnOkDisabledProperty = new SimpleBooleanProperty();
   private final BdText licenseAssignError = new BdText();
   private final BrowserStarter browserStarter;
   private Runnable closePopupCallback = () -> {};

   @Inject
   public LicensePopUpViewModel(
      BdPropertiesFactory propertiesFactory,
      Bus bus,
      UIExecutor uiExecutor,
      LanguageWrapper languageWrapper,
      ExternalSystemUrlResolver externalSystemUrlResolver,
      BrowserStarter browserStarter
   ) {
      super(bus, uiExecutor, ModuleId.LICENSE_POPUP);
      this.bus = bus;
      this.externalSystemUrlResolver = externalSystemUrlResolver;
      this.browserStarter = browserStarter;
      this.textProperties = propertiesFactory.createTextProperties(LicenseText.class);
      this.description = Bindings.createStringBinding(
         () -> this.createDescriptionText(this.hasSystemAliasDefinedOnCloud.get(), this.hasValidLicense.get()),
         this.hasSystemAliasDefinedOnCloud,
         this.hasValidLicense,
         languageWrapper.selectedLanguageProperty()
      );
      this.subDescription = Bindings.createStringBinding(
         () -> this.createSubDescriptionText(this.hasSystemAliasDefinedOnCloud.get(), this.hasValidLicense.get()),
         this.hasSystemAliasDefinedOnCloud,
         this.hasValidLicense,
         languageWrapper.selectedLanguageProperty()
      );
      this.reasonsList = new ArrayList<>();
      this.reasonsList.add(this.textProperties.licenseAvailableAfterOption1());
      this.reasonsList.add(this.textProperties.licenseAvailableAfterOption2());
   }

   @Override
   public void init() {
      super.init();
      this.initDeviceInput();
      this.updatePropertiesFromState();
   }

   @Override
   public void load() {
      super.load();
      this.updatePropertiesFromState();
   }

   private void updatePropertiesFromState() {
      LicenseState state = this.getBus().read(CurrentLicenseState.INSTANCE);
      SystemAliasState systemAliasState = this.getBus()
         .read(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.SystemAliasState.INSTANCE);
      this.hasValidLicense.set(state != null && state.isLicenseValid());
      this.hasSystemAliasDefinedOnCloud.set(systemAliasState == SystemAliasState.CONFIRMED);
   }

   private void initDeviceInput() {
      this.deviceNameLabelProperty.visibleProperty().bind(this.hasSystemAliasDefinedOnCloud.not().and(this.hasValidLicense));
      this.deviceNameLabelProperty.labelTextProperty().bind(this.textProperties.deviceName());
      this.deviceNameLabelProperty.textProperty().set(this.getThisComputerName());
      this.deviceNameLabelProperty.managedProperty().bind(this.deviceNameLabelProperty.visibleProperty());
      this.deviceNameLabelProperty.textProperty().addListener((observable, oldValue, newValue) -> {
         if (!StringUtils.equals(oldValue, newValue)) {
            this.validateTextAfterTextInputChanged();
         }
      });
      this.validateTextAfterTextInputChanged();
   }

   private String getThisComputerName() {
      return this.bus.read(DeviceName.INSTANCE);
   }

   private void validateTextAfterTextInputChanged() {
      this.deviceNameLabelProperty().errorContentProperty().set(null);
      this.btnOkDisabledProperty.set(StringUtils.isEmpty(this.deviceNameLabelProperty.textProperty().get()));
   }

   private String createDescriptionText(Boolean isSystemAliasDefinedOnCloud, Boolean hasValidLicense) {
      if (!Boolean.TRUE.equals(hasValidLicense)) {
         return this.textProperties.licenseNotAssignedLabel().get();
      } else {
         return !Boolean.TRUE.equals(isSystemAliasDefinedOnCloud)
            ? this.textProperties.licenseAssignedLabel().get()
            : this.textProperties.licenseNotAssignedLabel().get();
      }
   }

   private String createSubDescriptionText(Boolean isSystemAliasDefinedOnCloud, Boolean hasValidLicense) {
      if (!Boolean.TRUE.equals(hasValidLicense)) {
         return this.textProperties.licenseAvailableAfter().get();
      } else {
         return !Boolean.TRUE.equals(isSystemAliasDefinedOnCloud)
            ? this.textProperties.insertNewItemLbl().get()
            : this.textProperties.licenseAvailableAfter().get();
      }
   }

   public StringBinding title() {
      return this.textProperties.titleLabel();
   }

   public StringBinding description() {
      return this.description;
   }

   public StringBinding subDescription() {
      return this.subDescription;
   }

   public StringBinding infoLink() {
      return this.textProperties.infoTextLabelLink();
   }

   public StringBinding info() {
      return this.textProperties.infoTextLabel();
   }

   public StringBinding buttonLogoutText() {
      return this.textProperties.logout();
   }

   public StringBinding buttonCheckText() {
      return this.textProperties.buttonOkText();
   }

   public StringBinding buttonShutdownText() {
      return this.textProperties.buttonCancelText();
   }

   public List<StringBinding> reasonsList() {
      return this.reasonsList;
   }

   public ReadOnlyBooleanProperty btnOkDisabledProperty() {
      return this.btnOkDisabledProperty;
   }

   public BdLabelTextProperty deviceNameLabelProperty() {
      return this.deviceNameLabelProperty;
   }

   public void setClosePopupCallback(Runnable closePopupCallback) {
      this.closePopupCallback = closePopupCallback;
   }

   protected void openDealerPortal() {
      this.externalSystemUrlResolver.openUrlInBrowser(ExternalSystemUrl.DEALER_PORTAL_LICENSING);
   }

   protected void logout() {
      LOGGER.info("Execute logout action");
      this.getBus()
         .rpcAsync(
            Logout.INSTANCE,
            new LogoutParameters(true, this.browserStarter::browseTo),
            (Consumer<Either<ErrorResult, Boolean>>) result -> result.handle(EitherUtils.log(LOGGER), aBoolean -> LOGGER.info("Logout successfull"))
         );
   }

   protected void closeTool() {
      ApplicationUtils.shutdownApplication(0);
   }

   protected void updateSystemAlias(String systemAlias) {
      this.getBus()
         .rpcAsync(
            com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Methods.UpdateSystemAlias.INSTANCE,
            systemAlias,
            this::handleUpdateSystemAlias
         );
   }

   protected void handleUpdateSystemAlias(Either<ErrorResult, UpdateSystemAlias> result) {
      this.licenseAssignError.textProperty().unbind();
      if (result.isLeft()) {
         this.btnOkDisabledProperty.set(true);
         this.licenseAssignError.textProperty().bind(this.textProperties.generalError());
         this.deviceNameLabelProperty.getValidationImpl().setErrorContent(this.licenseAssignError);
         LOGGER.error("System alias set successfully: {}", result);
      } else {
         if (result.getRight().equals(UpdateSystemAlias.SYSTEM_ALIAS_CONFLICT)) {
            this.btnOkDisabledProperty.set(true);
            this.licenseAssignError.textProperty().bind(this.textProperties.deviceForbidden());
            this.deviceNameLabelProperty.getValidationImpl().setErrorContent(this.licenseAssignError);
            LOGGER.error("System alias could not be saved: {}", result);
         } else {
            LOGGER.info("System alias set successfully: {}", result);
            this.closePopupCallback.run();
         }
      }
   }
}
