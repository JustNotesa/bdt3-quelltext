package com.bosch.ebike.diagnostic.bdp.domain.service.statemachine;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.LicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.RoleTypeUnknownReason;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.github.klangfarbe.statechart.Parameter;
import java.util.List;

public class ImmutableParameter extends Parameter {
   private final RoleType roleType;
   private final RoleTypeUnknownReason roleTypeUnknownReason;
   private final List<RoleType> accountRoles;
   private final LicenseState licenseState;
   private final SystemAliasState systemAliasState;

   public ImmutableParameter(StatechartParameter statechartParameter) {
      this.roleType = statechartParameter.getRoleType();
      this.roleTypeUnknownReason = statechartParameter.getRoleTypeUnknownReason();
      this.accountRoles = statechartParameter.getAccountRoles();
      this.licenseState = statechartParameter.getLicenseState();
      this.systemAliasState = statechartParameter.getSystemAliasState();
   }

   public LicenseState getLicenseState() {
      return this.licenseState;
   }

   public RoleType getRoleType() {
      return this.roleType;
   }

   public RoleTypeUnknownReason getRoleTypeUnkownReason() {
      return this.roleTypeUnknownReason;
   }

   public List<RoleType> getAccountRoles() {
      return this.accountRoles;
   }

   public SystemAliasState getSystemAliasState() {
      return this.systemAliasState;
   }
}
