package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "RemoteSupportModeTileText")
public interface RemoteSupportModeTileTextProperties extends TextProperties {
   StringBinding heading();

   StringBinding activateModesText();

   StringBinding startupAssistModeLabel();
}
