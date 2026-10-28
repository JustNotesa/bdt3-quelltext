package com.bosch.ebike.diagnostic.service.bes2.cff.basvariant;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.XmlValue;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DataType", propOrder = "value")
public class DataType {
   @XmlValue
   protected String value;
   @XmlAttribute(name = "signature-id")
   protected String signatureId;
   @XmlAttribute(name = "signature-type")
   protected String signatureType;
   @XmlAttribute(name = "signature-salt")
   protected String signatureSalt;
   @XmlAttribute(name = "signature-value")
   protected String signatureValue;
   @XmlAttribute(name = "crc32")
   protected String crc32;
   @XmlAttribute(name = "content-format", required = true)
   protected String contentFormat;
   @XmlAttribute(name = "key-id")
   protected String keyId;
   @XmlAttribute(name = "key-type")
   protected String keyType;
   @XmlAttribute(name = "key-iv")
   protected byte[] keyIv;
   @XmlAttribute(name = "fbl-signature-value")
   protected String fblSignatureValue;
   @XmlAttribute(name = "fbl-encryption")
   protected Boolean fblEncryption;
   @XmlAttribute(name = "fbl-block-sizes")
   protected String fblBlockSizes;

   public String getValue() {
      return this.value;
   }

   public void setValue(String value) {
      this.value = value;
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

   public String getSignatureSalt() {
      return this.signatureSalt;
   }

   public void setSignatureSalt(String value) {
      this.signatureSalt = value;
   }

   public String getSignatureValue() {
      return this.signatureValue;
   }

   public void setSignatureValue(String value) {
      this.signatureValue = value;
   }

   public String getCrc32() {
      return this.crc32;
   }

   public void setCrc32(String value) {
      this.crc32 = value;
   }

   public String getContentFormat() {
      return this.contentFormat;
   }

   public void setContentFormat(String value) {
      this.contentFormat = value;
   }

   public String getKeyId() {
      return this.keyId;
   }

   public void setKeyId(String value) {
      this.keyId = value;
   }

   public String getKeyType() {
      return this.keyType;
   }

   public void setKeyType(String value) {
      this.keyType = value;
   }

   public byte[] getKeyIv() {
      return this.keyIv;
   }

   public void setKeyIv(byte[] value) {
      this.keyIv = value;
   }

   public String getFblSignatureValue() {
      return this.fblSignatureValue;
   }

   public void setFblSignatureValue(String value) {
      this.fblSignatureValue = value;
   }

   public Boolean isFblEncryption() {
      return this.fblEncryption;
   }

   public void setFblEncryption(Boolean value) {
      this.fblEncryption = value;
   }

   public String getFblBlockSizes() {
      return this.fblBlockSizes;
   }

   public void setFblBlockSizes(String value) {
      this.fblBlockSizes = value;
   }
}
