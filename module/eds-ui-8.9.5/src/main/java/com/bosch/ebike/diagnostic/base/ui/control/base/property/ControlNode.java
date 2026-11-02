package com.bosch.ebike.diagnostic.base.ui.control.base.property;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.event.EventType;

public interface ControlNode {
   StringProperty idProperty();

   void setId(String id);

   String getId();

   BooleanProperty disableProperty();

   void setDisable(boolean disable);

   boolean isDisable();

   ReadOnlyBooleanProperty disabledProperty();

   boolean isDisabled();

   BooleanProperty visibleProperty();

   void setVisible(boolean visible);

   boolean isVisible();

   BooleanProperty managedProperty();

   void setManaged(boolean managed);

   boolean isManaged();

   ReadOnlyBooleanProperty focusedProperty();

   boolean isFocused();

   void requestFocus();

   void fireEvent(Event event);

   <T extends Event> void addEventHandler(EventType<T> eventType, EventHandler<? super T> eventHandler);

   <T extends Event> void removeEventHandler(EventType<T> eventType, EventHandler<? super T> eventHandler);
}
