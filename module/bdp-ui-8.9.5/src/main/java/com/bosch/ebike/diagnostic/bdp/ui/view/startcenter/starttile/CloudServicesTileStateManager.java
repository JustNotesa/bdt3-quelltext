package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.starttile.TileState;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleBooleanProperty;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001b\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/CloudServicesTileStateManager;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractStartTileStateManagerBase;",
         "bdPropertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "cloudServicesTileTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/CloudServicesTileStateManager$CloudServicesTileTextProperties;",
         "doUpdateTileState",
         "",
         "state",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/States;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/States;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getTileDescription",
         "Ljavafx/beans/binding/StringBinding;",
         "getTileState",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/starttile/TileState;",
         "states",
         "isVisible",
         "Ljavafx/beans/binding/BooleanExpression;",
         "updateTileContent",
         "tileState",
         "CloudServicesTileTextProperties",
         "bdp-ui"
   }
)
public final class CloudServicesTileStateManager extends AbstractStartTileStateManagerBase {
   @NotNull
   private final CloudServicesTileStateManager.CloudServicesTileTextProperties cloudServicesTileTexts;

   @Inject
   public CloudServicesTileStateManager(@NotNull BdPropertiesFactory bdPropertiesFactory, @NotNull UiParticipantMixin uiParticipantMixin) {
      super(bdPropertiesFactory, uiParticipantMixin);
      Intrinsics.checkNotNullParameter(bdPropertiesFactory, "bdPropertiesFactory");
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      TextProperties textProperties = bdPropertiesFactory.createTextProperties(CloudServicesTileStateManager.CloudServicesTileTextProperties.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026xtProperties::class.java)");
      this.cloudServicesTileTexts = (CloudServicesTileStateManager.CloudServicesTileTextProperties)textProperties;
      this.getStartTileProperty().headingProperty().bind(this.cloudServicesTileTexts.cloudServices());
      this.getStartTileProperty().iconProperty().set(BdIcon.CLOUD);
      this.getStartTileProperty().iconFillProperty().set(BdColor.TURQUOISE_TO_LIGHT_GREEN.get());
   }

   @Override
   protected void updateTileContent(@Nullable TileState tileState) {
      if ((tileState == null ? -1 : CloudServicesTileStateManager.WhenMappings.$EnumSwitchMapping$0[tileState.ordinal()]) == 1) {
         this.getDoDeactivate().set(true);
         this.getStartTileProperty().descriptionProperty().bind(this.cloudServicesTileTexts.disabledReasonCloudServicesNotLoggedIn());
      } else {
         this.getDoDeactivate().set(false);
         this.getStartTileProperty().descriptionProperty().bind(this.getTileDescription());
      }
   }

   @NotNull
   @Override
   public BooleanExpression isVisible() {
      return new SimpleBooleanProperty(true);
   }

   @Nullable
   @Override
   protected Object doUpdateTileState(@Nullable States state, @NotNull Continuation<? super Unit> $completion) {
      Object result = this.updateTileState(this.getTileState(state), $completion);
      return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
   }

   private final TileState getTileState(States states) {
      return switch (states == null ? -1 : CloudServicesTileStateManager.WhenMappings.$EnumSwitchMapping$1[states.ordinal()]) {
         case 1, 2 -> TileState.VISIBLE;
         case 3, 4, 5, 6, 7 -> TileState.LOGIN;
         default -> TileState.INVISIBLE;
      };
   }

   @NotNull
   @Override
   public StringBinding getTileDescription() {
      return this.cloudServicesTileTexts.cloudServicesDescr();
   }

   @Bundle(tag = "control", prefix = "StartTile")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/CloudServicesTileStateManager$CloudServicesTileTextProperties;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "cloudServices",
            "Ljavafx/beans/binding/StringBinding;",
            "cloudServicesDescr",
            "disabledReasonCloudServicesNotLoggedIn",
            "bdp-ui"
      }
   )
   public interface CloudServicesTileTextProperties extends TextProperties {
      @NotNull
      StringBinding cloudServices();

      @NotNull
      StringBinding cloudServicesDescr();

      @NotNull
      StringBinding disabledReasonCloudServicesNotLoggedIn();
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings (CloudServicesTileStateManager$WhenMappings)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;

      static {
         int[] enumSwitchMapping = new int[TileState.values().length];
         enumSwitchMapping[TileState.LOGIN.ordinal()] = 1;
         $EnumSwitchMapping$0 = enumSwitchMapping;
         int[] statesEnumSwitchMapping = new int[States.values().length];
         statesEnumSwitchMapping[States.LOGGED_IN_OEM.ordinal()] = 1;
         statesEnumSwitchMapping[States.LOGGED_IN_SP.ordinal()] = 2;
         statesEnumSwitchMapping[States.LOGGED_OUT_OEM.ordinal()] = 3;
         statesEnumSwitchMapping[States.LOGIN_FAILED_OEM.ordinal()] = 4;
         statesEnumSwitchMapping[States.OFFLINE_MODE_OEM.ordinal()] = 5;
         statesEnumSwitchMapping[States.LOGGED_OUT_SP.ordinal()] = 6;
         statesEnumSwitchMapping[States.LOGIN_FAILED_SP.ordinal()] = 7;
         $EnumSwitchMapping$1 = statesEnumSwitchMapping;
      }
   }
}
