package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.LoadingState;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBike;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBikeLoadingState;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Methods.DeleteAllEntriesOfCurrentBikeFromCloud;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.ServiceBookRequestPopupHandler;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import java.util.List;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SavedServicesViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(SavedServicesViewModel.class);
   protected final UiParticipantMixin mixin;
   protected final SavedServicesPopupProvider popupProvider;
   protected final SavedServicesViewTextProperties textProperties;
   protected final BdButtonProperty deleteAllServicesButtonProperty = new BdButtonProperty();
   protected final ObservableList<ServiceBookEntry> savedServiceBookItems = FXCollections.observableArrayList();
   protected final BdCalloutProperty coSavedServicesStateProperty = new BdCalloutProperty();
   protected final BdCalloutProperty coDeletedEntriesProperty = new BdCalloutProperty();
   protected final ServiceBookRequestPopupHandler serviceBookRequestHandler;
   private final SavedServicesModel model;

   public SavedServicesViewTextProperties textProperties() {
      return this.textProperties;
   }

   public BdButtonProperty deleteAllServicesButtonProperty() {
      return this.deleteAllServicesButtonProperty;
   }

   public ObservableList<ServiceBookEntry> savedServiceBookItems() {
      return this.savedServiceBookItems;
   }

   public BdCalloutProperty coSavedServicesStateProperty() {
      return this.coSavedServicesStateProperty;
   }

   public BdCalloutProperty coDeletedEntriesProperty() {
      return this.coDeletedEntriesProperty;
   }

   @Inject
   public SavedServicesViewModel(
      UiParticipantMixin mixin,
      SavedServicesPopupProvider popupProvider,
      BdPropertiesFactory propertiesFactory,
      ServiceBookRequestPopupHandler serviceBookRequestHandler,
      SavedServicesModel model
   ) {
      this.mixin = mixin;
      this.popupProvider = popupProvider;
      this.textProperties = propertiesFactory.createTextProperties(SavedServicesViewTextProperties.class);
      this.serviceBookRequestHandler = serviceBookRequestHandler;
      this.model = model;
   }

   @Override
   public void init() {
      this.initCoDeletedEntries();
   }

   @Override
   public void load() {
      this.model.startSubscriptions();
      this.mixin.subscribeToDataPointAndReadFromUi(SavedEntriesOfCurrentBike.INSTANCE, (Consumer<List<? extends ServiceBookEntry>>) this.savedServiceBookItems::setAll);
      this.mixin.subscribeToDataPointAndReadFromUi(SavedEntriesOfCurrentBikeLoadingState.INSTANCE, this::updateCoSavedServicesState);
      this.configureDeleteAllServicesButton();
      this.initCoSavedServicesState();
   }

   @Override
   public void unload() {
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
      this.model.stopSubscriptions();
      BdButtonProperty property = this.deleteAllServicesButtonProperty;
      property.disableProperty().unbind();
      property.visibleProperty().unbind();
   }

   void configureDeleteAllServicesButton() {
      BdButtonProperty property = this.deleteAllServicesButtonProperty;
      property.labelTextProperty().bind(this.textProperties.deleteAllServices());
      property.setOnAction(event -> this.popupProvider.showDeleteAllServicesPopup(this::deleteAllServices));
      property.setType(ButtonType.SECONDARY);
      BooleanBinding noItems = Bindings.createBooleanBinding(this.savedServiceBookItems::isEmpty, this.savedServiceBookItems);
      property.disableProperty().bind(noItems.or(this.model.isLoggedIn().not()));
      property.visibleProperty().bind(this.model.getMayDeleteServiceBookEntry());
   }

   void deleteAllServices() {
      LOGGER.info("delete all entries action");
      this.mixin
         .getBus()
         .rpcAsync(
            DeleteAllEntriesOfCurrentBikeFromCloud.INSTANCE,
            Unit.INSTANCE,
            (Consumer<Either<ErrorResult, Either<ErrorResult, Unit>>>) result -> result.observeLeft(this.serviceBookRequestHandler::onRequestFailure)
         );
   }

   void initCoSavedServicesState() {
      this.coSavedServicesStateProperty.visibleProperty().set(false);
      this.coSavedServicesStateProperty.managedProperty().set(false);
   }

   void updateCoSavedServicesState(LoadingState state) {
      if (state == null) {
         this.coSavedServicesStateProperty.visibleProperty().set(false);
         this.coSavedServicesStateProperty.managedProperty().set(false);
      } else {
         this.coSavedServicesStateProperty.visibleProperty().set(true);
         this.coSavedServicesStateProperty.managedProperty().set(true);
         this.coSavedServicesStateProperty.labelTextProperty().unbind();
         this.coSavedServicesStateProperty.labelTextProperty().set("");
         BdIcon customIcon = null;
         switch (state) {
            case NOT_LOADED:
               this.coSavedServicesStateProperty.visibleProperty().set(false);
               this.coSavedServicesStateProperty.managedProperty().set(false);
               break;
            case LOADING:
               customIcon = BdIcon.REFRESH;
               this.coSavedServicesStateProperty.typeProperty().set(CalloutType.INFO);
               this.coSavedServicesStateProperty.labelTextProperty().bind(this.textProperties.loadingEntriesInProgress());
               break;
            case FAILURE_GENERAL:
               this.coSavedServicesStateProperty.typeProperty().set(CalloutType.WARNING);
               this.coSavedServicesStateProperty.labelTextProperty().bind(this.textProperties.loadingEntriesNoObc());
               break;
            case FAILURE_OUTDATED_BDP:
               this.coSavedServicesStateProperty.typeProperty().set(CalloutType.WARNING);
               this.coSavedServicesStateProperty.labelTextProperty().bind(this.textProperties.loadingEntriesOutdatedBdp());
               break;
            case SUCCESS:
               if (this.savedServiceBookItems.size() == 0) {
                  this.coSavedServicesStateProperty.typeProperty().set(CalloutType.INFO);
                  this.coSavedServicesStateProperty.labelTextProperty().bind(this.textProperties.loadingEntriesNoResult());
               } else {
                  this.coSavedServicesStateProperty.visibleProperty().set(false);
                  this.coSavedServicesStateProperty.managedProperty().set(false);
               }
         }

         this.coSavedServicesStateProperty.customIconProperty().set(customIcon);
      }
   }

   void initCoDeletedEntries() {
      this.coDeletedEntriesProperty.visibleProperty().bind(this.coDeletedEntriesProperty.labelTextProperty().isNotEmpty());
      this.coDeletedEntriesProperty.managedProperty().bind(this.coDeletedEntriesProperty.visibleProperty());
      ListenerHandle.<StringBinding>createReadableFor(
            this.model.getDeactivatedServiceBookEntriesNextDeletionDate(),
            deactivatedServiceBookEntriesNextDeletionDate -> {
               if (deactivatedServiceBookEntriesNextDeletionDate != null) {
                  this.coDeletedEntriesProperty
                     .labelTextProperty()
                     .bind(
                        BindingUtils.createStringBindingBinding(
                           () -> BindingUtils.format(this.textProperties.deactivatedItems(), deactivatedServiceBookEntriesNextDeletionDate.get()),
                           deactivatedServiceBookEntriesNextDeletionDate
                        )
                     );
               } else {
                  this.coDeletedEntriesProperty.labelTextProperty().unbind();
                  this.coDeletedEntriesProperty.labelTextProperty().set(null);
               }
            }
         )
         .readAndSubscribe();
   }
}
