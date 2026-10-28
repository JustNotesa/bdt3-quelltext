package com.bosch.ebike.diagnostic.base.ui.control.labeltext;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInput;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlValidation;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlBaseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlDeactivationProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlInfoProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlInputProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNode;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlValidationProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.StringPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.ObservableList;
import javafx.scene.Scene;

public class BdLabelTextProperty implements BdLabelTextBase, ControlNodeImpl, ControlProperty<BdLabelText> {
   private final ControlBaseProperty baseProperty = new ControlBaseProperty();
   private final ControlInfoProperty infoProperty = new ControlInfoProperty();
   private final ControlInputProperty inputProperty = new ControlInputProperty();
   private final ControlLabelProperty labelProperty = new ControlLabelProperty();
   private final ControlDeactivationProperty deactivationProperty = new ControlDeactivationProperty();
   private final ControlValidationProperty validationProperty = new ControlValidationProperty();
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final StringPropertyProperty textProperty = new StringPropertyProperty();
   private final BooleanPropertyProperty enableObfuscationProperty = new BooleanPropertyProperty();
   private final ObjectPropertyProperty<ObservableList<BdLabelTextButtonProperty>> buttonProperties = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<Runnable> onEscapePressedProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<Runnable> onEnterPressedProperty = new ObjectPropertyProperty<>();
   private final ObjectProperty<Scene> sceneProperty = new SimpleObjectProperty<>();

   @Override
   public ControlBase getBaseImpl() {
      return this.baseProperty;
   }

   @Override
   public ControlNode getNodeImpl() {
      return this.nodeProperty;
   }

   @Override
   public ControlInfo getInfoImpl() {
      return this.infoProperty;
   }

   @Override
   public ControlInput getInputImpl() {
      return this.inputProperty;
   }

   @Override
   public ControlLabel getLabelImpl() {
      return this.labelProperty;
   }

   @Override
   public ControlDeactivation getDeactivationImpl() {
      return this.deactivationProperty;
   }

   @Override
   public ControlValidation getValidationImpl() {
      return this.validationProperty;
   }

   @Override
   public StringProperty textProperty() {
      return this.textProperty.property();
   }

   @Override
   public BooleanProperty enableObfuscationProperty() {
      return this.enableObfuscationProperty.property();
   }

   @Override
   public ObjectProperty<ObservableList<BdLabelTextButtonProperty>> buttonProperties() {
      return this.buttonProperties.property();
   }

   @Override
   public ObjectProperty<Runnable> onEscapePressedProperty() {
      return this.onEscapePressedProperty.property();
   }

   @Override
   public ObjectProperty<Runnable> onEnterPressedProperty() {
      return this.onEnterPressedProperty.property();
   }

   public ReadOnlyObjectProperty<Scene> sceneProperty() {
      return this.sceneProperty;
   }

   public void assign(BdLabelText control) {
      this.baseProperty.assign(control);
      this.infoProperty.assign(control);
      this.inputProperty.assign(control);
      this.labelProperty.assign(control);
      this.deactivationProperty.assign(control);
      this.validationProperty.assign(control);
      this.nodeProperty.assign(control);
      this.textProperty.assign(control.textProperty());
      this.enableObfuscationProperty.assign(control.enableObfuscationProperty());
      this.buttonProperties.assign(control.buttonProperties());
      this.onEscapePressedProperty.assign(control.onEscapePressedProperty());
      this.onEnterPressedProperty.assign(control.onEnterPressedProperty());
      this.sceneProperty.bind(control.sceneProperty());
   }

   public void unassign(BdLabelText boundControl) {
      this.baseProperty.unassign(boundControl);
      this.infoProperty.unassign(boundControl);
      this.inputProperty.unassign(boundControl);
      this.labelProperty.unassign(boundControl);
      this.deactivationProperty.unassign(boundControl);
      this.validationProperty.unassign(boundControl);
      this.nodeProperty.unassign(boundControl);
      this.textProperty.unassign(boundControl.textProperty());
      this.enableObfuscationProperty.unassign(boundControl.enableObfuscationProperty());
      this.buttonProperties.unassign(boundControl.buttonProperties());
      this.onEscapePressedProperty.unassign(boundControl.onEscapePressedProperty());
      this.onEnterPressedProperty.unassign(boundControl.onEnterPressedProperty());
      this.sceneProperty.unbind();
   }
}
