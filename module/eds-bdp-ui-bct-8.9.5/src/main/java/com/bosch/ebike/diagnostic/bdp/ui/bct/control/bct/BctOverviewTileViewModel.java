package com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileIconsVisibility;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.geometry.Pos;

public class BctOverviewTileViewModel extends AbstractBctTileViewModel {
   private final BooleanProperty tooltipVisible = new SimpleBooleanProperty(false);
   private final ObjectProperty<Pos> statusIconAlignment = new SimpleObjectProperty<>(Pos.CENTER_LEFT);
   private final ComponentTileIconsVisibility componentTileIconsVisibility = new ComponentTileIconsVisibility();
   @InjectTexts
   protected ComponentTileTexts componentTileTexts;

   public ComponentTileIconsVisibility getComponentTileIconsVisibility() {
      return this.componentTileIconsVisibility;
   }

   public BooleanProperty getTooltipVisible() {
      return this.tooltipVisible;
   }

   protected ComponentTileTexts getComponentTileTexts() {
      return this.componentTileTexts;
   }

   public ObjectProperty<Pos> statusIconAlignmentProperty() {
      return this.statusIconAlignment;
   }

   public void setActionTileStateIdle() {
      this.getStatePolygonProperty().fillProperty().set(BdColor.TRANSPARENT.get());
      this.getIcoStateProperty().setIcon(BdIcon.EDIT);
      this.getTxtStateProperty().bind(this.componentTileTexts.notExecuted());
      this.getIsInactiveProperty().set(true);
   }

   public void setActionTileStateFinished() {
      this.getStatePolygonProperty().fillProperty().set(BdColor.BLUE_80.get());
      this.getIcoStateProperty().setIcon(BdIcon.CHECKMARK);
      this.getTxtStateProperty().bind(this.componentTileTexts.executed());
      this.getIsInactiveProperty().set(false);
   }

   public void setActionTileStateError() {
      this.getStatePolygonProperty().fillProperty().set(BdColor.RED_65.get());
      this.getIcoStateProperty().setIcon(BdIcon.INFO_I_FRAME);
      this.getTxtStateProperty().bind(this.componentTileTexts.canceled());
      this.getIsInactiveProperty().set(false);
   }
}
