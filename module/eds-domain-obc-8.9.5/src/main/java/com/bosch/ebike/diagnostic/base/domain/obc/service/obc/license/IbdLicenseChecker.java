package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.license;

import com.bosch.ebike.diagnostic.domain.crypto.CertificateVerifier;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.google.inject.Inject;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class IbdLicenseChecker {
   private final CertificateVerifier verifier;

   @Inject
   public IbdLicenseChecker(CertificateVerifier verifier) {
      this.verifier = verifier;
   }

   public boolean licenseIsValid(Bes3Certificate cert, List<Bes3Certificate> certChain, String ownerId) {
      boolean hasExpired = this.hasExpired(cert);
      boolean isCorrectlySigned = this.isCorrectlySigned(cert, certChain);
      boolean isIssuedForCurrentDevice = this.isIssuedForCurrentDevice(cert, ownerId);
      return !hasExpired && isCorrectlySigned && isIssuedForCurrentDevice;
   }

   public boolean hasExpired(Bes3Certificate cert) {
      return cert == null ? false : cert.getBody().getExpirationDay().isBefore(LocalDate.now());
   }

   public boolean isCorrectlySigned(Bes3Certificate cert, List<Bes3Certificate> chain) {
      if (cert == null) {
         return false;
      }

      ArrayList<Bes3Certificate> list = new ArrayList<>(chain);
      list.add(cert);
      return this.verifier.validateCertificateChain(list).isRight();
   }

   public boolean isIssuedForCurrentDevice(Bes3Certificate cert, String expectedId) {
      String certId = new String(cert.getBody().getOwnerId());
      return certId.equals(expectedId);
   }
}
