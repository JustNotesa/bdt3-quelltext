package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.base.ui.control.starttile.StartTileTextProperties;
import com.bosch.ebike.diagnostic.base.ui.control.starttile.TileState;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.bus.InitDone;
import com.bosch.ebike.diagnostic.common.bus.InitializationErrors;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.util.List;
import javafx.beans.binding.StringBinding;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0001\u001eB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0011\u0010\u000f\u001a\u00020\u000eH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J\u001b\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0013J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\f2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0002J\b\u0010\u001a\u001a\u00020\fH\u0002J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0012\u0010\u001c\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractDatabaseTileStateManager;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractStartTileStateManagerBase;",
         "bdPropertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "databaseTileTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractDatabaseTileStateManager$DatabaseTileTextProperties;",
         "startTileTextProperties",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/starttile/StartTileTextProperties;",
         "disableIfDongleMissing",
         "",
         "doInit",
         "",
         "doUpdateTileState",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "state",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/States;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/States;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getTileState",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/starttile/TileState;",
         "dbInitDone",
         "databaseInitErrors",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "isDbInitDone",
         "readDatabaseInitializationErrors",
         "updateTileContent",
         "tileState",
         "DatabaseTileTextProperties",
         "bdp-ui"
   }
)
public abstract class AbstractDatabaseTileStateManager extends AbstractStartTileStateManagerBase {
   @NotNull
   private final AbstractDatabaseTileStateManager.DatabaseTileTextProperties databaseTileTexts;
   @NotNull
   private final StartTileTextProperties startTileTextProperties;

   public AbstractDatabaseTileStateManager(@NotNull BdPropertiesFactory bdPropertiesFactory, @NotNull UiParticipantMixin uiParticipantMixin) {
      super(bdPropertiesFactory, uiParticipantMixin);
      Intrinsics.checkNotNullParameter(bdPropertiesFactory, "bdPropertiesFactory");
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      TextProperties textProperties = bdPropertiesFactory.createTextProperties(AbstractDatabaseTileStateManager.DatabaseTileTextProperties.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026xtProperties::class.java)");
      this.databaseTileTexts = (AbstractDatabaseTileStateManager.DatabaseTileTextProperties)textProperties;
      textProperties = bdPropertiesFactory.createTextProperties(StartTileTextProperties.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026xtProperties::class.java)");
      this.startTileTextProperties = (StartTileTextProperties)textProperties;
   }

   @Override
   protected void doInit() {
      super.doInit();
      FlowKt.launchIn(
         FlowKt.onEach(
            BusFlowKt.busFlow(this.getUiParticipantMixin().getBus(), new InitDone(Database.INSTANCE)),
            new AbstractDatabaseTileStateManager.doInit$1(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            BusFlowKt.busFlow(this.getUiParticipantMixin().getBus(), new InitializationErrors(Database.INSTANCE)),
            new AbstractDatabaseTileStateManager.doInit$2(this, null)
         ),
         this.getScope()
      );
      ListenerHandle.createReadableFor(
         this.getModel().getHasValidCertificate(), value -> AbstractDatabaseTileStateManager.doInit$lambda$0(this, value)
      ).readAndSubscribe();
   }

   private final Object doUpdateTileState(Continuation<? super Unit> $completion) {
      Object result = this.updateTileState(this.getTileState(this.isDbInitDone(), this.readDatabaseInitializationErrors()), $completion);
      return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
   }

   @Nullable
   @Override
   protected Object doUpdateTileState(@Nullable States state, @NotNull Continuation<? super Unit> $completion) {
      return doUpdateTileState$suspendImpl(this, state, $completion);
   }

   static Object doUpdateTileState$suspendImpl(AbstractDatabaseTileStateManager $this, States state, Continuation $completion) {
      Object result = $this.updateTileState($this.getTileState($this.isDbInitDone(), $this.readDatabaseInitializationErrors()), $completion);
      return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
   }

   protected boolean disableIfDongleMissing() {
      return false;
   }

   private final TileState getTileState(boolean dbInitDone, List<? extends ErrorResult> databaseInitErrors) {
      return !this.isVisible().get()
         ? TileState.INVISIBLE
         : (
            this.disableIfDongleMissing() && !this.getModel().getHasValidCertificate().get()
               ? TileState.MISSING_HSM
               : (
                  !dbInitDone
                     ? TileState.DATABASE_INITIALIZING
                     : (
                        (databaseInitErrors != null ? !databaseInitErrors.isEmpty() : false)
                           ? (
                              Intrinsics.areEqual(databaseInitErrors.get(0), Errors.Companion.getMigrationNeeded())
                                 ? TileState.DATABASE_MIGRATION_NEEDED
                                 : TileState.DATABASE_GENERAL_INITIALIZATION_ERROR
                           )
                           : TileState.VISIBLE
                     )
               )
         );
   }

   private final boolean isDbInitDone() {
      return Intrinsics.areEqual(this.getUiParticipantMixin().getBus().read(new InitDone(Database.INSTANCE)), true);
   }

   private final List<ErrorResult> readDatabaseInitializationErrors() {
      List initializationErrors = this.getUiParticipantMixin().getBus().read(new InitializationErrors(Database.INSTANCE));
      if (initializationErrors == null) {
         initializationErrors = CollectionsKt.emptyList();
      }

      return initializationErrors;
   }

   @Override
   protected void updateTileContent(@Nullable TileState tileState) {
      // REKONSTRUIERT aus Bytecode: WhenMappings.$EnumSwitchMapping$0 (TileState) ->
      // DATABASE_INITIALIZING=1, DATABASE_GENERAL_INITIALIZATION_ERROR=2, DATABASE_MIGRATION_NEEDED=3, MISSING_HSM=4
      if (tileState == TileState.DATABASE_INITIALIZING) {
         this.getDoDeactivate().set(true);
         this.getStartTileProperty().descriptionProperty().bind(this.databaseTileTexts.disabledReasonDatabaseIsInitializing());
      } else if (tileState == TileState.DATABASE_GENERAL_INITIALIZATION_ERROR || tileState == TileState.DATABASE_MIGRATION_NEEDED) {
         this.getDoDeactivate().set(true);
         this.getStartTileProperty().descriptionProperty().bind(this.databaseTileTexts.disabledReasonDatabaseError());
      } else if (tileState == TileState.MISSING_HSM) {
         this.getDoDeactivate().set(true);
         this.getStartTileProperty().descriptionProperty().bind(this.startTileTextProperties.disabledReasonProductionNoDongleConnected());
      } else {
         this.getDoDeactivate().set(false);
         this.getStartTileProperty().descriptionProperty().bind(this.getTileDescription());
      }
   }

   private static final void doInit$lambda$0(AbstractDatabaseTileStateManager this$0, Boolean hasValidCertificate) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      KotlinBruecke.BuildersKt_launch$default(this$0.getScope(), null, null, new AbstractDatabaseTileStateManager.doInit$3$1(this$0, null), 3, null);
   }

