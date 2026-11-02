package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.license;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.LogoutParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.Logout;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.LicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.UpdateLicenseResult;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.UpdateSystemAlias;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.CurrentLicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.DeviceName;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.ExpirationDate;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.SystemAliasFromCloud;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.SystemAliasState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Errors.CloudNotLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Errors.GetSystemAliasFromCloudError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Errors.GetSystemAliasFromCloudNoEntryFound;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Errors.UpdateLicenseError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Errors.UpdateSystemAliasError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Methods.ClearOfflineLicenseExpiredAndTrigger;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Methods.DoPeriodicLicenseCheck;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Methods.GetCurrentCertificate;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Methods.GetCurrentSystemAliasFromCloud;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Methods.UpdateLicenseFromCloud;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Methods.ComputeOwnerId;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.util.Kernel32UtilWrapper;
import com.bosch.ebike.diagnostic.base.domain.service.systeminformation.SystemInformationCollector;
import com.bosch.ebike.diagnostic.base.domain.service.systeminformation.SystemInformationLogService;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import kotlin.Pair;
import kotlin.Unit;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class LicenseService extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(LicenseService.class);
   private final Kernel32UtilWrapper kernel32Util;
   private final SystemInformationCollector systemInformationCollector;
   private final LicenseStore licenseStore;
   private final IbdLicenseChecker licenseChecker;
   private final PeriodicLicenseChecker periodicLicenseChecker;
   private final ObcLicensingApiFacade licensingApi;
   private RoleType lastRoleValue;
   private boolean lastLoggedInValue = false;
   private static final Path FINGERPRINT_FILE_PATH = Paths.get(System.getenv("PROGRAMDATA"), "BoschDiagnosticTool3", "data", "fingerprintLicense.txt");

   @Inject
   public LicenseService(
      Kernel32UtilWrapper kernel32Util,
      ObcLicensingApiFacade licensingApi,
      IbdLicenseChecker licenseChecker,
      SystemInformationCollector systemInformationCollector,
      LicenseStore licenseStore,
      PeriodicLicenseChecker periodicLicenseChecker
   ) {
      super(IbdLicense.INSTANCE, List.of());
      this.kernel32Util = kernel32Util;
      this.licensingApi = licensingApi;
      this.systemInformationCollector = systemInformationCollector;
      this.licenseStore = licenseStore;
      this.licenseChecker = licenseChecker;
      this.periodicLicenseChecker = periodicLicenseChecker;
   }

   @Override
   protected void doInit() {
      this.licensingApi.doInit();
      this.registerMethod(UpdateLicenseFromCloud.INSTANCE, this::updateLicenseFromCloud);
      this.registerMethod(
         com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Methods.UpdateSystemAlias.INSTANCE, this::updateSystemAlias
      );
      this.registerMethod(GetCurrentSystemAliasFromCloud.INSTANCE, this::determineSystemAliasFromCloud);
      this.registerMethod(DoPeriodicLicenseCheck.INSTANCE, this::periodicLicenseCheckHandler);
      this.registerMethodWrapped(ClearOfflineLicenseExpiredAndTrigger.INSTANCE, this::clearExpiredFlagAndTrigger);
      this.registerMethodWrapped(GetCurrentCertificate.INSTANCE, u -> this.getLicenseFromDisk());
      this.registerDataPoint(CurrentLicenseState.INSTANCE, this.getInitialLicenseState());
      this.registerDataPoint(DeviceName.INSTANCE, this.getDeviceNameNullSave());
      this.registerDataPoint(ExpirationDate.INSTANCE, this.getExpirationDay());
      this.registerDataPoint(SystemAliasState.INSTANCE, com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState.UNKNOWN);
      this.subscribeToDataPointAndRead(IsLoggedIn.INSTANCE, this::handleLoggedInChange);
      this.subscribeToDataPointAndRead(CurrentRole.INSTANCE, this::handleRoleChange);
      this.periodicLicenseChecker.planPeriodicChecksOnRoleChange();
   }

   private LicenseState getInitialLicenseState() {
      // MAC-PORT TEST-STUB (nicht Bosch-Original): Mit BDT_AUTH_STUB gilt die Lizenz
      // fuer lokale Tests als gueltig (Owner-Freigabe, siehe CLAUDE.md). Ohne das Flag
      // bleibt die echte Pruefung unveraendert.
      if (System.getenv("BDT_AUTH_STUB") != null) {
         LOGGER.warn("[LIZENZ-STUB] Lizenz wird fuer Tests als LICENSE_VALID gesetzt (BDT_AUTH_STUB).");
         return LicenseState.LICENSE_VALID;
      }

      Bes3Certificate licenseCert = this.getLicenseFromDisk();
      LicenseState state;
      if (this.validLicenseExistsOnDisk()) {
         state = LicenseState.LICENSE_VALID;
      } else if (this.licenseChecker.hasExpired(licenseCert)) {
         state = LicenseState.LICENSE_INVALID_EXPIRED;
      } else {
         state = LicenseState.LICENSE_INVALID_OTHER;
      }

      return state;
   }

   void handleLoggedInChange(Boolean newValue) {
      if (Boolean.TRUE.equals(newValue) && !this.lastLoggedInValue && RoleType.IBD.equals(this.lastRoleValue)) {
         LOGGER.info("Login detected when IBD");
         this.updateLicenseFromCloud(Unit.INSTANCE);
      }

      this.setLastLoggedInValue(Boolean.TRUE.equals(newValue));
   }

   void handleRoleChange(RoleType newRole) {
      if (RoleType.IBD.equals(newRole) && !RoleType.IBD.equals(this.lastRoleValue) && this.lastLoggedInValue) {
         LOGGER.info("Role change to IBD detected when logged in");
         this.updateLicenseFromCloud(Unit.INSTANCE);
      }

      this.setLastRoleValue(newRole);
   }

   protected LocalDate getExpirationDay() {
      LocalDate expirationDay = null;
      Bes3Certificate cert = this.getLicenseFromDisk();
      if (cert != null) {
         expirationDay = cert.getBody().getExpirationDay();
      }

      return expirationDay;
   }

   private void updateExpirationDateDataPoint() {
      this.update(ExpirationDate.INSTANCE, this.getExpirationDay());
   }

   @NotNull
   String getDeviceNameNullSave() {
      return Optional.ofNullable(this.getDeviceName()).orElse("");
   }

   private String getDeviceName() {
      return this.kernel32Util.getComputerName();
   }

   protected boolean validLicenseExistsOnDisk() {
      Bes3Certificate cert = this.getLicenseFromDisk();
      List<Bes3Certificate> certList = this.getCertificateChainFromDisk();
      if (cert != null && !certList.isEmpty()) {
         String ownerId = this.getComputeOwnerId();
         return this.licenseChecker.licenseIsValid(cert, certList, ownerId);
      } else {
         LOGGER.info("No license found on disk or chain not available");
         return false;
      }
   }

   private String getComputeOwnerId() {
      return this.getBus().rpcSync(ComputeOwnerId.INSTANCE, new Pair<>(RoleType.IBD, this.getDeviceFingerprint())).getRight();
   }

   private Bes3Certificate getLicenseFromDisk() {
      return this.licenseStore.readBes3Certificate();
   }

   private List<Bes3Certificate> getCertificateChainFromDisk() {
      return this.licenseStore.readBes3CertificateChain();
   }

   String getDeviceFingerprint() {
      return this.getDeviceFingerprint(false);
   }

   private String getDeviceFingerprint(boolean logToHwid) {
      String fingerprint = this.systemInformationCollector.getSystemId(logToHwid);
      if (logToHwid) {
         SystemInformationLogService.INSTANCE.log("systemId as hash in hex: " + fingerprint);
      }

      try {
         MessageDigest digest = MessageDigest.getInstance("SHA-256");
         byte[] hash = digest.digest(fingerprint.getBytes());
         fingerprint = Hex.encodeHexString(hash);
         if (logToHwid) {
            SystemInformationLogService.INSTANCE.log("encoded hex: " + fingerprint);
         }
      } catch (NoSuchAlgorithmException e) {
         LOGGER.error("Error getting digest SHA-256: {})", e.getMessage(), e);
      }

      if (fingerprint.length() > 20) {
         fingerprint = fingerprint.substring(0, 20);
         if (logToHwid) {
            SystemInformationLogService.INSTANCE.log("fingerprint shortened to 20 char: " + fingerprint);
         }
      }

      return fingerprint;
   }

   Either<ErrorResult, String> determineSystemAliasFromCloud(Unit u) {
      RoleType currentRole = this.getBus().read(CurrentRole.INSTANCE);
      if (currentRole != RoleType.IBD) {
         LOGGER.error("Attempted to determine system alias from cloud without being logged in IBD");
         return Either.left(CloudNotLoggedIn.INSTANCE);
      }

      String fingerprint = this.getDeviceFingerprint();
      Either<ErrorResult, String> result;
      if (this.licensingApi.getDefinedSystemAliases() instanceof ObcLicensingApiFacade.GetSystemAliasesSuccess successResponse) {
         Collection<String> fingerprints = successResponse.getFingerprints();
         if (fingerprints.contains(fingerprint)) {
            String systemAlias = successResponse.getAlias(fingerprint);
            this.updateSystemAliasDataPoint(systemAlias);
            this.updateSystemAliasState(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState.CONFIRMED);
            result = Either.right(systemAlias);
         } else {
            LOGGER.warn("No system alias entry found for current device (fingerprint {})", fingerprint);
            result = Either.left(GetSystemAliasFromCloudNoEntryFound.INSTANCE);
            this.updateSystemAliasState(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState.NOT_SET);
         }
      } else {
         result = Either.left(GetSystemAliasFromCloudError.INSTANCE);
         this.updateSystemAliasState(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState.UNKNOWN);
      }

      return result;
   }

   private void updateSystemAliasDataPoint(String result) {
      this.update(SystemAliasFromCloud.INSTANCE, Optional.ofNullable(result).orElse(""));
   }

   private void updateSystemAliasState(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState newState) {
      com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState oldState = this.readOwn(SystemAliasState.INSTANCE);
      if (oldState != newState) {
         this.update(SystemAliasState.INSTANCE, newState);
      }
   }

   protected Either<ErrorResult, UpdateLicenseResult> updateLicenseFromCloud(Unit u) {
      RoleType currentRole = this.getBus().read(CurrentRole.INSTANCE);
      if (currentRole != RoleType.IBD) {
         LOGGER.error("Attempted to update license without being logged in IBD");
         return Either.left(CloudNotLoggedIn.INSTANCE);
      } else {
         String fingerprint = this.getDeviceFingerprint();
         this.fingerprintCheck(fingerprint);
         ObcLicensingApiFacade.UpdateLicenseResult apiResult = this.licensingApi.updateLicense(fingerprint);
         if (apiResult instanceof ObcLicensingApiFacade.UpdateLicenseSuccess updateLicenseSuccess) {
            Either<ErrorResult, UpdateLicenseResult> updateResult = this.handleUpdateLicenseSuccess(updateLicenseSuccess);
            LOGGER.info("Successfully updated license from cloud");
            return updateResult;
         } else if (apiResult instanceof ObcLicensingApiFacade.UpdateLicenseNoLicenseAvailable) {
            Either<ErrorResult, UpdateLicenseResult> updateResult = this.handleUpdateLicenseNoneAvailable();
            LOGGER.warn("No license available");
            return updateResult;
         } else {
            ObcLicensingApiFacade.LicenseServerError errorResult = (ObcLicensingApiFacade.LicenseServerError)apiResult;
            Either<ErrorResult, UpdateLicenseResult> updateResult = this.handleUpdateLicenseServerError();
            LOGGER.error("Error updating license (code {})", errorResult.getErrorCode());
            return updateResult;
         }
      }
   }

   @NotNull
   private Either<ErrorResult, UpdateLicenseResult> handleUpdateLicenseServerError() {
      LicenseState state;
      if (this.validLicenseExistsOnDisk()) {
         state = LicenseState.LICENSE_VALID;
      } else {
         this.deleteCertificateFromDisk();
         this.deleteCertificateChainFromDisk();
         state = LicenseState.LICENSE_INVALID_EXPIRED;
      }

      this.updateCurrentLicenseStateDataPoint(state);
      this.updateSystemAliasState(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState.UNKNOWN);
      return Either.left(UpdateLicenseError.INSTANCE);
   }

   @NotNull
   private Either<ErrorResult, UpdateLicenseResult> handleUpdateLicenseNoneAvailable() {
      this.deleteCertificateFromDisk();
      this.deleteCertificateChainFromDisk();
      LicenseState state = LicenseState.LICENSE_INVALID_OTHER;
      this.updateCurrentLicenseStateDataPoint(state);
      this.updateSystemAliasState(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState.UNKNOWN);
      return Either.right(UpdateLicenseResult.NO_LICENSE_AVAILABLE);
   }

   @NotNull
   private Either<ErrorResult, UpdateLicenseResult> handleUpdateLicenseSuccess(ObcLicensingApiFacade.UpdateLicenseSuccess successResult) {
      String certAsString = successResult.getLicenseCertificate();
      List<String> chain = successResult.getLicenseCertificateChain();
      String systemAliasFromCloud = successResult.getSystemAlias();
      this.writeCertificateToDisk(certAsString);
      this.writeCertificateChainToDisk(chain);
      com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState systemAliasState;
      if (Strings.isNullOrEmpty(systemAliasFromCloud)) {
         systemAliasState = com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState.NOT_SET;
      } else {
         systemAliasState = com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState.CONFIRMED;
      }

      LicenseState state = LicenseState.LICENSE_VALID;
      this.updateSystemAliasDataPoint(systemAliasFromCloud);
      this.updateSystemAliasState(systemAliasState);
      this.updateExpirationDateDataPoint();
      this.updateCurrentLicenseStateDataPoint(state);
      return Either.right(UpdateLicenseResult.UPDATE_SUCCESSFUL);
   }

   Unit clearExpiredFlagAndTrigger(Unit u) {
      if (this.getCurrentLicenseState() == LicenseState.LICENSE_INVALID_EXPIRED) {
         this.bus.rpcSync(Logout.INSTANCE, new LogoutParameters(false, uri -> {}));
         LicenseState state = LicenseState.LICENSE_INVALID_OTHER;
         this.updateCurrentLicenseStateDataPoint(state);
      }

      return Unit.INSTANCE;
   }

   protected void periodicLicenceCheck() {
      Boolean isLoggedIn = this.getBus().read(IsLoggedIn.INSTANCE);
      RoleType currentRole = this.getBus().read(CurrentRole.INSTANCE);
      if (Boolean.TRUE.equals(isLoggedIn)) {
         this.updateLicenseFromCloud(Unit.INSTANCE);
      } else if (currentRole != null && currentRole.isIbd()) {
         boolean isLocalLicenseValid = this.validLicenseExistsOnDisk();
         LicenseState state;
         if (isLocalLicenseValid) {
            state = LicenseState.LICENSE_VALID;
         } else {
            state = LicenseState.LICENSE_INVALID_EXPIRED;
         }

         this.updateCurrentLicenseStateDataPoint(state);
      }
   }

   private LicenseState getCurrentLicenseState() {
      return this.readOwn(CurrentLicenseState.INSTANCE);
   }

   void updateCurrentLicenseStateDataPoint(LicenseState newValue) {
      // MAC-PORT TEST-STUB (nicht Bosch-Original): im Testmodus immer gueltig halten.
      if (System.getenv("BDT_AUTH_STUB") != null) {
         newValue = LicenseState.LICENSE_VALID;
      }

      LicenseState oldValue = this.getCurrentLicenseState();
      if (oldValue != newValue) {
         this.update(CurrentLicenseState.INSTANCE, newValue);
      }
   }

   private Either<ErrorResult, Unit> periodicLicenseCheckHandler(Unit u) {
      this.periodicLicenceCheck();
      return Either.right(Unit.INSTANCE);
   }

   private void deleteCertificateChainFromDisk() {
      Either<ErrorResult, Boolean> result = this.licenseStore.deleteStoredCertificateChain();
      result.handleLeft(EitherUtils.log(LOGGER));
   }

   private void deleteCertificateFromDisk() {
      Either<ErrorResult, Boolean> result = this.licenseStore.deleteStoredCertificate();
      result.handleLeft(EitherUtils.log(LOGGER));
   }

   private void writeCertificateChainToDisk(List<String> chain) {
      Either<ErrorResult, Unit> result = this.licenseStore.storeCertificateChain(chain);
      result.handleLeft(EitherUtils.log(LOGGER));
   }

   private void writeCertificateToDisk(String certAsString) {
      Either<ErrorResult, Unit> result = this.licenseStore.storeCertificate(certAsString);
      result.handleLeft(EitherUtils.log(LOGGER));
   }

   protected Either<ErrorResult, UpdateSystemAlias> updateSystemAlias(String systemAlias) {
      String fingerprint = this.getDeviceFingerprint();
      this.fingerprintCheck(fingerprint);
      ObcLicensingApiFacade.UpdateAliasResult apiResult = this.licensingApi.updateSystemAlias(systemAlias, fingerprint);
      Either<ErrorResult, UpdateSystemAlias> result;
      if (apiResult instanceof ObcLicensingApiFacade.UpdateAliasSuccess) {
         this.updateSystemAliasDataPoint(systemAlias);
         this.updateSystemAliasState(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState.CONFIRMED);
         result = Either.right(UpdateSystemAlias.SYSTEM_ALIAS_UPDATED);
      } else if (apiResult instanceof ObcLicensingApiFacade.UpdateAliasConflict) {
         this.updateSystemAliasState(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState.CONFLICT);
         result = Either.right(UpdateSystemAlias.SYSTEM_ALIAS_CONFLICT);
      } else {
         result = Either.left(UpdateSystemAliasError.INSTANCE);
      }

      return result;
   }

   protected RoleType getLastRoleValue() {
      return this.lastRoleValue;
   }

   void setLastRoleValue(RoleType role) {
      this.lastRoleValue = role;
   }

   boolean getLastLoggedInValue() {
      return this.lastLoggedInValue;
   }

   void setLastLoggedInValue(boolean newValue) {
      this.lastLoggedInValue = newValue;
   }

   @NotNull
   private String readFingerprint() {
      if (Files.notExists(FINGERPRINT_FILE_PATH)) {
         this.createDirectoryForLogFingerprint();
         return "";
      }

      try {
         List<String> fingerprints = Files.readAllLines(FINGERPRINT_FILE_PATH);
         return fingerprints.isEmpty() ? "" : fingerprints.get(fingerprints.size() - 1);
      } catch (IOException e) {
         LOGGER.info("Could not read the fingerprint file");
         return "";
      }
   }

   private void writeFingerprint(String fingerprint) {
      try {
         Files.writeString(FINGERPRINT_FILE_PATH, fingerprint, StandardOpenOption.CREATE, StandardOpenOption.WRITE);
      } catch (IOException e) {
         LOGGER.info("Could not write fingerprint to file");
      }
   }

   void fingerprintCheck(@NotNull String fingerprint) {
      String fingerprintFromFile = this.readFingerprint();
      if (StringUtils.isEmpty(fingerprintFromFile) || !fingerprintFromFile.equals(fingerprint)) {
         if (!StringUtils.equals(fingerprintFromFile, fingerprint)) {
            SystemInformationLogService.INSTANCE.log("different fingerprint are stored in the file: " + fingerprintFromFile);
            String message = String.format(
               "stored fingerprint from file (%s) is different to generated fingerprint (%s). The fingerprint creation will be logged and the generated will be stored in the file.",
               fingerprintFromFile,
               fingerprint
            );
            LOGGER.error(message);
         }

         this.logFingerprint(fingerprint);
         this.writeFingerprint(fingerprint);
      }
   }

   private void logFingerprint(String fingerprint) {
      String generatedFingerprint = this.getDeviceFingerprint(true);
      if (!generatedFingerprint.equals(fingerprint)) {
         SystemInformationLogService.INSTANCE.log("generated fingerprints were different. Fingerprint generated before was: " + fingerprint);
      }
   }

   private void createDirectoryForLogFingerprint() {
      try {
         Files.createDirectories(FINGERPRINT_FILE_PATH.getParent());
      } catch (IOException e) {
         LOGGER.error("Could not create directory for special fingerprint logging");
      }
   }
}
