package com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlCollapse;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import java.util.Collection;

public interface ActionBarControl extends BdViewModel {
   void addCollapsibleChild(ControlCollapse var1);

   void addAllCollapsibleChildren(Collection<? extends ControlCollapse> var1);

   void addAllCollapsibleChildren(ControlCollapse... var1);

   void clearCollapsibleChildren();

   int numberOfCollapsibleChildren();

   void setServiceIntervalManagedAndVisible(boolean var1);

   void setManagedAndVisible(boolean var1);

   boolean isVisible();

   boolean isManaged();
}
