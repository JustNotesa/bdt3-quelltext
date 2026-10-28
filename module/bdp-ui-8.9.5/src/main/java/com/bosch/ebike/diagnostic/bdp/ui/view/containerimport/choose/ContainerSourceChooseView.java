package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.BrandInfo;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.dragdrop.BdDragDrop;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.dragdrop.BdDragDrop.BdDragDropMode;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.ReleaseSetOemResponse;
import java.io.File;
import java.util.List;
import javafx.collections.ListChangeListener;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser.ExtensionFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ContainerSourceChooseView extends BdView<ContainerSourceChooseViewModel> {
   public static final String CONTAINER_SOURCE_CHOOSE_VIEW = "containerSourceChooseView";
   public static final String BTN_LOCAL = "btnLocal";
   public static final String BTN_REMOTE = "btnRemote";
   public static final String DRD_CONTAINER = "drdContainer";
   public static final String DOWNLOAD_PANEL = "downloadPanel";
   public static final String DRP_BRANDNAME = "drpBrandName";
   public static final String DRP_RELEASE_SET = "drpReleaseSet";
   public static final String BTN_DOWNLOAD = "btnDownload";
   public static final String TOOLTIP_AREA = "tooltipArea";
   public static final String REMOTE_BUTTON_TOOLTIP = "remoteButtonTooltip";
   private static final Logger LOGGER = LoggerFactory.getLogger(ContainerSourceChooseView.class);
   protected static final PseudoClass PSEUDO_CLASS_UNSELECTED = PseudoClass.getPseudoClass("unselected");
   @FXML
   private BdButton btnLocal;
   @FXML
   private BdButton btnRemote;
   @FXML
   private BdDragDrop drdContainer;
   @FXML
   private AnchorPane downloadPanel;
   @FXML
   private BdDropDown<BrandInfo> drpBrandName;
   @FXML
   private BdDropDown<ReleaseSetOemResponse> drpReleaseSet;
   @FXML
   private BdButton btnDownload;
   @FXML
   private BdStackPane tooltipArea;
   protected BdTooltip remoteButtonTooltip;

   @Override
   protected void doInitialize() {
      this.bindButtons();
      this.initTooltip();
      this.initDragDrop();
      this.bindSubPanelVisibilities();
      this.bindDropdowns();
   }

   private void bindButtons() {
      this.bindButtonProperties();
      this.bindButtonTexts();
      this.registerButtonActions();
   }

   private void bindButtonProperties() {
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.localButtonSelectedProperty(), selected -> this.btnLocal.pseudoClassStateChanged(PSEUDO_CLASS_UNSELECTED, !selected)
         )
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.remoteButtonSelectedProperty(), selected -> this.btnRemote.pseudoClassStateChanged(PSEUDO_CLASS_UNSELECTED, !selected)
         )
         .readAndSubscribe();
      this.btnRemote.disableProperty().bind(this.viewModel.remoteButtonEnabledProperty().not());
      this.btnDownload.disableProperty().bind(this.viewModel.downloadButtonEnabledProperty().not());
   }

   private void bindButtonTexts() {
      this.btnLocal.labelTextProperty().bind(this.viewModel.getTextProperties().containerSourceButtonGroupLocal());
      this.btnRemote.labelTextProperty().bind(this.viewModel.getTextProperties().containerSourceButtonGroupRemote());
      this.btnDownload.labelTextProperty().bind(this.viewModel.getTextProperties().downloadButton());
   }

   private void registerButtonActions() {
      this.btnLocal.setOnAction(e -> {
         LOGGER.info("Click on local button detected.");
         this.viewModel.localButtonSelectedProperty().set(true);
      });
      this.btnRemote.setOnAction(e -> {
         LOGGER.info("Click on remote button detected.");
         this.viewModel.remoteButtonSelectedProperty().set(true);
      });
      this.btnDownload.setOnAction(e -> {
         LOGGER.info("Click on download button detected.");
         this.viewModel.onDownloadButtonClicked();
      });
   }

   private void initTooltip() {
      this.remoteButtonTooltip = new BdTooltip();
      this.remoteButtonTooltip.textProperty().bind(this.viewModel.getTextProperties().containerSourceButtonGroupRemoteTooltip());
      ListenerHandle.<Boolean>createReadableFor(this.viewModel.remoteButtonEnabledProperty(), hidePopup -> {
         if (hidePopup) {
            this.remoteButtonTooltip.uninstall(this.tooltipArea);
         } else {
            this.remoteButtonTooltip.install(this.tooltipArea);
         }
      }).readAndSubscribe();
   }

   private void initDragDrop() {
      this.drdContainer.dragDropModeProperty().setValue(BdDragDropMode.IMPORT);
      this.drdContainer.addFilesFailedProperty().bind(this.viewModel.dragDropErrorStateProperty());
      // Bytecode: ObservableList.addListener(ListChangeListener)
      this.drdContainer.fileList().addListener((ListChangeListener<File>) c -> this.viewModel.onFilesAddedViaDragDrop(this.drdContainer.fileList()));
      this.drdContainer
         .fileChooserFactoryProperty()
         .get()
         .setExtensionFilters(List.of(new ExtensionFilter(this.getViewModel().getTextProperties().productionContainer().get(), "*.cff4", "*.bpc")));
      ListenerHandle.<Boolean>createReadableFor(this.viewModel.dragDropClearProperty(), clearDragDrop -> {
         if (clearDragDrop) {
            this.drdContainer.fileList().clear();
            this.viewModel.dragDropClearProperty().set(false);
         }
      }).readAndSubscribe();
   }

   private void bindSubPanelVisibilities() {
      this.downloadPanel.visibleProperty().bind(this.viewModel.remoteImportSubPanelVisibilityProperty());
      this.downloadPanel.managedProperty().bind(this.downloadPanel.visibleProperty());
      this.drdContainer.visibleProperty().bind(this.viewModel.localImportSubPanelVisibilityProperty());
      this.drdContainer.managedProperty().bind(this.drdContainer.visibleProperty());
   }

   private void bindDropdowns() {
      this.viewModel.brandsDropdownProperty().assign(this.drpBrandName);
      this.viewModel.releaseSetsDropdownProperty().assign(this.drpReleaseSet);
   }
}
