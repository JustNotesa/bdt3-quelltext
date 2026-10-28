package com.bosch.ebike.diagnostic.base.ui.control;

import java.lang.reflect.Field;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.skin.ScrollPaneSkin;
import javafx.scene.layout.StackPane;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ScrollPaneScaleFixSkin extends ScrollPaneSkin {
   private static final Logger LOGGER = LoggerFactory.getLogger(ScrollPaneScaleFixSkin.class);

   public ScrollPaneScaleFixSkin(ScrollPane control) {
      super(control);

      try {
         Field viewRectField = ScrollPaneSkin.class.getDeclaredField("viewRect");
         viewRectField.setAccessible(true);
         StackPane viewRect = (StackPane)viewRectField.get(this);
         viewRect.setCache(false);
      } catch (Exception e) {
         LOGGER.error(
            "ScrollPaneScaleFixSkin could not be instantiated\n\n----------------------------------------------------------------------------------\n| CAUTION: ScrollPane content will be fuzzy/blurry when being scaled             |\n| To solve this, please set the following Java runtime parameter during startup: |\n| --add-opens javafx.controls/javafx.scene.control.skin=ALL-UNNAMED              |\n----------------------------------------------------------------------------------\n"
         );
      }
   }
}
