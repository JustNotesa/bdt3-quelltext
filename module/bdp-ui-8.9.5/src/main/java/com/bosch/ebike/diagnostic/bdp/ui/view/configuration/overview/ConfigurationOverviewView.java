package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLayout.Frequency;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar.ActionBarControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar.ActionBarView;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.tileoverview.TileOverviewView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.tileoverview.TileOverviewViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class ConfigurationOverviewView extends BdModuleView<ConfigurationOverviewViewModel> {
   public static final String CONFIGURATION_OVERVIEW_VIEW = "configurationOverviewView";
   public static final String TILE_OVERVIEW_VIEW_PARENT = "tileOverviewViewParent";
   public static final String ACTION_BAR_BOX = "actionBarBox";
   public static final String BD_FXML_VIEW_LOADER = "bdFxmlViewLoader";
   public static final String BTN_CLOSE = "btnClose";
   public static final String BTN_SAVE = "btnSave";
   public static final String BTN_LOAD_FROM_BIKE = "btnLoadFromBike";
   public static final String BTN_DUPLICATE = "btnDuplicate";
   public static final String BTN_TRANSFER_TO_BIKE = "btnTransferToBike";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String BTN_OK = "btnOk";
   @FXML
   private BdScrollPane tileOverviewViewParent;
   @FXML
   private VBox actionBarBox;
   @Inject
   private BdFluentViewLoader bdFxmlViewLoader;

   @Override
   protected void doInitialize() {
      ViewTuple<ActionBarView, ActionBarControl> actionBarViewTuple = this.bdFxmlViewLoader
         .load(ActionBarView.class, this.getViewModel().getActionBarControl());
      BdButton btnClose = new BdButton();
      btnClose.setId("btnClose");
      btnClose.setIcon(BdIcon.CLOSE);
      btnClose.setType(ButtonType.TERTIARY);
      btnClose.setOnAction(e -> this.viewModel.closeCommand().ifPresent(Runnable::run));
      btnClose.setBackgroundType(BdBackgroundType.SECONDARY);
      BdButton btnSave = new BdButton();
      btnSave.setId("btnSave");
      btnSave.setIcon(BdIcon.SAVE);
      btnSave.setType(ButtonType.TERTIARY);
      this.viewModel.getSaveButtonProperty().assign(btnSave);
      BdButton btnLoadFromBike = new BdButton();
      btnLoadFromBike.setId("btnLoadFromBike");
      btnLoadFromBike.setIcon(BdIcon.BICYCLE_E_ARROWS_AWAY);
      btnLoadFromBike.setType(ButtonType.TERTIARY);
      this.viewModel.getLoadFromBikeButtonProperty().assign(btnLoadFromBike);
      BdButton btnDuplicate = new BdButton();
      btnDuplicate.setId("btnDuplicate");
      btnDuplicate.setIcon(BdIcon.DOCUMENT_COPY);
      btnDuplicate.setType(ButtonType.TERTIARY);
      this.viewModel.getDuplicateButtonProperty().assign(btnDuplicate);
      BdButton btnTransferToBike = new BdButton();
      btnTransferToBike.setId("btnTransferToBike");
      btnTransferToBike.setIcon(BdIcon.BICYCLE_E_ARROWS_TOWARDS);
      btnTransferToBike.setType(ButtonType.TERTIARY);
      this.viewModel.getTransferToBikeButtonProperty().assign(btnTransferToBike);
      BdButton btnCancel = new BdButton();
      btnCancel.setId("btnCancel");
      btnCancel.setIcon(BdIcon.ABORT_FRAME);
      btnCancel.setType(ButtonType.TERTIARY);
      this.viewModel.getCancelButton().assign(btnCancel);
      this.actionBarBox.getChildren().clear();
      actionBarViewTuple.getViewModel().addAllCollapsibleChildren(btnSave, btnLoadFromBike, btnDuplicate, btnTransferToBike, btnCancel);
      actionBarViewTuple.getViewModel().setServiceIntervalManagedAndVisible(false);
      this.actionBarBox.getChildren().addAll(btnClose, actionBarViewTuple.getView());
      ViewTuple<TileOverviewView, TileOverviewViewModel> tileOverviewTuple = this.bdFxmlViewLoader.load(TileOverviewView.class);
      this.tileOverviewViewParent.contentProperty().set(tileOverviewTuple.getView());
      this.viewModel.setTileViewModel(tileOverviewTuple.getViewModel());
      this.viewModel.getOnLoadActions().add(() -> this.tileOverviewViewParent.setVvalue(0.0));
      this.tileOverviewViewParent.addPostLayoutAction(() -> this.tileOverviewViewParent.setVvalue(0.0), Frequency.ONCE);
   }
}
