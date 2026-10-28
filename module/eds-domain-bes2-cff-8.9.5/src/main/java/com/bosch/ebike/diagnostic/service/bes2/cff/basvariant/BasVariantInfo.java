package com.bosch.ebike.diagnostic.service.bes2.cff.basvariant;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = "basParameterReply")
@XmlRootElement(name = "bas-variant-info")
public class BasVariantInfo {
   @XmlElement(name = "bas-parameter-reply", required = true)
   protected List<BasParameterReplyType> basParameterReply;

   public List<BasParameterReplyType> getBasParameterReply() {
      if (this.basParameterReply == null) {
         this.basParameterReply = new ArrayList<>();
      }

      return this.basParameterReply;
   }
}
