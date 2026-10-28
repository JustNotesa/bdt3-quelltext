package com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.ImmutableParameter;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.statemachine.StateContext;
import org.springframework.statemachine.guard.Guard;

public class IsDongleRole implements Guard<States, Events> {
   private static final Logger LOGGER = LoggerFactory.getLogger(IsDongleRole.class);
   private RoleType expectedRoleType = RoleType.UNKNOWN;

   public IsDongleRole(RoleType expectedRoleType) {
      this.expectedRoleType = expectedRoleType;
   }

   @Override
   public boolean evaluate(StateContext<States, Events> context) {
      ImmutableParameter parameter = (ImmutableParameter)context.getExtendedState().getVariables().get("PARAMETER");
      boolean result = parameter.getRoleType() == this.expectedRoleType;
      LOGGER.debug("IsDongleRole({}) is {}", this.expectedRoleType, result);
      return result;
   }
}
