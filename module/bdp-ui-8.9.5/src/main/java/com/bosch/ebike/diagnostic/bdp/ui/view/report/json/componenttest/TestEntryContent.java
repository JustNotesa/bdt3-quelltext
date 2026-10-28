package com.bosch.ebike.diagnostic.bdp.ui.view.report.json.componenttest;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.componenttest.TestDescription;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.componenttest.TestNote;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

public class TestEntryContent {
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("testDescription")
   private TestDescription testDescription;
   @JsonProperty(value = "testtable", required = true)
   private TestTable testtable;
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("note")
   private TestNote note;

   public TestDescription getTestDescription() {
      return this.testDescription;
   }

   public void setTestDescription(TestDescription description) {
      this.testDescription = description;
   }

   public TestTable getTesttable() {
      return this.testtable;
   }

   public void setTesttable(TestTable testtable) {
      this.testtable = testtable;
   }

   public TestNote getNote() {
      return this.note;
   }

   public void setNote(TestNote note) {
      this.note = note;
   }
}
