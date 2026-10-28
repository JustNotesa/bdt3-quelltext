package com.bosch.ebike.diagnostic.service.bes2.cff.basvariant;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BasParameterReplyType", propOrder = "parameterDescription")
public class BasParameterReplyType extends ParameterReplyType {
   @XmlElement(name = "parameter-description", required = true)
   protected List<ParameterDescriptionType> parameterDescription;
   @XmlAttribute(name = "name", required = true)
   protected String name;
   @XmlAttribute(name = "minWheelSize", required = true)
   protected int minWheelSize;
   @XmlAttribute(name = "maxWheelSize", required = true)
   protected int maxWheelSize;

   public List<ParameterDescriptionType> getParameterDescription() {
      if (this.parameterDescription == null) {
         this.parameterDescription = new ArrayList<>();
      }

      return this.parameterDescription;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String value) {
      this.name = value;
   }

   public int getMinWheelSize() {
      return this.minWheelSize;
   }

   public void setMinWheelSize(int value) {
      this.minWheelSize = value;
   }

   public int getMaxWheelSize() {
      return this.maxWheelSize;
   }

   public void setMaxWheelSize(int value) {
      this.maxWheelSize = value;
   }
}
