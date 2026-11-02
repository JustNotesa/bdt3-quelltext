package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict.DataPoints.IsIdConflictPresent;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.service.GenerationService;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ServiceReportsTileStateManager;",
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
         "serviceReportsTileTextProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ServiceReportsTileStateManager$ServiceReportsTileTextProperties;",
         "doInit",
         "",
         "getTileDescription",
         "Ljavafx/beans/binding/StringBinding;",
         "ServiceReportsTileTextProperties",
         "bdp-ui"
   }
)
public final class ServiceReportsTileStateManager extends AbstractBikeGenerationDependantTileStateManager {
   @NotNull
   private final ServiceReportsTileStateManager.ServiceReportsTileTextProperties serviceReportsTileTextProperties;

   @Inject
   public ServiceReportsTileStateManager(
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
      TextProperties textProperties = bdPropertiesFactory.createTextProperties(ServiceReportsTileStateManager.ServiceReportsTileTextProperties.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026xtProperties::class.java)");
      this.serviceReportsTileTextProperties = (ServiceReportsTileStateManager.ServiceReportsTileTextProperties)textProperties;
      this.getStartTileProperty().headingProperty().bind(this.serviceReportsTileTextProperties.serviceReports());
      this.getStartTileProperty().iconProperty().set(BdIcon.WRENCH);
      this.getStartTileProperty().iconFillProperty().set(BdColor.LIGHT_BLUE_TO_TURQUOISE.get());
   }

   @Override
   protected void doInit() {
      super.doInit();
      FlowKt.launchIn(
         FlowKt.onEach(
            BusFlowKt.busFlow(this.getUiParticipantMixin().getBus(), IsIdConflictPresent.INSTANCE), new ServiceReportsTileStateManager.doInit$1(this, null)
         ),
         this.getScope()
      );
   }

   @NotNull
   @Override
   public StringBinding getTileDescription() {
      return this.serviceReportsTileTextProperties.serviceReportDescr();
   }

   @Bundle(tag = "control", prefix = "StartTile")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/ServiceReportsTileStateManager$ServiceReportsTileTextProperties;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "serviceReportDescr",
            "Ljavafx/beans/binding/StringBinding;",
            "serviceReports",
            "bdp-ui"
      }
   )
   public interface ServiceReportsTileTextProperties extends TextProperties {
      @NotNull
      StringBinding serviceReports();

      @NotNull
      StringBinding serviceReportDescr();
   }

   @DebugMetadata(
      f = "ServiceReportsTileStateManager.kt",
      l = 46,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.ServiceReportsTileStateManager$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      final ServiceReportsTileStateManager this$0;

      doInit$1(ServiceReportsTileStateManager $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               ServiceReportsTileStateManager service = this.this$0;
               Continuation continuation = this;
               this.label = 1;
               if (service.doUpdateTileState(continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new ServiceReportsTileStateManager.doInit$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServiceReportsTileStateManager.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
