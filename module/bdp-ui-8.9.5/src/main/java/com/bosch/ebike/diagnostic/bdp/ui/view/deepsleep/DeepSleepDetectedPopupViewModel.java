package com.bosch.ebike.diagnostic.bdp.ui.view.deepsleep;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModelBase;
import com.bosch.ebike.diagnostic.common.common.util.AppUtils;
import com.google.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DeepSleepDetectedPopupViewModel extends BdSimplePopupViewModelBase {
   private static final Logger LOGGER = LoggerFactory.getLogger(DeepSleepDetectedPopupViewModel.class);
   public static final String DEEP_SLEEP_DETECTED_POPUP = "deepSleepDetected";
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   @Inject
   protected AppUtils appUtils;

   @Override
   protected void extend() {
      DeepSleepDetectedTexts textProperties = this.propertiesFactory.createTextProperties(DeepSleepDetectedTexts.class);
      this.idProperty().set("deepSleepDetected");
      this.getIcons().add(BdIcon.MOON);
      this.titleTextProperty().bind(textProperties.title());
      this.descriptionTextProperty().bind(textProperties.description());
      BdButtonProperty button = this.addPrimaryButton(textProperties.close(), () -> {}, "deepSleepDetectedAction");
      button.setOnAction(e -> {
         LOGGER.warn("Shutting down as sleep mode has been detected");
         this.appUtils.shutdown(0);
      });
   }
}
