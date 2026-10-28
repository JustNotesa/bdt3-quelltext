package com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.success;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.LicenseRenewText;
import com.google.inject.Inject;

public class LicenseRenewSuccessViewModel implements BdViewModel {
   private final LicenseRenewText properties;
   private Runnable okClicked = () -> {};

   @Inject
   public LicenseRenewSuccessViewModel(BdPropertiesFactory bdProperties) {
      this.properties = bdProperties.createTextProperties(LicenseRenewText.class);
   }

   public LicenseRenewText getProperties() {
      return this.properties;
   }

   public void onOkButtonClicked() {
      this.okClicked.run();
   }

   public void setOkAction(Runnable okAction) {
      this.okClicked = okAction;
   }
}
