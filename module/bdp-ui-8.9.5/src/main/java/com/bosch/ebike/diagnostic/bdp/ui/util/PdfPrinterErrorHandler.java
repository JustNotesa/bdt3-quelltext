package com.bosch.ebike.diagnostic.bdp.ui.util;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.pdf.PdfPrinterErrorHandlerCommon;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection.InspectionListViewTexts;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Supplier;
import kotlin.Unit;

public class PdfPrinterErrorHandler {
   @Inject
   private BdPopupProvider popupProvider;
   @InjectTexts
   private InspectionListViewTexts inspectionListViewTexts;
   private final PdfPrinterErrorHandlerCommon pdfPrinterErrorHandlerCommon = new PdfPrinterErrorHandlerCommon();

   public void showSpinnerAndHandleError(CompletableFuture<Either<ErrorResult, Unit>> future) {
      SubscribableProgress progress = SubscribableProgress.fromEitherFuture(future);
      BdPopupControl<Void> popup = this.popupProvider.getPdfPrintProgressSpinner(this.inspectionListViewTexts, progress);
      Supplier<BdPopupControl<Void>> progressPopupSupplier = () -> popup;
      Function<ErrorResult, BdPopupControl<Void>> errorPopupSupplier = e -> this.popupProvider.getPdfPrinterError(e);
      this.pdfPrinterErrorHandlerCommon.showProgressPopupAndHandleError(future, progressPopupSupplier, errorPopupSupplier);
   }
}
