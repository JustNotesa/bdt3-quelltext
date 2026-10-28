package com.bosch.ebike.diagnostic.bdp.ui.application.menu;

import com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton.BdMenuButton;
import java.util.List;

public interface Menu {
   void addHomeNavigationItem(BdMenuButton var1);

   void addNavigationItem(BdMenuButton var1);

   void addMetaNavigationItem(BdMenuButton var1);

   void setMinimizedNavigationItem(BdMenuButton var1);

   void setMinimizedDropdownItems(List<BdMenuButton> var1);
}
