package com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.popups.biketransfer;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBar;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarBase.State;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import java.util.Objects;
import java.util.function.Supplier;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BikeConfigurationTransferView extends BdView<BikeConfigurationTransferViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeConfigurationTransferView.class);
   public static final String BIKE_CONFIGURATION_TRANSFER_VIEW = "bikeConfigurationTransferView";
   public static final String ICO_CLOSE = "icoClose";
   public static final String IMG_HEADING = "imgHeading";
   public static final String TXT_HEADING = "txtHeading";
   public static final String PROGRESS_BAR = "progressBar";
   public static final String ICO_PASSIVE_BICYCLE = "icoPassiveBicycle";
   public static final String ICO_STATUS = "icoStatus";
   public static final String TXT_STATUS = "txtStatus";
   public static final String BTN_CLOSE = "btnClose";
   public static final String BTN_START = "btnStart";
   public static final String TXT_CONFIG_CHANGES = "txtConfigChanges";
   public static final String VBOX_BIKE_CONFIGURATION = "vBoxBikeConfiguration";
   @FXML
   GridPane gridPane;
   @FXML
   private BdIconView icoClose;
   @FXML
   private BdIconView icoHeading;
   @FXML
   private BdText txtHeading;
   @FXML
   private BdProgressBar progressBar;
   @FXML
   private BdIconView icoPassiveBicycle;
   @FXML
   private BdIconView icoStatus;
   @FXML
   private BdText txtStatus;
   @FXML
   private BdButton btnClose;
   @FXML
   private BdButton btnStart;
   @FXML
   private BdText txtConfigChanges;
   @FXML
   private VBox vBoxBikeConfiguration;
   @FXML
   private BdLabel txtInternalReference;

   @Override
   protected void doInitialize() {
      this.initHeading();
      this.initStatus();
      this.initButtons();
      this.initConfigChanges();
      this.viewModel.internalReferenceLabelProperty().assign(this.txtInternalReference);
   }

   private void initHeading() {
      this.txtHeading.textProperty().bind(this.viewModel.getProperties().transferToBike());
   }

   private void initStatus() {
      this.viewModel.progressBarProperty().assign(this.progressBar);
      this.viewModel.statusIconProperty().addListener((obj, old, icon) -> this.updateStatusIcons());
      this.txtStatus.textProperty().bind(this.viewModel.statusTextProperty());
      this.icoStatus.visibleProperty().bind(this.viewModel.statusIconVisibleProperty());
      this.icoStatus.managedProperty().bind(this.viewModel.statusIconVisibleProperty());
      this.txtStatus.visibleProperty().bind(this.viewModel.statusTextVisibleProperty());
      this.txtStatus.managedProperty().bind(this.viewModel.statusTextVisibleProperty());
      this.txtStatus.textProperty().addListener((obj, old, text) -> this.updateStatusIcons());
      this.updateStatusIcons();
   }

   private void initButtons() {
      this.btnClose.focusTraversableProperty().setValue(false);
      this.btnStart.focusTraversableProperty().setValue(false);
      this.icoClose.focusTraversableProperty().setValue(false);
      this.btnStart.visibleProperty().bind(this.viewModel.startButtonVisibleProperty());
      this.btnStart.managedProperty().bind(this.viewModel.startButtonVisibleProperty());
      this.btnClose.visibleProperty().bind(this.viewModel.closeButtonVisibleProperty());
      this.btnClose.managedProperty().bind(this.viewModel.closeButtonVisibleProperty());
      this.btnClose.labelTextProperty().bind(this.viewModel.getProperties().closeWindow());
      this.btnStart.labelTextProperty().bind(this.viewModel.getProperties().startTransferToBike());
      this.icoPassiveBicycle.visibleProperty().bind(this.viewModel.bikeIconVisibleProperty());
      this.progressBar.visibleProperty().bind(this.viewModel.progressbarVisibleProperty());
      this.icoClose.visibleProperty().bind(this.viewModel.cancelButtonVisibleProperty());
      this.icoClose.setOnMouseClicked(event -> {
         if (Objects.nonNull(this.getViewModel().onCancelHandlerProperty().get())) {
            this.getViewModel().onCancelHandlerProperty().get().run();
         }
      });
      this.btnStart.setOnAction(event -> this.getViewModel().startTransfer());
      this.btnClose.setOnAction(event -> {
         if (Objects.nonNull(this.getViewModel().onCloseHandlerProperty().get())) {
            this.getViewModel().onCloseHandlerProperty().get().run();
         }
      });
   }

   private void initConfigChanges() {
      this.txtConfigChanges.textProperty().bind(this.viewModel.getProperties().configChanges());
      this.viewModel.getConfigurationDetailsDataListProperty().addListener((observable, oldValue, newValue) -> {
         if (newValue != null && !newValue.isEmpty()) {
            DataComparer.addChangeEntriesToParentBox((ObservableList<DataComparer.BdDetailChanged<?>>)newValue, this.vBoxBikeConfiguration, Pos.TOP_LEFT);
         }
      });
   }

   private void updateStatusIcons() {
      if (StringUtils.isNotBlank(this.txtStatus.getText())) {
         BdIcon icon = this.viewModel.statusIconProperty().get();
         switch ((State)this.viewModel.stateProperty().get()) {
            case PASSIVE:
            case ACTIVE:
               this.icoStatus.fillProperty().set(BdColor.WARNING.get());
               break;
            case SUCCESS:
               this.icoStatus.fillProperty().set(BdColor.OK.get());
               break;
            case ERROR:
               this.icoStatus.fillProperty().set(BdColor.ERROR.get());
               break;
            default:
               LOGGER.error("Unsupported state {} in BikeConfigurationTransferViewModel.handleStateChange!", this.viewModel.stateProperty().get());
         }

         this.icoStatus.setIcon(icon);
      }
   }

   public BdIconView getHeadingIcon() {
      return this.icoHeading;
   }

   public BdText getHeadingText() {
      return this.txtHeading;
   }

   public BdIconView getPassiveBicycleIcon() {
      return this.icoPassiveBicycle;
   }

   public void setStartCommand(Supplier<SubscribableProgress> uploadAction) {
      this.btnStart.setOnAction(it -> this.viewModel.acceptProgress(uploadAction.get()));
   }
}
