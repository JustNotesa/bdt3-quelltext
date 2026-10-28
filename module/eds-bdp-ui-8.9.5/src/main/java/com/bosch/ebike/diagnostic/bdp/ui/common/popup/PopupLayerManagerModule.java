package com.bosch.ebike.diagnostic.bdp.ui.common.popup;

import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.JavaFXUIThreadCallbackExecutor;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import javafx.scene.layout.StackPane;

public class PopupLayerManagerModule extends AbstractModule {
   private StackPane stackPane;

   public PopupLayerManagerModule(StackPane stackPane) {
      this.stackPane = stackPane;
   }

   private PopupLayerManager providePopupLayerManager() {
      return new PopupLayerManager(new JavaFXUIThreadCallbackExecutor(), this.stackPane);
   }

   @Override
   protected void configure() {
      super.configure();
      this.bind(PopupLayerManager.class).toProvider(this::providePopupLayerManager).in(Singleton.class);
   }
}
