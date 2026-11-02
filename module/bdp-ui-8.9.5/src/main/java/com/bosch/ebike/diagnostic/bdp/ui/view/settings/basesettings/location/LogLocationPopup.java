package com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings.location;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;

public class LogLocationPopup extends BdJavaViewPopup<LogLocationView, LogLocationViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.LOG_LOCATION;

   @Inject
   public LogLocationPopup(BdFluentViewLoader viewLoader, @Assisted Runnable onSaveCallback, @Assisted boolean isToolShutdown) {
      super(nul -> {}, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getViewModel().configure(onSaveCallback, isToolShutdown);
   }

   public interface Provider {
      LogLocationPopup get(Runnable onSaveCallback, boolean isToolShutdown);
   }
}
