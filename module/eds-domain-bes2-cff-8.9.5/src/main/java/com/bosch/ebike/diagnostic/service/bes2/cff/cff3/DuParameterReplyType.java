package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DuParameterReplyType")
public class DuParameterReplyType extends ParameterReplyType {
   @XmlAttribute(name = "par-product-line", required = true)
   protected String parProductLine;
   @XmlAttribute(name = "par-bike-type", required = true)
   protected String parBikeType;
   @XmlAttribute(name = "ebike-model", required = true)
   protected String ebikeModel;
   @XmlAttribute(name = "ebike-model-year", required = true)
   protected String ebikeModelYear;
   @XmlAttribute(name = "ebike-manufacturer", required = true)
   protected String ebikeManufacturer;

   public String getParProductLine() {
      return this.parProductLine;
   }

   public void setParProductLine(String value) {
      this.parProductLine = value;
   }

   public String getParBikeType() {
      return this.parBikeType;
   }

   public void setParBikeType(String value) {
      this.parBikeType = value;
   }

   public String getEbikeModel() {
      return this.ebikeModel;
   }

   public void setEbikeModel(String value) {
      this.ebikeModel = value;
   }

   public String getEbikeModelYear() {
      return this.ebikeModelYear;
   }

   public void setEbikeModelYear(String value) {
      this.ebikeModelYear = value;
   }

   public String getEbikeManufacturer() {
      return this.ebikeManufacturer;
   }

   public void setEbikeManufacturer(String value) {
      this.ebikeManufacturer = value;
   }
}
