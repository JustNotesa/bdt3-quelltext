package com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.ImmutableParameter;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.statemachine.StateContext;
import org.springframework.statemachine.guard.Guard;

public class ValidRoleIbdAndValidAccountSpOrOem implements Guard<States, Events> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ValidRoleIbdAndValidAccountSpOrOem.class);

   @Override
   public boolean evaluate(StateContext<States, Events> context) {
      ImmutableParameter immutableParameter = (ImmutableParameter)context.getExtendedState().getVariables().get("PARAMETER");
      boolean result = false;
      if (immutableParameter.getRoleType() == RoleType.IBD && immutableParameter.getAccountRoles() != null) {
         result = immutableParameter.getAccountRoles().contains(RoleType.OEM) || immutableParameter.getAccountRoles().contains(RoleType.SP);
      }

      LOGGER.debug("ValidRoleIbdAndValidAccountSpOrOem = {}", result);
      return result;
   }
}
