package com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes2;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadArtifact;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data.BikeTransferDetail;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data.BikeTransferDetails;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import java.util.List;
import java.util.Map;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Bes2ApplicationsViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2ApplicationsViewModel.class);
   @InjectTexts
   private Bes2ApplicationsViewTexts viewTexts;
   @InjectTexts
   private Bes2ApplicationsTableTexts tableTexts;
   @InjectTexts
   private Bes2ApplicationsViewModel.Bes2BikeTransferViewTexts bes2BikeTransferViewTexts;
   @InjectTexts
   private Bes2ApplicationsViewModel.Bes2ApplicationTexts bes2ApplicationTexts;
   @Inject
   private Bes2ApplicationsModel model;
   @Inject
   private BdPopupProvider popupProvider;
   private BdButtonProperty btnTransferProperty = new BdButtonProperty();
   private ObjectProperty<Bes2DuApplication> applicationToInstallProperty = new SimpleObjectProperty<>();

   @Override
   public void init() {
      this.btnTransferProperty.labelTextProperty().bind(this.viewTexts.transfer());
      this.btnTransferProperty.setOnAction(event -> {
         if (this.model.getInstalledApplications().size() < 1) {
            LOGGER.error("Invalid installed applications");
         } else {
            Bes2DuApplication applicationToInstall = this.applicationToInstallProperty.get();
            Bes2DuApplication applicationToRemove = this.model.getInstalledApplications().stream().findFirst().orElse(null);
            if (applicationToRemove == null) {
               LOGGER.error("no installed application, what to do here?");
               return;
            }

            BdPopupControl<Boolean> popup = this.popupProvider.getBes2ApplicationTransferPopup(isConfirmed -> {
               if (Boolean.TRUE.equals(isConfirmed)) {
                  Map<SubscribableProgress, List<DownloadArtifact>> downloadProgressAndResult = this.model.downloadApplication(applicationToInstall);
                  BikeTransferDetails bikeTransferDetails = new BikeTransferDetails(this.bes2BikeTransferViewTexts.details());
                  bikeTransferDetails.details().add(new BikeTransferDetail(this.bes2ApplicationTexts.headingName(), applicationToInstall.getName()));
                  this.subscribeDownloadResult(downloadProgressAndResult, bikeTransferDetails);
               }
            }, applicationToInstall, applicationToRemove);
            popup.show();
         }
      });
   }

   private void subscribeDownloadResult(Map<SubscribableProgress, List<DownloadArtifact>> downloadProgressAndResult, BikeTransferDetails bikeTransferDetails) {
      SubscribableProgress progress = downloadProgressAndResult.entrySet().iterator().next().getKey();
      this.popupProvider.getFileDownloadPopup(progress).show();
      progress.subscribeAndReadCompleted(completed -> {
         if (Boolean.TRUE == completed && !progress.isAborted()) {
            LOGGER.info("BES2 application update - Download of resources completed");
            SubscribableProgress updateProgress = this.model.updateApplication(downloadProgressAndResult.get(progress));
            this.subscribeUpdateProgress(updateProgress, bikeTransferDetails);
         }
      });
      progress.subscribeAndReadAborted(error -> {
         if (error != null) {
            LOGGER.error("BES2 application update - Download of resources failed: {}", error);
         }
      });
   }

   private void subscribeUpdateProgress(SubscribableProgress progress, BikeTransferDetails bikeTransferDetails) {
      BdPopupControl<Void> bikeTransferPopup = this.popupProvider.getBes2BikeTransferPopup(progress, bikeTransferDetails);
      bikeTransferPopup.show();
      progress.subscribeAndReadCompleted(completed -> {
         if (Boolean.TRUE == completed && !progress.isAborted()) {
            LOGGER.info("BES2 application update - Update completed");
         }
      });
      progress.subscribeAndReadAborted(error -> {
         if (error != null) {
            LOGGER.error("BES2 application update - Update failed: {}", error);
         }
      });
   }

   @Override
   public void load() {
      this.model.startSubscriptions();
   }

   @Override
   public void unload() {
      this.model.stopSubscriptions();
   }

   public StringBinding headingTextProperty() {
      return this.viewTexts.heading();
   }

   public StringBinding infoTextProperty() {
      return this.viewTexts.info();
   }

   public StringBinding installedApplicationHeadingTextProperty() {
      return this.viewTexts.installedApplication();
   }

   public StringBinding availableApplicationsHeadingTextProperty() {
      return this.viewTexts.availableApplications();
   }

   public BdButtonProperty btnTransferProperty() {
      return this.btnTransferProperty;
   }

   public Bes2ApplicationsTableTexts getTableTexts() {
      return this.tableTexts;
   }

   public ObservableList<Bes2DuApplication> installedApplications() {
      return this.model.getInstalledApplications();
   }

   public ObservableList<Bes2DuApplication> availableApplications() {
      return this.model.getAvailableApplications();
   }

   public ObjectProperty<Bes2DuApplication> applicationToInstallProperty() {
      return this.applicationToInstallProperty;
   }

   @Bundle(tag = "diagnostic", prefix = "Bes2ApplicationsTable")
   interface Bes2ApplicationTexts extends TextProperties {
      StringBinding headingName();
   }

   @Bundle(tag = "diagnostic", prefix = "BikeTransferView")
   interface Bes2BikeTransferViewTexts extends TextProperties {
      StringBinding details();
   }
}
