package com.bosch.ebike.diagnostic.base.ui.control.callout;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlLabelImpl;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import javafx.beans.property.ObjectProperty;

public interface BdCalloutBase extends ControlBaseImpl, ControlLabelImpl {
   ObjectProperty<BdCalloutBase.CalloutType> typeProperty();

   void setType(BdCalloutBase.CalloutType type);

   BdCalloutBase.CalloutType getType();

   ObjectProperty<BdIcon> customIconProperty();

   void setCustomIcon(BdIcon customIcon);

   BdIcon getCustomIcon();

   enum CalloutType {
      SUCCESS(BdIcon.ALERT_SUCCESS),
      WARNING(BdIcon.ALERT_WARNING),
      ERROR(BdIcon.ALERT_ERROR),
      INFO(BdIcon.ALERT_INFO);

      private final BdIcon icon;

      public BdIcon getIcon() {
         return this.icon;
      }

      CalloutType(BdIcon icon) {
         this.icon = icon;
      }
   }
}
