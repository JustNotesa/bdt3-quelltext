package com.bosch.ebike.diagnostic.base.ui.control.checkbox;

import com.bosch.ebike.diagnostic.base.ui.control.BdHBox;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBaseBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlDeactivationBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlInfoBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlLabelBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlTooltipBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlTooltipImpl;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.font.BdFontI18n;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.scene.control.CheckBox;
import javafx.scene.input.MouseEvent;

public class BdCheckbox extends BdHBox implements BdCheckboxBase, ControlTooltipImpl {
   private final CheckBox chkBox = new CheckBox();
   protected final BdLabel label = new BdLabel();
   public static final String CHB_CONTROL = "chbControl";
   public static final String TXT_LABEL = "txtCheckbox";
   private ControlBaseBehavior baseData;
   private ControlTooltipBehavior tooltipData;
   private ControlInfoBehavior infoData;
   private ControlLabelBehavior labelData;
   private ControlDeactivationBehavior deactivationData;

   @Override
   public ControlBase getBaseImpl() {
      return this.baseData;
   }

   @Override
   public ControlTooltip getTooltipImpl() {
      return this.tooltipData;
   }

   @Override
   public ControlInfo getInfoImpl() {
      return this.infoData;
   }

   @Override
   public ControlLabel getLabelImpl() {
      return this.labelData;
   }

   @Override
   public BooleanProperty selectedProperty() {
      return this.chkBox.selectedProperty();
   }

   @Override
   public ControlDeactivation getDeactivationImpl() {
      return this.deactivationData;
   }

   @Override
   public IntegerProperty maxLinesProperty() {
      return this.label.maxLinesProperty();
   }

   @Override
   public void setMaxLines(int maxLines) {
      this.label.setMaxLines(maxLines);
   }

   @Override
   public int getMaxLines() {
      return this.label.getMaxLines();
   }

   public BdCheckbox() {
      this.getStyleClass().add("bd-checkbox");
      this.setMaxWidth(Double.NEGATIVE_INFINITY);
      this.setFillHeight(true);
      this.setSpacing(10.0);
      this.addEventHandler(MouseEvent.MOUSE_CLICKED, mouseEvent -> {
         if (!this.isDeactivated()) {
            this.chkBox.selectedProperty().setValue(!this.chkBox.selectedProperty().get());
         }
      });
      this.baseData = new ControlBaseBehavior(this);
      this.tooltipData = new ControlTooltipBehavior(this);
      this.infoData = new ControlInfoBehavior(this);
      this.labelData = new ControlLabelBehavior(this);
      this.deactivationData = new ControlDeactivationBehavior(this, this.chkBox);
      ControlBehavior.installSingleStateTooltipBehavior(this, this.tooltipData);
      this.createLayout();
   }

   protected void createLayout() {
      this.chkBox.getStyleClass().addAll("bd-checkbox-box", BdFontI18n.getStyleClass());
      this.chkBox.setId("chbControl");
      this.label.getStyleClass().add("bd-checkbox-label");
      this.label.textProperty().bind(ControlBehavior.createLabelTextBinding(this));
      this.label.visibleProperty().bind(ControlBehavior.createLabelVisibilityBinding(this));
      this.label.managedProperty().bind(this.label.visibleProperty());
      this.label.setPreferNoEllipsis(true);
      this.label.setMaxLines(2);
      this.label.setId("txtCheckbox");
      this.getChildren().addAll(this.chkBox, this.label);
   }

   @Override
   public void setBackgroundType(BdBackgroundType backgroundType) {
      this.backgroundTypeProperty().set(backgroundType);
   }

   @Override
   public BdBackgroundType getBackgroundType() {
      return this.backgroundTypeProperty().get();
   }
}
