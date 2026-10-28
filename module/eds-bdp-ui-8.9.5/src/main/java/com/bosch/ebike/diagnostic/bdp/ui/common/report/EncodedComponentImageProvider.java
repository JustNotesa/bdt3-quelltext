package com.bosch.ebike.diagnostic.bdp.ui.common.report;

import com.bosch.ebike.diagnostic.bdp.ui.common.util.BdSwingFXUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import javafx.scene.image.Image;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/EncodedComponentImageProvider;",
         "",
         "sharedProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;",
         "bdSwingFXUtils",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/BdSwingFXUtils;",
         "pngImageConverter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PngImageConverter;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/BdSwingFXUtils;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PngImageConverter;)V",
         "typeVariantToEncodedImage",
         "",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "eds-bdp-ui"
   }
)
public final class EncodedComponentImageProvider {
   @NotNull
   private final SharedProperties sharedProperties;
   @NotNull
   private final BdSwingFXUtils bdSwingFXUtils;
   @NotNull
   private final PngImageConverter pngImageConverter;

   @Inject
   private EncodedComponentImageProvider(SharedProperties sharedProperties, BdSwingFXUtils bdSwingFXUtils, PngImageConverter pngImageConverter) {
      this.sharedProperties = sharedProperties;
      this.bdSwingFXUtils = bdSwingFXUtils;
      this.pngImageConverter = pngImageConverter;
   }

   @Nullable
   public final String typeVariantToEncodedImage(@NotNull TYPE_VARIANT typeVariant) {
      Intrinsics.checkNotNullParameter(typeVariant, "typeVariant");
      Image componentImage = this.sharedProperties.typeVariantToIcon(typeVariant);
      return this.pngImageConverter.createBase64String(this.bdSwingFXUtils.fromFXImage(componentImage, null));
   }
}
