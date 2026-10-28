package com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.donglestolen;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.LicenseRenewText;
import com.google.inject.Inject;

public class DongleStolenViewModel implements BdViewModel {
   private final LicenseRenewText licenseRenewText;
   private Runnable closeClicked = () -> {};

   @Inject
   public DongleStolenViewModel(BdPropertiesFactory bdProperties) {
      this.licenseRenewText = bdProperties.createTextProperties(LicenseRenewText.class);
   }

   public LicenseRenewText getLicenseRenewText() {
      return this.licenseRenewText;
   }

   public void onCloseButtonClicked() {
      this.closeClicked.run();
   }

   public void setCloseAction(Runnable closeAction) {
      this.closeClicked = closeAction;
   }
}
