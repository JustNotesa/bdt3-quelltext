package com.bosch.ebike.diagnostic.service.bes2.cff.cff2;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ExecutableReplyType", propOrder = {"componentCompatibility", "oemParameter", "data", "executableSpecificData", "releaseNotes"})
public class ExecutableReplyType {
   @XmlElement(name = "component-compatibility", required = true)
   protected List<ComponentCompatibilityType> componentCompatibility;
   @XmlElement(name = "oem-parameter")
   protected List<OemParameterType> oemParameter;
   protected DataType data;
   @XmlElement(name = "executable-specific-data")
   protected List<GenericDatumType> executableSpecificData;
   @XmlElement(name = "release-notes")
   protected ReleaseNotesType releaseNotes;
   @XmlAttribute(name = "sw-min-required-version")
   protected String swMinRequiredVersion;
   @XmlAttribute(name = "sw-type", required = true)
   protected String swType;
   @XmlAttribute(name = "sw-variant", required = true)
   protected String swVariant;
   @XmlAttribute(name = "sw-version", required = true)
   protected String swVersion;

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

   public List<GenericDatumType> getExecutableSpecificData() {
      if (this.executableSpecificData == null) {
         this.executableSpecificData = new ArrayList<>();
      }

      return this.executableSpecificData;
   }

   public ReleaseNotesType getReleaseNotes() {
      return this.releaseNotes;
   }

   public void setReleaseNotes(ReleaseNotesType value) {
      this.releaseNotes = value;
   }

   public String getSwMinRequiredVersion() {
      return this.swMinRequiredVersion;
   }

   public void setSwMinRequiredVersion(String value) {
      this.swMinRequiredVersion = value;
   }

   public String getSwType() {
      return this.swType;
   }

   public void setSwType(String value) {
      this.swType = value;
   }

   public String getSwVariant() {
      return this.swVariant;
   }

   public void setSwVariant(String value) {
      this.swVariant = value;
   }

   public String getSwVersion() {
      return this.swVersion;
   }

   public void setSwVersion(String value) {
      this.swVersion = value;
   }
}
