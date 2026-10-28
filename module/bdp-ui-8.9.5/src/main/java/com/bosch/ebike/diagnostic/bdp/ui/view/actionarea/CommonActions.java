package com.bosch.ebike.diagnostic.bdp.ui.view.actionarea;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;

public final class CommonActions {
   @Inject
   private BdPropertiesFactory propertiesFactory;
   private CommonActions.Properties props;

   protected CommonActions() {
   }

   public CommonActions.Properties getProps() {
      if (this.props == null) {
         this.props = this.propertiesFactory.createTextProperties(CommonActions.Properties.class);
      }

      return this.props;
   }

   @Bundle(tag = "diagnostic", prefix = "CommonActions")
   public interface Properties extends TextProperties {
      StringBinding descriptionTransferToBike();

      StringBinding reload();
   }
}
