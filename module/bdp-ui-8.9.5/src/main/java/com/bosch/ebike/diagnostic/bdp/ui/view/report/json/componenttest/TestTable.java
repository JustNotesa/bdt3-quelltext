package com.bosch.ebike.diagnostic.bdp.ui.view.report.json.componenttest;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class TestTable {
   @JsonProperty(value = "type", required = true)
   private String type = "testtable";
   @JsonProperty(value = "header", required = true)
   private List<String> header = new ArrayList<>();
   @JsonProperty(value = "rows", required = true)
   private List<TestRow> rows = new ArrayList<>();

   public void addTestRow(TestRow row) {
      this.rows.add(row);
   }

   public List<TestRow> getRows() {
      return this.rows;
   }

   public List<String> getHeader() {
      return this.header;
   }

   public void setHeader(List<String> header) {
      this.header = header;
   }
}
