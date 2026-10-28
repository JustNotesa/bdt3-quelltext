package com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata;

public class HtmlChartData {
   private final String htmlImageString;
   private final int width;
   private final int height;

   public HtmlChartData(String htmlImageString, int width, int height) {
      this.htmlImageString = htmlImageString;
      this.width = width;
      this.height = height;
   }

   public String getHtmlImageString() {
      return this.htmlImageString;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }
}