   public static final Object access$doUpdateTileState(AbstractDatabaseTileStateManager $this, Continuation $completion) {
      return $this.doUpdateTileState($completion);
   }

   @Bundle(tag = "control", prefix = "StartTile")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/startcenter/starttile/AbstractDatabaseTileStateManager$DatabaseTileTextProperties;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "disabledReasonDatabaseError",
            "Ljavafx/beans/binding/StringBinding;",
            "disabledReasonDatabaseIsInitializing",
            "bdp-ui"
      }
   )
   public interface DatabaseTileTextProperties extends TextProperties {
      @NotNull
      StringBinding disabledReasonDatabaseIsInitializing();

      @NotNull
      StringBinding disabledReasonDatabaseError();
   }

   @DebugMetadata(
      f = "AbstractDatabaseTileStateManager.kt",
      l = 43,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.AbstractDatabaseTileStateManager$doInit$1"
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
      final AbstractDatabaseTileStateManager this$0;

      doInit$1(AbstractDatabaseTileStateManager $receiver, Continuation $completion) {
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
               AbstractDatabaseTileStateManager manager = this.this$0;
               Continuation continuation = this;
               this.label = 1;
               if (AbstractDatabaseTileStateManager.access$doUpdateTileState(manager, continuation) == suspended) {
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
         return (Continuation<Unit>)(Object)new AbstractDatabaseTileStateManager.doInit$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractDatabaseTileStateManager.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AbstractDatabaseTileStateManager.kt",
      l = 44,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.AbstractDatabaseTileStateManager$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "", "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;"}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<List<ErrorResult>, Continuation<? super Unit>, Object> {
      int label;
      final AbstractDatabaseTileStateManager this$0;

      doInit$2(AbstractDatabaseTileStateManager $receiver, Continuation $completion) {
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
               AbstractDatabaseTileStateManager manager = this.this$0;
               Continuation continuation = this;
               this.label = 1;
               if (AbstractDatabaseTileStateManager.access$doUpdateTileState(manager, continuation) == suspended) {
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
         return (Continuation<Unit>)(Object)new AbstractDatabaseTileStateManager.doInit$2(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@Nullable List<ErrorResult> p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractDatabaseTileStateManager.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AbstractDatabaseTileStateManager.kt",
      l = 47,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.AbstractDatabaseTileStateManager$doInit$3$1"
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
      final AbstractDatabaseTileStateManager this$0;

      doInit$3$1(AbstractDatabaseTileStateManager $receiver, Continuation $completion) {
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
               AbstractDatabaseTileStateManager manager = this.this$0;
               Continuation continuation = this;
               this.label = 1;
               if (AbstractDatabaseTileStateManager.access$doUpdateTileState(manager, continuation) == suspended) {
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
         return (Continuation<Unit>)(Object)new AbstractDatabaseTileStateManager.doInit$3$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractDatabaseTileStateManager.doInit$3$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
