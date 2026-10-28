package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.serviceinterval.FocusRequestField;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.serviceinterval.PopupResultSet;
import java.time.LocalDate;
import java.util.function.Consumer;
import org.jetbrains.annotations.Nullable;

public interface ServiceIntervalPopupProvider {
   BdPopupControl<PopupResultSet> getServiceInterval(
      Consumer<PopupResultSet> var1, @Nullable LocalDate var2, String var3, long var4, long var6, FocusRequestField var8
   );

   BdPopupControl<Void> getServiceDueError();
}
