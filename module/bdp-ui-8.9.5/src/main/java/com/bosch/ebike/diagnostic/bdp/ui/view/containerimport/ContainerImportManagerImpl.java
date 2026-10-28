package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpBaseVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ConfigurationContainer.Events.ForceRecalculationOfBrowserViewErrorsAndWarnings;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.ProductionContainerRepr;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.FindProductionContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.ImportParsedProductionContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.ParseContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.AddFromProductionContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.DownloadProductionContainerParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProductionContainerDownload.Methods.DownloadContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationSetData;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.view.confirmation.ConfirmationController;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.exception.ContainerParsingException;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.model.ImportContainer;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import com.google.inject.Provider;
import com.vdurmont.semver4j.Semver;
import com.vdurmont.semver4j.SemverException;
import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ContainerImportManagerImpl implements ContainerImportManager {
   private static final Logger LOGGER = LoggerFactory.getLogger(ContainerImportManagerImpl.class);
   private final ObservableList<ImportContainer> runningContainerImports = FXCollections.observableList(new ArrayList<>());
   private BooleanProperty isLoggedIn;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private ParticipantMixin participantMixin;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   protected Provider<ConfirmationController> confirmationControllerProvider;
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   protected ContainerImportTexts texts;

   protected ContainerImportTexts getTexts() {
      if (this.texts == null) {
         this.texts = this.propertiesFactory.createTextProperties(ContainerImportTexts.class);
      }

      return this.texts;
   }

   @Override
   public List<ImportContainer> parseLocalContainers(List<File> containers) throws ContainerParsingException {
      LOGGER.debug("Parsing local container files: '{}'", containers);
      if (containers.stream().noneMatch(e -> !e.exists() || !ContainerImportManager.extensionIsValid(e))) {
         return containers.stream().map(ImportContainer::new).peek(it -> this.uiExecutor.execute(() -> {
            it.progressProperty().setValue(0.9);
            it.downloadFinishedProperty().set(true);
         })).toList();
      } else {
         throw new ContainerParsingException("Corrupt files provided.");
      }
   }

   private void handleCurrentRoleChange(RoleType roleType) {
      this.isLoggedInProperty().set(RoleType.OEM.equals(roleType) || RoleType.SP.equals(roleType));
   }

   @Override
   public BooleanProperty isLoggedInProperty() {
      if (this.isLoggedIn == null) {
         this.isLoggedIn = new SimpleBooleanProperty(false);
         this.participantMixin.subscribeToDataPointAndRead(CurrentRole.INSTANCE, this::handleCurrentRoleChange);
      }

      return this.isLoggedIn;
   }

   @Override
   public List<ImportContainer> downloadContainers(List<ImportContainer> containers) {
      LOGGER.info("Start download of containers: '{}'", containers);
      this.runningContainerImports.setAll(containers);
      return containers.stream()
         .filter(ImportContainer::isRemoteImport)
         .peek(
            c -> {
               UUID uuid = c.getReleaseSet();
               String brandId = c.getBrandId();
               CompletableFuture<Either<ErrorResult, Unit>> download = this.downloadContainer(
                  uuid, brandId, p -> this.uiExecutor.execute(() -> c.progressProperty().set(Math.min(0.89, p))), e -> this.uiExecutor.execute(() -> {
                     LOGGER.error("Download of remote container failed: {}", e != null ? e.getMessage() : "", e);
                     c.errorOccurredProperty().set(new ExceptionThrown(e));
                  }), file -> {
                     LOGGER.info("Remote container has been downloaded: {}", file);
                     c.setLocalFilePath(file);
                     this.uiExecutor.execute(() -> c.progressProperty().set(0.9));
                     this.uiExecutor.execute(() -> c.downloadFinishedProperty().set(true));
                  }
               );
               c.setRunningDownload(download);
            }
         )
         .toList();
   }

   public CompletableFuture<Either<ErrorResult, Unit>> downloadContainer(
      UUID releaseSetId, String brandId, DoubleConsumer onProgress, Consumer<Throwable> onFailure, Consumer<File> onCompletion
   ) {
      return this.getBus()
         .rpcAsync(DownloadContainer.INSTANCE, new DownloadProductionContainerParameters(brandId, releaseSetId, onProgress, onFailure, onCompletion));
   }

   @Override
   public void cancelContainerDownload(ImportContainer container) {
      LOGGER.debug("Stop importing container: '{}'", container);
      container.cancelDownload();
      this.runningContainerImports.remove(container);
   }

   @Override
   public void onCloseActionTriggered() {
      LOGGER.debug("Stop importing containers");
      this.runningContainerImports.forEach(ImportContainer::cancelDownload);
      this.runningContainerImports.clear();
   }

   private boolean isBdpUpdateRequired(String minVersion) {
      Semver bdpVersion = this.getBus().rpcSync(GetCurrentBdpBaseVersion.INSTANCE).orElse(new Semver("0.0.0"));
      Semver bdpMinimumVersion = null;

      try {
         bdpMinimumVersion = new Semver(minVersion);
      } catch (SemverException | NullPointerException e) {
         LOGGER.error("Error with minimum BDP Version from update set: ", e);
         bdpMinimumVersion = new Semver("0.0.0");
      }

      return bdpMinimumVersion.isGreaterThan(bdpVersion);
   }

   @Override
   public SubscribableProgress importContainers(Set<ImportContainer> containers) {
      LOGGER.debug("in import containers");
      SubscribableProgress progress = new SubscribableProgress();
      double progressPerFile = 1.0 / containers.size();
      AtomicInteger completedContainers = new AtomicInteger(0);
      this.taskFactory.create(() -> {
         ConfirmationController confirmationController = this.confirmationControllerProvider.get();
         containers.forEach(container -> {
            Path path = container.getLocalFilePath().toPath();
            this.getBus().rpcSync(ParseContainer.INSTANCE, path).guard(it -> !this.isBdpUpdateRequired(it.getData().getMinimumBdpVersion()), it -> {
               LOGGER.error("Error importing container because of minimum required BDP Version from release set {}", it.getData().getMinimumBdpVersion());
               return bdpVersionToLow;
            }).andThen(repr -> this.importParsedContainer(confirmationController, container, repr)).handle(e -> this.uiExecutor.execute(() -> {
               container.errorOccurredProperty().set(e);
               progress.setAbortedReason(e);
               EitherUtils.log(LOGGER, e);
            }), success -> this.uiExecutor.execute(() -> {
               container.progressProperty().set(1.0);
               progress.bumpProgress(progressPerFile);
               if (completedContainers.incrementAndGet() == containers.size()) {
                  progress.setCompleted(true);
                  this.getBus().publish(ForceRecalculationOfBrowserViewErrorsAndWarnings.INSTANCE, true);
               }
            }));
         });
      }).onFailure(e -> {
         LOGGER.error("Error importing containers: {} ", e.getMessage(), e);
         ExceptionThrown error = new ExceptionThrown(e);
         this.uiExecutor.execute(() -> containers.forEach(c -> {
            if (c != null) {
               c.errorOccurredProperty().set(error);
            }
         }));
         progress.setAbortedReason(error);
      }).execute();
      return progress;
   }

   private Either<ErrorResult, List<ConfigurationData>> importParsedContainer(
      ConfirmationController confirmationController, ImportContainer container, ProductionContainerRepr repr
   ) {
      return this.findExistingOrAddContainer(container, repr)
         .andThen(id -> this.getBus().rpcSync(GetProductionContainerData.INSTANCE, id))
         .andThen(productionContainer -> this.getBus().rpcSync(AddFromProductionContainer.INSTANCE, productionContainer))
         .mapRight(
            configSet -> repr.getConfigs()
               .stream()
               .map(config -> this.putOrUpdateConfig(repr.getData().getContainerBrandName(), confirmationController, configSet, config))
               .map(it -> it.observeLeft(EitherUtils.log(LOGGER)))
               .filter(Either::isRight)
               .map(Either::getRight)
               .collect(Collectors.toList())
         );
   }

   private Either<ErrorResult, Long> findExistingOrAddContainer(ImportContainer it, ProductionContainerRepr repr) {
      return this.getBus()
         .rpcSync(FindProductionContainer.INSTANCE, new Pair<>(repr.getData().getContainerBrandId(), repr.getData().getReleaseSetId()))
         .orElseTry(() -> this.getBus().rpcSync(ImportParsedProductionContainer.INSTANCE, new Pair<>(it.getLocalFilePath().toPath(), repr)));
   }

   @NotNull
   private Either<ErrorResult, ConfigurationData> putOrUpdateConfig(
      String brandName, ConfirmationController configurationConfirmationHandler, ConfigurationSetData configSet, ConfigurationData config
   ) {
      config.setDbChecksum(config.generateChecksum());
      this.getBus()
         .rpcSync(configSet.getBase().getMethods().getFolders().getGetOrCreateAllByPath(), config.getFolder())
         .handle(EitherUtils.log(LOGGER, "error creating folders"), folderData -> config.setFolderId(folderData.getDbId()));
      Optional<Configuration> existingConfig = this.getBus()
         .rpcSync(configSet.getBase().getMethods().getConfigurations().getAll())
         .observeLeft(e -> EitherUtils.log(LOGGER, e, "Couldn't get configs for release set " + configSet.getName()))
         .orElse(Stream.of())
         .filter(c -> Objects.equals(this.getBus().read(c.getDataPoints().getName()), config.getName()))
         .findAny();
      if (existingConfig.isPresent()) {
         String brandSetConfigName = brandName + "/" + configSet.getName() + "/" + config.getName();
         return !configurationConfirmationHandler.overwriteExisting(this.getTexts().configuration().get(), brandSetConfigName)
            ? this.getBus().rpcSync(existingConfig.get().getMethods().getGetBean())
            : this.getBus().rpcSync(existingConfig.get().getMethods().getSetBean(), config);
      } else {
         return this.getBus().rpcSync(configSet.getBase().getMethods().getConfigurations().getAdd(), config);
      }
   }

   private Bus getBus() {
      return this.participantMixin.getBus();
   }
}
