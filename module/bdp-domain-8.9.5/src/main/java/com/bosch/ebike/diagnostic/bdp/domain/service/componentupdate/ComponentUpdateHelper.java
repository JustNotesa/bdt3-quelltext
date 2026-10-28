package com.bosch.ebike.diagnostic.bdp.domain.service.componentupdate;

import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.common.file.Resource.PathBased;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress.WithTimeout;
import com.bosch.ebike.diagnostic.domain.common.resource.api.LbtpAdapter;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistry.Methods.RegisterResource;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashFlags;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.TransferDetails;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashUploadArgs.Direct;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import javax.inject.Inject;
import org.apache.commons.codec.digest.DigestUtils;
import org.bouncycastle.util.encoders.Hex;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentUpdateHelper {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentUpdateHelper.class);
   private static final Pattern filenameValidator = Pattern.compile("[0-9a-fA-F]{32}\\.(ccf|ucf)");
   private final Bus bus;
   private final TaskFactory taskFactory;
   private final Settings settings;
   private final BikeFlashService bikeFlashService;
   private final Bes3BusBikeInformationService bes3Bike;
   private final LbtpAdapter lbtpAdapter;

   @Inject
   public ComponentUpdateHelper(
      Bus bus, TaskFactory taskFactory, Settings settings, BikeFlashService bikeFlashService, Bes3BusBikeInformationService bes3Bike, LbtpAdapter lbtpAdapter
   ) {
      this.bus = bus;
      this.taskFactory = taskFactory;
      this.settings = settings;
      this.bikeFlashService = bikeFlashService;
      this.bes3Bike = bes3Bike;
      this.lbtpAdapter = lbtpAdapter;
   }

   public SubscribableProgress uploadComponentUpdateFilesAsync(List<Path> componentUpdateFiles, TransferDetails details, boolean forceFlash) {
      return componentUpdateFiles.stream()
         .map(this::pathToResource)
         .collect(EitherUtils.setCollectDirect())
         .<SubscribableProgress>andThen(
            resources -> this.getAllConnectedComponents().andThen(components -> this.uploadResourcesAsync(components, resources, details, forceFlash))
         )
         .<SubscribableProgress>mapRight(this::handleUpdateResultWithTimeout)
         .orElseGet(SubscribableProgress::failed);
   }

   @NotNull
   private WithTimeout handleUpdateResultWithTimeout(SubscribableProgress progress) {
      Long timeout = this.settings.get(Setting.TimeoutApplyUpdates);
      timeout = timeout == null ? 600000L : timeout;
      WithTimeout progressWithTimeout = new WithTimeout(this.taskFactory, progress, timeout);
      progress.subscribeAndReadAborted(aborted -> {
         if (aborted != null) {
            this.lbtpAdapter.resetStateMachine().handleLeft(EitherUtils.log(LOGGER, "Error resetting LBTP state machine"));
         }
      });
      progress.subscribeAndReadCompleted(completed -> {
         if (Boolean.TRUE.equals(completed)) {
            progressWithTimeout.setCompleted(true);
         }
      });
      progressWithTimeout.init();
      return progressWithTimeout;
   }

   private Either<ErrorResult, SubscribableProgress> uploadResourcesAsync(
      List<Bes3Component> components, Set<Resource> resources, TransferDetails details, boolean forceFlash
   ) {
      Direct args = new Direct(
         new HashSet<>(components),
         resources,
         Set.of(),
         null,
         new BikeFlashFlags(true, true, false, forceFlash, this.settings.get(Setting.IbdFlashSuccessBikeShutdownWaitMs))
      );
      return this.bikeFlashService.uploadAndApplyResources(args, details).mapRight(Bes3BikeUpdate::getProgress);
   }

   @NotNull
   private Either<ErrorResult, Resource> pathToResource(Path p) {
      return this.createResourcePathForBrc(p).andThen(id -> this.bus.rpcSync(RegisterResource.INSTANCE, new PathBased(id, p)));
   }

   protected Either<ErrorResult, String> createResourcePathForBrc(Path p) {
      String filename = p.getFileName().toString();
      if (filename.length() >= 36) {
         String filenameMax36 = filename.substring(filename.length() - 36);
         if (filenameValidator.matcher(filenameMax36).matches()) {
            return Either.right(filenameMax36);
         }
      }

      try {
         byte[] checksum = DigestUtils.sha256(Files.newInputStream(p));
         String fileExtension = filename.substring(filename.lastIndexOf(46));
         return Either.right(Hex.toHexString(checksum).substring(0, 32) + fileExtension);
      } catch (IOException e) {
         LOGGER.error("Error calculating checksum", e);
         return Either.left(new ExceptionThrown(e));
      }
   }

   private Either<ErrorResult, List<Bes3Component>> getAllConnectedComponents() {
      return this.bes3Bike.getMessageBusComponentsConnected();
   }
}
