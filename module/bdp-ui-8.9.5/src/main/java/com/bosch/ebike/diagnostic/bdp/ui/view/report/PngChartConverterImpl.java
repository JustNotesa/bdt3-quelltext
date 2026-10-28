package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.PngImageConverterImpl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.HtmlChartData;
import com.google.inject.Inject;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.stream.IntStream;
import javafx.embed.swing.SwingFXUtils;
import javafx.geometry.Rectangle2D;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.Pane;
import javafx.scene.transform.Scale;
import javafx.scene.transform.Transform;
import javax.imageio.ImageIO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PngChartConverterImpl extends PngImageConverterImpl implements PngChartConverter {
   public static final Logger LOGGER = LoggerFactory.getLogger(PngChartConverterImpl.class);
   public static final double SCALING_FACTOR = 2.5;
   @Inject
   private UIExecutor uiExecutor;

   protected BufferedImage createImage(Node node, int margin) {
      Group root = new Group();
      Pane pane = new Pane(node);
      root.getChildren().add(pane);
      new Scene(root);
      double computedWidth = pane.prefWidth(-1.0);
      double computedHeight = pane.prefHeight(-1.0);
      int targetWidth = (int)(2.5 * (computedWidth + 2 * margin));
      int targetHeight = (int)(2.5 * (computedHeight + 2 * margin));
      Scale scale = Transform.scale(2.5, 2.5);
      SnapshotParameters snapshotParameters = new SnapshotParameters();
      snapshotParameters.setTransform(scale);
      Rectangle2D viewport = new Rectangle2D(-2.5 * margin, -2.5 * margin, targetWidth, targetHeight);
      snapshotParameters.setViewport(viewport);
      CompletableFuture<WritableImage> snapshotFuture = CompletableFuture.supplyAsync(
         () -> node.snapshot(snapshotParameters, new WritableImage(targetWidth, targetHeight)), this.uiExecutor::execute
      );

      try {
         WritableImage snapshot = snapshotFuture.get();
         return SwingFXUtils.fromFXImage(snapshot, new BufferedImage(targetWidth, targetHeight, 2));
      } catch (InterruptedException e) {
         LOGGER.info("Taking a screenshot was interrupted", e);
         Thread.currentThread().interrupt();
         throw new PngChartConverterImpl.PngConversionException();
      } catch (ExecutionException e) {
         throw new PngChartConverterImpl.PngConversionException(e);
      }
   }

   private BufferedImage crop(BufferedImage image, int margin) {
      int aHeight = image.getHeight();
      int aWidth = image.getWidth();
      int startX = 0;
      int startY = 0;
      int[] buffer = new int[aWidth];

      do {
         image.getRGB(startX, --aHeight, aWidth, 1, buffer, 0, aWidth);
      } while (IntStream.of(buffer).allMatch(this::isWhitePixel) && aHeight > 0);

      do {
         image.getRGB(startX, startY, aWidth, 1, buffer, 0, aWidth);
      } while (IntStream.of(buffer).allMatch(this::isWhitePixel) && ++startY < aHeight);

      aHeight = aHeight - startY + 1;
      buffer = new int[aHeight];

      do {
         image.getRGB(--aWidth, startY, 1, aHeight, buffer, 0, 1);
      } while (IntStream.of(buffer).allMatch(this::isWhitePixel) && aWidth > 0);

      do {
         image.getRGB(startX, startY, 1, aHeight, buffer, 0, 1);
      } while (IntStream.of(buffer).allMatch(this::isWhitePixel) && ++startX < aWidth);

      aWidth = aWidth - startX + 1;
      margin = IntStream.of(startX, startY, margin, image.getHeight() - aHeight - startY, image.getWidth() - aWidth - startX).min().getAsInt();
      startX -= margin;
      startY -= margin;
      aWidth += margin * 2;
      aHeight += margin * 2;
      return image.getSubimage(startX, startY, aWidth, aHeight);
   }

   private boolean isWhitePixel(int i) {
      return i == -1;
   }

   protected void saveAsPNG(BufferedImage image, String filePath) {
      File file = new File(filePath);

      try {
         ImageIO.write(image, "png", file);
      } catch (IOException e) {
         LOGGER.error("IOException by writing image: ", e);
      }
   }

   @Override
   public HtmlChartData getChartData(Node node, int margin) {
      BufferedImage image = this.createImage(node, margin);
      image = this.crop(image, (int)(2.5 * margin));
      int scaledWidth = (int)(image.getWidth() / 2.5);
      int scaledHeight = (int)(image.getHeight() / 2.5);
      return new HtmlChartData(this.createBase64String(image), scaledWidth, scaledHeight);
   }

   private static class PngConversionException extends RuntimeException {
      private static final long serialVersionUID = 0L;

      public PngConversionException() {
      }

      public PngConversionException(Throwable cause) {
         super(cause);
      }
   }
}
