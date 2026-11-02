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
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;

public class ServiceBookErrorPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String SERVICE_BOOK_ERROR_POPUP_ID = "serviceBookErrorPopup";
   private static final PopupPriority popupPriority = PopupPriority.SERVICE_BOOK_ERROR;

   @Inject
   ServiceBookErrorPopup(@Assisted Consumer<Void> consumer, BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      ServiceBookErrorPopup.PopupTexts popupText = propertiesFactory.createTextProperties(ServiceBookErrorPopup.PopupTexts.class);
      BdSimplePopupViewModel viewModel = this.getViewModel();
      viewModel.idProperty().set("serviceBookErrorPopup");
      viewModel.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      viewModel.iconColorProperty().set(BdColor.ERROR);
      viewModel.titleTextProperty().bind(popupText.title());
      viewModel.descriptionTextProperty().bind(popupText.description());
      viewModel.addPrimaryButton(popupText.ok(), () -> this.close(null), "btnOk");
   }

   @Bundle(tag = "diagnostic", prefix = "ServiceBookErrorPopup")
   public interface PopupTexts extends TextProperties {
      StringBinding title();

      StringBinding description();

      StringBinding ok();
   }

   public interface Provider {
      ServiceBookErrorPopup get(Consumer<Void> consumer);
   }
}
