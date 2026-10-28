package com.bosch.ebike.diagnostic.bdp.domain.service.idconflict;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.google.inject.Singleton;
import java.util.Objects;
import java.util.UUID;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class IdConflictParticipantImpl extends IdConflictParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(IdConflictParticipantImpl.class);
   public static final String ID_NOT_CONFIGURED = "00000000-0000-0000-0000-000000000000";

   @Override
   public boolean isIdConflictPresent() {
      boolean result = this.doesBrcIdDiffer();
      LOGGER.debug("isIdConflictPresent() = '{}'", result);
      return result;
   }

   private boolean doesBrcIdDiffer() {
      UUID duId = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getBikeId());
      UUID brcId = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBikeId());
      EConnectedState connected = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getConnectedState());
      return EConnectedState.isConnected(connected) && !Objects.isNull(duId) && !StringUtils.equals("00000000-0000-0000-0000-000000000000", duId.toString())
         ? !duId.equals(brcId)
         : false;
   }
}
