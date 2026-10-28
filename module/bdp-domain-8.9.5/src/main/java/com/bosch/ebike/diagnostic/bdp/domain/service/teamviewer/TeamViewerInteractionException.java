package com.bosch.ebike.diagnostic.bdp.domain.service.teamviewer;

public class TeamViewerInteractionException extends Exception {
   public TeamViewerInteractionException(String cause, Exception ex) {
      super(cause, ex);
   }

   public TeamViewerInteractionException(String cause) {
      super(cause);
   }
}
