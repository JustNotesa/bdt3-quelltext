package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.batterycharge;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentColumnBase;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.List;

@JsonPropertyOrder({"type", "charges"})
public class BatteryChargeTable extends ReportContent implements TableComponentColumnBase {
   public static final String ITEM_TYPE = "battery-charge-table";
   @JsonProperty(value = "charges", required = true)
   private List<BatteryCharge> charges;

   public BatteryChargeTable(@JsonProperty(value = "charges", required = true) List<BatteryCharge> charges) {
      super("battery-charge-table");
      this.charges = charges;
   }
}
