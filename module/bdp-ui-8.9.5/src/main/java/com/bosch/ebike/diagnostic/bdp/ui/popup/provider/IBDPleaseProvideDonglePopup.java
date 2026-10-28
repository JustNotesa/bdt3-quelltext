package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.LogoutParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.Logout;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.startuppopups.StartUpPopupTexts;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.inject.Inject;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IBDPleaseProvideDonglePopup {
   public static final String PLEASE_PROVIDE_YOUR_HARDWARE_DONGLE_VIEW = "pleaseProvideYourHardwareDongleView";
   public static final String BTN_LOGOUT = "btnLogout";
   private static final Logger LOGGER = LoggerFactory.getLogger(IBDPleaseProvideDonglePopup.class);
   private final StartUpPopupTexts texts;
   private final Bus bus;
   private final BrowserStarter browserStarter;

   @Inject
   IBDPleaseProvideDonglePopup(Bus bus, BdPropertiesFactory propertiesFactory, BrowserStarter browserStarter) {
      this.texts = propertiesFactory.createTextProperties(StartUpPopupTexts.class);
      this.bus = bus;
      this.browserStarter = browserStarter;
   }

   void setupPopupForIBDPleaseProvideDongle(BdSimplePopup popup) {
      popup.getView().setId("pleaseProvideYourHardwareDongleView");
      BdSimplePopupViewModel vm = popup.getViewModel();
      vm.getIcons().add(BdIcon.USB_STICK);
      vm.iconColorProperty().set(BdColor.DARK_BLUE_TO_LIGHT_BLUE);
      vm.titleTextProperty().bind(this.texts.titleUSBDongle());
      vm.descriptionTextProperty().bind(this.texts.textUSBDongle());
      vm.addPrimaryButton(this.texts.textButtonIDChange(), () -> {
         popup.getPopup().popupDone(null);
         this.logOut();
      }, "btnLogout");
   }

   private void logOut() {
      LOGGER.info("Execute logout action");
      this.bus
         .rpcAsync(
            Logout.INSTANCE,
            new LogoutParameters(true, this.browserStarter::browseTo),
            (Consumer<Either<ErrorResult, Boolean>>)result -> result.handleLeft(EitherUtils.log(LOGGER, "Error in logging out"))
         );
   }
}
