package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updatecheckview;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner.ProgressSpinnerSingleIcon;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails.ComponentUpdateDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails.ComponentUpdateDetailsViewModel;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import de.saxsys.mvvmfx.utils.viewlist.CachedViewModelCellFactory;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.beans.value.WritableBooleanValue;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.util.Callback;
import org.jetbrains.annotations.NotNull;

public class ComponentUpdateCheckView extends BdView<ComponentUpdateCheckViewModel> {
   public static final String COMPONENT_UPDATE_CHECK_VIEW = "componentUpdateCheckView";
   public static final String CO_BDP_UPDATE_AVAILABLE = "coBdpUpdateAvailable";
   public static final String CO_PKI_WARNING = "coPkiWarning";
   public static final String CO_BDP_UPDATE_REQUIRED = "coBdpUpdateRequired";
   public static final String DRP_UPDATE_SETS = "drpUpdateSets";
   public static final String CHB_FORCE_UPDATE = "chbForceUpdate";
   public static final String ICO_STATUS = "icoStatus";
   public static final String TXT_STATUS = "txtStatus";
   public static final String COMPONENT_LIST = "componentList";
   public static final String BTN_CONTINUE = "btnContinue";
   @FXML
   private BdLabel txtBoschComponents;
   @FXML
   private BdLabel txtUpdateAvailable;
   @FXML
   private ListView<ComponentUpdateDetailsViewModel> componentUpdateDetailsList;
   @FXML
   private BdButton btnContinue;
   @FXML
   private BdDropDown<IbdUpdateReleaseSetInfo> drpUpdateSets;
   @FXML
   private HBox forceUpdatePane;
   @FXML
   private BdCheckbox chbForceUpdate;
   @FXML
   private BdIconView icoForceUpdateTooltip;
   @FXML
   private HBox hboxStatus;
   @FXML
   private BdIconView icoStatus;
   @FXML
   private ProgressSpinnerSingleIcon progressSpinner;
   @FXML
   private BdLabel txtStatus;
   @FXML
   private StackPane calloutPane;
   @FXML
   private BdCallout coPkiWarning;
   @FXML
   private BdCallout coBdpUpdateAvailable;
   @FXML
   private BdCallout coBdpUpdateRequired;
   @FXML
   private BdCallout coNoReleaseSets;
   @FXML
   private BdCallout coUpdateCheckFailed;
   @Inject
   private TaskFactory taskFactory;
   @Inject
   private UIExecutor uiExecutor;
   private final BdTooltip forceUpdateTooltip = new BdTooltip();

   @Override
   protected void doInitialize() {
      this.initSelectionArea();
      this.bindControlProperties();
      this.bindOverviewStatus();
      this.bindCallout();
   }

   void initSelectionArea() {
      this.viewModel.updateSetsDropDownProperty().assign(this.drpUpdateSets);
      this.viewModel.allowSamegradeCheckboxProperty().assign(this.chbForceUpdate);
      this.forceUpdateTooltip.textProperty().bind(this.viewModel.textProperties().forceUpdateTooltip());
      this.forceUpdateTooltip.install(this.icoForceUpdateTooltip);
      this.forceUpdatePane.visibleProperty().bind(this.chbForceUpdate.visibleProperty());
      this.forceUpdatePane.managedProperty().bind(this.chbForceUpdate.managedProperty());
      this.txtBoschComponents.textProperty().bind(this.viewModel.textProperties().infoTextTitle());
      this.txtUpdateAvailable.textProperty().bind(this.viewModel.textProperties().singleComponent());
      this.txtUpdateAvailable.visibleProperty().bind(this.viewModel.bikeIsOutdated());
      this.txtUpdateAvailable.managedProperty().bind(this.txtUpdateAvailable.visibleProperty());
   }

   private void bindCallout() {
      List<BooleanProperty> calloutVisibilities = this.calloutPane.getChildren().stream().map(Node::visibleProperty).toList();
      this.calloutPane
         .visibleProperty()
         .bind(
            Bindings.createBooleanBinding(
               () -> calloutVisibilities.stream().anyMatch(WritableBooleanValue::get), calloutVisibilities.toArray(new BooleanProperty[0])
            )
         );
      this.calloutPane.managedProperty().bind(this.calloutPane.visibleProperty());
      this.viewModel.bdpUpdateAvailableCalloutProperty().assign(this.coBdpUpdateAvailable);
      this.viewModel.bdpUpdateRequiredCalloutProperty().assign(this.coBdpUpdateRequired);
      this.viewModel.pkiWarningCalloutProperty().assign(this.coPkiWarning);
      this.viewModel.getNoReleaseSetsCalloutProperty().assign(this.coNoReleaseSets);
      this.viewModel.getUpdateCheckFailedCalloutProperty().assign(this.coUpdateCheckFailed);
   }

   private void bindOverviewStatus() {
      this.hboxStatus.visibleProperty().bind(this.componentUpdateDetailsList.visibleProperty().not());
      this.viewModel.addOnUnloadAction(() -> this.progressSpinner.setSpinning(false));
      this.componentUpdateDetailsList
         .visibleProperty()
         .bind(
            Bindings.createBooleanBinding(() -> !this.viewModel.componentUpdateDetailsViewModels().isEmpty(), this.viewModel.componentUpdateDetailsViewModels())
         );
      this.componentUpdateDetailsList.setItems(this.viewModel.componentUpdateDetailsViewModels());
      this.componentUpdateDetailsList.setCellFactory(this.getCellFactory());
   }

   @NotNull
   private CachedViewModelCellFactory<ComponentUpdateDetailsView, ComponentUpdateDetailsViewModel> getCellFactory() {
      Callback<ComponentUpdateDetailsViewModel, ViewTuple<ComponentUpdateDetailsView, ComponentUpdateDetailsViewModel>> callback = vm -> {
         ViewTuple<ComponentUpdateDetailsView, ComponentUpdateDetailsViewModel> viewTuple = FluentViewLoader.<ComponentUpdateDetailsView, ComponentUpdateDetailsViewModel>fxmlView(
               ComponentUpdateDetailsView.class
            )
            .viewModel(vm)
            .load();
         ListenerHandle.<Boolean>createReadableFor(
               viewTuple.getCodeBehind().isDetailExpandedProperty(),
               newValue -> this.taskFactory
                  .create(() -> this.uiExecutor.execute(() -> this.componentUpdateDetailsList.scrollTo(viewTuple.getViewModel())))
                  .executeWithDelay(15L)
            )
            .readAndSubscribe();
         return viewTuple;
      };
      return CachedViewModelCellFactory.create(callback);
   }

   private void bindControlProperties() {
      this.viewModel.continueButtonProperty().assign(this.btnContinue);
      this.viewModel.getProgressSpinnerSingleIconProperty().assign(this.progressSpinner);
      this.progressSpinner.visibleProperty().bind(this.progressSpinner.isSpinningProperty());
      this.viewModel.getIcoStatusProperty().assign(this.icoStatus);
      this.txtStatus.textProperty().bind(this.viewModel.getTxtStatusProperty());
   }
}
