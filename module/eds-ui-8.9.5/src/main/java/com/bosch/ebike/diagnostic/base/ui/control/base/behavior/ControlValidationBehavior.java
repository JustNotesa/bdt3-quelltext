package com.bosch.ebike.diagnostic.base.ui.control.base.behavior;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlValidation;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.css.PseudoClass;
import javafx.scene.Node;

public class ControlValidationBehavior implements ControlValidation {
   protected static final PseudoClass PSEUDO_CLASS_ERROR = PseudoClass.getPseudoClass("error");
   protected static final PseudoClass PSEUDO_CLASS_WARNING = PseudoClass.getPseudoClass("warning");
   protected static final PseudoClass PSEUDO_CLASS_ISSUE = PseudoClass.getPseudoClass("issue");
   protected static final PseudoClass PSEUDO_CLASS_VERIFIED = PseudoClass.getPseudoClass("verified");
   protected static final PseudoClass PSEUDO_CLASS_VALIDATED = PseudoClass.getPseudoClass("validated");
   protected final Node control;
   protected ObjectProperty<Node> _verifiedContentProperty = null;
   protected StringProperty _verifiedTextProperty = null;
   protected BooleanProperty _verifiedProperty = null;
   protected ObjectProperty<Node> _warningContentProperty = null;
   protected StringProperty _warningTextProperty = null;
   protected BooleanProperty _warningProperty = null;
   protected ObjectProperty<Node> _errorContentProperty = null;
   protected StringProperty _errorTextProperty = null;
   protected BooleanProperty _errorProperty = null;
   protected BooleanProperty _validatedProperty = null;
   protected BooleanProperty _issueProperty = null;

   public Node getControl() {
      return this.control;
   }

   public ControlValidationBehavior(Node control) {
      this.control = control;
   }

   @Override
   public ObjectProperty<Node> verifiedContentProperty() {
      if (null == this._verifiedContentProperty) {
         this._verifiedContentProperty = new SimpleObjectProperty<>(null);
         ListenerHandle.createReadableFor(this._verifiedContentProperty, this::updateValidation).subscribe();
      }

      return this._verifiedContentProperty;
   }

   @Override
   public void setVerifiedContent(Node content) {
      this.verifiedContentProperty().set(content);
   }

   @Override
   public Node getVerifiedContent() {
      return null != this._verifiedContentProperty ? this.verifiedContentProperty().get() : null;
   }

   @Override
   public StringProperty verifiedTextProperty() {
      if (null == this._verifiedTextProperty) {
         this._verifiedTextProperty = new SimpleStringProperty(null);
         ListenerHandle.createReadableFor(this._verifiedTextProperty, this::updateValidation).subscribe();
      }

      return this._verifiedTextProperty;
   }

   @Override
   public void setVerifiedText(String text) {
      this.verifiedTextProperty().set(text);
   }

   @Override
   public String getVerifiedText() {
      return null != this._verifiedTextProperty ? this.verifiedTextProperty().get() : null;
   }

   @Override
   public ReadOnlyBooleanProperty verifiedProperty() {
      if (null == this._verifiedProperty) {
         this._verifiedProperty = new SimpleBooleanProperty(this.isVerified());
      }

      return this._verifiedProperty;
   }

   @Override
   public boolean isVerified() {
      return (null != this.getVerifiedContent() || null != this.getVerifiedText()) && !this.hasError() && !this.hasWarning();
   }

   @Override
   public ObjectProperty<Node> warningContentProperty() {
      if (null == this._warningContentProperty) {
         this._warningContentProperty = new SimpleObjectProperty<>(null);
         ListenerHandle.createReadableFor(this._warningContentProperty, this::updateValidation).subscribe();
      }

      return this._warningContentProperty;
   }

   @Override
   public void setWarningContent(Node content) {
      this.warningContentProperty().set(content);
   }

   @Override
   public Node getWarningContent() {
      return null != this._warningContentProperty ? this.warningContentProperty().get() : null;
   }

