package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.batterycharge;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"type", "title", "capacityPercentage", "capacityWh", "isGrey"})
public class BatteryCharge extends ReportContent {
   public static final String ITEM_TYPE = "battery-charge";
   @JsonProperty(value = "title", required = true)
   private String title;
   @JsonProperty(value = "capacityPercentage", required = true)
   private Integer capacityPercentage;
   @JsonProperty(value = "capacityWh", required = true)
   private String capacityWh;
   @JsonProperty(value = "isGrey", required = true)
   private Boolean isGrey;

   public BatteryCharge(
      @JsonProperty(value = "title", required = true) String title,
      @JsonProperty(value = "capacityPercentage", required = true) Integer capacityPercentage,
      @JsonProperty(value = "capacityWh", required = true) String capacityWh,
      @JsonProperty(value = "isGrey", required = true) Boolean isGrey
   ) {
      super("battery-charge");
      this.title = title;
      this.capacityPercentage = capacityPercentage;
      this.capacityWh = capacityWh;
      this.isGrey = isGrey;
   }
}
