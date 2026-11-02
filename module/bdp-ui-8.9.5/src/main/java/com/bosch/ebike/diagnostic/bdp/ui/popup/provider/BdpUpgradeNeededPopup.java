package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.util.ApplicationUtils;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.StringBinding;

public class BdpUpgradeNeededPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String BDP_UPGRADE_NEEDED_VIEW = "bdpUpgradeNeededView";
   public static final String BTN_QUIT = "btnQuit";
   public static final String BTN_CANCEL = "btnCancel";
   private static final PopupPriority popupPriority = PopupPriority.DB_SERVICE_INIT_ERROR;

   @Inject
   public BdpUpgradeNeededPopup(
      @Assisted ErrorResult error, BdFluentViewLoader loader, BdPropertiesFactory propertiesFactory, SharedProperties sharedProperties
   ) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      BdpUpgradeNeededPopup.BdpUpgradeNeededTexts texts = propertiesFactory.createTextProperties(BdpUpgradeNeededPopup.BdpUpgradeNeededTexts.class);
      BdSimplePopupViewModel vm = this.getViewModel();
      this.getView().setId("bdpUpgradeNeededView");
      vm.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
      vm.titleTextProperty().bind(texts.header());
      vm.descriptionTextProperty().bind(texts.message());
      vm.addSecondaryButton(texts.cancel(), () -> this.close(null), "btnCancel");
      vm.addPrimaryButton(texts.closeProgram(), () -> {
         this.close(null);
         ApplicationUtils.shutdownApplication(-1);
      }, "btnQuit");
   }

   @Bundle(tag = "diagnostic", prefix = "BdpUpgradeNeeded")
   public interface BdpUpgradeNeededTexts extends TextProperties {
      StringBinding header();

      StringBinding message();

      @Key(tag = "shared", prefix = "SharedProperties")
      StringBinding cancel();

      @Key(tag = "shared", prefix = "SharedProperties")
      StringBinding closeProgram();
   }

   public interface Provider {
      BdpUpgradeNeededPopup get(ErrorResult error);
   }
}
