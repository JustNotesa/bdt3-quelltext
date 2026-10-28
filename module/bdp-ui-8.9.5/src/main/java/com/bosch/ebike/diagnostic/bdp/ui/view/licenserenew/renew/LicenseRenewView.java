package com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.renew;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.LicenseRenewText;
import com.google.inject.Inject;
import javafx.animation.Interpolator;
import javafx.animation.RotateTransition;
import javafx.fxml.FXML;
import javafx.scene.CacheHint;
import javafx.util.Duration;

public class LicenseRenewView extends BdView<LicenseRenewViewModel> {
   @FXML
   private BdIconView icoRefresh;
   @FXML
   private BdLabel txtLicenseRenewHeader;
   @FXML
   private BdLabel txtLicenseRenew;
   @FXML
   private BdLabel txtUSBWarning;
   @Inject
   private UiThreadDispatcher<Boolean> startStopDispatcher;
   private RotateTransition rotateTransition;

   @Override
   public void doInitialize() {
      this.startStopDispatcher.setCallback(this::startStopAnimation);
      this.initText();
      this.initRotationAnimation();
   }

   private void initText() {
      LicenseRenewText properties = this.viewModel.getProperties();
      this.txtLicenseRenewHeader.textProperty().bind(properties.renewLicenseHeaderText());
      this.txtLicenseRenew.textProperty().bind(properties.renewLicenseText());
      this.txtUSBWarning.textProperty().bind(properties.warningDongle());
   }

   public void initRotationAnimation() {
      this.rotateTransition = new RotateTransition(Duration.seconds(1.5), this.icoRefresh);
      this.icoRefresh.setCache(true);
      this.icoRefresh.setCacheHint(CacheHint.ROTATE);
      this.rotateTransition.setFromAngle(0.0);
      this.rotateTransition.setToAngle(360.0);
      this.rotateTransition.setCycleCount(-1);
      this.rotateTransition.setInterpolator(Interpolator.LINEAR);
      this.startStopDispatcher.callOnThread(true);
   }

   public void destroyAnimation() {
      this.startStopDispatcher.callOnThread(false);
   }

   private void startStopAnimation(boolean shouldRun) {
      if (shouldRun) {
         this.rotateTransition.play();
      } else {
         this.rotateTransition.stop();
      }
   }

   public RotateTransition getRotateTransition() {
      return this.rotateTransition;
   }
}
