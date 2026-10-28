package com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ProductionOemBikeModelIdToConfigurationMapping")
public interface ProductionOemBikeModelIdToConfigurationMappingErrorTexts extends TextProperties {
   StringBinding txtCsvFileNotFound();

   StringBinding txtCsvFileInvalid();

   StringBinding txtLastValidOemBikeModelId();

   StringBinding txtCheckSubsequentEntries();

   StringBinding txtCsvLocation();
}
