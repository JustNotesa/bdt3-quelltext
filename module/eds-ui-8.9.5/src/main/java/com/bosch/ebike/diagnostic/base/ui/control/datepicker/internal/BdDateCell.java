package com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal;

import com.sun.javafx.scene.control.DatePickerContent;
import java.time.LocalDate;
import java.time.YearMonth;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.event.EventDispatcher;
import javafx.event.EventHandler;
import javafx.scene.control.DateCell;
import javafx.scene.input.MouseEvent;

public class BdDateCell extends DateCell {
   private EventDispatcher originalEventDispatcher;
   private BdDatePickerInternal datePicker;
   private LocalDate dateDeactivate = null;
   private ObjectProperty<LocalDate> invalidDate = new SimpleObjectProperty<>();
   private ObjectProperty<DatePickerContent> datePickerContent = new SimpleObjectProperty<>();
   private ObjectProperty<LocalDate> enabledFromDate = new SimpleObjectProperty<>();
   private ObjectProperty<LocalDate> enabledUntilDate = new SimpleObjectProperty<>();
   private final EventHandler<MouseEvent> cellDeselectionHandler = e -> {
      DateCell dateCell = (DateCell)e.getSource();
      if (dateCell.getItem().equals(this.datePicker.getValue())) {
         this.dateDeactivate = this.datePicker.getValue();
         YearMonth yearMonth = this.datePickerContent.get().displayedYearMonthProperty().get();
         this.datePicker.setValue(null);
         this.datePickerContent.get().displayedYearMonthProperty().set(yearMonth);
      }
   };

   public BdDateCell(BdDatePickerInternal datePicker) {
      this.datePicker = datePicker;
      this.originalEventDispatcher = this.getEventDispatcher();
   }

   private void setCustomEventDispatcher(LocalDate item) {
      this.setEventDispatcher((event, tail) -> {
         if (event.getEventType() == MouseEvent.MOUSE_CLICKED && item.equals(this.dateDeactivate)) {
            this.dateDeactivate = null;
            return null;
         } else {
            return this.originalEventDispatcher.dispatchEvent(event, tail);
         }
      });
   }

   @Override
   public void updateItem(LocalDate item, boolean empty) {
      this.setCustomEventDispatcher(item);
      this.removeEventHandler(MouseEvent.MOUSE_PRESSED, this.cellDeselectionHandler);
      if (this.datePicker.getValue() != null && item.isEqual(this.datePicker.getValue())) {
         this.setEventHandler(MouseEvent.MOUSE_PRESSED, this.cellDeselectionHandler);
      }

      if (this.enabledFromDate.get() != null && item.isBefore(this.enabledFromDate.get())) {
         this.setDisable(true);
      }

      if (this.enabledUntilDate.get() != null && item.isAfter(this.enabledUntilDate.get())) {
         this.setDisable(true);
      }

      if (this.invalidDate.get() != null && this.invalidDate.get().equals(item)) {
         this.getStyleClass().add("invalid-cell");
      }

      if (this.datePickerContent.get() != null && this.datePickerContent.get().displayedYearMonthProperty().get() != null) {
         this.setVisible(this.datePickerContent.get().displayedYearMonthProperty().get().getMonth() == item.getMonth());
         this.setManaged(this.datePickerContent.get().displayedYearMonthProperty().get().getMonth() == item.getMonth());
         super.updateItem(item, this.datePickerContent.get().displayedYearMonthProperty().get().getMonth() != item.getMonth());
      } else {
         super.updateItem(item, empty);
      }
   }

   public ObjectProperty<LocalDate> getInvalidDate() {
      return this.invalidDate;
   }

   public ObjectProperty<LocalDate> getEnabledFromDate() {
      return this.enabledFromDate;
   }

   public ObjectProperty<DatePickerContent> getDatePickerContent() {
      return this.datePickerContent;
   }

   public ObjectProperty<LocalDate> getEnabledUntilDate() {
      return this.enabledUntilDate;
   }
}
