package com.bosch.ebike.diagnostic.bdp.domain.service.statemachine;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.LicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.SystemAliasState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.RoleTypeUnknownReason;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards.IbdRoleAndOfflineAndLicenseExpired;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards.IbdRoleAndValidLicenseCertificate;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards.IbdRoleAndValidLicenseCertificateButNoSystemAlias;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards.IsDongleRole;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards.IsDongleRoleUnknownReason;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards.ValidRoleAndValidAccountDoMatchAndIfIbdLicenseCertificateIsValid;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards.ValidRoleIbdAndValidAccountDoMatchAndLicenseCertificateIsInvalid;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards.ValidRoleIbdAndValidAccountSpOrOem;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards.ValidRoleNotWorkerAndAccountUnknown;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards.ValidRoleNotWorkerAndValidAccountDoNotMatch;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.guards.ValidRoleWorkerAndAccountNotOem;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.google.inject.Singleton;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.Message;
import org.springframework.statemachine.StateContext;
import org.springframework.statemachine.StateMachine;
import org.springframework.statemachine.config.StateMachineBuilder;
import org.springframework.statemachine.config.StateMachineBuilder.Builder;
import org.springframework.statemachine.config.builders.StateMachineTransitionConfigurer;
import org.springframework.statemachine.config.configurers.StateConfigurer;
import org.springframework.statemachine.listener.StateMachineListener;
import org.springframework.statemachine.state.State;
import org.springframework.statemachine.transition.Transition;

@Singleton
public class SpringStateMachine implements StateMachineListener<States, Events> {
   private static final Logger LOGGER = LoggerFactory.getLogger(SpringStateMachine.class);
   StatechartParameter statechartParameter;
   States currentState = States.INITIAL;
   SpringStateMachine.StateChangeListener stateChangeListener;
   StateMachine<States, Events> stateMachine;

   public SpringStateMachine() throws Exception {
      this.statechartParameter = new StatechartParameter(RoleType.UNKNOWN, RoleTypeUnknownReason.UNKNOWN, null, LicenseState.LICENSE_INVALID_OTHER);
      this.currentState = null;
      this.stateMachine = this.buildMachine();
      this.stateMachine.getExtendedState().getVariables().put("PARAMETER", new ImmutableParameter(this.statechartParameter));
      this.stateMachine.addStateListener(this);
   }

   public void shutdown() {
      this.stateMachine.stop();
   }

   public StateMachine<States, Events> buildMachine() throws Exception {
      Builder<States, Events> builder = StateMachineBuilder.builder();
      this.buildStates(builder.configureStates().withStates());
      this.buildTransitions(builder.configureTransitions());
      return builder.build();
   }

   private void buildStates(@NotNull StateConfigurer<States, Events> stateConfigurer) throws Exception {
      stateConfigurer.initial(States.RUNNING)
         .state(States.RUNNING)
         .and()
         .withStates()
         .parent(States.RUNNING)
         .initial(States.RUNNING_START)
         .choice(States.RUNNING_CHOICE_CHECK_ROLE)
         .state(States.ROLE_UNKNOWN)
         .state(States.ROLE_KNOWN);
      this.buildRoleUnknownStates(stateConfigurer);
      this.buildRoleKnownStates(stateConfigurer);
   }

   private void buildTransitions(@NotNull StateMachineTransitionConfigurer<States, Events> stateMachineTransitionConfigurer) throws Exception {
      stateMachineTransitionConfigurer.withExternal()
         .source(States.RUNNING)
         .target(States.RUNNING_CHOICE_CHECK_ROLE)
         .event(Events.TRIGGER)
         .and()
         .withExternal()
         .source(States.RUNNING_START)
         .target(States.RUNNING_CHOICE_CHECK_ROLE)
         .and()
         .withChoice()
         .source(States.RUNNING_CHOICE_CHECK_ROLE)
         .first(States.ROLE_UNKNOWN, new IsDongleRole(RoleType.UNKNOWN))
         .last(States.ROLE_KNOWN_CHOICE);
      this.buildRoleUnknownTransitions(stateMachineTransitionConfigurer);
      this.buildRoleKnownTransitions(stateMachineTransitionConfigurer);
   }

   private void buildRoleUnknownStates(@NotNull StateConfigurer<States, Events> stateConfigurer) throws Exception {
      stateConfigurer.and()
         .withStates()
         .parent(States.ROLE_UNKNOWN)
         .initial(States.ROLE_UNKNOWN_START)
         .state(States.ROLE_UNKNOWN_START)
         .choice(States.ROLE_UNKNOWN_CHOICE)
         .state(States.ROLE_UNKNOWN_MULTIPLE_DONGLES)
         .state(States.ROLE_UNKNOWN_OEM_WORKER_NO_DONGLE);
   }

