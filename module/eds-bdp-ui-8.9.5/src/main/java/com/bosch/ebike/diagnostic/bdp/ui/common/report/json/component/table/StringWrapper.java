package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table;

import com.fasterxml.jackson.annotation.JsonValue;

public class StringWrapper implements TableComponentColumnBase {
   private String stringValue;

   public StringWrapper(String value) {
      this.stringValue = value;
   }

   @JsonValue
   public String getStringValue() {
      return this.stringValue;
   }
}
