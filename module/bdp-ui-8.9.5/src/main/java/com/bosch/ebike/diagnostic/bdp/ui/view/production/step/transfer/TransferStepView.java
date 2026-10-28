package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.transfer;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.WeakReadableListenerConsumer;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepView;
import java.util.function.Consumer;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TransferStepView extends ProductionStepView<TransferStepViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(TransferStepView.class);
   @FXML
   private HBox boxTransferStep;
   @FXML
   private StackPane transferStepState;
   @FXML
   private BdButton btnTransfer;
   @FXML
   private BdText txtTransferStepInstruction;
   private final Consumer<Boolean> transferDisabledListener = disabled -> {
      this.btnTransfer.pseudoClassStateChanged(PseudoClass.getPseudoClass("disabled"), disabled);
      LOGGER.info("Transfer button disabled: {}", disabled);
   };

   @Override
   protected void doInitialize() {
      ProductionStepProperty transferProperty = this.viewModel.getStepProperty();
      ReadOnlyObjectProperty<ProductionStepProperty.ProductionStepState> stepStateProperty = transferProperty.stateProperty();
      this.bindProductionStepState(this.boxTransferStep, stepStateProperty);
      this.bindProductionStepState(this.transferStepState, stepStateProperty);
      this.bindProductionStepState(this.txtTransferStepInstruction, stepStateProperty);
      this.btnTransfer.labelTextProperty().bind(transferProperty.nameProperty());
      this.txtTransferStepInstruction.textProperty().bind(transferProperty.instructionProperty());
      ListenerHandle.createReadableFor(this.getViewModel().transferDisabledProperty(), new WeakReadableListenerConsumer<>(this.transferDisabledListener))
         .readAndSubscribe();
      this.btnTransfer.setOnAction(event -> this.transferTrigger());
      this.btnTransfer.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
         if (KeyCode.ENTER.equals(event.getCode())) {
            event.consume();
         }
      });
      this.initKeyAndFocusHandling(this.btnTransfer, ProductionStepProperty.ProductionStep.TRANSFER);
   }

   @Override
   public void onFocussed() {
      this.btnTransfer.requestFocus();
   }

   public void transferTrigger() {
      this.getViewModel().startTransferIfEnabled();
   }
}
