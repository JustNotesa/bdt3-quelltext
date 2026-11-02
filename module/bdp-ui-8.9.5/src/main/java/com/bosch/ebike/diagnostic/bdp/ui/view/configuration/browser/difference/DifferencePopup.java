package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.difference;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.bosch.ebike.diagnostic.bdp.ui.data.difference.DifferenceDecision;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.List;
import java.util.function.Consumer;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;

public class DifferencePopup extends BdViewPopup<DifferenceView, DifferenceViewModel, DifferenceDecision> {
   private static final PopupPriority popupPriority = PopupPriority.SHOW_DIFFERENCE;

   @Inject
   public DifferencePopup(
      @Assisted("ownDiff") List<DataComparer.BdDetailChanged<?>> ownDiff,
      @Assisted("newDiff") List<DataComparer.BdDetailChanged<?>> newDiff,
      @Assisted Consumer<DifferenceDecision> onClose,
      BdFluentViewLoader loader
   ) {
      super(onClose, popupPriority.getContext(), popupPriority.getPriority(), loader);
      this.getViewModel().ownChangesProperty().setAll(ownDiff);
      if (newDiff.isEmpty()) {
         this.showDeletedBySomeonElse();
      } else {
         this.getViewModel().newChangesProperty().setAll(newDiff);
      }
   }

   private void showDeletedBySomeonElse() {
      BdText deletedText = new BdText();
      deletedText.textProperty().bind(this.getView().getTexts().configWasDeleted());
      VBox deletedTextBox = new VBox();
      deletedTextBox.setAlignment(Pos.TOP_RIGHT);
      deletedTextBox.getStyleClass().add("bd-bike-transfer-view--config-changes-sub-content");
      deletedTextBox.getChildren().add(deletedText);
      this.getViewModel().setIsDeleteDifference(true);
      this.getView().getNewChangesBox().getChildren().add(deletedTextBox);
   }

   @Override
   protected void bindActions() {
      this.getView().getKeepOwnButton().setOnAction(ignore -> this.close(DifferenceDecision.KEEP_OWN));
      this.getView().getDiscardOwnButton().setOnAction(ignore -> this.close(DifferenceDecision.KEEP_NEW));
   }

   public interface Provider {
      DifferencePopup get(
         @Assisted("ownDiff") List<DataComparer.BdDetailChanged<?>> ownDiff,
         @Assisted("newDiff") List<DataComparer.BdDetailChanged<?>> newDiff,
         Consumer<DifferenceDecision> onClose
      );
   }
}
