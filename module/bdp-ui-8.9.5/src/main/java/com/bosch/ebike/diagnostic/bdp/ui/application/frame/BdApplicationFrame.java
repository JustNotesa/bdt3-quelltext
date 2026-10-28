package com.bosch.ebike.diagnostic.bdp.ui.application.frame;

import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.callout.BdApplicationCalloutView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.callout.BdApplicationCalloutViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.RowConstraints;
import javafx.stage.Window;

public class BdApplicationFrame extends GridPane {
   private static final double SIDE_AREA_WIDTH = 270.0;
   private static final double DECO_AREA_HEIGHT = 10.0;
   private static final double SHADOW_AREA_HEIGHT = 10.0;
   private final ColumnConstraints statusColAreaConstraints;
   private final ColumnConstraints mainColAreaConstraints;
   private final RowConstraints decorationRowAreaConstraints;
   private final RowConstraints menuRowAreaConstraints;
   private final RowConstraints navigationShadowConstraints;
   private final RowConstraints mainRowAreaConstraints;
   private final BorderPane mainPane;
   protected final GridPane mainGridPane = new GridPane();
   private final BdScrollPane mainScrollPane = new BdScrollPane();
   private final BorderPane modulePane;
   private final BdApplicationCalloutViewModel applicationCalloutViewModel;

   public BdApplicationFrame() {
      this.mainScrollPane.getStyleClass().add("application-scroll-pane");
      this.mainScrollPane.setStyle("-fx-background-color: bd-color--secondary-background;");
      ViewTuple<BdApplicationCalloutView, BdApplicationCalloutViewModel> viewTuple = FluentViewLoader.<BdApplicationCalloutView, BdApplicationCalloutViewModel>fxmlView(
            BdApplicationCalloutView.class
         )
         .load();
      this.applicationCalloutViewModel = viewTuple.getViewModel();
      Parent calloutPane = viewTuple.getView();
      this.modulePane = new BorderPane();
      this.modulePane.setTop(calloutPane);
      BorderPane.setMargin(calloutPane, new Insets(10.0, 10.0, 0.0, 10.0));
      this.mainPane = new BorderPane();
      this.mainPane.setId("panModuleAndAction");
      this.mainPane.setCenter(this.modulePane);
      this.statusColAreaConstraints = new ColumnConstraints(270.0, 270.0, 270.0);
      this.statusColAreaConstraints.setHgrow(Priority.NEVER);
      this.mainColAreaConstraints = new ColumnConstraints();
      this.mainColAreaConstraints.setHgrow(Priority.ALWAYS);
      this.mainGridPane.getColumnConstraints().addAll(this.statusColAreaConstraints, this.mainColAreaConstraints);
      this.getColumnConstraints().addAll(this.mainColAreaConstraints);
      this.decorationRowAreaConstraints = new RowConstraints(10.0, 10.0, 10.0);
      this.decorationRowAreaConstraints.setVgrow(Priority.NEVER);
      this.menuRowAreaConstraints = new RowConstraints();
      this.menuRowAreaConstraints.setVgrow(Priority.NEVER);
      this.navigationShadowConstraints = new RowConstraints(10.0, 10.0, 10.0);
      this.navigationShadowConstraints.setVgrow(Priority.NEVER);
      this.mainRowAreaConstraints = new RowConstraints();
      this.mainRowAreaConstraints.setVgrow(Priority.ALWAYS);
      this.getRowConstraints()
         .addAll(this.decorationRowAreaConstraints, this.menuRowAreaConstraints, this.navigationShadowConstraints, this.mainRowAreaConstraints);
      this.mainGridPane.getRowConstraints().addAll(this.mainRowAreaConstraints);
      BdApplicationFrame.Element.MAIN.addNode(this, this.mainPane);
      this.mainScrollPane.setContent(this.mainGridPane);
      this.add(this.mainScrollPane, 0, 3, 1, 1);
   }

   public void setModule(Node moduleNode, ModuleId moduleId) {
      this.modulePane.setCenter(moduleNode);
      BorderPane.setMargin(moduleNode, new Insets(10.0, 10.0, 20.0, 10.0));
      this.applicationCalloutViewModel.setModuleId(moduleId);
   }

   public void setActions(Node actionsNode) {
      this.mainPane.setRight(actionsNode);
   }

