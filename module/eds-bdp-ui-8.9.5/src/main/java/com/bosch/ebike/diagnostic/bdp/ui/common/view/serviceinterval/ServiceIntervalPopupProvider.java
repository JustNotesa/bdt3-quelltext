package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.serviceinterval.FocusRequestField;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.serviceinterval.PopupResultSet;
import java.time.LocalDate;
import java.util.function.Consumer;
import org.jetbrains.annotations.Nullable;

public interface ServiceIntervalPopupProvider {
   BdPopupControl<PopupResultSet> getServiceInterval(
      Consumer<PopupResultSet> consumer,
      @Nullable LocalDate serviceDueDate,
      String visualDistanceNextServiceDelta,
      long meterCurrent,
      long meterNextService,
      FocusRequestField focusRequestField
   );

   BdPopupControl<Void> getServiceDueError();
}
