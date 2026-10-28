package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.bes3.messagebus.SafeShortString;
import com.bosch.ebike.bes3.messagebus.SafeUint16;
import com.bosch.ebike.bes3.messagebus.String15Message;
import com.bosch.ebike.bes3.messagebus.TestResultEnumMessage;
import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.bes3.messagebus.VectorOf5StringsWithLength15;
import com.bosch.ebike.diagnostic.base.domain.bike.util.mapping.AntiLockBrakeSystemControlProductCodeTypeVariantMapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem.AntiLockBrakeSystemMethods;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.AntiLockBrakeSystemMessageBusWrapper;
import com.bosch.ebike.diagnostic.common.common.ConversionsKt;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BasAdapter;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

@Singleton
public class AntiLockBrakeSystemParticipant extends ComponentParticipant<AntiLockBrakeSystem> {
   @Inject
   protected AntiLockBrakeSystemMessageBusWrapper messageBusWrapper;
   @Inject
   protected Bes3BasAdapter basAdapter;

   @Inject
   public AntiLockBrakeSystemParticipant(ComponentAddresses componentAddresses) {
      super(AntiLockBrakeSystem.INSTANCE, List.of(), AntiLockBrakeSystemControlProductCodeTypeVariantMapper.INSTANCE, componentAddresses);
   }

   @NotNull
   protected AntiLockBrakeSystemMessageBusWrapper getMessageBusWrapper() {
      return this.messageBusWrapper;
   }

   @Override
   protected void doInit() {
      super.doInit();
      AntiLockBrakeSystemDataPoints absDps = this.getBaseAddressBook().getDataPoints();
      AntiLockBrakeSystemMethods methods = this.getBaseAddressBook().getMethods();
      AntiLockBrakeSystemMessageBusWrapper mb = this.getMessageBusWrapper();
      this.registerBikeDataPoint(absDps.getAbsMode(), mb.getAbsMode(), String15Message::getValue);
      this.registerBikeDataPoint(absDps.getAvailableAbsModes(), mb.getAvailableAbsModes(), VectorOf5StringsWithLength15::getValueList);
      this.registerBikeDataPoint(absDps.getNumberOfSoftwareUpdates(), mb.getNumberOfSoftwareUpdates(), ConversionsKt.ushortToInt());
      this.registerBikeDataPoint(absDps.getAbsReleasedAfterAssembly(), mb.getAbsReleasedAfterAssembly());
      this.registerBikeDataPoint(
         true, true, absDps.getRearWheelSpeedSensorAssemblyTest(), mb.getRearWheelSpeedSensorAssemblyTest(), TestResultEnumMessage::getValue
      );
      this.registerBikeDataPoint(
         true, true, absDps.getFrontWheelSpeedSensorAssemblyTest(), mb.getFrontWheelSpeedSensorAssemblyTest(), TestResultEnumMessage::getValue
      );
      this.registerBikeDataPoint(absDps.getSignalLampControl(), mb.getSignalLampControl());
      this.registerBikeDataPoint(absDps.getAbsCalibrationType(), mb.getAbsCalibrationType(), SafeShortString::getType);
      this.registerBikeDataPoint(absDps.getFrontBrakeFoundation(), mb.getFrontBrakeFoundation(), SafeShortString::getType);
      this.registerBikeDataPoint(absDps.getFrontBrakeDiscSize(), mb.getFrontBrakeDiscSize(), SafeUint16::getValue);
      this.registerBikeDataPoint(absDps.getFrontWheelCircumference(), mb.getFrontWheelCircumference(), it -> it.getValue() / 10.0);
      this.registerBikeRpc(methods.getTriggerFrontWheelSpeedSensorAssemblyTest(), mb.getTriggerFrontWheelSpeedSensorAssemblyTest());
      this.registerBikeRpc(methods.getTriggerRearWheelSpeedSensorAssemblyTest(), mb.getTriggerRearWheelSpeedSensorAssemblyTest());
      this.registerBikeRpc(methods.getResetWheelSpeedSensorAssemblyTestResult(), mb.getResetWheelSpeedSensorAssemblyTestResult());
      this.registerBikeDataPoint(absDps.getIsTwoChannelSystem(), mb.isTwoChannelSystem());
      this.registerBikeDataPoint(
         absDps.getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper(),
         mb.getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper(),
         SafeUint16::getValue
      );
      this.registerBikeDataPoint(
         absDps.getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem(),
         mb.getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem(),
         SafeUint16::getValue
      );
      this.registerBikeDataPoint(absDps.getFeaturePropertiesRelease3(), mb.getAntiLockBrakeSystemFeaturePropertiesRelease3());
   }

   @NotNull
   @Override
   protected Flow<EConnectedState> getDelegateConnectedDataPoint() {
      return this.basAdapter.getConnectedState();
   }

   @Override
   protected BikeDataPoint<UdsIdentificationData> getBootloaderStateDataPoint() {
      return RemoteControl.INSTANCE.getDataPoints().getAntiLockBrakeSystemUdsIdentificationData();
   }

   @Override
   public boolean componentIsMissing() {
      boolean shouldBeConnected = Boolean.TRUE.equals(this.bus.read(DriveUnit.INSTANCE.getDataPoints().getFrontAntiLockBrakeSystemAssembled()));
      EConnectedState connectedState = this.readOwn(this.getBaseAddressBook().getDataPoints().getConnectedState());
      return shouldBeConnected && !EConnectedState.isConnected(connectedState);
   }
}
