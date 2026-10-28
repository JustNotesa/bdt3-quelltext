package com.bosch.ebike.diagnostic.bdp.ui.common.data.serviceinterval;

import java.time.LocalDate;

public class PopupResultSet {
   private LocalDate localDate;
   private Long meterDelta;

   public LocalDate getLocalDate() {
      return this.localDate;
   }

   public void setLocalDate(LocalDate localDate) {
      this.localDate = localDate;
   }

   public Long getMeterDelta() {
      return this.meterDelta;
   }

   public void setMeterDelta(Long meterDelta) {
      this.meterDelta = meterDelta;
   }
}
