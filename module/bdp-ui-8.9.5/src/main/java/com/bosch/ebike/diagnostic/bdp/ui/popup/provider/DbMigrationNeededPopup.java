package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Arrays;
import java.util.function.Supplier;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;

public class DbMigrationNeededPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String DATABASE_MIGRATION_NEEDED_POPUP_ID = "databaseMigrationNeededPopup";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String BTN_START = "btnStart";
   private static final PopupPriority popupPriority = PopupPriority.MIGRATION_REQUIRED;

   @Inject
   public DbMigrationNeededPopup(
      @Assisted Runnable migrateAction,
      @Assisted String dbPath,
      BdFluentViewLoader loader,
      BdPropertiesFactory propertiesFactory,
      SharedProperties sharedProperties
   ) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      DbMigrationNeededPopup.DatabaseMigrationTexts databaseMigrationTexts = propertiesFactory.createTextProperties(
         DbMigrationNeededPopup.DatabaseMigrationTexts.class
      );
      BdSimplePopupViewModel vm = this.getViewModel();
      this.getView().setId("databaseMigrationNeededPopup");
      vm.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
      vm.addSecondaryButton(sharedProperties.getTextProperty().cancel(), () -> this.close(null), "btnCancel");
      vm.addPrimaryButton(databaseMigrationTexts.startMigrationDb(), () -> {
         this.close(null);
         migrateAction.run();
      }, "btnStart");
      this.bindTextFormatted(vm.descriptionTextProperty(), databaseMigrationTexts.migrationNeededDb()::get, new SimpleStringProperty(dbPath));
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
      StringBinding migrationNeededDb();

      StringBinding startMigrationDb();
   }

   public interface Provider {
      DbMigrationNeededPopup get(Runnable migrateAction, String dbPath);
   }
}
