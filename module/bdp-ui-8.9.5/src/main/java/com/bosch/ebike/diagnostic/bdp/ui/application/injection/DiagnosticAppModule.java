package com.bosch.ebike.diagnostic.bdp.ui.application.injection;

import com.bosch.ebike.diagnostic.base.domain.communication.usb.hid.Hid;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.hid.HidImpl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.MessageBusProviders.MessageBusProvider;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.MessageBusProviders.MessageBusProvider.AppGatewayProvider;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.MessageBusProviders.MessageBusProvider.BrokerProvider;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.MessageBusProviders.MessageBusProvider.MessageBusAntiLockBrakeSystemProvider;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.MessageBusProviders.MessageBusProvider.MessageBusBattery0Provider;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.MessageBusProviders.MessageBusProvider.MessageBusBattery1Provider;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.MessageBusProviders.MessageBusProvider.MessageBusConnectModuleProvider;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.MessageBusProviders.MessageBusProvider.MessageBusDriveUnitProvider;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.MessageBusProviders.MessageBusProvider.MessageBusHeadUnitProvider;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.MessageBusProviders.MessageBusProvider.MessageBusRemoteControlProvider;
import com.bosch.ebike.diagnostic.base.domain.framework.persistence.properties.ConfigurationProperties;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes3IbdUpdateFacade;
import com.bosch.ebike.diagnostic.base.domain.service.common.issues.IssueDetailsProvider;
import com.bosch.ebike.diagnostic.base.domain.service.common.issues.IssueDetailsProviderImpl;
import com.bosch.ebike.diagnostic.base.domain.service.systeminformation.SystemInformationCollector;
import com.bosch.ebike.diagnostic.base.domain.service.systeminformation.SystemInformationCollectorImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlGoogleAnalyticsEventDispatcher;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlGoogleAnalyticsEventDispatcherFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.EnumPropertyResolver;
import com.bosch.ebike.diagnostic.base.ui.i18n.PropertyResolver;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextPropertyResolver;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.base.ui.style.impl.BdFormatterImpl;
import com.bosch.ebike.diagnostic.base.ui.style.impl.LanguageWrapperImpl;
import com.bosch.ebike.diagnostic.base.ui.system.FileChooserFactory;
import com.bosch.ebike.diagnostic.bdp.communication.adapter.bct.BctImpl;
import com.bosch.ebike.diagnostic.bdp.communication.adapter.ibdupdate.Bes3IbdUpdateFacadeImpl;
import com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook.ServiceBookCloudFacadeImpl;
import com.bosch.ebike.diagnostic.bdp.domain.service.bes2.interaction.Bes2InteractionParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.bes2.interaction.WindowsBes2InteractionParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.idconflict.IdConflictParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.idconflict.IdConflictParticipantImpl;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookCloudFacade;
import com.bosch.ebike.diagnostic.bdp.domain.service.statemachine.StateMachineParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.teamviewer.TeamViewerInteractionParticipant;
import com.bosch.ebike.diagnostic.bdp.domain.service.teamviewer.WindowsTeamViewerInteractionParticipant;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctPopupProviderImpl;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctRunnable;
import com.bosch.ebike.diagnostic.bdp.ui.common.application.injection.TextInjectionListener;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.PopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar.ActionBarControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar.ActionBarViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.DeleteProblemPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.DeleteProblemPopupProviderImpl;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailManager;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdPopupManager;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupProviderImpl;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PngImageConverter;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PngImageConverterImpl;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleStatusArea;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.ServiceIntervalPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.ServiceIntervalPopupProviderImpl;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.control.googleanalytics.GoogleAnalyticsEventDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailManagerImpl;
import com.bosch.ebike.diagnostic.bdp.ui.popup.provider.BdPopupProviderImpl;
import com.bosch.ebike.diagnostic.bdp.ui.service.BdpDatabaseConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.util.ApplicationUtils;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationClipboard;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.PngChartConverter;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.PngChartConverterImpl;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.JsonReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.JsonReportGeneratorImpl;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.StatusAreaViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.BctRunnableImpl;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.BusProvider;
import com.bosch.ebike.diagnostic.common.common.inject.OverridableModule;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.impl.SettingsImpl;
import com.bosch.ebike.diagnostic.common.common.util.AppUtils;
import com.bosch.ebike.diagnostic.communication.bct.bes3.BctUsbHandler;
import com.bosch.ebike.diagnostic.communication.bct.bes3.connectionstate.Bes3BctConnectionStateProvider;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctConnectionStateProvider;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriverProvider;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleProofUtil;
import com.bosch.ebike.diagnostic.domain.persistence.database.DatabaseConfiguration;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModuleRegistry;
import com.bosch.ebike.diagnostic.domain.securitymodule.impl.SecurityModuleRegistryImpl;
import com.bosch.ebike.messagebus.Broker;
import com.bosch.ebike.messagebus.MessageBus;
import com.bosch.ebike.messagebus.MessageBus.AntiLockBrakeSystem;
import com.bosch.ebike.messagebus.MessageBus.Battery;
import com.bosch.ebike.messagebus.MessageBus.Battery2;
import com.bosch.ebike.messagebus.MessageBus.ConnectModule;
import com.bosch.ebike.messagebus.MessageBus.DriveUnit;
import com.bosch.ebike.messagebus.MessageBus.HeadUnit;
import com.bosch.ebike.messagebus.MessageBus.RemoteControl;
import com.bosch.ebike.messagebus.gateway.AppGateway;
import com.bosch.ebike.messagebus.gateway.SequenceNumberStore;
import com.google.inject.AbstractModule;
import com.google.inject.Binder;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import com.google.inject.name.Names;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ProxySelector;
import java.nio.charset.StandardCharsets;
import java.time.InstantSource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.function.Consumer;
import javafx.application.Application;
import javafx.application.HostServices;
import javafx.stage.Stage;
import org.apache.commons.validator.routines.EmailValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DiagnosticAppModule extends AbstractModule {
   private static final Logger LOGGER = LoggerFactory.getLogger(DiagnosticAppModule.class);
   /**
    * Das Original band sun.net.spi.DefaultProxySelector (in java.base nicht exportiert, daher nicht
    * direkt referenzierbar). java.net.ProxySelector legt beim Klassenstart genau eine Instanz dieser
    * Klasse an; DefaultProxySelector ist zustandslos, eine gemeinsam genutzte Instanz verhält sich
    * wie eine frisch erzeugte.
    */
   private static final ProxySelector DEFAULT_PROXY_SELECTOR = ProxySelector.getDefault();
   protected final Application application;
   protected final Stage stage;
   protected final List<OverridableModule> submodules;
   protected StateMachineParticipant startupStateMachine;

   public DiagnosticAppModule(Application application, Stage stage, List<OverridableModule> submodules) {
      this.application = application;
      this.stage = stage;
      this.submodules = submodules;
   }

   protected Map<Class<?>, Consumer<Binder>> createBindings(Map<Class<?>, Consumer<Binder>> bindings) {
      this.submodules.forEach(submodule -> bindings.put(submodule.getBindingKey(), b -> b.install(submodule)));
      bindings.put(LanguageWrapper.class, b -> b.bind(LanguageWrapper.class).to(LanguageWrapperImpl.class));
      bindings.put(BdFormatter.class, b -> b.bind(BdFormatter.class).to(BdFormatterImpl.class));
      bindings.put(JsonReportGenerator.class, b -> b.bind(JsonReportGenerator.class).to(JsonReportGeneratorImpl.class));
      bindings.put(HostServices.class, b -> b.bind(HostServices.class).toProvider(this.application::getHostServices));
      bindings.put(AppUtils.class, b -> b.bind(AppUtils.class).toProvider(ApplicationUtils::getInstance));
      bindings.put(BdPopupManager.class, b -> b.bind(BdPopupManager.class).in(Singleton.class));
      bindings.put(ConfigurationProperties.class, b -> b.bind(ConfigurationProperties.class).toProvider(this::configurationProperties));
      bindings.put(Bus.class, b -> b.bind(Bus.class).toProvider(BusProvider.class));
      bindings.put(BdPropertiesFactory.class, b -> b.requestStaticInjection(BdPropertiesFactory.class));
      bindings.put(ConfigurationClipboard.class, b -> b.requestStaticInjection(ConfigurationClipboard.class));
      bindings.put(PropertyResolver.class, b -> {
         b.bind(PropertyResolver.class).annotatedWith(Names.named("textPropertyResolver")).to(TextPropertyResolver.class);
         b.bind(PropertyResolver.class).annotatedWith(Names.named("enumPropertyResolver")).to(EnumPropertyResolver.class);
         b.bind(PropertyResolver.class).annotatedWith(Names.named("stringPropertyResolver")).to(PropertyResolver.class);
      });
      bindings.put(PngChartConverter.class, b -> b.bind(PngChartConverter.class).to(PngChartConverterImpl.class));
      bindings.put(PngImageConverter.class, b -> b.bind(PngImageConverter.class).to(PngImageConverterImpl.class));
      bindings.put(Broker.class, b -> b.bind(Broker.class).toProvider(BrokerProvider.class).in(Singleton.class));
      bindings.put(AppGateway.class, b -> b.bind(AppGateway.class).toProvider(AppGatewayProvider.class).in(Singleton.class));
      bindings.put(MessageBus.class, b -> b.bind(MessageBus.class).toProvider(MessageBusProvider.class).in(Singleton.class));
      bindings.put(AntiLockBrakeSystem.class, b -> b.bind(AntiLockBrakeSystem.class).toProvider(MessageBusAntiLockBrakeSystemProvider.class));
      bindings.put(ConnectModule.class, b -> b.bind(ConnectModule.class).toProvider(MessageBusConnectModuleProvider.class));
      bindings.put(RemoteControl.class, b -> b.bind(RemoteControl.class).toProvider(MessageBusRemoteControlProvider.class));
      bindings.put(HeadUnit.class, b -> b.bind(HeadUnit.class).toProvider(MessageBusHeadUnitProvider.class));
      bindings.put(Battery.class, b -> b.bind(Battery.class).toProvider(MessageBusBattery0Provider.class));
      bindings.put(Battery2.class, b -> b.bind(Battery2.class).toProvider(MessageBusBattery1Provider.class));
      bindings.put(DriveUnit.class, b -> b.bind(DriveUnit.class).toProvider(MessageBusDriveUnitProvider.class));
      bindings.put(IssueDetailsProvider.class, b -> b.bind(IssueDetailsProvider.class).to(IssueDetailsProviderImpl.class));
      bindings.put(IdConflictParticipant.class, b -> b.bind(IdConflictParticipant.class).to(IdConflictParticipantImpl.class));
      bindings.put(Bes2InteractionParticipant.class, b -> b.bind(Bes2InteractionParticipant.class).to(WindowsBes2InteractionParticipant.class));
      bindings.put(
         TeamViewerInteractionParticipant.class, b -> b.bind(TeamViewerInteractionParticipant.class).to(WindowsTeamViewerInteractionParticipant.class)
      );
      bindings.put(Stage.class, b -> b.bind(Stage.class).annotatedWith(Names.named("primaryStage")).toInstance(this.stage));
      bindings.put(SequenceNumberStore.class, b -> b.bind(SequenceNumberStore.class).toInstance(new SequenceNumberStore()));
      bindings.put(FileChooserFactory.class, b -> b.bind(FileChooserFactory.class).toProvider(() -> FileChooserFactory.createFactory(false)));
      bindings.put(SecurityModuleDriverProvider.class, b -> b.bind(SecurityModuleDriverProvider.class).to(SecurityModuleRegistryImpl.class));
      bindings.put(SecurityModuleRegistry.class, b -> b.bind(SecurityModuleRegistry.class).to(SecurityModuleRegistryImpl.class));
      bindings.put(SystemInformationCollector.class, b -> b.bind(SystemInformationCollector.class).to(SystemInformationCollectorImpl.class));
      bindings.put(
         ControlGoogleAnalyticsEventDispatcher.class, b -> b.bind(ControlGoogleAnalyticsEventDispatcher.class).to(GoogleAnalyticsEventDispatcher.class)
      );
      this.requestStaticInjection(ControlGoogleAnalyticsEventDispatcherFactory.class);
      bindings.put(InstantSource.class, b -> b.bind(InstantSource.class).toInstance(InstantSource.system()));
      bindings.put(EmailValidator.class, b -> b.bind(EmailValidator.class).toInstance(EmailValidator.getInstance()));
      bindings.put(ServiceBookCloudFacade.class, b -> b.bind(ServiceBookCloudFacade.class).to(ServiceBookCloudFacadeImpl.class));
      bindings.put(BdDetailManager.class, b -> b.bind(BdDetailManager.class).to(BdDetailManagerImpl.class));
      bindings.put(
         ProxySelector.class, b -> b.bind(ProxySelector.class).annotatedWith(Names.named("defaultProxySelector")).toProvider(() -> DEFAULT_PROXY_SELECTOR)
      );
      bindings.put(Bes3IbdUpdateFacade.class, b -> b.bind(Bes3IbdUpdateFacade.class).to(Bes3IbdUpdateFacadeImpl.class));
      bindings.put(BdPopupProvider.class, b -> b.bind(BdPopupProvider.class).to(BdPopupProviderImpl.class));
      bindings.put(PopupProvider.class, b -> b.bind(PopupProvider.class).to(PopupProviderImpl.class));
      bindings.put(BctPopupProvider.class, b -> b.bind(BctPopupProvider.class).to(BctPopupProviderImpl.class));
      bindings.put(ServiceIntervalPopupProvider.class, b -> b.bind(ServiceIntervalPopupProvider.class).to(ServiceIntervalPopupProviderImpl.class));
      bindings.put(Settings.class, b -> b.bind(Settings.class).to(SettingsImpl.class));
      bindings.put(Hid.class, b -> b.bind(Hid.class).to(HidImpl.class));
      bindings.put(BctConnectionStateProvider.class, b -> b.bind(BctConnectionStateProvider.class).to(BctImpl.class));
      bindings.put(Bes3BctConnectionStateProvider.class, b -> b.bind(Bes3BctConnectionStateProvider.class).to(BctUsbHandler.class));
      bindings.put(SecurityModuleProofUtil.class, b -> b.bind(SecurityModuleProofUtil.class).toInstance(SecurityModuleProofUtil.INSTANCE));
      bindings.put(DeleteProblemPopupProvider.class, b -> b.bind(DeleteProblemPopupProvider.class).to(DeleteProblemPopupProviderImpl.class));
      bindings.put(BdModuleStatusArea.class, b -> b.bind(BdModuleStatusArea.class).to(StatusAreaViewModel.class));
      bindings.put(ActionBarControl.class, b -> b.bind(ActionBarControl.class).to(ActionBarViewModel.class));
      bindings.put(
         DatabaseConfiguration.class,
         b -> b.bind(DatabaseConfiguration.class).annotatedWith(Names.named("DatabaseConfiguration_Main")).toInstance(BdpDatabaseConfiguration.INSTANCE)
      );
      bindings.put(BctRunnable.class, b -> b.bind(BctRunnable.class).to(BctRunnableImpl.class));
      return bindings;
   }

   @Override
   protected void configure() {
      Map<Class<?>, Consumer<Binder>> bindings = this.createBindings(new HashMap<>());
      bindings.forEach((c, b) -> b.accept(this.binder()));
      this.install(TextInjectionListener.getModule());
   }

   @Provides
   @Singleton
   @Named("StartupStateMachine")
   public StateMachineParticipant getStartupStateMachine() {
      if (this.startupStateMachine == null) {
         try {
            this.startupStateMachine = new StateMachineParticipant();
         } catch (Exception stateException) {
            this.startupStateMachine = null;
            throw new RuntimeException("Something bad happened during startup state machine setup\n {}", stateException);
         }
      }

      return this.startupStateMachine;
   }

   ConfigurationProperties configurationProperties() {
      Properties properties = new Properties();

      try (
         InputStream is = ConfigurationProperties.class.getResourceAsStream("/configuration.properties");
         InputStreamReader isr = new InputStreamReader(is, StandardCharsets.UTF_8);
      ) {
         properties.load(isr);
      } catch (IOException e) {
         LOGGER.error("Failed to load configuration properties", e);
      }

      return new ConfigurationProperties(properties);
   }
}
