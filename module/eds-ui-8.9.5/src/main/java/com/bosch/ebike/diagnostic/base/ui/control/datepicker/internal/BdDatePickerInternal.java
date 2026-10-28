package com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal;

import com.bosch.ebike.diagnostic.base.ui.control.datepicker.BdDatePicker;
import com.bosch.ebike.diagnostic.base.ui.control.datepicker.ControlFactory;
import com.sun.javafx.scene.control.DatePickerContent;
import java.time.LocalDate;
import java.time.YearMonth;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Skin;
import javax.inject.Inject;

public class BdDatePickerInternal extends DatePicker implements BdDatePicker {
   private final ControlFactory controlFactory;
   private BdDatePickerSkin bdDatePickerSkin;
   private DatePickerContent datePickerContent;

   @Inject
   public BdDatePickerInternal(ControlFactory controlFactory) {
      this.controlFactory = controlFactory;
      this.setMinWidth(150.0);
      this.setShowWeekNumbers(false);
   }

   @Override
   protected Skin<?> createDefaultSkin() {
      if (this.bdDatePickerSkin == null) {
         this.bdDatePickerSkin = this.controlFactory.createBdDatePickerSkin(this);
      }

      return this.bdDatePickerSkin;
   }

   public DatePickerContent getDatePickerContent() {
      this.datePickerContent = ((BdDatePickerSkin)this.createDefaultSkin()).getDatePickerContentProperty().get();
      this.datePickerContent.updateGrid();
      return this.datePickerContent;
   }

   @Override
   public void setInvalidateOn(LocalDate date) {
      this.bdDatePickerSkin.invalidDate(date);
   }

   @Override
   public void setEnabledFrom(LocalDate date) {
      if (date != null && this.getValue() != null && this.getValue().isBefore(date)) {
         YearMonth yearMonth = this.bdDatePickerSkin.getDatePickerContentProperty().get().displayedYearMonthProperty().get();
         this.setValue(null);
         this.bdDatePickerSkin.getDatePickerContentProperty().get().displayedYearMonthProperty().set(yearMonth);
      }

      this.bdDatePickerSkin.setEnabledFromDate(date);
   }

   @Override
   public void setEnabledUntil(LocalDate date) {
      this.bdDatePickerSkin.setEnabledUntilDate(date);
   }
}
