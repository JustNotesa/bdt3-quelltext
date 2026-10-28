package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.notes;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepView;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class NotesStepView extends ProductionStepView<NotesStepViewModel> {
   @FXML
   private HBox boxNotesStep;
   @FXML
   private StackPane notesStepState;
   @FXML
   private BdLabelText txtNotes;
   @FXML
   private BdText txtNotesStepInstruction;

   @Override
   public void onFocussed() {
      this.txtNotes.requestFocus();
   }

   @Override
   protected void doInitialize() {
      ProductionStepProperty notesProperty = this.viewModel.getStepProperty();
      ReadOnlyObjectProperty<ProductionStepProperty.ProductionStepState> myStepStateProperty = notesProperty.stateProperty();
      this.bindProductionStepState(this.boxNotesStep, myStepStateProperty);
      this.bindProductionStepState(this.notesStepState, myStepStateProperty);
      this.bindProductionStepState(this.txtNotesStepInstruction, myStepStateProperty);
      this.setMouseFocusCatcher(this.boxNotesStep);
      this.txtNotes.textProperty().bindBidirectional(this.getViewModel().notesInputTextProperty());
      this.txtNotes.disableProperty().bind(this.getViewModel().inputDisabledProperty());
      this.txtNotesStepInstruction.textProperty().bind(notesProperty.instructionProperty());
      this.initKeyAndFocusHandling(this.txtNotes.getTextField(), ProductionStepProperty.ProductionStep.NOTES);
   }
}
