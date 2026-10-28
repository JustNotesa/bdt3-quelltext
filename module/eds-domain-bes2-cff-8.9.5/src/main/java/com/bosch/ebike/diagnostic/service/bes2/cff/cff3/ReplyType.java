package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ReplyType", propOrder = {"fullReplyContainerUrl", "duParameterReply", "executableReply", "parameterReply"})
public class ReplyType {
   @XmlElement(name = "full-reply-container-url")
   @XmlSchemaType(name = "anyURI")
   protected String fullReplyContainerUrl;
   @XmlElement(name = "du-parameter-reply", required = true)
   protected List<DuParameterReplyType> duParameterReply;
   @XmlElement(name = "executable-reply", required = true)
   protected List<ExecutableReplyType> executableReply;
   @XmlElement(name = "parameter-reply")
   protected List<ParameterReplyType> parameterReply;
   @XmlAttribute(name = "vci-version", required = true)
   protected String vciVersion;

   public String getFullReplyContainerUrl() {
      return this.fullReplyContainerUrl;
   }

   public void setFullReplyContainerUrl(String value) {
      this.fullReplyContainerUrl = value;
   }

   public List<DuParameterReplyType> getDuParameterReply() {
      if (this.duParameterReply == null) {
         this.duParameterReply = new ArrayList<>();
      }

      return this.duParameterReply;
   }

   public List<ExecutableReplyType> getExecutableReply() {
      if (this.executableReply == null) {
         this.executableReply = new ArrayList<>();
      }

      return this.executableReply;
   }

   public List<ParameterReplyType> getParameterReply() {
      if (this.parameterReply == null) {
         this.parameterReply = new ArrayList<>();
      }

      return this.parameterReply;
   }

   public String getVciVersion() {
      return this.vciVersion;
   }

   public void setVciVersion(String value) {
      this.vciVersion = value;
   }
}
