package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.serviceinterval.FocusRequestField;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.serviceinterval.PopupResultSet;
import com.google.inject.Inject;
import java.time.LocalDate;
import java.util.function.Consumer;
import org.jetbrains.annotations.Nullable;

public class ServiceIntervalPopupProviderImpl implements ServiceIntervalPopupProvider {
   @Inject
   private ServiceIntervalPopup.Provider serviceIntervalProvider;
   @Inject
   private ServiceDueErrorPopup.Provider serviceDueErrorPopupProvider;

   @Override
   public BdPopupControl<PopupResultSet> getServiceInterval(
      Consumer<PopupResultSet> consumer,
      @Nullable LocalDate serviceDueDate,
      String visualDistanceNextServiceDelta,
      long meterCurrent,
      long meterNextService,
      FocusRequestField focusRequestField
   ) {
      return this.serviceIntervalProvider.get(consumer, serviceDueDate, visualDistanceNextServiceDelta, meterCurrent, meterNextService, focusRequestField);
   }

   @Override
   public BdPopupControl<Void> getServiceDueError() {
      return this.serviceDueErrorPopupProvider.get();
   }
}
