package com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.renew;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.LicenseRenewText;
import javax.inject.Inject;

public class LicenseRenewViewModel implements BdViewModel {
   private final LicenseRenewText properties;

   @Inject
   public LicenseRenewViewModel(BdPropertiesFactory propertiesFactory) {
      this.properties = propertiesFactory.createTextProperties(LicenseRenewText.class);
   }

   public LicenseRenewText getProperties() {
      return this.properties;
   }
}
