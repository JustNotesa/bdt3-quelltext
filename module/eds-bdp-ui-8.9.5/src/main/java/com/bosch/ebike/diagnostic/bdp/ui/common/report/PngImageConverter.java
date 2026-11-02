package com.bosch.ebike.diagnostic.bdp.ui.common.report;

import java.awt.image.BufferedImage;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&\u00a8\u0006\u0006",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PngImageConverter;",
         "",
         "createBase64String",
         "",
         "image",
         "Ljava/awt/image/BufferedImage;",
         "eds-bdp-ui"
   }
)
public interface PngImageConverter {
   @Nullable
   String createBase64String(@Nullable BufferedImage image);
}
