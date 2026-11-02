package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;

public class ModuleErrorPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.MODULE_ERROR;

   @Inject
   ModuleErrorPopup(@Assisted String id, @Assisted StringBinding errorText, SharedProperties sharedProperties, BdFluentViewLoader loader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      BdSimplePopupViewModel viewModel = this.getViewModel();
      viewModel.idProperty().set(id);
      viewModel.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      viewModel.iconColorProperty().set(BdColor.ERROR);
      viewModel.descriptionTextProperty().bind(errorText);
      viewModel.addPrimaryButton(sharedProperties.getTextProperty().ok(), null, "btnOk", () -> this.close(null));
   }

   public interface Provider {
      ModuleErrorPopup get(String id, StringBinding errorText);
   }
}
