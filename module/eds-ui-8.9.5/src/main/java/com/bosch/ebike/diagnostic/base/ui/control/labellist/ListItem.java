package com.bosch.ebike.diagnostic.base.ui.control.labellist;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;

public class ListItem extends HBox {
   private final String text;
   private final boolean showWarning;
   private boolean hasRemoveIconBeenClicked = false;

   ListItem(String text, Action removeAction) {
      this(text, removeAction, false);
   }

   ListItem(String text, Action removeAction, boolean showWarning) {
      this.text = text;
      this.showWarning = showWarning;
      Command removeCommand = new DelegateCommand(() -> removeAction);
      this.initControl(text, removeCommand);
      this.setLayout();
      this.setStyling();
   }

   private void initControl(String text, Command removeCommand) {
      Text bulletPoint = new Text("\u2022");
      bulletPoint.getStyleClass().add("bd-font-size--24");
      HBox.setMargin(bulletPoint, new Insets(0.0, 5.0, 4.0, 0.0));
      this.getChildren().add(bulletPoint);
      BdText textControl = new BdText(text);
      HBox.setMargin(textControl, new Insets(0.0, 10.0, 0.0, 0.0));
      this.getChildren().add(textControl);
      BdIconView removeIcon = new BdIconView(BdIcon.DELETE, "bd-fill--light-blue", "bd-font-size--14", "item-clickable");
      removeIcon.setOnMouseClicked(event -> {
         this.hasRemoveIconBeenClicked = true;
         removeCommand.execute();
      });
      this.getChildren().add(removeIcon);
      if (this.showWarning) {
         this.getChildren().add(new BdIconView(BdIcon.ALERT_WARNING_FILLED, "bd-font-size--14"));
      }
   }

   private void setLayout() {
      this.setPadding(new Insets(-5.0, 0.0, -5.0, 5.0));
      this.setAlignment(Pos.CENTER_LEFT);
   }

   private void setStyling() {
      this.getStylesheets().add(this.getClass().getResource("ListItem.css").toExternalForm());
      this.getStylesheets().add(this.getClass().getResource("/css/main.css").toExternalForm());
   }

   public String getText() {
      return this.text;
   }

   boolean hasRemoveIconBeenClicked() {
      return this.hasRemoveIconBeenClicked;
   }
}
