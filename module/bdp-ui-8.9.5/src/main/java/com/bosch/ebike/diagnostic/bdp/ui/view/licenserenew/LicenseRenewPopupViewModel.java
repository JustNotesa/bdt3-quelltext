package com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.UserName;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.data.licensing.LicenseRenewState;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.canceled.LicenseProcessCanceledViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.donglestolen.DongleStolenViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.failed.LicenseProcessFailedViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.renew.LicenseRenewViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.success.LicenseRenewSuccessViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.domain.hsm.Hsm.Methods.GetSerialNumber;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javax.inject.Inject;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LicenseRenewPopupViewModel extends BdModuleViewModel {
   protected static final Logger LOGGER = LoggerFactory.getLogger(LicenseRenewPopupViewModel.class);
   private final LicenseRenewText properties;
   public static final String DONGLE_ID_NOT_CONNECTED = "-";
   private final LicenseRenewViewModel licenseRenewViewModel;
   private final LicenseRenewSuccessViewModel licenseRenewSuccessViewModel;
   private final LicenseProcessFailedViewModel licenseProcessFailedViewModel;
   private final DongleStolenViewModel dongleStolenViewModel;
   private final LicenseProcessCanceledViewModel licenseProcessCanceledViewModel;
   private final ObjectProperty<LicenseRenewState> licenseState = new SimpleObjectProperty<>(LicenseRenewState.RENEW);
   private final StringProperty userName = new SimpleStringProperty("");
   private final StringProperty dongleID = new SimpleStringProperty("");
   private Runnable closeAction = () -> {};

   @Inject
   public LicenseRenewPopupViewModel(
      BdPropertiesFactory propertiesFactory,
      LicenseRenewViewModel licenseRenewViewModel,
      LicenseRenewSuccessViewModel licenseRenewSuccessViewModel,
      LicenseProcessFailedViewModel licenseProcessFailedViewModel,
      DongleStolenViewModel dongleStolenViewModel,
      LicenseProcessCanceledViewModel licenseProcessCanceledViewModel,
      Bus bus,
      UIExecutor uiExecutor
   ) {
      super(bus, uiExecutor, ModuleId.LICENSE_RENEW_POPUP);
      this.properties = propertiesFactory.createTextProperties(LicenseRenewText.class);
      this.licenseRenewViewModel = licenseRenewViewModel;
      this.licenseRenewSuccessViewModel = licenseRenewSuccessViewModel;
      this.licenseProcessFailedViewModel = licenseProcessFailedViewModel;
      this.dongleStolenViewModel = dongleStolenViewModel;
      this.licenseProcessCanceledViewModel = licenseProcessCanceledViewModel;
      ListenerHandle.<LicenseRenewState>createReadableFor(this.licenseState, state -> {
         if (state == LicenseRenewState.HSM_ERROR) {
            this.setDongleID("-");
         }
      }).readAndSubscribe();
   }

   @Override
   public void load() {
      this.getParticipant().subscribeToDataPointAndRead(CurrentRole.INSTANCE, this::updateDongleData);
   }

   @Override
   public void unload() {
      this.getParticipant().getAllOpenSubscriptions().forEach(this.getParticipant()::unsubscribeAll);
   }

   protected void updateDongleData(RoleType role) {
      if (role != null && (role.isOem() || role == RoleType.SP)) {
         String dongleId = this.getBus().rpcSync(GetSerialNumber.INSTANCE, Unit.INSTANCE).orElse("-");
         String userMail = this.getBus().read(UserName.INSTANCE);
         this.getUIExecutor().execute(() -> this.dongleIDProperty().set(dongleId));
         this.getUIExecutor().execute(() -> this.userNameProperty().set(userMail));
      }
   }

   public LicenseRenewText getProperties() {
      return this.properties;
   }

   public LicenseRenewViewModel getLicenseRenewViewModel() {
      return this.licenseRenewViewModel;
   }

   public LicenseRenewSuccessViewModel getLicenseRenewSuccessViewModel() {
      return this.licenseRenewSuccessViewModel;
   }

   public LicenseProcessFailedViewModel getLicenseProcessFailedViewModel() {
      return this.licenseProcessFailedViewModel;
   }

   public DongleStolenViewModel getDongleStolenViewModel() {
      return this.dongleStolenViewModel;
   }

   public LicenseProcessCanceledViewModel getLicenseProcessCanceledViewModel() {
      return this.licenseProcessCanceledViewModel;
   }

   public LicenseRenewState getLicenseState() {
      return this.licenseState.get();
   }

   public ObjectProperty<LicenseRenewState> licenseStateProperty() {
      return this.licenseState;
   }

   public void setLicenseState(LicenseRenewState licenseState) {
      this.licenseState.set(licenseState);
   }

   public void onCloseButtonAction() {
      this.closeAction.run();
   }

   public void setCloseIconAction(Runnable okAction) {
      this.closeAction = okAction;
   }

   public String getUserName() {
      return this.userName.get();
   }

   public StringProperty userNameProperty() {
      return this.userName;
   }

   public void setUserName(String userName) {
      this.userName.set(userName);
   }

   public String getDongleID() {
      return this.dongleID.get();
   }

   public StringProperty dongleIDProperty() {
      return this.dongleID;
   }

   public void setDongleID(String dongleID) {
      this.dongleID.set(dongleID);
   }

   public void setCanceledViewTryAgainButtonClicked(Runnable canceledViewTryAgainButtonAction) {
      this.licenseProcessCanceledViewModel.setTryAgainAction(canceledViewTryAgainButtonAction);
   }

   public void setCanceledViewCancelButtonClicked(Runnable canceledViewCancelButtonAction) {
      this.licenseProcessCanceledViewModel.setCancelAction(canceledViewCancelButtonAction);
   }

   public void setFailedViewTryAgainButtonClicked(Runnable failedViewTryAgainButtonAction) {
      this.licenseProcessFailedViewModel.setTryAgainAction(failedViewTryAgainButtonAction);
   }

   public void setFailedViewCancelButtonClicked(Runnable failedViewCancelButtonAction) {
      this.licenseProcessFailedViewModel.setCancelAction(failedViewCancelButtonAction);
      this.dongleStolenViewModel.setCloseAction(failedViewCancelButtonAction);
   }

   public void setSuccessViewOkButtonClicked(Runnable successViewOkButtonAction) {
      this.licenseRenewSuccessViewModel.setOkAction(successViewOkButtonAction);
   }
}
