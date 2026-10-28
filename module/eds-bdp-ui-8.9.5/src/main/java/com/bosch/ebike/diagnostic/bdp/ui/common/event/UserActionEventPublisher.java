package com.bosch.ebike.diagnostic.bdp.ui.common.event;

import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class UserActionEventPublisher {
   private static final Logger LOGGER = LoggerFactory.getLogger(UserActionEventPublisher.class);
   private UserActionEventValidator userActionEventValidator;
   private List<UserActionListener> listeners = new ArrayList<>();

   public void registerUserActionEventValidator(UserActionEventValidator userActionEventValidator) {
      this.userActionEventValidator = userActionEventValidator;
   }

   public void registerForUserActionEvents(UserActionListener listener) {
      if (!this.listeners.contains(listener) && this.userActionEventValidator != listener) {
         this.listeners.add(listener);
      }
   }

   public void unregisterForUserActionEvents(UserActionListener listener) {
      this.listeners.remove(listener);
   }

   public void publishEvent(MenuItem selectedItem) {
      UserActionEvent event = new UserActionEvent(selectedItem);
      this.publishEvent(event);
   }

   private void publishEvent(UserActionEvent event) {
      LOGGER.debug("Publish '{}'", event);
      if (this.userActionEventValidator != null) {
         Runnable handler = () -> {
            this.userActionEventValidator.onUserAction(event);
            this.listeners.forEach(listener -> listener.onUserAction(event));
         };
         this.userActionEventValidator.handleNavigationEvent(event, handler);
      } else {
         this.listeners.forEach(listener -> listener.onUserAction(event));
      }
   }
}
