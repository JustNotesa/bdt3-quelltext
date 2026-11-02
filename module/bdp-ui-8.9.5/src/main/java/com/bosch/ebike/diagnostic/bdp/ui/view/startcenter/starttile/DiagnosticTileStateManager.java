package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.service.GenerationService;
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
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/DiagnosticTileStateManager;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractBikeGenerationDependantTileStateManager;",
         "bdPropertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "generationService",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "diagnosticTileTextProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/DiagnosticTileStateManager$DiagnosticTileTextProperties;",
         "getTileDescription",
         "Ljavafx/beans/binding/StringBinding;",
         "DiagnosticTileTextProperties",
         "bdp-ui"
   }
)
public final class DiagnosticTileStateManager extends AbstractBikeGenerationDependantTileStateManager {
   @NotNull
   private final DiagnosticTileStateManager.DiagnosticTileTextProperties diagnosticTileTextProperties;

   @Inject
   public DiagnosticTileStateManager(
      @NotNull BdPropertiesFactory bdPropertiesFactory,
      @NotNull GenerationService generationService,
      @NotNull UiParticipantMixin uiParticipantMixin,
      @NotNull Settings settings
   ) {
      super(bdPropertiesFactory, generationService, uiParticipantMixin, settings);
      Intrinsics.checkNotNullParameter(bdPropertiesFactory, "bdPropertiesFactory");
      Intrinsics.checkNotNullParameter(generationService, "generationService");
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      Intrinsics.checkNotNullParameter(settings, "settings");
      TextProperties textProperties = bdPropertiesFactory.createTextProperties(DiagnosticTileStateManager.DiagnosticTileTextProperties.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026xtProperties::class.java)");
      this.diagnosticTileTextProperties = (DiagnosticTileStateManager.DiagnosticTileTextProperties)textProperties;
      this.getStartTileProperty().headingProperty().bind(this.diagnosticTileTextProperties.diagnostic());
      this.getStartTileProperty().iconProperty().set(BdIcon.HEALTH);
      this.getStartTileProperty().iconFillProperty().set(BdColor.DARK_BLUE_TO_LIGHT_BLUE.get());
   }

   @NotNull
   @Override
   public StringBinding getTileDescription() {
      return this.diagnosticTileTextProperties.diagnosticDescr();
   }

   @Bundle(tag = "control", prefix = "StartTile")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/DiagnosticTileStateManager$DiagnosticTileTextProperties;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "diagnostic",
            "Ljavafx/beans/binding/StringBinding;",
            "diagnosticDescr",
            "bdp-ui"
      }
   )
   public interface DiagnosticTileTextProperties extends TextProperties {
      @NotNull
      StringBinding diagnostic();

      @NotNull
      StringBinding diagnosticDescr();
   }
}
