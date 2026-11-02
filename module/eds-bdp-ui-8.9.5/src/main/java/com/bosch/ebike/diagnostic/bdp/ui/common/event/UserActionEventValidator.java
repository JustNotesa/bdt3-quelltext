package com.bosch.ebike.diagnostic.bdp.ui.common.event;

public interface UserActionEventValidator extends UserActionListener {
   void handleNavigationEvent(UserActionEvent event, Runnable handler);
}