   private void buildRoleUnknownTransitions(@NotNull StateMachineTransitionConfigurer<States, Events> stateMachineTransitionConfigurer) throws Exception {
      stateMachineTransitionConfigurer.withExternal()
         .source(States.ROLE_UNKNOWN_START)
         .target(States.ROLE_UNKNOWN_CHOICE)
         .and()
         .withChoice()
         .source(States.ROLE_UNKNOWN_CHOICE)
         .first(States.ROLE_UNKNOWN_MULTIPLE_DONGLES, new IsDongleRoleUnknownReason(RoleTypeUnknownReason.MULTIPLE_DONGLES))
         .last(States.ROLE_UNKNOWN_OEM_WORKER_NO_DONGLE);
   }

   private void buildRoleKnownStates(@NotNull StateConfigurer<States, Events> stateConfigurer) throws Exception {
      stateConfigurer.and()
         .withStates()
         .parent(States.ROLE_KNOWN)
         .initial(States.ROLE_KNOWN_START)
         .state(States.ROLE_KNOWN_START)
         .choice(States.ROLE_KNOWN_CHOICE)
         .state(States.LOGGED_OUT)
         .state(States.LOGIN_FAILED)
         .state(States.LOGGED_IN)
         .state(States.OFFLINE_MODE)
         .state(States.LOGGED_OUT_IBD_LICENSE_EXPIRED)
         .state(States.IBD_NO_VALID_LICENSE);
      this.buildLoggedOutStates(stateConfigurer);
      this.buildLoggedInStates(stateConfigurer);
      this.buildLoginFailedStates(stateConfigurer);
      this.buildOfflineStates(stateConfigurer);
   }

   private void buildRoleKnownTransitions(@NotNull StateMachineTransitionConfigurer<States, Events> stateMachineTransitionConfigurer) throws Exception {
      stateMachineTransitionConfigurer.withExternal()
         .source(States.ROLE_KNOWN_START)
         .target(States.ROLE_KNOWN_CHOICE)
         .and()
         .withExternal()
         .source(States.LOGGED_OUT)
         .target(States.OFFLINE_MODE_CHOICE)
         .event(Events.REQUEST_OFFLINE_MODE)
         .guard(new IbdRoleAndValidLicenseCertificate())
         .and()
         .withExternal()
         .source(States.LOGGED_OUT)
         .target(States.OFFLINE_MODE_CHOICE)
         .event(Events.REQUEST_OFFLINE_MODE)
         .guard(new IsDongleRole(RoleType.OEM))
         .and()
         .withChoice()
         .source(States.ROLE_KNOWN_CHOICE)
         .first(States.LOGIN_FAILED_CHOICE, new ValidRoleNotWorkerAndValidAccountDoNotMatch())
         .then(States.LOGGED_IN_CHOICE, new ValidRoleAndValidAccountDoMatchAndIfIbdLicenseCertificateIsValid())
         .then(States.IBD_NO_VALID_LICENSE, new ValidRoleIbdAndValidAccountDoMatchAndLicenseCertificateIsInvalid())
         .then(States.LOGGED_OUT_IBD_LICENSE_EXPIRED, new IbdRoleAndOfflineAndLicenseExpired())
         .then(States.LOGGED_OUT_CHOICE, new ValidRoleNotWorkerAndAccountUnknown())
         .then(States.OFFLINE_MODE_CHOICE, new ValidRoleWorkerAndAccountNotOem())
         .last(States.INVALID);
      this.buildLoggedOutTransitions(stateMachineTransitionConfigurer);
      this.buildLoggedInTransitions(stateMachineTransitionConfigurer);
      this.buildLoginFailedTransitions(stateMachineTransitionConfigurer);
      this.buildOfflineModeTransitions(stateMachineTransitionConfigurer);
   }

   private void buildLoggedOutStates(@NotNull StateConfigurer<States, Events> stateConfigurer) throws Exception {
      stateConfigurer.and()
         .withStates()
         .parent(States.LOGGED_OUT)
         .initial(States.LOGGED_OUT_START)
         .choice(States.LOGGED_OUT_CHOICE)
         .state(States.LOGGED_OUT_OEM)
         .state(States.LOGGED_OUT_IBD)
         .state(States.LOGGED_OUT_SP);
   }

