package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail;

import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease2;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict.DataPoints.IsIdConflictPresent;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.generalstatistics.GeneralStatisticsProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon.BdTilePolygonBase.SizeType;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ComponentUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2.ComponentTile2ViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics.RideStatisticsTableProperty;
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.StatisticsRenderer;
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.SupportModeTableTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.additionalinfotable.AdditionSupportModeInfoProperty;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.ComponentTileProperty;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsData;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.ObservableList;
import javafx.scene.image.Image;

public class BdSystemViewModel implements BdViewModel {
   @Inject
   private UiParticipantMixin uiParticipantMixin;
   @Inject
   private LanguageWrapper language;
   @Inject
   private BdSystemModel model;
   @Inject
   private StatisticsRenderer statisticsRenderer;
   @InjectTexts
   private SupportModeTableTexts supportModeTableTexts;
   @Inject
   private Settings settings;
   private final TxtProperties sharedTexts;
   private final BooleanProperty systemDetailsViewBoschSystemIdErroneous = new SimpleBooleanProperty();
   private final List<BdViewModel> subModels = new ArrayList<>();
   private final ComponentTile2ViewModel componentTileViewModel;
   private ReadableChangeListenerHandle<RideStatisticsData> updateRideStatistics;
   private ReadableChangeListenerHandle<List<AssistModeChartData>> updateRideStatisticsChart;
   private final Consumer<Object> reRenderTableAndChart = it -> {
      this.updateRideStatistics.read();
      this.updateRideStatisticsChart.read();
   };

   @Inject
   public BdSystemViewModel(
      ComponentTile2ViewModel.Provider componentTileViewModelProvider,
      ComponentTileProperty.Provider componentTilePropertyProvider,
      BdPropertiesFactory propertiesFactory
   ) {
      ComponentTileProperty compTileProperty = componentTilePropertyProvider.get(null, null);
      this.componentTileViewModel = componentTileViewModelProvider.get(compTileProperty);
      this.sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
   }

   @Override
   public void init() {
      this.model.init();
      this.addSubModel(this.componentTileViewModel);
      this.configureComponentTile();
      ListenerHandle.<GeneralStatisticsData>createReadableFor(this.model.getGeneralStatistics(), nv -> this.statisticsRenderer.setGeneralStatisticsData(nv))
         .readAndSubscribe();
      this.updateRideStatistics = ListenerHandle.createReadableFor(this.model.getRideStatistics(), nv -> this.statisticsRenderer.setRideStatistics(nv));
      this.updateRideStatistics.readAndSubscribe();
      this.updateRideStatisticsChart = ListenerHandle.createReadableFor(
         this.model.getRideStatisticsChart(), nv -> this.statisticsRenderer.setRideStatisticsChartData(nv)
      );
      this.updateRideStatisticsChart.readAndSubscribe();
      ListenerHandle.<AssistModeConfiguration>createReadableFor(
            this.model.getAssistModeConfiguration(), nv -> this.statisticsRenderer.setAssistModeConfiguration(nv)
         )
         .readAndSubscribe();
      ListenerHandle.<RemoteControlFeaturePropertiesRelease2>createReadableFor(this.model.getBrcFeaturePropertiesRelease2(), nv -> this.initSpecialStates())
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(this.model.getBrcSystemLocked(), nv -> this.initSpecialStates()).readAndSubscribe();
   }

   @Override
   public void load() {
      this.model.startSubscriptions();
      this.subscribeToUpdateAvailable();
      this.subModels.forEach(BdViewModel::load);
      this.configureSystemDetailsView();
      this.settings.subscribe(Setting.UnitSystem, this.reRenderTableAndChart);
      this.settings.subscribe(Setting.Language, this.reRenderTableAndChart);
   }

