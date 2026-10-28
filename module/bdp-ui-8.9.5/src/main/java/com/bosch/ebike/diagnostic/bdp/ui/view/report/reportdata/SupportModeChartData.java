package com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata;

public class SupportModeChartData {
   private String legend;
   private int value1;
   private String unit1;
   private int value2;
   private String unit2;

   public SupportModeChartData(String legend, int value1, String unit1, int value2, String unit2) {
      this.legend = legend;
      this.value1 = value1;
      this.unit1 = unit1;
      this.value2 = value2;
      this.unit2 = unit2;
   }

   public String getLegend() {
      return this.legend;
   }

   public void setLegend(String legend) {
      this.legend = legend;
   }

   public int getValue1() {
      return this.value1;
   }

   public void setValue1(int value1) {
      this.value1 = value1;
   }

   public String getUnit1() {
      return this.unit1;
   }

   public void setUnit1(String unit1) {
      this.unit1 = unit1;
   }

   public int getValue2() {
      return this.value2;
   }

   public void setValue2(int value2) {
      this.value2 = value2;
   }

   public String getUnit2() {
      return this.unit2;
   }

   public void setUnit2(String unit2) {
      this.unit2 = unit2;
   }
}
