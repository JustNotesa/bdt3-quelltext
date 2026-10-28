package com.bosch.ebike.diagnostic.bdp.ui.common.util;

import java.awt.image.BufferedImage;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;

public class BdSwingFXUtils {
   public BufferedImage fromFXImage(Image img, BufferedImage bimg) {
      return SwingFXUtils.fromFXImage(img, bimg);
   }

   public WritableImage toFXImage(BufferedImage bimg, WritableImage wimg) {
      return SwingFXUtils.toFXImage(bimg, wimg);
   }
}
