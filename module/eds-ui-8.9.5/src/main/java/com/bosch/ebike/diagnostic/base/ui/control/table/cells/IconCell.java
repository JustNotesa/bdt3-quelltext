package com.bosch.ebike.diagnostic.base.ui.control.table.cells;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javafx.beans.value.ChangeListener;

public class IconCell<T> extends BasicCell<T, IconCellProperties> {
   public static final String ICO_CELL = "icoCell";
   private final BdIconView icoIcon = new BdIconView();
   private final List<String> defaultIconStyles;
   private final ChangeListener<String> iconStyleClassChangeListener;
   private IconCellProperties iconCellProperties;

   public IconCell() {
      this.icoIcon.setId("icoCell");
      this.defaultIconStyles = new ArrayList<>();
      this.iconStyleClassChangeListener = (observable, oldValue, newValue) -> {
         this.removeStyleClasses(this.icoIcon.getStyleClass(), oldValue);
         this.addStyleClasses(this.icoIcon.getStyleClass(), newValue);
      };
      this.icoIcon.getStyleClass().forEach(this.defaultIconStyles::add);
      this.setGraphic(this.icoIcon);
   }

   protected void updateItem(IconCellProperties item, boolean empty) {
      super.updateItem(item, empty);
      this.removeChangeListeners(this.iconCellProperties);
      this.reInitState();
      this.iconCellProperties = item;
      if (!empty && !Objects.isNull(item)) {
         this.initBindings(item);
      } else {
         this.icoIcon.visibleProperty().set(false);
      }
   }

   private void initBindings(IconCellProperties item) {
      if (Objects.nonNull(item)) {
         item.iconStyleClasses().addListener(this.iconStyleClassChangeListener);
         this.iconStyleClassChangeListener.changed(null, null, item.iconStyleClasses().getValue());
         this.icoIcon.visibleProperty().bind(item.iconVisible());
      }
   }

   private void reInitState() {
      this.icoIcon.getStyleClass().clear();
      this.defaultIconStyles.forEach(this.icoIcon.getStyleClass()::add);
      this.icoIcon.visibleProperty().unbind();
   }

   private void removeChangeListeners(IconCellProperties iconCellProperties) {
      if (Objects.nonNull(iconCellProperties)) {
         iconCellProperties.iconStyleClasses().removeListener(this.iconStyleClassChangeListener);
      }
   }
}
