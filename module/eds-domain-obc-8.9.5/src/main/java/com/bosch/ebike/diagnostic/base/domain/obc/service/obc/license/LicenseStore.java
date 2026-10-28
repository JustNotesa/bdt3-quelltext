package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.license;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.credentialmanager.CredentialManager;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.bosch.obc.bes.commons.cvc.CvcDecoder;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.nio.BufferUnderflowException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class LicenseStore {
   private static final Logger LOGGER = LoggerFactory.getLogger(LicenseStore.class);
   private final CredentialManager credentialManager;

   @Inject
   public LicenseStore(CredentialManager credentialManager) {
      this.credentialManager = credentialManager;
   }

   public Either<ErrorResult, Unit> storeCertificate(String certificateAsString) {
      if (!this.writeCredentialsWithCredentialManager("BoschDiagnostics/license", "bdp", certificateAsString)) {
         String errorMsg = "Error writing the license certificate to disk (credential manager)";
         LOGGER.error(errorMsg);
         return Either.left(new ErrorMessage(errorMsg));
      } else {
         return Either.right(Unit.INSTANCE);
      }
   }

   public Either<ErrorResult, String> readCertificate() {
      Credentials credentials = this.credentialManager.getCredentialsByName("BoschDiagnostics/license");
      if (credentials != null) {
         String certificate = credentials.getPassword() != null ? new String(credentials.getPassword()) : "";
         return Either.right(certificate.isEmpty() ? null : certificate);
      } else {
         return Either.right(null);
      }
   }

   public Bes3Certificate readBes3Certificate() {
      return this.readCertificate()
         .andThen(this::decodeString)
         .observeLeft(errorResult -> LOGGER.debug("Reading IBD certificate from disk resulted in error: {}", errorResult))
         .observeRight(bes3Cert -> {
            if (bes3Cert == null) {
               LOGGER.debug("Reading IBD certificate from disk gave empty result (i.e. no certificate was stored).");
            }
         })
         .orElse(null);
   }

   Either<ErrorResult, Bes3Certificate> decodeString(String certificateAsString) {
      CvcDecoder decoder = new CvcDecoder();
      if (certificateAsString != null) {
         try {
            return Either.right(decoder.decode(certificateAsString));
         } catch (IllegalArgumentException | BufferUnderflowException | NullPointerException e) {
            return Either.left(new ExceptionThrown(e));
         }
      } else {
         return Either.right(null);
      }
   }

   public static String certificateChainStringsToString(List<String> certificateChainAsStrings) {
      return certificateChainAsStrings != null ? String.join("\n", certificateChainAsStrings) : null;
   }

   @NotNull
   static List<String> certificateChainStringToStrings(@NotNull String certificateChainString) {
      return Arrays.asList(certificateChainString.split("\n"));
   }

   public Either<ErrorResult, Unit> storeCertificateChain(List<String> certificateChainAsStrings) {
      if (!this.writeCredentialsWithCredentialManager("BoschDiagnostics/licenseChain", "bdp", certificateChainStringsToString(certificateChainAsStrings))) {
         String errorMsg = "Error writing the license certificate chain to disk (credential manager)";
         LOGGER.error(errorMsg);
         return Either.left(new ErrorMessage(errorMsg));
      } else {
         return Either.right(Unit.INSTANCE);
      }
   }

   private boolean writeCredentialsWithCredentialManager(String certificateAddress, String certificateUsername, String certificatePassword) {
      Credentials credentials = new Credentials();
      credentials.setAddress(certificateAddress);
      credentials.setUsername(certificateUsername);
      credentials.setPassword(null != certificatePassword ? certificatePassword.toCharArray() : null);
      return this.credentialManager.writeCredentials(credentials);
   }

   List<String> readCertificateChain() {
      Credentials credentials = this.credentialManager.getCredentialsByName("BoschDiagnostics/licenseChain");
      if (credentials != null && credentials.getPassword() != null && 0 < credentials.getPassword().length) {
         String certificateChainString = new String(credentials.getPassword());
         return certificateChainStringToStrings(certificateChainString);
      } else {
         return List.of();
      }
   }

   public List<Bes3Certificate> readBes3CertificateChain() {
      List<Bes3Certificate> result = this.mapChainStrings(this.readCertificateChain());
      if (result.isEmpty()) {
         LOGGER.debug("Reading IBD certificate chain from disk gave empty result (i.e. no certificates were stored).");
      }

      return result;
   }

   private List<Bes3Certificate> mapChainStrings(@NotNull List<String> certificateChainAsStrings) {
      List<Either<ErrorResult, Bes3Certificate>> certificatesInChain = certificateChainAsStrings.stream().map(this::decodeString).toList();
      if (certificatesInChain.stream().allMatch(Either::isRight)) {
         return certificatesInChain.stream().map(Either::getRight).collect(Collectors.toList());
      }

      LOGGER.error("There was an error parsing the certificate chain");
      return List.of();
   }

   public Either<ErrorResult, Boolean> deleteStoredCredentials(String credentialsName) {
      Credentials credentials = this.credentialManager.getCredentialsByName(credentialsName);
      if (credentials == null) {
         return Either.right(false);
      } else if (!this.credentialManager.deleteCredentialsByName(credentialsName)) {
         String errorMsg = "Error deleting " + credentialsName + " from disk (credential manager)";
         LOGGER.error(errorMsg);
         return Either.left(new ErrorMessage(errorMsg));
      } else {
         return Either.right(true);
      }
   }

   public Either<ErrorResult, Boolean> deleteStoredCertificate() {
      return this.deleteStoredCredentials("BoschDiagnostics/license");
   }

   public Either<ErrorResult, Boolean> deleteStoredCertificateChain() {
      return this.deleteStoredCredentials("BoschDiagnostics/licenseChain");
   }
}
