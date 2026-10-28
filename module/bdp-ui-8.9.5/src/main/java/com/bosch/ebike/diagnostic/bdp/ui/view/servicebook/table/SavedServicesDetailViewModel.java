package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.table;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Temp;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.base.ui.system.FileChooserFactory;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.ErroneousDetails;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Methods.DeleteEntryFromCloud;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.ServiceBookEntryJsonReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.ServiceBookRequestPopupHandler;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices.SavedServicesModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices.SavedServicesPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices.SavedServicesViewTextProperties;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import java.nio.file.Path;
import java.text.MessageFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.stage.FileChooser.ExtensionFilter;
import kotlin.Unit;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SavedServicesDetailViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(SavedServicesDetailViewModel.class);
   private final BdButtonProperty deleteButtonProperty = new BdButtonProperty();
   private final BdButtonProperty printButtonProperty = new BdButtonProperty();
   private final BdButtonProperty saveButtonProperty = new BdButtonProperty();
   private final SavedServicesViewTextProperties textProperties;
   private final ServiceBookTableTextProperties tableTextProperties;
   private final UiParticipantMixin mixin;
   private final StringProperty jsonProperty = new SimpleStringProperty();
   private final ObjectProperty<Runnable> printActionProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> saveActionProperty = new SimpleObjectProperty<>();
   private final BooleanProperty printActionEnabledProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty saveActionEnabledProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty detailsErroneousProperty = new SimpleBooleanProperty(false);
   private final BdCalloutProperty erroneousDetailsCalloutProperty = new BdCalloutProperty();
   protected final SavedServicesPopupProvider popupProvider;
   protected final ServiceBookRequestPopupHandler serviceBookRequestHandler;
   protected final ServiceBookEntryJsonReportGenerator reportGenerator;
   private final SavedServicesModel model;
   private ServiceBookEntry entry;
   private static final String TEMP_REPORT_PDF = "temp-report.pdf";

   @Inject
   public SavedServicesDetailViewModel(
      BdPropertiesFactory propertiesFactory,
      UiParticipantMixin mixin,
      SavedServicesPopupProvider popupProvider,
      ServiceBookRequestPopupHandler serviceBookRequestHandler,
      ServiceBookEntryJsonReportGenerator reportGenerator,
      SavedServicesModel model
   ) {
      this.textProperties = propertiesFactory.createTextProperties(SavedServicesViewTextProperties.class);
      this.tableTextProperties = propertiesFactory.createTextProperties(ServiceBookTableTextProperties.class);
      this.mixin = mixin;
      this.popupProvider = popupProvider;
      this.serviceBookRequestHandler = serviceBookRequestHandler;
      this.reportGenerator = reportGenerator;
      this.model = model;
   }

   @Override
   public void load() {
      this.model.startSubscriptions();
      this.configureDeleteButton();
      this.configurePrintButton();
      this.configureSaveButton();
      this.configureErroneousDetailsCallout();
      this.initReportCreation();
   }

   @Override
   public void unload() {
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
      this.model.stopSubscriptions();
      this.deleteButtonProperty.disableProperty().unbind();
      this.deleteButtonProperty.visibleProperty().unbind();
   }

   private void initReportCreation() {
      if (StringUtils.isEmpty(this.jsonReportProperty().get())) {
         this.recreateJsonReports();
      }
   }

   private void recreateJsonReports() {
      if (this.detailsErroneousProperty.get()) {
         LOGGER.error("Details are erroneous. Will skip creating json.");
         this.jsonReportProperty().setValue((String)null);
      } else {
         if (this.entry != null) {
            String reportJson = this.reportGenerator.generateJson(this.entry);
            this.jsonReportProperty().setValue(reportJson);
         } else {
            this.jsonReportProperty().setValue((String)null);
         }
      }
   }

   private void configureDeleteButton() {
      this.deleteButtonProperty.typeProperty().set(ButtonType.TERTIARY);
      this.deleteButtonProperty.setBackgroundType(BdBackgroundType.SECONDARY);
      this.deleteButtonProperty.iconProperty().set(BdIcon.DELETE);
      this.deleteButtonProperty.labelTextProperty().bind(this.textProperties.btnDeleteEntry());
      this.deleteButtonProperty.setOnAction(event -> this.popupProvider.showDeleteServicePopup(this::deleteButtonAction));
      this.deleteButtonProperty.visibleProperty().bind(this.model.getMayDeleteServiceBookEntry());
      this.deleteButtonProperty.disableProperty().bind(this.model.isLoggedIn().not());
      this.deleteButtonProperty.managedProperty().bind(this.deleteButtonProperty.visibleProperty());
   }

   private void deleteButtonAction() {
      if (this.entry != null) {
         this.mixin
            .getBus()
            .rpcAsync(
               DeleteEntryFromCloud.INSTANCE,
               this.entry,
               (Consumer<Either<ErrorResult, Unit>>)result -> result.observeLeft(this.serviceBookRequestHandler::onRequestFailure)
            );
      }
   }

   public BdButtonProperty deleteButtonProperty() {
      return this.deleteButtonProperty;
   }

   public BdButtonProperty saveButtonProperty() {
      return this.saveButtonProperty;
   }

   public BdCalloutProperty erroneousDetailsCalloutProperty() {
      return this.erroneousDetailsCalloutProperty;
   }

   private void configureErroneousDetailsCallout() {
      this.erroneousDetailsCalloutProperty.visibleProperty().bind(this.detailsErroneousProperty);
      this.erroneousDetailsCalloutProperty.managedProperty().bind(this.detailsErroneousProperty);
      this.erroneousDetailsCalloutProperty.typeProperty().set(CalloutType.WARNING);
      this.erroneousDetailsCalloutProperty.labelTextProperty().bind(this.textProperties.warningErroneousDetails());
   }

   private void configureSaveButton() {
      this.saveButtonProperty.typeProperty().set(ButtonType.TERTIARY);
      this.saveButtonProperty.setBackgroundType(BdBackgroundType.SECONDARY);
      this.saveButtonProperty.iconProperty().set(BdIcon.SAVE);
      this.saveButtonProperty.labelTextProperty().bind(this.textProperties.btnSaveEntry());
      this.saveButtonProperty.setOnAction(e -> this.saveButtonAction());
      this.saveActionEnabledProperty.bind(this.saveActionProperty.isNotNull().and(this.detailsErroneousProperty.not()));
      this.saveButtonProperty.disableProperty().bind(this.saveActionEnabledProperty.not());
   }

   private void configurePrintButton() {
      this.printButtonProperty.typeProperty().set(ButtonType.TERTIARY);
      this.printButtonProperty.setBackgroundType(BdBackgroundType.SECONDARY);
      this.printButtonProperty.iconProperty().set(BdIcon.PRINT);
      this.printButtonProperty.labelTextProperty().bind(this.textProperties.btnPrintEntry());
      this.printButtonProperty.setOnAction(e -> this.printButtonAction());
      this.printActionEnabledProperty.bind(this.jsonProperty.isNotNull().and(this.printActionProperty.isNotNull().and(this.detailsErroneousProperty.not())));
      this.printButtonProperty.disableProperty().bind(this.printActionEnabledProperty.not());
   }

   private void printButtonAction() {
      this.printActionProperty.get().run();
   }

   private void saveButtonAction() {
      this.saveActionProperty.get().run();
   }

   public BdButtonProperty printButtonProperty() {
      return this.printButtonProperty;
   }

   public void setEntry(ServiceBookEntry entry) {
      this.updateErroneousDetailsProperty(entry);
      this.entry = entry;
      this.recreateJsonReports();
   }

   private void updateErroneousDetailsProperty(ServiceBookEntry entry) {
      boolean isErroneous = entry.getEntryDetails() instanceof ErroneousDetails;
      this.detailsErroneousProperty.set(isErroneous);
   }

   public StringProperty jsonReportProperty() {
      return this.jsonProperty;
   }

   public Either<ErrorResult, Path> getTempFile() {
      return this.mixin.getBus().rpcSync(Temp.INSTANCE).mapRight(path -> path.resolve("temp-report.pdf"));
   }

   public CustomFileChooser getFileChooser() {
      FileChooserFactory fileChooserFactory = FileChooserFactory.createFactory(false);
      fileChooserFactory.setExtensionFilters(List.of(new ExtensionFilter("PDF files (*.pdf)", "*.pdf")));
      return fileChooserFactory.getFileChooserInstance();
   }

   protected String getDefaultFileName() {
      DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
      String dateString = this.entry.getDate().format(dateFormatter);
      String type = this.getEntryTypeTranslation(this.entry.component1());
      String bikeID = Objects.requireNonNullElse(this.entry.component5().getOemBikeId(), "");
      String filenameWithoutBikeId = MessageFormat.format("{0}_{1}", dateString, type);
      return bikeID.isEmpty() ? filenameWithoutBikeId : filenameWithoutBikeId + "_" + bikeID;
   }

   private String getEntryTypeTranslation(EntryType entryType) {
      return switch (entryType) {
         case BIKE_ID_CHANGE -> this.tableTextProperties.bikeIdChange().get();
         case SERVICE_INSPECTION -> this.tableTextProperties.serviceInspection().get();
         case COMPONENT_TEST -> this.tableTextProperties.actuatorTest().get();
         case SOFTWARE_UPDATE -> this.tableTextProperties.softwareUpdate().get();
         case CUSTOMER_REPORT -> this.tableTextProperties.customerReport().get();
      };
   }

   public void setPrintAction(Runnable action) {
      this.printActionProperty.set(action);
   }

   public void setSaveAction(Runnable action) {
      this.saveActionProperty.set(action);
   }

   public ObjectProperty<Runnable> printActionProperty() {
      return this.printActionProperty;
   }
}
