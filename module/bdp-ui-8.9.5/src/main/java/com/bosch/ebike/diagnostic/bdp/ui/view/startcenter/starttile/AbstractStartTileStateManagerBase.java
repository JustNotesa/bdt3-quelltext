package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile;

import bdttest.TestModus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.DataPoints.CurrentState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.Methods.DispatchEvent;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.starttile.StartTileProperty;
import com.bosch.ebike.diagnostic.base.ui.control.starttile.StartTileTextProperties;
import com.bosch.ebike.diagnostic.base.ui.control.starttile.TileState;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.google.inject.Inject;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001<B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\b\u0010 \u001a\u00020!H\u0014J9\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010,J\u001b\u0010-\u001a\u00020!2\b\u0010.\u001a\u0004\u0018\u00010/H\u00a4@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00100J\b\u00101\u001a\u00020$H&J\u001b\u00102\u001a\u00020!2\b\u00103\u001a\u0004\u0018\u00010+H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00104J\b\u00105\u001a\u000206H&J\u001b\u00107\u001a\u00020!2\b\u00108\u001a\u0004\u0018\u00010\u001dH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00109J\u0012\u0010:\u001a\u00020!2\b\u00108\u001a\u0004\u0018\u00010\u001dH$J\u0019\u0010;\u001a\u00020!2\u0006\u00108\u001a\u00020\u001dH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00109R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\n \u001a*\u0004\u0018\u00010\u00190\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006=",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractStartTileStateManagerBase;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/AbstractUiService;",
         "Lcom/bosch/ebike/diagnostic/common/common/Initializable;",
         "bdPropertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "getBdPropertiesFactory",
         "()Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "doDeactivate",
         "Ljavafx/beans/property/SimpleBooleanProperty;",
         "getDoDeactivate",
         "()Ljavafx/beans/property/SimpleBooleanProperty;",
         "model",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/StartTileModel;",
         "getModel",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/StartTileModel;",
         "setModel",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/StartTileModel;)V",
         "startTileProperty",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/starttile/StartTileProperty;",
         "getStartTileProperty",
         "()Lcom/bosch/ebike/diagnostic/base/ui/control/starttile/StartTileProperty;",
         "startTileTextProperties",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/starttile/StartTileTextProperties;",
         "kotlin.jvm.PlatformType",
         "tileStateFlow",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/starttile/TileState;",
         "getUiParticipantMixin",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "doInit",
         "",
         "doUpdateDisabledButton",
         "buttonLabelText",
         "Ljavafx/beans/binding/StringBinding;",
         "disabledButtonIcon",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;",
         "isButtonDisabled",
         "",
         "disabledActionButtonEvent",
         "Ljavafx/event/EventHandler;",
         "Ljavafx/event/ActionEvent;",
         "(Ljavafx/beans/binding/StringBinding;Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;ZLjavafx/event/EventHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "doUpdateTileState",
         "state",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/States;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/States;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getTileDescription",
         "handleLogin",
         "event",
         "(Ljavafx/event/ActionEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "isVisible",
         "Ljavafx/beans/binding/BooleanExpression;",
         "updateDisabledButton",
         "tileState",
         "(Lcom/bosch/ebike/diagnostic/base/ui/control/starttile/TileState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "updateTileContent",
         "updateTileState",
         "Companion",
         "bdp-ui"
   }
)
public abstract class AbstractStartTileStateManagerBase extends AbstractUiService implements Initializable {
   @NotNull
   public static final AbstractStartTileStateManagerBase.Companion Companion = new AbstractStartTileStateManagerBase.Companion(null);
   @NotNull
   private final BdPropertiesFactory bdPropertiesFactory;
   @NotNull
   private final UiParticipantMixin uiParticipantMixin;
   @Inject
   public StartTileModel model;
   @NotNull
   private final MutableStateFlow<TileState> tileStateFlow;
   private final StartTileTextProperties startTileTextProperties;
   @NotNull
   private final StartTileProperty startTileProperty;
   @NotNull
   private final SimpleBooleanProperty doDeactivate;
   private static final Logger LOGGER = LoggerFactory.getLogger(AbstractStartTileStateManagerBase.class);

