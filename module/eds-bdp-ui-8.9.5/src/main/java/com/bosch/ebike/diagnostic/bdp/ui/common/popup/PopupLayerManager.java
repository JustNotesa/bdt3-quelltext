package com.bosch.ebike.diagnostic.bdp.ui.common.popup;

import com.bosch.ebike.diagnostic.base.ui.control.container.BdAutoScrollPane;
import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class PopupLayerManager {
   private static final Logger LOGGER = LoggerFactory.getLogger(PopupLayerManager.class);
   public static final Color DARK_BACKGROUND_COLOR = Color.rgb(191, 192, 194, 0.5);
   public static final String POPUP_ROOT_ID_APPENDIX = "PopupRoot";
   final Object sync = new Object();
   final UIExecutor uiExecutor;
   final StackPane applicationViewStackPane;
   final ObservableList<BdPopup<?>> sortedPopups = FXCollections.observableArrayList();
   final EventHandler<Event> keyEventHandler = event -> {
      event.consume();
      Node topPopupNode = this.getTopPopupNode();
      if (topPopupNode != null) {
         topPopupNode.requestFocus();
      }
   };

   public static final String getPopupRootId(String contentId) {
      return Objects.toString(contentId, "") + "PopupRoot";
   }

   @Inject
   public PopupLayerManager(UIExecutor uiExecutor, StackPane applicationViewStackPane) {
      this.uiExecutor = uiExecutor;
      this.applicationViewStackPane = applicationViewStackPane;
   }

   public void drawPopups(List<BdPopup<?>> sortedPopups) {
      this.uiExecutor.execute(() -> {
         synchronized (this.sync) {
            this.sortedPopups.clear();
            this.sortedPopups.addAll(sortedPopups);
            Node applicationView = this.getApplicationNode();
            applicationView.setEffect(null);
            this.removePopupNodes();
            boolean addBlur = false;
            boolean darkBackgroundAdded = false;

            for (int i = sortedPopups.size() - 1; 0 <= i; i--) {
               BdPopup<?> popup = sortedPopups.get(i);
               Region popupNode = this.createPopupNode(popup);
               if (popupNode != null) {
                  this.addShadow(popupNode);
                  this.handleBlur(addBlur, popupNode);
                  if (popup.isDarkenAndBlurEffectVisible()) {
                     addBlur = true;
                     if (!darkBackgroundAdded) {
                        this.addDarkBackground(popupNode);
                        darkBackgroundAdded = true;
                     }
                  }

                  this.addPopupNodeToBottom(popupNode);
               }
            }

            this.handleBlur(addBlur, applicationView);
            this.handleFocusAndKeyEvents(sortedPopups, applicationView);
         }
      });
   }

   private void handleBlur(boolean addBlur, Node node) {
      if (addBlur) {
         this.addBlur(node);
      }
   }

   private void handleFocusAndKeyEvents(List<BdPopup<?>> sortedPopups, Node applicationView) {
      BdPopup<?> topPopup = sortedPopups.isEmpty() ? null : sortedPopups.get(0);
      Node popupTopNode = this.getTopPopupNode();
      Node nodeToFocus = popupTopNode;
      if (topPopup != null && topPopup.getInitialFocusedNode() != null) {
         nodeToFocus = topPopup.getInitialFocusedNode();
      }

      if (nodeToFocus != null) {
         this.disableKeyEvents(applicationView, true);
         this.disableKeyEvents(popupTopNode, false);
         BdListenerUtils.onceValueNotNull(nodeToFocus.sceneProperty(), nodeToFocus::requestFocus);
      } else {
         this.disableKeyEvents(applicationView, false);
      }
   }

   Region createPopupNode(BdPopup<?> popup) {
      Parent content = popup.getRootView();
      if (content == null) {
         LOGGER.error("Cannot create popup node: root view is 'null' ({})", popup);
         return null;
      } else {
         List<Runnable> cleanupActions = new ArrayList<>();
         List<ListenerHandle> lhs = new ArrayList<>();
         BdAutoScrollPane autoScrollPane = new BdAutoScrollPane(content);
         autoScrollPane.setId(getPopupRootId(content.getId()));
         autoScrollPane.alignmentProperty().bind(popup.alignmentProperty());
         cleanupActions.add(() -> autoScrollPane.alignmentProperty().unbind());
         this.disableKeyEvents(autoScrollPane, true);
         cleanupActions.add(() -> this.disableKeyEvents(autoScrollPane, false));
         Runnable updateExplicitSize = () -> {
            double explicitWidth = popup.prefWidthProperty().get();
            double explicitHeight = popup.prefHeightProperty().get();
            if (popup.getFullScreenProperty().get()) {
               explicitWidth = 1.0;
               explicitHeight = 1.0;
            }

            if (0.0 <= explicitWidth && explicitWidth <= 1.0) {
               explicitWidth *= this.applicationViewStackPane.getWidth();
            }

            if (0.0 <= explicitHeight && explicitHeight <= 1.0) {
               explicitHeight *= this.applicationViewStackPane.getHeight();
            }

            autoScrollPane.explicitWidthProperty().set(explicitWidth);
            autoScrollPane.explicitHeightProperty().set(explicitHeight);
         };
         updateExplicitSize.run();
         lhs.add(ListenerHandle.createReadableFor(popup.prefWidthProperty(), updateExplicitSize).subscribe());
         lhs.add(ListenerHandle.createReadableFor(popup.prefHeightProperty(), updateExplicitSize).subscribe());
         lhs.add(ListenerHandle.createReadableFor(popup.getFullScreenProperty(), updateExplicitSize).subscribe());
         lhs.add(ListenerHandle.createReadableFor(this.applicationViewStackPane.widthProperty(), updateExplicitSize).subscribe());
         lhs.add(ListenerHandle.createReadableFor(this.applicationViewStackPane.heightProperty(), updateExplicitSize).subscribe());
         cleanupActions.add(() -> lhs.forEach(ListenerHandle::unsubscribe));
         cleanupActions.add(() -> {
            if (content.getParent() != null) {
               ((Pane)content.getParent()).getChildren().clear();
            }

            autoScrollPane.contentProperty().set(null);
         });
         BdListenerUtils.onceObjectRemoved(this.sortedPopups, popup, () -> cleanupActions.forEach(Runnable::run));
         return autoScrollPane;
      }
   }

   void addBlur(Node node) {
      GaussianBlur blur = new GaussianBlur(5.0);
      if (node.getEffect() != null) {
         blur.setInput(node.getEffect());
      }

      node.setEffect(blur);
   }

   void addShadow(Node node) {
      DropShadow shadow = new DropShadow(BlurType.GAUSSIAN, Color.rgb(0, 0, 0, 0.15), 5.0, 0.5, 0.0, 2.0);
      if (node.getEffect() != null) {
         shadow.setInput(node.getEffect());
      }

      node.setEffect(shadow);
   }

   void addDarkBackground(Region region) {
      region.setBackground(new Background(new BackgroundFill(DARK_BACKGROUND_COLOR, null, null)));
   }

   Node getApplicationNode() {
      ObservableList<Node> applicationLayers = this.applicationViewStackPane.getChildren();
      return applicationLayers.isEmpty() ? null : applicationLayers.get(0);
   }

   Node getTopPopupNode() {
      ObservableList<Node> applicationLayers = this.applicationViewStackPane.getChildren();
      return 1 < applicationLayers.size() ? applicationLayers.get(applicationLayers.size() - 1) : null;
   }

   void removePopupNodes() {
      ObservableList<Node> applicationLayers = this.applicationViewStackPane.getChildren();
      applicationLayers.remove(1, applicationLayers.size());
   }

   void addPopupNodeToBottom(Node popupNode) {
      ObservableList<Node> applicationLayers = this.applicationViewStackPane.getChildren();
      applicationLayers.add(1, popupNode);
   }

   void disableKeyEvents(Node layer, boolean disable) {
      if (disable) {
         layer.removeEventFilter(KeyEvent.ANY, this.keyEventHandler);
         layer.addEventFilter(KeyEvent.ANY, this.keyEventHandler);
      } else {
         layer.removeEventFilter(KeyEvent.ANY, this.keyEventHandler);
      }
   }
}
