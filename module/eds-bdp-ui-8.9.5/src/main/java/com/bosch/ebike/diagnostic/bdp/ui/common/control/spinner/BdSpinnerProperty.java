package com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlBaseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlDeactivationProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlInfoProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlInputProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlValidationProperty;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.control.SpinnerValueFactory;

public class BdSpinnerProperty<T extends Comparable<T>> implements BdSpinnerBase<T>, ControlNodeImpl, ControlProperty<BdSpinner<T>> {
   private final List<Consumer<BdSpinner<T>>> outstandingActions = new ArrayList<>();
   final ObjectProperty<BdSpinner<T>> controlProperty = new SimpleObjectProperty<>();
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final ControlBaseProperty baseProperty = new ControlBaseProperty();
   private final ControlValidationProperty validationProperty = new ControlValidationProperty();
   private final ControlInfoProperty infoProperty = new ControlInfoProperty();
   private final ControlLabelProperty labelProperty = new ControlLabelProperty();
   private final ControlInputProperty inputProperty = new ControlInputProperty();
   private final ObjectPropertyProperty<T> lazyValueProperty = new ObjectPropertyProperty<>();
   private final BooleanProperty validValueProperty = new SimpleBooleanProperty();
   private final BooleanPropertyProperty lazyEditableProperty = new BooleanPropertyProperty();
   private final BooleanPropertyProperty lazyInitialIncrementDisabledProperty = new BooleanPropertyProperty();
   private final BooleanPropertyProperty lazyInitialDecrementDisabledProperty = new BooleanPropertyProperty();
   private final ObjectPropertyProperty<SpinnerValueFactory<T>> lazySpinnerValueFactoryProperty = new ObjectPropertyProperty<>();
   private final ControlDeactivationProperty deactivationProperty = new ControlDeactivationProperty();

   public BdSpinnerProperty() {
      ListenerHandle.<BdSpinner<T>>createReadableFor(this.controlProperty, control -> {
         if (control != null) {
            this.outstandingActions.forEach(controlConsumer -> controlConsumer.accept(control));
         }

         this.outstandingActions.clear();
      }).subscribe();
   }

   public ControlNodeProperty getNodeImpl() {
      return this.nodeProperty;
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseProperty;
   }

   public ControlValidationProperty getValidationImpl() {
      return this.validationProperty;
   }

   public ControlInfoProperty getInfoImpl() {
      return this.infoProperty;
   }

   public ControlLabelProperty getLabelImpl() {
      return this.labelProperty;
   }

   public ControlInputProperty getInputImpl() {
      return this.inputProperty;
   }

   @Override
   public ObjectProperty<T> valueProperty() {
      return this.lazyValueProperty.property();
   }

   @Override
   public T getValue() {
      return this.lazyValueProperty.get();
   }

   @Override
   public void setValue(T value) {
      this.lazyValueProperty.set(value);
   }

   @Override
   public ReadOnlyBooleanProperty validValueProperty() {
      return this.validValueProperty;
   }

   @Override
   public boolean hasValidValue() {
      return this.validValueProperty.get();
   }

   @Override
   public BooleanProperty editableProperty() {
      return this.lazyEditableProperty.property();
   }

   @Override
   public boolean getEditable() {
      return this.lazyEditableProperty.get();
   }

   @Override
   public void setEditable(boolean editable) {
      this.lazyEditableProperty.set(editable);
   }

   @Override
   public BooleanProperty initialIncrementDisabledProperty() {
      return this.lazyInitialIncrementDisabledProperty.property();
   }

   @Override
   public boolean isInitialIncrementDisabled() {
      return this.lazyInitialIncrementDisabledProperty.get();
   }

   @Override
   public void setInitialIncrementDisabled(boolean disable) {
      this.lazyInitialIncrementDisabledProperty.set(disable);
   }

   @Override
   public BooleanProperty initialDecrementDisabledProperty() {
      return this.lazyInitialDecrementDisabledProperty.property();
   }

   @Override
   public boolean isInitialDecrementDisabled() {
      return this.lazyInitialDecrementDisabledProperty.get();
   }

   @Override
   public void setInitialDecrementDisabled(boolean disable) {
      this.lazyInitialDecrementDisabledProperty.set(disable);
   }

   @Override
   public ObjectProperty<SpinnerValueFactory<T>> spinnerValueFactoryProperty() {
      return this.lazySpinnerValueFactoryProperty.property();
   }

   @Override
   public BdSpinnerValueFactory<T> getSpinnerValueFactory() {
      return (BdSpinnerValueFactory<T>)this.lazySpinnerValueFactoryProperty.get();
   }

   @Override
   public void setSpinnerValueFactory(BdSpinnerValueFactory<T> spinnerValueFactory) {
      this.lazySpinnerValueFactoryProperty.set(spinnerValueFactory);
   }

   public void assign(BdSpinner<T> control) {
      this.nodeProperty.assign(control);
      this.baseProperty.assign(control);
      this.validationProperty.assign(control);
      this.infoProperty.assign(control);
      this.labelProperty.assign(control);
      this.inputProperty.assign(control);
      this.deactivationProperty.assign(control);
      this.lazyValueProperty.assign(control.valueProperty());
      this.validValueProperty.bind(control.validValueProperty());
      this.lazyEditableProperty.assign(control.editableProperty());
      this.lazyInitialIncrementDisabledProperty.assign(control.initialIncrementDisabledProperty());
      this.lazyInitialDecrementDisabledProperty.assign(control.initialDecrementDisabledProperty());
      this.lazySpinnerValueFactoryProperty.assign(control.spinnerValueFactoryProperty());
   }

   public void unassign(BdSpinner<T> boundControl) {
      this.nodeProperty.unassign(boundControl);
      this.baseProperty.unassign(boundControl);
      this.validationProperty.unassign(boundControl);
      this.infoProperty.unassign(boundControl);
      this.labelProperty.unassign(boundControl);
      this.inputProperty.unassign(boundControl);
      this.deactivationProperty.unassign(boundControl);
      this.lazyValueProperty.unassign(boundControl.valueProperty());
      this.validValueProperty.unbind();
      this.lazyEditableProperty.unassign(boundControl.editableProperty());
      this.lazyInitialIncrementDisabledProperty.unassign(boundControl.initialIncrementDisabledProperty());
      this.lazyInitialDecrementDisabledProperty.unassign(boundControl.initialDecrementDisabledProperty());
      this.lazySpinnerValueFactoryProperty.unassign(boundControl.spinnerValueFactoryProperty());
   }

   public ControlDeactivationProperty getDeactivationImpl() {
      return this.deactivationProperty;
   }
}
