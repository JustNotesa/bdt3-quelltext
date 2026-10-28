package com.bosch.ebike.diagnostic.base.ui.control.dropdown;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInput;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlValidation;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlBaseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlDeactivationProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlInfoProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlInputProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlValidationProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import java.util.function.Function;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.collections.ObservableList;
import javafx.scene.control.ListCell;
import javafx.util.StringConverter;
import org.jetbrains.annotations.Nullable;

public class BdDropDownProperty<T> implements BdDropDownBase<T>, ControlNodeImpl, ControlProperty<BdDropDown<T>> {
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final ControlBaseProperty baseProperty = new ControlBaseProperty();
   private final ControlInfoProperty infoProperty = new ControlInfoProperty();
   private final ControlInputProperty inputProperty = new ControlInputProperty();
   private final ControlLabelProperty labelProperty = new ControlLabelProperty();
   private final ControlValidationProperty validationProperty = new ControlValidationProperty();
   private final ObjectPropertyProperty<ObservableList<T>> lazyItemsProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<T> lazyValueProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<StringConverter<T>> lazyConverterProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<ListCell<T>> lazyButtonCellProperty = new ObjectPropertyProperty<>();
   private final BooleanPropertyProperty lazyAutomaticallyAddUnknownValuesProperty = new BooleanPropertyProperty();
   private final ObjectPropertyProperty<Function<T, StringBinding>> lazyItemTranslatorProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<Function<T, StringBinding>> lazyHoverItemTranslatorProperty = new ObjectPropertyProperty<>();
   private final ControlDeactivationProperty deactivationProperty = new ControlDeactivationProperty();

   public ControlBaseProperty getBaseImpl() {
      return this.baseProperty;
   }

   public ControlNodeProperty getNodeImpl() {
      return this.nodeProperty;
   }

   public ControlInfoProperty getInfoImpl() {
      return this.infoProperty;
   }

   public ControlLabelProperty getLabelImpl() {
      return this.labelProperty;
   }

   @Override
   public ControlValidation getValidationImpl() {
      return this.validationProperty;
   }

   @Override
   public ControlInput getInputImpl() {
      return this.inputProperty;
   }

   @Override
   public ObjectProperty<ObservableList<T>> itemsProperty() {
      return this.lazyItemsProperty.property();
   }

   @Override
   public ObjectProperty<T> valueProperty() {
      return this.lazyValueProperty.property();
   }

   @Override
   public ObjectProperty<StringConverter<T>> converterProperty() {
      return this.lazyConverterProperty.property();
   }

   @Override
   public ObjectProperty<ListCell<T>> buttonCellProperty() {
      return this.lazyButtonCellProperty.property();
   }

   @Override
   public BooleanProperty automaticallyAddUnknownValuesProperty() {
      return this.lazyAutomaticallyAddUnknownValuesProperty.property();
   }

   @Override
   public ObjectProperty<Function<@Nullable T, StringBinding>> itemTranslatorProperty() {
      return this.lazyItemTranslatorProperty.property();
   }

   @Override
   public ObjectProperty<Function<@Nullable T, StringBinding>> hoverItemTranslatorProperty() {
      return this.lazyHoverItemTranslatorProperty.property();
   }

   @Override
   public void setItemTranslator(Function<@Nullable T, StringBinding> translator) {
      this.lazyItemTranslatorProperty.set(translator);
   }

   @Override
   public Function<@Nullable T, StringBinding> getItemTranslator() {
      return this.lazyItemTranslatorProperty.get();
   }

   public ControlDeactivationProperty getDeactivationImpl() {
      return this.deactivationProperty;
   }

   public void assign(BdDropDown<T> control) {
      this.nodeProperty.assign(control);
      this.baseProperty.assign(control);
      this.infoProperty.assign(control);
      this.inputProperty.assign(control);
      this.labelProperty.assign(control);
      this.validationProperty.assign(control);
      this.deactivationProperty.assign(control);
      this.lazyItemsProperty.assign(control.itemsProperty());
      this.lazyValueProperty.assign(control.valueProperty());
      this.lazyConverterProperty.assign(control.converterProperty());
      this.lazyButtonCellProperty.assign(control.buttonCellProperty());
      this.lazyAutomaticallyAddUnknownValuesProperty.assign(control.automaticallyAddUnknownValuesProperty());
      this.lazyItemTranslatorProperty.assign(control.itemTranslatorProperty());
      this.lazyHoverItemTranslatorProperty.assign(control.hoverItemTranslatorProperty());
   }

   public void unassign(BdDropDown<T> boundControl) {
      this.nodeProperty.unassign(boundControl);
      this.baseProperty.unassign(boundControl);
      this.infoProperty.unassign(boundControl);
      this.inputProperty.unassign(boundControl);
      this.labelProperty.unassign(boundControl);
      this.validationProperty.unassign(boundControl);
      this.deactivationProperty.unassign(boundControl);
      this.lazyItemsProperty.unassign(boundControl.itemsProperty());
      this.lazyValueProperty.unassign(boundControl.valueProperty());
      this.lazyConverterProperty.unassign(boundControl.converterProperty());
      this.lazyButtonCellProperty.unassign(boundControl.buttonCellProperty());
      this.lazyAutomaticallyAddUnknownValuesProperty.unassign(boundControl.automaticallyAddUnknownValuesProperty());
      this.lazyItemTranslatorProperty.unassign(boundControl.itemTranslatorProperty());
      this.lazyHoverItemTranslatorProperty.unassign(boundControl.hoverItemTranslatorProperty());
   }
}
