package com.bosch.ebike.diagnostic.bdp.ui.view.timesync;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.data.timesync.TimeSyncPhase;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.property.ObjectProperty;

public class TimeSynchronizationPopup extends BdJavaViewPopup<TimeSynchronizationView, TimeSynchronizationViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.TIME_SYNCHRONIZATION;

   @Inject
   public TimeSynchronizationPopup(@Assisted Consumer<Boolean> consumer, @Assisted ObjectProperty<TimeSyncPhase> phaseProperty, BdFluentViewLoader viewLoader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      phaseProperty.bindBidirectional(this.getViewModel().phaseProperty());
      this.getViewModel().setSyncAction(() -> phaseProperty.set(TimeSyncPhase.ONGOING));
      this.getViewModel().setClosePopupAction(x$0 -> super.close(x$0));
   }

   public interface Provider {
      TimeSynchronizationPopup get(Consumer<Boolean> consumer, ObjectProperty<TimeSyncPhase> phaseProperty);
   }
}
