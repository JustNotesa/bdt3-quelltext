package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MessageType", propOrder = "text")
public class MessageType {
   @XmlElement(required = true)
   protected List<MessageTextType> text;
   @XmlAttribute(name = "msg-id", required = true)
   protected String msgId;

   public List<MessageTextType> getText() {
      if (this.text == null) {
         this.text = new ArrayList<>();
      }

      return this.text;
   }

   public String getMsgId() {
      return this.msgId;
   }

   public void setMsgId(String value) {
      this.msgId = value;
   }
}
