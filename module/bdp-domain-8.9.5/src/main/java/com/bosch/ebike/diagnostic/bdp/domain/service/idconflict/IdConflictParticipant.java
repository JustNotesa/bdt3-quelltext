package com.bosch.ebike.diagnostic.bdp.domain.service.idconflict;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict.DataPoints.IsIdConflictPresent;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import java.util.List;

public abstract class IdConflictParticipant extends AbstractParticipant {
   protected IdConflictParticipant() {
      super(IdConflict.INSTANCE, List.of(IsIdConflictPresent.INSTANCE));
   }

   @Override
   protected void doInit() {
      this.updateIdConflictState();
      this.subscribeToDataPoint(DriveUnit.INSTANCE.getDataPoints().getBikeId(), (java.util.function.Consumer) uuid -> this.updateIdConflictState());
      this.subscribeToDataPoint(RemoteControl.INSTANCE.getDataPoints().getBikeId(), (java.util.function.Consumer) uuid -> this.updateIdConflictState());
      this.subscribeToDataPoint(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), (java.util.function.Consumer) connectedState -> this.updateIdConflictState());
   }

   private void updateIdConflictState() {
      this.update(IsIdConflictPresent.INSTANCE, this.isIdConflictPresent());
   }

   protected abstract boolean isIdConflictPresent();
}
