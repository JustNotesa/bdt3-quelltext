package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updatecheckview;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ComponentUpdateView")
public interface ComponentUpdateCheckViewTexts extends TextProperties {
   StringBinding infoTextTitle();

   StringBinding singleComponent();

   StringBinding forceUpdateText();

   StringBinding forceUpdateTooltip();

   StringBinding categoryDefaultText();

   StringBinding textOverviewStatusCollectingDataText();

   StringBinding textOverviewStatusLoadingText();

   StringBinding textOverviewStatusUpToDateText();

   StringBinding textOverviewStatusErrorText();

   StringBinding textOverviewStatusRequestFailedText();

   StringBinding textUpdateSetCategoryButtonText();

   StringBinding textContinueButtonText();

   StringBinding bdpUpdateRequiredInfo();

   StringBinding toolUpdateAvailable();
}
