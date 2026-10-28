package com.bosch.ebike.diagnostic.bdp.domain.service.statemachine;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.LicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.CurrentLicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.SystemAliasState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.RoleTypeUnknownReason;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.DongleRole.DataPoints.CurrentDongleRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.DongleRole.DataPoints.CurrentDongleRoleUnknownReason;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.DataPoints.CurrentState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.DataPoints.IsOnlineMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.Methods.DispatchEvent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.Methods.Start;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;

@Singleton
public class StateMachineParticipant extends AbstractParticipant implements SpringStateMachine.StateChangeListener {
   private boolean stateMachineStarted = false;
   @Inject
   protected SpringStateMachine stateMachine;

   public StateMachineParticipant() {
      super(StateMachineAddress.INSTANCE, List.of(CurrentState.INSTANCE, IsOnlineMode.INSTANCE));
   }

   @Override
   protected void doInit() {
      this.stateMachine.setStateChangeListener(this);
      this.subscribeToDataPointAndRead(CurrentDongleRole.INSTANCE, this::handleDongleRoleChanged);
      this.subscribeToDataPointAndRead(AccessToken.INSTANCE, this::handleAccessTokenChanged);
      this.subscribeToDataPointAndRead(CurrentLicenseState.INSTANCE, this::onLicenseStateChange);
      this.subscribeToDataPointAndRead(SystemAliasState.INSTANCE, this::onSystemAliasStateChanged);
      this.registerMethod(Start.INSTANCE, unused -> this.startStateMachine());
      this.registerMethod(DispatchEvent.INSTANCE, this::dispatchEvent);
      this.registerDataPoint(CurrentState.INSTANCE, States.INITIAL);
      this.registerDataPoint(IsOnlineMode.INSTANCE, Boolean.FALSE);
   }

   @Override
   public void shutdown() {
      super.shutdown();
      this.stateMachine.shutdown();
   }

   private Either<ErrorResult, Boolean> dispatchEvent(Events event) {
      return Either.right(this.stateMachine.dispatch(event));
   }

   @Override
   public void stateChanged(States state) {
      this.update(CurrentState.INSTANCE, state);
      this.update(IsOnlineMode.INSTANCE, this.stateMachine.isOnlineMode());
   }

   public void handleDongleRoleChanged(RoleType roleType) {
      RoleTypeUnknownReason roleTypeUnknownReason = this.bus.read(CurrentDongleRoleUnknownReason.INSTANCE);
      this.stateMachine.setRoleTypeUnknownReason(roleTypeUnknownReason);
      this.stateMachine.setRoleType(roleType);
      if (this.stateMachineStarted) {
         this.stateMachine.dispatch(Events.TRIGGER);
      }
   }

   public void handleAccessTokenChanged(com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken accessToken) {
      this.stateMachine.setAccountRoles(accessToken == null ? null : accessToken.getRoles());
      if (this.stateMachineStarted) {
         this.stateMachine.dispatch(Events.TRIGGER);
      }
   }

   public void onLicenseStateChange(LicenseState state) {
      this.stateMachine.setLicenseState(state);
      if (this.stateMachineStarted) {
         this.stateMachine.dispatch(Events.TRIGGER);
      }
   }

   public void onSystemAliasStateChanged(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState systemAliasState) {
      this.stateMachine.setSystemAliasState(systemAliasState);
      if (this.stateMachineStarted) {
         this.stateMachine.dispatch(Events.TRIGGER);
      }
   }

   private Either<ErrorResult, Boolean> startStateMachine() {
      this.stateMachineStarted = true;
      this.stateMachine.start();
      return Either.right(Boolean.TRUE);
   }
}
