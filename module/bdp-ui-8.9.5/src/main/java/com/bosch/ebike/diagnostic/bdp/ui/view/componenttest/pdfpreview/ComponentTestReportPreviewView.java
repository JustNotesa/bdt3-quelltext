package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.pdfpreview;

import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewBase;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.DiagnosticReportView;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.common.base.Strings;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import javafx.scene.layout.BorderPane;
import kotlin.Unit;

public class ComponentTestReportPreviewView extends BdSimplePopupViewBase<ComponentTestReportPreviewViewModel> {
   private static final long PREVIEW_TIMEOUT = 10000L;
   private static final TimeUnit PREVIEW_TIMEOUT_UNIT = TimeUnit.MILLISECONDS;
   protected DiagnosticReportView reportView = new DiagnosticReportView();

   @Override
   protected void extend() {
      BorderPane borderPane = new BorderPane(this.reportView);
      this.contentRegionProperty().set(borderPane);
      this.viewModel.setPreviewContentUpdater(this::updatePreview);
      this.setMinWidth(1000.0);
   }

   protected CompletableFuture<Either<ErrorResult, Unit>> updatePreview(String json) {
      CompletableFuture<Either<ErrorResult, Unit>> future = new CompletableFuture<>();
      this.reportView.addOnPageLoadedAction(() -> future.complete(Either.right(Unit.INSTANCE)));
      if (Strings.isNullOrEmpty(json)) {
         this.reportView.getWebEngine().loadContent("<!DOCTYPE HTML><HTML><BODY><p>Preview is empty!</p></BODY></HTML>");
      } else {
         this.reportView.buildLayoutFromJsonData(json);
      }

      future.orTimeout(10000L, PREVIEW_TIMEOUT_UNIT);
      return future;
   }
}
