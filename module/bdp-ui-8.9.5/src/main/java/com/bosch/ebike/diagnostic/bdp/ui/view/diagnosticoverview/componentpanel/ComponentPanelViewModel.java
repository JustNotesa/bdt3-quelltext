package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.componentpanel;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict.DataPoints.IsIdConflictPresent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon.BdTilePolygonBase.SizeType;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.ProblemDiagnosticViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ComponentUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.diagnosticoverview.componentpanel.ComponentPanelViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2.ComponentTile2ViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.ComponentTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.ComponentDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.conflict.ConflictViewModel;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.component.DiagnosticDetailsService;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.Bes3DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentPanelViewModel implements BdViewModel {
   protected static final Logger LOGGER = LoggerFactory.getLogger(ComponentPanelViewModel.class);
   @Inject
   protected UiParticipantMixin participantMixin;
   @Inject
   protected ProblemDiagnosticViewModel problemDiagnosticViewModel;
   @Inject
   protected UIExecutor uiExecutor;
   @Inject
   private ConflictViewModel conflictViewModel;
   @Inject
   private ComponentDetailsViewModel.Provider componentDetailsViewModelFactory;
   @Inject
   private DiagnosticDetailsService detailsService;
   protected ObservableList<StringBinding> stateInfos = FXCollections.observableArrayList();
   protected IntegerProperty selectedBatteryProperty = new SimpleIntegerProperty();
   protected BooleanProperty panIdConflictVisibility = new SimpleBooleanProperty(false);
   protected BooleanProperty panDetailsBoschSystemIdErroneous = new SimpleBooleanProperty(false);
   protected BooleanProperty problemDiagnosticViewVisibility = new SimpleBooleanProperty(false);
   protected final ComponentTile2ViewModel componentTileViewModel;
   private final TxtProperties sharedTexts;
   private final ComponentPanelViewTexts properties;
   private final List<BdViewModel> subModels = new ArrayList<>();
   private final ComponentPanelModel model;

   @Inject
   public ComponentPanelViewModel(
      @Assisted DiagnosticOverviewComponent diagnosable,
      ComponentTile2ViewModel.Provider componentTileViewModelProvider,
      BdPropertiesFactory factory,
      ComponentTileProperty.Provider componentTilePropertyProvider,
      ComponentPanelModel.Provider modelProvider
   ) {
      this.sharedTexts = factory.createTextProperties(TxtProperties.class);
      this.properties = factory.createTextProperties(ComponentPanelViewTexts.class);
      this.model = modelProvider.get(diagnosable);
      ComponentTileProperty compTileProperty = componentTilePropertyProvider.get(diagnosable, this.model.getDiagnosableFlow());
      this.componentTileViewModel = componentTileViewModelProvider.get(compTileProperty);
   }

   @Override
   public void init() {
      this.componentTileViewModel.polygonProperty().setSizeType(SizeType.SMALL);
      this.componentTileViewModel.componentStateVisibility().setValue(true);
      DiagnosticOverviewComponent overviewComponent = this.componentTileViewModel.getDiagnosable();
      if (overviewComponent.getType().getType() == TYPE.DRIVE_UNIT) {
         this.panIdConflictVisibility
            .bind(
               this.conflictViewModel
                  .conflictPresentProperty()
                  .or(this.conflictViewModel.bduUnconfiguredProperty().and(this.conflictViewModel.isIbdProperty()))
            );
      } else {
         this.panIdConflictVisibility.bind(this.conflictViewModel.conflictPresentProperty());
      }

      this.participantMixin.subscribeToDataPointAndRead(CurrentRole.INSTANCE, (Consumer<RoleType>) role -> this.conflictViewModel.isIbdProperty().set(RoleType.IBD.equals(role)));
      ListenerHandle.createReadableFor(this.model.getDiagnosticOverviewComponent(), this::updateTileProperty).readAndSubscribe();
      ListenerHandle.<ComponentStateWrapper>createReadableFor(this.componentTileViewModel.tileProperty().tileStates(), () -> {
         this.stateInfos().clear();

         for (ComponentStateWrapper stateWrapper : this.componentTileViewModel.tileProperty().tileStates()) {
            if (stateWrapper.getComponentRuntimeState().equals(ComponentRuntimeState.NOT_ACTIVATED)) {
               this.stateInfos().add(this.properties.activateBcmViaApp());
            }
         }
      }).readAndSubscribe();
      this.problemDiagnosticViewModel.setDiagnosticOverviewComponent(overviewComponent);
      this.addSubModel(this.componentTileViewModel);
      this.configureProblemDiagnosticVisibility();
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.problemDiagnosticViewModel.load();
      this.model.startSubscriptions();
      this.subModels.forEach(BdViewModel::load);
      this.loadIssues();
      this.subscribeToUpdateAvailable();
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.subModels.forEach(BdViewModel::unload);
      this.model.stopSubscriptions();
      this.problemDiagnosticViewModel.unload();
   }

   private void subscribeToUpdateAvailable() {
      if (this.componentTileViewModel.getDiagnosable() instanceof Bes3DiagnosticOverviewComponent
         && ((Bes3DiagnosticOverviewComponent)this.componentTileViewModel.getDiagnosable()).getBase() instanceof Component component) {
         ComponentUtils.subscribeAndReadAnyUpdateAvailable(
            this.participantMixin, component, evaluated -> this.uiExecutor.execute(() -> this.componentTileViewModel.setEvaluatedUpdateAvailable(evaluated))
         );
      }
   }

   public ComponentDetailsViewModel createComponentDetailsViewModel() {
      ComponentDetailsViewModel componentDetailsViewModel = this.componentDetailsViewModelFactory
         .get(this.detailsService.getDetailsFlow(this.componentTileViewModel.getDiagnosable()));
      componentDetailsViewModel.isBoschSystemIdErroneousProperty().bind(this.panDetailsBoschSystemIdErroneous);
      this.addSubModel(componentDetailsViewModel);
      return componentDetailsViewModel;
   }

   protected void handleIdConflictStateIfPresent(Boolean conflictPresent) {
      if (Boolean.TRUE.equals(conflictPresent)) {
         this.handleIdConflictState();
      } else {
         this.conflictViewModel.setConflictPresent(false);
         this.panDetailsBoschSystemIdErroneous.set(false);
      }
   }

   private void updateTileProperty(DiagnosticOverviewComponent diagnosable) {
      this.componentTileViewModel.tileProperty().updateContent(diagnosable);
      List<ComponentRuntimeState> states = diagnosable.getRuntimeStates();
      if (diagnosable.getType().getType() == TYPE.DRIVE_UNIT) {
         this.conflictViewModel.setBduUnconfigured(states.contains(ComponentRuntimeState.NOT_CONFIGURED));
      }

      this.participantMixin.subscribeToDataPointAndReadFromUi(IsIdConflictPresent.INSTANCE, this::handleIdConflictStateIfPresent);
   }

   private void handleIdConflictState() {
      if (this.componentTileViewModel.getDiagnosable().getType().getType() == TYPE.REMOTE_CONTROL
         || this.componentTileViewModel.getDiagnosable().getType().getType() == TYPE.DRIVE_UNIT) {
         this.uiExecutor.execute(() -> {
            this.componentTileViewModel.tileProperty().tileState().setValue(new ComponentStateWrapper(ComponentRuntimeState.ID_CONFLICT));
            this.panDetailsBoschSystemIdErroneous.set(true);
            this.conflictViewModel.setConflictPresent(true);
         });
      }
   }

   private void configureProblemDiagnosticVisibility() {
      this.problemDiagnosticViewVisibility.set(this.componentTileViewModel.getDiagnosable().getType().getType() != TYPE.BOSCH_BLE_DEVICE);
   }

   public ObservableList<StringBinding> stateInfos() {
      return this.stateInfos;
   }

   public StringBinding detailsTextProperty() {
      return this.sharedTexts.details();
   }

   public StringBinding bleDetailsTextProperty() {
      return this.properties.bleDetails();
   }

   public void loadIssues() {
      TYPE_VARIANT typeVariant = this.componentTileViewModel.tileProperty().componentTypeVariantProperty().get();
      if (typeVariant == null) {
         LOGGER.debug("nothing to redraw as no component has been selected");
      } else {
         LOGGER.debug("update the ConfigurationView for the selected component: {}", typeVariant);
         this.getProblemDiagnosticViewModel().problemDetailsProperty().unitNameProperty().set(typeVariant.toString());
      }
   }

   public IntegerProperty selectedBatteryProperty() {
      return this.selectedBatteryProperty;
   }

   public BooleanProperty panIdConflictVisibilityProperty() {
      return this.panIdConflictVisibility;
   }

   public ProblemDiagnosticViewModel getProblemDiagnosticViewModel() {
      return this.problemDiagnosticViewModel;
   }

   public ComponentTile2ViewModel getComponentTileViewModel() {
      return this.componentTileViewModel;
   }

   public ConflictViewModel conflictViewModel() {
      return this.conflictViewModel;
   }

   public BooleanProperty panDetailsBoschSystemIdErroneousProperty() {
      return this.panDetailsBoschSystemIdErroneous;
   }

   public BooleanProperty problemDiagnosticViewVisibilityProperty() {
      return this.problemDiagnosticViewVisibility;
   }

   public BooleanProperty getMayViewIssuesProperty() {
      return this.model.getMayViewIssuesProperty();
   }

   public void addSubModel(BdViewModel viewModel) {
      this.subModels.add(viewModel);
   }

   public List<BdViewModel> getSubModels() {
      return Collections.unmodifiableList(this.subModels);
   }

   public interface Provider {
      ComponentPanelViewModel get(DiagnosticOverviewComponent diagnosable);
   }
}
