package com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlDeactivationImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlInfoImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlInputImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlLabelImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlValidationImpl;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.scene.control.SpinnerValueFactory;

public interface BdSpinnerBase<T extends Comparable<T>>
   extends ControlBaseImpl,
   ControlValidationImpl,
   ControlInfoImpl,
   ControlLabelImpl,
   ControlInputImpl,
   ControlDeactivationImpl {
   ObjectProperty<T> valueProperty();

   T getValue();

   void setValue(T value);

   ReadOnlyBooleanProperty validValueProperty();

   boolean hasValidValue();

   BooleanProperty editableProperty();

   boolean getEditable();

   void setEditable(boolean editable);

   BooleanProperty initialIncrementDisabledProperty();

   boolean isInitialIncrementDisabled();

   void setInitialIncrementDisabled(boolean disable);

   BooleanProperty initialDecrementDisabledProperty();

   boolean isInitialDecrementDisabled();

   void setInitialDecrementDisabled(boolean disable);

   ObjectProperty<SpinnerValueFactory<T>> spinnerValueFactoryProperty();

   void setSpinnerValueFactory(BdSpinnerValueFactory<T> spinnerValueFactory);

   BdSpinnerValueFactory<T> getSpinnerValueFactory();
}
