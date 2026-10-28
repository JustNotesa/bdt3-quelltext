package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.jose4j.jwk.HttpsJwks;
import org.jose4j.jwt.consumer.InvalidJwtException;
import org.jose4j.jwt.consumer.JwtConsumer;
import org.jose4j.jwt.consumer.JwtConsumerBuilder;
import org.jose4j.keys.resolvers.HttpsJwksVerificationKeyResolver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AccessToken extends Token {
   protected static final Logger LOGGER = LoggerFactory.getLogger(AccessToken.class);
   private static final int GRACE_PERIOD_GENERAL_SECONDS = 1800;
   private HttpsJwksVerificationKeyResolver jwksResolver;
   private String issuerPath = "https://p8.authz.bosch.com/auth/realms/obc";

   public AccessToken(String encodedJWT) throws Token.InvalidTokenException {
      this(encodedJWT, "bdp");
   }

   public AccessToken(String encodedJWT, String clientId) throws Token.InvalidTokenException {
      this(encodedJWT, clientId, true);
   }

   public AccessToken(String encodedJWT, String clientId, boolean performValidation) throws Token.InvalidTokenException {
      this(encodedJWT, clientId, performValidation, null, null);
   }

   public AccessToken(String encodedJWT, String clientId, boolean performValidation, String issuerPath, HttpsJwksVerificationKeyResolver jwksResolver) throws Token.InvalidTokenException {
      super(encodedJWT, performValidation);
      if (issuerPath != null) {
         this.issuerPath = issuerPath;
      }

      if (jwksResolver != null) {
         this.jwksResolver = jwksResolver;
      }

      if (performValidation) {
         try {
            this.validate(encodedJWT, clientId);
         } catch (InvalidJwtException e) {
            LOGGER.debug("Token is invalid or has expired: {}", e.getMessage());
            throw new Token.InvalidTokenException("Given token is invalid or has expired: " + e.getMessage());
         }
      }
   }

   public List<RoleType> getRoles() {
      List<RoleType> roles = new ArrayList<>();
      DecodedJWT decodedJWT = this.getDecodedBody();
      if (decodedJWT.getClaim("realm_access") != null) {
         Map<String, Object> resourceAccess = decodedJWT.getClaim("realm_access").asMap();
         if (resourceAccess != null && resourceAccess.get("roles") != null) {
            List<String> rolesAsStrings = (List<String>)resourceAccess.get("roles");
            roles = rolesAsStrings.stream().map(RoleType::fromString).filter(r -> r != null && r != RoleType.UNKNOWN).collect(Collectors.toList());
         } else {
            LOGGER.error("Could not get roles, will leave list of roles empty");
         }
      }

      return roles;
   }

   public String getUserEmail() {
      return this.getDecodedBody().getClaim("email").asString();
   }

   public String getBoschUUID() {
      return this.getDecodedBody().getClaim("bosch-id").asString();
   }

   private void validate(String token, String clientId) throws InvalidJwtException {
      if (this.jwksResolver == null) {
         this.createFallbackJwksResolver();
      }

      LOGGER.debug("Validation of token");
      JwtConsumer jwtConsumer = new JwtConsumerBuilder()
         .setRequireExpirationTime()
         .setExpectedAudience(clientId)
         .setExpectedIssuer(this.issuerPath)
         .setAllowedClockSkewInSeconds(1800)
         .setVerificationKeyResolver(this.jwksResolver)
         .build();
      jwtConsumer.processToClaims(token);
      LOGGER.info("JWT validation successful");
   }

   private void createFallbackJwksResolver() {
      String certPath = "https://p8.authz.bosch.com/auth/realms/obc/protocol/openid-connect/certs";
      HttpsJwks jwksViaHttps = new HttpsJwks(certPath);
      this.jwksResolver = new HttpsJwksVerificationKeyResolver(jwksViaHttps);
   }
}
