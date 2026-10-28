package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.base;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.progresscircle.BdProgressCircle;
import com.bosch.ebike.diagnostic.base.ui.control.progresscircle.BdProgressCircle.State;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class FunctionResetViewBase<T extends FunctionResetViewModelBase> extends BdView<T> {
   public static final String ICO_CANCEL = "icoCancel";
   public static final String TXT_HEADING = "txtHeading";
   public static final String PRG_CIRCLE = "prgCircle";
   public static final String RESET_TITLE_SCREEN = "resetTitleScreen";
   public static final String ICO_STATUS = "icoStatus";
   public static final String TXT_STATUS = "txtStatus";
   public static final String BTN_CLOSE = "btnClose";
   public static final String BTN_START = "btnStart";
   public static final String BTN_CLOSE_ON_ERROR = "btnCloseOnError";
   public static final String ERROR_STATE_BUTTON_BOX = "errorStateButtonBox";
   public static final String TXT_TITLE_SCREEN_HEADER = "txtTitleScreenHeader";
   public static final String CHB_CONFIRMATION = "chbConfirmation";
   @FXML
   protected BdIconView icoCancel;
   @FXML
   protected BdIconView icoHeading;
   @FXML
   protected BdText txtHeading;
   @FXML
   protected BdProgressCircle prgCircle;
   @FXML
   protected VBox resetTitleScreen;
   @FXML
   protected BdIconView icoStatus;
   @FXML
   protected BdText txtStatus;
   @FXML
   protected BdButton btnClose;
   @FXML
   protected BdButton btnStart;
   @FXML
   protected BdButton btnCloseOnError;
   @FXML
   protected HBox errorStateButtonBox;
   @FXML
   protected BdText txtTitleScreenHeader;
   @FXML
   protected BdText txtTitleSubScreenHeader;
   @FXML
   protected BdIconView icoTitleScreen;
   @FXML
   protected BdCheckbox chbConfirmation;

   @Override
   protected void doInitialize() {
      this.initProgressCircle();
      this.initStatusIcon();
      this.initStatusText();
      this.initButtons();
      this.initConfirmationCheckbox();
      this.errorStateButtonBox.visibleProperty().bind(this.viewModel.getRetryButtonsVisible());
      this.resetTitleScreen.visibleProperty().bind(this.viewModel.resetTitleScreenProperty());
      this.icoCancel.visibleProperty().bind(this.viewModel.cancelIconVisibleProperty());
      this.icoCancel.setOnMouseClicked(event -> this.getViewModel().onCloseHandlerProperty().get().run());
      this.icoCancel.setCursor(Cursor.HAND);
   }

   private void initProgressCircle() {
      this.prgCircle.stateProperty().bind(this.viewModel.stateProperty());
      this.prgCircle.progressProperty().bind(this.viewModel.progressProperty());
      this.prgCircle.visibleProperty().bind(this.viewModel.progressbarVisibleProperty());
   }

   private void initStatusIcon() {
      this.viewModel.statusIconProperty().addListener((obj, old, styleClass) -> {
         if (null != old) {
            this.icoStatus.setIcon(null);
            this.icoStatus.getStyleClass().remove(old);
         }

         if (null != styleClass) {
            this.icoStatus.getStyleClass().add(styleClass);
         }

         this.updateStatusIcons();
      });
      this.updateStatusIcons();
      this.icoStatus.visibleProperty().bind(this.viewModel.statusIconTextVisibleProperty());
   }

   private void initStatusText() {
      this.txtStatus.textProperty().bind(this.viewModel.statusTextProperty());
      this.txtStatus.visibleProperty().bind(this.viewModel.statusIconTextVisibleProperty());
      this.txtStatus.textProperty().addListener((obj, old, text) -> this.updateStatusIcons());
   }

   private void initButtons() {
      this.initStartButton();
      this.initCloseButtons();
   }

   private void initCloseButtons() {
      this.btnCloseOnError.focusTraversableProperty().setValue(false);
      this.btnCloseOnError.labelTextProperty().bind(this.viewModel.getFunctionResetTexts().btnAbort());
      this.btnCloseOnError.setOnAction(event -> this.getViewModel().onCloseHandlerProperty().get().run());
      this.btnClose.visibleProperty().bind(this.viewModel.closeButtonVisibleProperty());
      this.btnClose.managedProperty().bind(this.viewModel.closeButtonVisibleProperty());
      this.btnClose.labelTextProperty().bind(this.viewModel.getFunctionResetTexts().btnCloseWindow());
      this.btnClose.setOnAction(event -> this.getViewModel().onCloseHandlerProperty().get().run());
   }

   private void initStartButton() {
      this.viewModel.startButtonProperty().assign(this.btnStart);
      this.btnStart.focusTraversableProperty().setValue(false);
   }

   private void initConfirmationCheckbox() {
      this.viewModel.confirmationCheckboxProperty().assign(this.chbConfirmation);
   }

   private void updateStatusIcons() {
      switch ((State)this.viewModel.stateProperty().get()) {
         case PASSIVE:
         case ACTIVE:
            this.icoStatus.fillProperty().set(BdColor.YELLOW.get());
            break;
         case COMPLETE:
            this.icoStatus.fillProperty().set(BdColor.LIGHT_GREEN.get());
            break;
         case LOW_BBP_CHARGE:
         case LOW_BRC_CHARGE:
         case ERRONEOUS:
            this.icoStatus.fillProperty().set(BdColor.RED.get());
      }
   }
}
