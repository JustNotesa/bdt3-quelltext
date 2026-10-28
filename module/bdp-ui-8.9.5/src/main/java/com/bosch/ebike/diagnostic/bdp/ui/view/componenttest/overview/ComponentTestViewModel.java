package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.overview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentTestState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestsServiceAddress.Methods.ResetTestsAndResults;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon.BdTilePolygonBase.SizeType;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile.ComponentTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.factory.TicketingFactory;
import com.bosch.ebike.diagnostic.bdp.ui.reports.componenttest.ComponentTestReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.reports.componenttest.ComponentTestReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ComponentTest;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ComponentTestsModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.pdfpreview.ComponentTestReportPrinter;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.ComponentTestJsonReportGenerator;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.stage.Window;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentTestViewModel extends BdModuleViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentTestViewModel.class);
   @Inject
   private BdPopupProvider bdPopupProvider;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private Settings settings;
   @Inject
   private ComponentTestReportPrinter reportPrinter;
   @Inject
   private ComponentTestReportCollector reportDataCollector;
   @Inject
   private ComponentTestJsonReportGenerator jsonReportGenerator;
   @Inject
   private ComponentTileViewModel.Provider componentTileViewModelProvider;
   @Inject
   private TestTileProperty.Provider testTilePropertyProvider;
   @Inject
   protected UserActionEventPublisher eventPublisher;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private ComponentTestsModel componentTestsModel;
   @Inject
   private UiParticipantMixin uiParticipantMixin;
   @Inject
   private TicketingFactory ticketingFactory;
   @Inject
   private ComponentTestPropertiesUpdater componentTestPropertiesUpdater;
   private BdButtonProperty saveComponentTestButtonProperty;
   private BdButtonProperty printComponentTestButtonProperty;
   private BdButtonProperty resetTestResultsButtonProperty;
   private final BdButtonProperty createNewServiceCase = new BdButtonProperty();
   private final BooleanProperty statusAreaVisibility = new SimpleBooleanProperty();
   private final BooleanProperty lstComponentTestVisibility = new SimpleBooleanProperty(true);
   private final ObservableList<ComponentTileViewModel> driveUnitTileProperties = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final ObservableList<ComponentTileViewModel> remoteTileProperties = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final ObservableList<ComponentTileViewModel> batteryPack1TileProperties = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final ObservableList<ComponentTileViewModel> batteryPack2TileProperties = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final ObservableList<ComponentTileViewModel> absTileProperties = new SimpleListProperty<>(FXCollections.observableArrayList());
   private ComponentTestTexts textProperties;
   private final BooleanProperty testMode = new SimpleBooleanProperty(false);
   private final BooleanProperty oneTestFinish = new SimpleBooleanProperty(false);
   private final BooleanProperty oneTestRunning = new SimpleBooleanProperty(false);
   private final BooleanProperty oneTestOfDisconnectedComponentShowing = new SimpleBooleanProperty(false);
   private boolean otherView = false;
   private final DoubleProperty verticalValueDetailsScrollPaneProperty = new SimpleDoubleProperty();
   private final DoubleProperty verticalValueOverviewScrollPaneProperty = new SimpleDoubleProperty();
   private volatile boolean shouldReloadComponentTests = true;
   private final ChangeListener<? super ObservableList<ComponentTest>> componentTestListPropertyChangeListener = (obs, oldVal, newVal) -> this.uiExecutor
      .execute(this::createTestComponentTileViewModels);
   private final List<ActuatorTestViewModel> actuatorTestViewModels = new ArrayList<>();

   @Inject
   public ComponentTestViewModel(Bus bus, UIExecutor uiExecutor) {
      super(bus, uiExecutor, ModuleId.COMPONENT_TEST);
      this.statusAreaVisibleProperty().bind(this.statusAreaVisibility);
   }

   @Override
   public void init() {
      super.init();
      this.ticketingFactory.init();
      this.textProperties = this.propertiesFactory.createTextProperties(ComponentTestTexts.class);
      this.saveComponentTestButtonProperty = new BdButtonProperty();
      this.saveComponentTestButtonProperty.labelTextProperty().bind(this.textProperties.btnSaveTest());
      this.saveComponentTestButtonProperty.iconProperty().setValue(BdIcon.SAVE);
      this.saveComponentTestButtonProperty.deactivationTextProperty().bind(this.textProperties.btnSaveTest());
      this.saveComponentTestButtonProperty.setOnAction(this::saveComponentTestAction);
      this.printComponentTestButtonProperty = new BdButtonProperty();
      this.printComponentTestButtonProperty.labelTextProperty().bind(this.textProperties.btnPrintTest());
      this.printComponentTestButtonProperty.iconProperty().setValue(BdIcon.PRINT);
      this.printComponentTestButtonProperty.deactivationTextProperty().bind(this.textProperties.btnPrintTest());
      this.resetTestResultsButtonProperty = new BdButtonProperty();
      this.resetTestResultsButtonProperty.labelTextProperty().bind(this.textProperties.btnResetTestResults());
      this.resetTestResultsButtonProperty.iconProperty().setValue(BdIcon.RESET);
      this.resetTestResultsButtonProperty.setOnAction(this::resetTestResultsAction);
      this.ticketingFactory.initNewServiceCaseButtonPropertyForActionBar(this.createNewServiceCase);
      this.eventPublisher
         .registerForUserActionEvents(
            event -> this.uiExecutor
               .execute(
                  () -> {
                     MenuItem menuItem = event.getClickedMenuButton();
                     this.otherView = (menuItem.isNavigationMenuButton() || menuItem.isSubNavigationMenuButton())
                        && !menuItem.isServiceAndReportsSubNavigationMenuButton()
                        && !menuItem.isDiagnosticSubNavigationMenuButton()
                        && !MenuItem.SERVICE_AND_REPORTS.equals(menuItem)
                        && !MenuItem.DIAGNOSTIC.equals(menuItem);
                  }
               )
         );
      this.initReloadComponentTestList();
      this.oneTestFinish.bindBidirectional(this.componentTestPropertiesUpdater.atLeastOneTestFinishedProperty());
      this.oneTestRunning.bindBidirectional(this.componentTestPropertiesUpdater.atLeastOneTestRunningProperty());
      this.oneTestOfDisconnectedComponentShowing.bind(this.componentTestPropertiesUpdater.atLeastOneOwnerComponentDisconnectedProperty());
   }

   public BooleanProperty getStatusAreaVisibility() {
      return this.statusAreaVisibility;
   }

   public BooleanProperty getLstComponentTestVisibility() {
      return this.lstComponentTestVisibility;
   }

   public void setSaveFileSupplier(Supplier<File> supplier) {
      this.reportPrinter.setSaveFileSupplier(supplier);
   }

   private void saveComponentTestAction(ActionEvent event) {
      this.saveTests();
   }

   public void resetTestResultsAction(ActionEvent event) {
      this.bdPopupProvider.getResetTestResultsPopup(isConfirmed -> {
         if (Boolean.TRUE.equals(isConfirmed)) {
            this.uiParticipantMixin.getBus().rpcSync(ResetTestsAndResults.INSTANCE);
            this.bdPopupProvider.getResetTestResultsSuccessPopup().show();
         }
      }).show();
   }

   private String getReportJson() {
      ComponentTestReportData reportData = this.reportDataCollector.getReportData();
      String reportJson = this.jsonReportGenerator.generateJson(reportData);
      this.saveToDiskIfDebugModeEnabled(reportJson);
      return reportJson;
   }

   private void saveToDiskIfDebugModeEnabled(String reportJson) {
      if (this.settings.get(Setting.DebugSaveJsonToDisk)) {
         try {
            Path file = Files.createTempFile("componentTest", ".json");
            Files.write(file, reportJson.getBytes());
            LOGGER.info("Wrote component test report json file: {}", file);
         } catch (Exception e) {
            LOGGER.warn("Error saving component test report json file", e);
         }
      }
   }

   public void printComponentTestReportAction(Window owner) {
      String json = this.getReportJson();
      if (this.settings.get(Setting.ShowComponentTestDebugPreview)) {
         this.reportPrinter.showPreview(json);
      }

      this.reportPrinter.printReport(owner, json);
   }

   private void initReloadComponentTestList() {
      this.uiParticipantMixin.subscribeToDataPoint(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), eConnectedState -> {
         if (Objects.nonNull(eConnectedState) && !eConnectedState.getConnected()) {
            synchronized (this) {
               this.shouldReloadComponentTests = true;
               this.stopAllRunningTests();
            }
         }
      });
   }

   private void stopAllRunningTests() {
      this.uiExecutor.execute(() -> this.actuatorTestViewModels.forEach(vm -> {
         if (vm.isTestActive().get()) {
            vm.onTest();
         }
      }));
   }

   @Override
   public void load() {
      super.load();
      this.statusAreaVisibility.set(false);
      this.lstComponentTestVisibility.set(true);
      this.subscribeToBikeConnectionAndShowPopup();
      this.taskFactory.create(() -> this.uiParticipantMixin.getBus().write(Bike.INSTANCE.getDataPoints().getMainUseCase(), MainUseCase.DIAGNOSIS)).execute();
      this.componentTestsModel.componentTestListProperty().addListener(this.componentTestListPropertyChangeListener);
      this.componentTestListPropertyChangeListener.changed(null, null, this.componentTestsModel.componentTestListProperty().get());
      this.recreateComponentTestList();
   }

   private synchronized void recreateComponentTestList() {
      if (this.shouldReloadComponentTests) {
         this.shouldReloadComponentTests = false;
         this.componentTestsModel.recreateComponentTestList();
      }
   }

   @Override
   public void unload() {
      this.stopAllRunningTests();
      super.unload();
      this.componentTestsModel.componentTestListProperty().removeListener(this.componentTestListPropertyChangeListener);
      this.callUnloadOnAllTilePropertyViewModels();
      this.oneTestFinish.set(false);
      this.oneTestRunning.set(false);
   }

   private void callUnloadOnAllTilePropertyViewModels() {
      this.remoteTileProperties.forEach(ComponentTileViewModel::unload);
      this.driveUnitTileProperties.forEach(ComponentTileViewModel::unload);
      this.batteryPack1TileProperties.forEach(ComponentTileViewModel::unload);
      this.batteryPack2TileProperties.forEach(ComponentTileViewModel::unload);
      this.absTileProperties.forEach(ComponentTileViewModel::unload);
   }

   public ComponentTestTexts textProperties() {
      return this.textProperties;
   }

   public void setTextProperties(ComponentTestTexts textProperties) {
      this.textProperties = textProperties;
   }

   public ComponentTestsModel getComponentTestsModel() {
      return this.componentTestsModel;
   }

   ObservableList<ComponentTileViewModel> getDriveUnitTileProperties() {
      return this.driveUnitTileProperties;
   }

   ObservableList<ComponentTileViewModel> getRemoteTileProperties() {
      return this.remoteTileProperties;
   }

   ObservableList<ComponentTileViewModel> getBatteryPack1TileProperties() {
      return this.batteryPack1TileProperties;
   }

   ObservableList<ComponentTileViewModel> getBatteryPack2TileProperties() {
      return this.batteryPack2TileProperties;
   }

   public BdButtonProperty getSaveComponentTestButtonProperty() {
      return this.saveComponentTestButtonProperty;
   }

   public void setTestMode(boolean testMode) {
      this.testMode.set(testMode);
   }

   private void createTestComponentTileViewModels() {
      ArrayList<ComponentTileViewModel> tempListRemote = new ArrayList<>();
      ArrayList<ComponentTileViewModel> tempListDriveUnit = new ArrayList<>();
      ArrayList<ComponentTileViewModel> tempListBatteryPack1 = new ArrayList<>();
      ArrayList<ComponentTileViewModel> tempListBatteryPack2 = new ArrayList<>();
      ArrayList<ComponentTileViewModel> tempListAbs = new ArrayList<>();
      this.componentTestsModel
         .componentTestListProperty()
         .get()
         .forEach(componentTest -> componentTest.getActuatorTestModelList().forEach(actuatorTestModel -> {
            Diagnosable diagnosableDevice = actuatorTestModel.getDiagnosableDevice();
            TestTileProperty testTileProperty = null;
            String id = diagnosableDevice == null ? null : diagnosableDevice.toString();
            if (diagnosableDevice != null && actuatorTestModel.isComponentConnected()) {
               testTileProperty = this.testTilePropertyProvider.get(diagnosableDevice, null, id);
            } else {
               testTileProperty = this.testTilePropertyProvider.get(diagnosableDevice, actuatorTestModel.getTypeVariant(), id);
            }

            testTileProperty.testTypeVariantProperty().setValue(actuatorTestModel.getTestTypeVariant());
            ComponentTileViewModel viewModel = this.componentTileViewModelProvider.get(testTileProperty);
            viewModel.load();
            this.configureComponent(viewModel, actuatorTestModel);
            switch (componentTest.getComponentType()) {
               case REMOTE_CONTROL:
                  tempListRemote.add(viewModel);
                  break;
               case DRIVE_UNIT:
                  tempListDriveUnit.add(viewModel);
                  break;
               case BATTERY:
                  tempListBatteryPack1.add(viewModel);
                  break;
               case ANTI_LOCK_BRAKE_SYSTEM:
                  tempListAbs.add(viewModel);
            }
         }));
      this.callUnloadOnAllTilePropertyViewModels();
      this.driveUnitTileProperties.setAll(tempListDriveUnit);
      this.remoteTileProperties.setAll(tempListRemote);
      this.batteryPack1TileProperties.setAll(tempListBatteryPack1);
      this.batteryPack2TileProperties.setAll(tempListBatteryPack2);
      this.absTileProperties.setAll(tempListAbs);
   }

   private void configureComponent(ComponentTileViewModel viewModel, ActuatorTestModel actuatorTestModel) {
      viewModel.statusIconAlignmentProperty().setValue(Pos.CENTER_LEFT);
      viewModel.polygonProperty().setSizeType(SizeType.BIG);
      viewModel.additionalDataProperty().set(actuatorTestModel);
      viewModel.componentStateTextProperty().setValue(actuatorTestModel.testStatusTextProperty().get());
      ComponentStateWrapper compState = this.readSpecialState(actuatorTestModel);
      if (compState != null) {
         viewModel.tileProperty().tileState().setValue(compState);
         viewModel.componentStateVisibility().setValue(true);
      } else {
         viewModel.componentStateVisibility().setValue(false);
      }

      viewModel.componentSubtitleVisibility().setValue(true);
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      this.componentTestPropertiesUpdater.updateTileStateAndIconVisibilityProperties(viewModel, actuatorTestModel);
      this.componentTestPropertiesUpdater.updateAtLeastOneTestFinishedAndRunningProperties(viewModel, actuatorTestModel.getTestTypeVariant(), deviceId);
   }

   private ComponentStateWrapper readSpecialState(ActuatorTestModel actuatorTestModel) {
      if (actuatorTestModel.isTestSuccessful() || actuatorTestModel.isTestFailed()) {
         return new ComponentStateWrapper(ComponentTestState.TESTS_COMPLETE);
      } else if (actuatorTestModel.isTestRunning()) {
         return new ComponentStateWrapper(ComponentTestState.TEST_RUNNING);
      } else {
         return actuatorTestModel.isNotYetTested() ? new ComponentStateWrapper(ComponentTestState.NOT_TESTED) : null;
      }
   }

   public void subscribeToBikeConnectionAndShowPopup() {
      this.uiParticipantMixin.subscribeToDataPointAndReadFromUi(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), this::saveTestsOnBikeDisconnect);
   }

   private void saveTestsOnBikeDisconnect(EConnectedState isConnected) {
      if (!EConnectedState.isConnected(isConnected)) {
         this.stopAllRunningTests();
         this.onBikeDisconnectActions();
         this.shouldReloadComponentTests = true;
      }
   }

   private void onBikeDisconnectActions() {
      this.resetScrollPanes();
      this.navigateHome();
   }

   private void navigateHome() {
      if (!this.otherView) {
         this.eventPublisher.publishEvent(MenuItem.HOME);
      }
   }

   private void resetScrollPanes() {
      this.verticalValueDetailsScrollPaneProperty.set(0.0);
      this.verticalValueOverviewScrollPaneProperty.set(0.0);
   }

   protected void saveTests() {
      String json = this.getReportJson();
      if (this.settings.get(Setting.ShowComponentTestDebugPreview)) {
         this.reportPrinter.showPreview(json);
      }

      this.reportPrinter.saveToPdf(json);
   }

   public double getVerticalValueDetailsScrollPaneProperty() {
      return this.verticalValueDetailsScrollPaneProperty.get();
   }

   public DoubleProperty verticalValueDetailsScrollPaneProperty() {
      return this.verticalValueDetailsScrollPaneProperty;
   }

   public double getVerticalValueOverviewScrollPaneProperty() {
      return this.verticalValueOverviewScrollPaneProperty.get();
   }

   public DoubleProperty verticalValueOverviewScrollPaneProperty() {
      return this.verticalValueOverviewScrollPaneProperty;
   }

   public boolean isOneTestFinish() {
      return this.oneTestFinish.get();
   }

   public ReadOnlyBooleanProperty oneTestFinishProperty() {
      return this.oneTestFinish;
   }

   protected void setOneTestFinish(boolean newValue) {
      this.oneTestFinish.set(newValue);
   }

   public ReadOnlyBooleanProperty oneTestRunningProperty() {
      return this.oneTestRunning;
   }

   protected ReadOnlyBooleanProperty oneTestOfDisconnectedComponentShowingProperty() {
      return this.oneTestOfDisconnectedComponentShowing;
   }

   public BdButtonProperty getPrintComponentTestButtonProperty() {
      return this.printComponentTestButtonProperty;
   }

   public BdButtonProperty getResetTestResultsButtonProperty() {
      return this.resetTestResultsButtonProperty;
   }

   public File getReportDirectory() {
      return this.reportPrinter.getReportDirectory();
   }

   public String getDefaultReportName() {
      return this.reportPrinter.getDefaultReportName();
   }

   public BdButtonProperty getCreateNewServicecaseButtonProperty() {
      return this.createNewServiceCase;
   }

   protected List<ActuatorTestViewModel> getActuatorTestViewModels() {
      return this.actuatorTestViewModels;
   }

   ObservableList<ComponentTileViewModel> getAbsTileProperties() {
      return this.absTileProperties;
   }
}
