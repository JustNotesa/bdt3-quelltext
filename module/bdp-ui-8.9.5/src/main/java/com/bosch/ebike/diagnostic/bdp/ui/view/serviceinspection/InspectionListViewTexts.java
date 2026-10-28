package com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "InspectionListPopup")
public interface InspectionListViewTexts extends TextProperties, ProgressSpinnerTexts {
   StringBinding collapseAll();

   StringBinding expandAll();

   StringBinding finish();

   StringBinding title();

   @Override
   StringBinding header();

   @Override
   StringBinding progress();
}
