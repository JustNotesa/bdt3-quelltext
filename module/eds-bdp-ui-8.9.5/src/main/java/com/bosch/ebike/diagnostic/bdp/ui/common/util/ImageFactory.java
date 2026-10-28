package com.bosch.ebike.diagnostic.bdp.ui.common.util;

import javafx.scene.image.Image;

public class ImageFactory {
   public Image create(String url, double requestedWidth, double requestedHeight, boolean preserveRatio, boolean smooth) {
      return new Image(url, requestedWidth, requestedHeight, preserveRatio, smooth);
   }
}
