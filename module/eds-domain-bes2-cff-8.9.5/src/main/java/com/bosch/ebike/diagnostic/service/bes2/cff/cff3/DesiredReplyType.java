package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "DesiredReplyType")
@XmlEnum
public enum DesiredReplyType {
   @XmlEnumValue("preliminary")
   PRELIMINARY("preliminary"),
   @XmlEnumValue("full")
   FULL("full"),
   @XmlEnumValue("server-select")
   SERVER_SELECT("server-select");

   private final String value;

   DesiredReplyType(String v) {
      this.value = v;
   }

   public String value() {
      return this.value;
   }

   public static DesiredReplyType fromValue(String v) {
      for (DesiredReplyType c : values()) {
         if (c.value.equals(v)) {
            return c;
         }
      }

      throw new IllegalArgumentException(v);
   }
}
