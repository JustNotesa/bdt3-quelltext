package com.bosch.ebike.diagnostic.service.bes2.cff.cff3;

import jakarta.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory {
   public Ebike createEbike() {
      return new Ebike();
   }

   public MessageType createMessageType() {
      return new MessageType();
   }

   public ReplyType createReplyType() {
      return new ReplyType();
   }

   public EBikeDataType createEBikeDataType() {
      return new EBikeDataType();
   }

   public RequestType createRequestType() {
      return new RequestType();
   }

   public DataType createDataType() {
      return new DataType();
   }

   public MessageTextType createMessageTextType() {
      return new MessageTextType();
   }

   public EBikeDatumType createEBikeDatumType() {
      return new EBikeDatumType();
   }

   public ExecutableRequestType createExecutableRequestType() {
      return new ExecutableRequestType();
   }

   public ExecutableReplyType createExecutableReplyType() {
      return new ExecutableReplyType();
   }

   public ComponentCompatibilityType createComponentCompatibilityType() {
      return new ComponentCompatibilityType();
   }

   public DuParameterRequestType createDuParameterRequestType() {
      return new DuParameterRequestType();
   }

   public DuParameterReplyType createDuParameterReplyType() {
      return new DuParameterReplyType();
   }

   public ParameterRequestType createParameterRequestType() {
      return new ParameterRequestType();
   }

   public ParameterReplyType createParameterReplyType() {
      return new ParameterReplyType();
   }

   public OemParameterType createOemParameterType() {
      return new OemParameterType();
   }

   public ReleaseNotesType createReleaseNotesType() {
      return new ReleaseNotesType();
   }

   public ReleaseNoteType createReleaseNoteType() {
      return new ReleaseNoteType();
   }

   public UpdateConstraintType createUpdateConstraintType() {
      return new UpdateConstraintType();
   }
}
