package com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.canceled;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.LicenseRenewText;
import com.google.inject.Inject;

public class LicenseProcessCanceledViewModel implements BdViewModel {
   private final LicenseRenewText properties;
   private Runnable tryAgainClicked = () -> {};
   private Runnable cancelClicked = () -> {};

   @Inject
   public LicenseProcessCanceledViewModel(BdPropertiesFactory propertiesFactory) {
      this.properties = propertiesFactory.createTextProperties(LicenseRenewText.class);
   }

   public LicenseRenewText getProperties() {
      return this.properties;
   }

   public void onTryAgainClicked() {
      this.tryAgainClicked.run();
   }

   public void setTryAgainAction(Runnable tryAgainAction) {
      this.tryAgainClicked = tryAgainAction;
   }

   public void onCancelButtonClicked() {
      this.cancelClicked.run();
   }

   public void setCancelAction(Runnable cancelAction) {
      this.cancelClicked = cancelAction;
   }
}