   public AbstractStartTileStateManagerBase(@NotNull BdPropertiesFactory bdPropertiesFactory, @NotNull UiParticipantMixin uiParticipantMixin) {
      super(null, 1, null);
      Intrinsics.checkNotNullParameter(bdPropertiesFactory, "bdPropertiesFactory");
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      this.bdPropertiesFactory = bdPropertiesFactory;
      this.uiParticipantMixin = uiParticipantMixin;
      this.tileStateFlow = StateFlowKt.MutableStateFlow(TileState.INVISIBLE);
      this.startTileTextProperties = this.bdPropertiesFactory.createTextProperties(StartTileTextProperties.class);
      this.startTileProperty = new StartTileProperty();
      this.doDeactivate = new SimpleBooleanProperty(false);
      ListenerHandle.createReadableFor(this.doDeactivate, (isDeactivated) -> AbstractStartTileStateManagerBase._init_$lambda$0(this, isDeactivated)).readAndSubscribe();
   }

   @NotNull
   public final BdPropertiesFactory getBdPropertiesFactory() {
      return this.bdPropertiesFactory;
   }

   @NotNull
   public final UiParticipantMixin getUiParticipantMixin() {
      return this.uiParticipantMixin;
   }

   @NotNull
   public final StartTileModel getModel() {
      if (this.model != null) {
         return this.model;
      }

      Intrinsics.throwUninitializedPropertyAccessException("model");
      return null;
   }

   public final void setModel(@NotNull StartTileModel $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.model = $set$$$;
   }

   @NotNull
   public final StartTileProperty getStartTileProperty() {
      return this.startTileProperty;
   }

   @NotNull
   public final SimpleBooleanProperty getDoDeactivate() {
      return this.doDeactivate;
   }

