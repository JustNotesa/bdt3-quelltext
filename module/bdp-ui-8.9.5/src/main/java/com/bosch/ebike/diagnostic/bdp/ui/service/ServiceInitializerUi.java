package com.bosch.ebike.diagnostic.bdp.ui.service;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.Migrate;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.InitializationErrors;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import javafx.beans.binding.StringBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ServiceInitializerUi {
   private final Settings settings;
   private final BdPopupProvider popupProvider;
   private final ServiceInitializerUi.DatabaseMigrationTexts dbMigrationTexts;
   private final UiParticipantMixin uiParticipantMixin;
   private static final Database ADDRESS_BOOK_DATABASE = Database.INSTANCE;
   private static final Logger LOGGER = LoggerFactory.getLogger(ServiceInitializerUi.class);

   @Inject
   public ServiceInitializerUi(UiParticipantMixin uiParticipantMixin, BdPropertiesFactory propertiesFactory, BdPopupProvider popupProvider, Settings settings) {
      this.popupProvider = popupProvider;
      this.uiParticipantMixin = uiParticipantMixin;
      this.settings = settings;
      this.dbMigrationTexts = propertiesFactory.createTextProperties(ServiceInitializerUi.DatabaseMigrationTexts.class);
   }

   public void checkForInitializationErrors(List<IService> initializedServices, List<AddressBook> initializedParticipants) {
      LOGGER.debug("Check for service initialization errors");
      initializedServices.stream().filter(Objects::nonNull).forEach(this::checkForInitializationErrors);
      initializedParticipants.stream().filter(Objects::nonNull).forEach(this::checkForInitializationErrors);
   }

   private void checkForInitializationErrors(IService base) {
      List<ErrorResult> errors = base.getInitializationErrors().getValue();
      if (errors == null) {
         errors = List.of();
      }

      errors.forEach(e -> this.showGeneralErrorMessage(base, e));
   }

   private void checkForInitializationErrors(AddressBook base) {
      List<ErrorResult> errors = this.uiParticipantMixin.getBus().read(new InitializationErrors(base));
      if (errors == null) {
         errors = List.of();
      }

      errors.forEach(e -> this.showErrorMessage(base, e));
   }

   private void showErrorMessage(AddressBook addressBook, ErrorResult e) {
      if (addressBook == ADDRESS_BOOK_DATABASE) {
         this.uiParticipantMixin.subscribeToDataPointAndReadFromUi(CurrentRole.INSTANCE, roleType -> {
            if (roleType.isDongle()) {
               this.uiParticipantMixin.unsubscribeAllFromDataPoint(CurrentRole.INSTANCE);
               this.showDbErrorMessage(e);
            }
         });
      } else {
         this.showGeneralErrorMessage(addressBook, e);
      }
   }

   private void showDbErrorMessage(ErrorResult e) {
      Boolean isUseOwnDbServer = this.settings.get(Setting.DatabaseUseOwnServer);
      String dbPath;
      if (isUseOwnDbServer) {
         String path = this.settings.get(Setting.DatabaseUrl);
         dbPath = "\"" + (path == null ? "-" : path) + "\"";
      } else {
         Path path = this.settings.get(Setting.DatabasePath);
         dbPath = "\"" + (path == null ? "-" : path) + "\"";
      }

      BdPopupControl<Void> popup;
      if (e == Errors.getMigrationNeeded()) {
         popup = this.popupProvider.getMigrationNeeded(this::doMigrate, dbPath);
      } else if (e == Errors.getBdpUpgradeNeeded()) {
         popup = this.popupProvider.getBdpUpgradeNeeded(e);
      } else {
         popup = this.popupProvider.getServiceInitializationDbError(dbPath, e);
      }

      popup.show();
   }

   private void showGeneralErrorMessage(Object serviceOrAddressBook, ErrorResult e) {
      BdPopupControl<Void> popup = this.popupProvider.getServiceInitializationGeneralError(serviceOrAddressBook.getClass().getSimpleName(), e);
      popup.show();
   }

   protected void doMigrate() {
      SubscribableProgress progress = SubscribableProgress.fromEitherFuture(this.uiParticipantMixin.getBus().rpcAsync(Migrate.INSTANCE));
      BdPopupControl<Void> progressPopup = this.popupProvider.getMigrationProgressSpinner(new ProgressSpinnerTexts() {
         @Override
         public StringBinding header() {
            return ServiceInitializerUi.this.dbMigrationTexts.migrationInProgressHeader();
         }

         @Override
         public StringBinding progress() {
            return ServiceInitializerUi.this.dbMigrationTexts.migrationInProgressBody();
         }
      }, progress);
      progressPopup.show();
      progress.subscribeAndReadCompleted(completed -> {
         if (Boolean.TRUE.equals(completed)) {
            BdPopupControl<Void> popup = this.popupProvider.getMigrationComplete();
            popup.show();
         }
      });
      progress.subscribeAndReadAborted(error -> {
         if (error != null) {
            BdPopupControl<Void> popup = this.popupProvider.getMigrationFailed(error);
            popup.show();
         }
      });
   }

   @Bundle(tag = "diagnostic", prefix = "DatabaseMigration")
   public interface DatabaseMigrationTexts extends TextProperties {
      StringBinding migrationInProgressHeader();

      StringBinding migrationInProgressBody();
   }
}
