package com.bosch.ebike.diagnostic.base.ui.control.base.property;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.StringPropertyProperty;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.event.EventType;
import javafx.scene.Node;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ControlNodeProperty implements ControlNode, ControlProperty<Node> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ControlNodeProperty.class);
   private final List<ControlNodeProperty.EventHandlers<Event>> eventHandlers = new ArrayList<>();
   private final ObjectProperty<Node> controlProperty = new SimpleObjectProperty<>();
   final StringPropertyProperty lazyIdProperty = new StringPropertyProperty();
   final BooleanPropertyProperty lazyDisableProperty = new BooleanPropertyProperty();
   final BooleanProperty disabledProperty = new SimpleBooleanProperty();
   final BooleanPropertyProperty lazyVisibleProperty = new BooleanPropertyProperty();
   final BooleanPropertyProperty lazyManagedProperty = new BooleanPropertyProperty();
   final BooleanProperty focusedProperty = new SimpleBooleanProperty();

   @Override
   public StringProperty idProperty() {
      return this.lazyIdProperty.property();
   }

   @Override
   public void setId(String value) {
      this.lazyIdProperty.set(value);
   }

   @Override
   public String getId() {
      return this.lazyIdProperty.get();
   }

   @Override
   public BooleanProperty disableProperty() {
      return this.lazyDisableProperty.property();
   }

   @Override
   public void setDisable(boolean value) {
      this.lazyDisableProperty.set(value);
   }

   @Override
   public boolean isDisable() {
      return this.lazyDisableProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty disabledProperty() {
      return this.disabledProperty;
   }

   @Override
   public boolean isDisabled() {
      return this.disabledProperty.get();
   }

   @Override
   public BooleanProperty visibleProperty() {
      return this.lazyVisibleProperty.property();
   }

   @Override
   public void setVisible(boolean value) {
      this.lazyVisibleProperty.set(value);
   }

   @Override
   public boolean isVisible() {
      return this.lazyVisibleProperty.get();
   }

   @Override
   public BooleanProperty managedProperty() {
      return this.lazyManagedProperty.property();
   }

   @Override
   public void setManaged(boolean value) {
      this.lazyManagedProperty.set(value);
   }

   @Override
   public boolean isManaged() {
      return this.lazyManagedProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty focusedProperty() {
      return this.focusedProperty;
   }

   @Override
   public boolean isFocused() {
      return this.focusedProperty.get();
   }

   @Override
   public void requestFocus() {
      Node control = this.controlProperty.get();
      if (control != null) {
         control.requestFocus();
      } else {
         LOGGER.error("Trying to request focus for a control that is not yet assigned");
      }
   }

   @Override
   public void fireEvent(Event event) {
      Node control = this.controlProperty.get();
      if (control != null) {
         control.fireEvent(event);
      } else {
         LOGGER.error("Trying to fire event on a control that is not yet assigned");
      }
   }

   @Override
   public <T extends Event> void addEventHandler(EventType<T> eventType, EventHandler<? super T> eventHandler) {
      ControlNodeProperty.EventHandlers<Event> listEntry = new ControlNodeProperty.EventHandlers<>(eventType, eventHandler);
      this.eventHandlers.add(listEntry);
      if (this.controlProperty.get() != null) {
         this.controlProperty.get().addEventHandler(eventType, eventHandler);
      }
   }

   @Override
   public <T extends Event> void removeEventHandler(EventType<T> eventType, EventHandler<? super T> eventHandler) {
      List<ControlNodeProperty.EventHandlers<Event>> toBeRemovedEventHandler = this.eventHandlers
         .stream()
         .filter(eventHandle -> eventHandle.getEventType().equals(eventType))
         .filter(eventHandle -> eventHandle.getEventHandler().equals(eventHandler))
         .collect(Collectors.toList());
      this.eventHandlers.removeAll(toBeRemovedEventHandler);
      if (this.controlProperty.get() != null) {
         this.controlProperty.get().removeEventHandler(eventType, eventHandler);
      }
   }

   public void assign(Node control) {
      this.lazyIdProperty.assign(control.idProperty());
      this.lazyDisableProperty.assign(control.disableProperty());
      this.disabledProperty.bind(control.disabledProperty());
      this.lazyVisibleProperty.assign(control.visibleProperty());
      this.lazyManagedProperty.assign(control.managedProperty());
      this.focusedProperty.bind(control.focusedProperty());
      this.controlProperty.set(control);
      this.eventHandlers.forEach(eventHandle -> control.addEventHandler(eventHandle.getEventType(), eventHandle.getEventHandler()));
   }

   public void unassign(Node boundControl) {
      this.eventHandlers.forEach(eventHandle -> boundControl.removeEventHandler(eventHandle.getEventType(), eventHandle.getEventHandler()));
      this.lazyIdProperty.unassign(boundControl.idProperty());
      this.lazyDisableProperty.unassign(boundControl.disableProperty());
      this.disabledProperty.unbind();
      this.lazyVisibleProperty.unassign(boundControl.visibleProperty());
      this.lazyManagedProperty.unassign(boundControl.managedProperty());
      this.focusedProperty.unbind();
      if (boundControl == this.controlProperty.get()) {
         this.controlProperty.set(null);
      }
   }

   private class EventHandlers<T extends Event> {
      private final EventType<T> eventType;
      private final EventHandler<? super T> eventHandler;

      public EventHandlers(EventType<T> eventType, EventHandler<? super T> eventHandler) {
         this.eventType = eventType;
         this.eventHandler = eventHandler;
      }

      public EventType<T> getEventType() {
         return this.eventType;
      }

      public EventHandler<? super T> getEventHandler() {
         return this.eventHandler;
      }
   }
}
