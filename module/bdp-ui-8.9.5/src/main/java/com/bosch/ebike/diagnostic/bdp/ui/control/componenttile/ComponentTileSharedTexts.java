package com.bosch.ebike.diagnostic.bdp.ui.control.componenttile;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "DiagnosticOverviewViewModel")
public interface ComponentTileSharedTexts extends TextProperties {
   StringBinding resolveConflict();
}
