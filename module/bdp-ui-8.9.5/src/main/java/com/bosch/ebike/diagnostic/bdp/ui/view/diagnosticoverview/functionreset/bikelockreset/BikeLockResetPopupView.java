package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.bikelockreset;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.base.ui.system.FileChooserFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.base.FunctionResetViewBase;
import com.google.inject.Inject;
import java.io.File;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser.ExtensionFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BikeLockResetPopupView extends FunctionResetViewBase<BikeLockResetPopupViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeLockResetPopupView.class);
   public static final String BIKE_LOCK_RESET_POPUP_VIEW = "bikeLockResetPopupView";
   public static final String TXT_UNLOCK_CONTAINER_PATH = "txtUnlockContainerPath";
   public static final String TXT_DETAILS_HEADING = "txtDetailsHeading";
   public static final String TXT_DETAILS_TEXT_ONE = "txtDetailsTextOne";
   public static final String TXT_DETAILS_TEXT_TWO = "txtDetailsTextTwo";
   public static final String TXT_DETAILS_TEXT_THREE = "txtDetailsTextThree";
   public static final String DETAILS_VBOX = "detailsVBox";
   public static final String CONNECT_BIKE_HINT = "connectBikeHint";
   public static final String TXT_CONNECT_BIKE_HINT = "txtConnectBikeHint";
   public static final String TXT_RESTART_BIKE = "txtRestartBike";
   @FXML
   private BdLabelText txtUnlockContainerPath;
   @FXML
   private BdText txtDetailsHeading;
   @FXML
   private BdText txtDetailsTextOne;
   @FXML
   private BdText txtDetailsTextTwo;
   @FXML
   private BdText txtDetailsTextThree;
   @FXML
   private VBox detailsVBox;
   @FXML
   private VBox connectBikeHint;
   @FXML
   private BdLabel txtConnectBikeHint;
   @FXML
   private BdLabel txtRestartBike;
   @FXML
   private BdCallout coPkiWarning;
   @Inject
   private FileChooserFactory fileChooserFactory;

   @Override
   protected void doInitialize() {
      super.doInitialize();
      this.bindTitleScreenText();
      this.bindHeading();
      this.bindCallouts();
      this.initUnlockContainerPathLabel();
      this.initDetailsTexts();
      this.connectBikeHint.visibleProperty().bind(this.viewModel.bikeConnectedProperty().or(this.viewModel.flashInProgressProperty()).not());
      this.connectBikeHint.managedProperty().bind(this.connectBikeHint.visibleProperty());
      this.txtConnectBikeHint.textProperty().bind(this.viewModel.getFunctionResetTexts().txtConnectEbike());
      this.txtRestartBike.textProperty().bind(this.viewModel.getFunctionResetTexts().txtRestartEbike());
   }

   private void bindCallouts() {
      this.viewModel.pkiWarningCalloutProperty().assign(this.coPkiWarning);
   }

   private void initDetailsTexts() {
      this.txtDetailsTextOne.textProperty().bind(this.viewModel.getFunctionResetTexts().txtDetailsUserInstructionsOne());
      this.txtDetailsTextTwo.textProperty().bind(this.viewModel.getFunctionResetTexts().txtDetailsUserInstructionsTwo());
      this.txtDetailsTextThree.textProperty().bind(this.viewModel.getFunctionResetTexts().txtDetailsUserInstructionsThree());
      this.txtDetailsHeading.textProperty().bind(this.viewModel.getFunctionResetTexts().txtDetailsUserInstructionsHeading());
      this.detailsVBox.managedProperty().bind(this.connectBikeHint.visibleProperty().not());
      this.detailsVBox.visibleProperty().bind(this.connectBikeHint.visibleProperty().not());
   }

   private void initUnlockContainerPathLabel() {
      this.fileChooserFactory.setExtensionFilters(List.of(new ExtensionFilter("ZIP", "*.zip")));
      CustomFileChooser fileChooser = this.fileChooserFactory.getFileChooserInstance();
      this.viewModel.getUnlockContainerPathProperty().assign(this.txtUnlockContainerPath);
      this.txtUnlockContainerPath.addButton(BdIcon.FOLDER_OPEN, () -> {
         fileChooser.setInitialDirectory(this.viewModel.getInitialFileChooserDirectory());
         File containerPath = fileChooser.showOpenDialog(this.txtUnlockContainerPath.getScene().getWindow());
         if (containerPath != null) {
            this.viewModel.getUnlockContainerPathProperty().textProperty().set(containerPath.getAbsolutePath());
            this.viewModel.saveFileChooserDirectory(containerPath);
         } else {
            LOGGER.info("Path to unlock container is null.");
         }
      });
      this.txtUnlockContainerPath.getTextField().disableProperty().set(true);
   }

   private void bindTitleScreenText() {
      this.txtTitleSubScreenHeader.textProperty().bind(this.viewModel.getFunctionResetTexts().txtResetLockInfo());
   }

   private void bindHeading() {
      this.txtHeading.textProperty().bind(this.viewModel.getFunctionResetTexts().txtResetLockService());
   }
}
