package com.bosch.ebike.diagnostic.service.bes2.cff.cff2;

import jakarta.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory {
   public Ebike createEbike() {
      return new Ebike();
   }

   public MessageType createMessageType() {
      return new MessageType();
   }

   public EBikeDataType createEBikeDataType() {
      return new EBikeDataType();
   }

   public ReplyType createReplyType() {
      return new ReplyType();
   }

   public RequestType createRequestType() {
      return new RequestType();
   }

   public ComponentCompatibilityType createComponentCompatibilityType() {
      return new ComponentCompatibilityType();
   }

   public DataType createDataType() {
      return new DataType();
   }

   public DuParameterReplyType createDuParameterReplyType() {
      return new DuParameterReplyType();
   }

   public DuParameterRequestType createDuParameterRequestType() {
      return new DuParameterRequestType();
   }

   public EBikeDataGroupType createEBikeDataGroupType() {
      return new EBikeDataGroupType();
   }

   public EBikeDatumType createEBikeDatumType() {
      return new EBikeDatumType();
   }

   public ExecutableReplyType createExecutableReplyType() {
      return new ExecutableReplyType();
   }

   public ExecutableRequestType createExecutableRequestType() {
      return new ExecutableRequestType();
   }

   public GenericDatumType createGenericDatumType() {
      return new GenericDatumType();
   }

   public MessageTextType createMessageTextType() {
      return new MessageTextType();
   }

   public MessageTextWithTitleType createMessageTextWithTitleType() {
      return new MessageTextWithTitleType();
   }

   public NewComplexType createNewComplexType() {
      return new NewComplexType();
   }

   public OemParameterType createOemParameterType() {
      return new OemParameterType();
   }

   public ParameterReplyType createParameterReplyType() {
      return new ParameterReplyType();
   }

   public ParameterRequestType createParameterRequestType() {
      return new ParameterRequestType();
   }

   public ReleaseNotesType createReleaseNotesType() {
      return new ReleaseNotesType();
   }

   public ReleaseNoteType createReleaseNoteType() {
      return new ReleaseNoteType();
   }
}
