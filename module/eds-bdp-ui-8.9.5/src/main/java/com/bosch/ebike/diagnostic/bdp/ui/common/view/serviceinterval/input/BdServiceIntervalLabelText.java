package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.input;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.listener.UpdateStyleClassChangeListener;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.ValidationControl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.TextField;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import org.apache.commons.lang3.StringUtils;

public class BdServiceIntervalLabelText extends VBox {
   private static final String CLASS_NAME_FONT_WEIGHT_MEDIUM = "bd-font-weight--medium";
   private static final String CLASS_NAME = "serviceinterval-label-textfield";
   private static final String CLASS_NAME_TF = "textfield";
   private static final String CLASS_NAME_TF_PREFIX = "textfield--";
   private static final String CLASS_NAME_LABEL = "serviceinterval-label";
   private static final String CLASS_NAME_MESSAGE = "serviceinterval-label-message";
   private static final String CLASS_NAME_MESSAGE_PREFIX = "serviceinterval-label-message--";
   @FXML
   private BdLabel label;
   @FXML
   private BdLabel message;
   @FXML
   private TextField textField;
   private ObjectProperty<BdServiceIntervalLabelText.ValidationType> validationType;
   private BooleanProperty inputValidProperty = new SimpleBooleanProperty(true);
   private ObjectProperty<BdServiceIntervalLabelText.ValidationType> textFieldType;
   private final List<ValidationControl> validationControls = new ArrayList<>();

   public BdServiceIntervalLabelText(StringBinding labelText, boolean editable) throws IOException {
      this(labelText);
      this.setEditable(editable);
   }

   public BdServiceIntervalLabelText(StringBinding labelText) throws IOException {
      this();
      this.label.textProperty().bind(labelText);
   }

   public BdServiceIntervalLabelText() throws IOException {
      this.loadFxml();
      this.setStyleclasses();
   }

   private void setStyleclasses() {
      this.textField.getStyleClass().add("textfield");
      this.label.getStyleClass().add("serviceinterval-label");
      this.message.getStyleClass().addAll("serviceinterval-label-message", "bd-font-weight--medium");
      super.getStyleClass().add("serviceinterval-label-textfield");
   }

   private void loadFxml() throws IOException {
      FXMLLoader fxmlLoader = new FXMLLoader(BdServiceIntervalLabelText.class.getResource("BdServiceIntervalLabelText.fxml"));
      fxmlLoader.setRoot(this);
      fxmlLoader.setController(this);
      fxmlLoader.load();
   }

   @FXML
   private void initialize() {
      this.label.setFocusTraversable(false);
      this.textField.focusTraversableProperty().bind(this.focusTraversableProperty());
      this.textField.addEventHandler(KeyEvent.KEY_RELEASED, event -> this.verifyValidation());
      this.textField.textProperty().addListener((obs, oldVal, newVal) -> this.verifyValidation());
      this.textField.addEventFilter(ContextMenuEvent.CONTEXT_MENU_REQUESTED, Event::consume);
   }

   private void verifyValidation() {
      if (StringUtils.isBlank(this.textField.getText())) {
         this.setStateOk();
      } else {
         Optional<ValidationControl> first = this.validationControls
            .stream()
            .filter(vc -> vc.getPattern().matcher(this.textField.getText()).matches())
            .findFirst();
         first.ifPresentOrElse(this::setState, this::setStateOk);
      }
   }

   private void setState(ValidationControl validationControl) {
      this.setValidationType(validationControl.getValidationType());
      this.setTextFieldType(validationControl.getValidationType());
      this.message.setVisible(validationControl.getValidationType() == BdServiceIntervalLabelText.ValidationType.ERROR);
      if (validationControl.getErrorText() != null) {
         this.message.textProperty().bind(validationControl.getErrorText());
      } else {
         this.message.textProperty().unbind();
         this.message.textProperty().set("");
      }

      this.inputValidProperty.set(validationControl.getValidationType() == BdServiceIntervalLabelText.ValidationType.OK);
   }

   private void setStateOk() {
      this.setValidationType(BdServiceIntervalLabelText.ValidationType.OK);
      this.setTextFieldType(BdServiceIntervalLabelText.ValidationType.OK);
      this.message.setVisible(false);
      this.inputValidProperty.set(true);
   }

   private ObjectProperty<BdServiceIntervalLabelText.ValidationType> validationTypeProperty() {
      if (this.validationType == null) {
         this.validationType = new SimpleObjectProperty<>(this, "validationType");
         this.validationType
            .addListener(UpdateStyleClassChangeListener.enumStyleClassChangeListener(this.message.getStyleClass(), "serviceinterval-label-message--"));
      }

      return this.validationType;
   }

   public ReadOnlyBooleanProperty inputValidProperty() {
      return this.inputValidProperty;
   }

   private ObjectProperty<BdServiceIntervalLabelText.ValidationType> textFieldTypeProperty() {
      if (this.textFieldType == null) {
         this.textFieldType = new SimpleObjectProperty<>(this, "textFieldType");
         this.textFieldType.addListener(UpdateStyleClassChangeListener.enumStyleClassChangeListener(this.textField.getStyleClass(), "textfield--"));
      }

      return this.textFieldType;
   }

   public void setEditable(boolean editable) {
      this.textField.setEditable(editable);
      this.textField.setMouseTransparent(true);
   }

   private void setValidationType(BdServiceIntervalLabelText.ValidationType validationType) {
      this.validationTypeProperty().set(validationType);
   }

   private void setTextFieldType(BdServiceIntervalLabelText.ValidationType textFieldType) {
      this.textFieldTypeProperty().set(textFieldType);
   }

   public String getLabelText() {
      return this.label.textProperty().get();
   }

   public StringProperty labelTextProperty() {
      return this.label.textProperty();
   }

   public StringProperty invalidTextProperty() {
      return this.message.textProperty();
   }

   public String getTextFieldText() {
      return this.textField.textProperty().get();
   }

   public StringProperty textFieldTextProperty() {
      return this.textField.textProperty();
   }

   public void setText(String text) {
      this.textField.textProperty().set(text);
   }

   public void clearTextFieldText() {
      this.textField.clear();
   }

   public void disableTextField() {
      this.textField.disableProperty().set(true);
   }

   public void enableTextField() {
      this.textField.disableProperty().set(false);
   }

   public boolean isTextFieldDisabled() {
      return this.textField.isDisabled();
   }

   public void setValidationControls(List<ValidationControl> validationControls) {
      this.validationControls.clear();
      this.validationControls.addAll(validationControls);
      if (!validationControls.isEmpty()) {
         this.textField.addEventHandler(KeyEvent.KEY_RELEASED, event -> this.verifyValidation());
      }
   }

   public void setValidationMessage(String validationMessage) {
      this.message.setText(validationMessage);
   }

   public ReadOnlyBooleanProperty textFieldFocusedProperty() {
      return this.textField.focusedProperty();
   }

   @Override
   public void requestFocus() {
      this.textField.requestFocus();
   }

   public enum ValidationType {
      OK,
      ERROR;
   }
}
