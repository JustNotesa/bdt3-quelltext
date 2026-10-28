package com.bosch.ebike.diagnostic.service.bes2.cff.basvariant;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ParameterDescriptionType", propOrder = "name")
public class ParameterDescriptionType {
   protected List<NameType> name;

   public List<NameType> getName() {
      if (this.name == null) {
         this.name = new ArrayList<>();
      }

      return this.name;
   }
}
