package com.bosch.ebike.diagnostic.base.ui.control.datepicker;

import com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal.BdDatePickerInternal;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.sun.javafx.scene.control.DatePickerContent;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.time.format.FormatStyle;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.layout.HBox;
import javafx.util.StringConverter;
import javax.inject.Inject;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdDatePickerContentWrapped extends HBox implements BdDatePicker {
   protected final BdDatePickerInternal datePicker;
   private final DatePickerContent datePickerContent;
   private final StringProperty datePickerFormattedValueOutput = new SimpleStringProperty();
   private final StringProperty datePickerFormattedValueInput = new SimpleStringProperty();
   private final ObjectProperty<LocalDate> invalidateOnProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<LocalDate> enabledFromProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<LocalDate> enabledUntilProperty = new SimpleObjectProperty<>();
   private static final Logger LOGGER = LoggerFactory.getLogger(BdDatePickerContentWrapped.class);

   @Inject
   public BdDatePickerContentWrapped(ControlFactory controlFactory, final BdFormatter formatter) {
      this.datePicker = controlFactory.createBdDatePickerInternal();
      this.datePicker.setConverter(new StringConverter<LocalDate>() {
         public String toString(LocalDate date) {
            return date == null ? null : formatter.formatDate(date, FormatStyle.SHORT);
         }

         public LocalDate fromString(String string) {
            return StringUtils.isBlank(string) ? null : formatter.parseLocalDate(string, FormatStyle.SHORT);
         }
      });
      this.datePickerContent = this.datePicker.getDatePickerContent();
      this.getChildren().add(this.datePickerContent);
      this.datePickerContent.setMaxHeight(1.0);
      this.setMaxSize(1.0, 1.0);
      this.invalidateOnProperty.addListener((observable, oldValue, newValue) -> this.datePicker.setInvalidateOn(newValue));
      this.enabledFromProperty.addListener((observable, oldValue, newValue) -> this.datePicker.setEnabledFrom(newValue));
      this.enabledUntilProperty.addListener((observable, oldValue, newValue) -> this.datePicker.setEnabledUntil(newValue));
      this.datePickerFormattedValueInput.addListener((observable, oldValue, newValue) -> this.setDate(newValue));
      this.datePicker.valueProperty().addListener((observable, oldValue, newValue) -> {
         StringConverter<LocalDate> converter = this.datePicker.getConverter();
         this.datePickerFormattedValueOutput.set(converter.toString(newValue));
      });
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

   public StringProperty datePickerFormattedValueOutput() {
      return this.datePickerFormattedValueOutput;
   }

   public StringProperty datePickerFormattedValueInput() {
      return this.datePickerFormattedValueInput;
   }

   public void setDate(LocalDate value) {
      this.datePicker.setValue(value);
   }

   public void setDate(String dateText) {
      if (dateText != null && !dateText.isBlank()) {
         StringConverter<LocalDate> converter = this.datePicker.getConverter();

         try {
            LocalDate date = converter.fromString(dateText);
            this.datePicker.setValue(date);
         } catch (DateTimeParseException ex) {
            LOGGER.debug("Could not parse input date", ex);
         }
      } else {
         this.clearSelected();
      }
   }

   public void clearSelected() {
      YearMonth yearMonth = this.datePickerContent.displayedYearMonthProperty().get();
      this.datePicker.setValue(null);
      this.datePickerFormattedValueOutput.set(null);
      this.datePickerContent.displayedYearMonthProperty().set(yearMonth);
   }

   public ObjectProperty<LocalDate> invalidateOnProperty() {
      return this.invalidateOnProperty;
   }

   public ObjectProperty<LocalDate> enabledFromProperty() {
      return this.enabledFromProperty;
   }

   public ObjectProperty<LocalDate> selectedValueProperty() {
      return this.datePicker.valueProperty();
   }

   public ObjectProperty<LocalDate> getEnabledUntilProperty() {
      return this.enabledUntilProperty;
   }
}
