package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;

public class AssistanceInfoPopupTemplate {
   public static final String BTN_OK = "-BtnOk";
   private final BdPropertiesFactory propertiesFactory;
   private final TxtProperties sharedTexts;
   private final AssistanceInfoPopupTemplate.ComponentTileAssistanceInfoPopupTexts componentTileAssistanceInfoPopupTexts;

   @Inject
   public AssistanceInfoPopupTemplate(BdPropertiesFactory propertiesFactory) {
      this.propertiesFactory = propertiesFactory;
      this.sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
      this.componentTileAssistanceInfoPopupTexts = propertiesFactory.createTextProperties(
         AssistanceInfoPopupTemplate.ComponentTileAssistanceInfoPopupTexts.class
      );
   }

   public <T extends AssistanceInfoPopupTemplate.AssistanceInfoPopupTexts> void doPopup(
      BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> popup, Class<T> popupTextsClass
   ) {
      T assistanceInfoPopupTexts = (T)this.propertiesFactory.createTextProperties(popupTextsClass);
      String id = popup.getClass().getSimpleName();
      popup.getView().setId(id);
      BdSimplePopupViewModel viewModel = popup.getViewModel();
      viewModel.getIcons().add(BdIcon.QUESTION_FRAME);
      viewModel.titleTextProperty().bind(this.componentTileAssistanceInfoPopupTexts.assistance());
      viewModel.descriptionTextProperty().bind(assistanceInfoPopupTexts.description());
      viewModel.addPrimaryButton(this.sharedTexts.ok(), () -> popup.close(null), id + "-BtnOk");
   }

   public interface AssistanceInfoPopupTexts extends TextProperties {
      StringBinding description();
   }

   @Bundle(tag = "diagnostic", prefix = "ComponentTile")
   public interface ComponentTileAssistanceInfoPopupTexts extends TextProperties {
      StringBinding assistance();
   }
}
