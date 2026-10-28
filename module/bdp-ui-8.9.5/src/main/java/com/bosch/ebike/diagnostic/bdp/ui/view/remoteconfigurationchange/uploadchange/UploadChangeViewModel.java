package com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.uploadchange;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.popups.biketransfer.BikeConfigurationTransferViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.popups.biketransfer.BikeTransferTexts;
import java.util.List;
import javafx.beans.binding.StringBinding;
import javafx.collections.FXCollections;
import javax.inject.Inject;

public class UploadChangeViewModel implements BdViewModel {
   private UploadChangeViewTexts textProperties;
   private BikeConfigurationTransferViewModel bikeConfigurationTransferViewModel;

   @Inject
   public UploadChangeViewModel(BdPropertiesFactory propertiesFactory, BikeConfigurationTransferViewModel bikeConfigurationTransferViewModel) {
      this.textProperties = propertiesFactory.createTextProperties(UploadChangeViewTexts.class);
      this.bikeConfigurationTransferViewModel = bikeConfigurationTransferViewModel;
      final BikeTransferTexts bikeTransferViewTextsDelegate = propertiesFactory.createTextProperties(BikeTransferTexts.class);
      bikeConfigurationTransferViewModel.setProperties(new BikeTransferTexts() {
         @Override
         public StringBinding transferFailed() {
            return UploadChangeViewModel.this.textProperties.uploadFailed();
         }

         @Override
         public StringBinding closeWindow() {
            return bikeTransferViewTextsDelegate.closeWindow();
         }

         @Override
         public StringBinding transferToBike() {
            return bikeTransferViewTextsDelegate.transferToBike();
         }

         @Override
         public StringBinding startTransferToBike() {
            return bikeTransferViewTextsDelegate.startTransferToBike();
         }

         @Override
         public StringBinding transferSuccessful() {
            return UploadChangeViewModel.this.textProperties.uploadSuccessful();
         }

         @Override
         public StringBinding doNotDisconnectBike() {
            return UploadChangeViewModel.this.textProperties.uploading();
         }

         @Override
         public StringBinding configChanges() {
            return bikeTransferViewTextsDelegate.configChanges();
         }
      });
   }

   public void setCloseHandler(Runnable closeAction) {
      this.bikeConfigurationTransferViewModel.onCloseHandlerProperty().set(closeAction);
      this.bikeConfigurationTransferViewModel.onCancelHandlerProperty().set(closeAction);
   }

   public void setBdDetailChangedList(List<DataComparer.BdDetailChanged<?>> configurationChangeList) {
      this.bikeConfigurationTransferViewModel.setBdDetailsChangedList(FXCollections.observableArrayList(configurationChangeList));
   }

   public BikeConfigurationTransferViewModel getBikeConfigurationTransferViewModel() {
      return this.bikeConfigurationTransferViewModel;
   }

   public StringBinding getHeadingText() {
      return this.textProperties.heading();
   }
}
