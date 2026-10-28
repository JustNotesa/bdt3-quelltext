package com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.LicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.ImmutableParameter;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.statemachine.StateContext;
import org.springframework.statemachine.guard.Guard;

public class IbdRoleAndOfflineAndLicenseExpired implements Guard<States, Events> {
   private static final Logger LOGGER = LoggerFactory.getLogger(IbdRoleAndOfflineAndLicenseExpired.class);

   @Override
   public boolean evaluate(StateContext<States, Events> context) {
      ImmutableParameter immutableParameter = (ImmutableParameter)context.getExtendedState().getVariables().get("PARAMETER");
      boolean isExpired = immutableParameter.getLicenseState() == LicenseState.LICENSE_INVALID_EXPIRED;
      boolean isIbdRole = immutableParameter.getRoleType() == RoleType.IBD || immutableParameter.getRoleType() == RoleType.IBD_OFFLINE;
      boolean result = isIbdRole && isExpired;
      LOGGER.info("IbdRoleAndOfflineAndLicenseExpired = {}", result);
      return result;
   }
}
