package com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton;

import com.bosch.ebike.diagnostic.base.ui.control.badge.BdBadge;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import java.util.List;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;

public class BdMenuButton extends BdButton {
   public static final PseudoClass SELECTED_PSEUDO_CLASS = PseudoClass.getPseudoClass("selected");
   public static final PseudoClass DROPDOWN_SHOWING_PSEUDO_CLASS = PseudoClass.getPseudoClass("dropdown-showing");
   public static final String MAIN_NAVIGATION_STYLE_CLASS = "main-navigation";
   public static final String DROPDOWN_NAVIGATION_STYLE_CLASS = "dropdown-navigation";
   public static final String DROPDOWN_NAVIGATION_ROOT_STYLE_CLASS = "dropdown-navigation-root";
   private final MenuItem menuItem;
   private final ObservableList<BdMenuButton> subMenuButtons = FXCollections.observableArrayList();
   private final int sortOrder;
   private final BooleanProperty selectedProperty = new SimpleBooleanProperty(false);
   private final BdBadge badge = new BdBadge();

   public BdMenuButton(MenuItem menuItem, List<BdMenuButton> subMenuButtons, int sortOrder) {
      this.menuItem = menuItem;
      if (subMenuButtons != null) {
         this.subMenuButtons.setAll(subMenuButtons);
      }

      this.sortOrder = sortOrder;
      this.subMenuButtons.forEach(subItem -> subItem.visibleProperty().bind(this.visibleProperty()));
      this.getStyleClass().setAll("bd-menu-button");
      this.label.setMaxLines(1);
      this.badge.setSuppress(true);
      this.getChildren().add(this.badge);
   }

   public MenuItem getMenuItem() {
      return this.menuItem;
   }

   public ObservableList<BdMenuButton> getSubMenuButtons() {
      return this.subMenuButtons;
   }

   public int getSortOrder() {
      return this.sortOrder;
   }

   public BooleanProperty selectedProperty() {
      return this.selectedProperty;
   }

   public void setSelected(boolean selected) {
      this.selectedProperty.set(selected);
      this.pseudoClassStateChanged(SELECTED_PSEUDO_CLASS, selected);
   }

   public boolean isSelected() {
      return this.selectedProperty.get();
   }

   public BdBadge getBadge() {
      return this.badge;
   }
}