   private void buildLoggedOutTransitions(@NotNull StateMachineTransitionConfigurer<States, Events> stateMachineTransitionConfigurer) throws Exception {
      stateMachineTransitionConfigurer.withExternal()
         .source(States.LOGGED_OUT_START)
         .target(States.LOGGED_OUT_CHOICE)
         .and()
         .withChoice()
         .source(States.LOGGED_OUT_CHOICE)
         .first(States.LOGGED_OUT_OEM, new IsDongleRole(RoleType.OEM))
         .then(States.LOGGED_OUT_SP, new IsDongleRole(RoleType.SP))
         .last(States.LOGGED_OUT_IBD);
   }

   private void buildLoggedInStates(@NotNull StateConfigurer<States, Events> stateConfigurer) throws Exception {
      stateConfigurer.and()
         .withStates()
         .parent(States.LOGGED_IN)
         .initial(States.LOGGED_IN_START)
         .choice(States.LOGGED_IN_CHOICE)
         .state(States.LOGGED_IN_OEM)
         .state(States.LOGGED_IN_IBD)
         .state(States.LOGGED_IN_IBD_NO_SYSTEM_ALIAS)
         .state(States.LOGGED_IN_SP)
         .state(States.LOGGED_IN_OEM_WORKER);
   }

   private void buildLoggedInTransitions(@NotNull StateMachineTransitionConfigurer<States, Events> stateMachineTransitionConfigurer) throws Exception {
      stateMachineTransitionConfigurer.withExternal()
         .source(States.LOGGED_IN_START)
         .target(States.LOGGED_IN_CHOICE)
         .and()
         .withChoice()
         .source(States.LOGGED_IN_CHOICE)
         .first(States.LOGGED_IN_OEM, new IsDongleRole(RoleType.OEM))
         .then(States.LOGGED_IN_SP, new IsDongleRole(RoleType.SP))
         .then(States.LOGGED_IN_OEM_WORKER, new IsDongleRole(RoleType.OEM_WORKER))
         .then(States.LOGGED_IN_IBD_NO_SYSTEM_ALIAS, new IbdRoleAndValidLicenseCertificateButNoSystemAlias())
         .last(States.LOGGED_IN_IBD);
   }

   private void buildLoginFailedStates(@NotNull StateConfigurer<States, Events> stateConfigurer) throws Exception {
      stateConfigurer.and()
         .withStates()
         .parent(States.LOGIN_FAILED)
         .initial(States.LOGIN_FAILED_START)
         .choice(States.LOGIN_FAILED_CHOICE)
         .state(States.LOGIN_FAILED_IBD)
         .state(States.LOGIN_FAILED_OEM)
         .state(States.LOGIN_FAILED_SP)
         .state(States.LOGIN_FAILED_OEM_OR_SP_DONGLE_EXPECTED);
   }

   private void buildLoginFailedTransitions(@NotNull StateMachineTransitionConfigurer<States, Events> stateMachineTransitionConfigurer) throws Exception {
      stateMachineTransitionConfigurer.withExternal()
         .source(States.LOGIN_FAILED_START)
         .target(States.LOGIN_FAILED_CHOICE)
         .and()
         .withChoice()
         .source(States.LOGIN_FAILED_CHOICE)
         .first(States.LOGIN_FAILED_OEM_OR_SP_DONGLE_EXPECTED, new ValidRoleIbdAndValidAccountSpOrOem())
         .then(States.LOGIN_FAILED_IBD, new IsDongleRole(RoleType.IBD))
         .then(States.LOGIN_FAILED_SP, new IsDongleRole(RoleType.SP))
         .last(States.LOGIN_FAILED_OEM);
   }

   private void buildOfflineStates(@NotNull StateConfigurer<States, Events> stateConfigurer) throws Exception {
      stateConfigurer.and()
         .withStates()
         .parent(States.OFFLINE_MODE)
         .initial(States.OFFLINE_MODE_START)
         .choice(States.OFFLINE_MODE_CHOICE)
         .state(States.OFFLINE_MODE_IBD)
         .state(States.OFFLINE_MODE_OEM)
         .state(States.OFFLINE_MODE_WORKER);
   }

   private void buildOfflineModeTransitions(@NotNull StateMachineTransitionConfigurer<States, Events> stateMachineTransitionConfigurer) throws Exception {
      stateMachineTransitionConfigurer.withExternal()
         .source(States.OFFLINE_MODE_START)
         .target(States.OFFLINE_MODE_CHOICE)
         .and()
         .withChoice()
         .source(States.OFFLINE_MODE_CHOICE)
         .first(States.OFFLINE_MODE_IBD, new IsDongleRole(RoleType.IBD))
         .then(States.OFFLINE_MODE_OEM, new IsDongleRole(RoleType.OEM))
         .then(States.OFFLINE_MODE_WORKER, new IsDongleRole(RoleType.OEM_WORKER))
         .last(States.INVALID);
   }

