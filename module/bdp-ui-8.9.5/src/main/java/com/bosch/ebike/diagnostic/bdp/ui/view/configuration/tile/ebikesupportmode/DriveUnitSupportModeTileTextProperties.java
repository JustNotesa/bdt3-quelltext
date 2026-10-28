package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "EBikeSupportModeTile")
public interface DriveUnitSupportModeTileTextProperties extends TextProperties {
   StringBinding heading();

   StringBinding lockMode();

   StringBinding supportModeChoice();

   StringBinding noChangeModi();
}
