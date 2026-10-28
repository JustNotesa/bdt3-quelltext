package com.bosch.ebike.diagnostic.bdp.domain.service.bes2.interaction;

public class Bes2InteractionException extends Exception {
   public Bes2InteractionException(String cause, Exception ex) {
      super(cause, ex);
   }

   public Bes2InteractionException(String cause) {
      super(cause);
   }
}