   public void setRoleType(RoleType roleType) {
      LOGGER.info("Setting RoleType to {}", roleType);
      this.statechartParameter.setRoleType(roleType);
   }

   public void setRoleTypeUnknownReason(RoleTypeUnknownReason roleTypeUnknownReason) {
      LOGGER.info("Setting RoleTypeUnknownReason to {}", roleTypeUnknownReason);
      this.statechartParameter.setRoleTypeUnknownReason(roleTypeUnknownReason);
   }

   public void setAccountRoles(List<RoleType> accountRoles) {
      LOGGER.info("Setting AccountRoles to {}", accountRoles);
      this.statechartParameter.setAccountRoles(accountRoles);
   }

   public void setLicenseState(LicenseState state) {
      LOGGER.info("Setting LicenseCertificateValid to {}", state);
      this.statechartParameter.setLicenseState(state);
   }

   public States getCurrentState() {
      return this.currentState;
   }

   public void setStateChangeListener(SpringStateMachine.StateChangeListener stateChangeListener) {
      this.stateChangeListener = stateChangeListener;
   }

   public void setSystemAliasState(SystemAliasState systemAliasState) {
      LOGGER.info("Setting SystemAliasState to {}", systemAliasState);
      this.statechartParameter.setSystemAliasState(systemAliasState);
   }

   void setCurrentState(States currentState) {
      if (this.currentState != currentState) {
         LOGGER.info("Setting CurrentState to {}", currentState);
         this.currentState = currentState;
         if (this.stateChangeListener != null) {
            this.stateChangeListener.stateChanged(this.currentState);
         }
      }
   }

   public boolean isOnlineMode() {
      Boolean isOnlineMode = Boolean.FALSE;
      if (this.currentState.name().startsWith(States.LOGGED_IN.name())) {
         isOnlineMode = Boolean.TRUE;
      }

      LOGGER.info("isOnlineMode returns {}", isOnlineMode);
      return isOnlineMode;
   }

   public boolean dispatch(Events event) {
      LOGGER.info("Dispatching event {}", event);
      this.stateMachine.getExtendedState().getVariables().put("PARAMETER", new ImmutableParameter(this.statechartParameter));
      boolean eventAccepted = this.stateMachine.sendEvent(event);
      if (!eventAccepted) {
         LOGGER.error("Dispatching event {} failed!", event);
      }

      return eventAccepted;
   }

   public void start() {
      this.stateMachine.getExtendedState().getVariables().put("PARAMETER", new ImmutableParameter(this.statechartParameter));
      this.stateMachine.start();
   }

   @Override
   public void stateChanged(State<States, Events> from, State<States, Events> to) {
      LOGGER.debug("Changed from {} to {}  ", from == null ? null : from.getIds(), to.getIds());
   }

   @Override
   public void stateEntered(State<States, Events> state) {
      LOGGER.debug("Entered State {}, is pseudo {}, isSimple = {} ", state.getIds(), state.getPseudoState() != null, state.isSimple());
      if (state.getPseudoState() == null) {
         Iterator<States> statesIterator = state.getIds().iterator();
         States tempCurrentState = States.INITIAL;

         while (statesIterator.hasNext()) {
            tempCurrentState = statesIterator.next();
         }

         this.setCurrentState(tempCurrentState);
      }
   }

   @Override
   public void stateExited(State<States, Events> state) {
   }

   @Override
   public void eventNotAccepted(Message<Events> event) {
   }

   @Override
   public void transition(Transition<States, Events> transition) {
   }

   @Override
   public void transitionStarted(Transition<States, Events> transition) {
   }

   @Override
   public void transitionEnded(Transition<States, Events> transition) {
   }

   @Override
   public void stateMachineStarted(StateMachine<States, Events> stateMachine) {
   }

   @Override
   public void stateMachineStopped(StateMachine<States, Events> stateMachine) {
   }

   @Override
   public void stateMachineError(StateMachine<States, Events> stateMachine, Exception exception) {
   }

   @Override
   public void extendedStateChanged(Object key, Object value) {
   }

   @Override
   public void stateContext(StateContext<States, Events> stateContext) {
   }

   public interface StateChangeListener {
      void stateChanged(States state);
   }
}
