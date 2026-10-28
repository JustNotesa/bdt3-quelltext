package com.bosch.ebike.diagnostic.base.ui.control.base.property;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.StringPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.StringProperty;

public class ControlLabelProperty implements ControlLabel, ControlProperty<ControlLabel> {
   StringPropertyProperty lazyLabelTextProperty = new StringPropertyProperty();
   BooleanProperty labelProperty = new SimpleBooleanProperty();
   StringPropertyProperty lazyAsteriskTextProperty = new StringPropertyProperty();
   BooleanProperty asteriskProperty = new SimpleBooleanProperty();

   @Override
   public StringProperty labelTextProperty() {
      return this.lazyLabelTextProperty.property();
   }

   @Override
   public void setLabelText(String labelText) {
      this.lazyLabelTextProperty.set(labelText);
   }

   @Override
   public String getLabelText() {
      return this.lazyLabelTextProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty labelProperty() {
      return this.labelProperty;
   }

   @Override
   public boolean hasLabel() {
      return this.labelProperty().get();
   }

   @Override
   public StringProperty asteriskTextProperty() {
      return this.lazyAsteriskTextProperty.property();
   }

   @Override
   public void setAsteriskText(String asteriskText) {
      this.lazyAsteriskTextProperty.set(asteriskText);
   }

   @Override
   public String getAsteriskText() {
      return this.lazyAsteriskTextProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty asteriskProperty() {
      return this.asteriskProperty;
   }

   @Override
   public boolean hasAsterisk() {
      return this.asteriskProperty().get();
   }

   public void assign(ControlLabel control) {
      this.lazyLabelTextProperty.assign(control.labelTextProperty());
      this.labelProperty.bind(control.labelProperty());
      this.lazyAsteriskTextProperty.assign(control.asteriskTextProperty());
      this.asteriskProperty.bind(control.asteriskProperty());
   }

   public void unassign(ControlLabel boundControl) {
      this.lazyLabelTextProperty.unassign(boundControl.labelTextProperty());
      this.labelProperty.unbind();
      this.lazyAsteriskTextProperty.unassign(boundControl.asteriskTextProperty());
      this.asteriskProperty.unbind();
   }
}
