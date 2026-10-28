package com.bosch.ebike.diagnostic.base.ui.control.table.cells;

import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import java.util.Objects;
import javafx.beans.value.ChangeListener;
import javafx.collections.ObservableList;
import javafx.scene.control.TableCell;
import org.apache.commons.lang3.StringUtils;

abstract class BasicCell<T, CELL_PROPERTY extends BasicCellProperties> extends TableCell<T, CELL_PROPERTY> {
   private final BdTooltip tooltip = new BdTooltip();
   private final ChangeListener<Boolean> tooltipVisibleChangeListener = (observable, oldValue, newValue) -> this.updateTooltipVisible(newValue);
   private BasicCellProperties lastItem;

   protected void updateItem(CELL_PROPERTY item, boolean empty) {
      super.updateItem((T)item, empty);
      if (Objects.nonNull(this.lastItem)) {
         this.lastItem.tooltipVisible().removeListener(this.tooltipVisibleChangeListener);
      }

      if (!empty && !Objects.isNull(item)) {
         this.tooltip.textProperty().bind(item.tooltipText());
         item.tooltipVisible().addListener(this.tooltipVisibleChangeListener);
         this.updateTooltipVisible(item.tooltipVisible().get());
      } else {
         this.tooltip.uninstall(this);
         this.tooltip.textProperty().unbind();
      }

      this.lastItem = item;
   }

   private final void updateTooltipVisible(boolean visible) {
      if (visible) {
         this.tooltip.install(this);
      } else {
         this.tooltip.uninstall(this);
      }
   }

   protected final void removeStyleClasses(ObservableList<String> styleClassList, String removeValues) {
      if (Objects.nonNull(styleClassList) && StringUtils.isNotEmpty(removeValues)) {
         String[] split = removeValues.split(",");
         if (Objects.nonNull(split) && split.length > 0) {
            styleClassList.removeAll(split);
         }
      }
   }

   protected final void addStyleClasses(ObservableList<String> styleClassList, String addValues) {
      if (Objects.nonNull(styleClassList) && StringUtils.isNotEmpty(addValues)) {
         String[] split = addValues.split(",");
         if (Objects.nonNull(split) && split.length > 0) {
            styleClassList.addAll(split);
         }
      }
   }
}
