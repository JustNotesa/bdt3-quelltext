package com.bosch.ebike.diagnostic.base.ui.control.base.property;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.event.EventType;

public interface ControlNode {
   StringProperty idProperty();

   void setId(String var1);

   String getId();

   BooleanProperty disableProperty();

   void setDisable(boolean var1);

   boolean isDisable();

   ReadOnlyBooleanProperty disabledProperty();

   boolean isDisabled();

   BooleanProperty visibleProperty();

   void setVisible(boolean var1);

   boolean isVisible();

   BooleanProperty managedProperty();

   void setManaged(boolean var1);

   boolean isManaged();

   ReadOnlyBooleanProperty focusedProperty();

   boolean isFocused();

   void requestFocus();

   void fireEvent(Event var1);

   <T extends Event> void addEventHandler(EventType<T> var1, EventHandler<? super T> var2);

   <T extends Event> void removeEventHandler(EventType<T> var1, EventHandler<? super T> var2);
}
