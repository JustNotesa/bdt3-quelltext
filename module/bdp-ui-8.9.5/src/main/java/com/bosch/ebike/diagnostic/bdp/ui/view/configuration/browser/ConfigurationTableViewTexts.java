package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfigurationTableView")
public interface ConfigurationTableViewTexts extends TextProperties {
   StringBinding columnHeaderPath();

   StringBinding columnHeaderConfiguration();

   StringBinding columnHeaderLine();

   StringBinding columnHeaderType();

   StringBinding columnHeaderGear();

   StringBinding columnHeaderSpeed();

   StringBinding contextEdit();

   StringBinding contextCopy();

   StringBinding contextCut();

   StringBinding contextPaste();

   StringBinding contextPasteTargetInvalid();

   StringBinding contextPathCopy();

   StringBinding contextExport();

   StringBinding contextDelete();

   StringBinding contextReleaseSingle();

   StringBinding contextReleaseMultiple();

   StringBinding contextRetractSingle();

   StringBinding contextRetractMultiple();

   StringBinding exportFileTitle();

   StringBinding warningDuplicateOemBikeModelId();

   StringBinding errorConfigurationInvalid();

   StringBinding errorConfigurationIncompatible();

   StringBinding warningConfigurationIncompatible();
}
