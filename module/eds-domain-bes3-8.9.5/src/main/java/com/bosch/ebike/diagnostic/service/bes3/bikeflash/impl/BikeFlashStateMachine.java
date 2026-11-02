package com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl;

import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.Message;
import org.springframework.statemachine.ExtendedState;
import org.springframework.statemachine.StateMachine;
import org.springframework.statemachine.config.StateMachineBuilder;
import org.springframework.statemachine.config.StateMachineBuilder.Builder;
import org.springframework.statemachine.config.builders.StateMachineTransitionConfigurer;
import org.springframework.statemachine.config.configurers.StateConfigurer;
import org.springframework.statemachine.listener.StateMachineListener;
import org.springframework.statemachine.state.State;
import org.springframework.statemachine.transition.Transition;

public class BikeFlashStateMachine {
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeFlashStateMachine.class);
   private final Settings settings;
   private final BikeFlashStateMachineListener listener;
   private final Set<BikeFlashStateMachineState> ssm1States = Set.of(
      BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION_BEGIN,
      BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION,
      BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION_ERROR_OCCURRED,
      BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION_END
   );
   private final Set<BikeFlashStateMachineState> ssm2States = Set.of(
      BikeFlashStateMachineState.RESET_DOWNLOADS_BEGIN,
      BikeFlashStateMachineState.RESET_DOWNLOADS,
      BikeFlashStateMachineState.START_FIRMWARE_UPLOAD,
      BikeFlashStateMachineState.FIRMWARE_UPLOAD_STARTED,
      BikeFlashStateMachineState.UPLOAD_ACTION_ERROR_OCCURRED,
      BikeFlashStateMachineState.UPLOAD_ACTION_DONE
   );
   private StateMachine<BikeFlashStateMachineState, BikeFlashStateMachineEvent> stateMachine;

   @Inject
   public BikeFlashStateMachine(@Assisted BikeFlashStateMachineListener listener, Settings settings) {
      this.listener = listener;
      this.settings = settings;
   }

   public void init() throws Exception {
      this.stateMachine = this.buildStateMachine();
      this.stateMachine.start();
   }

   private StateMachine<BikeFlashStateMachineState, BikeFlashStateMachineEvent> buildStateMachine() throws Exception {
      Builder<BikeFlashStateMachineState, BikeFlashStateMachineEvent> builder = StateMachineBuilder.builder();
      this.buildStates(builder.configureStates().withStates());
      this.buildSubStates1(builder.configureStates().withStates());
      this.buildSubStates2(builder.configureStates().withStates());
      this.buildTransitions(builder.configureTransitions());
      return builder.build();
   }

   private void buildStates(StateConfigurer<BikeFlashStateMachineState, BikeFlashStateMachineEvent> builder) {
      builder.initial(BikeFlashStateMachineState.IDLE)
         .fork(BikeFlashStateMachineState.FORK_BEGIN)
         .join(BikeFlashStateMachineState.AFTER_PARALLEL_UPLOAD_AND_SIGNING_JOIN_STATE)
         .choice(BikeFlashStateMachineState.AFTER_PARALLEL_UPLOAD_AND_SIGNING_CHOICE_STATE)
         .state(BikeFlashStateMachineState.IDLE)
         .state(BikeFlashStateMachineState.FORK_BEGIN)
         .state(BikeFlashStateMachineState.AFTER_PARALLEL_UPLOAD_AND_SIGNING_JOIN_STATE)
         .state(BikeFlashStateMachineState.AFTER_PARALLEL_UPLOAD_AND_SIGNING_CHOICE_STATE)
         .state(BikeFlashStateMachineState.CONFIGURATION_CONTAINER_UPLOAD_START)
         .state(BikeFlashStateMachineState.CONFIGURATION_CONTAINER_UPLOADING)
         .state(BikeFlashStateMachineState.OPTIONALLY_BACKUP_BDU_CONFIG)
         .state(BikeFlashStateMachineState.OPTIONALLY_DELETE_ISSUES)
         .state(BikeFlashStateMachineState.REFRESH_BRC_STATUS_BEFORE_INSTALL)
         .state(BikeFlashStateMachineState.INSTALLATION_PRECONDITIONS_CHECK)
         .state(BikeFlashStateMachineState.COMPONENT_UPDATE_OFFLINE)
         .state(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE_NO_STATUS)
         .state(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE)
         .state(BikeFlashStateMachineState.UPDATE_COMPLETE_SYSTEM_WILL_SHUTDOWN)
         .state(BikeFlashStateMachineState.UPDATE_COMPLETE_SYSTEM_MIGHT_BE_OFF)
         .state(BikeFlashStateMachineState.UPDATE_COMPLETE_SHORTENED)
         .state(BikeFlashStateMachineState.SYNTHETIC_ERROR)
         .state(BikeFlashStateMachineState.ERROR_OCCURRED)
         .state(BikeFlashStateMachineState.BEFORE_ERROR_OCCURRED);
   }

   private void buildSubStates1(StateConfigurer<BikeFlashStateMachineState, BikeFlashStateMachineEvent> builder) {
      builder.parent(BikeFlashStateMachineState.FORK_BEGIN)
         .initial(BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION_BEGIN)
         .states(this.ssm1States)
         .end(BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION_END);
   }

   private void buildSubStates2(StateConfigurer<BikeFlashStateMachineState, BikeFlashStateMachineEvent> builder) {
      builder.parent(BikeFlashStateMachineState.FORK_BEGIN)
         .initial(BikeFlashStateMachineState.RESET_DOWNLOADS_BEGIN)
         .states(this.ssm2States)
         .end(BikeFlashStateMachineState.UPLOAD_ACTION_DONE);
   }

   private void buildTransitions(StateMachineTransitionConfigurer<BikeFlashStateMachineState, BikeFlashStateMachineEvent> configureTransitions) throws Exception {
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.IDLE)
         .event(BikeFlashStateMachineEvent.COMPONENT_UPDATE_PROGRESS)
         .target(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE)
         .guard(context -> this.listener.isUpdateRunningOnBike())
         .action(context -> this.listener.handleRunningBikeUpdateAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.IDLE)
         .event(BikeFlashStateMachineEvent.START_FLASH_PROCESS)
         .target(BikeFlashStateMachineState.FORK_BEGIN);
      configureTransitions.withFork()
         .source(BikeFlashStateMachineState.FORK_BEGIN)
         .target(BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION_BEGIN)
         .target(BikeFlashStateMachineState.RESET_DOWNLOADS_BEGIN);
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION_BEGIN)
         .target(BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION)
         .action(context -> this.listener.triggerCreateCcfsAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION)
         .event(BikeFlashStateMachineEvent.CCFS_CREATED)
         .target(BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION_END);

      for (BikeFlashStateMachineState ssm1State : this.ssm1States) {
         configureTransitions.withExternal()
            .source(ssm1State)
            .event(BikeFlashStateMachineEvent.ERROR_SUB1)
            .target(BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION_ERROR_OCCURRED);
      }

      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.RESET_DOWNLOADS_BEGIN)
         .target(BikeFlashStateMachineState.RESET_DOWNLOADS)
         .action(context -> this.listener.resetDownloadsAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.RESET_DOWNLOADS)
         .event(BikeFlashStateMachineEvent.DOWNLOADS_RESET)
         .target(BikeFlashStateMachineState.START_FIRMWARE_UPLOAD)
         .action(context -> this.listener.uploadFirmwaresAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.START_FIRMWARE_UPLOAD)
         .event(BikeFlashStateMachineEvent.FIRMWARE_UPLOAD_WAS_STARTED)
         .target(BikeFlashStateMachineState.FIRMWARE_UPLOAD_STARTED);
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.FIRMWARE_UPLOAD_STARTED)
         .event(BikeFlashStateMachineEvent.FIRMWARE_UPLOAD_FINISHED)
         .target(BikeFlashStateMachineState.UPLOAD_ACTION_DONE);

      for (BikeFlashStateMachineState ssm2State : this.ssm2States) {
         configureTransitions.withExternal()
            .source(ssm2State)
            .event(BikeFlashStateMachineEvent.ERROR_SUB2)
            .target(BikeFlashStateMachineState.UPLOAD_ACTION_ERROR_OCCURRED);
      }

      configureTransitions.withJoin()
         .source(BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION_END)
         .source(BikeFlashStateMachineState.UPLOAD_ACTION_DONE)
         .target(BikeFlashStateMachineState.AFTER_PARALLEL_UPLOAD_AND_SIGNING_JOIN_STATE);
      configureTransitions.withJoin()
         .source(BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION_ERROR_OCCURRED)
         .target(BikeFlashStateMachineState.BEFORE_ERROR_OCCURRED);
      configureTransitions.withJoin().source(BikeFlashStateMachineState.UPLOAD_ACTION_ERROR_OCCURRED).target(BikeFlashStateMachineState.BEFORE_ERROR_OCCURRED);
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.BEFORE_ERROR_OCCURRED)
         .target(BikeFlashStateMachineState.ERROR_OCCURRED)
         .action(context -> this.listener.onErrorAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.AFTER_PARALLEL_UPLOAD_AND_SIGNING_JOIN_STATE)
         .target(BikeFlashStateMachineState.AFTER_PARALLEL_UPLOAD_AND_SIGNING_CHOICE_STATE);
      configureTransitions.withChoice()
         .source(BikeFlashStateMachineState.AFTER_PARALLEL_UPLOAD_AND_SIGNING_CHOICE_STATE)
         .first(BikeFlashStateMachineState.ERROR_OCCURRED, context -> this.listener.isBikeDisconnected())
         .last(BikeFlashStateMachineState.CONFIGURATION_CONTAINER_UPLOAD_START);
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.CONFIGURATION_CONTAINER_UPLOAD_START)
         .target(BikeFlashStateMachineState.CONFIGURATION_CONTAINER_UPLOADING)
         .action(context -> this.listener.uploadNextConfigurationContainerAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.CONFIGURATION_CONTAINER_UPLOADING)
         .event(BikeFlashStateMachineEvent.CONFIGURATION_CONTAINER_UPLOAD_PROGRESS)
         .target(BikeFlashStateMachineState.CONFIGURATION_CONTAINER_UPLOADING)
         .action(context -> this.listener.uploadNextConfigurationContainerAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.CONFIGURATION_CONTAINER_UPLOADING)
         .event(BikeFlashStateMachineEvent.CONFIGURATION_CONTAINERS_UPLOADED)
         .target(BikeFlashStateMachineState.OPTIONALLY_BACKUP_BDU_CONFIG)
         .action(action -> this.listener.backupBduConfigAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.OPTIONALLY_BACKUP_BDU_CONFIG)
         .event(BikeFlashStateMachineEvent.CONFIG_BACKUP_DONE)
         .target(BikeFlashStateMachineState.OPTIONALLY_DELETE_ISSUES)
         .action(action -> this.listener.optionallyDeleteIssuesAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.OPTIONALLY_DELETE_ISSUES)
         .event(BikeFlashStateMachineEvent.ISSUES_DELETED_OR_SKIPPED)
         .target(BikeFlashStateMachineState.REFRESH_BRC_STATUS_BEFORE_INSTALL)
         .action(action -> this.listener.refreshSoftwareInstallationComponentInformationAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.REFRESH_BRC_STATUS_BEFORE_INSTALL)
         .event(BikeFlashStateMachineEvent.BRC_PRECONDITIONS_UPDATE_DONE)
         .target(BikeFlashStateMachineState.INSTALLATION_PRECONDITIONS_CHECK)
         .action(action -> this.listener.checkPreconditionsAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.INSTALLATION_PRECONDITIONS_CHECK)
         .event(BikeFlashStateMachineEvent.INSTALLATION_PRECONDITIONS_OK)
         .target(BikeFlashStateMachineState.COMPONENT_UPDATE_OFFLINE)
         .action(context -> this.listener.applyFirmwaresAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.COMPONENT_UPDATE_OFFLINE)
         .event(BikeFlashStateMachineEvent.ALL_FIRMWARE_UP_TO_DATE)
         .target(BikeFlashStateMachineState.UPDATE_COMPLETE_SYSTEM_MIGHT_BE_OFF)
         .action(context -> this.listener.setCompletedAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.COMPONENT_UPDATE_OFFLINE)
         .event(BikeFlashStateMachineEvent.STARTED_APPLYING_FIRMWARES)
         .target(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE);
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.COMPONENT_UPDATE_OFFLINE)
         .event(BikeFlashStateMachineEvent.SHORTENED_FLASHING_ACTIVE)
         .target(BikeFlashStateMachineState.UPDATE_COMPLETE_SHORTENED)
         .action(context -> this.listener.setCompletedAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE)
         .event(BikeFlashStateMachineEvent.SHORTENED_FLASHING_ACTIVE)
         .target(BikeFlashStateMachineState.UPDATE_COMPLETE_SHORTENED)
         .action(context -> this.listener.setCompletedAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.COMPONENT_UPDATE_OFFLINE)
         .event(BikeFlashStateMachineEvent.BRC_CONNECTED)
         .guard(e -> this.listener.getParticipantData().getUpdateStatus() == null)
         .target(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE_NO_STATUS);
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.COMPONENT_UPDATE_OFFLINE)
         .event(BikeFlashStateMachineEvent.BRC_CONNECTED)
         .guard(e -> this.listener.getParticipantData().getUpdateStatus() != null)
         .target(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE);
      configureTransitions.withInternal()
         .source(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE_NO_STATUS)
         .timerOnce(this.settings.get(Setting.BrcUpdateStatusTimeout))
         .action(context -> this.listener.statemachineTimeoutNoBrcReconnectAction("messagebus communication"));
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE_NO_STATUS)
         .event(BikeFlashStateMachineEvent.COMPONENT_UPDATE_PROGRESS)
         .target(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE)
         .action(context -> this.listener.onUpdateStatusChangedAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE_NO_STATUS)
         .event(BikeFlashStateMachineEvent.BRC_DISCONNECTED)
         .target(BikeFlashStateMachineState.COMPONENT_UPDATE_OFFLINE);
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE)
         .event(BikeFlashStateMachineEvent.BRC_DISCONNECTED)
         .target(BikeFlashStateMachineState.COMPONENT_UPDATE_OFFLINE);
      configureTransitions.withInternal()
         .source(BikeFlashStateMachineState.COMPONENT_UPDATE_OFFLINE)
         .timerOnce(this.settings.get(Setting.BrcSelfUpdateTimeout))
         .action(context -> this.listener.statemachineTimeoutNoBrcReconnectAction("reconnect"));
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE)
         .event(BikeFlashStateMachineEvent.COMPONENT_UPDATE_PROGRESS)
         .target(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE)
         .action(context -> this.listener.onUpdateStatusChangedAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE)
         .event(BikeFlashStateMachineEvent.BIKE_UPDATE_DONE)
         .target(BikeFlashStateMachineState.UPDATE_COMPLETE_SYSTEM_WILL_SHUTDOWN)
         .action(context -> this.listener.delayedShutdownAfterSuccessfulUpdateAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.UPDATE_COMPLETE_SYSTEM_WILL_SHUTDOWN)
         .event(BikeFlashStateMachineEvent.BRC_DISCONNECTED)
         .target(BikeFlashStateMachineState.UPDATE_COMPLETE_SYSTEM_MIGHT_BE_OFF)
         .action(context -> this.listener.setCompletedAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.UPDATE_COMPLETE_SYSTEM_MIGHT_BE_OFF)
         .event(BikeFlashStateMachineEvent.CLEAR_PROGRESS_ISSUED)
         .target(BikeFlashStateMachineState.IDLE)
         .action(context -> this.listener.resetStateAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.IDLE)
         .event(BikeFlashStateMachineEvent.ENTER_SYNTHETIC_ERROR)
         .target(BikeFlashStateMachineState.SYNTHETIC_ERROR)
         .action(action -> this.listener.failProgressOnBikeErrorAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.ERROR_OCCURRED)
         .event(BikeFlashStateMachineEvent.CLEAR_PROGRESS_ISSUED)
         .target(BikeFlashStateMachineState.IDLE)
         .action(context -> this.listener.resetStateAction());
      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.UPDATE_COMPLETE_SHORTENED)
         .event(BikeFlashStateMachineEvent.CLEAR_PROGRESS_ISSUED)
         .target(BikeFlashStateMachineState.IDLE)
         .action(context -> this.listener.resetStateAction());
      HashSet<BikeFlashStateMachineState> notDefaultErrorTransition = new HashSet<>(
         Set.of(
            BikeFlashStateMachineState.IDLE,
            BikeFlashStateMachineState.FORK_BEGIN,
            BikeFlashStateMachineState.AFTER_PARALLEL_UPLOAD_AND_SIGNING_JOIN_STATE,
            BikeFlashStateMachineState.BEFORE_ERROR_OCCURRED
         )
      );
      notDefaultErrorTransition.addAll(this.ssm1States);
      notDefaultErrorTransition.addAll(this.ssm2States);

      for (BikeFlashStateMachineState bikeFlashStateMachineState : BikeFlashStateMachineState.values()) {
         if (!notDefaultErrorTransition.contains(bikeFlashStateMachineState)) {
            configureTransitions.withExternal()
               .source(bikeFlashStateMachineState)
               .event(BikeFlashStateMachineEvent.ERROR)
               .target(BikeFlashStateMachineState.BEFORE_ERROR_OCCURRED);
         }
      }

      configureTransitions.withExternal()
         .source(BikeFlashStateMachineState.IDLE)
         .event(BikeFlashStateMachineEvent.ERROR)
         .target(BikeFlashStateMachineState.IDLE)
         .action(context -> LOGGER.error("Received error at IDLE", new Exception()));

      for (BikeFlashStateMachineState it : Set.of(
         BikeFlashStateMachineState.CONFIGURATION_CONTAINER_UPLOAD_START,
         BikeFlashStateMachineState.CONFIGURATION_CONTAINER_UPLOADING,
         BikeFlashStateMachineState.OPTIONALLY_BACKUP_BDU_CONFIG,
         BikeFlashStateMachineState.OPTIONALLY_DELETE_ISSUES,
         BikeFlashStateMachineState.REFRESH_BRC_STATUS_BEFORE_INSTALL,
         BikeFlashStateMachineState.COMPONENT_UPDATE_OFFLINE
      )) {
         configureTransitions.withExternal()
            .source(it)
            .event(BikeFlashStateMachineEvent.BRC_DISCONNECTED)
            .target(BikeFlashStateMachineState.BEFORE_ERROR_OCCURRED);
      }

      for (BikeFlashStateMachineState it : this.ssm1States) {
         configureTransitions.withExternal()
            .source(it)
            .event(BikeFlashStateMachineEvent.BRC_DISCONNECTED_SUB1)
            .target(BikeFlashStateMachineState.CREATE_CCFS_FROM_CONFIGURATION_ERROR_OCCURRED);
      }

      for (BikeFlashStateMachineState it : this.ssm2States) {
         configureTransitions.withExternal()
            .source(it)
            .event(BikeFlashStateMachineEvent.BRC_DISCONNECTED_SUB2)
            .target(BikeFlashStateMachineState.UPLOAD_ACTION_ERROR_OCCURRED);
      }
   }

   protected State<BikeFlashStateMachineState, BikeFlashStateMachineEvent> getInitialState() {
      return this.stateMachine.getInitialState();
   }

   protected ExtendedState getExtendedState() {
      return this.stateMachine.getExtendedState();
   }

   protected String getId() {
      return this.stateMachine.getId();
   }

   protected void start() {
      this.stateMachine.start();
   }

   protected void stop() {
      this.stateMachine.stop();
   }

   protected boolean sendEvent(Message<BikeFlashStateMachineEvent> event) {
      return this.stateMachine.sendEvent(event);
   }

   protected boolean sendEvent(BikeFlashStateMachineEvent event) {
      return this.stateMachine.sendEvent(event);
   }

   protected State<BikeFlashStateMachineState, BikeFlashStateMachineEvent> getState() {
      return this.stateMachine.getState();
   }

   protected Collection<State<BikeFlashStateMachineState, BikeFlashStateMachineEvent>> getStates() {
      return this.stateMachine.getStates();
   }

   protected Collection<Transition<BikeFlashStateMachineState, BikeFlashStateMachineEvent>> getTransitions() {
      return this.stateMachine.getTransitions();
   }

   protected boolean isComplete() {
      return this.stateMachine.isComplete();
   }

   protected void addStateListener(StateMachineListener<BikeFlashStateMachineState, BikeFlashStateMachineEvent> listener) {
      this.stateMachine.addStateListener(listener);
   }

   protected void removeStateListener(StateMachineListener<BikeFlashStateMachineState, BikeFlashStateMachineEvent> listener) {
      this.stateMachine.removeStateListener(listener);
   }

   public interface Provider {
      BikeFlashStateMachine get(BikeFlashStateMachineListener listener);
   }
}
