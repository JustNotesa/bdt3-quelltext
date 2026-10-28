package com.bosch.ebike.diagnostic.bdp.ui.view.confirmation;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.textflow.BdTextFlow;
import com.bosch.ebike.diagnostic.base.ui.style.font.BdFontI18n;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import org.jetbrains.annotations.NotNull;

public class ConfirmationView extends BdView<ConfirmationViewModel> {
   public static final String CONFIRMATION_VIEW = "confirmationView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_MAIN = "txtMain";
   public static final String CHB_DONT_ASK_AGAIN = "chbDontAskAgain";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String BTN_YES = "btnYes";
   @FXML
   protected BdLabel txtTitle;
   @FXML
   protected BdTextFlow txtMain;
   @FXML
   protected BdCheckbox chbDontAskAgain;
   @FXML
   protected BdButton btnCancel;
   @FXML
   protected BdButton btnYes;

   @Override
   protected void doInitialize() {
      BdText t1 = this.getText();
      t1.textProperty().bind(this.getViewModel().confirmationTexts.mainText());
      BdText t2 = this.getText();
      t2.textProperty().bind(Bindings.createStringBinding(() -> " " + this.getViewModel().getLocalizedType(), this.getViewModel().localizedTypeProperty()));
      BdText t3 = this.getText();
      t3.textProperty()
         .bind(Bindings.createStringBinding(() -> " \"" + this.getViewModel().getLocalizedName() + "\" ", this.getViewModel().localizedNameProperty()));
      t3.getStyleClass().add("bd-font-style--italic");
      this.txtTitle.textProperty().bind(this.getViewModel().getConfirmationTexts().titleText());
      this.txtMain.getChildren().setAll(t1, t2, t3);
      this.chbDontAskAgain.labelTextProperty().bind(this.getViewModel().getConfirmationTexts().dontAskAgain());
      this.chbDontAskAgain.selectedProperty().bindBidirectional(this.getViewModel().dontAskAgainProperty());
      this.btnCancel.labelTextProperty().bind(this.getViewModel().getConfirmationTexts().cancel());
      this.btnYes.labelTextProperty().bind(this.getViewModel().getConfirmationTexts().yes());
   }

   @NotNull
   private BdText getText() {
      BdText result = new BdText();
      result.getStyleClass().setAll("bd-font-size--16", BdFontI18n.getStyleClass());
      return result;
   }

   BdButton getBtnCancel() {
      return this.btnCancel;
   }

   BdButton getBtnYes() {
      return this.btnYes;
   }
}
