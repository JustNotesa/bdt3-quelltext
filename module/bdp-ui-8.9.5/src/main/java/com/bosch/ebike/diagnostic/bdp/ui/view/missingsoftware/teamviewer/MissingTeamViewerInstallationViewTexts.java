package com.bosch.ebike.diagnostic.bdp.ui.view.missingsoftware.teamviewer;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "MissingTeamViewerInstallationView")
public interface MissingTeamViewerInstallationViewTexts extends TextProperties {
   StringBinding description();

   StringBinding title();
}
