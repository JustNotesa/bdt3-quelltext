package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class ComponentContent extends ReportContent {
   public static final String ITEM_TYPE = "component";
   @JsonProperty(value = "properties", required = true)
   private List<ComponentBlock> properties = new ArrayList<>();
   @JsonProperty(value = "pageBreakBeforeComponent", defaultValue = "false")
   private boolean pageBreakBeforeComponent;

   public ComponentContent() {
      super("component");
   }

   public ComponentContent addProperty(ComponentBlock componentBlock) {
      this.properties.add(componentBlock);
      return this;
   }

   public void setPageBreakBeforeComponent(boolean pageBreakBeforeComponent) {
      this.pageBreakBeforeComponent = pageBreakBeforeComponent;
   }

   public boolean getPageBreakBeforeComponent() {
      return this.pageBreakBeforeComponent;
   }
}
