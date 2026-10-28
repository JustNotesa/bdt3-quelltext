package com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes2;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import javafx.fxml.FXML;

public class Bes2ApplicationsView extends BdView<Bes2ApplicationsViewModel> {
   public static final String BES2_APPLICATIONS_VIEW = "bes2ApplicationsView";
   @FXML
   private BdText txtApplicationsHeading;
   @FXML
   private BdText txtApplicationsInfo;
   @FXML
   private BdText txtInstalledApplicationHeading;
   @FXML
   private BdText txtAvailableApplicationsHeading;
   @FXML
   private Bes2ApplicationsTable tblInstalledApplication;
   @FXML
   private Bes2ApplicationsTable tblAvailableApplications;
   @FXML
   private BdButton btnTransfer;

   @Override
   protected void doInitialize() {
      this.initBindings();
   }

   private void initBindings() {
      this.txtApplicationsHeading.textProperty().bind(this.viewModel.headingTextProperty());
      this.txtApplicationsInfo.textProperty().bind(this.viewModel.infoTextProperty());
      this.txtInstalledApplicationHeading.textProperty().bind(this.viewModel.installedApplicationHeadingTextProperty());
      this.tblInstalledApplication.configure(Bes2ApplicationsTable.Type.INSTALLED, this.viewModel.installedApplications(), this.viewModel.getTableTexts());
      this.txtAvailableApplicationsHeading.textProperty().bind(this.viewModel.availableApplicationsHeadingTextProperty());
      this.tblAvailableApplications.configure(Bes2ApplicationsTable.Type.AVAILABLE, this.viewModel.availableApplications(), this.viewModel.getTableTexts());
      this.viewModel.applicationToInstallProperty().bind(this.tblAvailableApplications.selectedApplicationProperty());
      this.viewModel.btnTransferProperty().assign(this.btnTransfer);
      this.viewModel.btnTransferProperty().disableProperty().bind(this.tblAvailableApplications.selectedApplicationProperty().isNull());
   }
}
