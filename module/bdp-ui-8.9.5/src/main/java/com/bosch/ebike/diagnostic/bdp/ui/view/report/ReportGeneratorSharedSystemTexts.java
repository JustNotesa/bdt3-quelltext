package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "SystemDetailsView")
public interface ReportGeneratorSharedSystemTexts extends TextProperties {
   StringBinding oemBikeID();

   StringBinding oemBrandIdentifier();

   StringBinding systemID();
}
