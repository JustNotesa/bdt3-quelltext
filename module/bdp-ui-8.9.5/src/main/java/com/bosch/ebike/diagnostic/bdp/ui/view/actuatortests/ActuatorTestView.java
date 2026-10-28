package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.textarea.BdTextArea;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTableView;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTableViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.Objects;
import javafx.beans.value.ChangeListener;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

public class ActuatorTestView extends BdView<ActuatorTestViewModel> {
   public static final String ACTUATOR_TEST_VIEW = "actuatorTestView";
   public static final String BTN_CLOSE = "btnClose";
   public static final String TXT_TITLE = "txtTitle";
   public static final String IMG_VIEW_IMAGE = "imgViewImage";
   public static final String TXT_SUB_TITLE = "txtSubtitle";
   public static final String TXT_DESCRIPTION = "txtDescription";
   public static final String BTN_TEST = "btnTest";
   public static final String LST_ADDITIONAL_CONTENT = "lstAdditionalContent";
   public static final String LST_TABLE = "lstTable";
   public static final String TXT_NOTE_TITLE = "txtNoteTitle";
   public static final String TXT_NOTE = "txtNote";
   public static final String BD_FXML_VIEW_LOADER = "bdFxmlViewLoader";
   public static final String SHARED_PROPERTIES = "sharedProperties";
   @FXML
   private BdButton btnClose;
   @FXML
   private BdLabel txtTitle;
   @FXML
   private ImageView imgViewImage;
   @FXML
   private BdLabel txtSubtitle;
   @FXML
   private BdLabel txtDescription;
   @FXML
   private BdButton btnTest;
   @FXML
   private VBox lstAdditionalContent;
   @FXML
   private VBox lstTable;
   @FXML
   private BdLabel txtNoteTitle;
   @FXML
   private BdTextArea txtNote;
   @Inject
   private BdFluentViewLoader bdFxmlViewLoader;
   @Inject
   private UIExecutor uiExecutor;

   @Override
   protected void doInitialize() {
      this.initCloseButton();
      this.initTestButton();
      this.initTable();
      this.initTextElements();
      this.initImage();
      this.initAdditionalContentBetweenBtnTestAndTable();
   }

   private void initImage() {
      this.imgViewImage.setImage(this.viewModel.image());
   }

   private void initTextElements() {
      this.txtTitle.textProperty().bind(this.viewModel.title());
      this.txtSubtitle.textProperty().bind(this.viewModel.subtitle());
      this.txtDescription.textProperty().bind(this.viewModel.description());
      this.txtNoteTitle.textProperty().bind(this.viewModel.noteTitle());
      this.viewModel.note().assign(this.txtNote);
      this.txtNote.setFocusTraversable(false);
   }

   private void initTable() {
      ViewTuple<ActuatorTableView, ActuatorTableViewModel> tuple = this.bdFxmlViewLoader
         .load(ActuatorTableView.class, this.viewModel.getActuatorTableViewModel());
      this.lstTable.getChildren().add(tuple.getView());
   }

   private void initTestButton() {
      BdButtonProperty btnTestProperty = new BdButtonProperty();
      btnTestProperty.assign(this.btnTest);
      btnTestProperty.typeProperty().setValue(ButtonType.PRIMARY);
      btnTestProperty.labelTextProperty().bind(this.viewModel.testButtonText());
      btnTestProperty.iconProperty().setValue(BdIcon.START_PLAY_FRAME);
      btnTestProperty.setOnAction(event -> this.viewModel.onTest());
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.startStopTestButtonDisabledProperty(),
            newValue -> this.uiExecutor.execute(() -> this.onButtonDisablePropertyChange(btnTestProperty, newValue))
         )
         .readAndSubscribe();
      this.viewModel.testButtonIcon().addListener((obs, oldVal, newVal) -> btnTestProperty.iconProperty().set(BdIcon.valueOf(newVal)));
      this.btnTest.setFocusTraversable(false);
   }

   private void onButtonDisablePropertyChange(BdButtonProperty btnTestProperty, Boolean newValue) {
      if (Boolean.TRUE.equals(newValue)) {
         btnTestProperty.deactivationTextProperty().bind(this.viewModel.tooltipDisabledStartTestButton());
      } else {
         btnTestProperty.deactivationTextProperty().unbind();
         btnTestProperty.setDeactivationText(null);
      }
   }

   private void initCloseButton() {
      BdButtonProperty btnCloseProperty = new BdButtonProperty();
      btnCloseProperty.assign(this.btnClose);
      btnCloseProperty.iconProperty().setValue(BdIcon.CLOSE);
      btnCloseProperty.setOnAction(event -> this.viewModel.onClose());
      this.btnClose.setFocusTraversable(false);
   }

   private void initAdditionalContentBetweenBtnTestAndTable() {
      this.lstAdditionalContent.managedProperty().bind(this.lstAdditionalContent.visibleProperty());
      ChangeListener<Node> changeListener = (observable, oldValue, newValue) -> {
         this.lstAdditionalContent.getChildren().clear();
         if (Objects.isNull(newValue)) {
            this.lstAdditionalContent.setVisible(false);
         } else {
            this.lstAdditionalContent.getChildren().add(newValue);
            this.lstAdditionalContent.setVisible(true);
         }
      };
      this.viewModel.nodeBetweenTestButtonAndTable().addListener(changeListener);
      changeListener.changed(null, null, this.viewModel.nodeBetweenTestButtonAndTable().get());
   }
}
