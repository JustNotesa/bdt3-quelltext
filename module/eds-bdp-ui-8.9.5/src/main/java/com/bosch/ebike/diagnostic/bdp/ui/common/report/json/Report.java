package com.bosch.ebike.diagnostic.bdp.ui.common.report.json;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.Footer;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.Header;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class Report {
   @JsonProperty(value = "header", required = true)
   private Header header;
   @JsonProperty("footer")
   private Footer footer;
   @JsonProperty(value = "content", required = true)
   private List<ReportContent> content;
   @JsonProperty(value = "fontfamily", required = true)
   private String fontfamily;

   public Report(Header header) {
      this(header, null);
   }

   public Report(@JsonProperty(value = "header", required = true) Header header, @JsonProperty("footer") Footer footer) {
      this.header = header;
      this.content = new ArrayList<>();
      this.footer = footer;
   }

   public Report addContent(ReportContent contentItem) {
      this.content.add(contentItem);
      return this;
   }

   public Header getHeader() {
      return this.header;
   }

   public List<ReportContent> getContent() {
      return this.content;
   }

   public Footer getFooter() {
      return this.footer;
   }

   public String getFontfamily() {
      return this.fontfamily;
   }

   public void setFontFamily(String fontfamily) {
      this.fontfamily = fontfamily;
   }
}
