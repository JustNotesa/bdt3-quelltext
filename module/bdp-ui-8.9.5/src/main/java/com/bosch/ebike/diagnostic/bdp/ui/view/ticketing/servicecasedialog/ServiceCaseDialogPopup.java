package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.servicecasedialog;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress.Methods.CaseExists;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService.UseCase;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import kotlin.Pair;

public class ServiceCaseDialogPopup extends BdJavaViewPopup<ServiceCaseDialogView, ServiceCaseDialogViewModel, Pair<Boolean, String>> {
   public static final String SUBMIT_ATTACHMENT_VIEW = "submitAttachmentView";
   private static final PopupPriority popupPriority = PopupPriority.CREATE_SERVICE_CASE;

   @Inject
   public ServiceCaseDialogPopup(
      @Assisted String fileName,
      @Assisted UseCase useCase,
      @Assisted Consumer<Pair<Boolean, String>> consumer,
      BdPropertiesFactory propertiesFactory,
      Bus bus,
      BdFluentViewLoader viewLoader
   ) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      ServiceCaseDialogTexts texts = propertiesFactory.createTextProperties(ServiceCaseDialogTexts.class);
      this.getView().setId("createOrUpdateServiceCase");
      this.getViewModel().setFileNameText(Bindings.createStringBinding(() -> fileName));
      this.getViewModel().setCloseAction(() -> this.close(new Pair<>(false, "")));
      switch (useCase) {
         case IBD_CREATE:
            this.configureUseCaseCreate(texts);
            break;
         case IBD_UPDATE:
            this.configureUseCaseEdit(texts);
            break;
         case SP_UPDATE:
            this.configureUseCaseEditSp(texts, bus);
      }
   }

   private void configureUseCaseCreate(ServiceCaseDialogTexts texts) {
      this.getViewModel().getIcons().setAll(BdIcon.DOCUMENT_ADD);
      this.getViewModel().titleTextProperty().bind(texts.createNewServiceCaseTitle());
      this.getViewModel().setDescriptionSplit1Text(this.getDescriptionSplit(texts.attachToServiceCaseDescriptionNewCase(), true));
      this.getViewModel().setDescriptionSplit2Text(this.getDescriptionSplit(texts.attachToServiceCaseDescriptionNewCase(), false));
      this.getViewModel().setContinueAction(() -> this.close(new Pair<>(true, "")));
   }

   private void configureUseCaseEdit(ServiceCaseDialogTexts texts) {
      this.getViewModel().getIcons().setAll(BdIcon.DOCUMENT_EDIT);
      this.getViewModel().titleTextProperty().bind(texts.editServiceCaseTitle());
      this.getViewModel().setDescriptionSplit1Text(this.getDescriptionSplit(texts.attachToServiceCaseDescriptionEditCase(), true));
      this.getViewModel().setDescriptionSplit2Text(this.getDescriptionSplit(texts.attachToServiceCaseDescriptionEditCase(), false));
      this.getViewModel().setContinueAction(() -> this.close(new Pair<>(true, "")));
   }

   private void configureUseCaseEditSp(ServiceCaseDialogTexts texts, Bus bus) {
      this.getViewModel().getIcons().setAll(BdIcon.DOCUMENT_EDIT);
      this.getViewModel().titleTextProperty().bind(texts.editServiceCaseSPTitle());
      this.getViewModel().setDescriptionSplit1Text(texts.editServiceCaseSPDescription());
      this.getViewModel().setContinueAction(() -> {
         this.getViewModel().getContinueButtonProperty().disableProperty().set(true);
         String id = this.getViewModel().getCaseIdProperty().textProperty().getValue();
         bus.rpcAsync(CaseExists.INSTANCE, id, result -> {
            this.getViewModel().getContinueButtonProperty().disableProperty().set(false);
            if (result.isLeft()) {
               this.getViewModel().getCaseIdProperty().getValidationImpl().errorTextProperty().set(texts.caseNumberNotFoundSp().get());
            } else {
               this.getViewModel().getCaseIdProperty().getValidationImpl().errorTextProperty().set(null);
               this.close(new Pair<>(true, result.getRight()));
            }
         });
      });
   }

   private StringBinding getDescriptionSplit(StringBinding sb, boolean isLeft) {
      return Bindings.createStringBinding(() -> this.subStringIfAny(sb, isLeft), sb);
   }

   private String subStringIfAny(StringBinding sb, boolean isLeft) {
      String[] s = sb.get().split("%s");
      return isLeft ? s[0] : s[s.length - 1];
   }

   public interface Provider {
      ServiceCaseDialogPopup get(String fileName, UseCase useCase, Consumer<Pair<Boolean, String>> consumer);
   }
}
