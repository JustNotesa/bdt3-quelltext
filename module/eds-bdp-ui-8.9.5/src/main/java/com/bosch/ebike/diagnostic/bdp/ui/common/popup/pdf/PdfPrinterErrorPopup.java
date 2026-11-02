package com.bosch.ebike.diagnostic.bdp.ui.common.popup.pdf;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PdfPrinter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;

public class PdfPrinterErrorPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String PDF_PRINTER_ERROR_POPUP_ID = "pdfPrinterErrorPopup";
   private static final PopupPriority popupPriority = PopupPriority.PDF_PRINTER_ERROR;
   public static final String BTN_OK = "btnOk";
   private final PdfPrinterErrorPopup.InspectionListViewTexts inspection;
   private final SharedProperties.TxtProperties sharedTexts;
   private final PdfPrinterErrorPopup.ComponentTestReportPopupTexts component;

   @Inject
   PdfPrinterErrorPopup(@Assisted ErrorResult errorResult, BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.sharedTexts = propertiesFactory.createTextProperties(SharedProperties.TxtProperties.class);
      this.inspection = propertiesFactory.createTextProperties(PdfPrinterErrorPopup.InspectionListViewTexts.class);
      this.component = propertiesFactory.createTextProperties(PdfPrinterErrorPopup.ComponentTestReportPopupTexts.class);
      this.getViewModel().idProperty().set("pdfPrinterErrorPopup");
      this.getViewModel().getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      this.getViewModel().iconColorProperty().set(BdColor.ERROR);
      this.getViewModel().titleTextProperty().bind(this.inspection.reportErrorHeader());
      if (errorResult == PdfPrinter.FILE_MIGHT_BE_LOCKED) {
         this.getViewModel().descriptionTextProperty().bind(this.component.reportFileSystemExceptionErrorDescription());
      } else if (errorResult == PdfPrinter.BUG_JDK_8134271) {
         this.getViewModel().descriptionTextProperty().bind(this.inspection.reportErrorFixPrinterSetup());
      } else {
         this.getViewModel().descriptionTextProperty().bind(this.inspection.reportErrorDescription());
      }

      this.getViewModel().addPrimaryButton(this.sharedTexts.ok(), () -> this.close(null), "btnOk");
   }

   @Bundle(tag = "diagnostic", prefix = "ComponentTestReportPopup")
   public interface ComponentTestReportPopupTexts extends TextProperties {
      StringBinding reportFileSystemExceptionErrorDescription();
   }

   @Bundle(tag = "diagnostic", prefix = "InspectionListPopup")
   public interface InspectionListViewTexts extends TextProperties {
      StringBinding reportErrorHeader();

      StringBinding reportErrorDescription();

      StringBinding reportErrorFixPrinterSetup();
   }

   public interface Provider {
      PdfPrinterErrorPopup get(ErrorResult errorResult);
   }
}
