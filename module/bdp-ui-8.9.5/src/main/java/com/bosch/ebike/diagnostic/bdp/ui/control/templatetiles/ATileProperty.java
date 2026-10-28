package com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.DiagnosableProductNameProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import org.jetbrains.annotations.Nullable;

public abstract class ATileProperty extends TilePropertyBase<Diagnosable> {
   protected final ObjectProperty<EConnectedState> componentConnectedProperty = new SimpleObjectProperty<>();
   private final BooleanProperty bikeConnectedAndReadOutProperty = new SimpleBooleanProperty(false);
   private final Bus bus;
   private final UiParticipantMixin mixin;
   private final SharedProperties sharedProperties;

   protected ATileProperty(
      @Nullable Diagnosable diagnosable,
      @Nullable TYPE_VARIANT typeVariant,
      Bus bus,
      UIExecutor uiExecutor,
      SharedProperties sharedProperties,
      DiagnosableProductNameProvider componentProductNaming,
      @Nullable String id
   ) {
      super(
         diagnosable, componentProductNaming.get(diagnosable), diagnosable == null ? typeVariant : bus.read(diagnosable.getDataPoints().getTypeVariant()), id
      );
      this.bus = bus;
      this.sharedProperties = sharedProperties;
      this.mixin = new UiParticipantMixin(bus, uiExecutor);
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.mixin
         .subscribeToDataPointAndReadFromUi(
            Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut(), value -> this.bikeConnectedAndReadOutProperty.set(Boolean.TRUE.equals(value))
         );
      if (this.getDiagnosable() instanceof BleDevice bleDevice) {
         this.mixin.subscribeToDataPointAndReadFromUi(bleDevice.getDataPoints().getReadingDataFromDevice(), reading -> {
            if (!Boolean.TRUE.equals(reading)) {
               this.componentTypeVariantProperty.set(this.bus.read(this.getDiagnosable().getDataPoints().getTypeVariant()));
            }
         });
         this.mixin
            .subscribeToDataPointAndReadFromUi(
               bleDevice.getDataPoints().getConnectionState(),
               connectedState -> this.componentConnectedProperty.set(this.sharedProperties.getConnectedStateForBleConnectedState(connectedState))
            );
      } else if (this.getDiagnosable() instanceof Component component) {
         this.mixin.subscribeToDataPointAndReadFromUi(component.getDataPoints().getConnectedState(), this.componentConnectedProperty::set);
         this.mixin.subscribeToDataPointAndReadFromUi(component.getDataPoints().getTypeVariant(), this.componentTypeVariantProperty::set);
      }
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
      this.bikeConnectedAndReadOutProperty.set(false);
   }

   public ReadOnlyObjectProperty<EConnectedState> componentConnectedProperty() {
      return this.componentConnectedProperty;
   }

   public ReadOnlyBooleanProperty bikeConnectedAndReadOutProperty() {
      return this.bikeConnectedAndReadOutProperty;
   }
}
