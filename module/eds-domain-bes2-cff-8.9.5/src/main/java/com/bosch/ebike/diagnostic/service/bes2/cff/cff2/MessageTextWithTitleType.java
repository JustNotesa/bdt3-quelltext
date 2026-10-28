package com.bosch.ebike.diagnostic.service.bes2.cff.cff2;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MessageTextWithTitleType")
public class MessageTextWithTitleType extends MessageTextType {
   @XmlAttribute(name = "icon")
   protected String icon;
   @XmlAttribute(name = "title", required = true)
   protected String title;

   public String getIcon() {
      return this.icon;
   }

   public void setIcon(String value) {
      this.icon = value;
   }

   public String getTitle() {
      return this.title;
   }

   public void setTitle(String value) {
      this.title = value;
   }
}
