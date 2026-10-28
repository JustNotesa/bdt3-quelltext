package com.bosch.ebike.diagnostic.bdp.ui.view.profile.login;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextReadOnly;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class LoginStateView extends BdView<LoginStateViewModel> {
   public static final String ICO_LOGGED_OUT = "icoLoggedOut";
   public static final String ICO_LOGGED_IN = "icoLoggedIn";
   public static final String LST_USER_DATA = "lstUserData";
   public static final String PAN_NOT_LOGGED_IN = "panNotLoggedIn";
   public static final String TXT_NOT_LOGGED_IN = "txtNotLoggedIn";
   public static final String TXT_NAME = "txtName";
   public static final String TXT_PHONE_NUMBER = "txtPhoneNumber";
   public static final String TXT_EMAIL = "txtEmail";
   public static final String BTN_LOGIN_LOGOUT = "btnLoginLogout";
   public static final String PAN_EDIT_PROFILE = "panEditProfile";
   public static final String TXT_PROFILE_CHANGE = "txtProfileChange";
   public static final String PAN_PROFILE_CHANGE = "panProfileChange";
   public static final String ICO_PROFILE_CHANGE = "icoProfileChange";
   public static final String BTN_EDIT_PROFILE = "btnEditProfile";
   @FXML
   private BdIconView icoLoggedOut;
   @FXML
   private BdIconView icoLoggedIn;
   @FXML
   private VBox lstUserData;
   @FXML
   private HBox panNotLoggedIn;
   @FXML
   private BdText txtNotLoggedIn;
   @FXML
   private BdLabelTextReadOnly txtName;
   @FXML
   private BdLabelTextReadOnly txtPhoneNumber;
   @FXML
   private BdLabelTextReadOnly txtEmail;
   @FXML
   private BdButton btnLoginLogout;
   @FXML
   private HBox panEditProfile;
   @FXML
   private BdText txtProfileChange;
   @FXML
   private HBox panProfileChange;
   @FXML
   private BdIconView icoProfileChange;
   @FXML
   private BdLink btnEditProfile;

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.initActions();
   }

   private void bindControls() {
      this.icoLoggedOut.visibleProperty().bind(this.viewModel.isAvatarLoggedOutVisibleManagedProperty());
      this.icoLoggedOut.managedProperty().bind(this.viewModel.isAvatarLoggedOutVisibleManagedProperty());
      this.icoLoggedIn.visibleProperty().bind(this.viewModel.isAvatarLoggedInVisibleManagedProperty());
      this.icoLoggedIn.managedProperty().bind(this.viewModel.isAvatarLoggedInVisibleManagedProperty());
      this.lstUserData.minHeightProperty().bind(this.viewModel.userDataPanelHeightProperty());
      this.lstUserData.maxHeightProperty().bind(this.viewModel.userDataPanelHeightProperty());
      this.panNotLoggedIn.visibleProperty().bind(this.viewModel.isNotLoggedInTextVisibleManagedProperty());
      this.panNotLoggedIn.managedProperty().bind(this.viewModel.isNotLoggedInTextVisibleManagedProperty());
      this.txtNotLoggedIn.textProperty().bind(this.viewModel.notLoggedInTextProperty());
      BdControlPropertyBinder.bind(this.txtName, this.viewModel.nameProperty());
      BdControlPropertyBinder.bind(this.txtPhoneNumber, this.viewModel.phoneNumberProperty());
      BdControlPropertyBinder.bind(this.txtEmail, this.viewModel.eMailProperty());
      this.panProfileChange.visibleProperty().bind(this.viewModel.editProfilePressedProperty());
      this.panProfileChange.managedProperty().bind(this.viewModel.editProfilePressedProperty());
      this.txtProfileChange.textProperty().bind(this.viewModel.profileChangesFromWeb());
      this.icoProfileChange.iconProperty().set(BdIcon.I_CIRCLE);
      this.viewModel.loginLogoutButton().assign(this.btnLoginLogout);
      this.btnLoginLogout.disableProperty().bindBidirectional(this.viewModel.logoutButtonDisabledProperty());
      this.panEditProfile.visibleProperty().bind(this.viewModel.editProfileProperty().visibleProperty());
      this.panEditProfile.managedProperty().bind(this.viewModel.editProfileProperty().managedProperty());
      BdControlPropertyBinder.bind(this.btnEditProfile, this.viewModel.editProfileProperty());
   }

   private void initActions() {
      this.btnLoginLogout.setOnAction(event -> this.viewModel.loginLogoutButtonAction().run());
      this.btnEditProfile.setOnAction(event -> this.viewModel.editProfileAction().run());
   }
}
