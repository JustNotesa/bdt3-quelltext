package com.bosch.ebike.diagnostic.bdp.ui.view.checkupdate.control;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.OemToIbdPayload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.configuration.RemoteBikeConfigurationService;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.data.BikeDataI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.DetailFilters;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailsSharedSystemDetailsTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.ConfigurationComparer;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.production.data.ProductionDataTileViewTexts;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistry.Methods.RegisterResource;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BaseBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashUploadArgs.Direct;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.util.Comparator;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdUpdateRequestViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdUpdateRequestViewModel.class);
   @Inject
   protected Bus bus;
   @Inject
   private ConfigurationComparer configurationComparer;
   @Inject
   private Settings settings;
   @Inject
   private BikeFlashService bikeFlashService;
   @InjectTexts
   private BikeDataI18n.Translation configDetailsTexts;
   @InjectTexts
   private ProductionDataTileViewTexts productionDataTexts;
   @InjectTexts
   private BdDetailsSharedSystemDetailsTexts sharedSystemDetailsTexts;
   private Optional<Command> closeCommand = Optional.empty();

   public void onClosePopupClicked() {
      this.bikeFlashService.clearProgress();
      this.closeCommand.ifPresent(Command::execute);
   }

   public void setClosePopupAction(Action closeAction) {
      this.closeCommand = Optional.of(new DelegateCommand(() -> closeAction));
   }

   public Supplier<SubscribableProgress> getStartCommand(Function<OemToIbdPayload, BdPopupControl<Void>> createMissmatchPopupOrNull, OemToIbdPayload payload) {
      return () -> {
         BdPopupControl<Void> popup = createMissmatchPopupOrNull.apply(payload);
         if (popup != null) {
            popup.show();
            return SubscribableProgress.failed();
         } else {
            Stream<Resource> files = this.getContainers(payload);
            return files.<Either<ErrorResult, Resource>>map(resource -> this.bus.rpcSync(RegisterResource.INSTANCE, resource))
               .collect(EitherUtils.setCollectDirect())
               .and(
                  this.getConfigurationCcfs(payload)
                     .map(resource -> this.bus.rpcSync(RegisterResource.INSTANCE, resource))
                     .collect(EitherUtils.setCollectDirect())
               )
               .andThen(
                  filesAndCcfs -> this.bikeFlashService
                     .uploadAndApplyResources(
                        new Direct(
                           this.getExpectedComponents(payload),
                           (Set<? extends Resource>)filesAndCcfs.getFirst(),
                           (Set<? extends Resource>)filesAndCcfs.getSecond(),
                           payload.getBduBackup(),
                           this.settings.get(Setting.IbdFlashSuccessBikeShutdownWaitMs)
                        ),
                        null
                     )
               )
               .observeLeft(EitherUtils.log(LOGGER, "Error starting upload"))
               .mapRight(bikeUpdate -> bikeUpdate.getProgress())
               .orElseGet(SubscribableProgress::failed);
         }
      };
   }

   private Set<Bes3Component> getExpectedComponents(OemToIbdPayload payload) {
      return payload.getComponentIdentifications()
         .keySet()
         .stream()
         .map(RemoteBikeConfigurationService::componentIdToBikeComponent)
         .map(Bes3BaseBikeInformationService.Companion::toBes3Component)
         .collect(Collectors.toSet());
   }

   public ObservableList<DataComparer.BdDetailChanged<?>> createConfigurationChangeList(OemToIbdPayload payload) {
      ConfigurationData oldConfig = this.getCurrentBikeConfiguration();
      ConfigurationData newConfig = payload.getBikeProductionData().getConfigurationData();
      if (oldConfig != null && newConfig != null) {
         ConfigurationDetails oldDetails = ConfigurationDetails.lift(oldConfig);
         ConfigurationDetails newDetails = ConfigurationDetails.lift(newConfig);
         Predicate<Detail<?>> blacklistFilter = DetailFilters.getRemoteConfigChangeBlacklistFilter();
         boolean hasMpp = Bike.hasMultiPurposePort(this.bus.read(DriveUnit.INSTANCE.getDataPoints().getProductCode()));
         Predicate<Detail<?>> powerPortFilter = DetailFilters.getRemoteConfigChangePowerPortFilter(hasMpp);
         return this.manualComparison(this.configurationComparer.compare(blacklistFilter.and(powerPortFilter), oldDetails, newDetails), oldConfig, payload)
            .sorted(Comparator.comparing(detail -> detail.getOldBdDetail().keyProperty().get(), String.CASE_INSENSITIVE_ORDER));
      } else {
         return FXCollections.emptyObservableList();
      }
   }

   private ObservableList<DataComparer.BdDetailChanged<?>> manualComparison(
      ObservableList<DataComparer.BdDetailChanged<?>> changes, ConfigurationData currentModel, OemToIbdPayload payload
   ) {
      String oldBrandId = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOemBrandIdentifier());
      String newBrandId = payload.getBrandId();
      DataComparer.compareValuesAndAddToChangesIfDifferent(changes, this.configDetailsTexts.brand(), oldBrandId, newBrandId);
      String oldBatteryLockKey = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getBatteryKeyLockNumber());
      String newBatteryLockKey = payload.getBikeProductionData().getBatteryKeyLockNumber();
      DataComparer.compareValuesAndAddToChangesIfDifferent(changes, this.configDetailsTexts.batteryKeyLockNumber(), oldBatteryLockKey, newBatteryLockKey);
      String oldBikeId = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOemBikeId());
      String newBikeId = payload.getBikeProductionData().getBikeId();
      DataComparer.compareValuesAndAddToChangesIfDifferent(changes, this.productionDataTexts.eBikeIdSelectionHeading(), oldBikeId, newBikeId);
      String oldNote = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOemFreeTextField());
      String newNote = payload.getBikeProductionData().getNote();
      DataComparer.compareValuesAndAddToChangesIfDifferent(changes, this.productionDataTexts.oemNoteSelectionHeading(), oldNote, newNote);
      String oldOemBikeModelId = Strings.nullToEmpty(this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOemBikeModelId()));
      String newOemBikeModelId = Strings.nullToEmpty(payload.getBikeProductionData().getOemBikeModelId());
      DataComparer.compareValuesAndAddToChangesIfDifferent(changes, this.sharedSystemDetailsTexts.bikeModelId(), oldOemBikeModelId, newOemBikeModelId);
      return changes;
   }

   private Stream<Resource> getContainers(OemToIbdPayload payload) {
      return payload.getFiles().stream().map(file -> {
         String id = file.getFirst();
         return new com.bosch.ebike.diagnostic.common.common.file.Resource.Direct(id, file.getSecond());
      });
   }

   private Stream<Resource> getConfigurationCcfs(OemToIbdPayload payload) {
      return payload.getConfigFiles().stream().map(file -> {
         String id = file.getFirst();
         return new com.bosch.ebike.diagnostic.common.common.file.Resource.Direct(id, file.getSecond());
      });
   }

   private ConfigurationData getCurrentBikeConfiguration() {
      return this.bus.rpcSync(Bike.INSTANCE.getMethods().getReadOemConfiguration()).observeLeft(EitherUtils.log(LOGGER)).orElse(null);
   }
}
