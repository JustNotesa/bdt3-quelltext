package com.bosch.ebike.diagnostic.base.ui.control.base;

public interface ControlProperty<P> {
   void assign(P control);

   void unassign(P control);
}
