package com.bosch.ebike.diagnostic.bdp.domain.service.statemachine;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.LicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.RoleTypeUnknownReason;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.github.klangfarbe.statechart.Parameter;
import java.util.List;

public class StatechartParameter extends Parameter {
   private RoleType roleType;
   private RoleTypeUnknownReason roleTypeUnknownReason;
   private List<RoleType> accountRoles;
   private LicenseState licenseState;
   private SystemAliasState systemAliasState;

   public StatechartParameter(RoleType roleType, RoleTypeUnknownReason roleTypeUnknownReason, List<RoleType> accountRoles, LicenseState licenseState) {
      this.roleType = roleType;
      this.roleTypeUnknownReason = roleTypeUnknownReason;
      this.accountRoles = accountRoles;
      this.licenseState = licenseState;
   }

   public void setRoleType(RoleType roleType) {
      this.roleType = roleType;
   }

   public RoleType getRoleType() {
      return this.roleType;
   }

   public void setRoleTypeUnknownReason(RoleTypeUnknownReason roleTypeUnknownReason) {
      this.roleTypeUnknownReason = roleTypeUnknownReason;
   }

   public RoleTypeUnknownReason getRoleTypeUnknownReason() {
      return this.roleTypeUnknownReason;
   }

   public void setAccountRoles(List<RoleType> accountRoles) {
      this.accountRoles = accountRoles;
   }

   public List<RoleType> getAccountRoles() {
      return this.accountRoles;
   }

   public LicenseState getLicenseState() {
      return this.licenseState;
   }

   public void setLicenseState(LicenseState licenseState) {
      this.licenseState = licenseState;
   }

   public SystemAliasState getSystemAliasState() {
      return this.systemAliasState;
   }

   public void setSystemAliasState(SystemAliasState newState) {
      this.systemAliasState = newState;
   }
}
