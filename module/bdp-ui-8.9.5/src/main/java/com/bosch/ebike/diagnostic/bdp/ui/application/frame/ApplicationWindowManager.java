package com.bosch.ebike.diagnostic.bdp.ui.application.frame;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import javafx.stage.Stage;
import javafx.stage.Window;

@Singleton
public class ApplicationWindowManager {
   @Inject
   @Named("primaryStage")
   private Stage primaryStage;

   public void bringToFront() {
      Window window = this.primaryStage.getScene().getWindow();
      this.primaryStage.setIconified(false);
      this.primaryStage.setAlwaysOnTop(true);
      this.primaryStage.setAlwaysOnTop(false);
      this.primaryStage.toFront();
      if (window instanceof Stage) {
         ((Stage)window).toFront();
      }

      window.requestFocus();
   }
}
