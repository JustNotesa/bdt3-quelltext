package com.bosch.ebike.diagnostic.bdp.domain.service.manufacturelog;

public class ManufactureLogFileException extends Exception {
   public ManufactureLogFileException(String cause, Exception ex) {
      super(cause, ex);
   }

   public ManufactureLogFileException(String cause) {
      super(cause);
   }
}
