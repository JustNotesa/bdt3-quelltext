package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ComponentUpdateView")
public interface ComponentUpdateViewTexts extends TextProperties {
   StringBinding infoTextTitle();

   StringBinding multiComponent();

   StringBinding singleComponent();

   StringBinding toolbarTitle();

   StringBinding warningMessage();

   StringBinding warningCompleteMessage();

   StringBinding startButtonText();

   StringBinding componentListTitle();

   StringBinding componentListHeader();

   StringBinding completeExitButtonText();

   StringBinding failedExitButtonText();

   StringBinding forceUpdateText();

   StringBinding forceUpdateTooltip();

   StringBinding categoryDefaultText();

   StringBinding textOverviewStatusCollectingDataText();

   StringBinding textOverviewStatusLoadingText();

   StringBinding textOverviewStatusUpToDateText();

   StringBinding textOverviewStatusNoReleaseSetsAvailable();

   StringBinding textOverviewStatusErrorText();

   StringBinding textUpdateSetCategoryButtonText();

   StringBinding textContinueButtonText();

   StringBinding errorDownloadFailed();

   StringBinding errorDownloadFailedUserHint();

   StringBinding errorFlashingBikeFailed();

   StringBinding errorGeneralError();

   StringBinding errorLowBrcCharge();

   StringBinding errorUserHint();

   StringBinding txtConnectBikeHint();

   StringBinding bdpUpdateRequiredInfo();
}
