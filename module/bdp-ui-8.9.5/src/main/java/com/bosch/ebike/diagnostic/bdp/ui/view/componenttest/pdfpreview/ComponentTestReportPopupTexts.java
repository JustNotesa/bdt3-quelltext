package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.pdfpreview;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ComponentTestReportPopup")
public interface ComponentTestReportPopupTexts extends TextProperties, ProgressSpinnerTexts {
   @Override
   StringBinding header();

   @Override
   StringBinding progress();

   StringBinding reportErrorHeader();

   StringBinding reportErrorDescription();

   StringBinding reportFileSystemExceptionErrorDescription();
}
