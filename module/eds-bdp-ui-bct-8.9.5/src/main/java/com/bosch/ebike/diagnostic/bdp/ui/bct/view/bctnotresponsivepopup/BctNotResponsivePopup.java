package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctnotresponsivepopup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.StringBinding;

public class BctNotResponsivePopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String BCT_NOT_RESPONSIVE_POPUP_ID = "bctNotResponsivePopup";
   private static final PopupPriority popupPriority = PopupPriority.BCT_NOT_RESPONSIVE;
   private final BctOverviewTexts bctOverviewTexts;
   private final BctNotResponsiveId bctNotResponsiveId;

   @Inject
   public BctNotResponsivePopup(@Assisted BctNotResponsiveId bctNotResponsiveId, BdFluentViewLoader viewLoader, BdPropertiesFactory propertiesFactory) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.bctOverviewTexts = propertiesFactory.createTextProperties(BctOverviewTexts.class);
      this.bctNotResponsiveId = bctNotResponsiveId;
   }

   public void init() {
      this.getView().setId(this.bctNotResponsiveId.getId());
      BdSimplePopupViewModel viewModel = this.getViewModel();
      viewModel.idProperty().set(this.bctNotResponsiveId.getId());
      viewModel.titleTextProperty().bind(this.bctOverviewTexts.bctNotResponsiveTitle());
      viewModel.descriptionTextProperty().bind(this.getDescription());
      viewModel.getIcons().add(BdIcon.ALERT_WARNING);
      viewModel.iconColorProperty().set(BdColor.RED);
   }

   private StringBinding getDescription() {
      StringBinding description = this.bctOverviewTexts.bctNotResponsiveDescription();
      switch (this.bctNotResponsiveId) {
         case GENERAL:
            description = this.bctOverviewTexts.bctNotResponsiveDescription();
            break;
         case EOL_MODE:
            description = this.bctOverviewTexts.bctEolModeMessage();
            break;
         case MEMORY_FAULT:
            description = this.bctOverviewTexts.bctMemoryFaultMessage();
            break;
         case WATCHDOG_RESET:
            description = this.bctOverviewTexts.bctWatchdogResetMessage();
      }

      return description;
   }

   public interface Provider {
      BctNotResponsivePopup get(BctNotResponsiveId bctNotResponsiveId);
   }
}
