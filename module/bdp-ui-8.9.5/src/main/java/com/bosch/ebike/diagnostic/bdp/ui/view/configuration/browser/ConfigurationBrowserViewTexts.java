package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfigurationBrowserView")
public interface ConfigurationBrowserViewTexts extends TextProperties {
   StringBinding licenseReminderText();

   StringBinding titleSelection();

   StringBinding titleManagement();

   StringBinding compatibleOnlyLabel();

   StringBinding lblCancel();

   StringBinding lblOk();

   StringBinding lblNewContainer();

   StringBinding lblNewConfiguration();

   StringBinding lblSynchronize();

   StringBinding lblImport();

   StringBinding lblReadFromBike();

   StringBinding lblWriteToBike();

   StringBinding listAll();

   StringBinding bikeProductionContainer();

   StringBinding discardPopupTitle();

   StringBinding discardPopupDescriptionSave();

   StringBinding discardPopupCancel();

   StringBinding discardPopupOkay();

   StringBinding duplicateConfigurationPopupTitle();

   StringBinding duplicateConfigurationPopupDescription();

   StringBinding copyFailure();

   StringBinding otherFailure();

   StringBinding importFailureHeader();

   StringBinding importFailureDescription();

   StringBinding incompatibleBdpVersion();

   StringBinding exportFailureHeader();

   StringBinding exportFailureDescription();

   StringBinding singleConfigsAmount();

   StringBinding multipleConfigsAmount();

   StringBinding singleSelectedConfigsAmount();

   StringBinding multipleSelectedConfigsAmount();

   StringBinding containerContainsTooManyConfigurationsForImport();

   StringBinding containerContainsTooManyConfigurationsForExport();

   StringBinding progressSpinnerTooltip();
}
