package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.componentupdatestatus;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateComponentProgress;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateProgress;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.google.inject.Inject;
import java.util.Collection;
import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.collections.ObservableMap;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentUpdateStatusTilesViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentUpdateStatusTilesViewModel.class);
   @Inject
   private UiParticipantMixin mixin;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private ComponentUpdateStatusTileModel model;
   private final ObservableMap<IbdUpdateComponentId, ComponentUpdateStatusTileProperty> componentUpdateStatusTileProperties = FXCollections.observableHashMap();

   @Override
   public void init() {
      this.model.init();
   }

   @Override
   public void load() {
      this.model.startSubscriptions();
   }

   @Override
   public void unload() {
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
      this.model.stopSubscriptions();
   }

   void updateTile(IbdUpdateComponentId component, BikeUpdateComponentProgress status) {
      if (this.tileExists(component)) {
         ComponentUpdateStatusTileProperty tileProperty = this.getOrCreateTileProperty(component);
         Optional.ofNullable(status.getState()).ifPresent(state -> {
            switch (state) {
               case FINISHED_SUCCESSFULLY:
                  tileProperty.stateProperty().set(ComponentUpdateStatusTileBase.State.SUCCESS);
                  tileProperty.percentProperty().set(status.getProgress());
                  break;
               case FINISHED_ERROR:
                  tileProperty.stateProperty().set(ComponentUpdateStatusTileBase.State.ERROR);
                  tileProperty.percentProperty().set(status.getProgress());
                  break;
               case RUNNING:
                  tileProperty.stateProperty().set(ComponentUpdateStatusTileBase.State.ACTIVE);
                  tileProperty.iconProperty().set(null);
                  tileProperty.percentProperty().set(status.getProgress());
            }
         });
      } else {
         LOGGER.debug(
            "BRC reports component software update status {} for the {} that is not represented by an update status tile", status.getState(), component
         );
      }
   }

   public void showTilesFor(Collection<IbdUpdateComponentId> components) {
      this.componentUpdateStatusTileProperties.entrySet().removeIf(entrySet -> !components.contains(entrySet.getKey()));
      components.forEach(this::getOrCreateTileProperty);
   }

   public boolean tileExists(IbdUpdateComponentId component) {
      return this.componentUpdateStatusTileProperties.containsKey(component);
   }

   public void updateSoftwareUpdateStatus(BikeUpdateProgress softwareUpdateStatus) {
      softwareUpdateStatus.getComponentProgresses().forEach(this::updateTile);
   }

   public ComponentUpdateStatusTileProperty getOrCreateTileProperty(IbdUpdateComponentId component) {
      return this.componentUpdateStatusTileProperties
         .computeIfAbsent(
            component,
            ignore -> {
               ComponentUpdateStatusTileProperty tileProperty = new ComponentUpdateStatusTileProperty();
               TYPE_VARIANT typeVariant = this.model.getTypeVariant(component);
               tileProperty.imageProperty().set(this.sharedProperties.typeVariantToIcon(typeVariant));
               this.model
                  .subscribeToComponentChanges(
                     component,
                     newInfo -> {
                        if (newInfo.getConnectedState().getConnected()
                           && newInfo.getConnectedState() == EConnectedState.APPLICATION
                           && this.isKnownTypevariant(newInfo.getTypeVariant())) {
                           tileProperty.imageProperty().set(this.sharedProperties.typeVariantToIcon(newInfo.getTypeVariant()));
                        }

                        return Unit.INSTANCE;
                     }
                  );
               return tileProperty;
            }
         );
   }

   private boolean isKnownTypevariant(TYPE_VARIANT variant) {
      return !variant.name().contains("UNKNOWN");
   }

   public ObservableMap<IbdUpdateComponentId, ComponentUpdateStatusTileProperty> getComponentUpdateStatusTileProperties() {
      return this.componentUpdateStatusTileProperties;
   }

   public void setPassiveTilesToCompleted() {
      this.componentUpdateStatusTileProperties.values().forEach(tileProperty -> {
         if (tileProperty.stateProperty().get() == ComponentUpdateStatusTileBase.State.PASSIVE) {
            tileProperty.stateProperty().set(ComponentUpdateStatusTileBase.State.ACTIVE);
            tileProperty.percentProperty().set(100);
         }
      });
   }
}
