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
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;

public class ResetRideStatisticsPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   public static final String RESET_RIDE_STATISTICS_POPUP_ID = "resetRideStatisticsPopup";
   private static final PopupPriority popupPriority = PopupPriority.RESET_RIDE_STATISTICS;

   @Inject
   ResetRideStatisticsPopup(@Assisted Consumer<Boolean> consumer, BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getViewModel().idProperty().set("resetRideStatisticsPopup");
      TxtProperties sharedProperties = propertiesFactory.createTextProperties(TxtProperties.class);
      ResetRideStatisticsPopup.DiagnosticOverviewTexts diagtextProperties = propertiesFactory.createTextProperties(
         ResetRideStatisticsPopup.DiagnosticOverviewTexts.class
      );
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.titleTextProperty().bind(diagtextProperties.txtResetRideStatisticsConfirmationTitle());
      vm.descriptionTextProperty().bind(diagtextProperties.txtResetRideStatisticsConfirmationDescription());
      vm.iconColorProperty().set(BdColor.LIGHT_BLUE);
      vm.getIcons().add(BdIcon.RESET);
      vm.addSecondaryButton(sharedProperties.yes(), () -> this.close(false), "btnYes");
      vm.addPrimaryButton(sharedProperties.cancel(), () -> this.close(true), "btnCancel");
   }

   @Bundle(tag = "diagnostic", prefix = "DiagnosticOverviewViewModel")
   public interface DiagnosticOverviewTexts extends TextProperties {
      StringBinding txtResetRideStatisticsConfirmationTitle();

      StringBinding txtResetRideStatisticsConfirmationDescription();
   }

   public interface Provider {
      ResetRideStatisticsPopup get(Consumer<Boolean> consumer);
   }
}
