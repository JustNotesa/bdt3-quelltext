package com.bosch.ebike.diagnostic.bdp.ui.application.menu.navigationpopup;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton.BdMenuButton;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEvent;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionListener;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Popup;
import javafx.stage.Window;

public class NavigationMenuDropDownPopup extends Popup implements UserActionListener {
   static final String CSS_MAIN_CSS = "/css/main.css";
   final ObservableList<BdMenuButton> menuButtons = FXCollections.observableArrayList();
   final ObjectProperty<BdMenuButton> rootMenuButton = new SimpleObjectProperty<>();
   final UIExecutor uiExecutor;
   final VBox vbox = new VBox();
   final DropShadow dropShadow = new DropShadow();
   final EventHandler<MouseEvent> removeFocusFromMenuItems = event -> this.vbox.requestFocus();

   @Inject
   public NavigationMenuDropDownPopup(UserActionEventPublisher eventPublisher, UIExecutor uiExecutor) {
      eventPublisher.registerForUserActionEvents(this);
      this.uiExecutor = uiExecutor;
   }

   @Inject
   public void init() {
      this.vbox.getStylesheets().add(this.getClass().getResource("/css/main.css").toExternalForm());
      this.vbox.setFillWidth(true);
      this.getContent().add(this.vbox);
      this.setAutoHide(true);
      this.addDropShadowEffect();
      this.configureRootMenuButton();
      this.configureDropdownMenuButtons();
   }

   void configureRootMenuButton() {
      ListenerHandle.<BdMenuButton>createFor(
            this.rootMenuButton,
            (obs, prev, curr) -> {
               if (prev != null) {
                  prev.setOnAction(null);
                  prev.getStyleClass().remove("dropdown-navigation-root");
                  prev.pseudoClassStateChanged(BdMenuButton.DROPDOWN_SHOWING_PSEUDO_CLASS, false);
               }

               if (curr != null) {
                  curr.setOnAction(this.onRootMenuButtonClicked());
                  curr.getStyleClass().add("dropdown-navigation-root");
                  List<ReadOnlyObjectProperty<Bounds>> positionDependencies = List.of(curr.boundsInLocalProperty(), curr.boundsInParentProperty());
                  positionDependencies.forEach(
                     observable -> ListenerHandle.createReadableFor(observable, this::updateScreenPosition).subscribeUntilChangeOf(this.rootMenuButton)
                  );
               }
            }
         )
         .subscribe();
      ListenerHandle.<Boolean>createReadableFor(this.showingProperty(), showing -> {
         BdMenuButton owner = this.rootMenuButton.get();
         if (owner != null) {
            owner.pseudoClassStateChanged(BdMenuButton.DROPDOWN_SHOWING_PSEUDO_CLASS, showing);
         }
      }).subscribe();
   }

   void configureDropdownMenuButtons() {
      ListenerHandle.<BdMenuButton>createReadableFor(this.menuButtons, addedBtn -> {
         addedBtn.getStyleClass().add("dropdown-navigation");
         addedBtn.addEventFilter(MouseEvent.MOUSE_ENTERED, this.removeFocusFromMenuItems);
         addedBtn.addEventFilter(MouseEvent.MOUSE_EXITED, this.removeFocusFromMenuItems);
         this.vbox.getChildren().add(addedBtn);
      }, removedBtn -> {
         this.vbox.getChildren().remove(removedBtn);
         removedBtn.getStyleClass().remove("dropdown-navigation");
         removedBtn.removeEventFilter(MouseEvent.MOUSE_ENTERED, this.removeFocusFromMenuItems);
         removedBtn.removeEventFilter(MouseEvent.MOUSE_EXITED, this.removeFocusFromMenuItems);
      }).subscribe();
   }

   public void setRootMenuButton(BdMenuButton rootMenuButton) {
      this.rootMenuButton.set(rootMenuButton);
   }

   public void setMenuButtons(List<BdMenuButton> menuButtons) {
      List<BdMenuButton> sortedMenuButtons = new ArrayList<>(menuButtons);
      sortedMenuButtons.sort(Comparator.comparingInt(BdMenuButton::getSortOrder));
      this.menuButtons.setAll(sortedMenuButtons);
   }

   @Override
   public void onUserAction(UserActionEvent event) {
      this.uiExecutor.execute(this::hide);
   }

   EventHandler<ActionEvent> onRootMenuButtonClicked() {
      return event -> {
         if (!this.isShowing()) {
            Node owner = (Node)event.getSource();
            Point2D screenPos = this.calcScreenPosition();
            super.show(owner, screenPos.getX(), screenPos.getY());
            Window window = owner.getScene().getWindow();
            List<ReadOnlyDoubleProperty> positionDependencies = List.of(window.xProperty(), window.yProperty());
            positionDependencies.forEach(
               observable -> ListenerHandle.createReadableFor(observable, this::updateScreenPosition).subscribeUntilChangeOf(this.showingProperty())
            );
            this.vbox.requestFocus();
         } else {
            this.hide();
         }
      };
   }

   Point2D calcScreenPosition() {
      BdMenuButton rootButton = this.rootMenuButton.get();
      Point2D screenPosition = rootButton != null ? this.rootMenuButton.get().localToScreen(-2.0, this.rootMenuButton.get().getHeight() - 6.0) : null;
      return null != screenPosition ? screenPosition : new Point2D(0.0, 0.0);
   }

   void addDropShadowEffect() {
      if (!this.dropShadow.equals(this.vbox.getEffect())) {
         this.dropShadow.setRadius(5.0);
         this.dropShadow.setOffsetX(3.0);
         this.dropShadow.setOffsetY(3.0);
         this.dropShadow.setColor(Color.color(0.4, 0.5, 0.5));
         this.vbox.setEffect(this.dropShadow);
      }
   }

   void updateScreenPosition() {
      if (this.isShowing()) {
         Point2D screenPosition = this.calcScreenPosition();
         this.setX(screenPosition.getX());
         this.setY(screenPosition.getY());
      }
   }
}
