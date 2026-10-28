package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ExecutableReplyType", propOrder = {"componentCompatibility", "oemParameter", "data", "releaseNotes", "updateConstraint"})
public class ExecutableReplyType {
   @XmlElement(name = "component-compatibility", required = true)
   protected List<ComponentCompatibilityType> componentCompatibility;
   @XmlElement(name = "oem-parameter")
   protected List<OemParameterType> oemParameter;
   protected DataType data;
   @XmlElement(name = "release-notes")
   protected ReleaseNotesType releaseNotes;
   @XmlElement(name = "update-constraint")
   protected List<UpdateConstraintType> updateConstraint;
   @XmlAttribute(name = "sw-type", required = true)
   protected String swType;
   @XmlAttribute(name = "sw-version", required = true)
   protected String swVersion;
   @XmlAttribute(name = "sw-variant", required = true)
   protected String swVariant;

   public List<ComponentCompatibilityType> getComponentCompatibility() {
      if (this.componentCompatibility == null) {
         this.componentCompatibility = new ArrayList<>();
      }

      return this.componentCompatibility;
   }

   public List<OemParameterType> getOemParameter() {
      if (this.oemParameter == null) {
         this.oemParameter = new ArrayList<>();
      }

      return this.oemParameter;
   }

   public DataType getData() {
      return this.data;
   }

   public void setData(DataType value) {
      this.data = value;
   }

   public ReleaseNotesType getReleaseNotes() {
      return this.releaseNotes;
   }

   public void setReleaseNotes(ReleaseNotesType value) {
      this.releaseNotes = value;
   }

   public List<UpdateConstraintType> getUpdateConstraint() {
      if (this.updateConstraint == null) {
         this.updateConstraint = new ArrayList<>();
      }

      return this.updateConstraint;
   }

   public String getSwType() {
      return this.swType;
   }

   public void setSwType(String value) {
      this.swType = value;
   }

   public String getSwVersion() {
      return this.swVersion;
   }

   public void setSwVersion(String value) {
      this.swVersion = value;
   }

   public String getSwVariant() {
      return this.swVariant;
   }

   public void setSwVariant(String value) {
      this.swVariant = value;
   }
}
