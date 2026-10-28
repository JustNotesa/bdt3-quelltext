package com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.ibd;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "DealerDetailsView")
public interface DealerDetailsViewTexts extends TextProperties {
   StringBinding title();

   StringBinding customerNumberHeading();

   StringBinding dealerNameHeading();

   StringBinding addLogo();

   StringBinding removeLogo();
}
