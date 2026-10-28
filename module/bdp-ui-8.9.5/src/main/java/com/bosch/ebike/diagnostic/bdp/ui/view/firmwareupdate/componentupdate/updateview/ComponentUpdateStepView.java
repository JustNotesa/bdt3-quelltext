package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBar;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.componentupdatestatus.ComponentUpdateStatusTilesView;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.componentupdatestatus.ComponentUpdateStatusTilesViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.function.BiConsumer;
import javafx.beans.binding.StringExpression;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import kotlin.Pair;

public class ComponentUpdateStepView extends BdView<ComponentUpdateStepViewModel> {
   public static final PseudoClass INFO_PSEUDO_CLASS = PseudoClass.getPseudoClass("INFO");
   public static final PseudoClass ERROR_PSEUDO_CLASS = PseudoClass.getPseudoClass("ERROR");
   public static final String COMPONENT_UPDATE_STEP_VIEW = "componentUpdateStepView";
   public static final String ICON_STATUS = "iconStatus";
   public static final String LBL_STATUS = "lblStatus";
   public static final String PROGRESS_BAR = "progressBar";
   public static final String BTN_CLOSE = "btnClose";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String CO_CALLOUT = "callout";
   @FXML
   BdProgressBar progressBar;
   @FXML
   StackPane componentUpdateStatusTilesPane;
   @FXML
   HBox panShortenedFlashing;
   @FXML
   BdLabel lblShortenedFlashing;
   @FXML
   StackPane statusPane;
   @FXML
   BdIconView iconStatus;
   @FXML
   BdLabel lblStatus;
   @FXML
   BdCallout callout;
   @FXML
   BdButton btnClose;
   @FXML
   BdButton btnCancel;
   @Inject
   BdFluentViewLoader fxmlViewLoader;

   @Override
   protected void doInitialize() {
      this.bindControlProperties();
      this.manageStatusHints();
      this.addComponentUpdateStatusTiles();
      this.manageVisibilityForCloseButton();
      this.manageShortenedFlashing();
   }

   void bindControlProperties() {
      this.viewModel.progressBarProperty().assign(this.progressBar);
      BiConsumer<Pair<ComponentUpdateStepViewModel.StatusCategory, StringExpression>, Pair<ComponentUpdateStepViewModel.StatusCategory, StringExpression>> onStatusMessageChange = (prev, curr) -> {
         if (prev != null) {
            this.iconStatus.pseudoClassStateChanged(PseudoClass.getPseudoClass(prev.getFirst().name()), false);
         }

         if (curr != null) {
            this.iconStatus.pseudoClassStateChanged(PseudoClass.getPseudoClass(curr.getFirst().name()), true);
            this.lblStatus.textProperty().bind(curr.getSecond());
         } else {
            this.lblStatus.textProperty().unbind();
            this.lblStatus.textProperty().set(null);
         }
      };
      ListenerHandle.createFor(this.viewModel.statusMessageProperty(), onStatusMessageChange).subscribe();
      onStatusMessageChange.accept(null, this.viewModel.statusMessageProperty().get());
      this.viewModel.calloutProperty().assign(this.callout);
      this.viewModel.closeButtonProperty().assign(this.btnClose);
      this.viewModel.cancelButtonProperty().assign(this.btnCancel);
   }

   void manageStatusHints() {
      this.statusPane.visibleProperty().bind(this.lblStatus.textProperty().isNotEmpty());
      this.statusPane.managedProperty().bind(this.statusPane.visibleProperty());
   }

   void addComponentUpdateStatusTiles() {
      ViewTuple<ComponentUpdateStatusTilesView, ComponentUpdateStatusTilesViewModel> componentUpdateStatusTilesViewTuple = this.fxmlViewLoader
         .load(ComponentUpdateStatusTilesView.class, this.viewModel.getComponentUpdateStatusTilesViewModel());
      componentUpdateStatusTilesViewTuple.getView().maxHeight(Double.NEGATIVE_INFINITY);
      this.componentUpdateStatusTilesPane.getChildren().add(componentUpdateStatusTilesViewTuple.getView());
      this.componentUpdateStatusTilesPane.setMaxWidth(Double.NEGATIVE_INFINITY);
   }

   private void manageShortenedFlashing() {
      this.componentUpdateStatusTilesPane.visibleProperty().bind(this.viewModel.shortenedFlashingProperty().not());
      this.componentUpdateStatusTilesPane.managedProperty().bind(this.componentUpdateStatusTilesPane.visibleProperty());
      this.panShortenedFlashing.visibleProperty().bind(this.viewModel.shortenedFlashingProperty());
      this.panShortenedFlashing.managedProperty().bind(this.panShortenedFlashing.visibleProperty());
      this.lblShortenedFlashing.textProperty().bind(this.viewModel.shortenedFlashingTextProperty());
   }

   void manageVisibilityForCloseButton() {
      this.btnClose.visibleProperty().addListener((obj, oldValue, newValue) -> {
         if (Boolean.FALSE.equals(oldValue) && Boolean.TRUE.equals(newValue)) {
            this.btnClose.requestFocus();
         }
      });
   }

   public BdButton getCloseButton() {
      return this.btnClose;
   }
}
