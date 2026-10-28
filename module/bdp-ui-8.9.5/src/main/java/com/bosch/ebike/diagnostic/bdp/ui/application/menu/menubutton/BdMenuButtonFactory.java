package com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import java.util.List;
import javafx.beans.binding.StringBinding;
import javafx.beans.value.ObservableValue;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class BdMenuButtonFactory {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdMenuButtonFactory.class);
   private final UserActionEventPublisher eventPublisher;

   @Inject
   public BdMenuButtonFactory(UserActionEventPublisher eventPublisher) {
      this.eventPublisher = eventPublisher;
   }

   public BdMenuButton createButton(
      MenuItem menuItem, List<BdMenuButton> subItems, int sortOrder, String btnId, BdIcon icon, StringBinding text, ObservableValue<Boolean> managedAndVisible
   ) {
      BdMenuButton button = new BdMenuButton(menuItem, subItems, sortOrder);
      this.setUpButton(button, btnId, icon, text, managedAndVisible);
      return button;
   }

   public BdMenuButton createButton(
      MenuItem menuItem, List<BdMenuButton> subItems, int sortOrder, String btnId, StringBinding text, ObservableValue<Boolean> managedAndVisible
   ) {
      BdMenuButton button = new BdMenuButton(menuItem, subItems, sortOrder);
      this.setUpButton(button, btnId, null, text, managedAndVisible);
      return button;
   }

   public BdMenuButton createButton(MenuItem menuItem, int sortOrder, String btnId, BdIcon icon, StringBinding text, ObservableValue<Boolean> managedAndVisible) {
      return this.createButton(menuItem, null, sortOrder, btnId, icon, text, managedAndVisible);
   }

   public BdMenuButton createSubNavigationMenuButton(MenuItem menuItem, String btnId, StringBinding text) {
      return this.createButton(menuItem, null, 0, btnId, null, text, null);
   }

   void setUpButton(BdMenuButton button, String btnId, BdIcon icon, StringBinding text, ObservableValue<Boolean> managedAndVisible) {
      button.setId(btnId);
      if (icon != null) {
         button.setIcon(icon);
      }

      if (text != null) {
         button.labelTextProperty().bind(text);
      }

      if (managedAndVisible != null) {
         button.managedProperty().bind(managedAndVisible);
         button.visibleProperty().bind(managedAndVisible);
      }

      if (button.getMenuItem() != null) {
         button.setOnAction(event -> {
            if (this.canAlwaysFire(button) || !button.isSelected()) {
               LOGGER.info("Triggered '{}' menu button", button.getMenuItem());
               this.eventPublisher.publishEvent(button.getMenuItem());
            }
         });
      }
   }

   boolean canAlwaysFire(BdMenuButton button) {
      MenuItem menuItem = button.getMenuItem();
      return menuItem.equals(MenuItem.DIAGNOSTIC_OVERVIEW) || menuItem.equals(MenuItem.DIAGNOSTIC_PROBLEM);
   }
}
