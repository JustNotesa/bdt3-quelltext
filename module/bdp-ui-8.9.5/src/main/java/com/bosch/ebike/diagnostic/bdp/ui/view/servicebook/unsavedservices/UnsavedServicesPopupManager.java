package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices;

import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Methods.UploadEntriesToCloud;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PdfPrinter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.util.BdDesktop;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.ServiceBookEntryJsonReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.ServiceBookRequestPopupHandler;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UnsavedServicesPopupManager {
   private static final Logger LOGGER = LoggerFactory.getLogger(UnsavedServicesPopupManager.class);
   protected UiParticipantMixin mixin;
   protected UnsavedServicesPopupProvider popupProvider;
   protected final ServiceBookRequestPopupHandler serviceBookRequestHandler;
   protected final ServiceBookEntryJsonReportGenerator reportGenerator;
   protected final PdfPrinter pdfPrinter;
   protected final BdDesktop desktop;
   protected final UnsavedServiceEntriesManager unsavedServiceEntriesManager;
   private UnsavedServicesPopupManagerModel popupManagerModel;
   protected ObservableList<ServiceBookEntry> unsavedServiceBookItemsOfCurrentBike = FXCollections.observableArrayList();
   protected ObservableList<ServiceBookEntry> unsavedServiceBookItemsOfLastMissingBike = FXCollections.observableArrayList();
   private static final String TEMP_REPORT_PDF_FILE_NAME = "serviceBookEntry-temp-report";
   private static final String TEMP_REPORT_PDF_FILE_SUFFIX = ".pdf";

   @Inject
   public UnsavedServicesPopupManager(
      UiParticipantMixin mixin,
      UnsavedServicesPopupProvider popupProvider,
      ServiceBookRequestPopupHandler serviceBookRequestHandler,
      ServiceBookEntryJsonReportGenerator reportGenerator,
      PdfPrinter pdfPrinter,
      BdDesktop desktop,
      UnsavedServiceEntriesManager unsavedServiceEntriesManager,
      UnsavedServicesPopupManagerModel popupManagerModel
   ) {
      this.mixin = mixin;
      this.popupProvider = popupProvider;
      this.serviceBookRequestHandler = serviceBookRequestHandler;
      this.reportGenerator = reportGenerator;
      this.pdfPrinter = pdfPrinter;
      this.desktop = desktop;
      this.unsavedServiceEntriesManager = unsavedServiceEntriesManager;
      this.popupManagerModel = popupManagerModel;
      popupManagerModel.startSubscriptions();
      ListenerHandle.<List<ServiceBookEntry>>createReadableFor(popupManagerModel.getUnsavedEntriesOfCurrentBikeProperty(), unsavedEntries -> {
         if (unsavedEntries != null) {
            this.unsavedServiceBookItemsOfCurrentBike.setAll(unsavedEntries);
         } else {
            this.unsavedServiceBookItemsOfCurrentBike.clear();
         }
      }).readAndSubscribe();
      ListenerHandle.<List<ServiceBookEntry>>createReadableFor(popupManagerModel.getUnsavedEntriesOfLastMissingBikeProperty(), unsavedEntries -> {
         if (unsavedEntries != null) {
            this.unsavedServiceBookItemsOfLastMissingBike.setAll(unsavedEntries);
            this.completeUnsavedServicesOfLastMissingBike(null, null);
         } else {
            this.unsavedServiceBookItemsOfLastMissingBike.clear();
         }
      }).readAndSubscribe();
   }

   public void stopSubscriptions() {
      this.popupManagerModel.stopSubscriptions();
   }

   public boolean showUnsavedServices() {
      RoleType role = this.popupManagerModel.currentRoleProperty().get();
      return (role == null || role.isIbd())
         && !this.popupProvider.getUnsavedServicesPopupIsShowing()
         && !this.popupManagerModel.getNoConnectionSinceLastBikeUpdateProperty().get();
   }

   public void completeUnsavedServicesOfLastMissingBike(Runnable onCancel, Runnable onCompleted) {
      Runnable saveOnCompleted = onCompleted != null ? onCompleted : () -> {};
      Boolean hasUnsavedItemsOfLastMissingBike = this.unsavedServiceBookItemsOfLastMissingBike.size() > 0 ? Boolean.TRUE : Boolean.FALSE;
      boolean showUnsavedServices = this.showUnsavedServices();
      if (hasUnsavedItemsOfLastMissingBike && showUnsavedServices) {
         boolean consentWasConfirmed = false;
         Boolean hasIdConflict = this.unsavedServiceEntriesManager.hasIdConflict();
         this.popupProvider
            .showUnsavedServicesPopup(
               this.unsavedServiceBookItemsOfLastMissingBike,
               consentWasConfirmed,
               hasIdConflict,
               this::showPdfActionSupplier,
               this.unsavedServiceEntriesManager::discardUnsavedServiceEntries,
               this::enterServices,
               onCancel,
               saveOnCompleted
            );
      } else {
         saveOnCompleted.run();
      }
   }

   public void completeUnsavedServicesOfCurrentBike(Runnable onCancel, Runnable onCompleted) {
      Runnable saveOnCompleted = onCompleted != null ? onCompleted : () -> {};
      Boolean hasUnsavedItemsOfCurrentBike = this.unsavedServiceBookItemsOfCurrentBike.size() > 0 ? Boolean.TRUE : Boolean.FALSE;
      boolean showUnsavedServices = this.showUnsavedServices();
      if (hasUnsavedItemsOfCurrentBike && showUnsavedServices) {
         Boolean consentWasConfirmed = this.unsavedServiceEntriesManager.getConsentWasConfirmed();
         Boolean hasIdConflict = this.unsavedServiceEntriesManager.hasIdConflict();
         this.popupProvider
            .showUnsavedServicesPopup(
               this.unsavedServiceBookItemsOfCurrentBike,
               consentWasConfirmed,
               hasIdConflict,
               this::showPdfActionSupplier,
               this.unsavedServiceEntriesManager::discardUnsavedServiceEntries,
               this::enterServices,
               onCancel,
               saveOnCompleted
            );
      } else {
         saveOnCompleted.run();
      }
   }

   public void showDiscardServicesPopup(List<ServiceBookEntry> itemsToDiscard) {
      this.popupProvider.showDiscardServicesPopup(() -> this.unsavedServiceEntriesManager.discardUnsavedServiceEntries(itemsToDiscard));
   }

   protected Runnable showPdfActionSupplier(ServiceBookEntry entry) {
      return entry != null ? () -> {
         String reportJson = this.reportGenerator.generateJson(entry);
         this.createTempPdf(reportJson);
      } : null;
   }

   private void createTempPdf(String reportJson) {
      try {
         File tmpFilePath = FileTools.createTempFileAndSetDeleteOnExit("serviceBookEntry-temp-report", ".pdf");
         CompletableFuture<Either<ErrorResult, Path>> printJob = this.pdfPrinter.renderPdf(tmpFilePath.toPath(), reportJson);
         printJob.whenComplete((r, t) -> {
            if (t != null) {
               LOGGER.error("Couldn't create tmp file at {}", tmpFilePath);
            } else {
               try {
                  this.desktop.open(String.valueOf(tmpFilePath));
               } catch (IOException ex) {
                  LOGGER.error("Couldn't open temp file.", ex);
               }
            }
         });
      } catch (IOException e) {
         LOGGER.error("Could not create PDF: {}", e.getMessage(), e);
      }
   }

   protected void enterServices(List<ServiceBookEntry> servicesToBeSaved) {
      LOGGER.info("Entering service entries");
      this.mixin
         .getBus()
         .rpcSync(UploadEntriesToCloud.INSTANCE, servicesToBeSaved)
         .observeLeft(this.serviceBookRequestHandler::onRequestFailure)
         .handleRight(this.serviceBookRequestHandler::onRequestSuccess);
   }
}
