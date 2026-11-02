package com.bosch.ebike.diagnostic.base.ui.control.datepicker;

import com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal.BdDatePickerInternal;
import com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal.BdDatePickerSkin;

public interface ControlFactory {
   BdDatePickerContentWrapped createBdDatePickerContentWrapped();

   BdDatePickerInternal createBdDatePickerInternal();

   BdDatePickerSkin createBdDatePickerSkin(BdDatePickerInternal datePickerInternal);
}
