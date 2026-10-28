package com.bosch.ebike.diagnostic.base.ui.control.contextmenu;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.StringProperty;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class BdContextMenuItem extends MenuItem {
   private static final String ICON_CONTEXT_MENU_ITEM = "icoContextMenuItem";
   final BdIconView icoItem = new BdIconView();
   final BdLabel lblItem = new BdLabel();
   final StackPane expander = new StackPane(this.lblItem);
   final HBox items = new HBox(this.icoItem, this.expander);
   final BdTooltip tooltip = new BdTooltip();

   public BdContextMenuItem() {
      this.textProperty().addListener((obs, prev, curr) -> {
         throw new RuntimeException("do not use the textProperty anymore");
      });
      this.getStyleClass().add("bd-context-menu-item");
      this.items.getStyleClass().add("bd-context-menu-item--items");
      this.icoItem.getStyleClass().addAll("bd-context-menu-item--item", "bd-context-menu-item--icon");
      this.icoItem.setId("icoContextMenuItem");
      this.lblItem.getStyleClass().addAll("bd-context-menu-item--item", "bd-context-menu-item--label");
      this.lblItem.textProperty().bind(this.textProperty());
      this.lblItem.setMaxLines(1);
      this.setGraphic(this.items);
      ListenerHandle.<String>createReadableFor(this.tooltip.textProperty(), text -> {
         if (text != null) {
            this.tooltip.install(this.getGraphic());
         } else {
            this.tooltip.uninstall(this.getGraphic());
         }
      }).subscribe();
   }

   public BdContextMenuItem(StringExpression text) {
      this();
      this.lblItem.textProperty().bind(text);
   }

   public BdContextMenuItem(StringExpression text, BdIcon icon) {
      this(text);
      this.setIcon(icon);
   }

   public StringProperty tooltipTextProperty() {
      return this.tooltip.textProperty();
   }

   public StringProperty labelTextProperty() {
      return this.lblItem.textProperty();
   }

   public void setIcon(BdIcon icon) {
      this.icoItem.setIcon(icon);
   }
}
