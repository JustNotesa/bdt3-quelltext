package com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.LicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.ImmutableParameter;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.statemachine.StateContext;
import org.springframework.statemachine.guard.Guard;

public class IbdRoleAndValidLicenseCertificateButNoSystemAlias implements Guard<States, Events> {
   private static final Logger LOGGER = LoggerFactory.getLogger(IbdRoleAndValidLicenseCertificateButNoSystemAlias.class);

   @Override
   public boolean evaluate(StateContext<States, Events> context) {
      ImmutableParameter immutableParameter = (ImmutableParameter)context.getExtendedState().getVariables().get("PARAMETER");
      SystemAliasState systemAliasState = immutableParameter.getSystemAliasState();
      LicenseState licenseState = immutableParameter.getLicenseState();
      boolean hasValidLicenseButAliasInvalid = licenseState.isLicenseValid()
         && (systemAliasState == SystemAliasState.CONFLICT || systemAliasState == SystemAliasState.NOT_SET);
      boolean result = immutableParameter.getRoleType() == RoleType.IBD && hasValidLicenseButAliasInvalid;
      LOGGER.info("IbdRoleAndValidLicenseCertificateButNoSystemAlias = {}", result);
      return result;
   }
}
