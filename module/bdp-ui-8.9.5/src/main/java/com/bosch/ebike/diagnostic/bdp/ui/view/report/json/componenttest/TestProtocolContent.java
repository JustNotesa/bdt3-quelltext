package com.bosch.ebike.diagnostic.bdp.ui.view.report.json.componenttest;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.subheadline.SubheadlineComponentBlock;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class TestProtocolContent extends ReportContent {
   public static final String ITEM_TYPE = "testprotocol";
   @JsonProperty(value = "subheadline", required = true)
   private SubheadlineComponentBlock subheadline;
   @JsonProperty(value = "tests", required = true)
   private List<TestEntryContent> tests;

   public TestProtocolContent(SubheadlineComponentBlock subheadline) {
      super("testprotocol");
      this.subheadline = subheadline;
      this.tests = new ArrayList<>();
   }

   public TestProtocolContent addTest(TestEntryContent test) {
      this.tests.add(test);
      return this;
   }
}
