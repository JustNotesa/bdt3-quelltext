package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.util.ExternalSystemUrlResolver;
import com.bosch.ebike.diagnostic.bdp.ui.view.startuppopups.StartUpPopupTexts;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LoginFailedPopup {
   private static final Logger LOGGER = LoggerFactory.getLogger(LoginFailedPopup.class);
   public static final String LOGIN_FAILED_POPUP_ID = "loginFailedPopup";
   public static final String BTN_DEALER_PORTAL = "btnDealerPortal";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String BTN_OK = "btnOk";
   private final StartUpPopupTexts texts;
   @Inject
   private ExternalSystemUrlResolver externalSystemUrlResolver;

   @Inject
   LoginFailedPopup(BdPropertiesFactory propertiesFactory) {
      this.texts = propertiesFactory.createTextProperties(StartUpPopupTexts.class);
   }

   void setupSimplePopupForIbd(BdSimplePopup popup, Runnable logoutAction, String userMail) {
      String mailAddress = userMail == null ? "-" : userMail;
      this.setPopupProperty(
         popup,
         logoutAction,
         Bindings.createStringBinding(
            () -> Bindings.format(this.texts.textUserAccountNotUnlockedIBD().getValue(), mailAddress).get(), this.texts.textUserAccountNotUnlockedIBD()
         ),
         true
      );
   }

   void setupSimplePopupForOem(BdSimplePopup popup, Runnable logoutAction) {
      this.setPopupProperty(popup, logoutAction, this.texts.textUserAccountNotUnlockedOEM(), false);
   }

   void setupSimplePopupForSp(BdSimplePopup popup, Runnable logoutAction) {
      this.setPopupProperty(popup, logoutAction, this.texts.textUserAccountNotUnlockedSP(), false);
   }

   private void setPopupProperty(BdSimplePopup popup, Runnable logoutAction, StringBinding descriptionText, boolean addDealerPortalButton) {
      BdSimplePopupViewModel viewModel = popup.getViewModel();
      viewModel.idProperty().set("loginFailedPopup");
      viewModel.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
      viewModel.titleTextProperty().bind(this.texts.titleUserAccountNotActivated());
      viewModel.descriptionTextProperty().bind(descriptionText);
      viewModel.addSecondaryButton(this.texts.textButtonCancel(), () -> {
         LOGGER.debug("Clicked on logout, close Popup.");
         logoutAction.run();
         popup.close(null);
      }, "btnCancel");
      if (addDealerPortalButton) {
         viewModel.addPrimaryButton(this.texts.textButtonDealerPortal(), () -> {
            LOGGER.debug("Click on Button \"Open Dealer Portal\".");
            this.externalSystemUrlResolver.openUrlInBrowser(ExternalSystemUrl.DEALER_PORTAL_HOME_FALLBACK);
         }, "btnDealerPortal");
      }
   }
}
