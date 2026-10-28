package com.bosch.ebike.diagnostic.domain.crypto;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.obc.bes.commons.cvc.CvcEncoder;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.bosch.obc.bes.commons.cvc.model.Bes3CertificateBody;
import com.bosch.obc.bes.commons.cvc.model.PublicKeyContainer;
import com.google.inject.Inject;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Unit;
import org.apache.commons.codec.binary.Hex;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.bouncycastle.crypto.signers.Ed25519Signer;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CertificateVerifier {
   private static final Logger LOGGER = LoggerFactory.getLogger(CertificateVerifier.class);
   public static final String ED25519 = "Ed25519";
   private static final byte[] devRoot = new byte[]{
      -107,
      45,
      -73,
      -60,
      -123,
      82,
      59,
      15,
      -87,
      127,
      -46,
      121,
      -54,
      -51,
      43,
      -89,
      -114,
      -82,
      10,
      -27,
      -85,
      -102,
      -53,
      -120,
      84,
      -70,
      -13,
      -126,
      29,
      4,
      -23,
      -92
   };
   private static final byte[] prodRoot = new byte[]{
      56, -66, -2, 51, 46, 33, -81, 45, 105, 91, -61, -49, -80, 88, 66, -59, 92, -55, -39, 89, -104, 96, -125, 85, 19, 124, -119, -17, -9, 27, -126, -122
   };
   private final BdpBlacklistParser bdpBlacklistParser;
   private static final CvcEncoder encoder = new CvcEncoder();

   @Inject
   public CertificateVerifier(BdpBlacklistParser bdpBlacklistParser) {
      this.bdpBlacklistParser = bdpBlacklistParser;
   }

   public Either<ErrorResult, Unit> validateCertificateAgainstDevice(Bes3Certificate certificate, SecurityModuleDriver smd) {
      byte[] certKey = certificate.getBody().getPublicKey().getKey();
      byte[] testBytes = "testMessage".getBytes(StandardCharsets.UTF_8);
      Ed25519Signer verifier = new Ed25519Signer();
      verifier.init(false, new Ed25519PublicKeyParameters(certKey, 0));
      verifier.update(testBytes, 0, testBytes.length);
      String deviceSerialNr = Hex.encodeHexString(certificate.getBody().getSerialNumber());

      try {
         ClassLoader classLoader = this.getClass().getClassLoader();
         InputStream inputStream = classLoader.getResourceAsStream("BDPExclude");
         if (this.bdpBlacklistParser.isBlacklisted(deviceSerialNr, inputStream)) {
            return Either.left(new InvalidationIssue(ValidationResult.BLACKLISTED));
         }
      } catch (IOException | SecurityException e) {
         return Either.left(new InvalidationIssue(ValidationResult.INVALID_BLACKLIST));
      }

      LOGGER.info("dongle {} is not in blacklist", deviceSerialNr);
      return smd.getPublicKey().guard(publicKey -> Arrays.equals(certKey, publicKey), publicKey -> {
         LOGGER.error("HSM public key does not match certificate!");
         return new InvalidationIssue(ValidationResult.INVALID);
      }).andLazy(() -> smd.signEddsa(testBytes).guard(verifier::verifySignature, signature -> {
         LOGGER.error("HSM signature validation failed!");
         return new InvalidationIssue(ValidationResult.INVALID);
      })).discard();
   }

   @Nullable
   protected static CertificateVerifier.KnownRoot verifyFirstCertificateWithKnownRoots(Bes3Certificate firstCertificate) {
      Map<CertificateVerifier.KnownRoot, byte[]> roots = Map.of(CertificateVerifier.KnownRoot.PROD, prodRoot, CertificateVerifier.KnownRoot.DEV, devRoot);
      byte[] payload = encoder.encode(firstCertificate.getBody());
      byte[] signature = firstCertificate.getSignature();
      LOGGER.trace("Checking certificate: {}", firstCertificate);
      byte[] publicKey = firstCertificate.getBody().getPublicKey().getKey();
      return roots.entrySet().stream().filter(it -> {
         byte[] trustedRoot = it.getValue();
         if (Arrays.equals(publicKey, trustedRoot)) {
            LOGGER.trace("Exact match to root cert: {}", trustedRoot);
            return true;
         } else {
            return verifySignature(payload, signature, trustedRoot);
         }
      }).findAny().map(Entry::getKey).orElse(null);
   }

   public static boolean verifySignature(byte[] payload, byte[] signature, byte[] publicKey) {
      Ed25519Signer verifier = new Ed25519Signer();
      verifier.init(false, new Ed25519PublicKeyParameters(publicKey, 0));
      verifier.update(payload, 0, payload.length);
      boolean signatureMatches = verifier.verifySignature(signature);
      LOGGER.trace("Signature check result: {} | publickey: {}", signatureMatches, publicKey);
      return signatureMatches;
   }

   public Either<ErrorResult, CertificateVerifier.KnownRoot> validateCertificateChain(List<Bes3Certificate> certificateChain) {
      return validateCertificateChainStatic(certificateChain);
   }

   public static Either<ErrorResult, CertificateVerifier.KnownRoot> validateCertificateChainStatic(List<Bes3Certificate> certificateChain) {
      ArrayList<Bes3Certificate> chain = new ArrayList<>(certificateChain);
      Bes3Certificate firstCertificate = chain.remove(0);
      CertificateVerifier.KnownRoot knownRoot = verifyFirstCertificateWithKnownRoots(firstCertificate);
      if (knownRoot == null) {
         return Either.left(new InvalidationIssue(ValidationResult.INVALID));
      }

      ValidationResult validationResult = ValidationResult.VALID;
      PublicKeyContainer lastCertificate = firstCertificate.getBody().getPublicKey();

      for (Bes3Certificate c : chain) {
         byte[] signature = c.getSignature();
         if (!"Ed25519".equals(lastCertificate.getAlgorithm())) {
            return Either.left(new ErrorMessage("Unknown algorithm!"));
         }

         Signer verifier = new Ed25519Signer();
         verifier.init(false, new Ed25519PublicKeyParameters(lastCertificate.getKey(), 0));
         byte[] payload = encoder.encode(c.getBody());
         verifier.update(payload, 0, payload.length);
         if (!verifier.verifySignature(signature)) {
            Bes3CertificateBody certificateWithoutKnownSerialization = CertificateVerifierKotlinInterop.clearKnownEncoding(c.getBody());
            byte[] payloadWithCorrectedFieldOrder = encoder.encode(certificateWithoutKnownSerialization);
            verifier.reset();
            verifier.update(payloadWithCorrectedFieldOrder, 0, payloadWithCorrectedFieldOrder.length);
            if (!verifier.verifySignature(signature)) {
               return Either.left(new InvalidationIssue(ValidationResult.INVALID));
            }

            validationResult = ValidationResult.BROKEN_SERIALIZATION;
         }

         lastCertificate = c.getBody().getPublicKey();
      }

      return validationResult == ValidationResult.VALID ? Either.right(knownRoot) : Either.left(new InvalidationIssue(validationResult));
   }

   public enum KnownRoot {
      PROD,
      DEV;
   }
}
