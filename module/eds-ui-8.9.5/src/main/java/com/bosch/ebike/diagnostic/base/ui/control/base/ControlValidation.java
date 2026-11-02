package com.bosch.ebike.diagnostic.base.ui.control.base;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.Node;

public interface ControlValidation {
   ObjectProperty<Node> errorContentProperty();

   void setErrorContent(Node errorContent);

   Node getErrorContent();

   StringProperty errorTextProperty();

   void setErrorText(String errorText);

   String getErrorText();

   ReadOnlyBooleanProperty errorProperty();

   boolean hasError();

   ObjectProperty<Node> warningContentProperty();

   void setWarningContent(Node warningContent);

   Node getWarningContent();

   StringProperty warningTextProperty();

   void setWarningText(String warningText);

   String getWarningText();

   ReadOnlyBooleanProperty warningProperty();

   boolean hasWarning();

   ReadOnlyBooleanProperty issueProperty();

   boolean hasIssue();

   ObjectProperty<Node> verifiedContentProperty();

   void setVerifiedContent(Node verifiedContent);

   Node getVerifiedContent();

   StringProperty verifiedTextProperty();

   void setVerifiedText(String verifiedText);

   String getVerifiedText();

   ReadOnlyBooleanProperty verifiedProperty();

   boolean isVerified();

   ReadOnlyBooleanProperty validatedProperty();

   boolean isValidated();
}
