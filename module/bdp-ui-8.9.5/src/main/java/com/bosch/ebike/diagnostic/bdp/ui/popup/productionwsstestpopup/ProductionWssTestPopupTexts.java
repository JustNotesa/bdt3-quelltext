package com.bosch.ebike.diagnostic.bdp.ui.popup.productionwsstestpopup;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ProductionWssTestPopup")
public interface ProductionWssTestPopupTexts extends TextProperties {
   StringBinding titlePending();

   StringBinding titleSuccess();

   StringBinding textFrontWheel();

   StringBinding textRearWheel();

   StringBinding infoRotateBoth();

   StringBinding infoRotateFrontOnly();

   StringBinding infoRotateRearOnly();

   StringBinding infoAutoclose();

   StringBinding btnOkWithEsc();

   StringBinding btnCancelWithEsc();

   StringBinding btnRetry();

   StringBinding attentionIncompleteRerunTestFront();

   StringBinding attentionCheckAbsMountingPlateFront();

   StringBinding attentionIncompleteRerunTestRear();

   StringBinding attentionCheckAbsMountingPlateRear();
}
