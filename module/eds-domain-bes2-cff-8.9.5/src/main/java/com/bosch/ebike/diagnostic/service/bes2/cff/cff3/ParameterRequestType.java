package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ParameterRequestType")
@XmlSeeAlso({DuParameterRequestType.class, ParameterReplyType.class})
public class ParameterRequestType {
   @XmlAttribute(name = "par-type", required = true)
   protected String parType;
   @XmlAttribute(name = "par-id", required = true)
   protected String parId;
   @XmlAttribute(name = "par-version", required = true)
   protected String parVersion;
   @XmlAttribute(name = "par-variant", required = true)
   protected String parVariant;

   public String getParType() {
      return this.parType;
   }

   public void setParType(String value) {
      this.parType = value;
   }

   public String getParId() {
      return this.parId;
   }

   public void setParId(String value) {
      this.parId = value;
   }

   public String getParVersion() {
      return this.parVersion;
   }

   public void setParVersion(String value) {
      this.parVersion = value;
   }

   public String getParVariant() {
      return this.parVariant;
   }

   public void setParVariant(String value) {
      this.parVariant = value;
   }
}
