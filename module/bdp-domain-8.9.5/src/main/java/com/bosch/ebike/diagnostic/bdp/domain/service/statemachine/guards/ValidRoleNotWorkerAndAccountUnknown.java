package com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.ImmutableParameter;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.statemachine.StateContext;
import org.springframework.statemachine.guard.Guard;

public class ValidRoleNotWorkerAndAccountUnknown implements Guard<States, Events> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ValidRoleNotWorkerAndAccountUnknown.class);

   @Override
   public boolean evaluate(StateContext<States, Events> context) {
      ImmutableParameter immutableParameter = (ImmutableParameter)context.getExtendedState().getVariables().get("PARAMETER");
      boolean result = immutableParameter.getRoleType() != RoleType.UNKNOWN
         && immutableParameter.getRoleType() != RoleType.OEM_WORKER
         && immutableParameter.getAccountRoles() == null;
      LOGGER.debug("ValidRoleNotWorkerAndAccountUnknown = {}", result);
      return result;
   }
}
