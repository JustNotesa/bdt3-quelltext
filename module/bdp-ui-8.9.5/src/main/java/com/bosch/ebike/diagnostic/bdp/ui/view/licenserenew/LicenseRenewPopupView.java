package com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.util.BdStyling;
import com.bosch.ebike.diagnostic.bdp.ui.data.licensing.LicenseRenewState;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.canceled.LicenseProcessCanceledView;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.canceled.LicenseProcessCanceledViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.donglestolen.DongleStolenView;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.donglestolen.DongleStolenViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.failed.LicenseProcessFailedView;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.failed.LicenseProcessFailedViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.renew.LicenseRenewView;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.renew.LicenseRenewViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.success.LicenseRenewSuccessView;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.success.LicenseRenewSuccessViewModel;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.beans.binding.When;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LicenseRenewPopupView extends BdView<LicenseRenewPopupViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(LicenseRenewPopupView.class);
   public static final String LICENCE_RENEW_VIEW = "licenseRenewView";
   public static final String BTN_TOOLBAR_CLOSE = "btnToolbarClose";
   public static final String CONTENT_LEFT_SIDE = "contentLeftSide";
   public static final String TXT_POPUP_HEADER = "txtPopupHeader";
   public static final String TXT_INFORMATION_DETAIL = "txtInformationDetail";
   public static final String TXT_INFORMATION_DONGLE_ID = "txtInformationDongleId";
   public static final String TXT_DONGLE_ID = "txtDongleId";
   public static final String TXT_INFORMATION_USER = "txtInformationUser";
   public static final String TXT_USER = "txtUser";
   @Inject
   BdFluentViewLoader viewLoader;
   @FXML
   private VBox licenseRenewView;
   @FXML
   private HBox panBanner;
   @FXML
   private BdButton btnToolbarClose;
   @FXML
   private StackPane contentLeftSide;
   @FXML
   private BdText txtPopupHeader;
   @FXML
   private BdLabel txtInformationDetail;
   @FXML
   private BdLabel txtInformationDongleId;
   @FXML
   private BdLabel txtDongleId;
   @FXML
   private BdLabel txtInformationUser;
   @FXML
   private BdLabel txtUser;
   private ChangeListener<Boolean> visibleChangeListener;

   @Override
   protected void doInitialize() {
      this.initText();
      this.initBanner();
      this.initLicenseRenewView();
      this.initLicenseRenewSuccessView();
      this.initLicenseProcessFailedView();
      this.initDongleStolenView();
      this.initLicenseProcessCanceledView();
   }

   private void initText() {
      LicenseRenewText properties = this.viewModel.getProperties();
      this.txtPopupHeader.textProperty().bind(properties.headerText());
      this.txtInformationDetail.textProperty().bind(properties.informationDetail());
      this.txtInformationDongleId.textProperty().bind(properties.informationDongleId());
      this.txtInformationUser.textProperty().bind(properties.informationUser());
      this.txtUser.textProperty().bind(this.viewModel.userNameProperty());
      this.txtDongleId.textProperty().bind(this.viewModel.dongleIDProperty());
      this.btnToolbarClose
         .visibleProperty()
         .bind(new When(this.viewModel.licenseStateProperty().isEqualTo(LicenseRenewState.RENEW)).then(false).otherwise(true));
      this.btnToolbarClose.setOnAction(e -> {
         LOGGER.info("Close icon clicked");
         this.viewModel.onCloseButtonAction();
      });
   }

   private void initBanner() {
      BdStyling.propagateFromEnum(this.panBanner, this.viewModel.licenseStateProperty());
   }

   private void initLicenseRenewView() {
      ViewTuple<LicenseRenewView, LicenseRenewViewModel> tuple = this.viewLoader.load(LicenseRenewView.class, this.viewModel.getLicenseRenewViewModel());
      this.contentLeftSide.getChildren().add(tuple.getView());
      tuple.getView().visibleProperty().bind(new When(this.viewModel.licenseStateProperty().isEqualTo(LicenseRenewState.RENEW)).then(true).otherwise(false));
      this.visibleChangeListener = (observable, oldValue, newValue) -> {
         if (!Boolean.TRUE.equals(newValue)) {
            tuple.getCodeBehind().destroyAnimation();
         } else {
            tuple.getCodeBehind().initRotationAnimation();
         }
      };
      tuple.getView().visibleProperty().addListener(new WeakChangeListener<>(this.visibleChangeListener));
   }

   private void initLicenseRenewSuccessView() {
      ViewTuple<LicenseRenewSuccessView, LicenseRenewSuccessViewModel> tuple = this.viewLoader
         .load(LicenseRenewSuccessView.class, this.viewModel.getLicenseRenewSuccessViewModel());
      this.contentLeftSide.getChildren().add(tuple.getView());
      tuple.getView().visibleProperty().bind(new When(this.viewModel.licenseStateProperty().isEqualTo(LicenseRenewState.SUCCESS)).then(true).otherwise(false));
   }

   private void initLicenseProcessFailedView() {
      ViewTuple<LicenseProcessFailedView, LicenseProcessFailedViewModel> tuple = this.viewLoader
         .load(LicenseProcessFailedView.class, this.viewModel.getLicenseProcessFailedViewModel());
      this.contentLeftSide.getChildren().add(tuple.getView());
      tuple.getView()
         .visibleProperty()
         .bind(new When(this.viewModel.licenseStateProperty().isEqualTo(LicenseRenewState.CLOUD_FAILED)).then(true).otherwise(false));
   }

   private void initDongleStolenView() {
      ViewTuple<DongleStolenView, DongleStolenViewModel> tuple = this.viewLoader.load(DongleStolenView.class, this.viewModel.getDongleStolenViewModel());
      this.contentLeftSide.getChildren().add(tuple.getView());
      tuple.getView()
         .visibleProperty()
         .bind(new When(this.viewModel.licenseStateProperty().isEqualTo(LicenseRenewState.DONGLE_STOLEN)).then(true).otherwise(false));
   }

   private void initLicenseProcessCanceledView() {
      ViewTuple<LicenseProcessCanceledView, LicenseProcessCanceledViewModel> tuple = this.viewLoader
         .load(LicenseProcessCanceledView.class, this.viewModel.getLicenseProcessCanceledViewModel());
      this.contentLeftSide.getChildren().add(tuple.getView());
      tuple.getView()
         .visibleProperty()
         .bind(new When(this.viewModel.licenseStateProperty().isEqualTo(LicenseRenewState.HSM_ERROR)).then(true).otherwise(false));
   }
}
