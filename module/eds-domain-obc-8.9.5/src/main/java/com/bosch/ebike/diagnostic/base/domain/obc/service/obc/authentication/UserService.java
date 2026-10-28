package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.authentication;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.DataPoints.CurrentState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.AvailableRoles;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.UserName;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.WorkerMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.Methods.SetWorkerModeForCurrentSessionOnly;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.Methods.SetWorkerModeForNextSessionOnly;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class UserService extends AbstractParticipant {
   protected static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);
   @Inject
   private Settings settings;

   @Inject
   protected UserService() {
      super(UserAddress.INSTANCE, List.of(AvailableRoles.INSTANCE, CurrentRole.INSTANCE, UserName.INSTANCE, WorkerMode.INSTANCE, IsLoggedIn.INSTANCE));
   }

   @Override
   protected void doInit() {
      this.initDataPoints();
      this.registerMethods();
      this.setupSubscriptions();
   }

   private void initDataPoints() {
      this.update(CurrentRole.INSTANCE, RoleType.UNKNOWN);
      this.update(AvailableRoles.INSTANCE, List.of());
      this.update(UserName.INSTANCE, "");
      this.update(IsLoggedIn.INSTANCE, false);
      this.setWorkerDeskSetting(this.getWorkerDeskModeFromSettings());
   }

   private void registerMethods() {
      this.registerMethodWrapped(SetWorkerModeForCurrentSessionOnly.INSTANCE, this::setWorkerModeForCurrentSessionOnly);
      this.registerMethodWrapped(SetWorkerModeForNextSessionOnly.INSTANCE, this::setWorkerModeForNextSessionOnly);
   }

   private Unit setWorkerModeForCurrentSessionOnly(Boolean newWorkerMode) {
      this.setWorkerDeskSetting(newWorkerMode);
      return Unit.INSTANCE;
   }

   private Unit setWorkerModeForNextSessionOnly(Boolean newWorkerMode) {
      this.settings.put(Setting.WorkerDesk, Boolean.TRUE.equals(newWorkerMode));
      return Unit.INSTANCE;
   }

   private boolean getWorkerDeskModeFromSettings() {
      return this.settings.get(Setting.WorkerDesk);
   }

   private void setupSubscriptions() {
      this.subscribeToDataPointAndRead(AccessToken.INSTANCE, this::handleTokenUpdate);
      this.subscribeToDataPointAndRead(CurrentState.INSTANCE, this::handleState);
   }

   private Unit handleState(States a) {
      RoleType newRole;
      if (a == null) {
         newRole = RoleType.UNKNOWN;
      } else {
         switch (a) {
            case ROLE_UNKNOWN_OEM_WORKER_NO_DONGLE:
            case OFFLINE_MODE_WORKER:
            case LOGGED_IN_OEM_WORKER:
               newRole = RoleType.OEM_WORKER;
               break;
            case OFFLINE_MODE_OEM:
               newRole = RoleType.OEM_OFFLINE;
               break;
            case LOGGED_IN_OEM:
            case LOGGED_OUT_OEM:
            case LOGIN_FAILED_OEM:
               newRole = RoleType.OEM;
               break;
            case LOGGED_IN_SP:
            case LOGGED_OUT_SP:
            case LOGIN_FAILED_SP:
               newRole = RoleType.SP;
               break;
            case OFFLINE_MODE_IBD:
            case LOGGED_OUT_IBD_LICENSE_EXPIRED:
               newRole = RoleType.IBD_OFFLINE;
               break;
            case LOGGED_IN_IBD:
            case LOGGED_OUT_IBD:
            case LOGIN_FAILED_IBD:
            case IBD_NO_VALID_LICENSE:
            case LOGGED_IN_IBD_NO_SYSTEM_ALIAS:
               newRole = RoleType.IBD;
               break;
            default:
               newRole = RoleType.UNKNOWN;
         }
      }

      RoleType oldRole = this.readOwn(CurrentRole.INSTANCE);
      if (oldRole != newRole) {
         this.update(CurrentRole.INSTANCE, newRole);
      }

      return Unit.INSTANCE;
   }

   protected void setWorkerDeskSetting(Boolean newValue) {
      LOGGER.info("Setting workerMode to {}", newValue);
      this.update(WorkerMode.INSTANCE, newValue);
   }

   private void handleTokenUpdate(com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken token) {
      this.tokenToAvailableRoles(token);
      this.tokenToIsLoggedIn(token);
      this.tokenToEmail(token);
   }

   private void tokenToIsLoggedIn(com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken token) {
      boolean newValue = token != null;
      Boolean oldValue = this.readOwn(IsLoggedIn.INSTANCE);
      if (oldValue == null || newValue != oldValue) {
         this.update(IsLoggedIn.INSTANCE, newValue);
      }
   }

   private void tokenToEmail(com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken token) {
      if (token == null) {
         this.update(UserName.INSTANCE, "");
      } else {
         String mail = token.getUserEmail();
         this.update(UserName.INSTANCE, mail);
      }
   }

   protected void tokenToAvailableRoles(com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken token) {
      if (token == null) {
         this.update(AvailableRoles.INSTANCE, List.of());
      } else {
         List<RoleType> roles = token.getRoles();
         LOGGER.info("Available roles: {}", roles);
         this.update(AvailableRoles.INSTANCE, roles);
      }
   }
}
