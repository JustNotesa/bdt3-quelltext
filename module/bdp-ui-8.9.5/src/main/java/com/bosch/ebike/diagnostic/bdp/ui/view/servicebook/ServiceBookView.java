package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink.Type;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices.SavedServicesView;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices.SavedServicesViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices.UnsavedServicesView;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices.UnsavedServicesViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class ServiceBookView extends BdModuleView<ServiceBookViewModel> {
   public static final String TXT_DIGITAL_SERVICEBOOK_HEADER = "txtHeader";
   public static final String PAN_SERVICEBOOK_CONSENT = "panConsentScreen";
   public static final String CHB_SERVICEBOOK_CONSENT_AGREEMENT = "chbConsentAgreement";
   public static final String TXT_SERVICEBOOK_CONSENT_AGREEMENT = "txtConsentAgreement";
   public static final String LNK_SERVICEBOOK_DATA_PROTECTION = "lnkDataProtection";
   public static final String BTN_SERVICEBOOK_CONSENT_CONFIRMATION = "btnConsentConfirmation";
   public static final String BTN_SERVICEBOOK_RELOAD_SAVED_ENTRIES = "btnReloadSavedEntries";
   public static final String IMG_SERVICEBOOK_CONSENT = "imgServiceBookConsent";
   @FXML
   BdLabel txtHeader;
   @FXML
   BdCallout errorCallout;
   @FXML
   StackPane unsavedServiceEntriesArea;
   @FXML
   StackPane savedServiceEntriesArea;
   @FXML
   VBox panServiceBookOverview;
   @FXML
   VBox panConsentScreen;
   @FXML
   BdLabel txtConsentHeader;
   @FXML
   BdText txtConsentDescription;
   @FXML
   BdLabel txtConsentAgreement;
   @FXML
   BdLink lnkDataProtection;
   @FXML
   BdCheckbox chbConsentAgreement;
   @FXML
   BdButton btnConsentConfirmation;
   @FXML
   ImageView imgServiceBookConsent;
   BdButton btnReloadSavedEntries = new BdButton();
   @Inject
   BdFluentViewLoader fxmlViewLoader;

   @Override
   protected void doInitialize() {
      this.getViewModel().enableModuleSwitchProperty().set(true);
      this.getViewModel().statusAreaManagedProperty().set(true);
      this.getViewModel().statusAreaVisibleProperty().set(true);
      this.initActionBar();
      this.initTexts();
      ViewTuple<UnsavedServicesView, UnsavedServicesViewModel> unsavedServiceEntriesViewTuple = this.fxmlViewLoader.load(UnsavedServicesView.class);
      this.unsavedServiceEntriesArea.getChildren().add(unsavedServiceEntriesViewTuple.getView());
      this.getViewModel().getOnLoadActions().add(unsavedServiceEntriesViewTuple.getViewModel()::load);
      this.getViewModel().getOnUnloadActions().add(unsavedServiceEntriesViewTuple.getViewModel()::unload);
      ViewTuple<SavedServicesView, SavedServicesViewModel> savedServiceEntriesViewTuple = this.fxmlViewLoader.load(SavedServicesView.class);
      this.savedServiceEntriesArea.getChildren().add(savedServiceEntriesViewTuple.getView());
      this.getViewModel().getOnLoadActions().add(savedServiceEntriesViewTuple.getViewModel()::load);
      this.getViewModel().getOnUnloadActions().add(savedServiceEntriesViewTuple.getViewModel()::unload);
      savedServiceEntriesViewTuple.getViewModel().coDeletedEntriesProperty().assign(this.errorCallout);
      this.getViewModel().getOnUnloadActions().add(() -> this.chbConsentAgreement.selectedProperty().set(false));
      this.configureVisibility();
      this.configureConsentButton();
      this.initConsentImage();
      this.configureReloadSavedEntriesButton();
      VBox.setVgrow(this.panConsentScreen, Priority.NEVER);
      this.lnkDataProtection.setType(Type.INLINE);
      this.lnkDataProtection.setOnAction(event -> this.getViewModel().openDataProtectionLink());
   }

   private void initConsentImage() {
      this.imgServiceBookConsent.setImage(new Image(this.getViewModel().imageProperties().imgConsent()));
      this.imgServiceBookConsent.setId("imgServiceBookConsent");
   }

   private void configureConsentButton() {
      this.btnConsentConfirmation.setOnAction(event -> this.viewModel.consentGivenAction());
      this.btnConsentConfirmation.disableProperty().bind(this.chbConsentAgreement.selectedProperty().not());
      ListenerHandle.createReadableFor(this.viewModel.isSystemIdNullProperty(), this::displayTooltipIfIdIsNull).readAndSubscribe();
   }

   private void displayTooltipIfIdIsNull(Boolean isSystemIdNull) {
      String tooltip = Boolean.TRUE.equals(isSystemIdNull) ? this.viewModel.textProperties().systemIdProblemDetected().get() : null;
      this.btnConsentConfirmation.deactivationTextProperty().set(tooltip);
   }

   private void configureVisibility() {
      this.panConsentScreen.visibleProperty().bind(this.viewModel.isConsentGivenProperty().not());
      this.panConsentScreen.managedProperty().bind(this.viewModel.isConsentGivenProperty().not());
      this.panServiceBookOverview.visibleProperty().bind(this.viewModel.isConsentGivenProperty());
      this.panServiceBookOverview.managedProperty().bind(this.viewModel.isConsentGivenProperty());
      this.txtHeader.visibleProperty().bind(this.viewModel.isConsentGivenProperty());
      this.txtHeader.managedProperty().bind(this.viewModel.isConsentGivenProperty());
   }

   private void initTexts() {
      this.txtHeader.textProperty().bind(this.getViewModel().textProperties().digitalServiceBook());
      this.txtConsentHeader.textProperty().bind(this.getViewModel().textProperties().digitalServiceBook());
      this.txtConsentDescription.textProperty().bind(this.getViewModel().textProperties().consentDescription());
      this.txtConsentAgreement.textProperty().bind(this.getViewModel().textProperties().consentAgreement());
      this.lnkDataProtection.textProperty().bind(this.getViewModel().textProperties().privacy());
      this.btnConsentConfirmation.labelTextProperty().bind(this.getViewModel().textProperties().confirm());
      this.btnReloadSavedEntries.labelTextProperty().bind(this.getViewModel().textProperties().reloadSavedEntries());
   }

   private void initActionBar() {
      this.getViewModel().getActionBarControl().setManagedAndVisible(true);
      this.setActionBar();
   }

   private void setActionBar() {
      this.getViewModel().getActionBarControl().clearCollapsibleChildren();
      this.getViewModel().getActionBarControl().setServiceIntervalManagedAndVisible(true);
      this.getViewModel().getActionBarControl().addCollapsibleChild(this.btnReloadSavedEntries);
   }

   private void configureReloadSavedEntriesButton() {
      this.btnReloadSavedEntries.setId("btnReloadSavedEntries");
      this.btnReloadSavedEntries.setType(ButtonType.TERTIARY);
      this.btnReloadSavedEntries.setBackgroundType(BdBackgroundType.SECONDARY);
      this.btnReloadSavedEntries.setIcon(BdIcon.BOOK_SERVICE_WRENCH_REFRESH);
      this.btnReloadSavedEntries.disableProperty().bind(this.viewModel.isConsentGivenProperty().not());
      this.btnReloadSavedEntries.setOnAction(event -> this.viewModel.reloadEntriesforCurrentBikeFromCloud());
   }
}
