package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import java.util.Objects;

public class ProductCode {
   private String productCode;
   private String requiredHardwareSoftwareVersion;

   public String getProductCode() {
      return this.productCode;
   }

   public String getRequiredHardwareSoftwareVersion() {
      return this.requiredHardwareSoftwareVersion;
   }

   public void setProductCode(String productCode) {
      this.productCode = productCode;
   }

   public void setRequiredHardwareSoftwareVersion(String requiredHardwareSoftwareVersion) {
      this.requiredHardwareSoftwareVersion = requiredHardwareSoftwareVersion;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof ProductCode that)
            ? false
            : Objects.equals(this.getProductCode(), that.getProductCode())
               && Objects.equals(this.getRequiredHardwareSoftwareVersion(), that.getRequiredHardwareSoftwareVersion());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getProductCode(), this.getRequiredHardwareSoftwareVersion());
   }

   @Override
   public String toString() {
      return "ProductCode(productCode=" + this.productCode + ", requiredHardwareSoftwareVersion=" + this.requiredHardwareSoftwareVersion + ")";
   }
}
