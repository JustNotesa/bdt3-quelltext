package com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconViewProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileIconsVisibility;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentId;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Optional;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectPropertyBase;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class NavigationTileViewModel implements BdViewModel {
   public static final String TILE_ID_UNKNOWN = "componentTile-UNKNOWN";
   private final ComponentTileIconsVisibility componentTileIconsVisibility = new ComponentTileIconsVisibility();
   private final BooleanProperty updateIconVisible = new SimpleBooleanProperty();
   private final StringProperty idProperty = new SimpleStringProperty();
   private final BooleanProperty notConnectedIconVisible = new SimpleBooleanProperty();
   private final BooleanProperty productionMode = new SimpleBooleanProperty();
   private final BooleanProperty notConnectedIconVisibleNegativeOverride = new SimpleBooleanProperty();
   private final BooleanProperty updateAvailable = new SimpleBooleanProperty();
   private final BooleanProperty componentIssuesVisible = new SimpleBooleanProperty();
   private final ObservableList<String> stateIconStyleClasses = FXCollections.observableArrayList();
   private final StringProperty titleProperty = new SimpleStringProperty();
   private final StringProperty subTitleProperty = new SimpleStringProperty();
   private final BooleanProperty preferredLayoutHeightMode = new SimpleBooleanProperty(true);
   private final BooleanProperty preferredIconHeightMode = new SimpleBooleanProperty(true);
   private final BooleanProperty selectedProperty = new SimpleBooleanProperty();
   private final BooleanProperty connectedProperty = new SimpleBooleanProperty(true);
   private final BooleanProperty deactivatedProperty = new SimpleBooleanProperty();
   private final BooleanProperty bikeNotConnectedProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty isInitialized = new SimpleBooleanProperty(false);
   private Runnable tileClickedCommand = () -> {};
   private ActuatorTestModel actuatorTestModel;
   private BooleanBinding notConnectedIconVisibleBinding;
   private StringBinding subTitleBinding;
   private final NavigationTileModel model;
   @Inject
   private SharedProperties properties;

   @Inject
   public NavigationTileViewModel(@Assisted DiagnosticOverviewComponentId base, NavigationTileModel.Provider provider) {
      this.model = provider.get(base);
   }

   public void setTileClickedAction(Runnable action) {
      this.tileClickedCommand = action;
   }

   @Override
   public void init() {
      this.model.getLatestComponentInfoProperty().addListener((observable, oldValue, latestComponentInfo) -> {
         if (null != latestComponentInfo) {
            this.updateConnectedState(latestComponentInfo);
            this.updateTypeVariant(latestComponentInfo);
            this.updateIsUpdateAvailable(latestComponentInfo);
            this.updateIdProperty(latestComponentInfo);
            this.isInitialized.set(true);
         }
      });
      this.subTitleBinding = Bindings.when(this.productionMode)
         .then(Bindings.createStringBinding(() -> this.getConnectionStatusText(this.connectedProperty.get()).get(), this.connectedProperty))
         .otherwise(this.model.getProductNameService().productName());
      this.subTitleProperty.bind(this.subTitleBinding);
      this.initNotConnectedIconVisibility();
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.model.stopSubscriptions();
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.initNotConnectedIconVisibility();
      this.model.startSubscriptions();
   }

   public BooleanProperty isInitializedProperty() {
      return this.isInitialized;
   }

   private void initNotConnectedIconVisibility() {
      if (this.notConnectedIconVisibleBinding == null) {
         this.notConnectedIconVisibleBinding = this.notConnectedIconVisibleNegativeOverride.and(this.connectedProperty.not());
         this.notConnectedIconVisible.bind(this.notConnectedIconVisibleBinding);
      }
   }

   private void updateConnectedState(DiagnosticOverviewComponent latestComponentInfo) {
      this.connectedProperty.set(latestComponentInfo.getConnected());
   }

   private void updateTypeVariant(DiagnosticOverviewComponent latestComponentInfo) {
      this.titleProperty.bind(this.properties.typeToProperty(latestComponentInfo.getType()));
   }

   private void updateIsUpdateAvailable(DiagnosticOverviewComponent latestComponentInfo) {
      this.updateAvailable.set(latestComponentInfo.getUpdateAvailable());
   }

   private void updateIdProperty(DiagnosticOverviewComponent latestComponentInfo) {
      this.idProperty.set("componentTile-" + latestComponentInfo.getIdStr());
   }

   public ReadOnlyStringProperty getIdProperty() {
      return this.idProperty;
   }

   private StringBinding getConnectionStatusText(boolean connected) {
      return connected ? this.properties.getTextProperty().connected() : this.properties.getTextProperty().disconnected();
   }

   public StringProperty getTitleProperty() {
      return this.titleProperty;
   }

   public StringProperty getSubTitleProperty() {
      return this.subTitleProperty;
   }

   public BooleanProperty getSelectedProperty() {
      return this.selectedProperty;
   }

   public ActuatorTestModel getActuatorTestModel() {
      return this.actuatorTestModel;
   }

   public void setActuatorTestModel(ActuatorTestModel actuatorTestModel) {
      this.actuatorTestModel = actuatorTestModel;
   }

   public TYPE_VARIANT getTypeVariant() {
      return Optional.ofNullable(this.model.getLatestComponentInfoProperty())
         .map(ObjectPropertyBase::get)
         .map(DiagnosticOverviewComponent::getType)
         .orElse(null);
   }

   public void onTileRemovedClicked() {
   }

   public ComponentTileIconsVisibility getComponentTileIconsVisibility() {
      return this.componentTileIconsVisibility;
   }

   public BooleanProperty getUpdateIconVisible() {
      return this.updateIconVisible;
   }

   public BooleanProperty getConnectedProperty() {
      return this.connectedProperty;
   }

   public boolean isConnected() {
      return this.connectedProperty.get();
   }

   public BooleanProperty getDeactivatedProperty() {
      return this.deactivatedProperty;
   }

   public BooleanProperty getBikeNotConnectedProperty() {
      return this.bikeNotConnectedProperty;
   }

   public Runnable getTileClickedCommand() {
      return this.tileClickedCommand;
   }

   public BooleanProperty preferredLayoutHeightMode() {
      return this.preferredLayoutHeightMode;
   }

   public BooleanProperty preferredIconHeightMode() {
      return this.preferredIconHeightMode;
   }

   public BooleanProperty getNotConnectedIconVisible() {
      return this.notConnectedIconVisible;
   }

   public boolean isProductionMode() {
      return this.productionMode.get();
   }

   public BooleanProperty productionModeProperty() {
      return this.productionMode;
   }

   public boolean isNotConnectedIconVisibleNegativeOverride() {
      return this.notConnectedIconVisibleNegativeOverride.get();
   }

   public BooleanProperty notConnectedIconVisibleNegativeOverrideProperty() {
      return this.notConnectedIconVisibleNegativeOverride;
   }

   public boolean isUpdateAvailable() {
      return this.updateAvailable.get();
   }

   public BooleanProperty updateAvailableProperty() {
      return this.updateAvailable;
   }

   public boolean isComponentIssuesVisible() {
      return this.componentIssuesVisible.get();
   }

   public BooleanProperty componentIssuesVisibleProperty() {
      return this.componentIssuesVisible;
   }

   public ObservableList<String> getStateIconStyleClasses() {
      return this.stateIconStyleClasses;
   }

   public SimpleObjectProperty<DiagnosticOverviewComponent> getLatestComponentInfoProperty() {
      return this.model.getLatestComponentInfoProperty();
   }

   public BdIconViewProperty getIcoStateProperty() {
      return this.model.getIcoStatusProperty();
   }

   public interface Provider {
      NavigationTileViewModel get(DiagnosticOverviewComponentId var1);
   }
}
