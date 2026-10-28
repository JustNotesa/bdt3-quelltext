package com.bosch.ebike.diagnostic.bdp.ui.service.listener;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.LogoutParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.Logout;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.DongleRole.DataPoints.CurrentDongleRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.service.ApplicationService;
import com.bosch.ebike.diagnostic.common.bus.AdHocAddressBook;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModule.Methods.ValidateCertificate;
import com.google.inject.Inject;
import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.beans.binding.StringBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HsmValidationListener extends LegacyParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(HsmValidationListener.class);
   @Inject
   protected BdPopupProvider popupProvider;
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   @Inject
   protected UIExecutor uiExecutor;
   @Inject
   protected ApplicationService application;
   @Inject
   private BrowserStarter browserStarter;
   private Map<ValidationResult, StringBinding> dongleValidationErrorMsg;
   private HsmValidationListener.HsmValidationTexts validationTexts;
   private BdPopupControl<Void> errorPopup;

   @Inject
   private HsmValidationListener() {
      super(new AdHocAddressBook(URI.create("/HsmValidationListener/")), List.of());
   }

   @Override
   protected void doInit() {
      this.dongleValidationErrorMsg = new HashMap<>();
      this.dongleValidationErrorMsg.put(ValidationResult.BLACKLISTED, this.getValidationTexts().dongleInBlacklist());
      this.dongleValidationErrorMsg.put(ValidationResult.INVALID_BLACKLIST, this.getValidationTexts().invalidBlacklist());
      this.dongleValidationErrorMsg.put(ValidationResult.INVALID, this.getValidationTexts().invalidDongle());
      this.afterInitialization(this.application, () -> this.subscribeToDataPointAndRead(CurrentDongleRole.INSTANCE, this::checkDongleRoleAndPromptUser));
   }

   private void checkDongleRoleAndPromptUser(RoleType roleType) {
      if (roleType != null && roleType.isDongle()) {
         this.getBus().rpcSync(ValidateCertificate.INSTANCE).handle(EitherUtils.log(LOGGER), r -> this.uiExecutor.execute(() -> {
            if (r != ValidationResult.VALID) {
               if (r == ValidationResult.BROKEN_SERIALIZATION) {
                  LOGGER.error("Invalid dongle serialization!");
                  this.showRenewDonglePopup();
               } else {
                  this.showErrorPopup(r);
               }
            }
         }));
      } else {
         if (this.errorPopup != null) {
            this.errorPopup.close(null);
         }
      }
   }

   private void showErrorPopup(ValidationResult error) {
      if (this.errorPopup == null) {
         this.errorPopup = this.popupProvider
            .getHsmValidationErrorPopup(error, this.getBus().read(IsLoggedIn.INSTANCE), this.dongleValidationErrorMsg.get(error), this::logout);
      }

      this.errorPopup.show();
   }

   private void logout() {
      this.getBus().rpcAsync(Logout.INSTANCE, new LogoutParameters(true, this.browserStarter::browseTo), result -> {
         if (result.isRight()) {
            LOGGER.info("Logout successful");
         } else {
            LOGGER.error("Error on logout: {}", result.getLeft());
         }
      });
   }

   private void showRenewDonglePopup() {
      BdPopupControl<Void> popup = this.popupProvider.getRenewDonglePopup();
      popup.show();
   }

   private HsmValidationListener.HsmValidationTexts getValidationTexts() {
      if (this.validationTexts == null) {
         this.validationTexts = this.propertiesFactory.createTextProperties(HsmValidationListener.HsmValidationTexts.class);
      }

      return this.validationTexts;
   }

   @Bundle(tag = "diagnostic", prefix = "HsmValidation")
   public interface HsmValidationTexts extends TextProperties {
      StringBinding renewDongle();

      StringBinding invalidDongle();

      StringBinding dongleInBlacklist();

      StringBinding invalidBlacklist();

      StringBinding checkboxLogout();
   }
}
