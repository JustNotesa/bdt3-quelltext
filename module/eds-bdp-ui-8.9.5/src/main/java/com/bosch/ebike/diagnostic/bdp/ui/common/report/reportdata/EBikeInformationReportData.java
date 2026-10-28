package com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata;

import java.util.LinkedHashMap;
import java.util.Map;

public class EBikeInformationReportData {
   private String header;
   private Map<String, String> eBikeInformationsMap = new LinkedHashMap<>();

   public String getHeader() {
      return this.header;
   }

   public void setEBikeInformationHeader(String header) {
      this.header = header;
   }

   public Map<String, String> getEBikeInformationsMap() {
      return this.eBikeInformationsMap;
   }

   public void setEBikeInformationsMap(Map<String, String> eBikeInformationsMap) {
      this.eBikeInformationsMap = eBikeInformationsMap;
   }
}
