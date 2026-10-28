package com.bosch.ebike.diagnostic.base.ui.control.labeltext;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlDeactivationImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlInfoImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlInputImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlLabelImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlValidationImpl;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public interface BdLabelTextBase extends ControlBaseImpl, ControlDeactivationImpl, ControlInputImpl, ControlValidationImpl, ControlInfoImpl, ControlLabelImpl {
   StringProperty textProperty();

   BooleanProperty enableObfuscationProperty();

   ObjectProperty<ObservableList<BdLabelTextButtonProperty>> buttonProperties();

   ObjectProperty<Runnable> onEscapePressedProperty();

   ObjectProperty<Runnable> onEnterPressedProperty();

   default BdLabelTextButtonProperty addButton(BdIcon icon, Runnable action) {
      ObservableList<BdLabelTextButtonProperty> buttonPropertyList = this.buttonProperties().get();
      if (buttonPropertyList == null) {
         buttonPropertyList = FXCollections.observableArrayList();
         this.buttonProperties().set(buttonPropertyList);
      }

      BdLabelTextButtonProperty buttonProperty = new BdLabelTextButtonProperty(icon, action);
      buttonPropertyList.add(buttonProperty);
      return buttonProperty;
   }

   default BdLabelTextButtonProperty setButton(BdIcon icon, Runnable action) {
      ObservableList<BdLabelTextButtonProperty> buttonPropertyList = this.buttonProperties().get();
      if (buttonPropertyList == null) {
         buttonPropertyList = FXCollections.observableArrayList();
         this.buttonProperties().set(buttonPropertyList);
      }

      BdLabelTextButtonProperty buttonProperty = new BdLabelTextButtonProperty(icon, action);
      buttonPropertyList.setAll(buttonProperty);
      return buttonProperty;
   }
}
