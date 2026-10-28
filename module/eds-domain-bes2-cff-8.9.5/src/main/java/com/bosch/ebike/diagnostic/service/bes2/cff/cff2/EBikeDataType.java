package com.bosch.ebike.diagnostic.service.bes2.cff.cff2;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EBikeDataType", propOrder = {"ebikeDatum", "ebikeDataGroup"})
public class EBikeDataType {
   @XmlElement(name = "ebike-datum")
   protected List<EBikeDatumType> ebikeDatum;
   @XmlElement(name = "ebike-data-group")
   protected List<EBikeDataGroupType> ebikeDataGroup;
   @XmlAttribute(name = "id", required = true)
   protected String id;
   @XmlAttribute(name = "version", required = true)
   protected int version;

   public List<EBikeDatumType> getEbikeDatum() {
      if (this.ebikeDatum == null) {
         this.ebikeDatum = new ArrayList<>();
      }

      return this.ebikeDatum;
   }

   public List<EBikeDataGroupType> getEbikeDataGroup() {
      if (this.ebikeDataGroup == null) {
         this.ebikeDataGroup = new ArrayList<>();
      }

      return this.ebikeDataGroup;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String value) {
      this.id = value;
   }

   public int getVersion() {
      return this.version;
   }

   public void setVersion(int value) {
      this.version = value;
   }
}
