package com.bosch.ebike.diagnostic.bdp.ui.application.frame;

import com.bosch.ebike.diagnostic.bdp.domain.service.swsm.Swsm.DataPoints.ExpirationDate;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.CertificateRenewalResult;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.hsm.Hsm.Methods.GetDongleExpirationDate;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModule.DataPoints.IsSoftwareSecurityModule;
import com.google.inject.Inject;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.CompletableFuture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HsmUpdatePopupManager {
   private static final Logger LOGGER = LoggerFactory.getLogger(HsmUpdatePopupManager.class);
   private volatile boolean updateRunning = false;
   @Inject
   protected Settings settings;
   @Inject
   protected UIExecutor uiExecutor;
   @Inject
   protected Bus bus;
   @Inject
   protected BdPopupProvider popupProvider;

   public void checkIfCertificateIsOutdatedAndShowPopup() {
      Boolean isSwSecurityModule = this.bus.read(IsSoftwareSecurityModule.INSTANCE);
      Long remainingDays;
      if (isSwSecurityModule) {
         remainingDays = this.updateSwsmPopupShouldBeShown();
      } else {
         remainingDays = this.updateHsmPopupShouldBeShown();
      }

      if (remainingDays != null) {
         this.uiExecutor.execute(() -> this.showUpdateCertificatePopup(remainingDays));
      } else {
         LOGGER.trace("Certificate not expiring any time soon.");
      }
   }

   protected Long updateHsmPopupShouldBeShown() {
      Long remainingDays = this.getDaysUntilHsmExpires();
      Long popupShownLastWhenRemainingDaysWere = this.settings.get(Setting.HsmUpdatePopupShownLast);
      LOGGER.debug("Remaining days on HSM: {}", remainingDays);
      boolean showPopup;
      if (remainingDays != null) {
         if (remainingDays <= 30L) {
            showPopup = true;
         } else if (remainingDays <= 60L) {
            showPopup = popupShownLastWhenRemainingDaysWere - remainingDays >= 7L;
         } else if (remainingDays < 90L) {
            showPopup = popupShownLastWhenRemainingDaysWere >= 90L || popupShownLastWhenRemainingDaysWere < 60L;
         } else {
            this.settings.put(Setting.HsmUpdatePopupShownLast, null);
            showPopup = false;
         }
      } else {
         showPopup = false;
      }

      LOGGER.info("Update for HSM needed?: {}", showPopup);
      if (showPopup) {
         this.settings.put(Setting.HsmUpdatePopupShownLast, null);
         return remainingDays;
      } else {
         return null;
      }
   }

   protected Long updateSwsmPopupShouldBeShown() {
      Long remainingDays = this.getDaysUntilSwsmExpires();
      LOGGER.debug("Remaining days on Swsm: {}", remainingDays);
      boolean showPopup;
      if (remainingDays != null) {
         showPopup = remainingDays <= 14L;
      } else {
         showPopup = false;
      }

      LOGGER.info("Swsm certificate expiring soon?: {}", showPopup);
      return showPopup ? remainingDays : null;
   }

   private Long getDaysUntilHsmExpires() {
      Either<ErrorResult, ZonedDateTime> result = this.bus.rpcSync(GetDongleExpirationDate.INSTANCE);
      if (result.isLeft()) {
         LOGGER.error("Could not perform HSM update check {}", result.getLeft());
         return null;
      } else {
         ZonedDateTime expiresAt = result.getRight();
         return ZonedDateTime.now().until(expiresAt, ChronoUnit.DAYS);
      }
   }

   private Long getDaysUntilSwsmExpires() {
      ZonedDateTime expirationDate = this.bus.read(ExpirationDate.INSTANCE);
      if (expirationDate == null) {
         LOGGER.error("Swsm expiration date could not be read.");
         return null;
      } else {
         return ZonedDateTime.now().until(expirationDate, ChronoUnit.DAYS);
      }
   }

   protected void showUpdateCertificatePopup(long remainingDays) {
      LOGGER.info("Certificate will expire soon, showing popup.");
      if (!this.updateRunning) {
         this.updateRunning = true;
         BdPopupControl<CompletableFuture<CertificateRenewalResult>> popup = this.popupProvider
            .getCertificateRenewal(closeResultFuture -> closeResultFuture.whenComplete((closeResult, t) -> {
               if (closeResult == CertificateRenewalResult.NOT_RENEWED) {
                  this.settings.put(Setting.HsmUpdatePopupShownLast, remainingDays);
               }

               this.updateRunning = false;
            }));
         popup.show();
      }
   }
}
