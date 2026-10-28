package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.difference;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.google.inject.Inject;
import javafx.beans.InvalidationListener;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;

public class DifferenceView extends BdView<DifferenceViewModel> {
   @FXML
   protected BdLabel titleText;
   @FXML
   protected BdLabel descriptionText;
   @FXML
   protected VBox ownChangesBox;
   @FXML
   protected VBox newChangesBox;
   @FXML
   protected BdText ownChangesTxt;
   @FXML
   protected BdText newChangesTxt;
   @FXML
   private BdButton keepOwnButton;
   @FXML
   private BdButton discardOwnButton;
   @Inject
   protected BdPropertiesFactory bdPropertiesFactory;
   private DifferenceView.ConfigurationChangedTexts texts;

   @Override
   protected void doInitialize() {
      this.texts = this.bdPropertiesFactory.create(DifferenceView.ConfigurationChangedTexts.class);
      this.titleText.textProperty().bind(this.texts.title());
      this.descriptionText.textProperty().bind(this.texts.description());
      this.ownChangesTxt.textProperty().bind(this.texts.ownChanges());
      this.newChangesTxt.textProperty().bind(this.texts.newChanges());
      StringBinding keepOwn = Bindings.when(this.viewModel.isDeleteDifferenceProperty()).then(this.texts.restore()).otherwise(this.texts.keepOwn());
      StringBinding discardOwn = Bindings.when(this.viewModel.isDeleteDifferenceProperty()).then(this.texts.delete()).otherwise(this.texts.discardOwn());
      this.keepOwnButton.labelTextProperty().bind(keepOwn);
      this.discardOwnButton.labelTextProperty().bind(discardOwn);
      this.getViewModel()
         .ownChangesProperty()
         .addListener(
            (InvalidationListener)c -> DataComparer.addChangeEntriesToParentBox(this.getViewModel().getOwnChanges(), this.ownChangesBox, Pos.TOP_LEFT)
         );
      this.getViewModel()
         .newChangesProperty()
         .addListener(
            (InvalidationListener)c -> DataComparer.addChangeEntriesToParentBox(this.getViewModel().getNewChanges(), this.newChangesBox, Pos.TOP_RIGHT)
         );
   }

   public VBox getNewChangesBox() {
      return this.newChangesBox;
   }

   public DifferenceView.ConfigurationChangedTexts getTexts() {
      return this.texts;
   }

   BdButton getKeepOwnButton() {
      return this.keepOwnButton;
   }

   BdButton getDiscardOwnButton() {
      return this.discardOwnButton;
   }

   @Bundle(tag = "diagnostic", prefix = "ConfigurationChanged")
   public interface ConfigurationChangedTexts extends TextProperties {
      StringBinding title();

      StringBinding description();

      StringBinding ownChanges();

      StringBinding newChanges();

      StringBinding keepOwn();

      StringBinding discardOwn();

      StringBinding delete();

      StringBinding restore();

      StringBinding configWasDeleted();
   }
}
