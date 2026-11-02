package com.bosch.ebike.diagnostic.base.ui.control.dropdown;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlDeactivationImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlInfoImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlInputImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlLabelImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlValidationImpl;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import java.util.Objects;
import java.util.function.Function;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.scene.control.ListCell;
import javafx.util.StringConverter;

public interface BdDropDownBase<T> extends ControlBaseImpl, ControlLabelImpl, ControlInfoImpl, ControlValidationImpl, ControlInputImpl, ControlDeactivationImpl {
   ObjectProperty<ObservableList<T>> itemsProperty();

   ObjectProperty<T> valueProperty();

   ObjectProperty<StringConverter<T>> converterProperty();

   ObjectProperty<ListCell<T>> buttonCellProperty();

   BooleanProperty automaticallyAddUnknownValuesProperty();

   ObjectProperty<Function<T, StringBinding>> itemTranslatorProperty();

   ObjectProperty<Function<T, StringBinding>> hoverItemTranslatorProperty();

   void setItemTranslator(Function<T, StringBinding> itemTranslator);

   Function<T, StringBinding> getItemTranslator();

   default StringBinding translateToBinding(ObservableValue<T> itemProperty) {
      return BindingUtils.createStringBindingBinding(
         () -> {
            T item = itemProperty.getValue();
            return this.itemTranslatorProperty().get() != null
               ? this.itemTranslatorProperty().get().apply(item)
               : Bindings.createStringBinding(() -> Objects.toString(item, ""), itemProperty);
         },
         this.itemTranslatorProperty(),
         itemProperty
      );
   }

   default StringBinding translateToHoverBinding(ObservableValue<T> itemProperty) {
      return BindingUtils.createStringBindingBinding(
         () -> {
            T item = itemProperty.getValue();
            return this.hoverItemTranslatorProperty().get() != null
               ? this.hoverItemTranslatorProperty().get().apply(item)
               : Bindings.createStringBinding(() -> Objects.toString(item, ""), itemProperty);
         },
         this.hoverItemTranslatorProperty(),
         itemProperty
      );
   }

   default String translate(ObservableValue<T> itemProperty) {
      return this.translateToBinding(itemProperty).get();
   }
}
