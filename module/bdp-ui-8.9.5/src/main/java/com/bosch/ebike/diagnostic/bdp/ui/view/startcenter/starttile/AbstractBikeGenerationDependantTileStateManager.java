package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.usb.Bes2BikeConnectionState.DataPoints.Bes2Pid;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.DataPoints.CurrentState;
import com.bosch.ebike.diagnostic.base.ui.control.starttile.TileState;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.service.GenerationService;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleBooleanProperty;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001(B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\u0011\u0010\u0015\u001a\u00020\u0014H\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J\u001b\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0019J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010#\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010$\u001a\u00020%H\u0016J\u0012\u0010&\u001a\u00020\u00142\b\u0010'\u001a\u0004\u0018\u00010\u0011H\u0014R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006)",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractBikeGenerationDependantTileStateManager;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractStartTileStateManagerBase;",
         "bdPropertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "generationService",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "bes2Pid",
         "",
         "Ljava/lang/Short;",
         "bikeGenerationStartTileTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractBikeGenerationDependantTileStateManager$BikeGenerationStartTileTextProperties;",
         "bes2DisabledWorkaround",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/starttile/TileState;",
         "bes2Workaround",
         "doInit",
         "",
         "doUpdateTileState",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "state",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/States;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/States;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "bikeGeneration",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "(Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/States;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getBikeGenerationFilteredByFeatureFlag",
         "getConnectionProblemState",
         "getTileState",
         "handleIbdState",
         "states",
         "handleOemAdminAndSpState",
         "handleOemWorkerState",
         "isVisible",
         "Ljavafx/beans/binding/BooleanExpression;",
         "updateTileContent",
         "tileState",
         "BikeGenerationStartTileTextProperties",
         "bdp-ui"
   }
)
public abstract class AbstractBikeGenerationDependantTileStateManager extends AbstractStartTileStateManagerBase {
   @NotNull
   private final GenerationService generationService;
   @NotNull
   private final Settings settings;
   @Nullable
   private Short bes2Pid;
   @NotNull
   private final AbstractBikeGenerationDependantTileStateManager.BikeGenerationStartTileTextProperties bikeGenerationStartTileTexts;

