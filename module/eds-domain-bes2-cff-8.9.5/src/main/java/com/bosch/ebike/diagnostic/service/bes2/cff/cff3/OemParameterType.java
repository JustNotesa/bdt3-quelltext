package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OemParameterType")
public class OemParameterType {
   @XmlAttribute(name = "sequence-no", required = true)
   protected int sequenceNo;
   @XmlAttribute(name = "request", required = true)
   protected String request;
   @XmlAttribute(name = "positive-response-id", required = true)
   protected String positiveResponseId;
   @XmlAttribute(name = "negative-response-id", required = true)
   protected String negativeResponseId;
   @XmlAttribute(name = "ignore-failure", required = true)
   protected boolean ignoreFailure;
   @XmlAttribute(name = "info")
   protected String info;

   public int getSequenceNo() {
      return this.sequenceNo;
   }

   public void setSequenceNo(int value) {
      this.sequenceNo = value;
   }

   public String getRequest() {
      return this.request;
   }

   public void setRequest(String value) {
      this.request = value;
   }

   public String getPositiveResponseId() {
      return this.positiveResponseId;
   }

   public void setPositiveResponseId(String value) {
      this.positiveResponseId = value;
   }

   public String getNegativeResponseId() {
      return this.negativeResponseId;
   }

   public void setNegativeResponseId(String value) {
      this.negativeResponseId = value;
   }

   public boolean isIgnoreFailure() {
      return this.ignoreFailure;
   }

   public void setIgnoreFailure(boolean value) {
      this.ignoreFailure = value;
   }

   public String getInfo() {
      return this.info;
   }

   public void setInfo(String value) {
      this.info = value;
   }
}
