package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.oemimport;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdFileCellProperty;
import com.bosch.ebike.diagnostic.base.ui.util.FancyTextHelper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.dragdrop.BdDragDrop.BdFileCellFactory;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.io.File;
import java.util.stream.Collectors;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javax.inject.Inject;

public class ConfigurationImportViewModel implements BdViewModel {
   private final BdPropertiesFactory propertiesFactory;
   private ConfigurationImportViewText textProperties;
   private ObjectProperty<Command> cancelButtonAction = new SimpleObjectProperty<>();
   private ObjectProperty<Command> startButtonAction = new SimpleObjectProperty<>();
   private ObjectProperty<Command> completeButtonAction = new SimpleObjectProperty<>();
   private BooleanProperty cancelButtonVisibility = new SimpleBooleanProperty(false);
   private BooleanProperty abortButtonVisibility = new SimpleBooleanProperty();
   private BooleanProperty startButtonVisibility = new SimpleBooleanProperty(false);
   private BooleanProperty completeButtonVisibility = new SimpleBooleanProperty();
   private BooleanProperty filesContainerVisibility = new SimpleBooleanProperty();
   private BooleanProperty dragDropVisibility = new SimpleBooleanProperty(true);
   private BooleanProperty failedFilesLabelVisibility = new SimpleBooleanProperty(false);
   private StringProperty failedFilesNumberProperty = new SimpleStringProperty();
   private StringProperty failedFilesTextProperty = new SimpleStringProperty();
   private BooleanProperty startButtonEnabled = new SimpleBooleanProperty(false);
   private StringProperty startButtonDisabledHint = new SimpleStringProperty();
   private ObservableList<File> containerFiles = FXCollections.observableArrayList();
   private ObservableList<BdFileCellProperty> containerFilesProperty = FXCollections.observableArrayList();
   private BdFileCellFactory cellFactory = new BdFileCellFactory();
   private BooleanProperty questionPopupAccepted = new SimpleBooleanProperty();
   private BooleanProperty keepLastAnswerAsDefault = new SimpleBooleanProperty();
   private StringProperty popupQuestionFileProperty = new SimpleStringProperty();
   private BooleanProperty popupVisibilityProperty = new SimpleBooleanProperty(false);

   @Inject
   public ConfigurationImportViewModel(BdPropertiesFactory propertiesFactory) {
      this.propertiesFactory = propertiesFactory;
   }

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(ConfigurationImportViewText.class);
      this.initTextBinding();
      this.initDefaultActions();
      this.bindFilesWithFileCells();
      this.containerFiles.addListener((ListChangeListener<File>) c -> {
         this.bindFilesWithFileCells();
         this.startButtonVisibility.setValue(!c.getList().isEmpty());
         this.cancelButtonVisibility.setValue(!c.getList().isEmpty());
      });
   }

   private void initTextBinding() {
      this.failedFilesTextProperty.bind(FancyTextHelper.dynamicFormat(this.textProperties.failedFiles(), this.failedFilesNumberProperty));
   }

   private void initDefaultActions() {
      this.startButtonAction.setValue(new DelegateCommand(() -> new Action() {
         @Override
         protected void action() {
            ConfigurationImportViewModel.this.filesContainerVisibility.setValue(true);
            ConfigurationImportViewModel.this.dragDropVisibility.setValue(false);
            ConfigurationImportViewModel.this.abortButtonVisibility.setValue(true);
            ConfigurationImportViewModel.this.cancelButtonVisibility.setValue(false);
            ConfigurationImportViewModel.this.startButtonVisibility.setValue(false);
         }
      }));
   }

   private void bindFilesWithFileCells() {
      this.containerFilesProperty
         .setAll(
            this.containerFiles
               .stream()
               .map(this.cellFactory::generateParam)
               .peek(param -> param.stateTextProperty().bind(this.textProperties.ongoing()))
               .collect(Collectors.toList())
         );
   }

   public ObservableList<File> getContainerFiles() {
      return this.containerFiles;
   }

   public BdFileCellFactory getCellFactory() {
      return this.cellFactory;
   }

   public void setCancelButtonAction(Action performAction) {
      this.cancelButtonAction.setValue(new DelegateCommand(() -> performAction));
   }

   public ObjectProperty<Command> cancelButtonAction() {
      return this.cancelButtonAction;
   }

   public void setStartButtonAction(Action performAction) {
      this.startButtonAction.setValue(new DelegateCommand(() -> performAction));
   }

   public ObjectProperty<Command> startButtonAction() {
      return this.startButtonAction;
   }

   public void setCompleteButtonAction(Action performAction) {
      this.completeButtonAction.setValue(new DelegateCommand(() -> performAction));
   }

   public ObjectProperty<Command> completeButtonAction() {
      return this.completeButtonAction;
   }

   public BooleanProperty cancelButtonVisibility() {
      return this.cancelButtonVisibility;
   }

   public BooleanProperty abortButtonVisibility() {
      return this.abortButtonVisibility;
   }

   public BooleanProperty startButtonVisibility() {
      return this.startButtonVisibility;
   }

   public BooleanProperty failedFilesLabelVisibility() {
      return this.failedFilesLabelVisibility;
   }

   public BooleanProperty startButtonEnabledProperty() {
      return this.startButtonEnabled;
   }

   public StringProperty startButtonDisabledHintProperty() {
      return this.startButtonDisabledHint;
   }

   public BooleanProperty completeButtonVisibility() {
      return this.completeButtonVisibility;
   }

   public BooleanProperty filesContainerVisibility() {
      return this.filesContainerVisibility;
   }

   public BooleanProperty dragDropVisibility() {
      return this.dragDropVisibility;
   }

   public ObservableList<BdFileCellProperty> containerFilesProperty() {
      return this.containerFilesProperty;
   }

   public StringProperty failedFilesNumberProperty() {
      return this.failedFilesNumberProperty;
   }

   public StringBinding cancelButtonProperty() {
      return this.textProperties.cancel();
   }

   public StringBinding startButtonProperty() {
      return this.textProperties.start();
   }

   public StringBinding finishButtonProperty() {
      return this.textProperties.ready();
   }

   public StringBinding titleTextProperty() {
      return this.textProperties.title();
   }

   public StringProperty failedFilesLabelTextProperty() {
      return this.failedFilesTextProperty;
   }

   public StringProperty questionTextProperty() {
      return FancyTextHelper.dynamicFormat(this.textProperties.popupQuestion(), this.popupQuestionFileProperty);
   }

   public StringBinding questionCheckboxTextProperty() {
      return this.textProperties.checkboxQuestion();
   }

   public StringBinding acceptButtonProperty() {
      return this.textProperties.accept();
   }

   public void showPopup() {
      this.popupVisibilityProperty.setValue(true);
   }

   public void onAcceptPopupClicked() {
      this.popupVisibilityProperty.setValue(false);
      this.questionPopupAccepted.setValue(true);
   }

   public void onCancelPopupClicked() {
      this.popupVisibilityProperty.setValue(false);
      this.questionPopupAccepted.setValue(false);
   }

   public BooleanProperty popupVisibilityProperty() {
      return this.popupVisibilityProperty;
   }

   public BooleanProperty keepAnswerPopupProperty() {
      return this.keepLastAnswerAsDefault;
   }

   public StringProperty popupQuestionFileProperty() {
      return this.popupQuestionFileProperty;
   }
}
