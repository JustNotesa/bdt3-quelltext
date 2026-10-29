package com.bosch.ebike.diagnostic.bdp.ui.application.frame;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlGoogleAnalyticsEventDispatcher;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewLoader.OnViewLoadedAction;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.ImageProperties;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.ApplicationMenuView;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.ApplicationMenuViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewView;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.statusarea.BctStatusAreaView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar.ActionBarView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar.ActionBarViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEvent;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventValidator;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleStatusArea;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.AssistModesView;
import com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.BikeConfigurationView;
import com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.CloudServicesView;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.details.navigation.TestNavigationView;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.overview.ComponentTestView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserView;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewView;
import com.bosch.ebike.diagnostic.bdp.ui.view.help.HelpViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionView;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.ProfileViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.CustomerReportView;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.DealerReportView;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ManufacturerReportView;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.ServiceBookView;
import com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection.ServiceInspectionView;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings.location.LogLocationValidator;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.settingsintegration.SettingsIntegrationPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.StartCenterView;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.StartCenterViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.StatusAreaView;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.StatusAreaViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.EditServiceCaseServicePartnerAction;
import com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.TicketingViewPopup;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import com.google.inject.Provider;
import de.saxsys.mvvmfx.FxmlView;
import de.saxsys.mvvmfx.InjectViewModel;
import de.saxsys.mvvmfx.ViewTuple;
import java.net.URL;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.Consumer;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.collections.ListChangeListener;
import javafx.css.CssParser;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdApplicationView extends BdApplicationFrame implements FxmlView<BdApplicationViewModel>, UserActionEventValidator {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdApplicationView.class);
   private static final Object STATUS_AREA_VISIBILITY_KEY = "statusAreaVisibility";
   public static final String APPLICATION_FRAME = "applicationFrame";
   @Inject
   protected Provider<HelpViewPopup> helpViewPopupProvider;
   @Inject
   protected Provider<SettingsIntegrationPopup> settingsIntegrationPopupProvider;
   @Inject
   protected Provider<ProfileViewPopup> profileViewPopupProvider;
   @Inject
   protected Provider<TicketingViewPopup> ticketingViewPopupProvider;
   @Inject
   private LogLocationValidator logLocationValidator;
   @Inject
   private BdFluentViewLoader viewLoader;
   @Inject
   private UserActionEventPublisher eventPublisher;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private TaskFactory taskFactory;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   protected BdPopupProvider popupsList;
   @Inject
   private EditServiceCaseServicePartnerAction editServiceCaseServicePartnerAction;
   @Inject
   private Settings settings;
   @InjectViewModel
   protected BdApplicationViewModel viewModel;
   @FXML
   protected BdApplicationFrame applicationFrame;
   private BdApplicationView.ImgProperties images;
   protected BdViewLoader<BdModuleViewModel> currentDisplayedLoader;
   @Inject
   private BdApplicationViewPopups.Provider bdApplicationViewPopupsProvider;
   @Inject
   private ControlGoogleAnalyticsEventDispatcher controlGoogleAnalyticsEventDispatcher;
   private BdApplicationViewPopups bdApplicationViewPopups;
   private Map<MenuItem, BdViewLoader<BdModuleViewModel>> mainPanelViewLoaders;
   private Map<MenuItem, Provider<? extends BdViewPopup<?, ?, ?>>> metaNavigationPopupsProvider;
   private Map<MenuItem, BdViewLoader<BdModuleViewModel>> navigationMenuItemBdViewLoaderMap;
   private BdViewPopup<?, ?, ?> profileViewPopup;
   private final KeyCodeCombination workerModeSwitch = new KeyCodeCombination(KeyCode.L, KeyCombination.ALT_DOWN, KeyCombination.CONTROL_DOWN);
   private final KeyCodeCombination forceFlash = new KeyCodeCombination(KeyCode.A, KeyCombination.ALT_DOWN, KeyCombination.CONTROL_DOWN);
   private final KeyCodeCombination forceFlashBl = new KeyCodeCombination(KeyCode.B, KeyCombination.ALT_DOWN, KeyCombination.CONTROL_DOWN);
   private final EventHandler<KeyEvent> sceneEventFilter = event -> {
      if (this.workerModeSwitch.match(event)) {
         this.viewModel.toggleWorkerMode();
      } else if (this.forceFlash.match(event)) {
         this.viewModel.setForceFlash(this.currentDisplayedLoader.getViewModel());
      } else if (this.forceFlashBl.match(event)) {
         this.viewModel.setForceFlashBl(this.currentDisplayedLoader.getViewModel());
      }
   };
   private final ChangeListener<Node> focusChangeDebugListener = (obs, ov, nv) -> LOGGER.info("New focus: {}", nv);
   private final Map<MenuItem, BdViewLoader<? extends BdViewModel>> statusAreasPerMenuItem = new EnumMap<>(MenuItem.class);

   private Map<MenuItem, BdViewLoader<BdModuleViewModel>> assignHomeViews() {
      Map<MenuItem, BdViewLoader<BdModuleViewModel>> loaders = new EnumMap<>(MenuItem.class);
      loaders.put(MenuItem.HOME, new BdViewLoader<>(this.viewLoader, StartCenterView.class));
      return loaders;
   }

   public void preloadViews() {
      this.navigationMenuItemBdViewLoaderMap
         .forEach(
            (menuItem, bdModuleViewModelBdViewLoader) -> this.taskFactory
               .create(
                  () -> {
                     if (menuItem != MenuItem.DIAGNOSTIC_PROBLEM
                        && menuItem != MenuItem.REPORT_CUSTOMER
                        && menuItem != MenuItem.REPORT_DEALER
                        && menuItem != MenuItem.REPORT_MANUFACTURER) {
                        this.loadIfNotLoadedAndInstallStatusAreaNodeListener(menuItem, (BdViewLoader<BdModuleViewModel>)bdModuleViewModelBdViewLoader);
                     }
                  }
               )
               .onFailureUI(
                  throwable -> this.loadIfNotLoadedAndInstallStatusAreaNodeListener(menuItem, (BdViewLoader<BdModuleViewModel>)bdModuleViewModelBdViewLoader)
               )
               .execute()
         );
   }

   private void loadIfNotLoadedAndInstallStatusAreaNodeListener(MenuItem menuItem, BdViewLoader<BdModuleViewModel> bdModuleViewModelBdViewLoader) {
      this.uiExecutor.execute(() -> {
         if (!bdModuleViewModelBdViewLoader.isLoaded()) {
            this.loadAndInstallStatusAreaNodeListener(menuItem, bdModuleViewModelBdViewLoader);
         }
      });
   }

   private void loadAndInstallStatusAreaNodeListener(MenuItem menuItem, BdViewLoader<BdModuleViewModel> bdModuleViewModelBdViewLoader) {
      this.uiExecutor.execute(() -> {
         bdModuleViewModelBdViewLoader.load();
         bdModuleViewModelBdViewLoader.getViewNode().setVisible(false);
         this.installStatusAreaNodeListener(bdModuleViewModelBdViewLoader, menuItem);
      });
   }

   private Map<MenuItem, BdViewLoader<BdModuleViewModel>> assignNavigationViews() {
      Map<MenuItem, BdViewLoader<BdModuleViewModel>> loaders = new EnumMap<>(MenuItem.class);
      BdViewLoader<BdModuleViewModel> loader = new BdViewLoader<>(this.viewLoader, DiagnosticOverviewView.class);
      loaders.put(MenuItem.DIAGNOSTIC, loader);
      loaders.put(MenuItem.DIAGNOSTIC_OVERVIEW, loader);
      loaders.put(MenuItem.DIAGNOSTIC_PROBLEM, new BdViewLoader<>(this.viewLoader, ComponentTestView.class));
      loaders.put(MenuItem.ASSIST_MODES, new BdViewLoader<>(this.viewLoader, AssistModesView.class));
      loader = new BdViewLoader<>(this.viewLoader, ServiceInspectionView.class);
      loaders.put(MenuItem.SERVICE_AND_REPORTS, loader);
      loaders.put(MenuItem.SERVICE_INSPECTION, loader);
      loaders.put(MenuItem.SERVICE_BOOK, new BdViewLoader<>(this.viewLoader, ServiceBookView.class));
      loaders.put(MenuItem.REPORT_CUSTOMER, new BdViewLoader<>(this.viewLoader, CustomerReportView.class));
      loaders.put(MenuItem.REPORT_DEALER, new BdViewLoader<>(this.viewLoader, DealerReportView.class));
      loaders.put(MenuItem.REPORT_MANUFACTURER, new BdViewLoader<>(this.viewLoader, ManufacturerReportView.class));
      loader = new BdViewLoader<>(this.viewLoader, BikeConfigurationView.class);
      loaders.put(MenuItem.CONFIGURATION, loader);
      loaders.put(MenuItem.CONFIGURATION_EBIKE, loader);
      loaders.put(MenuItem.CLOUD_SERVICES, new BdViewLoader<>(this.viewLoader, CloudServicesView.class));
      loader = new BdViewLoader<>(this.viewLoader, ProductionView.class);
      loaders.put(MenuItem.PRODUCTION, loader);
      loader = new BdViewLoader<>(this.viewLoader, ConfigurationBrowserView.class);
      loaders.put(MenuItem.OEM_CONFIGURATION, loader);
      loaders.put(MenuItem.OEM_CONFIGURATION_OVERVIEW, loader);
      loader = new BdViewLoader<>(this.viewLoader, BctOverviewView.class);
      loaders.put(MenuItem.BCT, loader);
      return loaders;
   }

   private Map<MenuItem, Provider<? extends BdViewPopup<?, ?, ?>>> assignMetaNavigationPopupProviders() {
      Map<MenuItem, Provider<? extends BdViewPopup<?, ?, ?>>> popups = new EnumMap<>(MenuItem.class);
      popups.put(MenuItem.TICKETING, this.ticketingViewPopupProvider);
      popups.put(MenuItem.HELP, this.helpViewPopupProvider);
      popups.put(MenuItem.SETTINGS, this.settingsIntegrationPopupProvider);
      popups.put(MenuItem.PROFILE, this.profileViewPopupProvider);
      return popups;
   }

   private void installStatusAreaNodeListener(BdViewLoader<BdModuleViewModel> moduleView, MenuItem clickedMenuItem) {
      BdModuleViewModel moduleViewModel = moduleView.getViewModel();
      Parent moduleViewNode = moduleView.getViewNode();
      BdViewLoader<?> statusAreaLoader = this.getStatusAreaBdViewLoader(moduleViewModel, clickedMenuItem);
      moduleViewModel.getBdModuleStatusArea().idOwnerName().set(moduleViewNode.getId());
      this.configureStatusArea(moduleViewModel.getBdModuleStatusArea(), clickedMenuItem);
      Consumer<Boolean> statusAreaHandler = moduleStatusAreaVisible -> this.uiExecutor.execute(() -> {
         boolean statusAreaNodeLoaded = statusAreaLoader.isLoaded();
         if (Boolean.TRUE.equals(moduleStatusAreaVisible)) {
            if (!statusAreaNodeLoaded) {
               this.loadAndInstallStatusArea((BdViewLoader<? extends BdViewModel>)statusAreaLoader);
               BooleanBinding visibility = moduleViewNode.visibleProperty().and(moduleViewModel.statusAreaVisibleProperty());
               Parent statusAreaViewNode = statusAreaLoader.getViewNode();
               statusAreaViewNode.getProperties().put(STATUS_AREA_VISIBILITY_KEY, visibility);
               statusAreaViewNode.visibleProperty().bind(visibility);
            }

            statusAreaLoader.getViewModel().load();
         } else if (statusAreaNodeLoaded) {
            statusAreaLoader.getViewModel().unload();
         }
      });
      ListenerHandle.createReadableFor(moduleViewModel.statusAreaVisibleProperty(), statusAreaHandler).readAndSubscribe();
      this.installCallConsumerWhenVisibilityChanges(moduleViewModel, moduleViewNode, statusAreaHandler);
   }

   private void configureStatusArea(BdModuleStatusArea bdModuleStatusArea, MenuItem clickedMenuItem) {
      this.setStatusAreaDeactived(bdModuleStatusArea, clickedMenuItem);
      this.setShowBackToOverviewButton(bdModuleStatusArea, clickedMenuItem);
      this.setShowComponentIssues(bdModuleStatusArea, clickedMenuItem);
      this.setComponentSubtextNotProductionMode(bdModuleStatusArea, clickedMenuItem);
      this.setShowComponentsHeader(bdModuleStatusArea, clickedMenuItem);
      this.setShowBoschSystemTile(bdModuleStatusArea, clickedMenuItem);
      this.setShowNoBikeConnectedTile(bdModuleStatusArea, clickedMenuItem);
      this.setShowNotConnectedIcon(bdModuleStatusArea, clickedMenuItem);
   }

   private void installCallConsumerWhenVisibilityChanges(BdModuleViewModel moduleViewModel, Parent moduleViewNode, Consumer<Boolean> statusAreaHandler) {
      ListenerHandle.<Boolean>createReadableFor(moduleViewNode.visibleProperty(), curr -> this.uiExecutor.execute(() -> {
         if (Boolean.TRUE.equals(curr)) {
            statusAreaHandler.accept(moduleViewModel.statusAreaVisibleProperty().get());
         } else {
            statusAreaHandler.accept(false);
         }
      })).readAndSubscribe();
   }

   private void loadAndInstallStatusArea(BdViewLoader<? extends BdViewModel> statusArea) {
      this.uiExecutor.execute(() -> {
         statusArea.load();
         Parent statusAreaNode = statusArea.getViewNode();
         BdApplicationFrame.Element.STATUS.addNode(this.applicationFrame, statusAreaNode);
         statusAreaNode.getStyleClass().add("status-area-node");
      });
   }

   private BdViewLoader<? extends BdViewModel> getStatusAreaBdViewLoader(BdModuleViewModel moduleViewModel, MenuItem clickedMenuItem) {
      return this.statusAreasPerMenuItem
         .computeIfAbsent(
            clickedMenuItem,
            item -> {
               if (clickedMenuItem == MenuItem.DIAGNOSTIC_PROBLEM) {
                  return new BdViewLoader<>(this.viewLoader, TestNavigationView.class);
               } else {
                  return clickedMenuItem == MenuItem.BCT
                     ? new BdViewLoader<>(this.viewLoader, BctStatusAreaView.class)
                     : new BdViewLoader<>(this.viewLoader, StatusAreaView.class, (StatusAreaViewModel)moduleViewModel.getBdModuleStatusArea());
               }
            }
         );
   }

   private void setStatusAreaDeactived(BdModuleStatusArea bdModuleStatusArea, MenuItem clickedMenuItem) {
      bdModuleStatusArea.deactivatedProperty().set(this.viewModel.isStatusAreaDeactivated(clickedMenuItem));
   }

   private void setShowComponentIssues(BdModuleStatusArea bdModuleStatusArea, MenuItem clickedMenuItem) {
      bdModuleStatusArea.componentIssuesVisibleProperty().set(clickedMenuItem != MenuItem.PRODUCTION);
   }

   private void setComponentSubtextNotProductionMode(BdModuleStatusArea bdModuleStatusArea, MenuItem clickedMenuItem) {
      bdModuleStatusArea.subTextProductionModeProperty().set(clickedMenuItem == MenuItem.PRODUCTION);
   }

   private void setShowComponentsHeader(BdModuleStatusArea bdModuleStatusArea, MenuItem clickedMenuItem) {
      bdModuleStatusArea.componentsHeaderVisibleProperty().set(clickedMenuItem != MenuItem.PRODUCTION);
   }

   private void setShowBoschSystemTile(BdModuleStatusArea bdModuleStatusArea, MenuItem clickedMenuItem) {
      bdModuleStatusArea.boschSystemTileVisibleProperty().set(clickedMenuItem != MenuItem.PRODUCTION);
   }

   private void setShowNoBikeConnectedTile(BdModuleStatusArea bdModuleStatusArea, MenuItem clickedMenuItem) {
      bdModuleStatusArea.bikeNotConnectedTileVisibleProperty().set(clickedMenuItem == MenuItem.PRODUCTION);
   }

   private void setShowNotConnectedIcon(BdModuleStatusArea bdModuleStatusArea, MenuItem clickedMenuItem) {
      bdModuleStatusArea.notConnectedIconVisibleProperty().set(clickedMenuItem == MenuItem.PRODUCTION);
   }

   private void setShowBackToOverviewButton(BdModuleStatusArea bdModuleStatusArea, MenuItem clickedMenuItem) {
      bdModuleStatusArea.backButtonVisibleProperty().set(this.hasBackToOverviewButton(clickedMenuItem));
   }

   private boolean hasBackToOverviewButton(MenuItem clickedMenuItem) {
      return !this.viewModel.isStatusAreaDeactivated(clickedMenuItem);
   }

   private void createAndIntegrateActionBar(BdViewLoader<BdModuleViewModel> moduleView) {
      Parent moduleViewNode = moduleView.getViewNode();
      BdModuleViewModel moduleViewModel = moduleView.getViewModel();
      ViewTuple<ActionBarView, ActionBarViewModel> actionBarTuple = this.viewLoader
         .load(ActionBarView.class, (ActionBarViewModel)moduleViewModel.getActionBarControl());
      Parent actionAreaNode = actionBarTuple.getView();
      if (null != actionAreaNode) {
         actionAreaNode.setVisible(false);
         actionAreaNode.getStyleClass().add("action-bar-area");
         this.applicationFrame.setActions(actionAreaNode);
         actionAreaNode.visibleProperty().bind(moduleViewNode.visibleProperty().and(actionBarTuple.getViewModel().visibleProperty()));
         actionAreaNode.managedProperty().bind(moduleViewNode.visibleProperty().and(actionBarTuple.getViewModel().managedProperty()));
      }
   }

   private void loadModuleView(@NotNull BdViewLoader<BdModuleViewModel> moduleViewLoader, MenuItem clickedMenuItem) {
      if (!moduleViewLoader.isLoaded()) {
         this.loadAndInstallStatusAreaNodeListener(clickedMenuItem, moduleViewLoader);
      }

      boolean modulAsFocusTraversable = MenuItem.PRODUCTION != clickedMenuItem;
      this.showModuleAndIntegrateActionBar(moduleViewLoader, modulAsFocusTraversable);
   }

   private void showModuleAndIntegrateActionBar(@NotNull BdViewLoader<BdModuleViewModel> moduleViewLoader, boolean modulAsFocusTraversable) {
      this.showModule(moduleViewLoader, moduleViewLoader.getViewNode(), modulAsFocusTraversable);
      this.createAndIntegrateActionBar(moduleViewLoader);
   }

   private void showModule(BdViewLoader<BdModuleViewModel> moduleView, Parent moduleNode, boolean modulAsFocusTraversable) {
      BdModuleViewModel moduleViewModel = moduleView.getViewModel();
      this.applicationFrame.setModule(moduleNode, moduleViewModel.getModuleId());
      if (!moduleNode.focusTraversableProperty().isBound()) {
         moduleNode.setFocusTraversable(modulAsFocusTraversable);
      }

      BooleanProperty statusAreaManagedProperty = moduleViewModel.statusAreaManagedProperty();
      BooleanProperty statusAreaVisibleProperty = moduleViewModel.statusAreaVisibleProperty();
      Runnable moduleManageAction = () -> {
         int colSpan = 1;
         int colIndex = BdApplicationFrame.ColArea.MAIN.getCol();
         if (!statusAreaManagedProperty.get() && !statusAreaVisibleProperty.get()) {
            colIndex = BdApplicationFrame.ColArea.STATUS.getCol();
            colSpan = 2;
         }

         this.applicationFrame.setMainConstraints(colIndex, colSpan);
      };
      moduleManageAction.run();
      statusAreaManagedProperty.addListener((obs, prev, curr) -> moduleManageAction.run());
      statusAreaVisibleProperty.addListener((obs, prev, curr) -> moduleManageAction.run());
   }

   private void interlinkHomeView() {
      OnViewLoadedAction<BdModuleViewModel> onViewLoadedAction = (startCenterViewNode, startCenterViewModel) -> ((StartCenterViewModel)startCenterViewModel)
         .addStartTileClickedListener(this::onHomePanelAction);
      BdViewLoader<BdModuleViewModel> homeViewLoader = this.mainPanelViewLoaders.get(MenuItem.HOME);
      homeViewLoader.addListener(onViewLoadedAction);
   }

   private void onHomePanelAction(String clickedTileId) {
      switch (clickedTileId) {
         case "DIAGNOSTIC":
            this.eventPublisher.publishEvent(MenuItem.DIAGNOSTIC);
            break;
         case "SERVICE_REPORTS":
            this.eventPublisher.publishEvent(MenuItem.SERVICE_AND_REPORTS);
            break;
         case "PRODUCTION":
            this.eventPublisher.publishEvent(MenuItem.PRODUCTION);
            break;
         case "CONFIG_MANAGEMENT":
            this.eventPublisher.publishEvent(MenuItem.OEM_CONFIGURATION);
            break;
         case "CLOUD_SERVICES":
            this.eventPublisher.publishEvent(MenuItem.CLOUD_SERVICES);
            break;
         case "BCT":
            this.eventPublisher.publishEvent(MenuItem.BCT);
            break;
         default:
            LOGGER.warn("Action for tile '{}' not defined!", clickedTileId);
      }
   }

   private Pane createDecorationPane() {
      Pane decorationAreaPane = new Pane();
      String url = this.images.decorationIcon();
      ImageView decorationImgView = new ImageView(url);
      decorationImgView.fitWidthProperty().bind(decorationAreaPane.widthProperty());
      decorationImgView.fitHeightProperty().bind(decorationAreaPane.heightProperty());
      decorationAreaPane.getChildren().add(decorationImgView);
      return decorationAreaPane;
   }

   @FXML
   protected void initialize() {
      this.images = this.propertiesFactory.createImageProperties(BdApplicationView.ImgProperties.class);
      BdApplicationFrame.RowArea.DECORATION.addNode(this.applicationFrame, this.createDecorationPane());
      CssParser.errorsProperty().addListener((ListChangeListener<CssParser.ParseError>) c -> {
         while (c.next()) {
            if (c.wasAdded()) {
               c.getAddedSubList().forEach(e -> LOGGER.error("CSS Error: {}", e));
            }
         }
      });
      URL stylesheetURL = this.getClass()
         .getResource("/" + this.getClass().getPackageName().replace('.', '/') + "/" + this.getClass().getSimpleName() + ".css");
      String stylesheet = stylesheetURL.toExternalForm();
      this.applicationFrame.getStylesheets().add(stylesheet);
      this.mainPanelViewLoaders = this.assignHomeViews();
      this.navigationMenuItemBdViewLoaderMap = this.assignNavigationViews();
      this.mainPanelViewLoaders.putAll(this.navigationMenuItemBdViewLoaderMap);
      this.metaNavigationPopupsProvider = this.assignMetaNavigationPopupProviders();
      this.registerOnEventPublisher();
      this.createMenuAndAddToFrame();
      this.interlinkHomeView();
      this.applicationFrame.sceneProperty().addListener((o, oc, nc) -> {
         if (nc != null) {
            nc.addEventFilter(KeyEvent.KEY_PRESSED, this.sceneEventFilter);
         }

         if (oc != null) {
            oc.removeEventFilter(KeyEvent.KEY_PRESSED, this.sceneEventFilter);
         }
      });
      this.bdApplicationViewPopups = this.bdApplicationViewPopupsProvider.provide(this.viewModel);
      this.bdApplicationViewPopups.setupPopups();
      this.eventPublisher.publishEvent(MenuItem.HOME);
      this.viewModel.init();
      if (this.settings.get(Setting.DebugFocusHandling)) {
         ListenerHandle.<Scene>createReadableFor(this.applicationFrame.sceneProperty(), scene -> {
            if (scene != null) {
               scene.focusOwnerProperty().addListener(new WeakChangeListener<>(this.focusChangeDebugListener));
            }
         }).readAndSubscribe();
      }
   }

   private void registerOnEventPublisher() {
      this.eventPublisher.registerUserActionEventValidator(this);
   }

   private void createMenuAndAddToFrame() {
      Parent menuPanel = this.viewLoader.<ApplicationMenuView, ApplicationMenuViewModel>load(ApplicationMenuView.class).getView();
      BdApplicationFrame.Element.MENU.addNode(this.applicationFrame, menuPanel);
      ((Region)menuPanel).prefWidthProperty().bind(this.applicationFrame.widthProperty());
      this.applicationFrame.bindMainRowMinHight(menuPanel);
   }

   private void onMetaNavigationMenuAction(MenuItem clickedMenuItem) {
      if (clickedMenuItem != MenuItem.TOOL_UPDATE) {
         if (clickedMenuItem != MenuItem.SETTINGS
            || !States.LOGGED_OUT_OEM.equals(this.viewModel.getCurrentState())
               && !States.LOGGED_IN_OEM.equals(this.viewModel.getCurrentState())
               && !States.OFFLINE_MODE_OEM.equals(this.viewModel.getCurrentState())) {
            if (clickedMenuItem == MenuItem.PROFILE) {
               this.profileViewPopup = (BdViewPopup<?, ?, ?>)this.metaNavigationPopupsProvider.get(clickedMenuItem).get();
            } else if (clickedMenuItem == MenuItem.SP_TICKETING) {
               this.editServiceCaseServicePartnerAction.action();
               return;
            }
         } else {
            this.logLocationValidator.ensureValidLogPathIsSet();
         }

         if (this.metaNavigationPopupsProvider.get(clickedMenuItem) != null) {
            BdViewPopup<?, ?, ?> popup = (BdViewPopup<?, ?, ?>)this.metaNavigationPopupsProvider.get(clickedMenuItem).get();
            popup.show();
         }
      }
   }

   private void switchDisplayedMainPanel(MenuItem clickedMenuItem) {
      BdViewLoader<BdModuleViewModel> newLoader = this.mainPanelViewLoaders.get(clickedMenuItem);
      if (this.currentDisplayedLoader == null || this.currentDisplayedLoader != newLoader) {
         this.uiExecutor.execute(() -> {
            this.loadModuleView(newLoader, clickedMenuItem);
            if (this.currentDisplayedLoader != null) {
               this.currentDisplayedLoader.getViewNode().setVisible(false);
               this.currentDisplayedLoader.getViewModel().unload();
            }

            newLoader.getViewModel().load();
            newLoader.getViewNode().setVisible(true);
            newLoader.getViewModel().afterShow();
            Parent viewNode = newLoader.getViewNode();
            this.controlGoogleAnalyticsEventDispatcher.sendGoogleAnalyticsEvent(viewNode);
            this.currentDisplayedLoader = newLoader;
         });
      }
   }

   @Override
   public void handleNavigationEvent(UserActionEvent event, Runnable handler) {
      LOGGER.trace("Validate '{}'", event);
      MenuItem item = event.getClickedMenuButton();
      if (!this.isNavigationOrSubOrHomeButton(item) || !this.isViewSwitchAllowed(handler)) {
         handler.run();
      }
   }

   private boolean isViewSwitchAllowed(Runnable handler) {
      return this.currentDisplayedLoader != null && !this.currentDisplayedLoader.getViewModel().isViewSwitchAllowed(handler);
   }

   @Override
   public void onUserAction(UserActionEvent event) {
      LOGGER.trace("Received '{}'", event);
      MenuItem item = event.getClickedMenuButton();
      if (this.isNavigationOrSubOrHomeButton(item)) {
         this.hideProfileViewPopup();
         this.switchDisplayedMainPanel(item);
      } else {
         this.onMetaNavigationMenuAction(item);
      }
   }

   private boolean isNavigationOrSubOrHomeButton(MenuItem item) {
      return item.isNavigationMenuButton() || item.isSubNavigationMenuButton() || item.isHomeMenuButton() || item.isBctMenuButton();
   }

   private void hideProfileViewPopup() {
      if (this.profileViewPopup != null) {
         this.profileViewPopup.close(null);
      }
   }

   @Bundle(tag = "image", prefix = "BdApplicationView")
   protected interface ImgProperties extends ImageProperties {
      String decorationIcon();
   }
}
