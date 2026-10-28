package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct;

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup.BctActionPopup;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactiontimeoutpopup.BctActionTimeoutPopup;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctbatteryissuepopup.BctBatteryIssuePopup;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctnotresponsivepopup.BctNotResponsiveId;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctnotresponsivepopup.BctNotResponsivePopup;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.resetbatterydatapopup.BctResetSavedDataPopup;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.stopactionpopup.BctStopActionPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup.Provider;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction;
import com.google.inject.Inject;
import java.util.function.Consumer;

public class BctPopupProviderImpl implements BctPopupProvider {
   @Inject
   private BctActionPopup.Provider bctActionPopupProvider;
   @Inject
   private BctBatteryIssuePopup bctBatteryIssuePopup;
   @Inject
   private BctResetSavedDataPopup.Provider bctResetSavedDataPopupProvider;
   @Inject
   private Provider simplePopupProvider;
   @Inject
   private BctStopActionPopup.Provider bctStopActionPopupProvider;
   @Inject
   private BctActionTimeoutPopup.Provider bctActionTimeoutPopupProvider;
   @Inject
   private BctNotResponsivePopup.Provider bctNotResponsivePopupProvider;

   @Override
   public BdPopupControl<Void> getBctActionPopup() {
      return this.bctActionPopupProvider.get();
   }

   @Override
   public BdPopupControl<Void> getBctBatteryIssuePopup(BctProtocolError error) {
      BdSimplePopup popup = this.simplePopupProvider.get(PopupPriority.BCT_BATTERY_ISSUE);
      this.bctBatteryIssuePopup.setupBctBatteryIssuePopup(popup, error);
      return popup;
   }

   @Override
   public BdPopupControl<Boolean> getBctResetSavedDataPopup(Consumer<Boolean> consumer) {
      return this.bctResetSavedDataPopupProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Boolean> getBctStopActionPopup(Consumer<Boolean> consumer, BctAction bctAction) {
      BctStopActionPopup bctStopActionPopup = this.bctStopActionPopupProvider.get(consumer, bctAction);
      bctStopActionPopup.init();
      return bctStopActionPopup;
   }

   @Override
   public BdPopupControl<Void> getBctActionTimeoutPopup() {
      return this.bctActionTimeoutPopupProvider.get();
   }

   @Override
   public BdPopupControl<Void> getBctNotResponsivePopup() {
      BctNotResponsivePopup popup = this.bctNotResponsivePopupProvider.get(BctNotResponsiveId.GENERAL);
      popup.init();
      return popup;
   }

   @Override
   public BdPopupControl<Void> getBctEolModePopup() {
      BctNotResponsivePopup popup = this.bctNotResponsivePopupProvider.get(BctNotResponsiveId.EOL_MODE);
      popup.init();
      return popup;
   }

   @Override
   public BdPopupControl<Void> getBctMemoryFaultPopup() {
      BctNotResponsivePopup popup = this.bctNotResponsivePopupProvider.get(BctNotResponsiveId.MEMORY_FAULT);
      popup.init();
      return popup;
   }

   @Override
   public BdPopupControl<Void> getBctWatchdogResetPopup() {
      BctNotResponsivePopup popup = this.bctNotResponsivePopupProvider.get(BctNotResponsiveId.WATCHDOG_RESET);
      popup.init();
      return popup;
   }
}
