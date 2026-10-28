package com.bosch.ebike.diagnostic.service.bes2.cff.cff2;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ParameterReplyType", propOrder = {"data", "description"})
@XmlSeeAlso(DuParameterReplyType.class)
public class ParameterReplyType extends ParameterRequestType {
   protected DataType data;
   protected List<MessageTextWithTitleType> description;
   @XmlAttribute(name = "par-min-required-version")
   protected String parMinRequiredVersion;

   public DataType getData() {
      return this.data;
   }

   public void setData(DataType value) {
      this.data = value;
   }

   public List<MessageTextWithTitleType> getDescription() {
      if (this.description == null) {
         this.description = new ArrayList<>();
      }

      return this.description;
   }

   public String getParMinRequiredVersion() {
      return this.parMinRequiredVersion;
   }

   public void setParMinRequiredVersion(String value) {
      this.parMinRequiredVersion = value;
   }
}