   @Override
   public void unload() {
      this.settings.unsubscribe(Setting.Language, this.reRenderTableAndChart);
      this.settings.unsubscribe(Setting.UnitSystem, this.reRenderTableAndChart);
      this.subModels.forEach(BdViewModel::unload);
      this.uiParticipantMixin.getAllOpenSubscriptions().forEach(this.uiParticipantMixin::unsubscribeAll);
      this.model.stopSubscriptions();
   }

   public ReadOnlyStringProperty systemHeadingProperty() {
      return this.model.getSystemHeadingProperty();
   }

   public ReadOnlyObjectProperty<Image> systemImageProperty() {
      return this.model.getSystemImageProperty();
   }

   private void configureComponentTile() {
      this.componentTileViewModel.getComponentTileIconsVisibility().setIconsInvisible();
      this.componentTileViewModel.polygonProperty().setSizeType(SizeType.SMALL);
   }

   private void initSpecialStates() {
      ObjectProperty<RemoteControlFeaturePropertiesRelease2> featureRelease = this.model.getBrcFeaturePropertiesRelease2();
      ComponentStateWrapper lockStateWrapper = new ComponentStateWrapper(ComponentRuntimeState.LOCKED);
      if (featureRelease.get() != null && featureRelease.get().getSystemLocking()) {
         if (Boolean.TRUE.equals(this.model.getBrcSystemLocked().get()) && !this.componentTileViewModel.tileProperty().tileStates().contains(lockStateWrapper)) {
            this.componentTileViewModel.tileProperty().tileStates().add(lockStateWrapper);
         } else if (Boolean.FALSE.equals(this.model.getBrcSystemLocked().get())) {
            this.componentTileViewModel.tileProperty().tileStates().removeAll(lockStateWrapper);
         }
      } else {
         this.componentTileViewModel.tileProperty().tileStates().removeAll(lockStateWrapper);
      }
   }

   private void configureSystemDetailsView() {
      this.systemDetailsViewBoschSystemIdErroneous.set(Boolean.TRUE.equals(this.uiParticipantMixin.getBus().read(IsIdConflictPresent.INSTANCE)));
   }

   private void subscribeToUpdateAvailable() {
      ComponentUtils.subscribeAndReadAnyUpdateAvailable(
         this.uiParticipantMixin,
         evaluated -> this.uiParticipantMixin.getUiExecutor().execute(() -> this.componentTileViewModel.setEvaluatedUpdateAvailable(evaluated))
      );
   }

   protected ComponentTile2ViewModel componentTileViewModel() {
      return this.componentTileViewModel;
   }

   protected BooleanProperty systemDetailsViewBoschSystemIdErroneousProperty() {
      return this.systemDetailsViewBoschSystemIdErroneous;
   }

   public ObservableList<IbdAssistMode> getAllAssistModes() {
      return this.model.getAssistModes();
   }

   public ReadOnlyObjectProperty<BikeGeneration> getBikeGeneration() {
      return this.model.getBikeGeneration();
   }

   protected GeneralStatisticsProperty generalStatisticsProperty() {
      return this.statisticsRenderer.getGeneralStatistics();
   }

   protected RideStatisticsTableProperty rideStatisticsTableProperty() {
      return this.statisticsRenderer.getRideStatisticsTable();
   }

   protected SupportModeChartProperty supportModeChartProperty() {
      return this.statisticsRenderer.getRideStatisticsChart();
   }

   protected StringBinding supportModeSwitchLabel() {
      return this.supportModeTableTexts.inactiveModes();
   }

   public LanguageWrapper getLanguage() {
      return this.language;
   }

   public TxtProperties getSharedTexts() {
      return this.sharedTexts;
   }

   public AdditionSupportModeInfoProperty getAdditionSupportModeInfoProperty() {
      return this.statisticsRenderer.getAdditionSupportModeInfo();
   }

   public void addSubModel(BdViewModel viewModel) {
      this.subModels.add(viewModel);
   }

   public UiParticipantMixin getUiParticipantMixin() {
      return this.uiParticipantMixin;
   }
}
