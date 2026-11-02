package com.bosch.ebike.diagnostic.bdp.ui.common.report;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import javax.imageio.ImageIO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PngImageConverterImpl;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PngImageConverter;",
         "()V",
         "logger",
         "Lorg/slf4j/Logger;",
         "getLogger",
         "()Lorg/slf4j/Logger;",
         "createBase64String",
         "",
         "image",
         "Ljava/awt/image/BufferedImage;",
         "eds-bdp-ui"
   }
)
public class PngImageConverterImpl implements PngImageConverter {
   @NotNull
   private final Logger logger;

   public PngImageConverterImpl() {
      Logger loggerValue = LoggerFactory.getLogger(PngImageConverterImpl.class);
      Intrinsics.checkNotNullExpressionValue(loggerValue, "getLogger(PngImageConverterImpl::class.java)");
      this.logger = loggerValue;
   }

   @NotNull
   public final Logger getLogger() {
      return this.logger;
   }

   @Nullable
   @Override
   public String createBase64String(@Nullable BufferedImage image) {
      String encodedImageString = null;
      ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

      try {
         ImageIO.write(image, "PNG", outputStream);
         byte[] res = outputStream.toByteArray();
         encodedImageString = "data:image/png;base64," + Base64.getEncoder().encodeToString(res);
         outputStream.close();
      } catch (IOException ioException) {
         this.logger.error(ioException.getMessage());
      }

      return encodedImageString;
   }
}
