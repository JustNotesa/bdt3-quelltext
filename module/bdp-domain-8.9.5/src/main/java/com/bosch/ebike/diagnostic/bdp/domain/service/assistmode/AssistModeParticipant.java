package com.bosch.ebike.diagnostic.bdp.domain.service.assistmode;

import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ObcFirmware.DataPoints.LastCheckForUpdatesError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IndividualBikeUpdateContainer.Methods.DownloadLatestAssistModes;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadProgress;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.util.DownloadTracker;
import com.bosch.ebike.diagnostic.bdp.domain.service.componentupdate.ComponentUpdateHelper;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheck;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ReleaseSetAddress.DataPoints.AvailableReleaseSets;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress.SubscribableProgressChain;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BaseBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.Motor;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.RemoteControl;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.UpdatePlanFactoryBes3;
import com.google.common.collect.Iterables;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.inject.Inject;
import kotlin.Pair;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AssistModeParticipant extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(AssistModeParticipant.class);
   private final AssistModeService assistModeService;
   private final AssistModeTransfer assistModeTransfer;
   private final ComponentUpdateHelper componentUpdateHelper;
   private final UpdatePlanFactoryBes3 updatePlanFactory;

   @Inject
   public AssistModeParticipant(
      AssistModeService assistModeService,
      AssistModeTransfer assistModeTransfer,
      ComponentUpdateHelper componentUpdateHelper,
      UpdatePlanFactoryBes3 updatePlanFactory
   ) {
      super(
         AssistModeAddress.INSTANCE,
         List.of(
            AssistModeAddress.DataPoints.CustomizedAssistModes.INSTANCE,
            AssistModeAddress.DataPoints.RemovableAssistModes.INSTANCE,
            AssistModeAddress.DataPoints.BikeAvailableAssistModes.INSTANCE,
            AssistModeAddress.DataPoints.BikeActiveAssistModes.INSTANCE,
            AssistModeAddress.DataPoints.AddingAssistModesLocked.INSTANCE
         )
      );
      this.assistModeService = assistModeService;
      this.assistModeTransfer = assistModeTransfer;
      this.componentUpdateHelper = componentUpdateHelper;
      this.updatePlanFactory = updatePlanFactory;
   }

   @Override
   protected void doInit() {
      this.registerDataPoint(AssistModeAddress.DataPoints.CustomizedAssistModes.INSTANCE, this.assistModeService.getCustomizedAssistModes());
      this.registerDataPoint(AssistModeAddress.DataPoints.RemovableAssistModes.INSTANCE, this.assistModeService.getRemovableAssistModes());
      this.registerDataPoint(AssistModeAddress.DataPoints.BikeAvailableAssistModes.INSTANCE, this.assistModeService.getBikeAvailableAssistModes());
      this.registerDataPoint(AssistModeAddress.DataPoints.BikeActiveAssistModes.INSTANCE, this.assistModeService.getBikeActiveAssistModes());
      this.registerDataPoint(AssistModeAddress.DataPoints.AddingAssistModesLocked.INSTANCE, this.assistModeService.isAddingAssistModesLocked());
      this.registerDataPoint(AssistModeAddress.DataPoints.StartAssistModeConfiguration.INSTANCE, this.assistModeService.getStartAssistModeConfiguration());
      this.registerDataPoint(AssistModeAddress.DataPoints.ObcCheckError.INSTANCE, this.assistModeService.getObcCheckError());
      this.registerDataPoint(AssistModeAddress.DataPoints.FilteredAvailableReleaseSets.INSTANCE, List.of());
      this.registerMethod(AssistModeAddress.Methods.IsTransferToBikePossible.INSTANCE, this::isTransferToBikePossible);
      this.registerMethod(AssistModeAddress.Methods.TransferToBike.INSTANCE, this::transferToBike);
      this.registerMethod(AssistModeAddress.Methods.GetInstallableAssistModes.INSTANCE, this::getInstallableAssistModes);
      this.registerMethod(AssistModeAddress.Methods.GetRemovableAssistModes.INSTANCE, this::getRemovableAssistModes);
      this.registerMethod(AssistModeAddress.Methods.SelectReleaseSet.INSTANCE, this::updateSelectedReleaseSet);
      DriveUnitDataPoints driveUnitDataPoints = DriveUnit.INSTANCE.getDataPoints();
      this.subscribeToDataPoint(driveUnitDataPoints.getAssistModesInformation(), this::onAssistModesInformationChanged);
      this.subscribeToDataPoint(driveUnitDataPoints.getRequiredAssistModesLower(), this::onRequiredAssistModesChanged);
      this.subscribeToDataPoint(driveUnitDataPoints.getRequiredAssistModesUpper(), this::onRequiredAssistModesChanged);
      this.subscribeToDataPoint(driveUnitDataPoints.getAvailableAssistModesLower(), this::onBikeAvailableAssistModesChanged);
      this.subscribeToDataPoint(driveUnitDataPoints.getAvailableAssistModesUpper(), this::onBikeAvailableAssistModesChanged);
      this.subscribeToDataPoint(driveUnitDataPoints.getActiveAssistModes(), this::onActiveAssistModesChanged);
      this.subscribeToDataPoint(driveUnitDataPoints.getAddingAssistModesLocked(), this::onAddingAssistModesLockedChanged);
      this.subscribeToDataPoint(driveUnitDataPoints.getStartAssistModeConfiguration(), this::onStartAssistModeConfigurationChanged);
      this.subscribeToDataPoint(LastCheckForUpdatesError.INSTANCE, this::onObcCheckForUpdatesChanged);
      this.subscribeToDataPointAndRead(AvailableReleaseSets.INSTANCE, this::updateAvailableReleaseSets);
   }

   private void onAssistModesInformationChanged(Set<IbdAssistMode> ibdAssistModes) {
      this.update(AssistModeAddress.DataPoints.CustomizedAssistModes.INSTANCE, this.assistModeService.getCustomizedAssistModes(ibdAssistModes));
      this.update(AssistModeAddress.DataPoints.RemovableAssistModes.INSTANCE, this.assistModeService.getRemovableAssistModes(ibdAssistModes));
   }

   private void onRequiredAssistModesChanged(Map<String, Integer> ignore) {
      this.update(AssistModeAddress.DataPoints.RemovableAssistModes.INSTANCE, this.assistModeService.getRemovableAssistModes());
   }

   private void onBikeAvailableAssistModesChanged(Map<String, ?> ignore) {
      this.update(AssistModeAddress.DataPoints.BikeAvailableAssistModes.INSTANCE, this.assistModeService.getBikeAvailableAssistModes());
      this.update(AssistModeAddress.DataPoints.RemovableAssistModes.INSTANCE, this.assistModeService.getRemovableAssistModes());
      this.update(AssistModeAddress.DataPoints.CustomizedAssistModes.INSTANCE, this.assistModeService.getCustomizedAssistModes());
   }

   private void onActiveAssistModesChanged(Collection<String> assistModeIds) {
      this.update(AssistModeAddress.DataPoints.BikeActiveAssistModes.INSTANCE, this.assistModeService.getBikeActiveAssistModes(assistModeIds));
   }

   private void onAddingAssistModesLockedChanged(Boolean locked) {
      this.update(AssistModeAddress.DataPoints.AddingAssistModesLocked.INSTANCE, Boolean.TRUE.equals(locked));
   }

   private void onStartAssistModeConfigurationChanged(StartAssistModePositionEnum startAssistModePosition) {
      this.update(
         AssistModeAddress.DataPoints.StartAssistModeConfiguration.INSTANCE, this.assistModeService.getStartAssistModeConfiguration(startAssistModePosition)
      );
   }

   private void onObcCheckForUpdatesChanged(ErrorResult errorResult) {
      this.update(AssistModeAddress.DataPoints.ObcCheckError.INSTANCE, errorResult);
   }

   private Either<ErrorResult, Boolean> isTransferToBikePossible(Pair<? extends IbdUpdateReleaseSetBes3, ? extends Collection<AssistMode>> args) {
      return this.isTransferToBikePossible(args.getFirst(), (Collection<AssistMode>)args.getSecond());
   }

   private Either<ErrorResult, Boolean> isTransferToBikePossible(IbdUpdateReleaseSetBes3 releaseSet, Collection<AssistMode> toBeChangedAssistModes) {
      return Either.right(this.assistModeTransfer.isTransferPossible(releaseSet, toBeChangedAssistModes));
   }

   private Either<ErrorResult, SubscribableProgress> transferToBike(Pair<? extends IbdUpdateReleaseSetBes3, ? extends Collection<AssistMode>> args) {
      return this.transferToBike(args.getFirst(), (Collection<AssistMode>)args.getSecond());
   }

   private Set<Bes3Component> getConnectedComponentsAtStart() {
      return this.bus
         .rpcSync(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsAll())
         .mapRight(it -> it.stream().map(Bes3BaseBikeInformationService.Companion::toBes3Component).toList())
         .<Set<Bes3Component>>mapRight(HashSet::new)
         .observeLeft(EitherUtils.log(LOGGER, "Error getting connected components"))
         .orElse(Set.of());
   }

   private Set<Bes3Component> getConnectedComponentsAtStartInApplication() {
      return this.bus
         .rpcSync(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsInApplication())
         .mapRight(it -> it.stream().map(Bes3BaseBikeInformationService.Companion::toBes3Component).toList())
         .<Set<Bes3Component>>mapRight(HashSet::new)
         .observeLeft(EitherUtils.log(LOGGER, "Error getting connected components"))
         .orElse(Set.of());
   }

   Either<ErrorResult, SubscribableProgress> transferToBike(IbdUpdateReleaseSetBes3 releaseSet, Collection<AssistMode> toBeChangedAssistModes) {
      Collection<IbdVersionInfoBes3> assistModesToBeTransferred = this.assistModeTransfer.getAssistModesToTransfer(releaseSet, toBeChangedAssistModes);
      ArrayList<String> idOfAllAssistModesToBeTransferred = assistModesToBeTransferred.stream()
         .map(IbdVersionInfoBes3::getId)
         .collect(Collectors.toCollection(ArrayList::new));
      List<AssistMode> toBeInstalledAssistModes = toBeChangedAssistModes.stream()
         .filter(assistMode -> idOfAllAssistModesToBeTransferred.contains(assistMode.getId()))
         .collect(Collectors.toList());
      List<AssistMode> toBeRemovedAssistModes = toBeChangedAssistModes.stream()
         .filter(assistMode -> !idOfAllAssistModesToBeTransferred.contains(assistMode.getId()))
         .collect(Collectors.toList());
      List<Bes3Component> involvedComponents = List.of(Motor.INSTANCE, RemoteControl.INSTANCE);
      AssistModeAddress.AssistModeTransferDetails transferDetails = new AssistModeAddress.AssistModeTransferDetails(
         toBeInstalledAssistModes,
         toBeRemovedAssistModes,
         involvedComponents,
         this.updatePlanFactory
            .constructIbdBes3(this.getConnectedComponentsAtStart(), this.getConnectedComponentsAtStartInApplication(), Set.of(Motor.INSTANCE), Set.of())
      );
      if (assistModesToBeTransferred.isEmpty()) {
         return Either.left(new ErrorMessage("No AssistModes to transfer"));
      }

      DownloadTracker downLoadTracker = new DownloadTracker();
      Either<ErrorResult, List<DownloadProgress>> downloads = this.bus.rpcSync(DownloadLatestAssistModes.INSTANCE, assistModesToBeTransferred);
      return downloads.mapRight(downloadProgresses -> {
         SubscribableProgress subscribableProgress = downLoadTracker.trackDownloadPercentages(downloadProgresses, false);
         SubscribableProgressChain progress = new SubscribableProgressChain(subscribableProgress, 0.33, () -> {
            List<Path> downloadPaths = downloadProgresses.stream().map(DownloadProgress::getPath).collect(Collectors.toList());
            return this.componentUpdateHelper.uploadComponentUpdateFilesAsync(downloadPaths, transferDetails, false);
         });
         this.logProgress(progress);
         return progress;
      });
   }

   private Either<ErrorResult, Collection<AssistMode>> getInstallableAssistModes(Collection<IbdVersionInfoBes3> obcAssistModes) {
      return Either.right(this.assistModeService.getInstallableAssistModes(obcAssistModes));
   }

   private Either<ErrorResult, Collection<AssistMode>> getRemovableAssistModes(Collection<IbdVersionInfoBes3> obcAssistModes) {
      return Either.right(this.assistModeService.getRemovableAssistModesTogetherWithReleaseSet(obcAssistModes));
   }

   private void logProgress(SubscribableProgress progress) {
      progress.subscribeAndReadProgress(p -> LOGGER.debug("Transferring assist modes to bike, progress: {}", (int)(100.0 * p)));
      progress.subscribeAndReadAborted(aborted -> {
         if (aborted != null) {
            EitherUtils.log(LOGGER, aborted, "Transfer of assist modes to bike aborted: ");
         }
      });
      progress.subscribeAndReadCompleted(completed -> {
         if (Boolean.TRUE.equals(completed)) {
            LOGGER.info("Transfer of assist modes to bike completed");
         }
      });
   }

   private void updateAvailableReleaseSets(ComponentUpdateCheck update) {
      if (update != null) {
         List<IbdUpdateReleaseSetBes3> filteredAvailableReleaseSets = this.filterFittingReleaseSets(update.getAvailableReleseSets());
         this.update(AssistModeAddress.DataPoints.FilteredAvailableReleaseSets.INSTANCE, filteredAvailableReleaseSets);
         this.update(AssistModeAddress.DataPoints.SelectedReleaseSet.INSTANCE, Iterables.getFirst(filteredAvailableReleaseSets, null));
      }
   }

   private Either<ErrorResult, Unit> updateSelectedReleaseSet(IbdUpdateReleaseSetBes3 selectedReleaseSet) {
      this.update(AssistModeAddress.DataPoints.SelectedReleaseSet.INSTANCE, selectedReleaseSet);
      return Either.right(Unit.INSTANCE);
   }

   private List<IbdUpdateReleaseSetBes3> filterFittingReleaseSets(List<IbdUpdateReleaseSetBes3> availableReleaseSets) {
      if (availableReleaseSets != null && !availableReleaseSets.isEmpty()) {
         DriveUnit du = DriveUnit.INSTANCE;
         com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl brc = com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.INSTANCE;
         return this.bus
            .rpcSync(brc.getMethods().getGetIdentificationData())
            .andThen(brcData -> this.bus.rpcSync(du.getMethods().getGetIdentificationData()))
            .mapRight(
               bduData -> {
                  Predicate<IbdVersionInfoBes3> firmwareMatchesDu = fw -> bduData.getProductCode()
                        .matches(Bike.convertProductCodeToRegex(fw.getProductCodePattern()))
                     && fw.getVersion().withClearedSuffixAndBuild().equals(bduData.getSoftwareVersion().withClearedSuffixAndBuild());
                  Comparator<IbdUpdateReleaseSetBes3> fromDate = Comparator.comparing(IbdUpdateReleaseSetBes3::getLastChangedAt);
                  Comparator<IbdUpdateReleaseSetBes3> newFirst = fromDate.reversed().thenComparing(IbdUpdateReleaseSetBes3::getName);
                  return availableReleaseSets.stream()
                     .filter(it -> it.getFirmwares().stream().anyMatch(firmwareMatchesDu))
                     .sorted(newFirst)
                     .collect(Collectors.toList());
               }
            )
            .observeLeft(EitherUtils.log(LOGGER, "Error filtering available release sets"))
            .orElse(List.of());
      } else {
         return List.of();
      }
   }
}
