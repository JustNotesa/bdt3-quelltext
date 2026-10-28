package com.bosch.ebike.diagnostic.service.bes2.cff.cff2;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.XmlValue;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EBikeDatumType", propOrder = "value")
public class EBikeDatumType {
   @XmlValue
   protected String value;
   @XmlAttribute(name = "encryption-key-id")
   protected String encryptionKeyId;
   @XmlAttribute(name = "key", required = true)
   protected String key;
   @XmlAttribute(name = "version", required = true)
   protected int version;

   public String getValue() {
      return this.value;
   }

   public void setValue(String value) {
      this.value = value;
   }

   public String getEncryptionKeyId() {
      return this.encryptionKeyId;
   }

   public void setEncryptionKeyId(String value) {
      this.encryptionKeyId = value;
   }

   public String getKey() {
      return this.key;
   }

   public void setKey(String value) {
      this.key = value;
   }

   public int getVersion() {
      return this.version;
   }

   public void setVersion(int value) {
      this.version = value;
   }
}
