package com.bosch.ebike.diagnostic.bdp.ui.view.productiondata.resources;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ProductionDataView")
public interface ProductionDataText extends TextProperties {
   StringBinding buttonCancel();

   StringBinding buttonAccept();

   StringBinding buttonOkay();

   StringBinding titleText();

   StringBinding buttonAbort();

   StringBinding successText();

   StringBinding errorText();

   StringBinding finalMessageFirst();

   StringBinding finalMessageSecond();

   StringBinding finalMessageThird();

   StringBinding logfileUploadError();

   StringBinding logfileParseError();
}
