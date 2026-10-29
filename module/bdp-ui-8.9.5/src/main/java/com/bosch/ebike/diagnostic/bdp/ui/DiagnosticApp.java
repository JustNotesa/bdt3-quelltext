package com.bosch.ebike.diagnostic.bdp.ui;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2AdapterModule;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3AdapterModule;
import com.bosch.ebike.diagnostic.adapter.lbtp.LbtpAdapterModule;
import com.bosch.ebike.diagnostic.adapter.yubi.YubiHsmModule;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ble.BleDeviceFactoryModule;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.WinUsbModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.fielddata.FieldData.Methods.Send;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.lock.ToolIsUp.DataPoints.WasLastToolTerminationCrash;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.lock.ToolIsUp.Methods.OnApplicationStart;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Events.BrowserLoginLogoutComplete;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.DataPoints.CustomUrlsAreBeingUsed;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpsConfigurationProvider;
import com.bosch.ebike.diagnostic.base.domain.service.version.CurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.swsm.SwsmModule;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.base.ui.control.datepicker.ControlModule;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.base.ui.style.font.BdFontI18n;
import com.bosch.ebike.diagnostic.base.ui.style.label.BdLabelI18n;
import com.bosch.ebike.diagnostic.bdp.communication.adapter.CommunicationAdapterModule;
import com.bosch.ebike.diagnostic.bdp.communication.adapter.obc.ObcAdapterModule;
import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.injection.BctBbpGuaranteeServiceModule;
import com.bosch.ebike.diagnostic.bdp.ui.application.frame.ApplicationWindowManager;
import com.bosch.ebike.diagnostic.bdp.ui.application.frame.BdApplicationView;
import com.bosch.ebike.diagnostic.bdp.ui.application.frame.BdApplicationViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.application.injection.BikeParticipantsFactoryModule;
import com.bosch.ebike.diagnostic.bdp.ui.application.injection.DiagnosticAppModule;
import com.bosch.ebike.diagnostic.bdp.ui.application.injection.PopupFactoriesModule;
import com.bosch.ebike.diagnostic.bdp.ui.application.injection.ServiceCompatibilityModule;
import com.bosch.ebike.diagnostic.bdp.ui.application.injection.ViewModelFactoriesModule;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.MenuModule;
import com.bosch.ebike.diagnostic.bdp.ui.browser.injection.BrowserModule;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupLayerManagerModule;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.CoroutinesUiModule;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.ConcurrentModule;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2.ComponentTile2Module;
import com.bosch.ebike.diagnostic.bdp.ui.service.ApplicationService;
import com.bosch.ebike.diagnostic.bdp.ui.service.ServiceInitializer;
import com.bosch.ebike.diagnostic.bdp.ui.service.ServiceInitializerUi;
import com.bosch.ebike.diagnostic.bdp.ui.service.logentry.LogEntryService;
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.ProductNameServiceModule;
import com.bosch.ebike.diagnostic.bdp.ui.util.ApplicationUtils;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.TileHolderModule;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.guice.ContainerImportViewModule;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepModule;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices.UnsavedServicesPopupManager;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.inject.OverridableModule;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.service.CoroutinesModule;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.ExternalUrls;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.McspUsbModule;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusModule;
import com.bosch.ebike.diagnostic.credentialmanager.injection.CredentialManagerModule;
import com.bosch.ebike.diagnostic.domain.bct.internal.BctServicesModule;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.injection.BbpGuaranteeServiceModule;
import com.bosch.ebike.diagnostic.domain.persistence.database.DatabaseModule;
import com.bosch.ebike.diagnostic.domain.securitymodule.SecurityModuleInjectModule;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModule.DataPoints.IsSoftwareSecurityModule;
import com.bosch.ebike.diagnostic.feature.FeatureModule;
import com.bosch.ebike.diagnostic.service.DomainServicesModule;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ServicesModule;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffParserModule;
import com.bosch.ebike.diagnostic.service.bes3.Bes3ServicesModule;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.BikeFlashStateMachineModule;
import com.bosch.ebike.diagnostic.service.bes3.container.api.Bes3BinaryFormatsModule;
import com.google.inject.AbstractModule;
import com.google.inject.Guice;
import com.google.inject.Injector;
import com.vdurmont.semver4j.Semver;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.MvvmFX;
import de.saxsys.mvvmfx.ViewTuple;
import java.text.MessageFormat;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.event.EventHandler;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.stage.WindowEvent;
import javax.inject.Inject;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DiagnosticApp extends Application {
   private static final Logger LOGGER = LoggerFactory.getLogger(DiagnosticApp.class);
   public static final String APPLICATION_ROOT_STACK_PANE = "applicationRootStackPane";
   public static final String PAN_MODULE_SCROLL_PANE = "panModuleScrollPane";
   protected static double initialWidth = 1280.0;
   protected static double initialHeight = 720.0;
   protected static double minimumWidth = 1280.0;
   protected static double minimumHeight = 720.0;
   private boolean closeToolConfirmationPopupIsShowing = false;
   protected Injector injector;
   protected Stage primaryStage = null;
   @Inject
   protected Bus bus;
   @Inject
   protected ParticipantMixin mixin;
   @Inject
   protected ServiceInitializer serviceInitializer;
   @Inject
   protected ServiceInitializerUi serviceInitializerUi;
   @Inject
   private ApplicationWindowManager applicationWindowManager;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private Settings settings;
   @Inject
   private UnsavedServicesPopupManager unsavedServicesPopupManager;
   protected StackPane rootStackpane = new StackPane();
   EventHandler<WindowEvent> eventHandlerBdpStop;
   private ConcurrentModule concurrentModule;

   public static void centerStage(Stage primaryStage) {
      Rectangle2D primaryScreenBounds = Screen.getPrimary().getVisualBounds();
      double screenWidth = primaryScreenBounds.getWidth();
      double screenHeight = primaryScreenBounds.getHeight();
      if (screenWidth < initialWidth) {
         initialWidth = Math.max(screenWidth, minimumWidth);
      }

      if (screenHeight < initialHeight) {
         initialHeight = Math.max(screenHeight, minimumHeight);
      }

      primaryStage.setX(Math.max(0.0, (screenWidth - initialWidth) * 0.5));
      primaryStage.setY(Math.max(0.0, (screenHeight - initialHeight) * 0.5));
      primaryStage.setWidth(initialWidth);
      primaryStage.setHeight(initialHeight);
   }

   public static ViewTuple<BdApplicationView, BdApplicationViewModel> createView(Injector injector, Stage primaryStage, StackPane rootPane) {
      LOGGER.debug("Creating GUI ...");
      MvvmFX.setCustomDependencyInjector(injector::getInstance);
      LanguageWrapper languageWrapper = injector.getInstance(LanguageWrapper.class);
      ViewTuple<BdApplicationView, BdApplicationViewModel> viewTuple = FluentViewLoader.<BdApplicationView, BdApplicationViewModel>fxmlView(
            BdApplicationView.class
         )
         .load();
      StackPane rootContentPane = new StackPane();
      rootContentPane.getChildren().add(viewTuple.getView());
      primaryStage.setTitle("Bosch eBike Diagnostic Tool");
      Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
      BdScrollPane scrollPane = new BdScrollPane();
      scrollPane.setId("panModuleScrollPane");
      scrollPane.getStyleClass().add("application-scroll-pane");
      scrollPane.setContent(rootContentPane);
      rootPane.setId("applicationRootStackPane");
      rootPane.getChildren().add(scrollPane);
      Scene scene = new Scene(rootPane);
      if (screenBounds.getWidth() < 1280.0 || screenBounds.getHeight() < 720.0) {
         minimumWidth = Math.min(minimumWidth, screenBounds.getWidth());
         minimumHeight = Math.min(minimumHeight, screenBounds.getHeight());
      }

      String mainCss = DiagnosticApp.class.getResource("/css/main.css").toExternalForm();
      scene.getStylesheets().add(mainCss);
      primaryStage.setScene(scene);
      Runnable adaptToScreen = () -> {
         Window window = scene.getWindow();
         Double sceneWidth = scene.widthProperty().get();
         Double stageWidth = window.widthProperty().get();
         if (stageWidth != null && !stageWidth.isNaN() && sceneWidth != null && !sceneWidth.isNaN() && sceneWidth != 0.0) {
            double horInsets = window.getWidth() - scene.getWidth() - scene.getX();
            if (stageWidth < 1280.0) {
               rootContentPane.minWidthProperty().bind(Bindings.createDoubleBinding(() -> 1280.0 - horInsets));
            } else {
               rootContentPane.minWidthProperty().unbind();
               rootContentPane.setMinWidth(-1.0);
            }
         }
      };
      ListenerHandle.<Window>createReadableFor(scene.windowProperty(), window -> {
         if (window != null) {
            ListenerHandle.createReadableFor(scene.yProperty(), adaptToScreen).subscribeUntilChangeOf(scene.windowProperty());
            ListenerHandle.createReadableFor(scene.heightProperty(), adaptToScreen).subscribeUntilChangeOf(scene.windowProperty());
            ListenerHandle.createReadableFor(window.heightProperty(), adaptToScreen).subscribeUntilChangeOf(scene.windowProperty());
            adaptToScreen.run();
         }
      }).readAndSubscribe();
      ListenerHandle.<BdLanguage>createReadableFor(languageWrapper.selectedLanguageProperty(), selectedLanguage -> {
         if (selectedLanguage != null) {
            BdFontI18n.getFontForLanguage(selectedLanguage).assignTo(primaryStage.getScene());
            BdLabelI18n.getLabelConfigurationForLanguage(selectedLanguage).assignTo(primaryStage.getScene());
         }
      }).readAndSubscribe();
      primaryStage.setMinWidth(minimumWidth);
      primaryStage.setMinHeight(minimumHeight);
      centerStage(primaryStage);
      createListenerForIconifiedProperty(primaryStage);
      primaryStage.show();
      return viewTuple;
   }

   private static void createListenerForIconifiedProperty(Stage primaryStage) {
      primaryStage.iconifiedProperty().addListener((obs, oldValue, newValue) -> {
         LOGGER.info("Minimize Event - Window minimized? {}", newValue);
         if (!newValue) {
            if (primaryStage.isMaximized()) {
               primaryStage.setMaximized(false);
               primaryStage.setMaximized(true);
            } else {
               primaryStage.setMaximized(true);
               primaryStage.setMaximized(false);
            }
         }
      });
   }

   public static void main(String[] args) {
      Thread.setDefaultUncaughtExceptionHandler((thread, exception) -> LOGGER.error("Uncaught exception:", exception));
      launch(args);
   }

   @Override
   public void start(Stage primaryStage) {
      try {
         this.primaryStage = primaryStage;
         this.primaryStage.setMaximized(true);
         HttpsConfigurationProvider.initTLS();
         AbstractModule appModule = this.getModule();
         PopupLayerManagerModule popupLayerManagerModule = new PopupLayerManagerModule(this.rootStackpane);
         MenuModule menuModule = new MenuModule();
         ContainerImportViewModule containerModule = new ContainerImportViewModule();
         this.concurrentModule = new ConcurrentModule();
         ControlModule controlModule = new ControlModule();
         TileHolderModule tileHolderModule = new TileHolderModule();
         BikeFlashStateMachineModule bikeFlashStateMachineModule = new BikeFlashStateMachineModule();
         PopupFactoriesModule popupFactoriesModule = new PopupFactoriesModule();
         ProductionStepModule productionViewModule = new ProductionStepModule();
         DatabaseModule databaseModule = new DatabaseModule();
         BleDeviceFactoryModule bleDevicesModule = new BleDeviceFactoryModule();
         ViewModelFactoriesModule viewModelFactoriesModule = new ViewModelFactoriesModule();
         ProductNameServiceModule productNameServiceModule = new ProductNameServiceModule();
         BikeParticipantsFactoryModule bikeParticipantsFactoryModule = new BikeParticipantsFactoryModule();
         CoroutinesModule serviceModule = new CoroutinesModule();
         CoroutinesUiModule serviceUiModule = new CoroutinesUiModule();
         DomainServicesModule domainServicesModule = new DomainServicesModule();
         ComponentTile2Module componentTile2Module = new ComponentTile2Module();
         Bes2AdapterModule bes2AdapterModule = new Bes2AdapterModule();
         Bes3AdapterModule bes3AdapterModule = new Bes3AdapterModule();
         Bes2ServicesModule bes2ServicesModule = new Bes2ServicesModule();
         Bes3ServicesModule bes3ServicesModule = new Bes3ServicesModule();
         ServiceCompatibilityModule serviceCompatibilityModule = new ServiceCompatibilityModule();
         CffParserModule cffParserModule = new CffParserModule();
         CommunicationAdapterModule communicationAdapterModule = new CommunicationAdapterModule();
         FeatureModule featureModule = new FeatureModule();
         WinUsbModule winUsbModule = new WinUsbModule();
         MessageBusModule messageBusModule = new MessageBusModule();
         BctServicesModule bctServicesModule = new BctServicesModule();
         LbtpAdapterModule lbtpAdapterModule = new LbtpAdapterModule();
         ObcAdapterModule obcAdapterModule = new ObcAdapterModule();
         SecurityModuleInjectModule smModule = new SecurityModuleInjectModule();
         BctBbpGuaranteeServiceModule bctBbpGuaranteeServiceModule = new BctBbpGuaranteeServiceModule();
         BbpGuaranteeServiceModule bbpGuaranteeServiceModule = new BbpGuaranteeServiceModule();
         Bes3BinaryFormatsModule bes3BinaryFormatsModule = new Bes3BinaryFormatsModule();
         this.injector = Guice.createInjector(
            appModule,
            this.concurrentModule,
            containerModule,
            menuModule,
            controlModule,
            tileHolderModule,
            bikeFlashStateMachineModule,
            popupFactoriesModule,
            popupLayerManagerModule,
            productionViewModule,
            databaseModule,
            bleDevicesModule,
            viewModelFactoriesModule,
            productNameServiceModule,
            bikeParticipantsFactoryModule,
            serviceModule,
            serviceUiModule,
            domainServicesModule,
            componentTile2Module,
            bes2AdapterModule,
            bes3AdapterModule,
            bes2ServicesModule,
            bes3ServicesModule,
            serviceCompatibilityModule,
            cffParserModule,
            communicationAdapterModule,
            featureModule,
            winUsbModule,
            messageBusModule,
            bctServicesModule,
            lbtpAdapterModule,
            smModule,
            obcAdapterModule,
            bctBbpGuaranteeServiceModule,
            bbpGuaranteeServiceModule,
            bes3BinaryFormatsModule
         );
         this.injector.injectMembers(this);
         this.serviceInitializer.initServices();
         this.logBdpStart();
         this.logPotentialOccurredToolCrash();
         this.triggerToolIsUpInfoPublishing();
         this.mixin.subscribe(BrowserLoginLogoutComplete.INSTANCE, this::bringToFront);
         ViewTuple<BdApplicationView, BdApplicationViewModel> applicationViewTuple = createView(this.injector, primaryStage, this.rootStackpane);
         this.setTitleAndSubscribe(primaryStage);
         applicationViewTuple.getViewModel().injectWindowTitle(primaryStage);
         this.initListeners(primaryStage);
         primaryStage.toFront();
         this.injector.getInstance(ApplicationService.class).init();
         this.serviceInitializer.setOnDoneCallback(this::onServiceInitializationDone);
      } catch (Exception e) {
         LOGGER.error("Exception in DiagnosticApp.start()", e);
         throw new IllegalStateException("Could not start the BdpApplication due to an unexpected error!", e);
      }
   }

   private void logPotentialOccurredToolCrash() {
      if (this.bus.read(WasLastToolTerminationCrash.INSTANCE)) {
         LOGGER.warn("BDP did not terminate ordinary last time!");
      }
   }

   private void triggerToolIsUpInfoPublishing() {
      this.bus.rpcAsync(OnApplicationStart.INSTANCE, null, either -> {
         if (either.isLeft()) {
            ErrorResult error = either.getLeft();
            if (error instanceof ExceptionThrown) {
               LOGGER.warn("Failed to publish 'BDP is up' info", ((ExceptionThrown)error).getE());
            } else {
               LOGGER.warn("Failed to publish 'BDP is up' info");
            }
         } else {
            LOGGER.debug("Success publishing 'BDP is up' info");
         }
      });
   }

   private void logBdpStart() {
      LOGGER.info("Started BDP version is '{}'", CurrentBdpVersion.getBdpVersion().replaceFirst("^\\D+", ""));
   }

   protected AbstractModule getModule() {
      return new DiagnosticAppModule(this, this.primaryStage, this.getSubmodules());
   }

   @NotNull
   protected List<OverridableModule> getSubmodules() {
      McspUsbModule mcspUsbModule = new McspUsbModule();
      YubiHsmModule yubiHsmModule = new YubiHsmModule();
      SwsmModule swsmModule = new SwsmModule();
      BrowserModule browserModule = new BrowserModule();
      CredentialManagerModule credentialManagerModule = new CredentialManagerModule();
      return List.of(mcspUsbModule, yubiHsmModule, swsmModule, browserModule, credentialManagerModule);
   }

   private void onServiceInitializationDone() {
      LOGGER.debug("On service initialization done");
      this.serviceInitializerUi
         .checkForInitializationErrors(this.serviceInitializer.getInitializedServices(), this.serviceInitializer.getInitializedParticipants());
   }

   void initListeners(Stage primaryStage) {
      LogEntryService logEntryService = this.injector.getInstance(LogEntryService.class);
      logEntryService.init(primaryStage);
      this.eventHandlerBdpStop = event -> {
         event.consume();
         this.confirmCloseApplication(confirmed -> {
            if (Boolean.TRUE.equals(confirmed)) {
               logEntryService.onCloseWindowEvent(event).whenComplete((r, t) -> {
                  if (r.isRight()) {
                     this.informDataMiningAboutToolShutdown();

                     try {
                        this.stop();
                     } catch (Exception e) {
                        LOGGER.error("error stopping BDP", e);
                     }
                  }
               });
            }

            this.closeToolConfirmationPopupIsShowing = false;
         });
      };
      primaryStage.getScene().getWindow().addEventFilter(WindowEvent.WINDOW_CLOSE_REQUEST, this.eventHandlerBdpStop);
   }

   void confirmCloseApplication(Consumer<Boolean> consumer) {
      if (this.settings.get(Setting.ExitWithoutConfirmation)) {
         this.unsavedServicesPopupManager
            .completeUnsavedServicesOfCurrentBike(
               () -> consumer.accept(false),
               () -> this.unsavedServicesPopupManager.completeUnsavedServicesOfLastMissingBike(() -> consumer.accept(false), () -> consumer.accept(true))
            );
      } else if (!this.closeToolConfirmationPopupIsShowing) {
         this.closeToolConfirmationPopupIsShowing = true;
         this.unsavedServicesPopupManager
            .completeUnsavedServicesOfCurrentBike(
               () -> consumer.accept(false),
               () -> this.unsavedServicesPopupManager
                  .completeUnsavedServicesOfLastMissingBike(() -> consumer.accept(false), this.popupProvider.getCloseToolConfirmation(consumer)::show)
            );
      }
   }

   private void informDataMiningAboutToolShutdown() {
      this.bus.rpcSync(Send.INSTANCE, Unit.INSTANCE).handle(left -> LOGGER.error(left.toString()), right -> LOGGER.info("Sended data mining on Shutdown"));
   }

   private void setTitleAndSubscribe(Stage primaryStage) {
      this.createTitle(primaryStage);
      this.mixin.subscribeToDataPoint(CurrentRole.INSTANCE, (Consumer<RoleType>) r -> Platform.runLater(() -> this.createTitle(primaryStage)));
      this.mixin.subscribeToDataPoint(CustomUrlsAreBeingUsed.INSTANCE, (Consumer<Boolean>) customUrlsAreBeingUsed -> Platform.runLater(() -> this.createTitle(primaryStage)));
   }

   private void createTitle(Stage primaryStage) {
      Semver currentVersion = this.bus.rpcSync(GetCurrentBdpVersion.INSTANCE).orElse(new Semver("0.0.0"));
      RoleType role = this.bus.read(CurrentRole.INSTANCE);
      boolean hasCustomUrls = Boolean.TRUE.equals(this.bus.read(CustomUrlsAreBeingUsed.INSTANCE));
      boolean hasSwSecurityModule = Boolean.TRUE.equals(this.bus.read(IsSoftwareSecurityModule.INSTANCE));
      ExternalUrls externalUrls = this.settings.get(Setting.ExternalUrls);
      String title = this.createApplicationTitle(Objects.toString(role, "?"), currentVersion.getValue(), hasCustomUrls, externalUrls, hasSwSecurityModule);
      primaryStage.setTitle(title);
      if (primaryStage.getIcons().isEmpty()) {
         primaryStage.getIcons().add(new Image("/images/bdp/app_icon.png"));
      }
   }

   @NotNull
   String createApplicationTitle(String role, String currentVersion, boolean hasCustomUrls, ExternalUrls externalUrls, boolean hasSwSubstitutePackage) {
      String title = "Bosch DiagnosticTool 3 - " + role + " - " + currentVersion;
      if (hasCustomUrls) {
         title = title + " \u26a0 Custom URLs!";
         LOGGER.warn("WARNING: Custom URLs are being used right now.");
      } else if (externalUrls != ExternalUrls.PROD) {
         title = title + MessageFormat.format(" \u24d8 {0} URLs!", externalUrls);
         LOGGER.info(MessageFormat.format("INFO: {0} URLs are being used right now.", externalUrls));
      }

      if (hasSwSubstitutePackage) {
         title = title + " \u24d8 Software security module";
         LOGGER.info("Software security module is being used right now.");
      }

      return title;
   }

   @Override
   public void stop() throws Exception {
      this.serviceInitializer.shutdown();
      this.bus.shutdown();
      this.bus = null;
      this.mixin = null;
      this.serviceInitializer = null;
      this.injector = null;
      Scene scene = this.primaryStage.getScene();
      if (scene != null) {
         Window window = scene.getWindow();
         if (window != null) {
            window.removeEventFilter(WindowEvent.WINDOW_CLOSE_REQUEST, this.eventHandlerBdpStop);
         }
      }

      this.eventHandlerBdpStop = null;
      this.primaryStage = null;
      this.applicationWindowManager = null;
      ScheduledExecutorService executor = this.concurrentModule.getProvidedScheduledExecutorService();
      executor.shutdownNow();

      try {
         executor.awaitTermination(5000L, TimeUnit.MILLISECONDS);
      } catch (InterruptedException e) {
         LOGGER.error("executor didn't shut down", e);
         Thread.currentThread().interrupt();
      }

      this.concurrentModule = null;
      this.quitJavaFxAndJvm();
   }

   protected void quitJavaFxAndJvm() {
      ApplicationUtils.shutdownApplication(0);
   }

   private void bringToFront(Boolean bringToFront) {
      LOGGER.info("Diagnostic App: Bringing to front '{}'", bringToFront);
      if (Boolean.TRUE.equals(bringToFront) && this.primaryStage != null) {
         LOGGER.info("Bringing application to front");
         Platform.runLater(this.applicationWindowManager::bringToFront);
      }
   }
}
