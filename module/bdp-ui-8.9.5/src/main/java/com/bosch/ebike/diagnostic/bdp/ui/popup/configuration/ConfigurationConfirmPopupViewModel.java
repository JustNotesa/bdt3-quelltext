package com.bosch.ebike.diagnostic.bdp.ui.popup.configuration;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModelBase;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import java.text.MessageFormat;

public class ConfigurationConfirmPopupViewModel extends BdSimplePopupViewModelBase {
   @InjectTexts
   private ConfigurationConfirmPopupTexts texts;
   @InjectTexts
   private ConfigurationConfirmPopupConfirmationTexts confirmationTexts;
   private BdButtonProperty btnSkipProperty;
   private BdButtonProperty btnReplaceProperty;
   private BdButtonProperty btnRenameProperty;
   private BdCheckboxProperty chkForAllProperty = new BdCheckboxProperty();

   @Override
   protected void extend() {
      this.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
      this.titleTextProperty().bind(this.confirmationTexts.titleText());
      this.chkForAllProperty.labelTextProperty().bind(this.confirmationTexts.dontAskAgain());
      this.btnSkipProperty = this.addSecondaryButton(this.texts.skip(), () -> {}, "btnSkip");
      this.btnReplaceProperty = this.addSecondaryButton(this.texts.replace(), () -> {}, "btnReplace");
      this.btnRenameProperty = this.addPrimaryButton(this.texts.rename(), () -> {}, "btnRename");
   }

   void setConfigurationName(String name) {
      this.descriptionTextProperty().set(MessageFormat.format(this.texts.confirmationText().get(), name));
   }

   boolean isForAllSelected() {
      return Boolean.TRUE.equals(this.chkForAllProperty.selectedProperty().get());
   }

   BdButtonProperty btnSkipProperty() {
      return this.btnSkipProperty;
   }

   BdButtonProperty btnReplaceProperty() {
      return this.btnReplaceProperty;
   }

   BdButtonProperty btnRenameProperty() {
      return this.btnRenameProperty;
   }

   BdCheckboxProperty chkForAllProperty() {
      return this.chkForAllProperty;
   }
}
