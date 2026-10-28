package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctbatteryissuepopup;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;

public class BctBatteryIssuePopup {
   public static final String BCT_BATTERY_ISSUE_POPUP_VIEW = "bctBatteryIssuePopupView";
   public static final String BTN_CANCEL = "btnCancel";
   private final BctBatteryIssuePopupTexts texts;
   private final TxtProperties sharedTexts;

   @Inject
   BctBatteryIssuePopup(BdPropertiesFactory propertiesFactory) {
      this.texts = propertiesFactory.createTextProperties(BctBatteryIssuePopupTexts.class);
      this.sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
   }

   public void setupBctBatteryIssuePopup(BdSimplePopup popup, BctProtocolError error) {
      popup.getView().setId("bctBatteryIssuePopupView");
      switch (error) {
         case INCOMPATIBLE_BATTERY_SOFTWARE:
            this.configurePopupIconAndText(
               popup, BdIcon.BATTERY_FAIL, this.texts.titleIncompatibleBatterySoftware(), this.texts.descriptionIncompatibleBatterySoftware()
            );
            break;
         case DRIVE_UNIT_DETECTED:
         case REMOTE_CONTROL_DETECTED:
            this.configurePopupIconAndText(popup, BdIcon.BICYCLE_E, this.texts.titleBikeDetected(), this.texts.descriptionBikeDetected());
            break;
         case COMMUNICATION_TO_BAT_NOT_POSSIBLE:
            this.configurePopupIconAndText(
               popup, BdIcon.BATTERY_FAIL, this.texts.titleCommunicationToBatNotPossible(), this.texts.descriptionCommunicationToBatNotPossible()
            );
            break;
         case BATTERY_NOT_FULLY_CHARGED:
            this.configurePopupIconAndText(popup, BdIcon.BATTERY_0, this.texts.titleBatteryNotFullyCharged(), this.texts.descriptionBatteryNotFullyCharged());
            break;
         default:
            StringBinding errorEnumName = Bindings.createStringBinding(error::toString);
            popup.getViewModel().getIcons().add(BdIcon.BATTERY_FAIL);
            popup.getViewModel().titleTextProperty().bind(errorEnumName);
      }

      popup.getViewModel().iconColorProperty().set(BdColor.RED);
      popup.getViewModel().closeActionProperty().set(() -> popup.close(null));
      popup.getViewModel().addPrimaryButton(this.sharedTexts.close(), popup.getViewModel().closeActionProperty().get(), "btnCancel");
   }

   private void configurePopupIconAndText(BdSimplePopup popup, BdIcon icon, StringBinding title, StringBinding description) {
      popup.getViewModel().getIcons().add(icon);
      popup.getViewModel().titleTextProperty().bind(title);
      popup.getViewModel().descriptionTextProperty().bind(description);
   }
}