   @Override
   protected void doInit() {
      this.getModel().startSubscriptions();
      FlowKt.launchIn(
         FlowKt.onEach(this.tileStateFlow, new AbstractStartTileStateManagerBase.doInit$1(this, null)),
         CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.distinctUntilChanged(FlowKt.debounce(BusFlowKt.busFlow(this.uiParticipantMixin.getBus(), CurrentState.INSTANCE), 50L)),
            new AbstractStartTileStateManagerBase.doInit$2(this, null)
         ),
         this.getScope()
      );
      ListenerHandle.createReadableFor(this.isVisible(), (unused) -> AbstractStartTileStateManagerBase.doInit$lambda$1(this, unused)).readAndSubscribe();
      // MAC-PORT TEST-MODUS (nicht Bosch-Original): Beim Umschalten des Schalters die Kacheln neu berechnen
      // (gleicher Weg wie bei Sichtbarkeitsaenderung: aktueller CurrentState -> doUpdateTileState).
      TestModus.beobachten((erweitert) -> AbstractStartTileStateManagerBase.doInit$lambda$1(this, erweitert));
   }

   @Nullable
   protected abstract Object doUpdateTileState(@Nullable States state, @NotNull Continuation<? super Unit> $completion);

   @Nullable
   public final Object updateTileState(@NotNull TileState tileState, @NotNull Continuation<? super Unit> $completion) {
      // MAC-PORT TEST-MODUS (nicht Bosch-Original): Nur wenn der Schalter "Test-Modus erweitert" an ist, werden
      // gesperrte Start-Kacheln zum UI-Testen freigeschaltet (VISIBLE). INVISIBLE bleibt unberuehrt, damit keine
      // rollenfremden Kacheln auftauchen. Schalter aus: gesperrt wie im Bosch-Original.
      if (TestModus.erweitert() && tileState != TileState.INVISIBLE) {
         tileState = TileState.VISIBLE;
      }

      Object result = BuildersKt.withContext(this.getJavaFx(), new AbstractStartTileStateManagerBase.updateTileState$2(this, tileState, null), $completion);
      return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
   }

   @NotNull
   public abstract BooleanExpression isVisible();

   @NotNull
   public abstract StringBinding getTileDescription();

   protected abstract void updateTileContent(@Nullable TileState tileState);

   private final Object handleLogin(ActionEvent event, Continuation<? super Unit> $completion) {
      LOGGER.info("Login clicked on start center tile");
      return BuildersKt.withContext(this.getJavaFx(), new AbstractStartTileStateManagerBase.handleLogin$2(this, event, null), $completion);
   }

   private final Object updateDisabledButton(TileState tileState, Continuation<? super Unit> $completion) {
      switch (tileState == null ? -1 : AbstractStartTileStateManagerBase.WhenMappings.$EnumSwitchMapping$0[tileState.ordinal()]) {
         case 1:
         case 2:
         case 3:
            StringBinding loginButtonLabelText = this.startTileTextProperties.disabledActionLogin();
            Intrinsics.checkNotNullExpressionValue(loginButtonLabelText, "startTileTextProperties.disabledActionLogin()");
            Object loginUpdateResult = this.doUpdateDisabledButton(
               loginButtonLabelText,
               BdIcon.MY_BRAND_FRAME,
               TileState.LOGIN_BES2_DISABLED == tileState,
               (event) -> AbstractStartTileStateManagerBase.updateDisabledButton$lambda$2(this, event),
               $completion
            );
            if (loginUpdateResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
               return loginUpdateResult;
            }

            return Unit.INSTANCE;
         case 4:
            StringBinding analyzeConnectionProblemLabelText = this.startTileTextProperties.disabledActionAnalyzeConnectionProblem();
            Intrinsics.checkNotNullExpressionValue(analyzeConnectionProblemLabelText, "startTileTextProperties.\u2026nalyzeConnectionProblem()");
            Object analyzeConnectionUpdateResult = this.doUpdateDisabledButton(analyzeConnectionProblemLabelText, BdIcon.CONNECTION_OFF, true, null, $completion);
            if (analyzeConnectionUpdateResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
               return analyzeConnectionUpdateResult;
            }

            return Unit.INSTANCE;
         case 5:
            StringBinding checkConnectionLabelText = this.startTileTextProperties.disabledActionCheckConnection();
            Intrinsics.checkNotNullExpressionValue(checkConnectionLabelText, "startTileTextProperties.\u2026edActionCheckConnection()");
            Object checkConnectionUpdateResult = this.doUpdateDisabledButton(checkConnectionLabelText, BdIcon.KEYS, false, null, $completion);
            if (checkConnectionUpdateResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
               return checkConnectionUpdateResult;
            }

            return Unit.INSTANCE;
         case 6:
            StringBinding pleaseWaitLabelText = this.startTileTextProperties.disabledActionPleaseWait();
            Intrinsics.checkNotNullExpressionValue(pleaseWaitLabelText, "startTileTextProperties.disabledActionPleaseWait()");
            Object pleaseWaitUpdateResult = this.doUpdateDisabledButton(pleaseWaitLabelText, BdIcon.INFO_I, true, null, $completion);
            if (pleaseWaitUpdateResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
               return pleaseWaitUpdateResult;
            }

            return Unit.INSTANCE;
         case 7:
         case 8:
            StringBinding databaseProblemLabelText = this.startTileTextProperties.disabledActionDatabaseProblem();
            Intrinsics.checkNotNullExpressionValue(databaseProblemLabelText, "startTileTextProperties.\u2026edActionDatabaseProblem()");
            Object databaseProblemUpdateResult = this.doUpdateDisabledButton(databaseProblemLabelText, BdIcon.ALERT_WARNING, true, null, $completion);
            if (databaseProblemUpdateResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
               return databaseProblemUpdateResult;
            }

            return Unit.INSTANCE;
         case 9:
            StringBinding analyzeBctConnectionProblemLabelText = this.startTileTextProperties.disabledActionAnalyzeBctConnectionProblem();
            Intrinsics.checkNotNullExpressionValue(analyzeBctConnectionProblemLabelText, "startTileTextProperties.\u2026yzeBctConnectionProblem()");
            Object analyzeBctConnectionUpdateResult = this.doUpdateDisabledButton(analyzeBctConnectionProblemLabelText, BdIcon.CONNECTION_OFF, true, null, $completion);
            if (analyzeBctConnectionUpdateResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
               return analyzeBctConnectionUpdateResult;
            }

            return Unit.INSTANCE;
         case 10:
            StringBinding missingDongleLabelText = this.startTileTextProperties.disabledReasonProductionNoDongleConnected();
            Intrinsics.checkNotNullExpressionValue(missingDongleLabelText, "startTileTextProperties.\u2026uctionNoDongleConnected()");
            Object missingDongleUpdateResult = this.doUpdateDisabledButton(missingDongleLabelText, BdIcon.LOCK_CLOSED, true, null, $completion);
            if (missingDongleUpdateResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
               return missingDongleUpdateResult;
            }

            return Unit.INSTANCE;
         default:
            Object result = BuildersKt.withContext(this.getJavaFx(), new AbstractStartTileStateManagerBase.updateDisabledButton$3(this, null), $completion);
            return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
      }
   }

   private final Object doUpdateDisabledButton(
      StringBinding buttonLabelText,
      BdIcon disabledButtonIcon,
      boolean isButtonDisabled,
      EventHandler<ActionEvent> disabledActionButtonEvent,
      Continuation<? super Unit> $completion
   ) {
      Object result = BuildersKt.withContext(
         this.getJavaFx(),
         new AbstractStartTileStateManagerBase.doUpdateDisabledButton$2(
            this, buttonLabelText, disabledButtonIcon, isButtonDisabled, disabledActionButtonEvent, null
         ),
         $completion
      );
      return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
   }

   private static final void _init_$lambda$0(AbstractStartTileStateManagerBase this$0, Boolean isDeactivated) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(isDeactivated, "isDeactivated");
      if (isDeactivated) {
         this$0.startTileProperty.deactivationTextProperty().bind(this$0.startTileProperty.descriptionProperty());
      } else {
         this$0.startTileProperty.deactivationTextProperty().unbind();
         this$0.startTileProperty.deactivationTextProperty().set(null);
      }
   }

   private static final void doInit$lambda$1(AbstractStartTileStateManagerBase this$0, Boolean unused) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      States state = this$0.uiParticipantMixin.getBus().read(CurrentState.INSTANCE);
      KotlinBruecke.BuildersKt_launch$default(this$0.getScope(), null, null, new AbstractStartTileStateManagerBase.doInit$3$1(this$0, state, null), 3, null);
   }

   private static final void updateDisabledButton$lambda$2(AbstractStartTileStateManagerBase this$0, ActionEvent event) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      KotlinBruecke.BuildersKt_launch$default(
         this$0.getScope(), null, null, new AbstractStartTileStateManagerBase.updateDisabledButton$2$1(this$0, event, null), 3, null
      );
   }

   public static final Object access$updateDisabledButton(AbstractStartTileStateManagerBase $this, TileState tileState, Continuation $completion) {
      return $this.updateDisabledButton(tileState, $completion);
   }

   public static final MutableStateFlow access$getTileStateFlow$p(AbstractStartTileStateManagerBase $this) {
      return $this.tileStateFlow;
   }

   public static final Object access$handleLogin(AbstractStartTileStateManagerBase $this, ActionEvent event, Continuation $completion) {
      return $this.handleLogin(event, $completion);
   }

   public static final Object access$doUpdateDisabledButton(
      AbstractStartTileStateManagerBase $this,
      StringBinding buttonLabelText,
      BdIcon disabledButtonIcon,
      boolean isButtonDisabled,
      EventHandler disabledActionButtonEvent,
      Continuation $completion
   ) {
      return $this.doUpdateDisabledButton(buttonLabelText, disabledButtonIcon, isButtonDisabled, disabledActionButtonEvent, $completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractStartTileStateManagerBase$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "AbstractStartTileStateManagerBase.kt",
      l = 76,
      i = 0,
      s = "L$0",
      n = "newTileState",
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.AbstractStartTileStateManagerBase$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "newTileState", "Lcom/bosch/ebike/diagnostic/base/ui/control/starttile/TileState;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<TileState, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final AbstractStartTileStateManagerBase this$0;

      doInit$1(AbstractStartTileStateManagerBase $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         TileState newTileState;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               newTileState = (TileState)this.L$0;
               this.this$0.getStartTileProperty().setTileState(newTileState);
               AbstractStartTileStateManagerBase service = this.this$0;
               Continuation continuation = this;
               this.L$0 = newTileState;
               this.label = 1;
               if (AbstractStartTileStateManagerBase.access$updateDisabledButton(service, newTileState, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               newTileState = (TileState)this.L$0;
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         if (newTileState == TileState.VISIBLE) {
            this.this$0.getDoDeactivate().set(false);
            this.this$0.getStartTileProperty().descriptionProperty().bind(this.this$0.getTileDescription());
         }

         this.this$0.updateTileContent(newTileState);
         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         AbstractStartTileStateManagerBase.doInit$1 continuation = new AbstractStartTileStateManagerBase.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull TileState p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractStartTileStateManagerBase.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AbstractStartTileStateManagerBase.kt",
      l = 91,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.AbstractStartTileStateManagerBase$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/States;"}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<States, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final AbstractStartTileStateManagerBase this$0;

      doInit$2(AbstractStartTileStateManagerBase $receiver, Continuation $completion) {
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
               States it = (States)this.L$0;
               if (it != States.LOGGED_IN) {
                  AbstractStartTileStateManagerBase service = this.this$0;
                  Continuation continuation = this;
                  this.label = 1;
                  if (service.doUpdateTileState(it, continuation) == suspended) {
                     return suspended;
                  }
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
         AbstractStartTileStateManagerBase.doInit$2 continuation = new AbstractStartTileStateManagerBase.doInit$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable States p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractStartTileStateManagerBase.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AbstractStartTileStateManagerBase.kt",
      l = 98,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.AbstractStartTileStateManagerBase$doInit$3$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class doInit$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final AbstractStartTileStateManagerBase this$0;
      final States $state;

      doInit$3$1(AbstractStartTileStateManagerBase $receiver, States $state, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$state = $state;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               AbstractStartTileStateManagerBase service = this.this$0;
               States state = this.$state;
               Continuation continuation = this;
               this.label = 1;
               if (service.doUpdateTileState(state, continuation) == suspended) {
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
         return (Continuation<Unit>)(Object)(new AbstractStartTileStateManagerBase.doInit$3$1(this.this$0, this.$state, $completion));
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractStartTileStateManagerBase.doInit$3$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AbstractStartTileStateManagerBase.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.AbstractStartTileStateManagerBase$doUpdateDisabledButton$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class doUpdateDisabledButton$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final AbstractStartTileStateManagerBase this$0;
      final StringBinding $buttonLabelText;
      final BdIcon $disabledButtonIcon;
      final boolean $isButtonDisabled;
      final EventHandler<ActionEvent> $disabledActionButtonEvent;

      doUpdateDisabledButton$2(
         AbstractStartTileStateManagerBase $receiver,
         StringBinding $buttonLabelText,
         BdIcon $disabledButtonIcon,
         boolean $isButtonDisabled,
         EventHandler $disabledActionButtonEvent,
         Continuation $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$buttonLabelText = $buttonLabelText;
         this.$disabledButtonIcon = $disabledButtonIcon;
         this.$isButtonDisabled = $isButtonDisabled;
         this.$disabledActionButtonEvent = $disabledActionButtonEvent;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               this.this$0.getStartTileProperty().getBtnDisabledActionProperty().labelTextProperty().bind(this.$buttonLabelText);
               this.this$0.getStartTileProperty().getBtnDisabledActionProperty().setIcon(this.$disabledButtonIcon);
               this.this$0.getStartTileProperty().getBtnDisabledActionProperty().setDisable(this.$isButtonDisabled);
               this.this$0.getStartTileProperty().getBtnDisabledActionProperty().setOnAction(this.$disabledActionButtonEvent);
               this.this$0.getStartTileProperty().getBtnDisabledActionProperty().visibleProperty().set(true);
               this.this$0.getStartTileProperty().getBtnDisabledActionProperty().managedProperty().set(true);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)(new AbstractStartTileStateManagerBase.doUpdateDisabledButton$2(
            this.this$0, this.$buttonLabelText, this.$disabledButtonIcon, this.$isButtonDisabled, this.$disabledActionButtonEvent, $completion
         ));
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractStartTileStateManagerBase.doUpdateDisabledButton$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AbstractStartTileStateManagerBase.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.AbstractStartTileStateManagerBase$handleLogin$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class handleLogin$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final AbstractStartTileStateManagerBase this$0;
      final ActionEvent $event;

      handleLogin$2(AbstractStartTileStateManagerBase $receiver, ActionEvent $event, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$event = $event;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               this.this$0.getUiParticipantMixin().getBus().rpcSync(DispatchEvent.INSTANCE, Events.TRIGGER);
               Unit result;
               if (this.$event != null) {
                  this.$event.consume();
                  result = Unit.INSTANCE;
               } else {
                  result = null;
               }

               return result;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)(new AbstractStartTileStateManagerBase.handleLogin$2(this.this$0, this.$event, $completion));
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractStartTileStateManagerBase.handleLogin$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AbstractStartTileStateManagerBase.kt",
      l = 126,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.AbstractStartTileStateManagerBase$updateDisabledButton$2$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class updateDisabledButton$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final AbstractStartTileStateManagerBase this$0;
      final ActionEvent $event;

      updateDisabledButton$2$1(AbstractStartTileStateManagerBase $receiver, ActionEvent $event, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$event = $event;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               AbstractStartTileStateManagerBase service = this.this$0;
               ActionEvent event = this.$event;
               Continuation continuation = this;
               this.label = 1;
               if (AbstractStartTileStateManagerBase.access$handleLogin(service, event, continuation) == suspended) {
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
         return (Continuation<Unit>)(Object)(new AbstractStartTileStateManagerBase.updateDisabledButton$2$1(this.this$0, this.$event, $completion));
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractStartTileStateManagerBase.updateDisabledButton$2$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AbstractStartTileStateManagerBase.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.AbstractStartTileStateManagerBase$updateDisabledButton$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class updateDisabledButton$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final AbstractStartTileStateManagerBase this$0;

      updateDisabledButton$3(AbstractStartTileStateManagerBase $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               this.this$0.getStartTileProperty().getBtnDisabledActionProperty().visibleProperty().set(false);
               this.this$0.getStartTileProperty().getBtnDisabledActionProperty().managedProperty().set(false);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)(new AbstractStartTileStateManagerBase.updateDisabledButton$3(this.this$0, $completion));
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractStartTileStateManagerBase.updateDisabledButton$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AbstractStartTileStateManagerBase.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.AbstractStartTileStateManagerBase$updateTileState$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class updateTileState$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final AbstractStartTileStateManagerBase this$0;
      final TileState $tileState;

      updateTileState$2(AbstractStartTileStateManagerBase $receiver, TileState $tileState, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$tileState = $tileState;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               AbstractStartTileStateManagerBase.access$getTileStateFlow$p(this.this$0).setValue(this.$tileState);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)(new AbstractStartTileStateManagerBase.updateTileState$2(this.this$0, this.$tileState, $completion));
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractStartTileStateManagerBase.updateTileState$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings (AbstractStartTileStateManagerBase$WhenMappings)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[TileState.values().length];
         enumSwitchMapping[TileState.LOGIN.ordinal()] = 1;
         enumSwitchMapping[TileState.LOGIN_BES2.ordinal()] = 2;
         enumSwitchMapping[TileState.LOGIN_BES2_DISABLED.ordinal()] = 3;
         enumSwitchMapping[TileState.ANALYZE_CONNECTION_PROBLEM.ordinal()] = 4;
         enumSwitchMapping[TileState.INTERNET_CONNECTION_PROBLEM.ordinal()] = 5;
         enumSwitchMapping[TileState.DATABASE_INITIALIZING.ordinal()] = 6;
         enumSwitchMapping[TileState.DATABASE_GENERAL_INITIALIZATION_ERROR.ordinal()] = 7;
         enumSwitchMapping[TileState.DATABASE_MIGRATION_NEEDED.ordinal()] = 8;
         enumSwitchMapping[TileState.ANALYZE_BCT_CONNECTION_PROBLEM.ordinal()] = 9;
         enumSwitchMapping[TileState.MISSING_HSM.ordinal()] = 10;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
