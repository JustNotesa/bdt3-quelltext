package com.bosch.ebike.diagnostic.base.ui.control.datepicker.label;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal.BdDatePickerTexts;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableStringValue;
import javax.inject.Inject;

public class BdDatePickerLabelViewModel implements BdViewModel {
   private final BdPropertiesFactory propertiesFactory;
   private final StringProperty textEntered = new SimpleStringProperty();
   private final StringProperty textFieldText = new SimpleStringProperty();
   private final StringProperty shownText = new SimpleStringProperty();
   private BdDatePickerTexts i18nText;
   private final ObjectProperty<Boolean> dateValidProperty = new SimpleObjectProperty<>();
   private final StringBinding sentinelDate;
   private final StringBinding promptText;
   private final BooleanProperty textFieldDisabled = new SimpleBooleanProperty(false);

   @Inject
   private BdDatePickerLabelViewModel(BdPropertiesFactory propertiesFactory, BdFormatter formatter) {
      this.propertiesFactory = propertiesFactory;
      this.i18nText = propertiesFactory.createTextProperties(BdDatePickerTexts.class);
      this.sentinelDate = formatter.localizeDate(ZonedDateTime.of(3434, 12, 31, 1, 1, 1, 1, ZoneId.systemDefault()), FormatStyle.SHORT);
      this.promptText = Bindings.createStringBinding(() -> {
         String text = this.sentinelDate.get();
         return text.replaceAll("\\d", "-");
      }, this.sentinelDate);
   }

   public BdDatePickerTexts i18nText() {
      return this.i18nText;
   }

   public StringProperty textEntered() {
      return this.textEntered;
   }

   public StringProperty textFieldText() {
      return this.textFieldText;
   }

   public ObjectProperty<Boolean> dateValidProperty() {
      return this.dateValidProperty;
   }

   public String getPromptText() {
      return this.promptText.get();
   }

   public ObservableStringValue promptTextProperty() {
      return this.promptText;
   }

   public String getShownText() {
      return this.shownText.get();
   }

   public StringProperty shownTextProperty() {
      return this.shownText;
   }

   public void setShownText(String shownText) {
      this.shownText.set(shownText);
   }

   public boolean isTextFieldDisabled() {
      return this.textFieldDisabled.get();
   }

   public BooleanProperty textFieldDisabledProperty() {
      return this.textFieldDisabled;
   }

   public void setTextFieldDisabled(boolean textFieldDisabled) {
      this.textFieldDisabled.set(textFieldDisabled);
   }
}
