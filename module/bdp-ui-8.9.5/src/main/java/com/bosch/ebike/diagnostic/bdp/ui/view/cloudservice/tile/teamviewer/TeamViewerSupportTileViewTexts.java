package com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.teamviewer;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "TeamViewerSupportTileView")
public interface TeamViewerSupportTileViewTexts extends TextProperties {
   StringBinding heading();

   StringBinding runTeamViewer();
}
