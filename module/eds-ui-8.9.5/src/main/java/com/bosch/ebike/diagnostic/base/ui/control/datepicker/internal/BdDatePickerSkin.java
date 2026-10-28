package com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.google.inject.assistedinject.Assisted;
import com.sun.javafx.scene.control.DatePickerContent;
import java.time.LocalDate;
import java.time.YearMonth;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.skin.DatePickerSkin;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.util.Callback;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdDatePickerSkin extends DatePickerSkin {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdDatePickerSkin.class);
   private StackPane button;
   private VBox vbox = new VBox();
   private Text text = new Text();
   private ObjectProperty<DatePickerContent> datePickerContentProperty = new SimpleObjectProperty<>();
   private ObjectProperty<YearMonth> displayedYearMonth = new SimpleObjectProperty<>();
   private ObjectProperty<LocalDate> invalidDate = new SimpleObjectProperty<>();
   private ObjectProperty<LocalDate> enabledFromDate = new SimpleObjectProperty<>();
   private ObjectProperty<LocalDate> enabledUntilDate = new SimpleObjectProperty<>();
   private Label monthYearLabel = new Label();
   private BdDatePickerInternal datePicker;
   private Label year;
   private Label month;
   private final LanguageWrapper language;

   public StringExpression monthYearLabelText() {
      return Bindings.createStringBinding(
         () -> this.month.textProperty().get() + " " + this.year.textProperty().get(), this.month.textProperty(), this.year.textProperty()
      );
   }

   public void setEnabledFromDate(LocalDate date) {
      this.enabledFromDate.set(date);
   }

   public void invalidDate(LocalDate date) {
      this.invalidDate.set(date);
   }

   public void setEnabledUntilDate(LocalDate date) {
      this.enabledUntilDate.set(date);
   }

   public ObjectProperty<DatePickerContent> getDatePickerContentProperty() {
      return this.datePickerContentProperty;
   }

   @Inject
   public BdDatePickerSkin(@Assisted BdDatePickerInternal control, BdDatePickerTexts textProperties, LanguageWrapper language) {
      super(control);
      this.datePicker = control;
      this.language = language;
      this.addListeners();
      this.customIcon(control);
      this.addDateLabel(textProperties);
      this.datePicker.setDayCellFactory(this.dayCellFactory());
      this.datePickerContentProperty.set(this.getCustomDatePickerContent());
      this.datePickerContentProperty.get().updateValues();
   }

   private void addDateLabel(BdDatePickerTexts textProperties) {
      this.text.textProperty().bind(textProperties.date());
      this.vbox.getChildren().add(this.text);
      this.vbox.setId("date-label");
      this.getChildren().add(this.vbox);
   }

   private void addListeners() {
      this.enabledFromDate.addListener(observable -> this.datePickerContentProperty.get().updateValues());
      this.invalidDate.addListener(observable -> this.datePickerContentProperty.get().updateValues());
      this.enabledUntilDate.addListener(observable -> this.datePickerContentProperty.get().updateValues());
      this.datePicker.valueProperty().addListener((observable, oldValue, newValue) -> {
         LOGGER.info("Date changed from: {} to {}", oldValue, newValue);
         this.datePickerContentProperty.get().updateValues();
      });
      this.language.selectedLanguageProperty().addListener((observable, oldValue, newValue) -> {
         if (null != newValue) {
            this.datePickerContentProperty.get().updateDayNameCells();
            this.datePickerContentProperty.get().updateValues();
         }
      });
   }

   private void customIcon(BdDatePickerInternal control) {
      this.button = (StackPane)control.lookup(".arrow-button");
      this.button.getChildren().clear();
      this.button.getChildren().add(this.loadCalendarIcon());
   }

   private DatePickerContent getCustomDatePickerContent() {
      DatePickerContent datePickerContent = this.createPopupContent();
      this.displayedYearMonth.bind(datePickerContent.displayedYearMonthProperty());
      BorderPane borderPane = (BorderPane)datePickerContent.lookup(".month-year-pane");
      HBox hBoxMonth = (HBox)borderPane.getLeft();
      HBox hBoxYear = (HBox)borderPane.getRight();
      borderPane.setRight(null);
      borderPane.setLeft(null);
      borderPane.setCenter(hBoxMonth);
      hBoxMonth.setPadding(new Insets(12.0, 0.0, 0.0, 0.0));
      this.year = (Label)hBoxYear.lookup(".spinner-label");
      this.month = (Label)hBoxMonth.lookup(".spinner-label");
      this.monthYearLabel.textProperty().bind(this.monthYearLabelText());
      Button rightButtonMonth = (Button)hBoxMonth.lookup(".right-button");
      Button leftButtonMonth = (Button)hBoxMonth.lookup(".left-button");
      hBoxMonth.getChildren().clear();
      hBoxMonth.getChildren().add(this.monthYearLabel);
      HBox hboxLeft = new HBox(leftButtonMonth);
      hboxLeft.getStyleClass().add("spinner");
      HBox hboxRight = new HBox(rightButtonMonth);
      hboxRight.getStyleClass().add("spinner");
      borderPane.setLeft(hboxLeft);
      borderPane.setRight(hboxRight);
      datePickerContent.clearFocus();
      return datePickerContent;
   }

   private DatePickerContent createPopupContent() {
      return (DatePickerContent)this.getPopupContent();
   }

   private BdIconView loadCalendarIcon() {
      return new BdIconView(BdIcon.CALENDAR);
   }

   private Callback<DatePicker, DateCell> dayCellFactory() {
      return cell -> {
         BdDateCell bdDateCell = new BdDateCell(this.datePicker);
         bdDateCell.getEnabledFromDate().bind(this.enabledFromDate);
         bdDateCell.getInvalidDate().bind(this.invalidDate);
         bdDateCell.getDatePickerContent().bind(this.datePickerContentProperty);
         bdDateCell.getEnabledUntilDate().bind(this.enabledUntilDate);
         return bdDateCell;
      };
   }
}
