package com.bosch.ebike.diagnostic.bdp.ui.view.help;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.ArtifactRequest;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetIssueOverview;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetUserManual;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Html;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.Methods.GetUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileSystemArtifact;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.version.DtcOverviewFileLanguage;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelSearchTextProperty;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink.Type;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdLinkProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.util.BdDesktop;
import com.bosch.ebike.diagnostic.bdp.ui.view.search.LogFileExportHandler;
import com.bosch.ebike.diagnostic.bdp.ui.view.serviceclient.TeamViewerServiceClient;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.utils.commands.Command;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.collections.FXCollections;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HelpViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(HelpViewModel.class);
   public static final String LEGAL_NOTES_DOCUMENT_NAME = "licenses.html";
   private final BdLabelSearchTextProperty searchField = new BdLabelSearchTextProperty();
   private final BdButtonProperty searchButton = new BdButtonProperty();
   private final BdLinkProperty manualLink = new BdLinkProperty();
   private final BdDropDownProperty<DtcOverviewFileLanguage> dtcOverviewFileLanguageProperty = new BdDropDownProperty<>();
   private final BdLinkProperty dtcOverviewLink = new BdLinkProperty();
   private final BdLinkProperty logFileLink = new BdLinkProperty();
   private final BdLinkProperty teamViewerLink = new BdLinkProperty();
   private final BdLinkProperty legalNotesLink = new BdLinkProperty();
   private final BdLinkProperty privacyNotesLink = new BdLinkProperty();
   private Optional<Command> closeAction = Optional.empty();
   @InjectTexts
   private HelpViewTexts textProperties;
   @Inject
   private BdDesktop desktop;
   @Inject
   private ParticipantMixin mixin;
   @Inject
   private LogFileExportHandler logFileExportHandler;
   @Inject
   private TeamViewerServiceClient teamViewerServiceClient;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private HelpModel model;

   @Override
   public void init() {
      this.addUiLogic();
      this.configureControls();
      this.bindTexts();
   }

   @Override
   public void unload() {
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
      this.model.stopSubscriptions();
   }

   @Override
   public void load() {
      this.model.startSubscriptions();
   }

   private void addUiLogic() {
      this.searchButton.disableProperty().bind(this.searchField.textProperty().isEmpty());
      ListenerHandle.<Boolean>createReadableFor(this.model.isLoggedInProperty(), loggedIn -> {
         if (!loggedIn) {
            this.searchField.deactivationTextProperty().bind(this.textProperties.youAreNotLoggedIn());
         } else {
            this.searchField.deactivationTextProperty().unbind();
            this.searchField.setDeactivationText(null);
         }
      }).readAndSubscribe();
   }

   private void configureControls() {
      this.manualLink.typeProperty().set(Type.INLINE);
      this.dtcOverviewFileLanguageProperty.itemsProperty().set(FXCollections.observableList(List.of(DtcOverviewFileLanguage.values())));
      this.dtcOverviewFileLanguageProperty.labelTextProperty().bind(this.textProperties.errorCodeOverviewFileLanguage());
      this.dtcOverviewFileLanguageProperty
         .setItemTranslator(lang -> Bindings.createStringBinding(() -> Objects.requireNonNullElse(lang, DtcOverviewFileLanguage.ENGLISH).getLocaleNative()));
      this.dtcOverviewFileLanguageProperty.valueProperty().set(DtcOverviewFileLanguage.fromBdLanguage(Objects.requireNonNull(this.model.getLanguageSetting())));
      ListenerHandle.<DtcOverviewFileLanguage>createReadableFor(
            this.dtcOverviewFileLanguageProperty.valueProperty(),
            dtcOverviewFileLanguage -> {
               if (dtcOverviewFileLanguage != null) {
                  String forLocale = dtcOverviewFileLanguage.getLocale().getLanguage();
                  Context forContext = this.model.getCurrentContextNow();
                  Either<ErrorResult, FileSystemArtifact> result = this.mixin
                     .getBus()
                     .rpcSync(GetIssueOverview.INSTANCE, new ArtifactRequest(forLocale, forContext, BikeGeneration.BES3, false, progress -> {}));
                  result.handle(e -> LOGGER.error("Could not get issue overview artifact: {}", e), artifact -> {});
               }
            }
         )
         .readAndSubscribe();
      this.dtcOverviewLink.typeProperty().set(Type.INLINE);
      this.logFileLink.typeProperty().set(Type.INLINE);
      this.legalNotesLink.typeProperty().set(Type.INLINE);
      this.privacyNotesLink.typeProperty().set(Type.INLINE);
      this.teamViewerLink.typeProperty().set(Type.INLINE);
   }

   private void bindTexts() {
      this.searchButton.labelTextProperty().bind(this.textProperties.searchButton());
      this.manualLink.textProperty().bind(this.textProperties.manualFileName());
      this.dtcOverviewLink.textProperty().bind(this.textProperties.errorCodeOverviewFileName());
      this.logFileLink.textProperty().bind(this.textProperties.logFileSave());
      this.teamViewerLink.textProperty().bind(this.textProperties.teamViewerOpen());
      this.legalNotesLink.textProperty().bind(this.textProperties.legalNotesLink());
      this.privacyNotesLink.textProperty().bind(this.textProperties.privacyNotesLink());
   }

   private boolean openPdf(Path pathToFile) {
      try {
         this.desktop.open(pathToFile.toString());
         LOGGER.info("Show PDF '{}'", pathToFile);
         return true;
      } catch (IOException ex) {
         LOGGER.warn("Opening PDF failed! {}", ex.getMessage());
         return false;
      }
   }

   private void showLegalNotes(Path path) {
      this.model.showLegalNotes(path);
   }

   private String getPrivacyNotesURL(ExternalSystemUrl externalSystemUrlurl) {
      Either<ErrorResult, URL> result = this.mixin.getBus().rpcSync(GetUrl.INSTANCE, externalSystemUrlurl);
      return result.mapRight(URL::toExternalForm).orElse("");
   }

   private void showPrivacyNotes(String privacyNotesURL) {
      this.model.showPrivacyNotes(privacyNotesURL);
   }

   public BdLabelSearchTextProperty searchFieldProperty() {
      return this.searchField;
   }

   public BdButtonProperty searchButtonProperty() {
      return this.searchButton;
   }

   public BdLinkProperty manualLinkProperty() {
      return this.manualLink;
   }

   public BdDropDownProperty<DtcOverviewFileLanguage> dtcOverviewFileLanguageProperty() {
      return this.dtcOverviewFileLanguageProperty;
   }

   public BdLinkProperty dtcOverviewLinkProperty() {
      return this.dtcOverviewLink;
   }

   public BooleanProperty maySeeIssuesPdfsProperty() {
      return this.model.getMaySeeIssuesPdfsProperty();
   }

   public BdLinkProperty logFileLinkProperty() {
      return this.logFileLink;
   }

   public BdLinkProperty teamViewerLinkProperty() {
      return this.teamViewerLink;
   }

   public BdLinkProperty legalNotesLinkProperty() {
      return this.legalNotesLink;
   }

   public BdLinkProperty privacyNotesLinkProperty() {
      return this.privacyNotesLink;
   }

   public HelpViewTexts textProperties() {
      return this.textProperties;
   }

   public BooleanProperty mayUseSearchFunctionality() {
      return this.model.getMayUseSearchProperty();
   }

   public BooleanProperty mayUseServiceScreenShareProperty() {
      return this.model.getMayUseServiceScreenShareProperty();
   }

   public BooleanProperty isLoggedInProperty() {
      return this.model.isLoggedInProperty();
   }

   public BooleanProperty isInWorkerModeProperty() {
      return this.model.isInWorkerModeProperty();
   }

   public void setCloseAction(Command closeAction) {
      this.closeAction = Optional.of(closeAction);
   }

   public Optional<Command> closeAction() {
      return this.closeAction;
   }

   public void search() {
      if (this.searchField.textProperty().get() != null && !this.searchField.textProperty().get().isBlank()) {
         this.model.search(this.searchField.textProperty().get());
      }
   }

   public void showErrorPopup(String id, StringBinding errorText) {
      BdPopupControl<Void> errorPopup = this.popupProvider.getModuleError(id, errorText);
      errorPopup.show();
   }

   public void openPdf(Methods<ArtifactRequest, FileSystemArtifact> rpcAddress, String locale, Context context, Runnable showErrorPopup) {
      ArtifactRequest artifactRequest = new ArtifactRequest(locale, context, BikeGeneration.BES3, false, progress -> {});
      Either<ErrorResult, FileSystemArtifact> artifactResult = this.mixin.getBus().rpcSync(rpcAddress, artifactRequest);
      if (artifactResult.isRight()) {
         FileSystemArtifact artifact = artifactResult.getRight();
         Path pathToArtifact = artifact.getPath();
         if (pathToArtifact != null) {
            if (this.openPdf(pathToArtifact)) {
               return;
            }

            LOGGER.error("Could not open PDF file: " + pathToArtifact);
         } else {
            LOGGER.error("PDF file not available: " + artifactResult.getLeft());
         }
      } else {
         LOGGER.error("Could not get PDF: " + artifactResult.getLeft());
      }

      showErrorPopup.run();
   }

   public void openManual() {
      String locale = Objects.requireNonNull(this.model.getLanguageSetting()).getLanguageTag();
      Context context = this.model.getCurrentContextNow();
      Runnable showErrorPopup = () -> this.showErrorPopup("errorPopupUserManual", this.textProperties.couldNotOpenUserManual());
      this.openPdf(GetUserManual.INSTANCE, locale, context, showErrorPopup);
   }

   public void openIssueOverview() {
      String locale = this.dtcOverviewFileLanguageProperty.valueProperty().get().getLocale().getLanguage();
      Context context = this.model.getCurrentContextNow();
      Runnable showErrorPopup = () -> this.showErrorPopup("errorPopupIssueOverview", this.textProperties.couldNotOpenIssueOverview());
      this.openPdf(GetIssueOverview.INSTANCE, locale, context, showErrorPopup);
   }

   public void saveLogFile() {
      this.logFileExportHandler.onSaveLogFileRequested();
   }

   public void startTeamViewer() {
      LOGGER.info("team viewer started");
      this.teamViewerServiceClient.runTeamViewer();
   }

   public void openLegalNotes() {
      this.mixin
         .getBus()
         .rpcSync(Html.INSTANCE)
         .handle(errorResult -> LOGGER.warn("Getting local HTML pages path failed: '{}'", errorResult), this::showLegalNotes);
   }

   public void openPrivacyNotes() {
      Context currentContextNow = this.model.getCurrentContextNow();
      ExternalSystemUrl externalSystemUrl = currentContextNow != null && currentContextNow == Context.IBD
         ? ExternalSystemUrl.DEALER_PORTAL_DATA_PROTECTION_NOTICES_IBD
         : ExternalSystemUrl.DEALER_PORTAL_DATA_PROTECTION_NOTICES_OEM;
      String privacyNotesURL = this.getPrivacyNotesURL(externalSystemUrl);
      this.showPrivacyNotes(privacyNotesURL);
   }
}
