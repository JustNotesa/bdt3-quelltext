package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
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
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ConfigurationManagementTileStateManager;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractDatabaseTileStateManager;",
         "bdPropertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "configurationManagementTileTextProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ConfigurationManagementTileStateManager$ConfigurationManagementTileTextProperties;",
         "isVisibleProperty",
         "Ljavafx/beans/property/BooleanProperty;",
         "doInit",
         "",
         "getTileDescription",
         "Ljavafx/beans/binding/StringBinding;",
         "isVisible",
         "Ljavafx/beans/binding/BooleanExpression;",
         "ConfigurationManagementTileTextProperties",
         "bdp-ui"
   }
)
public final class ConfigurationManagementTileStateManager extends AbstractDatabaseTileStateManager {
   @NotNull
   private final ConfigurationManagementTileStateManager.ConfigurationManagementTileTextProperties configurationManagementTileTextProperties;
   @NotNull
   private BooleanProperty isVisibleProperty;

   @Inject
   public ConfigurationManagementTileStateManager(@NotNull BdPropertiesFactory bdPropertiesFactory, @NotNull UiParticipantMixin uiParticipantMixin) {
      super(bdPropertiesFactory, uiParticipantMixin);
      Intrinsics.checkNotNullParameter(bdPropertiesFactory, "bdPropertiesFactory");
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      this.isVisibleProperty = new SimpleBooleanProperty();
      TextProperties textProperties = bdPropertiesFactory.createTextProperties(
         ConfigurationManagementTileStateManager.ConfigurationManagementTileTextProperties.class
      );
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026xtProperties::class.java)");
      this.configurationManagementTileTextProperties = (ConfigurationManagementTileStateManager.ConfigurationManagementTileTextProperties)textProperties;
      this.getStartTileProperty().headingProperty().bind(this.configurationManagementTileTextProperties.configMgmt());
      this.getStartTileProperty().iconProperty().set(BdIcon.DIRECTORY);
      this.getStartTileProperty().iconFillProperty().set(BdColor.VIOLET_TO_DARK_BLUE.get());
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.isVisibleProperty.bind(this.getModel().getMayUseConfigManagement().and(this.getModel().isInOemWorkerMode().not()));
   }

   @NotNull
   @Override
   public BooleanExpression isVisible() {
      return this.isVisibleProperty;
   }

   @NotNull
   @Override
   public StringBinding getTileDescription() {
      return this.configurationManagementTileTextProperties.configMgmtDescr();
   }

   @Bundle(tag = "control", prefix = "StartTile")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ConfigurationManagementTileStateManager$ConfigurationManagementTileTextProperties;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "configMgmt",
            "Ljavafx/beans/binding/StringBinding;",
            "configMgmtDescr",
            "bdp-ui"
      }
   )
   public interface ConfigurationManagementTileTextProperties extends TextProperties {
      @NotNull
      StringBinding configMgmt();

      @NotNull
      StringBinding configMgmtDescr();
   }
}
