package com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection;

import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.base.ui.system.FileChooserFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.bdp.ui.util.PdfPrinterErrorHandler;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionAction;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionCategoryModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionListView;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceAction;
import com.google.inject.Inject;
import java.io.File;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import javafx.beans.value.ChangeListener;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser.ExtensionFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServiceInspectionView extends BdModuleView<ServiceInspectionViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ServiceInspectionView.class);
   public static final String SERVICE_INSPECTION_VIEW = "panServiceInspection";
   public static final String TXT_TITLE = "txtTitle";
   public static final String BTN_EXPAND_ALL = "btnExpandAll";
   public static final String BTN_COLLAPSE_ALL = "btnCollapseAll";
   public static final String BTN_PRINT_INSPECTION = "btnPrintInspection";
   public static final String BTN_SAVE_INSPECTION = "btnSaveInspection";
   public static final String BTN_RESET_INSPECTION = "btnResetInspection";
   public static final String BTN_OK = "btnOk";
   private final BdButton btnPrintInspection = new BdButton();
   private final BdButton btnSaveInspection = new BdButton();
   private final BdButton btnResetInspection = new BdButton();
   @Inject
   private BdPropertiesFactory bdPropertiesFactory;
   @Inject
   private PdfPrinterErrorHandler pdfPrinterErrorHandler;
   @Inject
   private Bus bus;
   @FXML
   public VBox panServiceInspection;
   @FXML
   private InspectionListView inspectionListView;
   @FXML
   private BdButton btnCollapseAll;
   @FXML
   private BdButton btnExpandAll;
   @FXML
   private BdText txtTitle;
   @Inject
   private FileChooserFactory fileChooserFactory;
   @Inject
   private Settings settings;
   private InspectionListViewTexts inspectionListViewTexts;
   private TxtProperties sharedTextProperties;

   @Override
   protected void doInitialize() {
      this.getViewModel().enableModuleSwitchProperty().set(true);
      this.getViewModel().statusAreaManagedProperty().set(true);
      this.getViewModel().statusAreaVisibleProperty().set(true);
      this.initActionBarButtons();
      this.initActionBar();
      this.initInspectionList();
   }

   protected InspectionListViewTexts getInspectionListViewTexts() {
      if (this.inspectionListViewTexts == null) {
         this.inspectionListViewTexts = this.bdPropertiesFactory.createTextProperties(InspectionListViewTexts.class);
      }

      return this.inspectionListViewTexts;
   }

   protected TxtProperties getSharedTextProperties() {
      if (this.sharedTextProperties == null) {
         this.sharedTextProperties = this.bdPropertiesFactory.createTextProperties(TxtProperties.class);
      }

      return this.sharedTextProperties;
   }

   private void initInspectionList() {
      this.inspectionListView.init(this.bdPropertiesFactory);
      InspectionListViewTexts textProperties = this.getInspectionListViewTexts();
      this.txtTitle.textProperty().bind(textProperties.title());
      this.btnExpandAll.labelTextProperty().bind(textProperties.expandAll());
      this.btnExpandAll.setType(ButtonType.TERTIARY);
      this.btnExpandAll.setIcon(BdIcon.DOWN);
      this.btnExpandAll.setOnAction(event -> this.inspectionListView.setExpandAll(true));
      this.btnCollapseAll.labelTextProperty().bind(textProperties.collapseAll());
      this.btnCollapseAll.setType(ButtonType.TERTIARY);
      this.btnCollapseAll.setIcon(BdIcon.FORWARD_RIGHT);
      this.btnCollapseAll.setOnAction(event -> this.inspectionListView.setExpandAll(false));
      this.inspectionListView.readOnlyProperty().bind(this.viewModel.readOnlyModeProperty());
      ChangeListener<Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>>> changeListener = (observable, oldValue, newValue) -> this.inspectionListView
         .setList(newValue);
      this.viewModel.categoryActionsListProperty().addListener(changeListener);
      this.inspectionListView.setList(this.viewModel.categoryActionsListProperty().get());
      this.viewModel.noteProperty().bindBidirectional(this.inspectionListView.noteProperty());
   }

   private void initActionBarButtons() {
      this.btnPrintInspection.setId("btnPrintInspection");
      this.btnPrintInspection.typeProperty().set(ButtonType.TERTIARY);
      this.btnPrintInspection.setBackgroundType(BdBackgroundType.SECONDARY);
      this.btnPrintInspection.setIcon(BdIcon.PRINT);
      this.getViewModel().getPrintButtonProperty().assign(this.btnPrintInspection);
      this.btnPrintInspection.setOnAction(event -> this.printInspection());
      this.btnSaveInspection.setId("btnSaveInspection");
      this.btnSaveInspection.typeProperty().set(ButtonType.TERTIARY);
      this.btnSaveInspection.setBackgroundType(BdBackgroundType.SECONDARY);
      this.btnSaveInspection.setIcon(BdIcon.SAVE);
      this.getViewModel().getSaveButtonProperty().assign(this.btnSaveInspection);
      this.btnSaveInspection.setOnAction(event -> this.saveInspection());
      this.btnResetInspection.setId("btnResetInspection");
      this.btnResetInspection.typeProperty().set(ButtonType.TERTIARY);
      this.btnResetInspection.setBackgroundType(BdBackgroundType.SECONDARY);
      this.btnResetInspection.setIcon(BdIcon.RESET);
      this.getViewModel().getResetButtonProperty().assign(this.btnResetInspection);
   }

   private void initActionBar() {
      this.getViewModel().getActionBarControl().setManagedAndVisible(true);
      this.setActionBar();
   }

   private void setActionBar() {
      this.getViewModel().getActionBarControl().clearCollapsibleChildren();
      this.getViewModel().getActionBarControl().addAllCollapsibleChildren(this.btnSaveInspection, this.btnPrintInspection, this.btnResetInspection);
      this.getViewModel().getActionBarControl().setServiceIntervalManagedAndVisible(true);
   }

   protected void saveInspection() {
      this.fileChooserFactory.setExtensionFilters(List.of(new ExtensionFilter("PDF files (*.pdf)", "*.pdf")));
      CustomFileChooser fileChooser = this.fileChooserFactory.getFileChooserInstance();
      String lastPath = this.settings.get(Setting.LastPathReportDocument);
      File initialDirectory = FileTools.getLastPathOrElseDocuments(this.bus, lastPath);
      if (initialDirectory != null) {
         LOGGER.debug("Setting initial directory: {}", initialDirectory);
         fileChooser.setInitialDirectory(initialDirectory);
      }

      fileChooser.setInitialFileName(this.viewModel.getDefaultFileName());
      File saveFile = fileChooser.showSaveDialog(this.panServiceInspection.getScene().getWindow());
      if (saveFile != null) {
         Path savePath = saveFile.toPath();
         Path directory = savePath.getParent();
         this.settings.put(Setting.LastPathReportDocument, directory.toString());
         this.pdfPrinterErrorHandler.showSpinnerAndHandleError(this.viewModel.saveInspection(savePath, this.inspectionListView.getNoteText()));
      } else {
         LOGGER.info("saving canceled");
      }
   }

   protected void printInspection() {
      this.pdfPrinterErrorHandler
         .showSpinnerAndHandleError(this.viewModel.printInspection(this.panServiceInspection.getScene().getWindow(), this.inspectionListView.getNoteText()));
   }
}
