package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "SynchronizeDatabase")
public interface SynchronizeDatabaseTexts extends TextProperties, ProgressSpinnerTexts {
   @Override
   StringBinding header();

   @Override
   StringBinding progress();
}
