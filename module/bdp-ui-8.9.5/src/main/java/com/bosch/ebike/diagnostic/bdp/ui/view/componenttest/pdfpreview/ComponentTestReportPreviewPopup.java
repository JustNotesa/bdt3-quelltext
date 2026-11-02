package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.pdfpreview;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;

public class ComponentTestReportPreviewPopup extends BdJavaViewPopup<ComponentTestReportPreviewView, ComponentTestReportPreviewViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.COMPONENT_TEST_REPORT_PREVIEW;

   @Inject
   public ComponentTestReportPreviewPopup(BdFluentViewLoader loader, @Assisted String json) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      this.getViewModel().getPreviewContentUpdater().accept(json);
      this.getViewModel().closeActionProperty().set(() -> this.close(null));
   }

   public interface Provider {
      ComponentTestReportPreviewPopup get(String json);
   }
}
