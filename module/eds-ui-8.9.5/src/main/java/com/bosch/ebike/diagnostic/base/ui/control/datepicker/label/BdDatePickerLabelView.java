package com.bosch.ebike.diagnostic.base.ui.control.datepicker.label;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.css.PseudoClass;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdDatePickerLabelView extends BdView<BdDatePickerLabelViewModel> {
   @FXML
   private HBox bdDatePickerLabelViewHbox;
   @FXML
   private Text dateLabelText;
   @FXML
   public TextField textfield;
   private static final String CLASS_NAME_ROOT = "bddatepicker-label";
   protected static final String CLASS_NAME_TEXTFIELD = "bddatepicker-label-textfield";
   protected static final PseudoClass NOTVALID_PSEUDO_CLASS = PseudoClass.getPseudoClass("NOTVALID");
   public static final String DATEPICKER_TEXT_FIELD = "textfield";
   private static final Logger LOGGER = LoggerFactory.getLogger(BdDatePickerLabelView.class);
   private StringProperty textEnteredProperty = new SimpleStringProperty();

   @FXML
   @Override
   protected void doInitialize() {
      this.viewModel.textEntered().bind(this.textEnteredProperty);
      this.viewModel.textFieldText().addListener((observable, oldValue, newValue) -> this.textfield.textProperty().set(newValue));
      this.viewModel.dateValidProperty().addListener((observable, oldValue, newValue) -> {
         LOGGER.info("Date valid: " + newValue + ": " + this.textfield.textProperty().get());
         this.bdDatePickerLabelViewHbox.pseudoClassStateChanged(NOTVALID_PSEUDO_CLASS, !newValue);
         this.textfield.pseudoClassStateChanged(NOTVALID_PSEUDO_CLASS, !newValue);
      });
      this.textfield.promptTextProperty().bind(this.viewModel.promptTextProperty());
      this.textfield.setOnKeyReleased(event -> {
         if (event.getCode() == KeyCode.ENTER) {
            this.notifyListeners();
         }
      });
      this.textfield.focusedProperty().addListener((o, ov, nv) -> {
         if (Boolean.FALSE.equals(nv)) {
            this.notifyListeners();
         }
      });
      this.bdDatePickerLabelViewHbox.getStyleClass().add("bddatepicker-label");
      this.textfield.getStyleClass().add("bddatepicker-label-textfield");
      this.textfield.deselect();
      this.textfield.addEventFilter(ContextMenuEvent.CONTEXT_MENU_REQUESTED, Event::consume);
      this.textfield.disableProperty().bind(this.viewModel.textFieldDisabledProperty());
      this.viewModel.shownTextProperty().bind(this.textfield.textProperty());
   }

   private void notifyListeners() {
      if (StringUtils.isBlank(this.textfield.getText())) {
         this.textEnteredProperty.set(null);
         this.textEnteredProperty.set("");
      } else {
         this.textEnteredProperty.set(this.textfield.getText());
      }
   }

   public Text getDateLabelText() {
      return this.dateLabelText;
   }
}
