package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.production.data;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ProductionDataTileView")
public interface ProductionDataTileViewTexts extends TextProperties {
   StringBinding heading();

   StringBinding batteryKeyLockNumberSelectionHeading();

   StringBinding eBikeIdSelectionHeading();

   StringBinding oemNoteSelectionHeading();

   StringBinding oemBikeModelIdHeading();
}
