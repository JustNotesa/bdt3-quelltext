package com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup;

import javafx.scene.image.Image;
import org.jetbrains.annotations.NotNull;

public class BdSimplePopupImageProperty {
   private final Image image;
   private final boolean preserveRatio;
   private final double fitWidth;

   public BdSimplePopupImageProperty(@NotNull Image image) {
      this(image, true, 0.0);
   }

   public BdSimplePopupImageProperty(@NotNull Image image, boolean preserveRatio, double fitWidth) {
      this.image = image;
      this.preserveRatio = preserveRatio;
      this.fitWidth = fitWidth;
   }

   public Image getImage() {
      return this.image;
   }

   public boolean isPreserveRatio() {
      return this.preserveRatio;
   }

   public double getFitWidth() {
      return this.fitWidth;
   }
}
