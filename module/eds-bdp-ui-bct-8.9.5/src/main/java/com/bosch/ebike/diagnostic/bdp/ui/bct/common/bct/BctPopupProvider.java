package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction;
import java.util.function.Consumer;

public interface BctPopupProvider {
   BdPopupControl<Void> getBctActionPopup();

   BdPopupControl<Void> getBctBatteryIssuePopup(BctProtocolError error);

   BdPopupControl<Boolean> getBctResetSavedDataPopup(Consumer<Boolean> consumer);

   BdPopupControl<Boolean> getBctStopActionPopup(Consumer<Boolean> consumer, BctAction bctAction);

   BdPopupControl<Void> getBctActionTimeoutPopup();

   BdPopupControl<Void> getBctNotResponsivePopup();

   BdPopupControl<Void> getBctEolModePopup();

   BdPopupControl<Void> getBctMemoryFaultPopup();

   BdPopupControl<Void> getBctWatchdogResetPopup();
}
