package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EBikeDataType", propOrder = "ebikeDatum")
public class EBikeDataType {
   @XmlElement(name = "ebike-datum", required = true)
   protected List<EBikeDatumType> ebikeDatum;
   @XmlAttribute(name = "id", required = true)
   protected String id;

   public List<EBikeDatumType> getEbikeDatum() {
      if (this.ebikeDatum == null) {
         this.ebikeDatum = new ArrayList<>();
      }

      return this.ebikeDatum;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String value) {
      this.id = value;
   }
}
