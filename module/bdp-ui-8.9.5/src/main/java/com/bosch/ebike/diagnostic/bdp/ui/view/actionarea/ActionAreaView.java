package com.bosch.ebike.diagnostic.bdp.ui.view.actionarea;

import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.base.ui.property.ActionTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actionarea.tile.ActionTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.actionarea.tile.ActionTileViewModel;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.FxmlView;
import de.saxsys.mvvmfx.InjectViewModel;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.ArrayList;
import java.util.List;
import javafx.application.Platform;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ActionAreaView implements FxmlView<ActionAreaViewModel> {
   @InjectViewModel
   protected ActionAreaViewModel viewModel;
   private static final Logger logger = LoggerFactory.getLogger(ActionAreaView.class);
   private List<HBox> actionTiles = new ArrayList<>();
   @FXML
   private VBox actionContent;
   @FXML
   private BdScrollPane actionScrollPane;
   public static final String ACTION_TILE_PREFIX = "actiontile-";

   @FXML
   protected void initialize() {
      this.actionContent.prefWidthProperty().bind(this.actionScrollPane.widthProperty());
      this.redraw();
      // Bytecode: ObservableList.addListener(ListChangeListener)
      this.viewModel.actionTileProperties().addListener((ListChangeListener<ActionTileProperty>) c -> {
         logger.debug("action tile properties have changed");
         if (Platform.isFxApplicationThread()) {
            this.redraw();
         } else {
            Platform.runLater(this::redraw);
         }
      });
   }

   private void redraw() {
      this.actionTiles.clear();
      this.actionContent.getChildren().clear();
      this.viewModel.actionTileProperties().forEach(action -> {
         this.actionScrollPane.setVisible(true);
         HBox actionTile = createActionTile(action);
         this.actionContent.getChildren().add(actionTile);
      });
   }

   private static HBox createActionTile(ActionTileProperty action) {
      String title = action.labelTextProperty().get();
      logger.debug("creating action tile for {}", title);
      ViewTuple<ActionTileView, ActionTileViewModel> viewTuple = FluentViewLoader.<ActionTileView, ActionTileViewModel>fxmlView(ActionTileView.class).load();
      viewTuple.getViewModel().actionTileProperty().set(action);
      if (action.getId() != null) {
         viewTuple.getView().setId(action.getId());
      } else {
         viewTuple.getView().setId("actiontile-" + title.replaceAll("\\s", "-"));
      }

      return (HBox)viewTuple.getView();
   }
}
