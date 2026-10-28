package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.componentupdatestatus;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BaseBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map.Entry;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;

public class ComponentUpdateStatusTilesView extends BdView<ComponentUpdateStatusTilesViewModel> {
   @FXML
   HBox tilesBox;
   List<Runnable> unassignPropertiesAction = new ArrayList<>();

   @Override
   protected void doInitialize() {
      this.manageComponentUpdateStatusTiles();
      this.sortComponentUpdateStatusTiles();
   }

   Node createSeparator(ComponentUpdateStatusTile statusTile) {
      Separator separator = new Separator(Orientation.VERTICAL);
      separator.visibleProperty()
         .bind(
            Bindings.createBooleanBinding(
               () -> statusTile.visibleProperty().get() && 0 < this.tilesBox.getChildren().indexOf(separator),
               statusTile.visibleProperty(),
               this.tilesBox.getChildren()
            )
         );
      separator.managedProperty()
         .bind(
            Bindings.createBooleanBinding(
               () -> statusTile.managedProperty().get() && 0 < this.tilesBox.getChildren().indexOf(separator),
               statusTile.managedProperty(),
               this.tilesBox.getChildren()
            )
         );
      return separator;
   }

   void manageComponentUpdateStatusTiles() {
      ListenerHandle.<IbdUpdateComponentId, ComponentUpdateStatusTileProperty>createReadableFor(
            this.viewModel.getComponentUpdateStatusTileProperties(),
            (addedComponent, addedProperty) -> {
               ComponentUpdateStatusTile componentUpdateStatusTile = new ComponentUpdateStatusTile();
               addedProperty.assign(componentUpdateStatusTile);
               Node separator = this.createSeparator(componentUpdateStatusTile);
               this.tilesBox.getChildren().addAll(separator, componentUpdateStatusTile);
               this.tilesBox.setSpacing(16.0);
               this.unassignPropertiesAction.add(() -> addedProperty.unassign(componentUpdateStatusTile));
               BdListenerUtils.onceObjectRemoved(
                  this.viewModel.getComponentUpdateStatusTileProperties(),
                  addedComponent,
                  () -> this.tilesBox.getChildren().removeAll(separator, componentUpdateStatusTile)
               );
            },
            (key, oldVal, newVal) -> {},
            (removedComponent, removedProperty) -> {}
         )
         .readAndSubscribe();
   }

   private void sortComponentUpdateStatusTiles() {
      ListenerHandle.<IbdUpdateComponentId, ComponentUpdateStatusTileProperty>createReadableFor(
            this.viewModel.getComponentUpdateStatusTileProperties(),
            () -> {
               this.unassignPropertiesAction.forEach(Runnable::run);
               this.unassignPropertiesAction.clear();
               List<Entry<IbdUpdateComponentId, ComponentUpdateStatusTileProperty>> sortedTileProperties = this.viewModel
                  .getComponentUpdateStatusTileProperties()
                  .entrySet()
                  .stream()
                  .sorted(Comparator.comparingInt(ComponentUpdateStatusTilesView::getSortingIndex))
                  .toList();

               for (int i = 0; i < sortedTileProperties.size(); i++) {
                  ComponentUpdateStatusTileProperty tileProperty = sortedTileProperties.get(i).getValue();
                  ComponentUpdateStatusTile tile = (ComponentUpdateStatusTile)this.tilesBox.getChildren().get(i * 2 + 1);
                  tileProperty.assign(tile);
                  this.unassignPropertiesAction.add(() -> tileProperty.unassign(tile));
               }
            }
         )
         .readAndSubscribe();
   }

   private static int getSortingIndex(Entry<IbdUpdateComponentId, ComponentUpdateStatusTileProperty> entry) {
      if (entry.getKey() instanceof IbdUpdateComponentIdBes3 idBes3) {
         return ReleaseSetServiceBes3.UPDATABLE_COMPONENTS.indexOf(Bes3BaseBikeInformationService.Companion.toComponent(idBes3.getBase()));
      } else {
         return entry.getKey() instanceof IbdUpdateComponentIdBes2 idBes2 ? ReleaseSetServiceBes2.UPDATABLE_COMPONENTS.indexOf(idBes2.getBase()) : -1;
      }
   }
}
