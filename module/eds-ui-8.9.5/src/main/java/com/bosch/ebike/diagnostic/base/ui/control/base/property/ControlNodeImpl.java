package com.bosch.ebike.diagnostic.base.ui.control.base.property;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.event.EventType;

public interface ControlNodeImpl extends ControlNode {
   @Override
   default StringProperty idProperty() {
      return this.getNodeImpl().idProperty();
   }

   @Override
   default void setId(String value) {
      this.getNodeImpl().setId(value);
   }

   @Override
   default String getId() {
      return this.getNodeImpl().getId();
   }

   @Override
   default BooleanProperty disableProperty() {
      return this.getNodeImpl().disableProperty();
   }

   @Override
   default void setDisable(boolean value) {
      this.getNodeImpl().setDisable(value);
   }

   @Override
   default boolean isDisable() {
      return this.getNodeImpl().isDisable();
   }

   @Override
   default ReadOnlyBooleanProperty disabledProperty() {
      return this.getNodeImpl().disabledProperty();
   }

   @Override
   default boolean isDisabled() {
      return this.getNodeImpl().isDisabled();
   }

   @Override
   default BooleanProperty visibleProperty() {
      return this.getNodeImpl().visibleProperty();
   }

   @Override
   default void setVisible(boolean value) {
      this.getNodeImpl().setVisible(value);
   }

   @Override
   default boolean isVisible() {
      return this.getNodeImpl().isVisible();
   }

   @Override
   default BooleanProperty managedProperty() {
      return this.getNodeImpl().managedProperty();
   }

   @Override
   default void setManaged(boolean value) {
      this.getNodeImpl().setManaged(value);
   }

   @Override
   default boolean isManaged() {
      return this.getNodeImpl().isManaged();
   }

   @Override
   default ReadOnlyBooleanProperty focusedProperty() {
      return this.getNodeImpl().focusedProperty();
   }

   @Override
   default boolean isFocused() {
      return this.getNodeImpl().isFocused();
   }

   @Override
   default void requestFocus() {
      this.getNodeImpl().requestFocus();
   }

   @Override
   default void fireEvent(Event event) {
      this.getNodeImpl().fireEvent(event);
   }

   @Override
   default <T extends Event> void addEventHandler(EventType<T> eventType, EventHandler<? super T> eventHandler) {
      this.getNodeImpl().addEventHandler(eventType, eventHandler);
   }

   @Override
   default <T extends Event> void removeEventHandler(EventType<T> eventType, EventHandler<? super T> eventHandler) {
      this.getNodeImpl().removeEventHandler(eventType, eventHandler);
   }

   ControlNode getNodeImpl();
}
