package com.bosch.ebike.diagnostic.service.bes2.cff.cff2;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EBikeDataGroupType", propOrder = {"ebikeDataGroup", "ebikeDatum"})
public class EBikeDataGroupType {
   @XmlElement(name = "ebike-data-group")
   protected List<EBikeDataGroupType> ebikeDataGroup;
   @XmlElement(name = "ebike-datum")
   protected List<EBikeDatumType> ebikeDatum;

   public List<EBikeDataGroupType> getEbikeDataGroup() {
      if (this.ebikeDataGroup == null) {
         this.ebikeDataGroup = new ArrayList<>();
      }

      return this.ebikeDataGroup;
   }

   public List<EBikeDatumType> getEbikeDatum() {
      if (this.ebikeDatum == null) {
         this.ebikeDatum = new ArrayList<>();
      }

      return this.ebikeDatum;
   }
}
