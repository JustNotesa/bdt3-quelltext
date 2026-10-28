package com.bosch.ebike.diagnostic.service.bes2.cff.basvariant;

import jakarta.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory {
   public BasVariantInfo createBasVariantInfo() {
      return new BasVariantInfo();
   }

   public BasParameterReplyType createBasParameterReplyType() {
      return new BasParameterReplyType();
   }

   public DataType createDataType() {
      return new DataType();
   }

   public ParameterRequestType createParameterRequestType() {
      return new ParameterRequestType();
   }

   public ParameterReplyType createParameterReplyType() {
      return new ParameterReplyType();
   }

   public ParameterDescriptionType createParameterDescriptionType() {
      return new ParameterDescriptionType();
   }

   public NameType createNameType() {
      return new NameType();
   }
}
