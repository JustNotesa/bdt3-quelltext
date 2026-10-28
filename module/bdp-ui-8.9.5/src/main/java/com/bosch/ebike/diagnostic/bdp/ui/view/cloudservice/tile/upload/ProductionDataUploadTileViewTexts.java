package com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.upload;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ProductionDataUploadTileView")
public interface ProductionDataUploadTileViewTexts extends TextProperties {
   StringBinding uploadProductionData();
}
