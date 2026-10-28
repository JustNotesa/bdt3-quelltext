package com.bosch.ebike.diagnostic.service.bes2.cff.cff2;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RequestType", propOrder = {"duParameterRequest", "executableRequest", "parameterRequest"})
public class RequestType {
   @XmlElement(name = "du-parameter-request", required = true)
   protected DuParameterRequestType duParameterRequest;
   @XmlElement(name = "executable-request", required = true)
   protected List<ExecutableRequestType> executableRequest;
   @XmlElement(name = "parameter-request")
   protected List<ParameterRequestType> parameterRequest;
   @XmlAttribute(name = "desired-reply-type", required = true)
   protected DesiredReplyType desiredReplyType;
   @XmlAttribute(name = "vci-version", required = true)
   protected String vciVersion;

   public DuParameterRequestType getDuParameterRequest() {
      return this.duParameterRequest;
   }

   public void setDuParameterRequest(DuParameterRequestType value) {
      this.duParameterRequest = value;
   }

   public List<ExecutableRequestType> getExecutableRequest() {
      if (this.executableRequest == null) {
         this.executableRequest = new ArrayList<>();
      }

      return this.executableRequest;
   }

   public List<ParameterRequestType> getParameterRequest() {
      if (this.parameterRequest == null) {
         this.parameterRequest = new ArrayList<>();
      }

      return this.parameterRequest;
   }

   public DesiredReplyType getDesiredReplyType() {
      return this.desiredReplyType;
   }

   public void setDesiredReplyType(DesiredReplyType value) {
      this.desiredReplyType = value;
   }

   public String getVciVersion() {
      return this.vciVersion;
   }

   public void setVciVersion(String value) {
      this.vciVersion = value;
   }
}
