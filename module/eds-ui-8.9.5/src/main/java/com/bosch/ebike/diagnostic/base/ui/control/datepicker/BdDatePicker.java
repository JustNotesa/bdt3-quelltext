package com.bosch.ebike.diagnostic.base.ui.control.datepicker;

import java.time.LocalDate;

public interface BdDatePicker {
   void setInvalidateOn(LocalDate invalidateOn);

   void setEnabledFrom(LocalDate enabledFrom);

   void setEnabledUntil(LocalDate enabledUntil);
}
