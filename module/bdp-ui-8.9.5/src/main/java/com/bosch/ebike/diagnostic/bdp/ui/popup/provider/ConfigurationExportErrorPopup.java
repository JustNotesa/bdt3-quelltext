package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;

public class ConfigurationExportErrorPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   public static final String CONFIGURATION_EXPORT_ERROR_POPUP_ID = "configurationExportErrorPopup";
   private static final PopupPriority popupPriority = PopupPriority.CONFIGURATION_EXPORT_ERROR;

   @Inject
   ConfigurationExportErrorPopup(
      @Assisted Consumer<Boolean> consumer,
      @Assisted StringBinding heading,
      @Assisted StringExpression description,
      BdPropertiesFactory propertiesFactory,
      BdFluentViewLoader viewLoader
   ) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getViewModel().idProperty().set("configurationExportErrorPopup");
      TxtProperties sharedProperties = propertiesFactory.createTextProperties(TxtProperties.class);
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.addPrimaryButton(sharedProperties.ok(), () -> this.close(null), "btnOk");
      vm.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      vm.iconColorProperty().set(BdColor.ERROR);
      vm.titleTextProperty().bind(heading);
      vm.descriptionTextProperty().bind(description);
   }

   public interface Provider {
      ConfigurationExportErrorPopup get(Consumer<Boolean> consumer, StringBinding heading, StringExpression description);
   }
}
