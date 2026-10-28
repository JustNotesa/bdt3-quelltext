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
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;

public class DbMigrationCompletePopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String DATABASE_MIGRATION_COMPLETE_POPUP_ID = "databaseMigrationCompleteView";
   public static final String BTN_OK = "btnOk";
   private static final PopupPriority popupPriority = PopupPriority.MIGRATION_COMPLETE;

   @Inject
   public DbMigrationCompletePopup(BdFluentViewLoader loader, BdPropertiesFactory propertiesFactory, SharedProperties sharedProperties) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      DbMigrationCompletePopup.DatabaseMigrationTexts databaseMigrationTexts = propertiesFactory.createTextProperties(
         DbMigrationCompletePopup.DatabaseMigrationTexts.class
      );
      BdSimplePopupViewModel vm = this.getViewModel();
      this.getView().setId("databaseMigrationCompleteView");
      vm.getIcons().add(BdIcon.ALERT_SUCCESS_FILLED);
      vm.iconColorProperty().set(BdColor.OK);
      vm.addPrimaryButton(sharedProperties.getTextProperty().ok(), () -> this.close(null), "btnOk");
      vm.descriptionTextProperty().bind(databaseMigrationTexts.migrationComplete());
   }

   @Bundle(tag = "diagnostic", prefix = "DatabaseMigration")
   public interface DatabaseMigrationTexts extends TextProperties {
      StringBinding migrationComplete();
   }

   public interface Provider {
      DbMigrationCompletePopup get();
   }
}
