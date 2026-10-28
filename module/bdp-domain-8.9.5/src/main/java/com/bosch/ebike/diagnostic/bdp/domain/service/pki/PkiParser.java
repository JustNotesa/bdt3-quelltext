package com.bosch.ebike.diagnostic.bdp.domain.service.pki;

import com.bosch.ebike.bes3.messagebus.Certificate;
import com.bosch.ebike.diagnostic.domain.service.pki.Pki;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.google.common.base.Strings;
import org.apache.commons.codec.binary.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class PkiParser {
   private static final String CA_ID_DEV = "FF";
   private static final String CA_ID_PROD = "00";
   private static final String CA_ID_AWS = "AA";
   public static final String KEYWORD_BODY_START = "42";

   protected Pki parsePki(@Nullable byte[] certificateAsBytes) {
      return this.parsePkiFromBytes(certificateAsBytes);
   }

   protected Pki parsePki(@Nullable Certificate certificate) {
      byte[] param = certificate == null ? null : certificate.toByteArray();
      return this.parsePkiFromBytes(param);
   }

   protected Pki parsePki(@Nullable Bes3Certificate certificate) {
      byte[] param = certificate == null ? null : certificate.getBody().getOriginalRepresentation();
      return this.parsePkiFromBytes(param);
   }

   @NotNull
   protected Pki parsePki(String pkiString) {
      if (Strings.isNullOrEmpty(pkiString)) {
         return Pki.NOT_AVAILABLE;
      }

      switch (pkiString.toUpperCase()) {
         case "PROD":
         case "PRODUCTION":
            return Pki.PRODUCTION;
         case "DEV":
         case "DEVELOPMENT":
            return Pki.DEVELOPMENT;
         case "AWS":
            return Pki.AWS;
         case "SAMPLE":
            return Pki.SAMPLE;
         default:
            return Pki.NOT_AVAILABLE;
      }
   }

   @NotNull
   private Pki parsePkiFromBytes(@Nullable byte[] byteArray) {
      if (byteArray == null) {
         return Pki.NOT_AVAILABLE;
      }

      String caId = this.extractCaId(byteArray);
      switch (caId.toUpperCase()) {
         case "FF":
            return Pki.DEVELOPMENT;
         case "00":
            return Pki.PRODUCTION;
         case "AA":
            return Pki.AWS;
         default:
            return Pki.NOT_AVAILABLE;
      }
   }

   private String extractCaId(@NotNull byte[] byteArray) {
      String certificateAsHex = Hex.encodeHexString(byteArray);
      int startIndexOfBody = certificateAsHex.indexOf("42");
      return startIndexOfBody >= 0 && startIndexOfBody + 6 <= certificateAsHex.length()
         ? certificateAsHex.substring(startIndexOfBody + 4, startIndexOfBody + 6)
         : "n/a";
   }
}
