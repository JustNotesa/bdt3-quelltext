package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.manipulationreset;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ResetTuningDetectionAddress.Methods.GetContainer;
import com.bosch.ebike.diagnostic.base.ui.control.progresscircle.BdProgressCircle.State;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.base.FunctionResetViewModelBase;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashUploadArgs.ConfigurationContainers;
import com.google.inject.Inject;
import java.util.HashSet;
import java.util.Set;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ManipulationResetViewModel extends FunctionResetViewModelBase {
   private static final Logger LOGGER = LoggerFactory.getLogger(ManipulationResetViewModel.class);
   private final Settings settings;
   private final Bes3BusBikeInformationService bes3Bike;
   private final BikeFlashService bikeFlashServiceImpl;

   @Inject
   public ManipulationResetViewModel(
      Bus bus, BdPropertiesFactory factory, UIExecutor uiExecutor, Settings settings, Bes3BusBikeInformationService bes3Bike, BikeFlashService bikeFlashService
   ) {
      super(bus, factory, uiExecutor, bikeFlashService);
      this.settings = settings;
      this.bes3Bike = bes3Bike;
      this.bikeFlashServiceImpl = bikeFlashService;
   }

   @Override
   public void init() {
      super.init();
      this.confirmationCheckboxProperty.labelTextProperty().bind(this.functionResetTexts.txtResetManipulationConfirmDataTransfer());
      this.startButtonProperty.labelTextProperty().bind(this.functionResetTexts.btnTransferToBike());
      this.startButtonProperty.setOnAction(event -> this.downloadAndFlashContainer());
      this.startButtonProperty.disableProperty().bind(this.confirmationCheckboxProperty.selectedProperty().not());
   }

   public void downloadAndFlashContainer() {
      this.setState(State.ACTIVE);
      this.bus
         .rpcAsync(
            GetContainer.INSTANCE,
            Unit.INSTANCE,
            result -> {
               SubscribableProgress progress = result.observeLeft(EitherUtils.log(LOGGER, "Error getting container"))
                  .observeRight(it -> this.setProgress(30))
                  .andThen(
                     container -> this.bes3Bike
                        .getMessageBusComponentsConnected()
                        .andThen(
                           components -> this.bikeFlashServiceImpl
                              .uploadConfigurationContainers(
                                 new ConfigurationContainers(
                                    new HashSet<>(components), Set.of(container), this.settings.get(Setting.IbdFlashSuccessBikeShutdownWaitMs)
                                 )
                              )
                        )
                  )
                  .mapRight(bes3BikeUpdate -> bes3BikeUpdate.getProgress())
                  .orElseGet(SubscribableProgress::failed);
               progress.subscribeAndReadProgress(p -> this.setProgress(20 + (int)(80.0 * p)));
               this.initOnSuccessListener(progress);
               this.initOnErrorListener(progress, "error resetting tuning flag");
            }
         );
   }
}
