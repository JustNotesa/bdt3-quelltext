package com.bosch.ebike.diagnostic.base.ui.control.datepicker;

import java.time.LocalDate;

public interface BdDatePicker {
   void setInvalidateOn(LocalDate var1);

   void setEnabledFrom(LocalDate var1);

   void setEnabledUntil(LocalDate var1);
}
