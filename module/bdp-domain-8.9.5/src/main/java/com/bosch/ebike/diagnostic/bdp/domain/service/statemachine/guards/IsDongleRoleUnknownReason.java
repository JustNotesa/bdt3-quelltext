package com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.RoleTypeUnknownReason;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.ImmutableParameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.statemachine.StateContext;
import org.springframework.statemachine.guard.Guard;

public class IsDongleRoleUnknownReason implements Guard<States, Events> {
   private static final Logger LOGGER = LoggerFactory.getLogger(IsDongleRoleUnknownReason.class);
   private RoleTypeUnknownReason expectedRoleTypeUnknownReason = RoleTypeUnknownReason.UNKNOWN;

   public IsDongleRoleUnknownReason(RoleTypeUnknownReason expectedRoleTypeUnknownReason) {
      this.expectedRoleTypeUnknownReason = expectedRoleTypeUnknownReason;
   }

   @Override
   public boolean evaluate(StateContext<States, Events> context) {
      ImmutableParameter parameter = (ImmutableParameter)context.getExtendedState().getVariables().get("PARAMETER");
      boolean result = parameter.getRoleTypeUnkownReason() == this.expectedRoleTypeUnknownReason;
      LOGGER.debug("IsDongleRoleUnknownReason({}) is {}", this.expectedRoleTypeUnknownReason, result);
      return result;
   }
}
