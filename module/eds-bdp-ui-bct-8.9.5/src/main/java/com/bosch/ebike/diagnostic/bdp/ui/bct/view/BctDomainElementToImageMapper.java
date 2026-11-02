package com.bosch.ebike.diagnostic.bdp.ui.bct.view;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.ImageProperties;
import com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct.BctProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.ProductImages;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.google.inject.Inject;
import javafx.scene.image.Image;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0096\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctDomainElementToImageMapper;",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctDomainElement;",
         "Ljavafx/scene/image/Image;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "bctProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/control/bct/BctProperties;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/control/bct/BctProperties;)V",
         "productImages",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;",
         "invoke",
         "bctDomainElement",
         "eds-bdp-ui-bct"
   }
)
public final class BctDomainElementToImageMapper implements Function1<BctDomainElement, Image> {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.values().length];
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.BCT.ordinal()] = 1;
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.CAPACITY_TEST.ordinal()] = 2;
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.WINTER_STORAGE.ordinal()] = 3;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }

   @NotNull
   private final BctProperties bctProperties;
   @NotNull
   private ProductImages productImages;

   @Inject
   public BctDomainElementToImageMapper(@NotNull BdPropertiesFactory propertiesFactory, @NotNull BctProperties bctProperties) {
      super();
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      Intrinsics.checkNotNullParameter(bctProperties, "bctProperties");
      this.bctProperties = bctProperties;
      ImageProperties imageProperties = propertiesFactory.createImageProperties(ProductImages.class);
      Intrinsics.checkNotNullExpressionValue(imageProperties, "propertiesFactory.create\u2026roductImages::class.java)");
      this.productImages = (ProductImages)imageProperties;
   }

   @Nullable
   public Image invoke(@Nullable BctDomainElement bctDomainElement) {
      return switch (bctDomainElement == null ? -1 : BctDomainElementToImageMapper.WhenMappings.$EnumSwitchMapping$0[bctDomainElement.ordinal()]) {
         case 1 -> new Image(this.productImages.capacityTesterBCT3990());
         case 2 -> this.bctProperties.getStartCapacityTestImage();
         case 3 -> this.bctProperties.getStartWinterStorageImage();
         default -> null;
      };
   }
}
