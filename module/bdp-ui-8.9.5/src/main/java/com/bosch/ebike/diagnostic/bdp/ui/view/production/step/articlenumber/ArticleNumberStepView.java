package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.articlenumber;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.editabledropdown.EditableDropdown;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepView;
import javafx.beans.property.ObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class ArticleNumberStepView extends ProductionStepView<ArticleNumberStepViewModel> {
   @FXML
   private HBox boxArticleNumberStep;
   @FXML
   private StackPane articleNumberStepState;
   @FXML
   private EditableDropdown drpArticleNumber;
   @FXML
   private BdText txtArticleNumberStepInstruction;

   @Override
   protected void doInitialize() {
      ProductionStepProperty articleNumberProperties = this.viewModel.getStepProperty();
      ObjectProperty<ProductionStepProperty.ProductionStepState> stepStateProperty = articleNumberProperties.stateProperty();
      this.bindProductionStepState(this.boxArticleNumberStep, stepStateProperty);
      this.bindProductionStepState(this.articleNumberStepState, stepStateProperty);
      this.bindProductionStepState(this.txtArticleNumberStepInstruction, stepStateProperty);
      this.initKeyAndFocusHandling(this.boxArticleNumberStep, ProductionStepProperty.ProductionStep.ARTICLE_NUMBER);
      this.boxArticleNumberStep.addEventFilter(MouseEvent.MOUSE_PRESSED, event -> {
         this.viewModel.getOwner().requestEnterStep(this.viewModel.getStepProperty().getStep());
         this.drpArticleNumber.requestFocus();
      });
      this.txtArticleNumberStepInstruction.textProperty().bind(articleNumberProperties.instructionProperty());
      this.drpArticleNumber.setLabelTextProperty(this.viewModel.getArticleNumberValueProperty());
      ListenerHandle.<String>createReadableFor(
            this.viewModel.articleNumbersList(), () -> this.drpArticleNumber.getItems().setAll(this.viewModel.articleNumbersList())
         )
         .readAndSubscribe();
   }

   @Override
   public void onFocussed() {
      this.drpArticleNumber.requestFocus();
   }
}
