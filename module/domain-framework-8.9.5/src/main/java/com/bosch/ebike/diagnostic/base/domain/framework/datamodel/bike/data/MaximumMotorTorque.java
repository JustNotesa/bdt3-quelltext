package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data;

import com.bosch.ebike.bes3.messagebus.MaximumAvailableMotorTorque;
import com.bosch.ebike.messagebus.MessageBus.DriveUnit;

public record MaximumMotorTorque(double value, double availableAssistModes, double selectedAssistModes) {
   public MaximumMotorTorque(MaximumAvailableMotorTorque maximumAvailableMotorTorque) {
      this(
         DriveUnit.normalizeMaximumAvailableMotorTorqueProductLine(maximumAvailableMotorTorque.getProductLine()),
         DriveUnit.normalizeMaximumAvailableMotorTorqueAvailableAssistModes(maximumAvailableMotorTorque.getAvailableAssistModes()),
         DriveUnit.normalizeMaximumAvailableMotorTorqueSelectedAssistMode(maximumAvailableMotorTorque.getSelectedAssistMode())
      );
   }
}
