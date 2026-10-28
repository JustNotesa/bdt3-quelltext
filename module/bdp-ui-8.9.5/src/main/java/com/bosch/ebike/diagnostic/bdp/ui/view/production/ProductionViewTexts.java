package com.bosch.ebike.diagnostic.bdp.ui.view.production;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ProductionView")
public interface ProductionViewTexts extends TextProperties {
   StringBinding absHint();

   StringBinding licenseExpirationHint();

   StringBinding configurationLabel();

   StringBinding oemBikeModelIdLabel();

   StringBinding oemBikeModelIdHint();

   StringBinding configurationHint();

   StringBinding bikeIdLabel();

   StringBinding bikeIdHint();

   StringBinding batteryLockKeyNumberLabel();

   StringBinding batteryLockKeyNumberHint();

   StringBinding notesLabel();

   StringBinding notesHint();

   StringBinding bluetoothAddress();

   StringBinding bluetoothAddressNotRecorded();

   StringBinding transferLabel();

   StringBinding transferHint();

   StringBinding errorIncompleteData();

   StringBinding errorInvalidBikeId();

   StringBinding errorInvalidBatteryLockKey();

   StringBinding errorInvalidConfiguration();

   StringBinding errorInvalidNotes();

   StringBinding errorInvalidOemBikeModelId();

   StringBinding errorOemBikeModelIdNotUnique();

   StringBinding errorOemBikeModelIdTooLong();

   StringBinding errorNoBikeConnected();

   StringBinding errorSameInputs();

   StringBinding warningDifferentOemBikeModelId();
}
