package com.bosch.ebike.diagnostic.bdp.ui.view.statusarea;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleStatusArea;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.statusarea.StatusAreaTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.bikeconnected.BikeConnectedTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.SystemGenerationBrandingService;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileViewModel;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectPropertyBase;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.ObservableList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StatusAreaViewModel implements BdViewModel, StatusAreaAccess, BdModuleStatusArea {
   public static final List<Component> SUPPORTED_COMPONENTS = List.of(
      RemoteControl.INSTANCE,
      DriveUnit.INSTANCE,
      Components.INSTANCE.Battery(0),
      Components.INSTANCE.Battery(1),
      HeadUnit.INSTANCE,
      AntiLockBrakeSystem.INSTANCE
   );
   private static final Logger LOGGER = LoggerFactory.getLogger(StatusAreaViewModel.class);
   private StringProperty idOwnerName = new SimpleStringProperty();
   private StatusAreaTexts texts;
   private BikeConnectedTexts bikeConnectedTexts;
   private final SimpleObjectProperty<DiagnosticOverviewComponent> selectedComponent = new SimpleObjectProperty<>();
   private final BooleanProperty deactivatedProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty backButtonVisibleProperty = new SimpleBooleanProperty(true);
   private final BooleanExpression boschSystemComponentSelected = this.selectedComponent.isNull();
   private final BdButtonProperty backButtonProperty = new BdButtonProperty();
   private final BooleanProperty subTextProductionMode = new SimpleBooleanProperty(true);
   private final BooleanProperty componentIssuesVisibleProperty = new SimpleBooleanProperty(true);
   private final BooleanProperty componentsHeaderVisibleProperty = new SimpleBooleanProperty(true);
   private final BooleanProperty boschSystemTileVisibleProperty = new SimpleBooleanProperty(true);
   private final BooleanProperty bikeNotConnectedTileVisibleProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty notConnectedIconVisibleProperty = new SimpleBooleanProperty(false);
   @Inject
   private UiParticipantMixin mixin;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private NavigationTileViewModel.Provider navigationTileViewModelProvider;
   @Inject
   private StatusAreaModel model;
   @Inject
   private SystemGenerationBrandingService systemGenerationBrandingService;

   @Override
   public StringProperty idOwnerName() {
      return this.idOwnerName;
   }

   public BdButtonProperty getBackButtonProperty() {
      return this.backButtonProperty;
   }

   @Override
   public void init() {
      this.texts = this.propertiesFactory.createTextProperties(StatusAreaTexts.class);
      this.bikeConnectedTexts = this.propertiesFactory.createTextProperties(BikeConnectedTexts.class);
      this.initBackButton();
      ListenerHandle.<ViewTuple<NavigationTileView, NavigationTileViewModel>>createReadableFor(
            this.model.getConnectedComponentsList(),
            addedItem -> this.configureNavigationTileViewModel(addedItem.getViewModel()),
            removedItem -> removedItem.getViewModel().unload()
         )
         .readAndSubscribe();
   }

   private void configureNavigationTileViewModel(NavigationTileViewModel newViewModel) {
      newViewModel.load();
      newViewModel.getDeactivatedProperty().bind(this.deactivatedProperty());
      newViewModel.productionModeProperty().bind(this.subTextProductionModeProperty());
      newViewModel.notConnectedIconVisibleNegativeOverrideProperty().bind(this.notConnectedIconVisibleProperty());
      newViewModel.componentIssuesVisibleProperty().bind(this.componentIssuesVisibleProperty());
      this.createSelectedBinding(newViewModel);
      newViewModel.setTileClickedAction(() -> this.onClickAction(newViewModel));
   }

   private void createSelectedBinding(NavigationTileViewModel newViewModel) {
      newViewModel.getSelectedProperty()
         .bind(
            Bindings.createBooleanBinding(
               () -> {
                  DiagnosticOverviewComponent currentlySelectedComponent = this.selectedComponentProperty().get();
                  DiagnosticOverviewComponent viewModelComponent = newViewModel.getLatestComponentInfoProperty().get();
                  return currentlySelectedComponent != null && viewModelComponent != null
                     ? currentlySelectedComponent.getIdObj().equals(viewModelComponent.getIdObj())
                     : false;
               },
               this.selectedComponentProperty(),
               newViewModel.getLatestComponentInfoProperty()
            )
         );
   }

   private void onClickAction(NavigationTileViewModel newViewModel) {
      boolean isConnected = newViewModel.getConnectedProperty().get();
      boolean isDeactivated = newViewModel.getDeactivatedProperty().get();
      if (isConnected && !isDeactivated) {
         LOGGER.info("Triggered '{}' tile", newViewModel.getTypeVariant().getType());
         this.setSelectedComponent(newViewModel.getLatestComponentInfoProperty().get());
      }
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

   private void initBackButton() {
      this.backButtonProperty.visibleProperty().bind(this.backButtonVisibleProperty);
      this.backButtonProperty.managedProperty().bind(this.backButtonVisibleProperty);
      this.backButtonProperty.labelTextProperty().bind(this.texts.backToOverview());
   }

   @Override
   public BooleanProperty deactivatedProperty() {
      return this.deactivatedProperty;
   }

   @Override
   public BooleanProperty backButtonVisibleProperty() {
      return this.backButtonVisibleProperty;
   }

   @Override
   public BooleanProperty componentIssuesVisibleProperty() {
      return this.componentIssuesVisibleProperty;
   }

   @Override
   public BooleanProperty subTextProductionModeProperty() {
      return this.subTextProductionMode;
   }

   @Override
   public BooleanProperty componentsHeaderVisibleProperty() {
      return this.componentsHeaderVisibleProperty;
   }

   @Override
   public BooleanProperty boschSystemTileVisibleProperty() {
      return this.boschSystemTileVisibleProperty;
   }

   public BooleanProperty bikeConnectedProperty() {
      return this.model.getBikeConnected();
   }

   @Override
   public BooleanProperty bikeNotConnectedTileVisibleProperty() {
      return this.bikeNotConnectedTileVisibleProperty;
   }

   @Override
   public BooleanProperty notConnectedIconVisibleProperty() {
      return this.notConnectedIconVisibleProperty;
   }

   public BooleanExpression boschSystemComponentSelectedProperty() {
      return this.boschSystemComponentSelected;
   }

   @Override
   public ObjectPropertyBase<DiagnosticOverviewComponent> selectedComponentProperty() {
      return this.selectedComponent;
   }

   void setSelectedComponent(DiagnosticOverviewComponent selectedComponent) {
      this.selectedComponent.set(selectedComponent);
   }

   protected StatusAreaTexts getProperties() {
      return this.texts;
   }

   protected BikeConnectedTexts getBikeConnectedTexts() {
      return this.bikeConnectedTexts;
   }

   protected SharedProperties getSharedProperties() {
      return this.sharedProperties;
   }

   public ReadOnlyStringProperty getSystemHeadingProperty() {
      return this.systemGenerationBrandingService.getSystemHeadingProperty();
   }

   public ObservableList<ViewTuple<NavigationTileView, NavigationTileViewModel>> getConnectedComponentsList() {
      return this.model.getConnectedComponentsList();
   }
}
