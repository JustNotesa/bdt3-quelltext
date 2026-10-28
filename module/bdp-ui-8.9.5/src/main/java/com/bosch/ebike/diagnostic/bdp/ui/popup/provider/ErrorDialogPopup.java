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
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.data.errordialog.ErrorDialogType;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ErrorDialogPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ErrorDialogPopup.class);
   public static final String ERROR_DIALOG_POPUP_ID = "errorDialogPopup";
   static final double PREF_HEIGT_PROPERTY = 400.0;
   private static final PopupPriority popupPriority = PopupPriority.ERROR_DIALOG;

   private String addTrailingNewLineAndDescriptionToInternalReferenceNumber(ErrorDialogPopup.CheckUpdateRequestErrorTexts texts, String it) {
      return Strings.isNullOrEmpty(it) ? "" : texts.internalReference().get() + " " + it + "\n";
   }

   @Inject
   public ErrorDialogPopup(@Assisted ErrorDialogType type, BdFluentViewLoader loader, BdPropertiesFactory propertiesFactory, SharedProperties sharedProperties) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      ErrorDialogPopup.CheckUpdateRequestErrorTexts texts = propertiesFactory.createTextProperties(ErrorDialogPopup.CheckUpdateRequestErrorTexts.class);
      ErrorDialogPopup.ChangeRequestTileViewTexts crTexts = propertiesFactory.createTextProperties(ErrorDialogPopup.ChangeRequestTileViewTexts.class);
      ErrorDialogPopup.CheckUpdateRequestDeniedTexts deniedTexts = propertiesFactory.createTextProperties(ErrorDialogPopup.CheckUpdateRequestDeniedTexts.class);
      ErrorDialogPopup.DeleteBrandErrorTexts deleteBrandTexts = propertiesFactory.createTextProperties(ErrorDialogPopup.DeleteBrandErrorTexts.class);
      ErrorDialogPopup.BlockedHsmDongleTexts blockedHsmDongleTexts = propertiesFactory.createTextProperties(ErrorDialogPopup.BlockedHsmDongleTexts.class);
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.idProperty().set("errorDialogPopup");
      vm.closeActionProperty().setValue(() -> this.close(null));
      vm.addPrimaryButton(sharedProperties.getTextProperty().ok(), vm.closeActionProperty().get(), "btnOk");
      java.util.Objects.requireNonNull(type);
      if (type instanceof ErrorDialogType.TicketNotFoundIbd ignored) {
            vm.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
            vm.titleTextProperty().bind(texts.titleRequestedNumberNotExist());
            vm.descriptionTextProperty().bind(texts.descriptionRequestedNumberNotExist());
      } else if (type instanceof ErrorDialogType.TicketNotFoundOem ignored) {
            vm.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
            vm.titleTextProperty().bind(texts.titleRequestedNumberNotExist());
            vm.descriptionTextProperty().bind(texts.descriptionRequestedNumberNotExistOem());
      } else if (type instanceof ErrorDialogType.TicketNotProcessed ticketNotProcessed) {
            vm.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
            vm.titleTextProperty().bind(texts.titleRequestedNumberNotProcessed());
            vm.descriptionTextProperty()
               .bind(
                  Bindings.concat(
                     this.addTrailingNewLineAndDescriptionToInternalReferenceNumber(texts, ticketNotProcessed.internalReference()),
                     texts.descriptionRequestedNumberNotProcessed()
                  )
               );
      } else if (type instanceof ErrorDialogType.TicketRejected ticketRejected) {
            vm.getIcons().add(BdIcon.THUMB_DOWN);
            vm.titleTextProperty().bind(texts.titleRequestRejected());
            String reason = ticketRejected.reason();
            StringExpression title;
            if (reason != null && !reason.isBlank()) {
               title = Bindings.concat(
                  this.addTrailingNewLineAndDescriptionToInternalReferenceNumber(texts, ticketRejected.internalReference()), texts.descriptionRejectReason()
               );
               vm.subDescriptionTextProperty().set(reason.strip());
            } else {
               title = Bindings.concat(
                  this.addTrailingNewLineAndDescriptionToInternalReferenceNumber(texts, ticketRejected.internalReference()), texts.descriptionNoRejectReason()
               );
            }

            vm.descriptionTextProperty().bind(title);
      } else if (type instanceof ErrorDialogType.CrUnknownError ignored) {
            vm.getIcons().add(BdIcon.DENIED);
            vm.iconColorProperty().setValue(BdColor.ERROR);
            vm.titleTextProperty().bind(crTexts.errorLoadingIbdConfigHeadline());
            vm.descriptionTextProperty().bind(crTexts.errorLoadingIbdConfigDescription());
      } else if (type instanceof ErrorDialogType.CrNoValidEbikeInfo crNoValidEbikeInfo) {
            this.getView().setId("submitAttachmentTransferFailedView");
            vm.getIcons().add(BdIcon.DENIED);
            vm.iconColorProperty().setValue(BdColor.ERROR);
            vm.titleTextProperty().bind(texts.notCompatibleBikeHeadline());
            vm.subDescriptionTextProperty().setValue(crNoValidEbikeInfo.subDescription());
            vm.closeActionProperty().setValue(() -> {
               LOGGER.debug("Failed to transfer the attachment for a service case");
               this.close(null);
            });
      } else if (type instanceof ErrorDialogType.CrIbdLoadingError crIbdLoadingError) {
            vm.getIcons().add(BdIcon.DENIED);
            vm.iconColorProperty().setValue(BdColor.ERROR);
            vm.titleTextProperty().bind(crTexts.errorLoadingIbdConfigHeadline());
            vm.descriptionTextProperty().setValue(crIbdLoadingError.errorDescription());
            this.prefHeightProperty().unbind();
            this.prefHeightProperty().set(400.0);
      } else if (type instanceof ErrorDialogType.DeleteBrand ignored) {
            vm.getIcons().add(BdIcon.DENIED);
            vm.iconColorProperty().setValue(BdColor.ERROR);
            vm.titleTextProperty().bind(deleteBrandTexts.title());
            vm.descriptionTextProperty().bind(deleteBrandTexts.description());
      } else if (type instanceof ErrorDialogType.BlockedHsmDongle blockedHsmDongle) {
            vm.getIcons().add(BdIcon.DENIED);
            vm.iconColorProperty().setValue(BdColor.ERROR);
            vm.titleTextProperty().bind(blockedHsmDongleTexts.title());
            vm.descriptionTextProperty().bind(blockedHsmDongleTexts.description());
      } else {
            throw new IncompatibleClassChangeError();
      }
   }

   @Bundle(tag = "diagnostic", prefix = "BlockedHsmDongle")
   public interface BlockedHsmDongleTexts extends TextProperties {
      StringBinding title();

      StringBinding description();
   }

   @Bundle(tag = "diagnostic", prefix = "ChangeRequestTileView")
   public interface ChangeRequestTileViewTexts extends TextProperties {
      StringBinding errorLoadingIbdConfigHeadline();

      StringBinding errorLoadingIbdConfigDescription();
   }

   @Bundle(tag = "diagnostic", prefix = "CheckUpdateRequestDenied")
   interface CheckUpdateRequestDeniedTexts extends TextProperties {
      StringBinding headerText();

      StringBinding description();
   }

   @Bundle(tag = "diagnostic", prefix = "CheckUpdateRequest")
   interface CheckUpdateRequestErrorTexts extends TextProperties {
      StringBinding titleRequestedNumberNotExist();

      StringBinding titleRequestedNumberNotProcessed();

      StringBinding descriptionRequestedNumberNotExist();

      StringBinding descriptionRequestedNumberNotExistOem();

      StringBinding notCompatibleBikeHeadline();

      StringBinding componentIsFailingOrMissing();

      StringBinding titleRequestRejected();

      StringBinding descriptionRejectReason();

      StringBinding descriptionNoRejectReason();

      StringBinding internalReference();

      StringBinding descriptionRequestedNumberNotProcessed();
   }

   @Bundle(tag = "diagnostic", prefix = "DeleteBrandError")
   public interface DeleteBrandErrorTexts extends TextProperties {
      StringBinding title();

      StringBinding description();
   }

   public interface Provider {
      ErrorDialogPopup get(ErrorDialogType var1);
   }
}
