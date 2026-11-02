package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.util.ApplicationUtils;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javax.annotation.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HsmValidationErrorPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final Logger LOGGER = LoggerFactory.getLogger(HsmValidationErrorPopup.class);
   private static final PopupPriority popupPriority = PopupPriority.HSM_VALIDATION_ERROR;
   public static final String HSM_VALIDATION_ERROR_POPUP_ID = "hsmValidationErrorPopup";

   @Inject
   public HsmValidationErrorPopup(
      BdFluentViewLoader viewLoader,
      BdPropertiesFactory propertiesFactory,
      @Assisted ValidationResult error,
      @Assisted @Nullable Boolean isLoggedIn,
      @Assisted StringBinding dongleValidationMessage,
      @Assisted Runnable logout
   ) {
      super(nul -> {}, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      HsmValidationErrorPopup.Texts texts = propertiesFactory.createTextProperties(HsmValidationErrorPopup.Texts.class);
      HsmValidationErrorPopup.Texts2 texts2 = propertiesFactory.createTextProperties(HsmValidationErrorPopup.Texts2.class);
      BdSimplePopupViewModel popupViewModel = this.getViewModel();
      popupViewModel.idProperty().set("hsmValidationErrorPopup");
      Runnable logoutAndClose = () -> {
         try {
            BooleanProperty shouldLogout = popupViewModel.agreedProperty();
            if (shouldLogout.get()) {
               logout.run();
            }

            ApplicationUtils.shutdownApplication(0);
         } catch (Exception e) {
            LOGGER.error("error stopping BDP", e);
         }
      };
      popupViewModel.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      popupViewModel.iconColorProperty().set(BdColor.ERROR);
      if (error == ValidationResult.BLACKLISTED || error == ValidationResult.INVALID_BLACKLIST) {
         this.getViewModel().addPrimaryButton(texts2.buttonCancelText(), logoutAndClose, "btnCloseApp");
         if (Boolean.TRUE.equals(isLoggedIn)) {
            popupViewModel.agreementTextProperty().bind(texts.checkboxLogout());
         }
      }

      popupViewModel.descriptionTextProperty().bind(dongleValidationMessage);
   }

   public interface Provider {
      HsmValidationErrorPopup get(ValidationResult error, @Nullable Boolean isLoggedIn, StringBinding dongleValidationMessage, Runnable logout);
   }

   @Bundle(tag = "diagnostic", prefix = "HsmValidation")
   private interface Texts extends TextProperties {
      StringBinding checkboxLogout();
   }

   @Bundle(tag = "diagnostic", prefix = "LicenseManagement")
   private interface Texts2 extends TextProperties {
      StringBinding buttonCancelText();
   }
}
