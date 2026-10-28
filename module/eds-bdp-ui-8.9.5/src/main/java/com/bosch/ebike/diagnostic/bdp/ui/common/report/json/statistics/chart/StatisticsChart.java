package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.chart;

import com.fasterxml.jackson.annotation.JsonProperty;

public class StatisticsChart {
   @JsonProperty(value = "type", required = true)
   private String type = "chart";
   @JsonProperty(value = "image_height", required = true)
   private int imageHeight;
   @JsonProperty(value = "image_width", required = true)
   private int imageWidth;
   @JsonProperty(value = "image", required = true)
   private String imageBase64;

   public int getImageHeight() {
      return this.imageHeight;
   }

   public void setImageHeight(int imageHeight) {
      this.imageHeight = imageHeight;
   }

   public int getImageWidth() {
      return this.imageWidth;
   }

   public void setImageWidth(int imageWidth) {
      this.imageWidth = imageWidth;
   }

   public String getImageBase64() {
      return this.imageBase64;
   }

   public void setImageBase64(String imageBase64) {
      this.imageBase64 = imageBase64;
   }
}
