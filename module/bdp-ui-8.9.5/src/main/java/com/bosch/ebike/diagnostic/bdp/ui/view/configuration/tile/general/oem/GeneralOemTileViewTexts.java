package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.general.oem;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "GeneralOemTileView")
public interface GeneralOemTileViewTexts extends TextProperties {
   StringBinding addedOemBikeModelIdsForConfigListHeading();

   StringBinding brandSelectionHeading();

   StringBinding configurationSetSelectionHeading();

   StringBinding configNameSelectionHeading();

   StringBinding gearsSelectionHeading();

   StringBinding heading();

   StringBinding modelSelectionHeading();

   StringBinding oemBikeModelIdSelectionHeading();

   StringBinding productionLocationSelectionHeading();

   StringBinding productLineSelectionHeading();

   StringBinding speedSelectionHeading();

   StringBinding wheelSizeBackSelectionHeading();

   StringBinding rearWheelCircumferenceInvalid();

   StringBinding duplicateName();

   StringBinding productLineInvalidTooltip();

   StringBinding bikeCategoryInvalidTooltip();

   StringBinding speedRegionInvalidTooltip();

   StringBinding gearshiftInvalidTooltip();

   StringBinding oemBikeModelIdDuplicate();

   StringBinding mustNotBeEmpty();

   StringBinding productionSiteRangeInvalid();

   StringBinding configNameRangeInvalid();

   StringBinding configNameCharsInvalid();

   StringBinding oemBikeModelIdNameRangeInvalidTooltip();

   StringBinding oemBikeModelIdNameInvalidTooltip();

   StringBinding productionSiteInputInvalidTooltip();

   StringBinding configNameInputInvalidTooltip();

   StringBinding spRenderIds();

   StringBinding dbConnectionError();
}
