package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "UpdateConstraintType")
public class UpdateConstraintType {
   @XmlAttribute(name = "du-application-parameter-id", required = true)
   protected String duApplicationParameterId;
   @XmlAttribute(name = "sw-min-required-version", required = true)
   protected String swMinRequiredVersion;

   public String getDuApplicationParameterId() {
      return this.duApplicationParameterId;
   }

   public void setDuApplicationParameterId(String value) {
      this.duApplicationParameterId = value;
   }

   public String getSwMinRequiredVersion() {
      return this.swMinRequiredVersion;
   }

   public void setSwMinRequiredVersion(String value) {
      this.swMinRequiredVersion = value;
   }
}
