package com.bosch.ebike.diagnostic.base.ui.control.filecell;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import java.io.IOException;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BdFileCell extends VBox {
   public static final String TXT_FILE_NAME = "txtFileName";
   public static final String TXT_FILE_STATUS = "txtFileStatus";
   public static final String PRG_PARENT = "prgParent";
   public static final String ICO_DELETE = "icoDelete";
   public static final String ICO_ERROR = "icoError";
   public static final String ICO_CANCEL = "icoCancel";
   public static final String ICO_RETRY = "icoRetry";
   public static final String PRG_FILE = "prgFile";
   public static final String FILE_DETAILS_CONTAINER = "fileDetailsContainer";
   public static final Logger LOGGER = LoggerFactory.getLogger(BdFileCell.class);
   @FXML
   private BdText txtFileName;
   @FXML
   private BdText txtFileStatus;
   @FXML
   private HBox progressParent;
   @FXML
   private BdIconView icoDelete;
   @FXML
   private BdIconView icoError;
   @FXML
   private BdIconView icoCancel;
   @FXML
   private BdIconView icoRetry;
   @FXML
   private ProgressBar prgFile;
   @FXML
   private AnchorPane fileDetailsContainer;
   private StringProperty fileNameProperty = new SimpleStringProperty();
   private StringProperty stateTextProperty = new SimpleStringProperty();
   private BooleanProperty actionableIconVisibility = new SimpleBooleanProperty();
   private BooleanProperty errorOccurredProperty = new SimpleBooleanProperty();
   private ObjectProperty<BdFileCell.BdFileCellStatus> fileCellStateProperty = new SimpleObjectProperty<>(BdFileCell.BdFileCellStatus.PASSIVE);

   public BdFileCell() throws IOException {
      this.loadFxml();
      this.bindLayout();
   }

   public BdFileCell(String filename) throws IOException {
      this.loadFxml();
      this.fileNameProperty.setValue(filename);
      this.bindLayout();
   }

   private void bindLayout() {
      this.txtFileName.textProperty().bind(this.fileNameProperty);
      this.txtFileStatus.textProperty().bind(this.stateTextProperty);
      this.icoDelete.setOnMouseClicked(event -> this.onDeleteIconClicked());
      this.icoRetry.setOnMouseClicked(event -> this.onRetryIconClicked());
      this.icoCancel.setOnMouseClicked(event -> this.onCancelIconClicked());
      this.prgFile.widthProperty().addListener((observable, oldValue, newValue) -> {
         this.fileDetailsContainer.minWidthProperty().setValue(newValue);
         this.fileDetailsContainer.maxWidthProperty().setValue(newValue);
      });
      this.icoRetry.managedProperty().bind(this.icoRetry.visibleProperty());
      this.icoDelete.managedProperty().bind(this.icoDelete.visibleProperty());
      this.icoCancel.managedProperty().bind(this.icoCancel.visibleProperty());
      this.icoError.managedProperty().bind(this.icoError.visibleProperty());
      this.icoDelete.visibleProperty().bind(this.actionableIconVisibility.and(this.fileCellStateProperty.isEqualTo(BdFileCell.BdFileCellStatus.PASSIVE)));
      this.icoCancel
         .visibleProperty()
         .bind(
            this.actionableIconVisibility
               .and(
                  this.fileCellStateProperty
                     .isEqualTo(BdFileCell.BdFileCellStatus.ONGOING)
                     .or(this.fileCellStateProperty.isEqualTo(BdFileCell.BdFileCellStatus.COMPLETE))
               )
         );
      this.icoRetry.visibleProperty().bind(this.actionableIconVisibility.and(this.fileCellStateProperty.isEqualTo(BdFileCell.BdFileCellStatus.READY)));
      this.icoError.visibleProperty().bind(this.fileCellStateProperty.isEqualTo(BdFileCell.BdFileCellStatus.ERRONEOUS));
      this.errorOccurredProperty.addListener((observable, oldValue, newValue) -> {
         if (Boolean.TRUE.equals(newValue)) {
            this.fileCellStateProperty.setValue(BdFileCell.BdFileCellStatus.ERRONEOUS);
         } else {
            this.fileCellStateProperty.setValue(BdFileCell.BdFileCellStatus.PASSIVE);
         }
      });
      this.fileCellStateProperty.addListener((observable, oldValue, newValue) -> {
         switch (newValue) {
            case PASSIVE:
            case ONGOING:
            case READY:
               this.prgFile.getStyleClass().setAll("progress-bar");
               this.txtFileStatus.getStyleClass().setAll("bd-fill--black");
               break;
            case COMPLETE:
               this.prgFile.getStyleClass().setAll("progress-bar");
               this.txtFileStatus.getStyleClass().setAll("bd-fill--ok");
               break;
            case ERRONEOUS:
               this.prgFile.getStyleClass().setAll("progress-bar-error");
               this.txtFileStatus.getStyleClass().setAll("bd-fill--error");
         }
      });
      this.prgFile.prefWidthProperty().bind(this.progressParent.widthProperty().add(-20));
      this.actionableIconVisibility.setValue(true);
   }

   public BooleanProperty actionableIconVisibility() {
      return this.actionableIconVisibility;
   }

   public DoubleProperty progressProperty() {
      return this.prgFile.progressProperty();
   }

   public BooleanProperty errorOccurredProperty() {
      return this.errorOccurredProperty;
   }

   public ObjectProperty<BdFileCell.BdFileCellStatus> fileCellStateProperty() {
      return this.fileCellStateProperty;
   }

   public StringProperty fileStateLabelProperty() {
      return this.stateTextProperty;
   }

   public StringProperty fileNameProperty() {
      return this.fileNameProperty;
   }

   public void onDeleteIconClicked() {
      throw new UnsupportedOperationException();
   }

   public void onRetryIconClicked() {
      throw new UnsupportedOperationException();
   }

   public void onCancelIconClicked() {
      throw new UnsupportedOperationException();
   }

   private void loadFxml() throws IOException {
      FXMLLoader fxmlLoader = new FXMLLoader(BdFileCell.class.getResource("BdFileCell.fxml"));
      fxmlLoader.setRoot(this);
      fxmlLoader.setController(this);
      fxmlLoader.load();
   }

   public enum BdFileCellStatus {
      PASSIVE,
      ONGOING,
      ERRONEOUS,
      COMPLETE,
      READY;
   }
}
