package com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity;
import com.bosch.ebike.diagnostic.base.domain.framework.util.SpecialStateUtils;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileIconsVisibility;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon.BdTilePolygonProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ComponentUtils;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile.ComponentTileSharedTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.ComponentStateTextWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.ComponentTileProperty;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Objects;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.geometry.Pos;

public class ComponentTile2ViewModel implements BdViewModel {
   private final ObjectProperty<Object> additionalData = new SimpleObjectProperty<>();
   private final ComponentStateTextWrapper stateWrapper;
   private final BooleanProperty statusIconsNodeVisibleProperty = new SimpleBooleanProperty(true);
   private final ComponentTileTexts textProperties;
   private final ObjectProperty<Pos> statusIconAlignment = new SimpleObjectProperty<>(Pos.CENTER_LEFT);
   private final StringProperty componentState18ln = new SimpleStringProperty();
   private final BdButtonProperty statusUpdateButtonProperty = new BdButtonProperty();
   private final BooleanProperty componentSubtitleVisibility = new SimpleBooleanProperty(true);
   private final BooleanProperty componentStateVisibility = new SimpleBooleanProperty();
   private final BooleanProperty componentImageVisibility = new SimpleBooleanProperty();
   private final BooleanProperty removeButtonVisibility = new SimpleBooleanProperty();
   private final BooleanProperty assistanceButtonVisibility = new SimpleBooleanProperty();
   private final BooleanProperty componentUpdateAvailableStatusIconVisibility = new SimpleBooleanProperty();
   private final BooleanProperty bluetoothStatusIconVisibility = new SimpleBooleanProperty();
   private final BooleanProperty evaluatedUpdateAvailable = new SimpleBooleanProperty(false);
   private final BooleanProperty idConflictIsPresent = new SimpleBooleanProperty();
   private final BdTilePolygonProperty polygonProperty = new BdTilePolygonProperty();
   private final ComponentTileIconsVisibility componentTileIconsVisibility = new ComponentTileIconsVisibility();
   private final BdLabelProperty titleProperty = new BdLabelProperty();
   private final BdLabelProperty subTitleProperty = new BdLabelProperty();
   private final ComponentTileProperty tileProperty;
   private final ReadableChangeListenerHandle<Boolean> updateIconListenerHandle;
   private final ChangeListener<ComponentStateWrapper> tileStateChangeListener = (observable, oldValue, newValue) -> {
      this.configureComponentStateLanguage(newValue);
      this.componentStateVisibility.set(Objects.nonNull(newValue));
   };
   private final ComponentTileSharedTexts diagnosticOverviewSharedTexts;
   private final BdPopupProvider popupProvider;
   private final ComponentTile2Model model;

   @Inject
   private ComponentTile2ViewModel(
      @Assisted ComponentTileProperty tileProperty, BdPropertiesFactory factory, BdPopupProvider popupProvider, ComponentTile2Model model
   ) {
      this.tileProperty = tileProperty;
      this.textProperties = factory.createTextProperties(ComponentTileTexts.class);
      this.diagnosticOverviewSharedTexts = factory.createTextProperties(ComponentTileSharedTexts.class);
      this.popupProvider = popupProvider;
      this.stateWrapper = new ComponentStateTextWrapper(this.textProperties);
      this.model = model;
      this.updateIconListenerHandle = ListenerHandle.createReadableFor(model.isIbd(), this::updateIcons);
      this.updateIcons();
   }

   @Override
   public void init() {
      this.initTileProperty();
      this.statusUpdateButtonProperty.labelTextProperty().bind(this.textProperties.updates());
      this.idConflictIsPresent.addListener((obs, ov, isConflictPresent) -> {
         if (Boolean.TRUE.equals(isConflictPresent)) {
            this.statusUpdateButtonProperty.deactivationTextProperty().bind(this.diagnosticOverviewSharedTexts.resolveConflict());
         } else {
            this.statusUpdateButtonProperty.deactivationTextProperty().unbind();
            this.statusUpdateButtonProperty.setDeactivationText(null);
         }
      });
      this.statusUpdateButtonProperty
         .visibleProperty()
         .bind(this.model.getMayUpdateBikeSoftware().and(this.model.isLoggedIn()).and(this.model.isIbd()).and(this.evaluatedUpdateAvailable));
      this.statusUpdateButtonProperty.managedProperty().bind(this.statusUpdateButtonProperty.visibleProperty());
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.tileProperty.startSubscriptions();
      this.model.startSubscriptions();
      this.updateIconListenerHandle.readAndSubscribe();
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.tileProperty.stopSubscriptions();
      this.model.stopSubscriptions();
      this.updateIconListenerHandle.unsubscribe();
   }

   public void setEvaluatedUpdateAvailable(boolean updateAvailable) {
      this.evaluatedUpdateAvailable.set(updateAvailable);
   }

   public ObjectProperty<Pos> statusIconAlignmentProperty() {
      return this.statusIconAlignment;
   }

   public ComponentTileProperty tileProperty() {
      return this.tileProperty;
   }

   public BdTilePolygonProperty polygonProperty() {
      return this.polygonProperty;
   }

   void initTileProperty() {
      this.titleProperty.textProperty().bind(this.tileProperty.title());
      this.subTitleProperty.textProperty().bind(this.tileProperty.subtitle());
      this.componentImageVisibility.bind(this.tileProperty.image().isNotNull());
      this.tileProperty.tileState().addListener(this.tileStateChangeListener);
      this.tileStateChangeListener.changed(null, null, this.tileProperty.tileState().get());
   }

