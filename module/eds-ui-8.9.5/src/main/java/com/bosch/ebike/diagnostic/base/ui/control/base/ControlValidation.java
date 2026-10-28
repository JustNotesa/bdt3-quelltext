package com.bosch.ebike.diagnostic.base.ui.control.base;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.Node;

public interface ControlValidation {
   ObjectProperty<Node> errorContentProperty();

   void setErrorContent(Node var1);

   Node getErrorContent();

   StringProperty errorTextProperty();

   void setErrorText(String var1);

   String getErrorText();

   ReadOnlyBooleanProperty errorProperty();

   boolean hasError();

   ObjectProperty<Node> warningContentProperty();

   void setWarningContent(Node var1);

   Node getWarningContent();

   StringProperty warningTextProperty();

   void setWarningText(String var1);

   String getWarningText();

   ReadOnlyBooleanProperty warningProperty();

   boolean hasWarning();

   ReadOnlyBooleanProperty issueProperty();

   boolean hasIssue();

   ObjectProperty<Node> verifiedContentProperty();

   void setVerifiedContent(Node var1);

   Node getVerifiedContent();

   StringProperty verifiedTextProperty();

   void setVerifiedText(String var1);

   String getVerifiedText();

   ReadOnlyBooleanProperty verifiedProperty();

   boolean isVerified();

   ReadOnlyBooleanProperty validatedProperty();

   boolean isValidated();
}
