package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.guide;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "BluetoothGuide")
public interface BluetoothGuidePopupTexts extends TextProperties {
   StringBinding title();

   StringBinding description();

   StringBinding common();

   StringBinding bhu();

   StringBinding brc();

   StringBinding eShift();

   StringBinding commonHeadline1();

   StringBinding commonContent1();

   StringBinding bhuHeadline1();

   StringBinding bhuHeadline2();

   StringBinding bhuHeadline3();

   StringBinding bhuContent1();

   StringBinding bhuContent2();

   StringBinding bhuContent3();

   StringBinding brcHeadline1();

   StringBinding brcHeadline2();

   StringBinding brcHeadline3();

   StringBinding brcContent1();

   StringBinding brcContent2();

   StringBinding brcContent3();

   StringBinding eShiftHeadline1();

   StringBinding eShiftHeadline2();

   StringBinding eShiftHeadline3();

   StringBinding eShiftContent1();

   StringBinding eShiftContent2();

   StringBinding eShiftContent3();

   StringBinding buttonBack();
}
