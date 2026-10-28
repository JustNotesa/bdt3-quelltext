package com.bosch.ebike.diagnostic.bdp.ui.common.event;

import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;

public class UserActionEvent {
   private MenuItem clickedMenuItem;

   public UserActionEvent(MenuItem clickedMenuItem) {
      this.clickedMenuItem = clickedMenuItem;
   }

   public MenuItem getClickedMenuButton() {
      return this.clickedMenuItem;
   }

   @Override
   public String toString() {
      return "UserActionEvent{clickedMenuItem=" + this.clickedMenuItem + ", isValid";
   }
}
