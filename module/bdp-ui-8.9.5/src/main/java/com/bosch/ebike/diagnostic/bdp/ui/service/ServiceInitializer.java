package com.bosch.ebike.diagnostic.bdp.ui.service;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2AdapterServiceInitializer;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3AdapterServiceInitializer;
import com.bosch.ebike.diagnostic.adapter.lbtp.LbtpAdapterServiceInitializer;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.BikeDataParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.ObcFirmwareParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.AntiLockBrakeSystemParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.BikeRawDataMapperParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.CanEShiftParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ConnectModuleParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.DriveUnitParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.HeadUnitParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.RemoteControlParticipant;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbControlService;
import com.bosch.ebike.diagnostic.base.domain.framework.usb.control.UsbControlParticipant;
import com.bosch.ebike.diagnostic.base.domain.obc.service.googleanalytics.GoogleAnalyticsService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.authentication.AuthenticationService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.authentication.UserService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.bikeid.BikeIdService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.configuration.RemoteBikeConfigurationService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.container.IndividualBikeUpdateContainerService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.container.ProductionContainerDownloadService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.datetime.DateTimeContainerService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.datetime.DateTimeSyncService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateFacade;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes3IbdUpdateFacade;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.kms.KmsService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.license.LicenseService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.profile.ProfileService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.resettuningdetection.ResetTuningDetectionService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.system.SystemService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.version.BdpUpdateService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.urls.UrlProviderService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.urls.UrlProviderServiceLegacy;
import com.bosch.ebike.diagnostic.base.domain.service.persistence.ProxyLegacyParticipant;
import com.bosch.ebike.diagnostic.base.domain.service.persistence.ProxyService;
import com.bosch.ebike.diagnostic.base.domain.swsm.SwsmServicesInitializer;
import com.bosch.ebike.diagnostic.bdp.communication.adapter.obc.tuning.ObcResetTuningDetectionFacadeImpl;
import com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook.ServiceBookCloudFacadeImpl;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestsService;
import com.bosch.ebike.diagnostic.bdp.domain.service.application.configuration.ConfigurationDbParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.bes2.interaction.Bes2InteractionParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.donglerole.DongleRoleService;
import com.bosch.ebike.diagnostic.bdp.domain.service.fielddata.FieldDataService;
import com.bosch.ebike.diagnostic.bdp.domain.service.ibdupdate.Bes3IbdUpdateFacadeLegacyParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.idconflict.IdConflictParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.lock.ToolIsUpParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.logexport.LogFileExportParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.manufacturelog.ManufacturingLogParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.pki.PkiStatusParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService;
import com.bosch.ebike.diagnostic.bdp.domain.service.sleepmode.DeepSleepParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.StateMachineParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.teamviewer.TeamViewerInteractionParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.toolupdatemanager.ToolUpdateParticipant;
import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.BctBbpGuaranteeService;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModuleStarter;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctOperationStateHandler;
import com.bosch.ebike.diagnostic.bdp.ui.service.listener.BikeCommunicationListener;
import com.bosch.ebike.diagnostic.bdp.ui.service.listener.BoschDevNodeCleanServiceListener;
import com.bosch.ebike.diagnostic.bdp.ui.service.listener.BrcProgressListener;
import com.bosch.ebike.diagnostic.bdp.ui.service.listener.HsmValidationListener;
import com.bosch.ebike.diagnostic.bdp.ui.service.listener.TimeDateSyncStarter;
import com.bosch.ebike.diagnostic.bdp.ui.service.listener.UsbVersionListener;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.SystemGenerationBrandingService;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.BctTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.CloudServicesTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.ConfigurationManagementTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.DiagnosticTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.ProductionTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.ServiceReportsTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.ToolUpdateButtonProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.ToolUpdateManagerStarter;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.InitializationErrors;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.api.McspService;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.McspParticipant;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.UsbGateway;
import com.bosch.ebike.diagnostic.communication.bike3.usb.api.BrcService;
import com.bosch.ebike.diagnostic.communication.bike3.usb.impl.BrcParticipant;
import com.bosch.ebike.diagnostic.domain.bct.internal.BctServicesInitializer;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BbpGuaranteeService;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistryService;
import com.bosch.ebike.diagnostic.domain.common.resource.impl.ResourceRegistryParticipant;
import com.bosch.ebike.diagnostic.domain.hsm.HsmServicesInitializer;
import com.bosch.ebike.diagnostic.domain.persistence.database.DatabaseParticipant;
import com.bosch.ebike.diagnostic.domain.persistence.database.FilesystemParticipant;
import com.bosch.ebike.diagnostic.domain.securitymodule.SecurityModuleServicesInitializer;
import com.bosch.ebike.diagnostic.domain.securitymodule.obc.api.SmUpdateService;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateServicesInitializer;
import com.bosch.ebike.diagnostic.feature.FeatureServices;
import com.bosch.ebike.diagnostic.feature.permissions.api.ObcPermissionsFacade;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionServicesInitializer;
import com.bosch.ebike.diagnostic.service.DomainServices;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeConnectionStateParticipant;
import com.bosch.ebike.diagnostic.service.bes2.Bes2Services;
import com.bosch.ebike.diagnostic.service.bes3.Bes3Services;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashServicesInitializer;
import com.bosch.ebike.diagnostic.service.bes3.container.api.ConfigurationContainerService;
import com.bosch.ebike.diagnostic.service.bes3.container.impl.ConfigurationContainerParticipant;
import com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerFlashServicesInitializer;
import com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService;
import com.bosch.ebike.diagnostic.service.bes3.production.impl.ProductionContainerLegacyParticipant;
import com.google.common.collect.ImmutableList;
import com.google.inject.Inject;
import com.google.inject.Injector;
import com.google.inject.Singleton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ServiceInitializer {
   public static final String DATABASE_ERROR_VIEW = "databaseErrorView";
   public static final String BTN_IGNORE = "btnIgnore";
   public static final String BTN_QUIT = "btnQuit";
   private static final Logger LOGGER = LoggerFactory.getLogger(ServiceInitializer.class);
   private final Injector injector;
   private final TaskFactory taskFactory;
   private final List<Initializable> initializedInitializables = Collections.synchronizedList(new ArrayList<>());
   private final List<IService> initializedServices = Collections.synchronizedList(new ArrayList<>());
   private final List<AddressBook> initializedParticipants = Collections.synchronizedList(new ArrayList<>());
   private Runnable onFinishedCallback;
   @Inject
   protected ServiceInitializationStatus serviceInitializationStatus;
   private Task<Void> asyncInitServicesTask;
   private final List<Pair<Class<? extends Initializable>, Boolean>> serviceList = ImmutableList.<Pair<Class<? extends Initializable>, Boolean>>builder()
      .add(Pair.of(BctTileStateManager.class, false))
      .add(Pair.of(CloudServicesTileStateManager.class, false))
      .add(Pair.of(ConfigurationManagementTileStateManager.class, false))
      .add(Pair.of(DiagnosticTileStateManager.class, false))
      .add(Pair.of(ProductionTileStateManager.class, false))
      .add(Pair.of(ServiceReportsTileStateManager.class, false))
      .add(Pair.of(ProxyService.class, false))
      .add(Pair.of(ProxyLegacyParticipant.class, false))
      .add(Pair.of(ToolUpdateManagerStarter.class, true))
      .add(Pair.of(ToolUpdateParticipant.class, true))
      .add(Pair.of(UsbGateway.class, false))
      .add(Pair.of(BikeFlashServicesInitializer.class, true))
      .add(Pair.of(ProductionContainerFlashServicesInitializer.class, true))
      .add(Pair.of(MessageBusSchedulerService.class, false))
      .add(Pair.of(UrlProviderService.class, false))
      .add(Pair.of(UrlProviderServiceLegacy.class, false))
      .add(Pair.of(FilesystemParticipant.class, false))
      .add(Pair.of(BdpUpdateService.class, true))
      .add(Pair.of(AuthenticationService.class, true))
      .add(Pair.of(ComponentTestsService.class, true))
      .add(Pair.of(UserService.class, false))
      .add(Pair.of(ProfileService.class, false))
      .add(Pair.of(ResourceRegistryService.class, false))
      .add(Pair.of(ResourceRegistryParticipant.class, false))
      .add(Pair.of(UsbControlService.class, false))
      .add(Pair.of(UsbControlParticipant.class, false))
      .add(Pair.of(McspService.class, false))
      .add(Pair.of(McspParticipant.class, false))
      .add(Pair.of(LbtpAdapterServiceInitializer.class, false))
      .add(Pair.of(Bes2BikeConnectionStateParticipant.class, true))
      .add(Pair.of(Bes2InteractionParticipant.class, true))
      .add(Pair.of(BikeDataParticipant.class, false))
      .add(Pair.of(ConfigurationDbParticipant.class, false))
      .add(Pair.of(AntiLockBrakeSystemParticipant.class, false))
      .add(Pair.of(RemoteControlParticipant.class, false))
      .add(Pair.of(HeadUnitParticipant.class, false))
      .add(Pair.of(ConnectModuleParticipant.class, false))
      .add(Pair.of(DriveUnitParticipant.class, false))
      .add(Pair.of(ProductionContainerService.class, true))
      .add(Pair.of(ProductionContainerLegacyParticipant.class, true))
      .add(Pair.of(IndividualBikeUpdateContainerService.class, true))
      .add(Pair.of(ConfigurationContainerService.class, true))
      .add(Pair.of(ConfigurationContainerParticipant.class, true))
      .add(Pair.of(ObcFirmwareParticipant.class, true))
      .add(Pair.of(HsmServicesInitializer.class, false))
      .add(Pair.of(SwsmServicesInitializer.class, false))
      .add(Pair.of(SecurityModuleServicesInitializer.class, false))
      .add(Pair.of(DongleRoleService.class, false))
      .add(Pair.of(DatabaseParticipant.class, true))
      .add(Pair.of(BrcService.class, true))
      .add(Pair.of(BrcParticipant.class, true))
      .add(Pair.of(BikeRawDataMapperParticipant.class, false))
      .add(Pair.of(ServiceCaseService.class, true))
      .add(Pair.of(ManufacturingLogParticipant.class, true))
      .add(Pair.of(KmsService.class, false))
      .add(Pair.of(LicenseService.class, false))
      .add(Pair.of(StateMachineParticipant.class, false))
      .add(Pair.of(SystemService.class, false))
      .add(Pair.of(DateTimeContainerService.class, false))
      .add(Pair.of(ProductionContainerDownloadService.class, true))
      .add(Pair.of(RemoteBikeConfigurationService.class, true))
      .add(Pair.of(BikeIdService.class, false))
      .add(Pair.of(TeamViewerInteractionParticipant.class, true))
      .add(Pair.of(IdConflictParticipant.class, false))
      .add(Pair.of(DateTimeSyncService.class, false))
      .add(Pair.of(ServiceBookParticipant.class, true))
      .add(Pair.of(ServiceBookCloudFacadeImpl.class, true))
      .add(Pair.of(ObcResetTuningDetectionFacadeImpl.class, true))
      .add(Pair.of(TimeDateSyncStarter.class, false))
      .add(Pair.of(PkiStatusParticipant.class, true))
      .add(Pair.of(BrcProgressListener.class, true))
      .add(Pair.of(BoschDevNodeCleanServiceListener.class, true))
      .add(Pair.of(BikeCommunicationListener.class, true))
      .add(Pair.of(HsmValidationListener.class, false))
      .add(Pair.of(FieldDataService.class, false))
      .add(Pair.of(ToolIsUpParticipant.class, false))
      .add(Pair.of(LogFileExportParticipant.class, true))
      .add(Pair.of(ResetTuningDetectionService.class, true))
      .add(Pair.of(UsbVersionListener.class, true))
      .add(Pair.of(GoogleAnalyticsService.class, true))
      .add(Pair.of(DeepSleepParticipant.class, true))
      .add(Pair.of(AssistModeParticipant.class, true))
      .add(Pair.of(Bes3IbdUpdateFacade.class, true))
      .add(Pair.of(Bes3IbdUpdateFacadeLegacyParticipant.class, true))
      .add(Pair.of(Bes2AdapterServiceInitializer.class, true))
      .add(Pair.of(Bes3AdapterServiceInitializer.class, true))
      .add(Pair.of(DomainServices.class, false))
      .add(Pair.of(Bes2Services.class, true))
      .add(Pair.of(Bes3Services.class, true))
      .add(Pair.of(FeatureServices.class, true))
      .add(Pair.of(SystemGenerationBrandingService.class, true))
      .add(Pair.of(MenuModuleStarter.class, false))
      .add(Pair.of(Bes2IbdUpdateFacade.class, false))
      .add(Pair.of(BctOperationStateHandler.class, true))
      .add(Pair.of(PermissionServicesInitializer.class, true))
      .add(Pair.of(SystemStateServicesInitializer.class, true))
      .add(Pair.of(CanEShiftParticipant.class, true))
      .add(Pair.of(BctServicesInitializer.class, true))
      .add(Pair.of(SmUpdateService.class, true))
      .add(Pair.of(ToolUpdateButtonProvider.class, true))
      .add(Pair.of(BbpGuaranteeService.class, true))
      .add(Pair.of(BctBbpGuaranteeService.class, true))
      .add(Pair.of(ObcPermissionsFacade.class, true))
      .build();

   @Inject
   public ServiceInitializer(Injector injector, TaskFactory taskFactory) {
      this.injector = injector;
      this.taskFactory = taskFactory;
   }

   public void initServices() {
      LOGGER.info("Initialize services");
      this.initServicesSynchronous();
      this.triggerAsynchronousInitializationOfRemainingServices();
   }

   public void shutdown() {
      LOGGER.info("Start shutting down services");
      long startTime = System.currentTimeMillis();
      this.initializedInitializables.removeIf(it -> {
         try {
            it.shutdown();
            return true;
         } catch (Exception e) {
            LOGGER.error("Error shutting down {}", it.getClass().getSimpleName(), e);
            return false;
         }
      });
      long passedMilliseconds = System.currentTimeMillis() - startTime;
      LOGGER.info("Finished shutting down services within '{}' ms", passedMilliseconds);
   }

   public List<Initializable> getInitializedInitializables() {
      return this.initializedInitializables;
   }

   public List<AddressBook> getInitializedParticipants() {
      return this.initializedParticipants;
   }

   public List<IService> getInitializedServices() {
      return this.initializedServices;
   }

   private void initServicesSynchronous() {
      LOGGER.info("Start synchronous service initialization");
      long startTime = System.currentTimeMillis();
      this.initServicesSynchronousAction();
      long passedMilliseconds = System.currentTimeMillis() - startTime;
      LOGGER.info("Finished synchronous service initialization within '{}' ms", passedMilliseconds);
   }

   private void initServicesSynchronousAction() {
      List<Class<? extends Initializable>> synchronousServices = this.serviceList.stream().filter(item -> !item.getRight()).map(Pair::getLeft).toList();
      LOGGER.info("Init '{}' services synchronously", synchronousServices.size());
      List<Initializable> inited = synchronousServices.stream().map(this::initService).toList();
      this.initializedInitializables.addAll(inited);
      this.initializedServices.addAll(inited.stream().filter(IService.class::isInstance).map(IService.class::cast).toList());
      this.initializedParticipants
         .addAll(
            inited.stream()
               .filter(AbstractParticipant.class::isInstance)
               .map(AbstractParticipant.class::cast)
               .map(AbstractParticipant::getAddressBook)
               .toList()
         );
   }

   private void triggerAsynchronousInitializationOfRemainingServices() {
      LOGGER.info("Triggering asynchronous initialization of remaining services");
      this.asyncInitServicesTask = this.taskFactory.create("Asynchronous service initialization").background(() -> {
         this.initFurtherServices();
         this.fireCallbackIfNecessary();
      }).execute();
   }

   private void initFurtherServices() throws InterruptedException, TimeoutException {
      LOGGER.info("Start initialization of further services");
      long startTime = System.currentTimeMillis();
      this.initFurtherServicesAction();
      long passedMilliseconds = System.currentTimeMillis() - startTime;
      LOGGER.info("Finished initialization of further services within '{}' ms", passedMilliseconds);
   }

   private void initFurtherServicesAction() throws TimeoutException, InterruptedException {
      List<Class<? extends Initializable>> asynchronousServices = this.serviceList.stream().filter(Pair::getRight).map(Pair::getLeft).toList();
      LOGGER.info("initFurtherServicesAction '{}' services asynchronously", asynchronousServices.size());
      ExecutorService executorService = Executors.newFixedThreadPool(64);
      asynchronousServices.forEach(cls -> executorService.execute(() -> {
         Initializable inited = this.initService(cls);
         this.initializedInitializables.add(inited);
         if (inited instanceof AbstractParticipant participant) {
            this.initializedParticipants.add(participant.getAddressBook());
         } else if (inited instanceof IService service) {
            this.initializedServices.add(service);
         }
      }));
      executorService.shutdown();
      if (!executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.MILLISECONDS)) {
         throw new TimeoutException("ServiceIntializer: Timeout initializing service.");
      }
   }

   private Initializable initService(Class<? extends Initializable> cls) {
      LOGGER.trace("initService(): '{}'", cls.getSimpleName());
      Initializable service = this.injector.getInstance(cls);
      LOGGER.trace("initService() done: '{}'", cls.getSimpleName());

      try {
         service.init();
      } catch (Throwable e) {
         LOGGER.error("Error initializing {}", cls.getSimpleName(), e);
         if (service instanceof AbstractParticipant) {
            ((AbstractParticipant)service).modify(new InitializationErrors(((AbstractParticipant)service).getAddressBook()), it -> {
               it.add(new ExceptionThrown(e));
               return it;
            });
         }
      }

      return service;
   }

   private synchronized void fireCallbackIfNecessary() {
      this.serviceInitializationStatus.setServiceInitializationDone(true);
      if (Objects.nonNull(this.onFinishedCallback)) {
         this.fireCallback(this.onFinishedCallback);
      }
   }

   private void fireCallback(Runnable callback) {
      LOGGER.debug("Fire service initialization done callback");
      callback.run();
   }

   public synchronized void setOnDoneCallback(Runnable onServiceInitializationDone) {
      if (this.serviceInitializationStatus.isServiceInitializationDone()) {
         this.fireCallback(onServiceInitializationDone);
      } else {
         this.onFinishedCallback = onServiceInitializationDone;
      }
   }

   public void waitForAsynchronousServices() throws InterruptedException, TimeoutException, ExecutionException {
      this.asyncInitServicesTask.awaitDone(10000L);
   }
}
