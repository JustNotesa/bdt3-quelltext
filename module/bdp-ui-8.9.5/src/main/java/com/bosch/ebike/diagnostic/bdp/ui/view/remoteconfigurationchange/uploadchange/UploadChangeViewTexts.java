package com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.uploadchange;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "UploadChangeView")
public interface UploadChangeViewTexts extends TextProperties {
   StringBinding heading();

   StringBinding uploadSuccessful();

   StringBinding uploadFailed();

   StringBinding uploading();
}
