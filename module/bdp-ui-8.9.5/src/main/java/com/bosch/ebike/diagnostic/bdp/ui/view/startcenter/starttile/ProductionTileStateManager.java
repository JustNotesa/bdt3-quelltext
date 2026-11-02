package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ProductionTileStateManager;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractDatabaseTileStateManager;",
         "bdPropertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "productionTileTextProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ProductionTileStateManager$ProductionTileTextProperties;",
         "disableIfDongleMissing",
         "",
         "getTileDescription",
         "Ljavafx/beans/binding/StringBinding;",
         "isVisible",
         "Ljavafx/beans/binding/BooleanExpression;",
         "ProductionTileTextProperties",
         "bdp-ui"
   }
)
public final class ProductionTileStateManager extends AbstractDatabaseTileStateManager {
   @NotNull
   private final ProductionTileStateManager.ProductionTileTextProperties productionTileTextProperties;

   @Inject
   public ProductionTileStateManager(@NotNull BdPropertiesFactory bdPropertiesFactory, @NotNull UiParticipantMixin uiParticipantMixin) {
      super(bdPropertiesFactory, uiParticipantMixin);
      Intrinsics.checkNotNullParameter(bdPropertiesFactory, "bdPropertiesFactory");
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      TextProperties textProperties = bdPropertiesFactory.createTextProperties(ProductionTileStateManager.ProductionTileTextProperties.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026xtProperties::class.java)");
      this.productionTileTextProperties = (ProductionTileStateManager.ProductionTileTextProperties)textProperties;
      this.getStartTileProperty().headingProperty().bind(this.productionTileTextProperties.production());
      this.getStartTileProperty().iconProperty().set(BdIcon.INDUSTRY);
      this.getStartTileProperty().iconFillProperty().set(BdColor.FUCHSIA_TO_VIOLET.get());
   }

   @NotNull
   @Override
   public StringBinding getTileDescription() {
      return this.productionTileTextProperties.productionDescr();
   }

   @NotNull
   @Override
   public BooleanExpression isVisible() {
      return this.getModel().getMayProduceBike();
   }

   @Override
   protected boolean disableIfDongleMissing() {
      return true;
   }

   @Bundle(tag = "control", prefix = "StartTile")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ProductionTileStateManager$ProductionTileTextProperties;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "production",
            "Ljavafx/beans/binding/StringBinding;",
            "productionDescr",
            "bdp-ui"
      }
   )
   public interface ProductionTileTextProperties extends TextProperties {
      @NotNull
      StringBinding production();

      @NotNull
      StringBinding productionDescr();
   }
}
