package com.bosch.ebike.diagnostic.base.ui.control.table.cells;

import com.bosch.ebike.diagnostic.base.ui.control.BdHBox;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javafx.beans.value.ChangeListener;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;

public class IconTextCell<T> extends BasicCell<T, IconTextCellProperties> {
   public static final String ICO_ICON = "icoIcon";
   public static final String TXT_TEXT = "txtText";
   private static final String HB_TEXT_CELL = "hbTextCell";
   private static final String ICO_TEXT_CELL = "icoTextCell";
   private static final String TEXT_CELL = "textCell";
   private final HBox panBox = new BdHBox();
   private final BdIconView icoIcon;
   private final List<String> defaultIconStyles;
   private final BdLabel txtText;
   private final List<String> defaultTextStyles;
   private final ChangeListener<String> textStyleClassChangeListener;
   private final ChangeListener<String> iconStyleClassChangeListener;
   private IconTextCellProperties iconTextCellProperties;

   public IconTextCell() {
      this.panBox.setId("hbTextCell");
      this.icoIcon = new BdIconView();
      this.icoIcon.setId("icoTextCell");
      this.defaultIconStyles = new ArrayList<>();
      this.txtText = new BdLabel();
      this.txtText.setId("textCell");
      this.txtText.setMaxLines(2);
      this.txtText.setPreferNoEllipsis(true);
      this.txtText.setAlignment(Pos.CENTER);
      this.defaultTextStyles = new ArrayList<>();
      this.textStyleClassChangeListener = (observable, oldValue, newValue) -> {
         this.removeStyleClasses(this.txtText.getStyleClass(), oldValue);
         this.addStyleClasses(this.txtText.getStyleClass(), newValue);
      };
      this.iconStyleClassChangeListener = (observable, oldValue, newValue) -> {
         this.removeStyleClasses(this.icoIcon.getStyleClass(), oldValue);
         this.addStyleClasses(this.icoIcon.getStyleClass(), newValue);
      };
      this.icoIcon.getStyleClass().forEach(this.defaultIconStyles::add);
      this.icoIcon.managedProperty().bind(this.icoIcon.visibleProperty());
      this.txtText.getStyleClass().forEach(this.defaultTextStyles::add);
      this.panBox.setSpacing(10.0);
      this.panBox.getChildren().addAll(this.icoIcon, this.txtText);
      this.panBox.setAlignment(Pos.CENTER_LEFT);
      this.setGraphic(this.panBox);
   }

   protected void updateItem(IconTextCellProperties item, boolean empty) {
      super.updateItem(item, empty);
      this.removeChangeListeners(this.iconTextCellProperties);
      this.reInitState();
      this.iconTextCellProperties = item;
      if (!empty && !Objects.isNull(item)) {
         this.initBindings(item);
      } else {
         this.icoIcon.visibleProperty().set(false);
         this.txtText.visibleProperty().set(false);
      }
   }

   private void initBindings(IconTextCellProperties item) {
      if (Objects.nonNull(item)) {
         item.textStyleClasses().addListener(this.textStyleClassChangeListener);
         item.iconStyleClasses().addListener(this.iconStyleClassChangeListener);
         this.textStyleClassChangeListener.changed(null, null, item.textStyleClasses().getValue());
         this.iconStyleClassChangeListener.changed(null, null, item.iconStyleClasses().getValue());
         this.txtText.textProperty().bind(item.text());
         this.txtText.visibleProperty().bind(item.textVisible());
         this.icoIcon.visibleProperty().bind(item.iconVisible());
         this.panBox.spacingProperty().bind(item.spacing());
      }
   }

   private void reInitState() {
      this.icoIcon.getStyleClass().clear();
      this.defaultIconStyles.forEach(this.icoIcon.getStyleClass()::add);
      this.txtText.getStyleClass().clear();
      this.defaultTextStyles.forEach(this.txtText.getStyleClass()::add);
      this.txtText.textProperty().unbind();
      this.panBox.spacingProperty().unbind();
      this.icoIcon.visibleProperty().unbind();
      this.txtText.visibleProperty().unbind();
   }

   private void removeChangeListeners(IconTextCellProperties iconTextCellProperties) {
      if (Objects.nonNull(iconTextCellProperties)) {
         iconTextCellProperties.textStyleClasses().removeListener(this.textStyleClassChangeListener);
         iconTextCellProperties.iconStyleClasses().removeListener(this.iconStyleClassChangeListener);
      }
   }
}
