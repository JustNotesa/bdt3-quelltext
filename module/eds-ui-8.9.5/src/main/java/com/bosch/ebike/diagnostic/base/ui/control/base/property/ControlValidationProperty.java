package com.bosch.ebike.diagnostic.base.ui.control.base.property;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlValidation;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.StringPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.Node;

public class ControlValidationProperty implements ControlValidation, ControlProperty<ControlValidation> {
   ObjectPropertyProperty<Node> errorContentPropertyProperty = new ObjectPropertyProperty<>();
   StringPropertyProperty errorTextPropertyProperty = new StringPropertyProperty();
   BooleanProperty errorProperty = new SimpleBooleanProperty();
   ObjectPropertyProperty<Node> warningContentPropertyProperty = new ObjectPropertyProperty<>();
   StringPropertyProperty warningTextPropertyProperty = new StringPropertyProperty();
   BooleanProperty warningProperty = new SimpleBooleanProperty();
   BooleanProperty issueProperty = new SimpleBooleanProperty();
   ObjectPropertyProperty<Node> verifiedContentPropertyProperty = new ObjectPropertyProperty<>();
   StringPropertyProperty verifiedTextPropertyProperty = new StringPropertyProperty();
   BooleanProperty verifiedProperty = new SimpleBooleanProperty();
   BooleanProperty validatedProperty = new SimpleBooleanProperty();

   @Override
   public ObjectProperty<Node> errorContentProperty() {
      return this.errorContentPropertyProperty.property();
   }

   @Override
   public void setErrorContent(Node content) {
      this.errorContentPropertyProperty.set(content);
   }

   @Override
   public Node getErrorContent() {
      return this.errorContentPropertyProperty.get();
   }

   @Override
   public StringProperty errorTextProperty() {
      return this.errorTextPropertyProperty.property();
   }

   @Override
   public void setErrorText(String text) {
      this.errorTextPropertyProperty.set(text);
   }

   @Override
   public String getErrorText() {
      return this.errorTextPropertyProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty errorProperty() {
      return this.errorProperty;
   }

   @Override
   public boolean hasError() {
      return this.errorProperty().get();
   }

   @Override
   public ObjectProperty<Node> warningContentProperty() {
      return this.warningContentPropertyProperty.property();
   }

   @Override
   public void setWarningContent(Node content) {
      this.warningContentPropertyProperty.set(content);
   }

   @Override
   public Node getWarningContent() {
      return this.warningContentPropertyProperty.get();
   }

   @Override
   public StringProperty warningTextProperty() {
      return this.warningTextPropertyProperty.property();
   }

   @Override
   public void setWarningText(String text) {
      this.warningTextPropertyProperty.set(text);
   }

   @Override
   public String getWarningText() {
      return this.warningTextPropertyProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty warningProperty() {
      return this.warningProperty;
   }

   @Override
   public boolean hasWarning() {
      return this.warningProperty().get();
   }

   @Override
   public ReadOnlyBooleanProperty issueProperty() {
      return this.issueProperty;
   }

   @Override
   public boolean hasIssue() {
      return this.issueProperty().get();
   }

   @Override
   public ObjectProperty<Node> verifiedContentProperty() {
      return this.verifiedContentPropertyProperty.property();
   }

   @Override
   public void setVerifiedContent(Node content) {
      this.verifiedContentPropertyProperty.set(content);
   }

   @Override
   public Node getVerifiedContent() {
      return this.verifiedContentPropertyProperty.get();
   }

   @Override
   public StringProperty verifiedTextProperty() {
      return this.verifiedTextPropertyProperty.property();
   }

   @Override
   public void setVerifiedText(String text) {
      this.verifiedTextPropertyProperty.set(text);
   }

   @Override
   public String getVerifiedText() {
      return this.verifiedTextPropertyProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty verifiedProperty() {
      return this.verifiedProperty;
   }

   @Override
   public boolean isVerified() {
      return this.verifiedProperty().get();
   }

   @Override
   public ReadOnlyBooleanProperty validatedProperty() {
      return this.validatedProperty;
   }

   @Override
   public boolean isValidated() {
      return this.validatedProperty().get();
   }

   public void assign(ControlValidation control) {
      this.errorContentPropertyProperty.assign(control.errorContentProperty());
      this.errorTextPropertyProperty.assign(control.errorTextProperty());
      this.errorProperty.bind(control.errorProperty());
      this.warningContentPropertyProperty.assign(control.warningContentProperty());
      this.warningTextPropertyProperty.assign(control.warningTextProperty());
      this.warningProperty.bind(control.warningProperty());
      this.issueProperty.bind(control.issueProperty());
      this.verifiedContentPropertyProperty.assign(control.verifiedContentProperty());
      this.verifiedTextPropertyProperty.assign(control.verifiedTextProperty());
      this.verifiedProperty.bind(control.verifiedProperty());
      this.validatedProperty.bind(control.validatedProperty());
   }

   public void unassign(ControlValidation boundControl) {
      this.errorContentPropertyProperty.unassign(boundControl.errorContentProperty());
      this.errorTextPropertyProperty.unassign(boundControl.errorTextProperty());
      this.errorProperty.unbind();
      this.warningContentPropertyProperty.unassign(boundControl.warningContentProperty());
      this.warningTextPropertyProperty.unassign(boundControl.warningTextProperty());
      this.warningProperty.unbind();
      this.issueProperty.unbind();
      this.verifiedContentPropertyProperty.unassign(boundControl.verifiedContentProperty());
      this.verifiedTextPropertyProperty.unassign(boundControl.verifiedTextProperty());
      this.verifiedProperty.unbind();
      this.validatedProperty.unbind();
   }
}
