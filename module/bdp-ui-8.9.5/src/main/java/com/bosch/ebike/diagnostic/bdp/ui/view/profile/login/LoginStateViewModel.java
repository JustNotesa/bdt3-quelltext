package com.bosch.ebike.diagnostic.bdp.ui.view.profile.login;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.LogoutParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.Logout;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.Methods.DispatchEvent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.Methods.GetUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.UserProfileData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelTextReadOnlyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.BdLinkProperty;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.inject.Inject;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginStateViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(LoginStateViewModel.class);
   private static final double USER_DATA_PANEL_HEIGHT_IBD = 150.0;
   private static final double USER_DATA_PANEL_HEIGHT_OEM_SP = 45.0;
   private final BooleanProperty logoutButtonDisabled = new SimpleBooleanProperty(false);
   private final BooleanProperty isAvatarLoggedOutVisibleManaged = new SimpleBooleanProperty();
   private final BooleanProperty isAvatarLoggedInVisibleManaged = new SimpleBooleanProperty();
   private final DoubleProperty userDataPanelHeight = new SimpleDoubleProperty();
   private final StringProperty notLoggedInText = new SimpleStringProperty();
   private final BooleanProperty isNotLoggedInTextVisibleManaged = new SimpleBooleanProperty();
   private final BdLabelTextReadOnlyProperty name = new BdLabelTextReadOnlyProperty();
   private final BdLabelTextReadOnlyProperty phoneNumber = new BdLabelTextReadOnlyProperty();
   private final BdLabelTextReadOnlyProperty eMail = new BdLabelTextReadOnlyProperty();
   private final BooleanProperty editProfilePressed = new SimpleBooleanProperty(false);
   private final BdButtonProperty loginLogoutButton = new BdButtonProperty();
   private final BdLinkProperty editProfile = new BdLinkProperty();
   private final Runnable loginAction = this::onLoginAction;
   private final Runnable logoutAction = this::onLogoutAction;
   private final Runnable editProfileAction = this::onEditProfileAction;
   @Inject
   protected ParticipantMixin participantMixin;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   protected BrowserStarter browserStarter;
   private final LoginStateViewTexts textProperties;
   private final LoginStateModel loginStateModel;

   @Inject
   public LoginStateViewModel(BdPropertiesFactory propertiesFactory, LoginStateModel loginStateModel) {
      this.textProperties = propertiesFactory.createTextProperties(LoginStateViewTexts.class);
      this.loginStateModel = loginStateModel;
   }

   @Override
   public void init() {
      this.loginStateModel.startSubscriptions();
      this.bindStaticTexts();
      this.bindManagedToVisibleProperties();
      ListenerHandle.<Boolean>createReadableFor(this.loginStateModel.isLoggedIn(), val -> this.updateProfile()).readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(this.loginStateModel.isIbd(), val -> this.updateProfile()).readAndSubscribe();
      ListenerHandle.<UserProfileData>createReadableFor(this.loginStateModel.getProfileAdressProperty(), val -> this.updateProfile()).readAndSubscribe();
      ListenerHandle.<String>createReadableFor(this.loginStateModel.getUserNameProperty(), val -> this.updateProfile()).readAndSubscribe();
      this.updateState();
   }

   protected Bus getBus() {
      return this.participantMixin.getBus();
   }

   private void bindStaticTexts() {
      this.notLoggedInText.bind(this.textProperties.youAreNotLoggedIn());
      this.name.titleTextProperty().bind(this.textProperties.name());
      this.phoneNumber.titleTextProperty().bind(this.textProperties.phoneNumber());
      this.eMail.titleTextProperty().bind(this.textProperties.eMail());
      this.editProfile.textProperty().bind(this.textProperties.editProfile());
   }

   private void bindManagedToVisibleProperties() {
      this.name.managedProperty().bind(this.name.visibleProperty());
      this.phoneNumber.managedProperty().bind(this.phoneNumber.visibleProperty());
      this.eMail.managedProperty().bind(this.eMail.visibleProperty());
      this.editProfile.managedProperty().bind(this.editProfile.visibleProperty());
   }

   void updateState() {
      this.isAvatarLoggedOutVisibleManaged.bind(this.loginStateModel.isLoggedIn().not());
      this.isAvatarLoggedInVisibleManaged.bind(this.loginStateModel.isLoggedIn());
      this.userDataPanelHeight.bind(Bindings.createDoubleBinding(() -> this.loginStateModel.isIbd().get() ? 150.0 : 45.0, this.loginStateModel.isIbd()));
      this.isNotLoggedInTextVisibleManaged.bind(this.loginStateModel.isLoggedIn().not());
      this.name.visibleProperty().bind(this.loginStateModel.mayViewOrEdit());
      this.phoneNumber.visibleProperty().bind(this.loginStateModel.mayViewOrEdit());
      this.eMail.visibleProperty().bind(this.loginStateModel.isLoggedIn());
      this.loginLogoutButton.visibleProperty().bind(this.loginStateModel.isInOemWorkerModeProperty().not());
      this.loginLogoutButton.labelTextProperty().unbind();
      this.loginLogoutButton
         .labelTextProperty()
         .bind(
            Bindings.createStringBinding(
               () -> this.loginStateModel.isLoggedIn().get() ? this.textProperties.logout().get() : this.textProperties.boschGlobalLogin().get(),
               this.loginStateModel.isLoggedIn(),
               this.textProperties.boschGlobalLogin(),
               this.textProperties.logout()
            )
         );
      this.editProfile.visibleProperty().bind(this.loginStateModel.mayViewOrEdit());
   }

   void updateProfile() {
      if (this.loginStateModel.isLoggedIn().get()) {
         if (this.loginStateModel.isIbd().get()) {
            UserProfileData profileDto = this.loginStateModel.readProfileData();
            if (profileDto != null && profileDto.getIbd() != null && profileDto.getIbd().getLoggedInUser() != null) {
               String firstName = profileDto.getIbd().getLoggedInUser().getFirstName();
               String lastName = profileDto.getIbd().getLoggedInUser().getLastName();
               String phoneNr = profileDto.getIbd().getLoggedInUser().getPhoneNumber();
               this.name.valueTextProperty().set(firstName + " " + lastName);
               this.phoneNumber.valueTextProperty().set(phoneNr);
            }
         } else {
            this.editProfilePressed.set(false);
         }

         this.eMail.valueTextProperty().set(this.loginStateModel.readUserName());
      } else {
         this.editProfilePressed.set(false);
      }
   }

   private void disableLogoutButton() {
      LOGGER.trace("Disabling button for a few seconds to prevent double-clicks");
      this.logoutButtonDisabled.setValue(true);
   }

   private void onLogoutAction() {
      this.disableLogoutButton();
      LOGGER.info("Execute logout action");
      this.getBus().rpcAsync(Logout.INSTANCE, new LogoutParameters(true, this.browserStarter::browseTo), result -> {
         this.logoutButtonDisabled.setValue(false);
         result.handle(this::onLogoutFailure, aBoolean -> this.onLogoutSuccess());
      });
   }

   private void onLogoutFailure(ErrorResult errorResult) {
      EitherUtils.log(LOGGER, errorResult, "Logout unsuccessful");
   }

   private void onLogoutSuccess() {
      LOGGER.info("Logout successful");
   }

   protected void onLoginAction() {
      LOGGER.info("Execute login action");
      this.getBus().rpcSync(DispatchEvent.INSTANCE, Events.TRIGGER);
   }

   private void onEditProfileAction() {
      try {
         URL editProfileUrl = this.getEditProfileUrl();
         LOGGER.info("Open profile page: '{}'", editProfileUrl);
         this.editProfilePressed.set(true);
         this.browserStarter.browseTo(editProfileUrl.toURI());
      } catch (IOException | URISyntaxException ex) {
         LOGGER.warn("Failed to open profile page", ex);
      }
   }

   protected URL getEditProfileUrl() throws URISyntaxException {
      Either<ErrorResult, URL> urlObjectEither = this.getBus().rpcSync(GetUrl.INSTANCE, ExternalSystemUrl.DEALER_PORTAL_PROFILE);
      if (urlObjectEither.isLeft()) {
         throw new URISyntaxException("<URL missing>", "Error loading URL to profile");
      } else {
         return urlObjectEither.getRight();
      }
   }

   public BooleanProperty isAvatarLoggedOutVisibleManagedProperty() {
      return this.isAvatarLoggedOutVisibleManaged;
   }

   public BooleanProperty isAvatarLoggedInVisibleManagedProperty() {
      return this.isAvatarLoggedInVisibleManaged;
   }

   public DoubleProperty userDataPanelHeightProperty() {
      return this.userDataPanelHeight;
   }

   public StringProperty notLoggedInTextProperty() {
      return this.notLoggedInText;
   }

   public BooleanProperty isNotLoggedInTextVisibleManagedProperty() {
      return this.isNotLoggedInTextVisibleManaged;
   }

   public BdLabelTextReadOnlyProperty nameProperty() {
      return this.name;
   }

   public BdLabelTextReadOnlyProperty phoneNumberProperty() {
      return this.phoneNumber;
   }

   public BdLabelTextReadOnlyProperty eMailProperty() {
      return this.eMail;
   }

   public StringBinding profileChangesFromWeb() {
      return this.textProperties.profileChangesFromWeb();
   }

   public BdButtonProperty loginLogoutButton() {
      return this.loginLogoutButton;
   }

   public BooleanProperty logoutButtonDisabledProperty() {
      return this.logoutButtonDisabled;
   }

   public Runnable loginLogoutButtonAction() {
      return Boolean.TRUE.equals(this.loginStateModel.isLoggedIn().get()) ? this.logoutAction : this.loginAction;
   }

   public BdLinkProperty editProfileProperty() {
      return this.editProfile;
   }

   public BooleanProperty editProfilePressedProperty() {
      return this.editProfilePressed;
   }

   public Runnable editProfileAction() {
      return this.editProfileAction;
   }
}
