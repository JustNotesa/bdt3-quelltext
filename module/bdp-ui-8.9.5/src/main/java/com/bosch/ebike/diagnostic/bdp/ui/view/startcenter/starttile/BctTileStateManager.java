package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.starttile.TileState;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.NumberOfBcts;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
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
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0014J\u0011\u0010\r\u001a\u00020\fH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ\u001b\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011J\u001b\u0010\r\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0017\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0002\u00a2\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0018H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/BctTileStateManager;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractStartTileStateManagerBase;",
         "bdPropertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "bctTileTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/BctTileStateManager$BctTileTextProperties;",
         "isVisibleProperty",
         "Ljavafx/beans/property/BooleanProperty;",
         "doInit",
         "",
         "doUpdateTileState",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "state",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/States;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/States;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "numberOfBcts",
         "",
         "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getTileDescription",
         "Ljavafx/beans/binding/StringBinding;",
         "getTileState",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/starttile/TileState;",
         "bctConnectedCount",
         "(Ljava/lang/Integer;)Lcom/bosch/ebike/diagnostic/base/ui/control/starttile/TileState;",
         "isVisible",
         "Ljavafx/beans/binding/BooleanExpression;",
         "updateTileContent",
         "tileState",
         "BctTileTextProperties",
         "bdp-ui"
   }
)
public final class BctTileStateManager extends AbstractStartTileStateManagerBase {
   @NotNull
   private final BctTileStateManager.BctTileTextProperties bctTileTexts;
   @NotNull
   private BooleanProperty isVisibleProperty;

   @Inject
   public BctTileStateManager(@NotNull BdPropertiesFactory bdPropertiesFactory, @NotNull UiParticipantMixin uiParticipantMixin) {
      super(bdPropertiesFactory, uiParticipantMixin);
      Intrinsics.checkNotNullParameter(bdPropertiesFactory, "bdPropertiesFactory");
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      this.isVisibleProperty = new SimpleBooleanProperty();
      TextProperties textProperties = bdPropertiesFactory.createTextProperties(BctTileStateManager.BctTileTextProperties.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026xtProperties::class.java)");
      this.bctTileTexts = (BctTileStateManager.BctTileTextProperties)textProperties;
      this.getStartTileProperty().headingProperty().bind(this.bctTileTexts.bct());
      this.getStartTileProperty().setIcon(BdIcon.BCT_SYMBOL);
      this.getStartTileProperty().iconFillProperty().set(BdColor.LIGHT_GREEN_TO_DARK_GREEN.get());
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.isVisibleProperty.bind(this.getModel().getMayUseBct().and(this.getModel().isInOemWorkerMode().not()));
      FlowKt.launchIn(
         FlowKt.onEach(BusFlowKt.busFlow(this.getUiParticipantMixin().getBus(), NumberOfBcts.INSTANCE), new BctTileStateManager.doInit$1(this, null)),
         this.getScope()
      );
   }

   @Override
   protected void updateTileContent(@Nullable TileState tileState) {
      if ((tileState == null ? -1 : BctTileStateManager.WhenMappings.$EnumSwitchMapping$0[tileState.ordinal()]) == 1) {
         this.getDoDeactivate().set(true);
         this.getStartTileProperty().descriptionProperty().bind(this.bctTileTexts.disabledReasonBctNoBctConnected());
      } else {
         this.getDoDeactivate().set(false);
         this.getStartTileProperty().descriptionProperty().bind(this.getTileDescription());
      }
   }

   @NotNull
   @Override
   public StringBinding getTileDescription() {
      return this.bctTileTexts.bctDescr();
   }

   private final Object doUpdateTileState(Continuation<? super Unit> $completion) {
      Object result = this.updateTileState(this.getTileState(this.getUiParticipantMixin().getBus().read(NumberOfBcts.INSTANCE)), $completion);
      return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
   }

   @Nullable
   @Override
   protected Object doUpdateTileState(@Nullable States state, @NotNull Continuation<? super Unit> $completion) {
      Object result = this.updateTileState(this.getTileState(this.getUiParticipantMixin().getBus().read(NumberOfBcts.INSTANCE)), $completion);
      return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
   }

   private final Object doUpdateTileState(Integer numberOfBcts, Continuation<? super Unit> $completion) {
      Object result = this.updateTileState(this.getTileState(numberOfBcts), $completion);
      return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
   }

   private final TileState getTileState(Integer bctConnectedCount) {
      TileState tileState;
      if (this.isVisible().not().get()) {
         tileState = TileState.INVISIBLE;
      } else {
         byte singleBctCount = 1;
         tileState = bctConnectedCount != null && bctConnectedCount == singleBctCount ? TileState.VISIBLE : TileState.ANALYZE_BCT_CONNECTION_PROBLEM;
      }

      return tileState;
   }

   @NotNull
   @Override
   public BooleanExpression isVisible() {
      return this.isVisibleProperty;
   }

   public static final Object access$doUpdateTileState(BctTileStateManager $this, Integer numberOfBcts, Continuation $completion) {
      return $this.doUpdateTileState(numberOfBcts, $completion);
   }

   public static final Object access$doUpdateTileState(BctTileStateManager $this, Continuation $completion) {
      return $this.doUpdateTileState($completion);
   }

   @Bundle(tag = "control", prefix = "StartTile")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/BctTileStateManager$BctTileTextProperties;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "bct",
            "Ljavafx/beans/binding/StringBinding;",
            "bctDescr",
            "disabledReasonBctNoBctConnected",
            "bdp-ui"
      }
   )
   public interface BctTileTextProperties extends TextProperties {
      @NotNull
      StringBinding bct();

      @NotNull
      StringBinding bctDescr();

      @NotNull
      StringBinding disabledReasonBctNoBctConnected();
   }

   @DebugMetadata(
      f = "BctTileStateManager.kt",
      l = 49,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.BctTileStateManager$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctTileStateManager this$0;

      doInit$1(BctTileStateManager $receiver, Continuation $completion) {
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
               Integer it = (Integer)this.L$0;
               BctTileStateManager service = this.this$0;
               Continuation continuation = this;
               this.label = 1;
               if (BctTileStateManager.access$doUpdateTileState(service, it, continuation) == suspended) {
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
         BctTileStateManager.doInit$1 continuation = new BctTileStateManager.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Integer p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctTileStateManager.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings (BctTileStateManager$WhenMappings)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[TileState.values().length];
         enumSwitchMapping[TileState.ANALYZE_BCT_CONNECTION_PROBLEM.ordinal()] = 1;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
