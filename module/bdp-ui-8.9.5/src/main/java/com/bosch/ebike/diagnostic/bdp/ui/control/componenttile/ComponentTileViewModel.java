package com.bosch.ebike.diagnostic.bdp.ui.control.componenttile;

import com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.SettableBikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.PrimaryBattery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity;
import com.bosch.ebike.diagnostic.base.domain.framework.util.SpecialStateUtils;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileIconsVisibility;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon.BdTilePolygonProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ComponentUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.ATileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.ComponentStateTextWrapper;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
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
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentTileViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentTileViewModel.class);
   private final ObjectProperty<Object> additionalData = new SimpleObjectProperty<>();
   private final ComponentStateTextWrapper stateWrapper;
   private final BooleanProperty statusIconsNodeVisibleProperty = new SimpleBooleanProperty(true);
   private final ObjectProperty<RoleType> currentRoleProperty = new SimpleObjectProperty<>(RoleType.UNKNOWN);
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
   private final BooleanProperty isLoggedInIbdProperty = new SimpleBooleanProperty();
   private final BooleanProperty idConflictIsPresent = new SimpleBooleanProperty();
   private final ComponentTileIconsVisibility componentTileIconsVisibility = new ComponentTileIconsVisibility();
   private final BdLabelProperty titleProperty = new BdLabelProperty();
   private final BdLabelProperty subTitleProperty = new BdLabelProperty();
   private final BdTilePolygonProperty polygonProperty = new BdTilePolygonProperty();
   private final ATileProperty tileProperty;
   private final ChangeListener<ComponentStateWrapper> tileStateChangeListener = (observable, oldValue, newValue) -> {
      this.configureComponentStateLanguage(newValue);
      this.componentStateVisibility.set(Objects.nonNull(newValue));
   };
   private final ComponentTileSharedTexts diagnosticOverviewSharedTexts;
   private final BdPopupProvider popupProvider;
   private final UiParticipantMixin mixin;

   @Inject
   private ComponentTileViewModel(@Assisted ATileProperty tileProperty, BdPropertiesFactory factory, UiParticipantMixin mixin, BdPopupProvider popupProvider) {
      this.mixin = mixin;
      this.popupProvider = popupProvider;
      this.tileProperty = tileProperty;
      this.textProperties = factory.createTextProperties(ComponentTileTexts.class);
      this.diagnosticOverviewSharedTexts = factory.createTextProperties(ComponentTileSharedTexts.class);
      this.stateWrapper = new ComponentStateTextWrapper(this.textProperties);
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
      this.statusUpdateButtonProperty.managedProperty().bind(this.statusUpdateButtonProperty.visibleProperty());
      this.statusUpdateButtonProperty.visibleProperty().set(false);
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.tileProperty.startSubscriptions();
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
      this.tileProperty.stopSubscriptions();
   }

   public void setUpdateButtonForRole(Boolean updateAvailable) {
      Boolean isLoggedIn = this.mixin.getBus().read(IsLoggedIn.INSTANCE);
      RoleType role = this.mixin.getBus().read(CurrentRole.INSTANCE);
      boolean isLoggedInIBD = Boolean.TRUE.equals(isLoggedIn) && role == RoleType.IBD;
      boolean isVisible = updateAvailable && isLoggedInIBD;
      this.statusUpdateButtonProperty.setVisible(isVisible);
   }

   public ObjectProperty<Pos> statusIconAlignmentProperty() {
      return this.statusIconAlignment;
   }

   public ATileProperty tileProperty() {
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
      return this.tileProperty.getDiagnosable() instanceof BleDevice ? this.textProperties.bluetoothGuide() : this.textProperties.assistance();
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

   public BooleanProperty isLoggedInIbdProperty() {
      return this.isLoggedInIbdProperty;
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
      if (this.getDiagnosable() != null) {
         boolean isRemovable = this.isRemovable();
         this.removeButtonVisibility().set(isRemovable);
         boolean bcmIsNotActivated = this.getDiagnosable() instanceof ConnectModule && isRemovable;
         boolean bleIsNotConnected = this.getDiagnosable() instanceof BleDevice && isRemovable;
         this.assistanceButtonVisibility().set(bcmIsNotActivated && this.currentRoleProperty.get().isIbd() || bleIsNotConnected);
         ComponentStateWrapper worstComponentState = SpecialStateUtils.getWorstComponentState(this.mixin.getBus(), this.getDiagnosable());
         this.manageSpecialState(worstComponentState);
         Severity worstIssueSeverity;
         if (this.getDiagnosable() instanceof Component component) {
            worstIssueSeverity = ComponentUtils.evaluateWorstIssueSeverity(this.mixin.getBus(), component);
         } else {
            worstIssueSeverity = null;
         }

         this.getComponentTileIconsVisibility().setIconVisibilities(worstIssueSeverity, worstComponentState);
         boolean updateAvailable = false;
         if (this.getDiagnosable() instanceof Component component) {
            updateAvailable = ComponentRuntimeState.UNPROGRAMMED.isWrappedIn(worstComponentState)
               || ComponentUtils.isUpdateAvailable(this.mixin.getBus(), component);
         }

         this.componentUpdateAvailableStatusIconVisibility.set(updateAvailable);
      }
   }

   private boolean isRemovable() {
      if (this.getDiagnosable() instanceof Component component) {
         return this.isRemovable(component);
      } else {
         return this.getDiagnosable() instanceof BleDevice bleDevice ? this.isRemovable(bleDevice) : false;
      }
   }

   private boolean isRemovable(Component component) {
      if (!(component instanceof HeadUnit) && !(component instanceof ConnectModule)) {
         return component instanceof Battery battery && !(battery instanceof PrimaryBattery)
            ? !EConnectedState.isConnected(this.mixin.getBus().read(component.getDataPoints().getConnectedState()))
            : false;
      }

      boolean isConnected = EConnectedState.isConnected(this.mixin.getBus().read(component.getDataPoints().getConnectedState()));
      boolean wasSeenByBrc = false;
      Either<Unit, DataPoint<Boolean>> wasSeenDatapoint = this.getWasSeenDatapoint(component);
      if (wasSeenDatapoint.isRight()) {
         wasSeenByBrc = Boolean.TRUE.equals(this.mixin.getBus().read(wasSeenDatapoint.getRight()));
      }

      return !isConnected && wasSeenByBrc;
   }

   private boolean isRemovable(BleDevice bleDevice) {
      BleConnectionStateEnum connectState = this.mixin.getBus().read(bleDevice.getDataPoints().getConnectionState());
      if (connectState == null) {
         return true;
      }

      return switch (connectState) {
         case BLE_DISCONNECTED, UNRECOGNIZED -> true;
         case BLE_CONNECTING, BLE_CONNECTED, BLE_SCANNING_OR_ADVERTISING -> false;
      };
   }

   private void manageSpecialState(ComponentStateWrapper worstComponentState) {
      this.tileProperty.tileState().setValue(worstComponentState);
      this.componentStateVisibility().set(!ComponentRuntimeState.NONE.isWrappedIn(worstComponentState));
   }

   private Either<Unit, DataPoint<Boolean>> getWasSeenDatapoint(Component component) {
      if (component instanceof HeadUnit) {
         return Either.right(RemoteControl.INSTANCE.getDataPoints().getHeadUnitAvailableAtSomePoint());
      } else {
         return component instanceof ConnectModule
            ? Either.right(RemoteControl.INSTANCE.getDataPoints().getConnectModuleAvailableAtSomePoint())
            : Either.left(Unit.INSTANCE);
      }
   }

   public void removeComponent(BooleanProperty tileVisible, BooleanProperty tileManaged) {
      boolean result = false;
      if (this.getDiagnosable() instanceof HeadUnit) {
         String huErrorMessage = "Could not remove head unit component from system configuration";
         SettableBikeDataPoint<Boolean> huWasSeenDataPoint = RemoteControl.INSTANCE.getDataPoints().getHeadUnitAvailableAtSomePoint();
         result = this.doRemoveComponent(huWasSeenDataPoint, huErrorMessage);
      } else if (this.getDiagnosable() instanceof ConnectModule) {
         String cmErrorMessage = "Could not remove connect module component from system configuration";
         SettableBikeDataPoint<Boolean> cmWasSeenDataPoint = RemoteControl.INSTANCE.getDataPoints().getConnectModuleAvailableAtSomePoint();
         result = this.doRemoveComponent(cmWasSeenDataPoint, cmErrorMessage);
      } else {
         if (this.getDiagnosable() instanceof BleDevice) {
            this.handleBleDeviceRemove(tileVisible, tileManaged);
            return;
         }

         if (this.getDiagnosable() instanceof Battery) {
            this.handleBatteryDeviceRemove(tileVisible, tileManaged);
            return;
         }
      }

      tileVisible.set(!result);
      tileManaged.set(!result);
   }

   private void handleBatteryDeviceRemove(BooleanProperty tileVisible, BooleanProperty tileManaged) {
      if (!(this.getDiagnosable() instanceof PrimaryBattery)) {
         if (this.getDiagnosable() instanceof Battery) {
            this.mixin
               .getBus()
               .rpcSync(RemoteControl.INSTANCE.getDataPoints().getMaximumBatteriesAvailableAtSomePoint().getSet(), 0)
               .handle(errorResult -> EitherUtils.log(LOGGER, errorResult), unused -> {
                  tileVisible.set(false);
                  tileManaged.set(false);
               });
         }
      }
   }

   private void handleBleDeviceRemove(BooleanProperty tileVisible, BooleanProperty tileManaged) {
      this.popupProvider
         .getDeleteBleDeviceConfirmation(
            isConfirmed -> {
               if (isConfirmed && this.getDiagnosable() instanceof BleDevice bleDevice) {
                  this.mixin
                     .getBus()
                     .rpcSync(bleDevice.getMethods().getUnbookmark(), Unit.INSTANCE)
                     .handle(errorResult -> EitherUtils.log(LOGGER, errorResult), unit -> {
                        tileVisible.set(false);
                        tileManaged.set(false);
                     });
               }
            }
         )
         .show();
   }

   private boolean doRemoveComponent(SettableBikeDataPoint<Boolean> wasSeenDataPoint, String errorMessage) {
      AtomicBoolean wasRemoved = new AtomicBoolean(false);
      this.mixin.getBus().rpcSync(wasSeenDataPoint.getSet(), false).handle(EitherUtils.log(LOGGER, errorMessage), configured -> {
         try {
            configured.get().handle(EitherUtils.log(LOGGER, errorMessage), newWasSeen -> wasRemoved.set(Boolean.FALSE.equals(newWasSeen)));
         } catch (InterruptedException e) {
            LOGGER.error(errorMessage);
            Thread.currentThread().interrupt();
         } catch (ExecutionException e) {
            LOGGER.error(errorMessage);
         }
      });
      return wasRemoved.get();
   }

   public Diagnosable getDiagnosable() {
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
      ComponentTileViewModel get(ATileProperty tileProperty);
   }
}
