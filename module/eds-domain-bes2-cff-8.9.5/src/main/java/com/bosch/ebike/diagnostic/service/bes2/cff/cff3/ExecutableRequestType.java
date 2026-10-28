package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ExecutableRequestType")
public class ExecutableRequestType {
   @XmlAttribute(name = "sw-type", required = true)
   protected String swType;
   @XmlAttribute(name = "sw-version", required = true)
   protected String swVersion;
   @XmlAttribute(name = "sw-variant", required = true)
   protected String swVariant;
   @XmlAttribute(name = "hw-type", required = true)
   protected String hwType;
   @XmlAttribute(name = "hw-version", required = true)
   protected String hwVersion;
   @XmlAttribute(name = "hw-variant", required = true)
   protected String hwVariant;

   public String getSwType() {
      return this.swType;
   }

   public void setSwType(String value) {
      this.swType = value;
   }

   public String getSwVersion() {
      return this.swVersion;
   }

   public void setSwVersion(String value) {
      this.swVersion = value;
   }

   public String getSwVariant() {
      return this.swVariant;
   }

   public void setSwVariant(String value) {
      this.swVariant = value;
   }

   public String getHwType() {
      return this.hwType;
   }

   public void setHwType(String value) {
      this.hwType = value;
   }

   public String getHwVersion() {
      return this.hwVersion;
   }

   public void setHwVersion(String value) {
      this.hwVersion = value;
   }

   public String getHwVariant() {
      return this.hwVariant;
   }

   public void setHwVariant(String value) {
      this.hwVariant = value;
   }
}
