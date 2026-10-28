package com.bosch.ebike.diagnostic.base.ui.control.container;

import java.net.URL;

public class StartTilePane extends SyncPane {
   public StartTilePane() {
      URL stylesheetURL = this.getClass()
         .getResource("/" + this.getClass().getPackageName().replace('.', '/') + "/" + this.getClass().getSimpleName() + ".css");
      String stylesheet = stylesheetURL.toExternalForm();
      this.getStylesheets().add(stylesheet);
      this.getStyleClass().add("start-tile-pane");
   }
}
