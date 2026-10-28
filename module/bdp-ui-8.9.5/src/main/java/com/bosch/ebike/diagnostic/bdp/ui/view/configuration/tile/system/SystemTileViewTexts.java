package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "SystemTileView")
public interface SystemTileViewTexts extends TextProperties {
   StringBinding heading();

   StringBinding languageSelectionHeading();

   StringBinding timeFormatSelectionHeading();

   StringBinding unitOfMeasureSelectionHeading();

   StringBinding connectModuleHeading();

   StringBinding rangeExtenderHeading();

   StringBinding mustNotBeEmpty();

   StringBinding invalidCharacter();

   StringBinding invalidLengthBikeId();

   StringBinding valueTooLong();

   StringBinding bcmConfigurationIncompatibleWithContainer();

   StringBinding systemLanguage();

   StringBinding timeFormat();

   StringBinding unitOfMeasurementForLength();
}
