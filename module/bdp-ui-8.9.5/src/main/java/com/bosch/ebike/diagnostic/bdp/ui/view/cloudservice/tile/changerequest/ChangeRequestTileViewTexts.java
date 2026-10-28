package com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.changerequest;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ChangeRequestTileView")
public interface ChangeRequestTileViewTexts extends TextProperties {
   StringBinding changeRequest();

   StringBinding operationNumber();

   StringBinding loadRequest();

   StringBinding config();

   StringBinding errorLoadingIbdConfigDescription();

   StringBinding errorLoadingIbdConfigDescriptionOutdatedBdp();

   StringBinding downloadingHeader();

   StringBinding downloadingBody();

   StringBinding requestAlreadyRejected();
}
