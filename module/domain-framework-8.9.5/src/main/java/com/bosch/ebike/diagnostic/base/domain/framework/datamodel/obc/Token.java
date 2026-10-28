package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import com.auth0.jwt.JWT;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.interfaces.DecodedJWT;
import java.time.Instant;
import java.util.Date;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Token {
   protected static final Logger LOGGER = LoggerFactory.getLogger(Token.class);
   private final String encodedJWT;
   private final DecodedJWT decodedJWT;

   public Token(String encodedJWT) throws Token.InvalidTokenException {
      this(encodedJWT, true);
   }

   public Token(String encodedJWT, boolean performValidation) throws Token.InvalidTokenException {
      this.encodedJWT = encodedJWT;

      try {
         this.decodedJWT = JWT.decode(encodedJWT);
      } catch (JWTDecodeException e) {
         LOGGER.debug("Token could not be parsed: {}", e.getMessage());
         throw new Token.InvalidTokenException("Token could not be parsed: {}" + e.getMessage());
      }

      if (performValidation && this.hasExpired()) {
         LOGGER.debug("Token has expired.");
         throw new Token.InvalidTokenException("Given token has expired.");
      }
   }

   public DecodedJWT getDecodedBody() {
      return this.decodedJWT;
   }

   public String encodedForm() {
      return this.encodedJWT;
   }

   public boolean hasExpired() {
      return this.decodedJWT.getExpiresAt() != null && this.decodedJWT.getExpiresAt().before(new Date());
   }

   public boolean willExpireWithin(long validForSeconds) {
      Instant instant = Instant.now().plusSeconds(validForSeconds);
      return this.decodedJWT.getExpiresAt() != null && this.decodedJWT.getExpiresAt().before(Date.from(instant));
   }

   public static boolean isNonNullNonExpired(Token token) {
      return token != null && !token.hasExpired();
   }

   public static boolean isNonNullWillBeValidForAtLeast(Token token, long validForSeconds) {
      return token != null && !token.willExpireWithin(validForSeconds);
   }

   public static class InvalidTokenException extends Exception {
      private static final long serialVersionUID = -461217738497430386L;

      InvalidTokenException(String msg) {
         super(msg);
      }
   }
}
