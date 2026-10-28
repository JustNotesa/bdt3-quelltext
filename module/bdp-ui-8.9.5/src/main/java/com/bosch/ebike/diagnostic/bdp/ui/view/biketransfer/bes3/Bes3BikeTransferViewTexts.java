package com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.bes3;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "BikeTransferView")
public interface Bes3BikeTransferViewTexts extends TextProperties {
   StringBinding batteryLockKeyNumber();

   StringBinding bikeID();

   StringBinding configuration();

   StringBinding details();

   StringBinding doNotDisconnectBike();

   StringBinding chargeBattery();

   StringBinding retryTransfer();

   StringBinding note();

   StringBinding lowBatteryCharge();

   StringBinding lowBrcCharge();

   StringBinding transferFailed();

   StringBinding transferSuccessful();

   StringBinding transferToBike();

   StringBinding closeButtonText();

   StringBinding partialProgramming();

   StringBinding retryConfiguration();

   StringBinding additionalComponents();

   StringBinding notConfiguredComponents();

   StringBinding notProgrammedComponents();

   StringBinding txtInstall();

   StringBinding txtRemove();

   StringBinding txtSupportModi();

   StringBinding oemBikeModelId();
}
