package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

public enum UnitHint {
   TEMPERATURE(null),
   MM_INCH(null),
   PERCENT("\u00a0%"),
   VOLT("\u00a0V"),
   AMPERE("\u00a0A"),
   SECONDS("\u00a0s"),
   MINUTES("\u00a0min"),
   WATT_HOURS("\u00a0Wh"),
   KILO_WATT_HOURS("\u00a0kWh"),
   KILO_AMPERE_HOURS("\u00a0kAh"),
   WATT("\u00a0W"),
   MM("\u00a0mm"),
   KMH_MPH(null),
   NEWTON_METRE("\u00a0Nm"),
   DECIBEL_MILLIWATT("\u00a0dBm"),
   KM_MI(null),
   DEGREE("\u00a0\u00b0");

   private final String unitString;

   UnitHint(String unitString) {
      this.unitString = unitString;
   }

   public String getUnitString() {
      return this.unitString;
   }
}
