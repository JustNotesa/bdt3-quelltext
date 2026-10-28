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

public class ValidRoleAndValidAccountDoMatchAndIfIbdLicenseCertificateIsValid implements Guard<States, Events> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ValidRoleAndValidAccountDoMatchAndIfIbdLicenseCertificateIsValid.class);

   @Override
   public boolean evaluate(StateContext<States, Events> context) {
      ImmutableParameter immutableParameter = (ImmutableParameter)context.getExtendedState().getVariables().get("PARAMETER");
      boolean result = false;
      if (immutableParameter.getRoleType() != RoleType.UNKNOWN && immutableParameter.getAccountRoles() != null) {
         RoleType requiredRole = immutableParameter.getRoleType() == RoleType.OEM_WORKER ? RoleType.OEM : immutableParameter.getRoleType();
         result = immutableParameter.getAccountRoles().contains(requiredRole);
         if (requiredRole == RoleType.IBD && result) {
            LicenseState state = immutableParameter.getLicenseState();
            result = state.isLicenseValid();
         }
      }

      LOGGER.debug("ValidRoleAndValidAccountDoMatchAndIfIbdLicenseCertificateIsValid = {}", result);
      return result;
   }
}
