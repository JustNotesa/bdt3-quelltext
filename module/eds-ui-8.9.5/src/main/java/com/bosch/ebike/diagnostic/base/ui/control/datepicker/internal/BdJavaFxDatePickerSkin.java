package com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.google.inject.Inject;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javafx.beans.value.ObservableValue;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.VPos;
import javafx.scene.control.TextField;
import javafx.scene.control.skin.DatePickerSkin;
import javafx.scene.layout.StackPane;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdJavaFxDatePickerSkin extends DatePickerSkin {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdJavaFxDatePickerSkin.class);
   private final BdJavaFxDatePicker bdJavaFxDatePicker;
   private final TextField textField;

   @Inject
   public BdJavaFxDatePickerSkin(BdJavaFxDatePicker control) {
      super(control);
      this.bdJavaFxDatePicker = control;
      this.textField = (TextField)control.lookup(".text-field");
      this.customIcon();
      this.getChildren().add(control.getTextFieldLabel());
      this.initLanguageChangeHandling();
      this.initTextFieldListener();
   }

   private void initTextFieldListener() {
      this.textField.caretPositionProperty().addListener((observable, oldValue1, newValue1) -> this.validateTextInputAsDateAndCommit());
      this.textField.textProperty().addListener((observable, oldValue1, newValue1) -> this.validateTextInputAsDateAndCommit());
   }

   private void initLanguageChangeHandling() {
      this.bdJavaFxDatePicker.selectedLanguageProperty().addListener(this::handleLanguageChange);
      this.handleLanguageChange(null, null, null);
   }

   private void handleLanguageChange(ObservableValue<? extends BdLanguage> observableValue, BdLanguage oldValue, BdLanguage newValue) {
      String dateString = this.getConverter().toString(LocalDate.of(2222, 12, 24));
      this.bdJavaFxDatePicker.promptTextProperty().setValue(dateString.replaceAll("\\d", "-"));
      this.textField.textProperty().setValue(this.getConverter().toString(this.bdJavaFxDatePicker.getValue()));
   }

   private void validateTextInputAsDateAndCommit() {
      try {
         LocalDate date = this.getConverter().fromString(this.textField.getText());
         this.bdJavaFxDatePicker.setValue(date);
         this.bdJavaFxDatePicker.validProperty().set(true);
         if (this.bdJavaFxDatePicker.enabledUntilDateProperty().get() != null
            && date != null
            && date.isAfter(this.bdJavaFxDatePicker.enabledUntilDateProperty().get())) {
            this.bdJavaFxDatePicker.validProperty().set(false);
         }
      } catch (DateTimeParseException e) {
         this.bdJavaFxDatePicker.validProperty().set(false);
         LOGGER.debug("No valid date text entered {}", this.textField.getText());
      }
   }

   private void customIcon() {
      StackPane button = (StackPane)this.bdJavaFxDatePicker.lookup(".arrow-button");
      button.getChildren().clear();
      button.getChildren().add(this.bdJavaFxDatePicker.getTextFieldIcon());
      this.bdJavaFxDatePicker.getTextFieldIcon().setIcon(BdIcon.CALENDAR);
   }

   @Override
   protected void layoutChildren(double x, double y, double w, double h) {
      super.layoutChildren(x, y, w, h);
      this.textField.paddingProperty().set(new Insets(16.0, 0.0, 0.0, 2.0));
      this.positionInArea(this.bdJavaFxDatePicker.getTextFieldLabel(), x + 3.0, y + 2.0, w, h, 0.0, HPos.LEFT, VPos.TOP);
   }
}
