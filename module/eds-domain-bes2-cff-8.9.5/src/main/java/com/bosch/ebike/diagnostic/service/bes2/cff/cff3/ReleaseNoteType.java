package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ReleaseNoteType", propOrder = "releaseNoteText")
public class ReleaseNoteType {
   @XmlElement(name = "release-note-text", required = true)
   protected List<MessageTextType> releaseNoteText;
   @XmlAttribute(name = "version", required = true)
   protected String version;

   public List<MessageTextType> getReleaseNoteText() {
      if (this.releaseNoteText == null) {
         this.releaseNoteText = new ArrayList<>();
      }

      return this.releaseNoteText;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String value) {
      this.version = value;
   }
}
