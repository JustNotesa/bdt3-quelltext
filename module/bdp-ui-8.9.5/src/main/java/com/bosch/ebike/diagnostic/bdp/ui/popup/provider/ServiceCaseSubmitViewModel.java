package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModelBase;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ServiceCaseSubmitViewModel extends BdSimplePopupViewModelBase {
   public static final String BTN_TRY_AGAIN = "btnTryAgain";
   @Inject
   BdPropertiesFactory propertiesFactory;
   private StringProperty leadingTextProperty = new SimpleStringProperty();
   private StringProperty fileNameProperty = new SimpleStringProperty();
   private StringProperty trailingTextProperty = new SimpleStringProperty();
   private ServiceCaseSubmitViewModel.PopupTexts texts;
   private TxtProperties sharedTexts;

   @Override
   protected void extend() {
      this.texts = this.propertiesFactory.createTextProperties(ServiceCaseSubmitViewModel.PopupTexts.class);
      this.sharedTexts = this.propertiesFactory.createTextProperties(TxtProperties.class);
   }

   void setSubmittingProperties(String fileName, Runnable cancelAction, Runnable closeAction) {
      this.rotateIcons().set(true);
      this.getIcons().add(BdIcon.REFRESH);
      this.titleTextProperty().bind(this.texts.attachmentTransferTitle());
      this.addSecondaryButton(this.texts.attachmentTransferAbort(), cancelAction, "btnCancel");
      this.closeActionProperty().set(closeAction);
      this.leadingTextProperty.bind(this.getDescriptionSplit(this.texts.attachmentTransferDescription(), true));
      this.fileNameProperty.set(fileName);
      this.trailingTextProperty.bind(this.getDescriptionSplit(this.texts.attachmentTransferDescription(), false));
   }

   void setSubmitSuccessProperties(String fileName, Runnable closeAction, Runnable linkAction) {
      this.rotateIcons().set(false);
      this.getIcons().add(BdIcon.ALERT_SUCCESS_FILLED);
      this.iconColorProperty().set(BdColor.OK);
      this.titleTextProperty().bind(this.texts.attachmentSuccessfulTitle());
      this.addPrimaryButton(this.sharedTexts.ok(), closeAction, "btnOk");
      this.closeActionProperty().set(closeAction);
      this.leadingTextProperty.bind(this.getDescriptionSplit(this.texts.attachmentSuccessfulDescription(), true));
      this.fileNameProperty.set(fileName);
      if (linkAction != null) {
         this.trailingTextProperty
            .bind(
               this.getDescriptionSplit(this.texts.attachmentSuccessfulDescription(), false)
                  .concat("\n")
                  .concat(this.texts.forwardingFailedNote().concat("\n"))
            );
      } else {
         this.trailingTextProperty.bind(this.getDescriptionSplit(this.texts.attachmentSuccessfulDescription(), false));
      }
   }

   void setSubmitFailureProperties(String fileName, Runnable closeAction, Runnable retryAction) {
      this.rotateIcons().set(false);
      this.getIcons().add(BdIcon.DENIED);
      this.iconColorProperty().set(BdColor.ERROR);
      this.titleTextProperty().bind(this.texts.attachmentCreationFailedTitle());
      this.addSecondaryButton(this.sharedTexts.cancel(), closeAction, "btnCancel");
      this.addPrimaryButton(this.texts.tryAgain(), retryAction, "btnTryAgain");
      this.closeActionProperty().set(closeAction);
      this.leadingTextProperty.bind(this.getDescriptionSplit(this.texts.creationFailedDescription(), true));
      this.fileNameProperty.set(fileName);
      this.trailingTextProperty.bind(this.getDescriptionSplit(this.texts.creationFailedDescription(), false));
   }

   private StringBinding getDescriptionSplit(StringBinding sb, boolean isLeft) {
      return Bindings.createStringBinding(() -> this.subStringIfAny(sb, isLeft), sb);
   }

   private String subStringIfAny(StringBinding sb, boolean isLeft) {
      String[] s = sb.get().split("%s");
      return isLeft ? s[0] : s[s.length - 1];
   }

   public StringProperty leadingTextProperty() {
      return this.leadingTextProperty;
   }

   public StringProperty fileNameProperty() {
      return this.fileNameProperty;
   }

   public StringProperty trailingTextProperty() {
      return this.trailingTextProperty;
   }

   public StringBinding dealerPortal() {
      return this.texts.dealerPortal();
   }

   @Bundle(tag = "diagnostic", prefix = "Ticketing")
   interface PopupTexts extends TextProperties {
      StringBinding attachmentTransferTitle();

      StringBinding attachmentTransferAbort();

      StringBinding attachmentTransferDescription();

      StringBinding attachmentSuccessfulTitle();

      StringBinding attachmentSuccessfulDescription();

      StringBinding forwardingFailedNote();

      StringBinding dealerPortal();

      StringBinding attachmentCreationFailedTitle();

      StringBinding tryAgain();

      StringBinding creationFailedDescription();
   }
}
