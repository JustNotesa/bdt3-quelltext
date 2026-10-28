package com.bosch.ebike.diagnostic.bdp.ui.common.popup;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.PopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.communication.CommunicationPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.pdf.PdfPrinterErrorPopup;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.IntegerProperty;

public class PopupProviderImpl implements PopupProvider {
   @Inject
   private CommunicationPopup.Provider communicationProvider;
   @Inject
   private PdfPrinterErrorPopup.Provider pdfPrinterErrorPopupProvider;

   @Override
   public BdPopupControl<Void> getCommunication(IntegerProperty remainingRequestsProperty, StringBinding headerText) {
      return this.communicationProvider.get(remainingRequestsProperty, headerText);
   }

   @Override
   public BdPopupControl<Void> getPdfPrinterError(ErrorResult errorResult) {
      return this.pdfPrinterErrorPopupProvider.get(errorResult);
   }
}
