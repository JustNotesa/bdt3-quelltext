package com.bosch.ebike.diagnostic.bdp.ui.view.download;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBar;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarProperty;
import javafx.fxml.FXML;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0014R\u0012\u0010\u0004\u001a\u00020\u00058\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u000b8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/download/FileDownloadView;",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdView;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/download/FileDownloadViewModel;",
         "()V",
         "btnToolbarClose",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/button/BdButton;",
         "coInfoText",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCallout;",
         "progressBar",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/progressbar/BdProgressBar;",
         "txtToolbarTitle",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;",
         "doInitialize",
         "",
         "bdp-ui"
   }
)
public final class FileDownloadView extends BdView<FileDownloadViewModel> {
   @FXML
   private BdText txtToolbarTitle;
   @FXML
   private BdButton btnToolbarClose;
   @FXML
   private BdProgressBar progressBar;
   @FXML
   private BdCallout coInfoText;

   @Override
   protected void doInitialize() {
      BdText var10000 = this.txtToolbarTitle;
      if (this.txtToolbarTitle == null) {
         Intrinsics.throwUninitializedPropertyAccessException("txtToolbarTitle");
         var10000 = null;
      }

      var10000.textProperty().bind(this.viewModel.txtToolbarTitleProperty());
      BdProgressBarProperty var1 = this.viewModel.getProgressBarProperty();
      BdProgressBar var10001 = this.progressBar;
      if (this.progressBar == null) {
         Intrinsics.throwUninitializedPropertyAccessException("progressBar");
         var10001 = null;
      }

      var1.assign(var10001);
      BdCalloutProperty var2 = this.viewModel.getCoInfoTextProperty();
      BdCallout var4 = this.coInfoText;
      if (this.coInfoText == null) {
         Intrinsics.throwUninitializedPropertyAccessException("coInfoText");
         var4 = null;
      }

      var2.assign(var4);
      BdButtonProperty var3 = this.viewModel.getBtnToolbarCloseProperty();
      BdButton var5 = this.btnToolbarClose;
      if (this.btnToolbarClose == null) {
         Intrinsics.throwUninitializedPropertyAccessException("btnToolbarClose");
         var5 = null;
      }

      var3.assign(var5);
   }
}
