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
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Arrays;
import java.util.function.Supplier;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;

public class DbMigrationFailedPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String DATABASE_MIGRATION_FAILED_POPUP_ID = "databaseMigrationFailedPopup";
   public static final String BTN_OK = "btnOk";
   private static final PopupPriority popupPriority = PopupPriority.MIGRAITON_FAILED;

   @Inject
   public DbMigrationFailedPopup(
      @Assisted ErrorResult error, BdFluentViewLoader loader, BdPropertiesFactory propertiesFactory, SharedProperties sharedProperties
   ) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      DbMigrationFailedPopup.DatabaseMigrationTexts databaseMigrationTexts = propertiesFactory.createTextProperties(
         DbMigrationFailedPopup.DatabaseMigrationTexts.class
      );
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.idProperty().set("databaseMigrationFailedPopup");
      vm.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      vm.iconColorProperty().set(BdColor.ERROR);
      vm.addPrimaryButton(sharedProperties.getTextProperty().ok(), () -> this.close(null), "btnOk");
      this.bindTextFormatted(vm.descriptionTextProperty(), databaseMigrationTexts.migrationFailed()::get, new SimpleStringProperty(error.toString()));
   }

   private void bindTextFormatted(StringProperty stringProperty, Supplier<String> formatSupplier, ObservableValue<?>... dependencies) {
      stringProperty.bind(
         Bindings.createStringBinding(
            () -> String.format(formatSupplier.get(), Arrays.stream(dependencies).map(ObservableValue::getValue).toArray()), dependencies
         )
      );
   }

   @Bundle(tag = "diagnostic", prefix = "DatabaseMigration")
   public interface DatabaseMigrationTexts extends TextProperties {
      StringBinding migrationFailed();
   }

   public interface Provider {
      DbMigrationFailedPopup get(ErrorResult error);
   }
}
