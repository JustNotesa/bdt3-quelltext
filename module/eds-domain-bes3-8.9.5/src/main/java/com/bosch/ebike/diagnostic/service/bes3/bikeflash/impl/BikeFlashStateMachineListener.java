package com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\u0007H&J\b\u0010\u000b\u001a\u00020\u0007H&J\b\u0010\f\u001a\u00020\u0007H&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u000eH&J\b\u0010\u0010\u001a\u00020\u0007H&J\b\u0010\u0011\u001a\u00020\u0007H&J\b\u0010\u0012\u001a\u00020\u0007H&J\b\u0010\u0013\u001a\u00020\u0007H&J\b\u0010\u0014\u001a\u00020\u0007H&J\b\u0010\u0015\u001a\u00020\u0007H&J\b\u0010\u0016\u001a\u00020\u0007H&J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u0007H&J\b\u0010\u001b\u001a\u00020\u0007H&J\b\u0010\u001c\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashStateMachineListener;",
         "",
         "participantData",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashParticipantData;",
         "getParticipantData",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashParticipantData;",
         "applyFirmwaresAction",
         "",
         "backupBduConfigAction",
         "checkPreconditionsAction",
         "delayedShutdownAfterSuccessfulUpdateAction",
         "failProgressOnBikeErrorAction",
         "handleRunningBikeUpdateAction",
         "isBikeDisconnected",
         "",
         "isUpdateRunningOnBike",
         "onErrorAction",
         "onUpdateStatusChangedAction",
         "optionallyDeleteIssuesAction",
         "refreshSoftwareInstallationComponentInformationAction",
         "resetDownloadsAction",
         "resetStateAction",
         "setCompletedAction",
         "statemachineTimeoutNoBrcReconnectAction",
         "expectedAction",
         "",
         "triggerCreateCcfsAction",
         "uploadFirmwaresAction",
         "uploadNextConfigurationContainerAction",
         "eds-domain-bes3"
   }
)
public interface BikeFlashStateMachineListener {
   boolean isUpdateRunningOnBike();

   void handleRunningBikeUpdateAction();

   void triggerCreateCcfsAction();

   void resetDownloadsAction();

   void refreshSoftwareInstallationComponentInformationAction();

   void checkPreconditionsAction();

   void uploadFirmwaresAction();

   void onErrorAction();

   boolean isBikeDisconnected();

   void uploadNextConfigurationContainerAction();

   void backupBduConfigAction();

   void optionallyDeleteIssuesAction();

   void applyFirmwaresAction();

   void setCompletedAction();

   @NotNull
   BikeFlashParticipantData getParticipantData();

   void statemachineTimeoutNoBrcReconnectAction(@NotNull String expectedAction);

   void onUpdateStatusChangedAction();

   void delayedShutdownAfterSuccessfulUpdateAction();

   void resetStateAction();

   void failProgressOnBikeErrorAction();
}
