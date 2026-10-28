package com.bosch.ebike.diagnostic.bdp.ui.view.login;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ObcStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.LoginParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.LoginTask;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.Login;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.CurrentLicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Methods.GetObcStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.Methods.GetUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.view.help.HelpViewTexts;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(LoginViewModel.class);
   public static final long DELAY_DISABLE_LOGIN_BUTTON_MS = 5000L;
   public static final String USER_INFORMATION_LABEL_ID = "lblUserInformation";
   public static final String EMAIL_TEXTFIELD_ID = "txtEMailAddress";
   public static final String PASSW_TEXTFIELD_ID = "txtPassword";
   public static final String REMAIN_SIGNED_IN_CHECKBOX_ID = "chkRemainSignedIn";
   public static final String FORGOT_HYPERLINK_ID = "hlinkForgotPassword";
   public static final String NOT_REGISTERED_HYPERLINK_ID = "hlinkNotRegistered";
   private final TaskFactory taskFactory;
   private final BdPropertiesFactory propertiesFactory;
   private final BrowserStarter browserStarter;
   private LoginTexts textProperties;
   private HelpViewTexts helpTextProperties;
   private final StringProperty descriptionText = new SimpleStringProperty();
   private final StringProperty descriptionIfNoValidLicenseText = new SimpleStringProperty();
   private final BooleanProperty visibilityCancelButton = new SimpleBooleanProperty(true);
   private final BooleanProperty loginButtonDisabled = new SimpleBooleanProperty(false);
   private final BooleanProperty isIbd = new SimpleBooleanProperty(false);
   private final BooleanProperty isLocalIbdLicenseValid = new SimpleBooleanProperty(false);
   @Inject
   protected UiParticipantMixin uiParticipantMixin;
   private Runnable cancelCallback = () -> {};
   private Runnable loginSuccessfulCallback = () -> {};
   private Runnable loginFailedCallback = () -> {};
   private Command openPrivacyNotesAction;

   @Inject
   public LoginViewModel(BdPropertiesFactory propertiesFactory, TaskFactory taskFactory, BrowserStarter browserStarter) {
      this.propertiesFactory = propertiesFactory;
      this.taskFactory = taskFactory;
      this.browserStarter = browserStarter;
   }

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(LoginTexts.class);
      this.helpTextProperties = this.propertiesFactory.createTextProperties(HelpViewTexts.class);
      this.bindPrivacyNotesLink();
   }

   @Override
   public void load() {
      this.loginButtonDisabled.setValue(false);
      this.uiParticipantMixin.subscribeToDataPointAndReadFromUi(CurrentRole.INSTANCE, roleType -> {
         if (roleType != null) {
            this.isIbd.setValue(roleType.isIbd());
         }
      });
      this.uiParticipantMixin.subscribeToDataPointAndReadFromUi(CurrentLicenseState.INSTANCE, state -> {
         if (state != null) {
            this.isLocalIbdLicenseValid.setValue(state.isLicenseValid());
         }
      });
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.uiParticipantMixin.getAllOpenSubscriptions().forEach(this.uiParticipantMixin::unsubscribeAll);
   }

   public LoginTexts getTextProperties() {
      return this.textProperties;
   }

   public HelpViewTexts getHelpTextProperties() {
      return this.helpTextProperties;
   }

   public StringProperty descriptionTextProperty() {
      return this.descriptionText;
   }

   public StringProperty descriptionIfNoValidLicenseTextProperty() {
      return this.descriptionIfNoValidLicenseText;
   }

   public BooleanProperty visibilityCancelButtonProperty() {
      return this.visibilityCancelButton;
   }

   public BooleanProperty loginButtonDisabledProperty() {
      return this.loginButtonDisabled;
   }

   public void customizeForSP() {
      this.visibilityCancelButton.unbind();
      this.visibilityCancelButton.setValue(false);
      this.descriptionText.unbind();
      this.descriptionText.bind(this.textProperties.txtDescriptionSP());
   }

   public void customizeForIBD() {
      this.visibilityCancelButton.unbind();
      this.visibilityCancelButton.bind(Bindings.and(this.isIbd, this.isLocalIbdLicenseValid));
      this.descriptionText.unbind();
      this.descriptionText.bind(this.textProperties.txtDescription());
      this.descriptionIfNoValidLicenseText.unbind();
      this.descriptionIfNoValidLicenseText.bind(this.textProperties.txtDescriptionNoValidLicense());
   }

   public void customizeForOEM() {
      this.visibilityCancelButton.unbind();
      this.visibilityCancelButton.setValue(true);
      this.descriptionText.unbind();
      this.descriptionText.bind(this.textProperties.txtDescription());
   }

   public void login(boolean stayLoggedIn) {
      LOGGER.info("Login action requested with parameter stayLoggedIn='{}'", stayLoggedIn);
      this.disableButtonForAFewSeconds();
      if (Objects.nonNull(this.getLoginTask())) {
         LOGGER.info("Kill already concurrently running login task");
         this.cancelLoginTaskAndSetToNull();
      }

      CompletableFuture<Unit> result = this.uiParticipantMixin
         .getBus()
         .rpcAsync(Login.INSTANCE, new LoginParameters(stayLoggedIn, this.browserStarter::browseTo), this::onLoginTaskFinished);
      this.uiParticipantMixin.getBus().write(LoginTask.INSTANCE, result);
   }

   protected void disableButtonForAFewSeconds() {
      LOGGER.trace("Disabling button for a few seconds to prevent double-clicks");
      this.loginButtonDisabled.setValue(true);
      this.taskFactory.create(() -> {}).onDoneUI(() -> this.loginButtonDisabled.setValue(false)).executeWithDelay(5000L);
   }

   private void onLoginTaskFinished(Either<ErrorResult, AccessToken> result) {
      LOGGER.info("Login task finished with result: '{}'", result);
      if (result.isRight()) {
         this.loginSuccessfulCallback.run();
      } else if (!(result.getLeft() instanceof Interrupted)) {
         this.loginFailedCallback.run();
      }

      this.uiParticipantMixin.getBus().write(LoginTask.INSTANCE, null);
   }

   public void getObcStatus(Consumer<ObcStatus> obcStatusConsumer) {
      this.uiParticipantMixin
         .getBus()
         .rpcAsync(
            GetObcStatus.INSTANCE,
            Unit.INSTANCE,
            (Consumer<Either<ErrorResult, ObcStatus>>) result -> result.handle(e -> LOGGER.error("Could not retrieve OBC's status: {}", e), obcStatusConsumer)
         );
   }

   private void bindPrivacyNotesLink() {
      this.openPrivacyNotesAction = new DelegateCommand(this::createOpenPrivacyNotesAction);
   }

   private Action createOpenPrivacyNotesAction() {
      return new Action() {
         @Override
         protected void action() {
            ExternalSystemUrl externalSystemUrl = LoginViewModel.this.isIbd.get()
               ? ExternalSystemUrl.DEALER_PORTAL_DATA_PROTECTION_NOTICES_IBD
               : ExternalSystemUrl.DEALER_PORTAL_DATA_PROTECTION_NOTICES_OEM;
            String privacyNotesURL = LoginViewModel.this.getPrivacyNotesURL(externalSystemUrl);

            try {
               LoginViewModel.this.browserStarter.browseTo(URI.create(privacyNotesURL));
               LoginViewModel.LOGGER.info("Show HTML page '{}'", privacyNotesURL);
            } catch (IOException e) {
               LoginViewModel.LOGGER.error("Showing privacy notes failed!", e);
            }
         }
      };
   }

   private String getPrivacyNotesURL(ExternalSystemUrl externalSystemUrl) {
      Either<ErrorResult, URL> result = this.uiParticipantMixin.getBus().rpcSync(GetUrl.INSTANCE, externalSystemUrl);
      return result.mapRight(URL::toExternalForm).orElse("");
   }

   protected Runnable getCancelCallback() {
      return this.cancelCallback;
   }

   public void setCancelCallback(Runnable cancelCallback) {
      this.cancelCallback = cancelCallback;
   }

   protected Runnable getLoginSuccessfulCallback() {
      return this.loginSuccessfulCallback;
   }

   public void setLoginSuccessfulCallback(Runnable loginSuccessfulCallback) {
      this.loginSuccessfulCallback = loginSuccessfulCallback;
   }

   protected Runnable getLoginFailedCallback() {
      return this.loginFailedCallback;
   }

   public void setLoginFailedCallback(Runnable loginFailedCallback) {
      this.loginFailedCallback = loginFailedCallback;
   }

   protected CompletableFuture<Unit> getLoginTask() {
      return this.uiParticipantMixin.getBus().read(LoginTask.INSTANCE);
   }

   protected void cancelLoginTaskAndSetToNull() {
      this.uiParticipantMixin.getBus().modify(LoginTask.INSTANCE, future -> {
         if (future != null) {
            future.cancel(true);
         }

         return null;
      });
   }

   public Command openPrivacyNotesAction() {
      return this.openPrivacyNotesAction;
   }

   public BooleanProperty isIbdProperty() {
      return this.isIbd;
   }
}