   public StringProperty componentStateTextProperty() {
      return this.componentState18ln;
   }

   public StringBinding componentRemoveTextProperty() {
      return this.textProperties.remove();
   }

   public StringBinding componentAssistanceTextProperty() {
      DiagnosticOverviewComponent diagnosable = this.tileProperty.getDiagnosable();
      if (diagnosable != null) {
         TYPE type = diagnosable.getType().getType();
         if (type == TYPE.BOSCH_BLE_DEVICE) {
            return this.textProperties.bluetoothGuide();
         }
      }

      return this.textProperties.assistance();
   }

   public ComponentTileTexts getTextProperties() {
      return this.textProperties;
   }

   public BooleanProperty componentSubtitleVisibility() {
      return this.componentSubtitleVisibility;
   }

   public BooleanProperty componentStateVisibility() {
      return this.componentStateVisibility;
   }

   public BdButtonProperty getStatusUpdateButtonProperty() {
      return this.statusUpdateButtonProperty;
   }

   public BooleanProperty assistanceButtonVisibility() {
      return this.assistanceButtonVisibility;
   }

   ReadOnlyBooleanProperty componentImageVisibility() {
      return this.componentImageVisibility;
   }

   public BooleanProperty removeButtonVisibility() {
      return this.removeButtonVisibility;
   }

   public ComponentTileIconsVisibility getComponentTileIconsVisibility() {
      return this.componentTileIconsVisibility;
   }

   public BooleanProperty statusIconsNodeVisibleProperty() {
      return this.statusIconsNodeVisibleProperty;
   }

   public BooleanProperty componentUpdateAvailableStatusIconVisibility() {
      return this.componentUpdateAvailableStatusIconVisibility;
   }

   public ReadOnlyBooleanProperty getBluetoothStatusIconVisibility() {
      return this.bluetoothStatusIconVisibility;
   }

   public BooleanBinding isLoggedInIbdProperty() {
      return this.model.isLoggedIn().and(this.model.isIbd());
   }

   private void configureComponentStateLanguage(ComponentStateWrapper state) {
      this.componentState18ln.unbind();
      if (Objects.isNull(state)) {
         this.componentState18ln.set(null);
      } else {
         StringBinding textBinding = this.stateWrapper.stateToTextBinding(state);
         if (textBinding != null) {
            this.componentState18ln.bind(textBinding);
         } else {
            this.componentState18ln.set(null);
         }
      }
   }

   void updateIcons() {
      DiagnosticOverviewComponent diagnosable = this.getDiagnosable();
      if (diagnosable != null) {
         boolean isRemovable = this.isRemovable();
         this.removeButtonVisibility().set(isRemovable);
         this.bluetoothStatusIconVisibility.set(diagnosable.getType().getType() == TYPE.BOSCH_BLE_DEVICE && diagnosable.getConnected());
         boolean bcmIsNotActivated = diagnosable.getType().getType() == TYPE.CONNECT_MODULE && diagnosable.isRemovable();
         boolean bleIsNotConnected = diagnosable.getType().getType() == TYPE.BOSCH_BLE_DEVICE && diagnosable.isRemovable();
         this.assistanceButtonVisibility().set(bcmIsNotActivated && this.model.isIbd().get() || bleIsNotConnected);
         ComponentStateWrapper worstComponentState = SpecialStateUtils.getWorstComponentState(this.getDiagnosable().getRuntimeStates());
         this.manageSpecialState(worstComponentState);
         Severity worstIssueSeverity = ComponentUtils.evaluateWorstIssueSeverity(this.getDiagnosable().getIssues());
         this.getComponentTileIconsVisibility().setIconVisibilities(worstIssueSeverity, worstComponentState);
         boolean updateAvailable = ComponentRuntimeState.UNPROGRAMMED.isWrappedIn(worstComponentState) || this.getDiagnosable().getUpdateAvailable();
         this.componentUpdateAvailableStatusIconVisibility.set(updateAvailable);
      }
   }

   private boolean isRemovable() {
      return this.getDiagnosable().isRemovable();
   }

   private void manageSpecialState(ComponentStateWrapper worstComponentState) {
      this.tileProperty.tileState().setValue(worstComponentState);
      this.componentStateVisibility().set(!ComponentRuntimeState.NONE.isWrappedIn(worstComponentState));
   }

   public void removeComponent(BooleanProperty tileVisible, BooleanProperty tileManaged) {
      DiagnosticOverviewComponent diagnosable = this.getDiagnosable();
      if (diagnosable.getType().getType() == TYPE.BOSCH_BLE_DEVICE) {
         this.popupProvider.getDeleteBleDeviceConfirmation(isConfirmed -> {
            if (Boolean.TRUE.equals(isConfirmed)) {
               boolean resultx = diagnosable.remove();
               tileVisible.set(!resultx);
               tileManaged.set(!resultx);
            }
         }).show();
      } else {
         boolean result = diagnosable.remove();
         tileVisible.set(!result);
         tileManaged.set(!result);
      }
   }

   public DiagnosticOverviewComponent getDiagnosable() {
      return this.tileProperty.getDiagnosable();
   }

   public ComponentStateTextWrapper getStateWrapper() {
      return this.stateWrapper;
   }

   public BdLabelProperty getTitleProperty() {
      return this.titleProperty;
   }

   public BdLabelProperty getSubTitleProperty() {
      return this.subTitleProperty;
   }

   public ObjectProperty<Object> additionalDataProperty() {
      return this.additionalData;
   }

   public interface Provider {
      ComponentTile2ViewModel get(ComponentTileProperty tileProperty);
   }
}
