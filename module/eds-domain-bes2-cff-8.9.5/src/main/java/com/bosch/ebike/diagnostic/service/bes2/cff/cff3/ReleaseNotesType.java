package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ReleaseNotesType", propOrder = "releaseNote")
public class ReleaseNotesType {
   @XmlElement(name = "release-note")
   protected List<ReleaseNoteType> releaseNote;
   @XmlAttribute(name = "executable-name", required = true)
   protected String executableName;

   public List<ReleaseNoteType> getReleaseNote() {
      if (this.releaseNote == null) {
         this.releaseNote = new ArrayList<>();
      }

      return this.releaseNote;
   }

   public String getExecutableName() {
      return this.executableName;
   }

   public void setExecutableName(String value) {
      this.executableName = value;
   }
}
