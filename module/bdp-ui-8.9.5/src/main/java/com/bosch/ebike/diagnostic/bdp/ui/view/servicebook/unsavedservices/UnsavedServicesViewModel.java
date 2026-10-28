package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices;

import com.bosch.ebike.diagnostic.base.ui.control.badge.BdBadgeProperty;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.DataPoints.UnsavedEntriesOfCurrentBike;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Methods.UploadEntriesToCloud;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.ServiceBookRequestPopupHandler;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UnsavedServicesViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(UnsavedServicesViewModel.class);
   protected UiParticipantMixin mixin;
   protected UnsavedServicesPopupManager popupManager;
   protected ServiceBookRequestPopupHandler requestHandler;
   protected UnsavedServicesViewTextProperties textProperties;
   protected BdBadgeProperty badgeProperty = new BdBadgeProperty();
   protected StringProperty enterFailedReasonText = new SimpleStringProperty();
   protected BdButtonProperty enterServicesButtonProperty = new BdButtonProperty();
   protected BdButtonProperty discardServicesButtonProperty = new BdButtonProperty();
   protected ObservableList<ServiceBookEntry> unsavedServiceBookItems = FXCollections.observableArrayList();
   protected ObservableList<ServiceBookEntry> selectedServiceBookItems = FXCollections.observableArrayList();

   public ReadOnlyStringProperty enterFailedReasonText() {
      return this.enterFailedReasonText;
   }

   public UnsavedServicesViewTextProperties textProperties() {
      return this.textProperties;
   }

   public BdBadgeProperty badgeProperty() {
      return this.badgeProperty;
   }

   public BdButtonProperty enterServicesButtonProperty() {
      return this.enterServicesButtonProperty;
   }

   public BdButtonProperty discardServicesButtonProperty() {
      return this.discardServicesButtonProperty;
   }

   public ObservableList<ServiceBookEntry> unsavedServiceBookItems() {
      return this.unsavedServiceBookItems;
   }

   public ObservableList<ServiceBookEntry> selectedServiceBookItems() {
      return this.selectedServiceBookItems;
   }

   @Inject
   public UnsavedServicesViewModel(
      UiParticipantMixin mixin, UnsavedServicesPopupManager popupManager, ServiceBookRequestPopupHandler requestHandler, BdPropertiesFactory propertiesFactory
   ) {
      this.mixin = mixin;
      this.popupManager = popupManager;
      this.requestHandler = requestHandler;
      this.textProperties = propertiesFactory.createTextProperties(UnsavedServicesViewTextProperties.class);
      this.configureEnterServicesButton(this.enterServicesButtonProperty);
      this.configureDiscardServicesButton(this.discardServicesButtonProperty);
      mixin.subscribeToDataPointAndReadFromUi(UnsavedEntriesOfCurrentBike.INSTANCE, unsavedEntries -> {
         int numberOfUnsavedEntries = unsavedEntries != null ? unsavedEntries.size() : 0;
         if (unsavedEntries != null) {
            this.unsavedServiceBookItems.setAll(unsavedEntries);
         } else {
            this.unsavedServiceBookItems.clear();
         }

         this.badgeProperty.setBadgeCounter(numberOfUnsavedEntries);
      });
   }

   @Override
   public void unload() {
      this.popupManager.stopSubscriptions();
   }

   protected void configureEnterServicesButton(BdButtonProperty property) {
      property.labelTextProperty().bind(this.textProperties.enterServices());
      property.setOnAction(
         event -> {
            LOGGER.info("Entering service entries");
            this.mixin
               .getBus()
               .rpcSync(UploadEntriesToCloud.INSTANCE, this.selectedServiceBookItems)
               .observeLeft(this.requestHandler::onRequestFailure)
               .handleRight(this.requestHandler::onRequestSuccess);
         }
      );
      property.setType(ButtonType.PRIMARY);
      Runnable disableIfNoItems = () -> property.setDisable(this.selectedServiceBookItems.isEmpty());
      ListenerHandle.createReadableFor(this.selectedServiceBookItems, disableIfNoItems).readAndSubscribe();
   }

   protected void configureDiscardServicesButton(BdButtonProperty property) {
      property.labelTextProperty().bind(this.textProperties.discardServices());
      property.setOnAction(event -> this.popupManager.showDiscardServicesPopup(this.selectedServiceBookItems));
      property.setType(ButtonType.SECONDARY);
      Runnable disableIfNoItems = () -> property.setDisable(this.selectedServiceBookItems.isEmpty());
      ListenerHandle.createReadableFor(this.selectedServiceBookItems, disableIfNoItems).readAndSubscribe();
   }

   @Bundle(tag = "diagnostic", prefix = "ServiceBookProgress")
   public interface ProgressPopupTextProperties extends TextProperties {
      StringBinding title();

      StringBinding progress();
   }
}
