package com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.sequence;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ProductionSettingsSequenceReordablePanel")
public interface ProductionSettingsSequenceTexts extends TextProperties {
   StringBinding productionSteps();

   StringBinding transferToBike();

   StringBinding element();

   StringBinding execution();

   StringBinding stepThree();

   StringBinding stepFour();

   StringBinding tooltipAutomaticTransferNotPossible();

   StringBinding tooltipDuplicateStepsSelected();
}
