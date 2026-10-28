package com.bosch.ebike.diagnostic.bdp.ui.view.help;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.version.DtcOverviewFileLanguage;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import de.saxsys.mvvmfx.utils.commands.Command;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class HelpView extends BdView<HelpViewModel> {
   public static final String HELP_VIEW = "helpView";
   public static final String TXT_HELP_VIEW_HEADING = "txtHelpViewHeading";
   public static final String SEARCHBOX = "lstSearchBox";
   public static final String TXT_SEARCH_SECTION_HEADING = "txtSearchSectionHeading";
   public static final String TXT_SEARCH_LABEL = "txtSearchLabel";
   public static final String BTN_SEARCH = "btnSearch";
   public static final String TXT_SEARCH_INFORMATION = "txtSearchInformation";
   public static final String TXT_MANUAL_SECTION_HEADING = "txtManualSectionHeading";
   public static final String ICO_MANUAL = "icoManual";
   public static final String LNK_MANUAL = "lnkManual";
   public static final String TXT_DTC_OVERVIEW_SECTION_HEADING = "txtDtcOverviewSectionHeading";
   public static final String DRP_DTC_OVERVIEW_FILE_LANGUAGE = "drpDtcOverviewFileLanguage";
   public static final String ICO_DTC_OVERVIEW = "icoDtcOverview";
   public static final String LNK_DTC_OVERVIEW = "lnkDtcOverview";
   public static final String LST_DTC_OVERVIEW = "lstDtcOverview";
   public static final String TXT_LOG_FILE_SECTION_HEADING = "txtLogFileSectionHeading";
   public static final String ICO_LOG_FILE = "icoLogFile";
   public static final String LNK_LOG_FILE = "lnkLogFile";
   public static final String TEAMVIEWER_LINK_DIVIDER = "teamViewerLinkDivider";
   public static final String TEAMVIEWER_LINK_CONTAINER = "panTeamViewerLinkContainer";
   public static final String TXT_TEAMVIEWER_SECTION_HEADING = "txtTeamViewerSectionHeading";
   public static final String ICO_TEAMVIEWER = "icoTeamViewer";
   public static final String LNK_TEAMVIEWER = "lnkTeamViewer";
   public static final String TXT_LEGAL_NOTES_SECTION_HEADING = "txtLegalNotesSectionHeading";
   public static final String LNK_LEGAL_NOTES = "lnkLegalNotes";
   public static final String TXT_PRIVACY_NOTES_SECTION_HEADING = "txtPrivacyNotesSectionHeading";
   public static final String LNK_PRIVACY_NOTES = "lnkPrivacyNotes";
   public static final String BTN_CLOSE = "btnClose";
   public static final String BTN_OK = "btnOk";
   @FXML
   private BdLabel txtHelpViewHeading;
   @FXML
   private BdLabel txtSearchSectionHeading;
   @FXML
   private BdButton btnClose;
   @FXML
   protected VBox lstSearchBox;
   @FXML
   private BdLabelText txtSearchLabel;
   @FXML
   private BdButton btnSearch;
   @FXML
   protected VBox lstManual;
   @FXML
   private BdLabel txtSearchInformation;
   @FXML
   private BdLabel txtManualSectionHeading;
   @FXML
   private BdIconView icoManual;
   @FXML
   private BdLink lnkManual;
   @FXML
   protected VBox lstDtcOverview;
   @FXML
   private BdLabel txtDtcOverviewSectionHeading;
   @FXML
   private BdDropDown<DtcOverviewFileLanguage> drpDtcOverviewFileLanguage;
   @FXML
   private BdIconView icoDtcOverview;
   @FXML
   private BdLink lnkDtcOverview;
   @FXML
   protected VBox lstLogFiles;
   @FXML
   private BdLabel txtLogFileSectionHeading;
   @FXML
   private BdIconView icoLogFile;
   @FXML
   private BdLink lnkLogFile;
   @FXML
   private VBox panTeamViewerLinkContainer;
   @FXML
   private BdLabel txtTeamViewerSectionHeading;
   @FXML
   private BdIconView icoTeamViewer;
   @FXML
   private BdLink lnkTeamViewer;
   @FXML
   protected VBox lstLegalNotes;
   @FXML
   private BdLabel txtLegalNotesSectionHeading;
   @FXML
   private BdLink lnkLegalNotes;
   @FXML
   protected VBox lstPrivacyNotes;
   @FXML
   private BdLabel txtPrivacyNotesSectionHeading;
   @FXML
   private BdIconView icoPrivacyNotes;
   @FXML
   private BdLink lnkPrivacyNotes;

   @Override
   protected void doInitialize() {
      this.bindTexts();
      this.bindControls();
      this.bindActions();
   }

   private void bindTexts() {
      this.txtHelpViewHeading.textProperty().bind(this.viewModel.textProperties().helpViewHeading());
      this.txtSearchSectionHeading.textProperty().bind(this.viewModel.textProperties().searchSectionHeading());
      this.txtSearchInformation.textProperty().bind(this.viewModel.textProperties().searchInformation());
      this.txtManualSectionHeading.textProperty().bind(this.viewModel.textProperties().manualSectionHeading());
      this.txtDtcOverviewSectionHeading.textProperty().bind(this.viewModel.textProperties().errorCodeOverviewSectionHeading());
      this.txtLogFileSectionHeading.textProperty().bind(this.viewModel.textProperties().logFileSectionHeading());
      this.txtTeamViewerSectionHeading.textProperty().bind(this.viewModel.textProperties().teamViewerSectionHeading());
      this.txtLegalNotesSectionHeading.textProperty().bind(this.viewModel.textProperties().legalNotesSectionHeading());
      this.txtPrivacyNotesSectionHeading.textProperty().bind(this.viewModel.textProperties().privacyNotesSectionHeading());
   }

   private void bindControls() {
      this.lstSearchBox.visibleProperty().bind(this.viewModel.mayUseSearchFunctionality());
      this.lstSearchBox.managedProperty().bind(this.lstSearchBox.visibleProperty());
      this.viewModel.searchButtonProperty().assign(this.btnSearch);
      this.viewModel.searchFieldProperty().assign(this.txtSearchLabel);
      BdControlPropertyBinder.bind(this.lnkManual, this.viewModel.manualLinkProperty());
      BdControlPropertyBinder.bind(this.lnkDtcOverview, this.viewModel.dtcOverviewLinkProperty());
      BdControlPropertyBinder.bind(this.lnkLogFile, this.viewModel.logFileLinkProperty());
      BdControlPropertyBinder.bind(this.lnkTeamViewer, this.viewModel.teamViewerLinkProperty());
      BdControlPropertyBinder.bind(this.lnkLegalNotes, this.viewModel.legalNotesLinkProperty());
      BdControlPropertyBinder.bind(this.lnkPrivacyNotes, this.viewModel.privacyNotesLinkProperty());
      this.lstDtcOverview.visibleProperty().bind(this.viewModel.maySeeIssuesPdfsProperty());
      this.lstDtcOverview.managedProperty().bind(this.lstDtcOverview.visibleProperty());
      this.lnkTeamViewer.visibleProperty().bind(this.viewModel.mayUseServiceScreenShareProperty().and(this.viewModel.isInWorkerModeProperty().not()));
      this.lnkTeamViewer.managedProperty().bind(this.lnkTeamViewer.visibleProperty());
      this.lnkTeamViewer.disableProperty().bind(this.viewModel.isLoggedInProperty().not());
      this.panTeamViewerLinkContainer.visibleProperty().bind(this.lnkTeamViewer.visibleProperty());
      this.panTeamViewerLinkContainer.managedProperty().bind(this.panTeamViewerLinkContainer.visibleProperty());
      this.icoTeamViewer.fillProperty().bind(this.lnkTeamViewer.textFillProperty());
      this.viewModel.dtcOverviewFileLanguageProperty().assign(this.drpDtcOverviewFileLanguage);
   }

   private void bindActions() {
      this.btnClose.setOnAction(event -> this.viewModel.closeAction().ifPresent(Command::execute));
      this.txtSearchLabel.onEnterPressedProperty().set(this.viewModel::search);
      this.btnSearch.setOnAction(event -> this.viewModel.search());
      this.icoManual.setOnMouseClicked(event -> this.viewModel.openManual());
      this.lnkManual.setOnAction(event -> this.viewModel.openManual());
      this.icoDtcOverview.setOnMouseClicked(event -> this.viewModel.openIssueOverview());
      this.lnkDtcOverview.setOnAction(event -> this.viewModel.openIssueOverview());
      this.icoLogFile.setOnMouseClicked(event -> this.viewModel.saveLogFile());
      this.lnkLogFile.setOnAction(event -> this.viewModel.saveLogFile());
      this.icoTeamViewer.setOnMouseClicked(event -> this.viewModel.startTeamViewer());
      this.lnkTeamViewer.setOnAction(event -> this.viewModel.startTeamViewer());
      this.lnkLegalNotes.setOnAction(event -> this.viewModel.openLegalNotes());
      this.lnkPrivacyNotes.setOnAction(event -> this.viewModel.openPrivacyNotes());
   }
}
