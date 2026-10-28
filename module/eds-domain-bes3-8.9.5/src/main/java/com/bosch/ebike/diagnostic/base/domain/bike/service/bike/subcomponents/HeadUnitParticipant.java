package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.diagnostic.base.domain.bike.util.mapping.HeadUnitProductCodeTypeVariantMapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.HeadUnitMessageBusWrapper;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BhuAdapter;
import com.google.inject.Inject;
import java.util.List;
import java.util.Set;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

public class HeadUnitParticipant extends ComponentParticipant<HeadUnit> {
   @Inject
   HeadUnitMessageBusWrapper messageBusWrapper;
   @Inject
   Bes3BhuAdapter bhuAdapter;

   @Inject
   public HeadUnitParticipant(ComponentAddresses componentAddresses) {
      super(HeadUnit.INSTANCE, List.of(), HeadUnitProductCodeTypeVariantMapper.INSTANCE, componentAddresses);
   }

   @NotNull
   protected HeadUnitMessageBusWrapper getMessageBusWrapper() {
      return this.messageBusWrapper;
   }

   @Override
   protected void doInit() {
      super.doInit();
      Set<MainUseCase> diagnosis = Set.of(MainUseCase.DIAGNOSIS);
      this.registerBikeDataPoint(diagnosis, this.getBaseAddressBook().getDataPoints().getComponentLocked(), this.getMessageBusWrapper().getComponentLocked());
      this.registerBikeDataPoint(
         diagnosis,
         this.getBaseAddressBook().getDataPoints().getDisplayBrightnessConfiguration(),
         this.getMessageBusWrapper().getDisplayBrightnessConfiguration()
      );
   }

   @NotNull
   @Override
   protected Flow<EConnectedState> getDelegateConnectedDataPoint() {
      return this.bhuAdapter.getConnectedState();
   }

   @Override
   protected BikeDataPoint<UdsIdentificationData> getBootloaderStateDataPoint() {
      return RemoteControl.INSTANCE.getDataPoints().getHeadUnitUdsIdentificationData();
   }

   @Override
   public boolean componentIsMissing() {
      EConnectedState connectedState = this.readOwn(this.getBaseAddressBook().getDataPoints().getConnectedState());
      boolean shouldBeConnected = Boolean.TRUE.equals(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getHeadUnitAvailableAtSomePoint()));
      return shouldBeConnected && !EConnectedState.isConnected(connectedState);
   }
}