   public void bindMainRowMinHight(Object menuPanel) {
      Runnable adaptToScreen = () -> {
         Scene scene = this.getScene();
         Window window = scene.getWindow();
         Double sceneHeight = scene.heightProperty().get();
         Double stageHeight = window.heightProperty().get();
         if (stageHeight != null && !stageHeight.isNaN() && sceneHeight != null && !sceneHeight.isNaN() && sceneHeight != 0.0) {
            double verInsets = window.getHeight() - scene.getHeight() - scene.getY();
            if (stageHeight < 720.0) {
               this.mainGridPane
                  .minHeightProperty()
                  .bind(
                     Bindings.createDoubleBinding(
                        () -> 720.0 - verInsets - 10.0 - 10.0 - ((Region)menuPanel).heightProperty().getValue(), ((Region)menuPanel).heightProperty()
                     )
                  );
            } else {
               this.mainGridPane.minHeightProperty().unbind();
               this.mainGridPane.setMinHeight(-1.0);
            }
         }
      };
      ListenerHandle.<Scene>createReadableFor(
            this.sceneProperty(),
            scene -> {
               if (scene != null) {
                  ListenerHandle.<Window>createReadableFor(
                        scene.windowProperty(),
                        window -> {
                           if (window != null) {
                              ReadableChangeListenerHandle<Number> sceneYListener = ListenerHandle.createReadableFor(scene.yProperty(), adaptToScreen)
                                 .subscribe();
                              ReadableChangeListenerHandle<Number> sceneHeightListener = ListenerHandle.createReadableFor(scene.heightProperty(), adaptToScreen)
                                 .subscribe();
                              ReadableChangeListenerHandle<Number> windowHeightListener = ListenerHandle.createReadableFor(
                                    window.heightProperty(), adaptToScreen
                                 )
                                 .subscribe();
                              BdListenerUtils.onceValueChanged(this.sceneProperty(), () -> {
                                 sceneYListener.unsubscribe();
                                 sceneHeightListener.unsubscribe();
                                 windowHeightListener.unsubscribe();
                              });
                              BdListenerUtils.onceValueChanged(scene.windowProperty(), () -> {
                                 sceneYListener.unsubscribe();
                                 sceneHeightListener.unsubscribe();
                                 windowHeightListener.unsubscribe();
                              });
                              adaptToScreen.run();
                           }
                        }
                     )
                     .readAndSubscribeUntilChangeOf(this.sceneProperty());
               }
            }
         )
         .readAndSubscribe();
   }

   public void setMainConstraints(Integer columnIndex, Integer columnSpan) {
      GridPane.setConstraints(this.mainPane, columnIndex, BdApplicationFrame.Element.MAIN.rowArea.getRow(), columnSpan, 1);
   }

   public enum ColArea {
      STATUS(0),
      MAIN(1);

      private int col;

      ColArea(int col) {
         this.col = col;
      }

      public int getCol() {
         return this.col;
      }
   }

   public enum Element {
      MENU(BdApplicationFrame.RowArea.MENU),
      STATUS(BdApplicationFrame.ColArea.STATUS, BdApplicationFrame.RowArea.MAIN),
      MAIN(BdApplicationFrame.ColArea.MAIN, BdApplicationFrame.RowArea.MAIN);

      private BdApplicationFrame.ColArea colArea;
      private final BdApplicationFrame.RowArea rowArea;

      Element(BdApplicationFrame.RowArea rowArea) {
         this.rowArea = rowArea;
      }

      Element(BdApplicationFrame.ColArea colArea, BdApplicationFrame.RowArea rowArea) {
         this.colArea = colArea;
         this.rowArea = rowArea;
      }

      public void addNode(BdApplicationFrame appFrame, Node node) {
         if (this.colArea == null) {
            appFrame.add(node, 0, this.rowArea.getRow(), 1, 1);
         } else {
            appFrame.mainGridPane.add(node, this.colArea.getCol(), this.rowArea.getRow(), 1, 1);
         }
      }
   }

   public enum RowArea {
      DECORATION(0),
      MENU(1),
      MAIN(0);

      private int row;

      RowArea(int row) {
         this.row = row;
      }

      public int getRow() {
         return this.row;
      }

      public void addNode(BdApplicationFrame appFrame, Node node) {
         appFrame.add(node, 0, this.row, appFrame.getColumnCount(), 1);
      }
   }
}
