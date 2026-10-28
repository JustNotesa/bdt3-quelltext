package com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ProductionSettings")
public interface ProductionSettingsTextProperties extends TextProperties {
   StringBinding configurationSubpanelTitle();

   StringBinding generalSubpanelAlwaysProductionStart();

   StringBinding generalSubpanelEnableProductionModeStartCenter();

   StringBinding generalSubpanelInfo();

   StringBinding generalSubpanelTitle();

   StringBinding shortenedFlashingInfo();

   StringBinding shortenedFlashingTitle();

   StringBinding shortenedFlashingUsage();

   StringBinding loggingSubpanelTitle();

   StringBinding panelTitle();

   StringBinding generalSubpanelProductionLineLabel();

   StringBinding configurationSubpanelOemBikeModelIdMapping();

   StringBinding configurationSubpanelDatabase();

   StringBinding configurationSubpanelExcel();

   StringBinding configurationSubpanelCsvLocationLabel();

   StringBinding configurationSubpanelKeepConfig();

   StringBinding loggingSubpanelOpenLocation();

   StringBinding loggingSubpanelSaveCloud();

   StringBinding latestTimeStampText();

   StringBinding loggingStateComplete();

   StringBinding productionLineNameTooLongText();

   StringBinding productionLineInvalidCharacters();

   StringBinding loggingInvalidPath();

   StringBinding absWssTestTitle();

   StringBinding absWssTestInProduction();

   StringBinding absWssTestInProductionForFrontWheel();

   StringBinding absWssTestInProductionForRearWheel();

   StringBinding absWssTestInProductionAllowProgrammingIfFailed();
}
