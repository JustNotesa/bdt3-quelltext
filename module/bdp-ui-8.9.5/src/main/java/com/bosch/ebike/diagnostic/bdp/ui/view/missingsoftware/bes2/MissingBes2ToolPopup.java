package com.bosch.ebike.diagnostic.bdp.ui.view.missingsoftware.bes2;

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
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MissingBes2ToolPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final Logger LOGGER = LoggerFactory.getLogger(MissingBes2ToolPopup.class);
   public static final String MISSING_BES2_TOOL_POPUP_ID = "missingBes2ToolPopup";
   public static final String BTN_OK = "btnOK";
   private static final PopupPriority popupPriority = PopupPriority.MISSING_BES2_TOOL;

   @Inject
   MissingBes2ToolPopup(BdPropertiesFactory propertiesFactory, BdFluentViewLoader loader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      MissingBes2ToolPopup.PopupTexts texts = propertiesFactory.createTextProperties(MissingBes2ToolPopup.PopupTexts.class);
      TxtProperties sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
      BdSimplePopupViewModel viewModel = this.getViewModel();
      viewModel.idProperty().set("missingBes2ToolPopup");
      viewModel.getIcons().add(BdIcon.MISSING_SOFTWARE);
      viewModel.iconColorProperty().set(BdColor.RED_TO_FUCHSIA);
      viewModel.titleTextProperty().bind(texts.missingSoftwareHead());
      viewModel.descriptionTextProperty().bind(texts.missingSoftwareBody());
      viewModel.addPrimaryButton(sharedTexts.ok(), () -> {
         LOGGER.info("'OK' button has been pressed!");
         this.close(null);
      }, "btnOK");
      viewModel.closeActionProperty().set(() -> this.close(null));
   }

   @Bundle(tag = "diagnostic", prefix = "MissingBes2Tool")
   public interface PopupTexts extends TextProperties {
      StringBinding missingSoftwareHead();

      StringBinding missingSoftwareBody();
   }

   public interface Provider {
      MissingBes2ToolPopup get();
   }
}
