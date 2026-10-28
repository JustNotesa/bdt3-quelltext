package com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ServiceInspectionView")
public interface ServiceInspectionViewTexts extends TextProperties {
   StringBinding btnSaveServiceInspection();

   StringBinding btnPrintServiceInspection();

   StringBinding btnResetServiceInspection();

   StringBinding txtServiceTypeAnnualInspection();
}
