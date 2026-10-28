package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ComponentCompatibilityType")
public class ComponentCompatibilityType {
   @XmlAttribute(name = "hw-type", required = true)
   protected String hwType;
   @XmlAttribute(name = "hw-variant", required = true)
   protected String hwVariant;

   public String getHwType() {
      return this.hwType;
   }

   public void setHwType(String value) {
      this.hwType = value;
   }

   public String getHwVariant() {
      return this.hwVariant;
   }

   public void setHwVariant(String value) {
      this.hwVariant = value;
   }
}
