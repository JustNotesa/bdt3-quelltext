package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.confirmation;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "AbsConfirmation")
public interface AbsConfirmationTexts extends TextProperties {
   StringBinding headerText();

   StringBinding headerSubText();

   StringBinding values();

   StringBinding checkboxText();

   StringBinding cancelText();

   StringBinding continueText();

   StringBinding frontWheelCircumference();

   StringBinding rearWheelCircumference();

   StringBinding bikeCategory();

   StringBinding brakeDiscSizeFront();

   StringBinding brakeFoundationFront();

   StringBinding calibrationType();

   StringBinding brakeHoseLengthFromCaliper();

   StringBinding brakeHoseLengthFromMasterCylinder();
}
