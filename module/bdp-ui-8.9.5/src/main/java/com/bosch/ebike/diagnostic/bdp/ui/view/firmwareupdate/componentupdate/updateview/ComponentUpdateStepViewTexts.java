package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ComponentUpdateStepView")
public interface ComponentUpdateStepViewTexts extends TextProperties {
   StringBinding additionalComponents();

   StringBinding partialProgramming();

   StringBinding retryAdditionalComponents();

   StringBinding close();

   StringBinding cancel();

   StringBinding downloadHint();

   StringBinding flashSuccess();

   StringBinding flashingUserHint();

   StringBinding errorDownloadCancelled();

   StringBinding errorDownloadAborted();

   StringBinding errorDownloadAbortedUserHint();

   StringBinding errorFlashingFailed();

   StringBinding errorLowBrcCharge();

   StringBinding errorLowBbp1Charge();

   StringBinding errorLowBbp2Charge();

   StringBinding errorFlashingUserHint();

   StringBinding shortenedFlashingText();

   StringBinding bikeCanBeDisconnected();

   StringBinding completeProgrammingNotPossible();

   StringBinding disconnectedComponents();
}
