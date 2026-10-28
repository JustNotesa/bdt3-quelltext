package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"message", "reply", "ebikeData"})
@XmlRootElement(name = "ebike")
public class Ebike {
   protected List<MessageType> message;
   @XmlElement(required = true)
   protected ReplyType reply;
   @XmlElement(name = "ebike-data")
   protected List<EBikeDataType> ebikeData;
   @XmlAttribute(name = "cff-version", required = true)
   protected int cffVersion;
   @XmlAttribute(name = "signature-id", required = true)
   protected String signatureId;
   @XmlAttribute(name = "signature-type", required = true)
   protected String signatureType;
   @XmlAttribute(name = "signature-salt")
   protected byte[] signatureSalt;
   @XmlAttribute(name = "signature-value", required = true)
   protected byte[] signatureValue;

   public List<MessageType> getMessage() {
      if (this.message == null) {
         this.message = new ArrayList<>();
      }

      return this.message;
   }

   public ReplyType getReply() {
      return this.reply;
   }

   public void setReply(ReplyType value) {
      this.reply = value;
   }

   public List<EBikeDataType> getEbikeData() {
      if (this.ebikeData == null) {
         this.ebikeData = new ArrayList<>();
      }

      return this.ebikeData;
   }

   public int getCffVersion() {
      return this.cffVersion;
   }

   public void setCffVersion(int value) {
      this.cffVersion = value;
   }

   public String getSignatureId() {
      return this.signatureId;
   }

   public void setSignatureId(String value) {
      this.signatureId = value;
   }

   public String getSignatureType() {
      return this.signatureType;
   }

   public void setSignatureType(String value) {
      this.signatureType = value;
   }

   public byte[] getSignatureSalt() {
      return this.signatureSalt;
   }

   public void setSignatureSalt(byte[] value) {
      this.signatureSalt = value;
   }

   public byte[] getSignatureValue() {
      return this.signatureValue;
   }

   public void setSignatureValue(byte[] value) {
      this.signatureValue = value;
   }
}
