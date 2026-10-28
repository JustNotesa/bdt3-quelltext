package com.bosch.ebike.diagnostic.bdp.domain.service.toolupdatemanager;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpUpdateState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.RunningDownloadInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.LatestBdpVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetLatestBdpVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.DataPoints.AvailableUpdateInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.DataPoints.RunningOrCompletedDownload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.DataPoints.UpdateManagerState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Errors.DownloadAlreadyRunning;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Errors.DownloadCancelled;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Errors.UpdateCheckSkipped;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Events.DownloadComplete;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Methods.CancelBdpDownload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Methods.ClearDownloadIfErrorneous;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Methods.ClearDownloadedInstaller;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Methods.StartBdpDownload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Methods.StartInstallation;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Methods.TriggerUpdateCheck;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.BdpUpdate;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpHelper;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskStarter;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.AppUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import com.google.inject.Provider;
import com.vdurmont.semver4j.Semver;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.Unit;
import okhttp3.Call;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ToolUpdateParticipant extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(ToolUpdateParticipant.class);
   private static final Duration CHECK_FOR_UPDATES_INITIAL_DELAY = Duration.ZERO;
   private static final Duration CHECK_FOR_UPDATE_PERIOD = Duration.of(12L, ChronoUnit.HOURS);
   @Inject
   protected AppUtils appUtils;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   protected Provider<HttpHelper> httpHelperProvider;
   private Task<Either<ErrorResult, LatestBdpVersionInfo>> updateTask;
   private Task<Void> updateScheduleTask;
   protected ZonedDateTime lastSuccessfulBdpUpdateCheck = null;
   private Call runningDownload;
   private CompletableFuture<Either<ErrorResult, LatestBdpVersionInfo>> updateTaskResult;

   public ToolUpdateParticipant() {
      super(ToolUpdate.INSTANCE, List.of(AvailableUpdateInfo.INSTANCE, UpdateManagerState.INSTANCE, RunningOrCompletedDownload.INSTANCE));
   }

   @Override
   protected void doInit() {
      this.registerMethod(StartBdpDownload.INSTANCE, u -> this.startBdpDownload());
      this.registerMethodWrapped(TriggerUpdateCheck.INSTANCE, u -> this.checkForUpdate());
      this.registerMethod(StartInstallation.INSTANCE, u -> this.startInstallation());
      this.registerMethodWrapped(CancelBdpDownload.INSTANCE, u -> {
         this.cancelBdpDownload();
         return Unit.INSTANCE;
      });
      this.registerMethodWrapped(ClearDownloadIfErrorneous.INSTANCE, u -> this.clearDownloadIfErrorneous());
      this.registerMethod(ClearDownloadedInstaller.INSTANCE, u -> this.clearDownloadedInstaller());
      Runnable checkForUpdateAfterStateChange = () -> {
         Boolean isLoggedIn = this.bus.read(IsLoggedIn.INSTANCE);
         RoleType currentRole = this.bus.read(CurrentRole.INSTANCE);
         LOGGER.trace("on change, isLoggedIn={}, currentRole={}", isLoggedIn, currentRole);
         if (Boolean.TRUE.equals(isLoggedIn) && currentRole == RoleType.IBD) {
            ZonedDateTime now = ZonedDateTime.now();
            ZonedDateTime lastSuccess = this.getLastSuccessfulBdpUpdateCheck();
            if (lastSuccess == null || lastSuccess.isBefore(now.minus(CHECK_FOR_UPDATE_PERIOD))) {
               this.checkForUpdate();
            }
         }
      };
      this.subscribeToDataPoint(CurrentRole.INSTANCE, (java.util.function.Consumer) ignore -> checkForUpdateAfterStateChange.run());
      this.subscribeToDataPoint(IsLoggedIn.INSTANCE, (java.util.function.Consumer) ignore -> checkForUpdateAfterStateChange.run());
      this.scheduleCheckForUpdates(CHECK_FOR_UPDATES_INITIAL_DELAY);
   }

   @Override
   public void shutdown() {
      this.cancelUpdateTask();
   }

   protected synchronized CompletableFuture<Either<ErrorResult, LatestBdpVersionInfo>> checkForUpdate() {
      if (this.updateTaskResult == null) {
         CompletableFuture<Either<ErrorResult, LatestBdpVersionInfo>> future = this.updateTaskResult = new CompletableFuture<>();
         this.updateTask = this.createUpdateTask().onDone((result, error) -> {
            synchronized (this) {
               if (error instanceof InterruptedException) {
                  future.complete(Either.left(new Interrupted("update check interrupted")));
               } else if (error != null) {
                  future.complete(Either.left(new ExceptionThrown(error)));
               } else {
                  future.complete(result);
               }

               this.scheduleCheckForUpdates(CHECK_FOR_UPDATE_PERIOD);
               this.updateTaskResult = null;
            }
         }).execute();
      }

      LOGGER.trace("start updateTask, re-schedule after success");
      return this.updateTaskResult;
   }

   private synchronized void scheduleCheckForUpdates(Duration initialDelay) {
      this.cancelUpdateScheduleTask();
      LOGGER.trace("schedule updateTask({})", initialDelay);
      this.updateScheduleTask = this.taskFactory.create(this::checkForUpdate).executeWithDelay(initialDelay.toMillis());
   }

   private synchronized void cancelUpdateScheduleTask() {
      if (this.updateScheduleTask != null) {
         this.updateScheduleTask.cancelNow();
         this.updateScheduleTask = null;
      }
   }

   protected Either<ErrorResult, SubscribableProgress> startBdpDownload() {
      LOGGER.trace("start BDP download");
      return this.runningDownload != null
         ? Either.left(DownloadAlreadyRunning.INSTANCE)
         : this.bus
            .rpcSync(GetLatestBdpVersionInfo.INSTANCE)
            .observeLeft(EitherUtils.log(LOGGER, "Error determining latest BDP version"))
            .andThen(
               latestVersion -> this.getLocalBdpDownloadPath(latestVersion.getLatestVersion())
                  .mapRight(path -> Files.exists(path) ? SubscribableProgress.completed() : this.doStartDownload(latestVersion, path))
            );
   }

   @NotNull
   private SubscribableProgress doStartDownload(LatestBdpVersionInfo latestVersion, Path downloadPath) {
      HttpHelper http = this.httpHelperProvider.get();
      this.update(UpdateManagerState.INSTANCE, BdpUpdateState.UPDATES_DOWNLOADING);
      Path downloadingTempPath = downloadPath.resolveSibling(downloadPath.getFileName().toString() + ".part");
      LOGGER.trace("start BDP update download");
      AccessToken token = this.bus.read(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken.INSTANCE);
      SubscribableProgress progress = new SubscribableProgress();
      this.update(RunningOrCompletedDownload.INSTANCE, new RunningDownloadInfo(progress, latestVersion));
      this.runningDownload = http.downloadFileAsync(
         latestVersion.getDownloadUrl(),
         latestVersion.getDownloadSize(),
         downloadingTempPath,
         () -> this.onDownloadComplete(downloadPath, downloadingTempPath),
         e -> this.onDownloadCancelled(downloadingTempPath, e),
         this::onDownloadProgress,
         token
      );
      return progress;
   }

   private synchronized void onDownloadProgress(double p) {
      LOGGER.trace("download progress: {}", p);
      RunningDownloadInfo runningDownloadProgress = this.readOwn(RunningOrCompletedDownload.INSTANCE);
      if (runningDownloadProgress != null) {
         runningDownloadProgress.getSubscribableProgress().setProgress(p);
      }
   }

   private synchronized void onDownloadComplete(Path downloadPath, Path downloadingTempPath) {
      LOGGER.info("Download of BDP update successful");
      RunningDownloadInfo runningDownloadProgress = this.readOwn(RunningOrCompletedDownload.INSTANCE);

      try {
         Files.move(downloadingTempPath, downloadPath);
         if (runningDownloadProgress != null) {
            runningDownloadProgress.getSubscribableProgress().setCompleted(true);
         }

         this.update(UpdateManagerState.INSTANCE, BdpUpdateState.UPDATE_DOWNLOAD_FINISHED);
         this.bus.publish(DownloadComplete.INSTANCE, Unit.INSTANCE);
         this.runningDownload = null;
      } catch (IOException e) {
         LOGGER.error("Error moving downloaded file to result file", e);
         if (runningDownloadProgress != null) {
            runningDownloadProgress.getSubscribableProgress().setAbortedReason(new ExceptionThrown(e));
         }

         try {
            Files.deleteIfExists(downloadingTempPath);
         } catch (IOException ex) {
            LOGGER.warn("Error deleting temporary file", ex);
         }

         this.update(UpdateManagerState.INSTANCE, BdpUpdateState.UPDATE_DOWNLOAD_ERROR);
      }
   }

   private synchronized void onDownloadCancelled(Path downloadingTempPath, ErrorResult e) {
      EitherUtils.log(LOGGER, e, "Error on download of BDP");
      RunningDownloadInfo runningDownloadProgress = this.readOwn(RunningOrCompletedDownload.INSTANCE);

      try {
         Files.deleteIfExists(downloadingTempPath);
      } catch (IOException ex) {
         LOGGER.warn("Error deleting temporary file", ex);
      }

      if (runningDownloadProgress != null) {
         runningDownloadProgress.getSubscribableProgress().setAbortedReason(e);
      }

      this.update(UpdateManagerState.INSTANCE, BdpUpdateState.UPDATE_DOWNLOAD_ERROR);
      this.runningDownload = null;
   }

   synchronized void cancelBdpDownload() {
      RunningDownloadInfo runningDownloadProgress = this.readOwn(RunningOrCompletedDownload.INSTANCE);
      if (runningDownloadProgress != null) {
         runningDownloadProgress.getSubscribableProgress().setAbortedReason(DownloadCancelled.INSTANCE);
         this.update(RunningOrCompletedDownload.INSTANCE, null);
      }

      if (this.runningDownload != null) {
         this.runningDownload.cancel();
         this.runningDownload = null;
      }
   }

   synchronized Unit clearDownloadIfErrorneous() {
      RunningDownloadInfo runningDownloadProgress = this.readOwn(RunningOrCompletedDownload.INSTANCE);
      if (runningDownloadProgress != null && runningDownloadProgress.getSubscribableProgress().isAborted()) {
         this.update(RunningOrCompletedDownload.INSTANCE, null);
      }

      return Unit.INSTANCE;
   }

   Either<ErrorResult, Unit> clearDownloadedInstaller() {
      LatestBdpVersionInfo bdpUpdateInfo = this.readOwn(AvailableUpdateInfo.INSTANCE);
      if (bdpUpdateInfo == null) {
         String msg = "Invalid state: bdpUpdateInfo is null!";
         LOGGER.error(msg);
         return Either.left(new ErrorMessage(msg));
      } else {
         return this.getLocalBdpDownloadPath(bdpUpdateInfo.getLatestVersion()).andThen(path -> {
            try {
               Files.deleteIfExists(path);
               return Either.right(Unit.INSTANCE);
            } catch (IOException e) {
               return Either.left(new ExceptionThrown(e));
            }
         });
      }
   }

   Either<ErrorResult, Unit> startInstallation() {
      LOGGER.trace("start installation");
      this.update(UpdateManagerState.INSTANCE, BdpUpdateState.IDLE);
      return this.startDownloadedInstaller().observeRight(u -> this.appUtils.shutdown(0));
   }

   TaskStarter<Either<ErrorResult, LatestBdpVersionInfo>> createUpdateTask() {
      return this.taskFactory.create().backgroundCompute(this::isBdpUpdateAvailable).onSuccess(result -> {
         BdpUpdateState newState = result.andThen(this::handleBdpUpdateCheckResult).observeLeft(e -> {
            EitherUtils.log(LOGGER, e, "Error getting version infos");
            this.update(UpdateManagerState.INSTANCE, BdpUpdateState.IDLE);
         }).orElse(BdpUpdateState.IDLE);
         this.update(UpdateManagerState.INSTANCE, newState);
      });
   }

   private Either<ErrorResult, LatestBdpVersionInfo> isBdpUpdateAvailable() {
      LOGGER.trace("doCheck");
      Boolean isLoggedIn = this.bus.read(IsLoggedIn.INSTANCE);
      RoleType currentRole = this.bus.read(CurrentRole.INSTANCE);
      if (currentRole == RoleType.IBD && isLoggedIn) {
         LOGGER.trace("check for updates...");
         this.update(UpdateManagerState.INSTANCE, BdpUpdateState.SEARCHING_FOR_UPDATES);
         return this.bus
            .rpcSync(GetLatestBdpVersionInfo.INSTANCE)
            .observeLeft(EitherUtils.log(LOGGER, "Error checking for BDP updates"))
            .observeRight(isUpdateAvailable -> {
               this.lastSuccessfulBdpUpdateCheck = ZonedDateTime.now();
               LOGGER.info("is update available: {}", isUpdateAvailable);
            });
      } else {
         return Either.left(UpdateCheckSkipped.INSTANCE);
      }
   }

   private synchronized Either<ErrorResult, BdpUpdateState> handleBdpUpdateCheckResult(LatestBdpVersionInfo versionInfo) {
      if (!versionInfo.getUpdateAvailable()) {
         return Either.right(BdpUpdateState.IDLE);
      }

      LatestBdpVersionInfo oldInfo = this.readOwn(AvailableUpdateInfo.INSTANCE);
      Semver newVersion = versionInfo.getLatestVersion();
      if (oldInfo == null || oldInfo.getLatestVersion().isLowerThan(newVersion)) {
         this.cancelBdpDownload();
         this.update(AvailableUpdateInfo.INSTANCE, versionInfo);
      }

      return this.getLocalBdpDownloadPath(newVersion).mapRight(p -> Files.exists(p) ? BdpUpdateState.UPDATE_DOWNLOAD_FINISHED : BdpUpdateState.IDLE);
   }

   private synchronized void cancelUpdateTask() {
      if (this.updateTask != null) {
         this.updateTask.cancelNow();
         this.updateTask = null;
      }
   }

   private Either<ErrorResult, Path> getLocalBdpDownloadPath(Semver version) {
      return this.bus.rpcSync(BdpUpdate.INSTANCE).mapRight(localDownloadPath -> {
         String fileName = "bdp-v" + version + ".exe";
         return localDownloadPath.resolve(fileName);
      });
   }

   private Either<ErrorResult, Unit> startDownloadedInstaller() {
      LatestBdpVersionInfo bdpUpdateInfo = this.readOwn(AvailableUpdateInfo.INSTANCE);
      if (bdpUpdateInfo == null) {
         String msg = "Invalid state: bdpUpdateInfo is null!";
         LOGGER.error(msg);
         return Either.left(new ErrorMessage(msg));
      } else {
         return this.getLocalBdpDownloadPath(bdpUpdateInfo.getLatestVersion()).andThen(path -> {
            String command = path.toAbsolutePath().toString();
            LOGGER.info("Starting downloaded installer for BDP update: '{}'", command);

            try {
               this.appUtils.executeAsWindowsProcess(command);
            } catch (IOException e) {
               return Either.left(new ExceptionThrown(e));
            }

            return Either.right(Unit.INSTANCE);
         });
      }
   }

   public ZonedDateTime getLastSuccessfulBdpUpdateCheck() {
      return this.lastSuccessfulBdpUpdateCheck;
   }
}