   @Override
   public StringProperty warningTextProperty() {
      if (null == this._warningTextProperty) {
         this._warningTextProperty = new SimpleStringProperty(null);
         ListenerHandle.createReadableFor(this._warningTextProperty, this::updateValidation).subscribe();
      }

      return this._warningTextProperty;
   }

   @Override
   public void setWarningText(String text) {
      this.warningTextProperty().set(text);
   }

   @Override
   public String getWarningText() {
      return null != this._warningTextProperty ? this.warningTextProperty().get() : null;
   }

   @Override
   public ReadOnlyBooleanProperty warningProperty() {
      if (null == this._warningProperty) {
         this._warningProperty = new SimpleBooleanProperty(this.hasWarning());
      }

      return this._warningProperty;
   }

   @Override
   public boolean hasWarning() {
      return null != this.getWarningContent() || null != this.getWarningText();
   }

   @Override
   public ObjectProperty<Node> errorContentProperty() {
      if (null == this._errorContentProperty) {
         this._errorContentProperty = new SimpleObjectProperty<>(null);
         ListenerHandle.createReadableFor(this._errorContentProperty, this::updateValidation).subscribe();
      }

      return this._errorContentProperty;
   }

   @Override
   public void setErrorContent(Node content) {
      this.errorContentProperty().set(content);
   }

   @Override
   public Node getErrorContent() {
      return null != this._errorContentProperty ? this.errorContentProperty().get() : null;
   }

   @Override
   public StringProperty errorTextProperty() {
      if (null == this._errorTextProperty) {
         this._errorTextProperty = new SimpleStringProperty(null);
         ListenerHandle.createReadableFor(this._errorTextProperty, this::updateValidation).subscribe();
      }

      return this._errorTextProperty;
   }

   @Override
   public void setErrorText(String text) {
      this.errorTextProperty().set(text);
   }

   @Override
   public String getErrorText() {
      return null != this._errorTextProperty ? this.errorTextProperty().get() : null;
   }

   @Override
   public ReadOnlyBooleanProperty errorProperty() {
      if (null == this._errorProperty) {
         this._errorProperty = new SimpleBooleanProperty(this.hasError());
      }

      return this._errorProperty;
   }

   @Override
   public boolean hasError() {
      return null != this.getErrorContent() || null != this.getErrorText();
   }

   @Override
   public ReadOnlyBooleanProperty validatedProperty() {
      if (null == this._validatedProperty) {
         this._validatedProperty = new SimpleBooleanProperty(this.isValidated());
      }

      return this._validatedProperty;
   }

   @Override
   public boolean isValidated() {
      return this.isVerified() || this.hasWarning() || this.hasError();
   }

   @Override
   public ReadOnlyBooleanProperty issueProperty() {
      if (null == this._issueProperty) {
         this._issueProperty = new SimpleBooleanProperty(this.hasIssue());
      }

      return this._issueProperty;
   }

   @Override
   public boolean hasIssue() {
      return this.hasWarning() || this.hasError();
   }

   protected void updateValidation() {
      if (null != this._errorProperty) {
         this._errorProperty.set(this.hasError());
      }

      if (null != this._warningProperty) {
         this._warningProperty.set(this.hasWarning());
      }

      if (null != this._issueProperty) {
         this._issueProperty.set(this.hasIssue());
      }

      if (null != this._verifiedProperty) {
         this._verifiedProperty.set(this.isVerified());
      }

      if (null != this._validatedProperty) {
         this._validatedProperty.set(this.isValidated());
      }

      this.control.pseudoClassStateChanged(PSEUDO_CLASS_ERROR, this.hasError());
      this.control.pseudoClassStateChanged(PSEUDO_CLASS_WARNING, this.hasWarning());
      this.control.pseudoClassStateChanged(PSEUDO_CLASS_ISSUE, this.hasIssue());
      this.control.pseudoClassStateChanged(PSEUDO_CLASS_VERIFIED, this.isVerified());
      this.control.pseudoClassStateChanged(PSEUDO_CLASS_VALIDATED, this.isValidated());
   }
}
