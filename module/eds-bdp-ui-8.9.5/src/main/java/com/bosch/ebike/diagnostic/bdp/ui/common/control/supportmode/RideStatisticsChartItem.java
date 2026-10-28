package com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode;

public class RideStatisticsChartItem {
   private final String displayName;
   private final String tooltipName;
   private final int distanceValue;
   private final int energyValue;

   public RideStatisticsChartItem(String displayName, String tooltipName, int distanceValue, int energyValue) {
      this.displayName = displayName;
      this.tooltipName = tooltipName;
      this.distanceValue = distanceValue;
      this.energyValue = energyValue;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public String getTooltipName() {
      return this.tooltipName;
   }

   public int getDistanceValue() {
      return this.distanceValue;
   }

   public int getEnergyValue() {
      return this.energyValue;
   }
}
