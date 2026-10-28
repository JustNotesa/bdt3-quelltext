package com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata;

import java.util.ArrayList;
import java.util.List;

public class ErrorCodeReportData {
   private String header;
   private String errorCodeHeader;
   private String errorCodeTitleHeader;
   private String errorCodeDescriptionHeader;
   private List<ErrorCodeData> errorCodeDataList = new ArrayList<>();

   public List<ErrorCodeData> getErrorCodeDataList() {
      return this.errorCodeDataList;
   }

   public void setErrorCodeDataList(List<ErrorCodeData> errorCodeDataList) {
      this.errorCodeDataList = errorCodeDataList;
   }

   public String getHeader() {
      return this.header;
   }

   public void setHeader(String header) {
      this.header = header;
   }

   public String getErrorCodeHeader() {
      return this.errorCodeHeader;
   }

   public void setErrorCodeHeader(String errorCodeHeader) {
      this.errorCodeHeader = errorCodeHeader;
   }

   public String getErrorCodeTitleHeader() {
      return this.errorCodeTitleHeader;
   }

   public void setErrorCodeTitleHeader(String errorCodeTitleHeader) {
      this.errorCodeTitleHeader = errorCodeTitleHeader;
   }

   public String getErrorCodeDescriptionHeader() {
      return this.errorCodeDescriptionHeader;
   }

   public void setErrorCodeDescriptionHeader(String errorCodeDescriptionHeader) {
      this.errorCodeDescriptionHeader = errorCodeDescriptionHeader;
   }
}
