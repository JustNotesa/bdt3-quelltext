package com.bosch.ebike.diagnostic.bdp.ui.application.menu;

import com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton.BdMenuButton;
import java.util.List;

public interface Menu {
   void addHomeNavigationItem(BdMenuButton menuButton);

   void addNavigationItem(BdMenuButton menuButton);

   void addMetaNavigationItem(BdMenuButton menuButton);

   void setMinimizedNavigationItem(BdMenuButton menuButton);

   void setMinimizedDropdownItems(List<BdMenuButton> menuButtons);
}
