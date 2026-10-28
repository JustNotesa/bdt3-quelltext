package com.bosch.ebike.diagnostic.bdp.ui.common.control.dragdrop;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.filecell.BdFileCell;
import com.bosch.ebike.diagnostic.base.ui.control.filecell.BdFileCell.BdFileCellStatus;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.property.BdFileCellProperty;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.base.ui.system.FileChooserFactory;
import com.bosch.ebike.diagnostic.base.ui.util.FancyTextHelper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.FxmlView;
import de.saxsys.mvvmfx.InjectViewModel;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextFlow;
import javafx.util.Callback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdDragDrop extends AnchorPane implements FxmlView<BdDragDropViewModel> {
   public static final Logger LOGGER = LoggerFactory.getLogger(BdDragDrop.class);
   private static final String DRAG_DROP_BORDER_STYLE_CLASS_NORMAL = "dragdrop-border--normal";
   private static final String DRAG_DROP_BORDER_STYLE_CLASS_ACTIVE = "dragdrop-border--active";
   private static final String DRAG_DROP_BORDER_STYLE_CLASS_FAILURE = "dragdrop-border--failure";
   private static final String BACKGROUND_ICON_CSS_STYLE_CLASS_UPLOAD_MODE = BdIcon.CLOUD_UPLOAD.getStyleClass();
   private static final String BACKGROUND_ICON_CSS_STYLE_CLASS_IMPORT_MODE = BdIcon.DRAGDROP.getStyleClass();
   @InjectViewModel
   private BdDragDropViewModel viewModel;
   @FXML
   private VBox dragDropHeader;
   @FXML
   private TextFlow dragDropTooltip;
   @FXML
   private VBox dragDropContent;
   @FXML
   private BdIconView dragDropBackground;
   @FXML
   private HBox dragDropInfo;
   @FXML
   private BdText dragDropInfoLabel;
   @FXML
   private HBox dragDropImportFailure;
   @FXML
   private BdText dragDropImportFailureLabel;
   @FXML
   private StackPane dragDropStackPane;
   @FXML
   private AnchorPane dragDropFooter;
   @FXML
   private HBox dragDropAddFilesContainer;
   @FXML
   private BdText dragDropAddFilesText;
   private final ObjectProperty<BdDragDrop.BdDragDropMode> bdDragDropModeProperty = new SimpleObjectProperty<>(BdDragDrop.BdDragDropMode.UPLOAD);
   private final BooleanProperty addFilesFailedProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty hideFilesProperty = new SimpleBooleanProperty(false);
   private final ObjectProperty<FileChooserFactory> fileChooserFactoryObjectProperty = new SimpleObjectProperty<>();
   private final ObservableList<File> fileList = FXCollections.observableArrayList();
   private final BooleanProperty listEmptyProperty = new SimpleBooleanProperty(this.fileList.isEmpty());
   private BdDragDrop.BdDragDropTextProperties properties;

   public BdDragDrop() {
      this.loadFxml();
   }

   @FXML
   protected void initialize() {
      this.properties = this.viewModel.getPropertiesFactory().createTextProperties(BdDragDrop.BdDragDropTextProperties.class);
      this.fileChooserFactoryObjectProperty.setValue(FileChooserFactory.createFactory(false));
      this.fileList.addListener((javafx.collections.ListChangeListener<Object>) c -> this.listEmptyProperty.setValue(c.getList().isEmpty()));
      this.initTexts();
      this.configureFilesListener();
      this.configureDragDropEventHandling();
      this.bindLayoutToDragDropMode();
      this.bindLayout();
      this.registerAddFilesFailedProperty();
   }

   private void registerAddFilesFailedProperty() {
      this.addFilesFailedProperty.addListener((observable, oldValue, newValue) -> this.switchThisStyleClass(false));
   }

   private void bindLayout() {
      this.dragDropInfo.managedProperty().bind(this.dragDropInfo.visibleProperty());
      this.dragDropTooltip.managedProperty().bind(this.dragDropTooltip.visibleProperty());
      this.dragDropImportFailure.managedProperty().bind(this.dragDropImportFailure.visibleProperty());
      this.dragDropAddFilesContainer.managedProperty().bind(this.dragDropAddFilesContainer.visibleProperty());
      AnchorPane.setTopAnchor(this.dragDropStackPane, this.dragDropHeader.heightProperty().doubleValue() + 47.0);
      AnchorPane.setBottomAnchor(this.dragDropStackPane, this.dragDropFooter.heightProperty().doubleValue() + 47.0);
      this.dragDropHeader
         .heightProperty()
         .addListener((observable, oldValue, newValue) -> AnchorPane.setTopAnchor(this.dragDropStackPane, newValue.doubleValue() + 47.0));
      this.dragDropFooter
         .heightProperty()
         .addListener((observable, oldValue, newValue) -> AnchorPane.setBottomAnchor(this.dragDropStackPane, newValue.doubleValue() + 47.0));
   }

   private void bindLayoutToDragDropMode() {
      this.dragDropAddFilesContainer
         .visibleProperty()
         .bind(this.dragDropTooltip.visibleProperty().not().and(this.dragDropImportFailure.visibleProperty().not()));
      this.dragDropInfo.visibleProperty().bind(this.bdDragDropModeProperty.isEqualTo(BdDragDrop.BdDragDropMode.UPLOAD));
      this.dragDropImportFailure
         .visibleProperty()
         .bind(this.bdDragDropModeProperty.isEqualTo(BdDragDrop.BdDragDropMode.IMPORT).and(this.addFilesFailedProperty));
      this.dragDropTooltip
         .visibleProperty()
         .bind(
            this.bdDragDropModeProperty
               .isEqualTo(BdDragDrop.BdDragDropMode.UPLOAD)
               .or(this.listEmptyProperty.and(this.bdDragDropModeProperty.isEqualTo(BdDragDrop.BdDragDropMode.IMPORT)))
         );
      this.bdDragDropModeProperty.addListener((observable, oldValue, newValue) -> this.updateBackgroundIcon());
      this.updateBackgroundIcon();
   }

   private void updateBackgroundIcon() {
      if (this.bdDragDropModeProperty.getValue().equals(BdDragDrop.BdDragDropMode.IMPORT)) {
         this.dragDropBackground.getStyleClass().remove(BACKGROUND_ICON_CSS_STYLE_CLASS_UPLOAD_MODE);
         this.dragDropBackground.getStyleClass().add(BACKGROUND_ICON_CSS_STYLE_CLASS_IMPORT_MODE);
      } else {
         this.dragDropBackground.getStyleClass().remove(BACKGROUND_ICON_CSS_STYLE_CLASS_IMPORT_MODE);
         this.dragDropBackground.getStyleClass().add(BACKGROUND_ICON_CSS_STYLE_CLASS_UPLOAD_MODE);
      }
   }

   public ObjectProperty<BdDragDrop.BdDragDropMode> dragDropModeProperty() {
      return this.bdDragDropModeProperty;
   }

   public BooleanProperty addFilesFailedProperty() {
      return this.addFilesFailedProperty;
   }

   public BooleanProperty hideFilesProperty() {
      return this.hideFilesProperty;
   }

   public ObservableList<File> fileList() {
      return this.fileList;
   }

   public ObservableList<Node> getDroppedChildren() {
      return this.dragDropContent.getChildren();
   }

   public ObjectProperty<FileChooserFactory> fileChooserFactoryProperty() {
      return this.fileChooserFactoryObjectProperty;
   }

   private void configureDragDropEventHandling() {
      this.setOnDragOver(event -> {
         event.acceptTransferModes(TransferMode.ANY);
         event.consume();
      });
      this.setOnDragEntered(event -> {
         this.switchThisStyleClass(true);
         event.consume();
      });
      this.setOnDragExited(event -> {
         this.switchThisStyleClass(false);
         event.consume();
      });
      this.setOnDragDropped(event -> {
         Dragboard db = event.getDragboard();
         boolean success = false;
         if (db.hasFiles()) {
            this.fileList.setAll(db.getFiles());
            success = true;
         }

         event.setDropCompleted(success);
         event.consume();
      });
   }

   private void switchThisStyleClass(boolean isDragOperationActive) {
      this.getStyleClass().removeAll("dragdrop-border--normal", "dragdrop-border--active", "dragdrop-border--failure");
      String newStyleClass;
      if (isDragOperationActive) {
         newStyleClass = "dragdrop-border--active";
      } else if (this.addFilesFailedProperty.get()) {
         newStyleClass = "dragdrop-border--failure";
      } else {
         newStyleClass = "dragdrop-border--normal";
      }

      this.getStyleClass().add(newStyleClass);
   }

   private void configureFilesListener() {
      this.fileList.addListener((javafx.collections.ListChangeListener<Object>) c -> {
         this.dragDropContent.getChildren().clear();
         if (!c.getList().isEmpty() && Boolean.FALSE.equals(this.hideFilesProperty.get())) {
            this.dragDropBackground.opacityProperty().setValue(0);
            this.addFileCells();
         } else {
            this.dragDropBackground.opacityProperty().setValue(1);
         }
      });
   }

   private void addFileCells() {
      for (final File file : this.fileList) {
         try {
            BdFileCell fileCell = new BdFileCell(file.getName()) {
               @Override
               public void onDeleteIconClicked() {
                  BdDragDrop.this.fileList.remove(file);
               }
            };
            this.dragDropContent.getChildren().add(fileCell);
         } catch (IOException | NullPointerException e) {
            LOGGER.error("Problem adding the BdFileCell for the file {}", file);
         }
      }
   }

   public void updateDragDropChildren() {
      this.dragDropContent.getChildren().clear();
      if (!this.fileList.isEmpty() && Boolean.FALSE.equals(this.hideFilesProperty.get())) {
         this.dragDropBackground.opacityProperty().setValue(0);
         this.addFileCells();
      } else {
         this.dragDropBackground.opacityProperty().setValue(1);
      }
   }

   private void loadFxml() {
      FluentViewLoader.<BdDragDrop, BdDragDropViewModel>fxmlView(BdDragDrop.class).root(this).codeBehind(this).load();
   }

   private void initTexts() {
      this.dragDropTooltip
         .getChildren()
         .addAll(
            FancyTextHelper.createLinkedBundle(this.properties.dragDropText(), this.properties.dragDropFilesystem(), event -> this.openCustomFileChooser())
         );
      this.dragDropInfoLabel.textProperty().bind(this.properties.dragDropInfo());
      this.dragDropImportFailureLabel.textProperty().bind(this.properties.dragDropImportFailure());
      this.dragDropAddFilesText.textProperty().bind(this.properties.dragDropAddFiles());
      this.dragDropAddFilesContainer.setOnMouseClicked(e -> this.openCustomFileChooser());
   }

   private void openCustomFileChooser() {
      CustomFileChooser fileChooser = this.fileChooserFactoryObjectProperty.get().getFileChooserInstance();
      Scene scene = this.getScene();
      List<File> returnedFiles = fileChooser.showOpenMultipleDialog(scene != null ? scene.getWindow() : null);
      this.fileList.addAll(returnedFiles != null ? returnedFiles : Collections.emptyList());
   }

   public enum BdDragDropMode {
      IMPORT,
      UPLOAD;
   }

   @Bundle(tag = "diagnostic", prefix = "BdDragDrop")
   public interface BdDragDropTextProperties extends TextProperties {
      StringBinding dragDropText();

      StringBinding dragDropInfo();

      StringBinding dragDropFilesystem();

      StringBinding dragDropImportFailure();

      StringBinding dragDropAddFiles();
   }

   public static class BdFileCellFactory implements Callback<BdFileCellProperty, BdFileCell> {
      public BdFileCellProperty generateParam(File file) {
         BdFileCellProperty property = new BdFileCellProperty();
         property.fileNameProperty().setValue(file.getName());
         property.actionableIconVisibility().setValue(true);
         property.fileCellStateProperty().setValue(BdFileCellStatus.ONGOING);
         return property;
      }

      public BdFileCell call(final BdFileCellProperty param) {
         try {
            BdFileCell cell = new BdFileCell() {
               @Override
               public void onDeleteIconClicked() {
                  param.deleteButtonCommandProperty().get().execute();
               }
            };
            BdControlPropertyBinder.bind(cell, param);
            return cell;
         } catch (IOException e) {
            throw new LayerInstantiationException("A problem with the factory appears, the cell cannot be created.");
         }
      }
   }
}
