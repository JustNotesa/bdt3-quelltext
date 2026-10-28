package com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import java.time.LocalDate;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Skin;
import javafx.scene.text.Text;

public class BdJavaFxDatePicker extends DatePicker {
   private final Text textFieldLabel = new Text();
   private final BdIconView textFieldIcon = new BdIconView();
   private BdJavaFxDatePickerSkin bdJavaFxDatePickerSkin;
   private final ObjectProperty<BdLanguage> selectedLanguageProperty = new SimpleObjectProperty<>(BdLanguage.ENGLISH);
   private final ObjectProperty<LocalDate> enabledUntilDateProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<LocalDate> fallbackDate = new SimpleObjectProperty<>();
   private final BooleanProperty validProperty = new SimpleBooleanProperty(true);

   public BdJavaFxDatePicker() {
      this.setDayCellFactory(this::createBdDayCellFactory);
      this.initUiFeedbackOnInvalid();
      this.initOnShowing();
   }

   @Override
   protected Skin<?> createDefaultSkin() {
      if (this.bdJavaFxDatePickerSkin == null) {
         this.bdJavaFxDatePickerSkin = new BdJavaFxDatePickerSkin(this);
      }

      return this.bdJavaFxDatePickerSkin;
   }

   private void initOnShowing() {
      this.setOnShowing(event -> {
         if (this.valueProperty().get() == null) {
            this.setValue(this.fallbackDate.get());
         }
      });
   }

   private void initUiFeedbackOnInvalid() {
      this.validProperty.addListener((observable, oldValue, newValue) -> {
         if (newValue) {
            this.setStyle("-fx-border-color: white;");
         } else {
            this.setStyle("-fx-border-color: red;");
         }
      });
   }

   private DateCell createBdDayCellFactory(DatePicker datePicker) {
      return new DateCell() {
         @Override
         public void updateItem(LocalDate item, boolean empty) {
            if (BdJavaFxDatePicker.this.enabledUntilDateProperty.get() != null && item.isAfter(BdJavaFxDatePicker.this.enabledUntilDateProperty.get())) {
               this.setDisable(true);
            }

            super.updateItem(item, empty);
         }
      };
   }

   public Text getTextFieldLabel() {
      return this.textFieldLabel;
   }

   public BdIconView getTextFieldIcon() {
      return this.textFieldIcon;
   }

   public ObjectProperty<BdLanguage> selectedLanguageProperty() {
      return this.selectedLanguageProperty;
   }

   public ObjectProperty<LocalDate> enabledUntilDateProperty() {
      return this.enabledUntilDateProperty;
   }

   public BooleanProperty validProperty() {
      return this.validProperty;
   }

   public ObjectProperty<LocalDate> fallbackDateProperty() {
      return this.fallbackDate;
   }
}
