package com.bosch.ebike.diagnostic.service.bes2.cff.basvariant;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ParameterReplyType", propOrder = "data")
@XmlSeeAlso(BasParameterReplyType.class)
public class ParameterReplyType extends ParameterRequestType {
   protected DataType data;
   @XmlAttribute(name = "par-min-required-version")
   protected String parMinRequiredVersion;

   public DataType getData() {
      return this.data;
   }

   public void setData(DataType value) {
      this.data = value;
   }

   public String getParMinRequiredVersion() {
      return this.parMinRequiredVersion;
   }

   public void setParMinRequiredVersion(String value) {
      this.parMinRequiredVersion = value;
   }
}
