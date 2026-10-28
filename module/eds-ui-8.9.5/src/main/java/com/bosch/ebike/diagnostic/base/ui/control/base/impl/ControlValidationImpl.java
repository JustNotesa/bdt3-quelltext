package com.bosch.ebike.diagnostic.base.ui.control.base.impl;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlValidation;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.Node;

public interface ControlValidationImpl extends ControlValidation {
   @Override
   default ObjectProperty<Node> errorContentProperty() {
      return this.getValidationImpl().errorContentProperty();
   }

   @Override
   default void setErrorContent(Node content) {
      this.getValidationImpl().setErrorContent(content);
   }

   @Override
   default Node getErrorContent() {
      return this.getValidationImpl().getErrorContent();
   }

   @Override
   default StringProperty errorTextProperty() {
      return this.getValidationImpl().errorTextProperty();
   }

   @Override
   default void setErrorText(String text) {
      this.getValidationImpl().setErrorText(text);
   }

   @Override
   default String getErrorText() {
      return this.getValidationImpl().getErrorText();
   }

   @Override
   default ReadOnlyBooleanProperty errorProperty() {
      return this.getValidationImpl().errorProperty();
   }

   @Override
   default boolean hasError() {
      return this.getValidationImpl().hasError();
   }

   @Override
   default ObjectProperty<Node> warningContentProperty() {
      return this.getValidationImpl().warningContentProperty();
   }

   @Override
   default void setWarningContent(Node content) {
      this.getValidationImpl().setWarningContent(content);
   }

   @Override
   default Node getWarningContent() {
      return this.getValidationImpl().getWarningContent();
   }

   @Override
   default StringProperty warningTextProperty() {
      return this.getValidationImpl().warningTextProperty();
   }

   @Override
   default void setWarningText(String text) {
      this.getValidationImpl().setWarningText(text);
   }

   @Override
   default String getWarningText() {
      return this.getValidationImpl().getWarningText();
   }

   @Override
   default ReadOnlyBooleanProperty warningProperty() {
      return this.getValidationImpl().warningProperty();
   }

   @Override
   default boolean hasWarning() {
      return this.getValidationImpl().hasWarning();
   }

   @Override
   default ReadOnlyBooleanProperty issueProperty() {
      return this.getValidationImpl().issueProperty();
   }

   @Override
   default boolean hasIssue() {
      return this.getValidationImpl().hasIssue();
   }

   @Override
   default ObjectProperty<Node> verifiedContentProperty() {
      return this.getValidationImpl().verifiedContentProperty();
   }

   @Override
   default void setVerifiedContent(Node content) {
      this.getValidationImpl().setVerifiedContent(content);
   }

   @Override
   default Node getVerifiedContent() {
      return this.getValidationImpl().getVerifiedContent();
   }

   @Override
   default StringProperty verifiedTextProperty() {
      return this.getValidationImpl().verifiedTextProperty();
   }

   @Override
   default void setVerifiedText(String text) {
      this.getValidationImpl().setVerifiedText(text);
   }

   @Override
   default String getVerifiedText() {
      return this.getValidationImpl().getVerifiedText();
   }

   @Override
   default ReadOnlyBooleanProperty verifiedProperty() {
      return this.getValidationImpl().verifiedProperty();
   }

   @Override
   default boolean isVerified() {
      return this.getValidationImpl().isVerified();
   }

   @Override
   default ReadOnlyBooleanProperty validatedProperty() {
      return this.getValidationImpl().validatedProperty();
   }

   @Override
   default boolean isValidated() {
      return this.getValidationImpl().isValidated();
   }

   ControlValidation getValidationImpl();
}