   public AbstractBikeGenerationDependantTileStateManager(
      @NotNull BdPropertiesFactory bdPropertiesFactory,
      @NotNull GenerationService generationService,
      @NotNull UiParticipantMixin uiParticipantMixin,
      @NotNull Settings settings
   ) {
      super(bdPropertiesFactory, uiParticipantMixin);
      Intrinsics.checkNotNullParameter(bdPropertiesFactory, "bdPropertiesFactory");
      Intrinsics.checkNotNullParameter(generationService, "generationService");
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      Intrinsics.checkNotNullParameter(settings, "settings");
      this.generationService = generationService;
      this.settings = settings;
      TextProperties textProperties = bdPropertiesFactory.createTextProperties(
         AbstractBikeGenerationDependantTileStateManager.BikeGenerationStartTileTextProperties.class
      );
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026xtProperties::class.java)");
      this.bikeGenerationStartTileTexts = (AbstractBikeGenerationDependantTileStateManager.BikeGenerationStartTileTextProperties)textProperties;
   }

   @Override
   protected void doInit() {
      super.doInit();
      FlowKt.launchIn(
         FlowKt.onEach(
            BusFlowKt.busFlow(this.getUiParticipantMixin().getBus(), Bes2Pid.INSTANCE),
            new AbstractBikeGenerationDependantTileStateManager.doInit$1(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.generationService.getGeneration(), new AbstractBikeGenerationDependantTileStateManager.doInit$2(this, null)), this.getScope()
      );
   }

   @Override
   protected void updateTileContent(@Nullable TileState tileState) {
      // REKONSTRUIERT aus Bytecode: WhenMappings.$EnumSwitchMapping$0 (TileState) ->
      // LOGIN_BES2=1, LOGIN_BES2_DISABLED=2, LOGIN=3, ANALYZE_CONNECTION_PROBLEM=4, INTERNET_CONNECTION_PROBLEM=5
      if (tileState == TileState.LOGIN_BES2 || tileState == TileState.LOGIN_BES2_DISABLED) {
         this.getDoDeactivate().set(true);
         this.getStartTileProperty().descriptionProperty().bind(this.bikeGenerationStartTileTexts.disabledReasonBes2NotLoggedIn());
      } else if (tileState == TileState.LOGIN) {
         this.getDoDeactivate().set(false);
         this.getStartTileProperty().descriptionProperty().bind(this.bikeGenerationStartTileTexts.disabledReasonDiagnosticNotLoggedIn());
      } else if (tileState == TileState.ANALYZE_CONNECTION_PROBLEM) {
         this.getDoDeactivate().set(true);
         this.getStartTileProperty().descriptionProperty().bind(this.bikeGenerationStartTileTexts.disabledReasonDiagnosticNoEbikeConnected());
      } else if (tileState == TileState.INTERNET_CONNECTION_PROBLEM) {
         this.getDoDeactivate().set(true);
         this.getStartTileProperty().descriptionProperty().bind(this.bikeGenerationStartTileTexts.disabledReasonDiagnosticNoInternetConnection());
      } else {
         this.getDoDeactivate().set(false);
         this.getStartTileProperty().descriptionProperty().bind(this.getTileDescription());
      }
   }

   @NotNull
   public final TileState getTileState(@NotNull BikeGeneration bikeGeneration, @Nullable States state) {
      Intrinsics.checkNotNullParameter(bikeGeneration, "bikeGeneration");

      // REKONSTRUIERT aus Bytecode: WhenMappings.$EnumSwitchMapping$1 (States) ->
      // LOGGED_IN_IBD=1, LOGGED_OUT_IBD=2, LOGIN_FAILED_IBD=3, OFFLINE_MODE_IBD=4, LOGGED_IN_OEM=5, LOGGED_OUT_OEM=6,
      // LOGIN_FAILED_OEM=7, OFFLINE_MODE_OEM=8, LOGGED_IN_SP=9, LOGGED_OUT_SP=10, LOGIN_FAILED_SP=11,
      // ROLE_UNKNOWN_OEM_WORKER_NO_DONGLE=12, OFFLINE_MODE_WORKER=13, LOGGED_IN_OEM_WORKER=14
      if (state == States.LOGGED_IN_IBD
         || state == States.LOGGED_OUT_IBD
         || state == States.LOGIN_FAILED_IBD
         || state == States.OFFLINE_MODE_IBD) {
         return this.handleIbdState(state, this.getBikeGenerationFilteredByFeatureFlag(bikeGeneration));
      } else if (state == States.LOGGED_IN_OEM
         || state == States.LOGGED_OUT_OEM
         || state == States.LOGIN_FAILED_OEM
         || state == States.OFFLINE_MODE_OEM
         || state == States.LOGGED_IN_SP
         || state == States.LOGGED_OUT_SP
         || state == States.LOGIN_FAILED_SP) {
         return this.handleOemAdminAndSpState(state, this.getBikeGenerationFilteredByFeatureFlag(bikeGeneration));
      } else if (state == States.ROLE_UNKNOWN_OEM_WORKER_NO_DONGLE
         || state == States.OFFLINE_MODE_WORKER
         || state == States.LOGGED_IN_OEM_WORKER) {
         return this.handleOemWorkerState(state, this.getBikeGenerationFilteredByFeatureFlag(bikeGeneration));
      } else {
         return TileState.INVISIBLE;
      }
   }

   private final TileState handleIbdState(States states, BikeGeneration bikeGeneration) {
      Pair stateAndGeneration = TuplesKt.to(states, bikeGeneration);
      return Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_IN_IBD, BikeGeneration.BES2))
         ? TileState.VISIBLE
         : (
            Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_IN_IBD, BikeGeneration.BES3))
               ? TileState.VISIBLE
               : (
                  Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_OUT_IBD, BikeGeneration.BES2))
                     ? TileState.LOGIN_BES2
                     : (
                        Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_OUT_IBD, BikeGeneration.NONE))
                           ? this.bes2Workaround()
                           : (
                              Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_OUT_IBD, BikeGeneration.BES3))
                                 ? TileState.LOGIN
                                 : (
                                    Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGIN_FAILED_IBD, BikeGeneration.BES2))
                                       ? TileState.LOGIN_BES2
                                       : (
                                          Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGIN_FAILED_IBD, BikeGeneration.NONE))
                                             ? this.bes2Workaround()
                                             : (
                                                Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGIN_FAILED_IBD, BikeGeneration.BES3))
                                                   ? TileState.LOGIN
                                                   : (
                                                      Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.OFFLINE_MODE_IBD, BikeGeneration.BES2))
                                                         ? TileState.LOGIN_BES2
                                                         : (
                                                            Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.OFFLINE_MODE_IBD, BikeGeneration.NONE))
                                                               ? this.bes2Workaround()
                                                               : (
                                                                  Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.OFFLINE_MODE_IBD, BikeGeneration.BES3))
                                                                     ? TileState.LOGIN
                                                                     : this.getConnectionProblemState(bikeGeneration)
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
   }

   private final TileState handleOemAdminAndSpState(States states, BikeGeneration bikeGeneration) {
      Pair stateAndGeneration = TuplesKt.to(states, bikeGeneration);
      return Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_IN_OEM, BikeGeneration.BES3))
         ? TileState.VISIBLE
         : (
            Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_OUT_OEM, BikeGeneration.BES3))
               ? TileState.VISIBLE
               : (
                  Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGIN_FAILED_OEM, BikeGeneration.BES3))
                     ? TileState.VISIBLE
                     : (
                        Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.OFFLINE_MODE_OEM, BikeGeneration.BES3))
                           ? TileState.VISIBLE
                           : (
                              Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_IN_OEM, BikeGeneration.BES2))
                                 ? TileState.VISIBLE
                                 : (
                                    Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_OUT_OEM, BikeGeneration.BES2))
                                       ? TileState.LOGIN_BES2
                                       : (
                                          Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_OUT_OEM, BikeGeneration.NONE))
                                             ? this.bes2Workaround()
                                             : (
                                                Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGIN_FAILED_OEM, BikeGeneration.BES2))
                                                   ? TileState.LOGIN_BES2
                                                   : (
                                                      Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGIN_FAILED_OEM, BikeGeneration.NONE))
                                                         ? this.bes2Workaround()
                                                         : (
                                                            Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.OFFLINE_MODE_OEM, BikeGeneration.BES2))
                                                               ? TileState.LOGIN_BES2
                                                               : (
                                                                  Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.OFFLINE_MODE_OEM, BikeGeneration.NONE))
                                                                     ? this.bes2Workaround()
                                                                     : (
                                                                        Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_IN_SP, BikeGeneration.BES2))
                                                                           ? TileState.VISIBLE
                                                                           : (
                                                                              Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_IN_SP, BikeGeneration.BES3))
                                                                                 ? TileState.VISIBLE
                                                                                 : (
                                                                                    Intrinsics.areEqual(
                                                                                          stateAndGeneration, TuplesKt.to(States.LOGGED_OUT_SP, BikeGeneration.BES3)
                                                                                       )
                                                                                       ? TileState.VISIBLE
                                                                                       : (
                                                                                          Intrinsics.areEqual(
                                                                                                stateAndGeneration, TuplesKt.to(States.LOGGED_OUT_SP, BikeGeneration.BES2)
                                                                                             )
                                                                                             ? TileState.LOGIN_BES2
                                                                                             : (
                                                                                                Intrinsics.areEqual(
                                                                                                      stateAndGeneration,
                                                                                                      TuplesKt.to(States.LOGGED_OUT_SP, BikeGeneration.NONE)
                                                                                                   )
                                                                                                   ? this.bes2Workaround()
                                                                                                   : (
                                                                                                      Intrinsics.areEqual(
                                                                                                            stateAndGeneration,
                                                                                                            TuplesKt.to(
                                                                                                               States.LOGIN_FAILED_SP, BikeGeneration.BES3
                                                                                                            )
                                                                                                         )
                                                                                                         ? TileState.VISIBLE
                                                                                                         : (
                                                                                                            Intrinsics.areEqual(
                                                                                                                  stateAndGeneration,
                                                                                                                  TuplesKt.to(
                                                                                                                     States.LOGIN_FAILED_SP,
                                                                                                                     BikeGeneration.BES2
                                                                                                                  )
                                                                                                               )
                                                                                                               ? TileState.LOGIN_BES2
                                                                                                               : (
                                                                                                                  Intrinsics.areEqual(
                                                                                                                        stateAndGeneration,
                                                                                                                        TuplesKt.to(
                                                                                                                           States.LOGIN_FAILED_SP,
                                                                                                                           BikeGeneration.NONE
                                                                                                                        )
                                                                                                                     )
                                                                                                                     ? this.bes2Workaround()
                                                                                                                     : this.getConnectionProblemState(
                                                                                                                        bikeGeneration
                                                                                                                     )
                                                                                                               )
                                                                                                         )
                                                                                                   )
                                                                                             )
                                                                                       )
                                                                                 )
                                                                           )
                                                                     )
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
   }

   private final TileState handleOemWorkerState(States states, BikeGeneration bikeGeneration) {
      if (!this.settings.get(Setting.DiagnosticTileEnabledForWorker)) {
         return TileState.INVISIBLE;
      }

      Pair stateAndGeneration = TuplesKt.to(states, bikeGeneration);
      return Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_IN_OEM_WORKER, BikeGeneration.BES2))
         ? TileState.VISIBLE
         : (
            Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.ROLE_UNKNOWN_OEM_WORKER_NO_DONGLE, BikeGeneration.BES2))
               ? TileState.LOGIN_BES2_DISABLED
               : (
                  Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.ROLE_UNKNOWN_OEM_WORKER_NO_DONGLE, BikeGeneration.NONE))
                     ? this.bes2DisabledWorkaround()
                     : (
                        Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.OFFLINE_MODE_WORKER, BikeGeneration.BES2))
                           ? TileState.LOGIN_BES2_DISABLED
                           : (
                              Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.OFFLINE_MODE_WORKER, BikeGeneration.NONE))
                                 ? this.bes2DisabledWorkaround()
                                 : (
                                    Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.LOGGED_IN_OEM_WORKER, BikeGeneration.BES3))
                                       ? TileState.VISIBLE
                                       : (
                                          Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.ROLE_UNKNOWN_OEM_WORKER_NO_DONGLE, BikeGeneration.BES3))
                                             ? TileState.VISIBLE
                                             : (
                                                Intrinsics.areEqual(stateAndGeneration, TuplesKt.to(States.OFFLINE_MODE_WORKER, BikeGeneration.BES3))
                                                   ? TileState.VISIBLE
                                                   : this.getConnectionProblemState(bikeGeneration)
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
   }

   private final TileState bes2Workaround() {
      return this.bes2Pid != null && this.settings.get(Setting.NativeBes2Diagnosis) ? TileState.LOGIN_BES2 : TileState.ANALYZE_CONNECTION_PROBLEM;
   }

   private final TileState bes2DisabledWorkaround() {
      return this.bes2Pid != null && this.settings.get(Setting.NativeBes2Diagnosis) ? TileState.LOGIN_BES2_DISABLED : TileState.ANALYZE_CONNECTION_PROBLEM;
   }

   private final TileState getConnectionProblemState(BikeGeneration bikeGeneration) {
      BikeGeneration[] knownGenerations = new BikeGeneration[]{BikeGeneration.BES2, BikeGeneration.BES3};
      return !CollectionsKt.listOf(knownGenerations).contains(bikeGeneration) ? TileState.ANALYZE_CONNECTION_PROBLEM : TileState.INVISIBLE;
   }

   private final BikeGeneration getBikeGenerationFilteredByFeatureFlag(BikeGeneration bikeGeneration) {
      // REKONSTRUIERT aus Bytecode: WhenMappings.$EnumSwitchMapping$2 (BikeGeneration) -> BES2=1
      return bikeGeneration == BikeGeneration.BES2
         ? (this.settings.get(Setting.NativeBes2Diagnosis) ? BikeGeneration.BES2 : BikeGeneration.NONE)
         : bikeGeneration;
   }

   private final Object doUpdateTileState(BikeGeneration bikeGeneration, States state, Continuation<? super Unit> $completion) {
      Object result = this.updateTileState(this.getTileState(bikeGeneration, state), $completion);
      return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
   }

   static Object doUpdateTileState$default(
      AbstractBikeGenerationDependantTileStateManager instance, BikeGeneration bikeGeneration, States state, Continuation completion, int mask, Object marker
   ) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doUpdateTileState");
      }

      if ((mask & 2) != 0) {
         state = instance.getUiParticipantMixin().getBus().read(CurrentState.INSTANCE);
      }

      return instance.doUpdateTileState(bikeGeneration, state, completion);
   }

   @Nullable
   protected final Object doUpdateTileState(@NotNull Continuation<? super Unit> $completion) {
      Object result = doUpdateTileState$default(this, this.generationService.getGeneration().getValue(), null, $completion, 2, null);
      return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
   }

   @Nullable
   @Override
   protected Object doUpdateTileState(@Nullable States state, @NotNull Continuation<? super Unit> $completion) {
      return doUpdateTileState$suspendImpl(this, state, $completion);
   }

   static Object doUpdateTileState$suspendImpl(AbstractBikeGenerationDependantTileStateManager $this, States state, Continuation $completion) {
      Object result = $this.doUpdateTileState($this.generationService.getGeneration().getValue(), state, $completion);
      return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
   }

   @NotNull
   @Override
   public BooleanExpression isVisible() {
      return new SimpleBooleanProperty(true);
   }

   public static final void access$setBes2Pid$p(AbstractBikeGenerationDependantTileStateManager $this, Short $set$$$) {
      $this.bes2Pid = $set$$$;
   }

   public static final Object access$doUpdateTileState(
      AbstractBikeGenerationDependantTileStateManager $this, BikeGeneration bikeGeneration, States state, Continuation $completion
   ) {
      return $this.doUpdateTileState(bikeGeneration, state, $completion);
   }

   @Bundle(tag = "control", prefix = "StartTile")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractBikeGenerationDependantTileStateManager$BikeGenerationStartTileTextProperties;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "disabledReasonBes2NotLoggedIn",
            "Ljavafx/beans/binding/StringBinding;",
            "disabledReasonDiagnosticNoEbikeConnected",
            "disabledReasonDiagnosticNoInternetConnection",
            "disabledReasonDiagnosticNotLoggedIn",
            "bdp-ui"
      }
   )
   public interface BikeGenerationStartTileTextProperties extends TextProperties {
      @NotNull
      StringBinding disabledReasonBes2NotLoggedIn();

      @NotNull
      StringBinding disabledReasonDiagnosticNotLoggedIn();

      @NotNull
      StringBinding disabledReasonDiagnosticNoEbikeConnected();

      @NotNull
      StringBinding disabledReasonDiagnosticNoInternetConnection();
   }

   @DebugMetadata(
      f = "AbstractBikeGenerationDependantTileStateManager.kt",
      l = 51,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.AbstractBikeGenerationDependantTileStateManager$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\n\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<Short, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final AbstractBikeGenerationDependantTileStateManager this$0;

      doInit$1(AbstractBikeGenerationDependantTileStateManager $receiver, Continuation $completion) {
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
               Short it = (Short)this.L$0;
               AbstractBikeGenerationDependantTileStateManager.access$setBes2Pid$p(this.this$0, it);
               AbstractBikeGenerationDependantTileStateManager manager = this.this$0;
               Continuation continuation = this;
               this.label = 1;
               if (manager.doUpdateTileState(continuation) == suspended) {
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
         AbstractBikeGenerationDependantTileStateManager.doInit$1 continuation = new AbstractBikeGenerationDependantTileStateManager.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Short p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractBikeGenerationDependantTileStateManager.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AbstractBikeGenerationDependantTileStateManager.kt",
      l = 56,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.AbstractBikeGenerationDependantTileStateManager$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;"}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<BikeGeneration, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final AbstractBikeGenerationDependantTileStateManager this$0;

      doInit$2(AbstractBikeGenerationDependantTileStateManager $receiver, Continuation $completion) {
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
               BikeGeneration it = (BikeGeneration)this.L$0;
               AbstractBikeGenerationDependantTileStateManager manager = this.this$0;
               Continuation continuation = this;
               this.label = 1;
               if (AbstractBikeGenerationDependantTileStateManager.doUpdateTileState$default(manager, it, null, continuation, 2, null) == suspended) {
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
         AbstractBikeGenerationDependantTileStateManager.doInit$2 continuation = new AbstractBikeGenerationDependantTileStateManager.doInit$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BikeGeneration p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractBikeGenerationDependantTileStateManager.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
