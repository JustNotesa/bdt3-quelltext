package com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlCollapse;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import java.util.Collection;

public interface ActionBarControl extends BdViewModel {
   void addCollapsibleChild(ControlCollapse collapsibleChildNode);

   void addAllCollapsibleChildren(Collection<? extends ControlCollapse> collapsibleChildren);

   void addAllCollapsibleChildren(ControlCollapse... collapsibleChildren);

   void clearCollapsibleChildren();

   int numberOfCollapsibleChildren();

   void setServiceIntervalManagedAndVisible(boolean managedAndVisible);

   void setManagedAndVisible(boolean isManagedAndVisible);

   boolean isVisible();

   boolean isManaged();
}
