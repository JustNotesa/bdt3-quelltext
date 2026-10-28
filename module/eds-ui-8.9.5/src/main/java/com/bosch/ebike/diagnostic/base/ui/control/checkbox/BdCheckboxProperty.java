package com.bosch.ebike.diagnostic.base.ui.control.checkbox;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlBaseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlDeactivationProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlInfoProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNode;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.IntegerPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;

public class BdCheckboxProperty implements BdCheckboxBase, ControlNodeImpl, ControlProperty<BdCheckbox> {
   private final ControlBaseProperty baseProperty = new ControlBaseProperty();
   private final ControlInfoProperty infoProperty = new ControlInfoProperty();
   private final ControlLabelProperty labelProperty = new ControlLabelProperty();
   private final ControlDeactivationProperty deactivationProperty = new ControlDeactivationProperty();
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final BooleanPropertyProperty selectedLazyProperty = new BooleanPropertyProperty();
   private final IntegerPropertyProperty lazyMaxLinesProperty = new IntegerPropertyProperty();

   @Override
   public IntegerProperty maxLinesProperty() {
      return this.lazyMaxLinesProperty.property();
   }

   @Override
   public void setMaxLines(int maxLines) {
      this.lazyMaxLinesProperty.set(maxLines);
   }

   @Override
   public int getMaxLines() {
      return (Integer)this.lazyMaxLinesProperty.get();
   }

   public void assign(BdCheckbox control) {
      this.selectedLazyProperty.assign(control.selectedProperty());
      this.baseProperty.assign(control);
      this.infoProperty.assign(control);
      this.labelProperty.assign(control);
      this.deactivationProperty.assign(control);
      this.nodeProperty.assign(control);
      this.lazyMaxLinesProperty.assign(control.maxLinesProperty());
   }

   public void unassign(BdCheckbox control) {
      this.selectedLazyProperty.unassign(control.selectedProperty());
      this.baseProperty.unassign(control);
      this.infoProperty.unassign(control);
      this.labelProperty.unassign(control);
      this.deactivationProperty.unassign(control);
      this.nodeProperty.unassign(control);
      this.lazyMaxLinesProperty.unassign(control.maxLinesProperty());
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseProperty;
   }

   @Override
   public ControlInfo getInfoImpl() {
      return this.infoProperty;
   }

   @Override
   public ControlLabel getLabelImpl() {
      return this.labelProperty;
   }

   @Override
   public ControlNode getNodeImpl() {
      return this.nodeProperty;
   }

   @Override
   public BooleanProperty selectedProperty() {
      return this.selectedLazyProperty.property();
   }

   public ControlDeactivationProperty getDeactivationImpl() {
      return this.deactivationProperty;
   }
}
