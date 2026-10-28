package com.bosch.ebike.diagnostic.base.ui.control.progressbar;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlBaseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNode;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.property.property.IntegerPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.StringPropertyProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;

public class BdProgressBarProperty implements BdProgressBarBase, ControlNodeImpl, ControlProperty<BdProgressBar> {
   private final ControlBaseProperty baseProperty = new ControlBaseProperty();
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final IntegerPropertyProperty lazyPercentProperty = new IntegerPropertyProperty();
   private final StringPropertyProperty lazyDescriptionProperty = new StringPropertyProperty();
   private final ObjectPropertyProperty<BdIcon> lazyIconProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<BdProgressBarBase.State> lazyStateProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<BdProgressBarBase.LabelMode> lazyLabelModeProperty = new ObjectPropertyProperty<>();

   @Override
   public IntegerProperty percentProperty() {
      return this.lazyPercentProperty.property();
   }

   @Override
   public StringProperty descriptionTextProperty() {
      return this.lazyDescriptionProperty.property();
   }

   @Override
   public ObjectProperty<BdIcon> iconProperty() {
      return this.lazyIconProperty.property();
   }

   @Override
   public ObjectProperty<BdProgressBarBase.State> stateProperty() {
      return this.lazyStateProperty.property();
   }

   @Override
   public ObjectProperty<BdProgressBarBase.LabelMode> labelModeProperty() {
      return this.lazyLabelModeProperty.property();
   }

   @Override
   public ControlNode getNodeImpl() {
      return this.nodeProperty;
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseProperty;
   }

   public void assign(BdProgressBar control) {
      this.lazyPercentProperty.assign(control.percentProperty());
      this.lazyDescriptionProperty.assign(control.descriptionTextProperty());
      this.lazyIconProperty.assign(control.iconProperty());
      this.lazyStateProperty.assign(control.stateProperty());
      this.lazyLabelModeProperty.assign(control.labelModeProperty());
      this.nodeProperty.assign(control);
      this.baseProperty.assign(control);
   }

   public void unassign(BdProgressBar control) {
      this.lazyPercentProperty.unassign(control.percentProperty());
      this.lazyDescriptionProperty.unassign(control.descriptionTextProperty());
      this.lazyIconProperty.unassign(control.iconProperty());
      this.lazyStateProperty.unassign(control.stateProperty());
      this.lazyLabelModeProperty.unassign(control.labelModeProperty());
      this.nodeProperty.unassign(control);
      this.baseProperty.unassign(control);
   }
}
