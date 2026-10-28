package com.bosch.ebike.diagnostic.base.ui.control.datepicker;

import com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal.BdDatePickerInternal;
import java.time.LocalDate;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.geometry.Insets;
import javafx.scene.layout.HBox;
import javax.inject.Inject;

public class BdDatePickerWrapped extends HBox implements BdDatePicker {
   private BdDatePickerInternal datePicker;
   private ObjectProperty<LocalDate> invalidateOnProperty = new SimpleObjectProperty<>();
   private ObjectProperty<LocalDate> enabledFromProperty = new SimpleObjectProperty<>();
   private ObjectProperty<LocalDate> enabledUntilProperty = new SimpleObjectProperty<>();

   @Inject
   public BdDatePickerWrapped(ControlFactory controlFactory) {
      this.datePicker = controlFactory.createBdDatePickerInternal();
      this.getChildren().add(this.datePicker);
      this.setPadding(new Insets(8.0, 8.0, 8.0, 8.0));
      this.invalidateOnProperty.addListener((observable, oldValue, newValue) -> this.datePicker.setInvalidateOn(newValue));
      this.enabledFromProperty.addListener((observable, oldValue, newValue) -> this.datePicker.setEnabledFrom(newValue));
      this.enabledUntilProperty.addListener((observable, oldValue, newValue) -> this.datePicker.setEnabledUntil(newValue));
   }

   @Override
   public void setInvalidateOn(LocalDate date) {
      this.invalidateOnProperty.set(date);
   }

   @Override
   public void setEnabledFrom(LocalDate date) {
      this.enabledFromProperty.set(date);
   }

   @Override
   public void setEnabledUntil(LocalDate date) {
      this.enabledUntilProperty.set(date);
   }

   public ObjectProperty<LocalDate> datePickerValueProperty() {
      return this.datePicker.valueProperty();
   }
}
