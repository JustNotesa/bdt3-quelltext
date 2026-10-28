package com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings.location;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.util.BdFiles;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModelBase;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import java.io.File;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.stage.DirectoryChooser;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogLocationViewModel extends BdSimplePopupViewModelBase {
   private static final Logger LOGGER = LoggerFactory.getLogger(LogLocationViewModel.class);
   private final LogLocationTexts textProperties;
   private final BdFiles bdFiles;
   private final UIExecutor uiExecutor;
   private final Settings settings;
   private final DirectoryChooser directoryChooser;
   final UiParticipantMixin uiParticipantMixin;
   private final BdLabelTextProperty logLocationTextBoxProperty = new BdLabelTextProperty();
   private final StringProperty logFilePathProperty = new SimpleStringProperty("");
   private final BooleanProperty isOemWorker = new SimpleBooleanProperty(false);
   private final BooleanProperty isLogPathValid = new SimpleBooleanProperty(false);
   private final BooleanProperty storeButtonDisableProperty = new SimpleBooleanProperty(true);
   final ReadableChangeListenerHandle<String> logLocationTextBoxListener;
   private Runnable onSaveCallback = () -> {};

   @Inject
   public LogLocationViewModel(
      BdPropertiesFactory propertiesFactory,
      BdFiles bdFiles,
      UIExecutor uiExecutor,
      Settings settings,
      DirectoryChooser directoryChooser,
      UiParticipantMixin uiParticipantMixin
   ) {
      this.textProperties = propertiesFactory.createTextProperties(LogLocationTexts.class);
      this.bdFiles = bdFiles;
      this.uiExecutor = uiExecutor;
      this.settings = settings;
      this.directoryChooser = directoryChooser;
      this.uiParticipantMixin = uiParticipantMixin;
      this.logLocationTextBoxListener = ListenerHandle.createReadableFor(this.logFilePathProperty, nv -> this.isLogPathValid.setValue(this.isValidLogPath(nv)));
   }

   @Override
   protected void extend() {
      this.logLocationTextBoxListener.readAndSubscribe();
      this.getIcons().add(BdIcon.DENIED);
      this.iconColorProperty().setValue(BdColor.FUCHSIA_TO_VIOLET);
      this.titleTextProperty().bind(this.textProperties.locationNotFoundHeading());
      BdButtonProperty button = this.addPrimaryButton(this.textProperties.locationNotFoundSaveBtnText(), this::saveButtonAction, "btnStore");
      this.logLocationTextBoxProperty.labelTextProperty().bind(this.textProperties.locationNotFoundDirectoryLabelHeading());
      this.logLocationTextBoxProperty.backgroundTypeProperty().setValue(BdBackgroundType.PRIMARY);
      this.logLocationTextBoxProperty.idProperty().setValue("txtLogDirectoryLabel");
      this.logLocationTextBoxProperty
         .addButton(
            BdIcon.FOLDER_OPEN,
            () -> this.setLogFilePathDirectory(this.directoryChooser.showDialog(this.logLocationTextBoxProperty.sceneProperty().get().getWindow()))
         );
      this.logLocationTextBoxProperty.textProperty().bindBidirectional(this.logFilePathProperty);
      this.storeButtonDisableProperty.bind(this.isOemWorker.or(this.isLogPathValid.not()));
      button.disableProperty().bind(this.storeButtonDisableProperty);
      this.logLocationTextBoxProperty.disableProperty().bind(this.isOemWorker);
   }

   @Override
   public void load() {
      this.uiParticipantMixin
         .subscribeToDataPointAndReadFromUi(CurrentRole.INSTANCE, roleType -> this.isOemWorker.setValue(RoleType.OEM_WORKER.equals(roleType)));
      Path path = this.settings.get(Setting.LogSaveLocation);
      this.logFilePathProperty.set(Objects.toString(path, null));
   }

   @Override
   public void unload() {
      this.uiParticipantMixin.getAllOpenSubscriptions().forEach(this.uiParticipantMixin::unsubscribeAll);
   }

   private void saveButtonAction() {
      LOGGER.debug("Save Button clicked");
      boolean isSaved = this.storeLogFileDirectory();
      if (isSaved) {
         this.onSaveCallback.run();
         LOGGER.info("Log file path was saved.");
      } else {
         LOGGER.info("Log file path was not saved.");
      }
   }

   boolean storeLogFileDirectory() {
      String logFilePath = this.logFilePathProperty.get();
      boolean isValid = this.isValidLogPath(logFilePath);
      if (isValid) {
         this.settings.put(Setting.LogSaveLocation, Path.of(this.logFilePathProperty.get()));
      }

      return isValid;
   }

   public boolean isValidLogPath(String value) {
      boolean isValidResult = true;

      try {
         if (StringUtils.isBlank(value) || !this.bdFiles.exists(Paths.get(value)) || !this.bdFiles.isDirectory(Paths.get(value))) {
            isValidResult = false;
         }
      } catch (InvalidPathException e) {
         isValidResult = false;
      }

      return isValidResult;
   }

   public void configure(Runnable onSaveCallback, boolean isToolShutdown) {
      this.setDescription(isToolShutdown);
      this.onSaveCallback = onSaveCallback;
   }

   private void setDescription(boolean isToolShutdown) {
      if (Boolean.TRUE.equals(isToolShutdown)) {
         this.descriptionTextProperty().setValue(this.textProperties.locationNotFoundDescriptionToolShutdown().getValue());
      } else {
         this.descriptionTextProperty().setValue(this.textProperties.locationNotFoundDescription().getValue());
      }
   }

   private void setLogFilePathDirectory(File selectedDirectory) {
      if (this.uiParticipantMixin != null) {
         this.uiExecutor.execute(() -> {
            String selectedAbsolutePath = selectedDirectory != null ? selectedDirectory.getAbsolutePath() : "";
            if (this.isValidLogPath(selectedAbsolutePath)) {
               if (StringUtils.equals(this.logLocationTextBoxProperty.textProperty().get(), selectedAbsolutePath)) {
                  this.logLocationTextBoxListener.read();
               } else {
                  this.logLocationTextBoxProperty.textProperty().set(selectedAbsolutePath);
               }
            } else if (StringUtils.isNotEmpty(this.logLocationTextBoxProperty.textProperty().get())) {
               this.logLocationTextBoxListener.read();
            }
         });
      }
   }

   public LogLocationTexts getTextProperties() {
      return this.textProperties;
   }

   public BdLabelTextProperty getLogLocationTextBoxProperty() {
      return this.logLocationTextBoxProperty;
   }
}
