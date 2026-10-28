package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.conflict;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import javafx.beans.binding.When;
import javafx.fxml.FXML;

public class ConflictView extends BdView<ConflictViewModel> {
   @FXML
   private BdText txtHeader;
   @FXML
   private BdText txtDetails;
   @FXML
   private BdButton btnResolve;

   @Override
   protected void doInitialize() {
      this.txtHeader
         .textProperty()
         .bind(
            new When(this.getViewModel().bduUnconfiguredProperty())
               .then(this.viewModel.textProperties().titleUnconfiguredText())
               .otherwise(this.viewModel.textProperties().titleConflictText())
         );
      this.txtDetails.textProperty().bind(this.viewModel.descriptionTextProperty());
      this.viewModel.resolveButtonProperty().assign(this.btnResolve);
   }
}
