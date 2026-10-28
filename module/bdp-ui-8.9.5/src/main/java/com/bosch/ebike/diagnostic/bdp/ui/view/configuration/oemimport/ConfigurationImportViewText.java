package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.oemimport;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfigurationImportView")
public interface ConfigurationImportViewText extends TextProperties {
   StringBinding cancel();

   StringBinding ongoing();

   StringBinding ready();

   StringBinding start();

   StringBinding title();

   StringBinding failedFiles();

   StringBinding popupQuestion();

   StringBinding checkboxQuestion();

   StringBinding accept();
}
