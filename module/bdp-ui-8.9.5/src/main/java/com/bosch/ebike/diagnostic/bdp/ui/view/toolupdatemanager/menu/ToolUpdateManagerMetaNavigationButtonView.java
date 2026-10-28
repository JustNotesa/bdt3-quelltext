package com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.menu;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.util.Duration;
import javax.inject.Singleton;

@Singleton
public class ToolUpdateManagerMetaNavigationButtonView extends BdView<ToolUpdateManagerMetaNavigationButtonViewModel> {
   private static final double TIMER_DURATION = 0.2;
   @FXML
   private BdIconView iconUpdateAvailable;
   @FXML
   private BdIconView iconDownloading;
   @FXML
   private BdIconView updateArrow;
   @FXML
   private BdIconView updateArrow1;
   @FXML
   private BdIconView updateArrow2;
   @FXML
   private BdIconView updateArrow3;
   @FXML
   private BdIconView updateArrow4;
   @FXML
   private BdIconView updateArrow5;
   @FXML
   private BdIconView iconUpdateDownloadFinished;
   protected Timeline timer;

   @Override
   protected void doInitialize() {
      this.initBindings();
      this.updateArrow1.setVisible(false);
      this.updateArrow2.setVisible(false);
      this.updateArrow3.setVisible(false);
      this.updateArrow4.setVisible(false);
      this.updateArrow5.setVisible(false);
      this.createTimer();
   }

   private void initBindings() {
      this.iconUpdateAvailable.managedProperty().bind(this.iconUpdateAvailable.visibleProperty());
      this.iconDownloading.managedProperty().bind(this.iconDownloading.visibleProperty());
      this.iconUpdateDownloadFinished.managedProperty().bind(this.iconUpdateDownloadFinished.visibleProperty());
      this.iconUpdateAvailable.visibleProperty().bind(this.viewModel.getUpdateAvailableIconVisible());
      this.iconDownloading.visibleProperty().bind(this.viewModel.getDownloadingIconVisible());
      this.iconUpdateDownloadFinished.visibleProperty().bind(this.viewModel.getDownloadFinishedIconVisible());
      this.viewModel.getDownloadingIconVisible().addListener((observable, oldValue, newValue) -> this.onDownloadChange(newValue));
   }

   private void onDownloadChange(Boolean newValue) {
      if (Boolean.TRUE.equals(newValue)) {
         this.timer.play();
      } else {
         this.timer.stop();
      }
   }

   private void createTimer() {
      this.timer = new Timeline(new KeyFrame(Duration.seconds(0.2), event -> this.handleTimerEvent()));
      this.timer.setCycleCount(-1);
   }

   private void handleTimerEvent() {
      if (this.updateArrow1.isVisible()) {
         this.updateArrow1.setVisible(false);
         this.updateArrow2.setVisible(true);
      } else if (this.updateArrow2.isVisible()) {
         this.updateArrow2.setVisible(false);
         this.updateArrow3.setVisible(true);
      } else if (this.updateArrow3.isVisible()) {
         this.updateArrow3.setVisible(false);
         this.updateArrow4.setVisible(true);
      } else if (this.updateArrow4.isVisible()) {
         this.updateArrow4.setVisible(false);
         this.updateArrow5.setVisible(true);
      } else if (this.updateArrow5.isVisible()) {
         this.updateArrow5.setVisible(false);
         this.updateArrow.setVisible(true);
      } else if (this.updateArrow.isVisible()) {
         this.updateArrow.setVisible(false);
      } else {
         this.updateArrow1.setVisible(true);
      }
   }
}
