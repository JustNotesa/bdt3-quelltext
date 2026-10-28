package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.pdfpreview;

import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModelBase;
import java.util.function.Consumer;

public class ComponentTestReportPreviewViewModel extends BdSimplePopupViewModelBase {
   private Consumer<String> previewContentUpdater;

   @Override
   protected void extend() {
      this.idProperty().set("TEST-ComponentTestReportPreview");
      this.titleTextProperty().set("ComponentTest Report Preview");
   }

   public void setPreviewContentUpdater(Consumer<String> previewContentUpdater) {
      this.previewContentUpdater = previewContentUpdater;
   }

   public Consumer<String> getPreviewContentUpdater() {
      return this.previewContentUpdater;
   }
}
