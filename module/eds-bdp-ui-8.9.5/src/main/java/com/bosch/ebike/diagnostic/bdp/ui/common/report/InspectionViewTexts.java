package com.bosch.ebike.diagnostic.bdp.ui.common.report;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "InspectionView")
public interface InspectionViewTexts extends TextProperties {
   StringBinding titleCategory();

   StringBinding titleCheck();

   StringBinding complete();

   StringBinding note();
}
