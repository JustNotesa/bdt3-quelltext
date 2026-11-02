package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.BbpSpecialStates;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.Status;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.Methods.ReinitBattery;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.Methods.StartBctAction;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctBatterySpecialState;
import com.google.inject.Inject;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0016B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0012\u0010\r\u001a\u00020\u000e8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/componentpanel/BctComponentTileModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "bbpSpecialStateProperty",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctBatterySpecialState;",
         "getBbpSpecialStateProperty",
         "()Ljavafx/beans/property/ObjectProperty;",
         "bctStatusInfoProperty",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "getBctStatusInfoProperty",
         "popupProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctPopupProvider;",
         "checkSavedDataAndStartBctAction",
         "",
         "bctAction",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctAction;",
         "startBctAction",
         "startSubscriptions",
         "Companion",
         "Provider",
         "eds-bdp-ui-bct"
   }
)
public final class BctComponentTileModel extends BdModel {
   @NotNull
   public static final BctComponentTileModel.Companion Companion = new BctComponentTileModel.Companion(null);
   @NotNull
   private final UiParticipantMixin uiParticipantMixin;
   @Inject
   private BctPopupProvider popupProvider;
   @NotNull
   private final ObjectProperty<BctBatterySpecialState> bbpSpecialStateProperty;
   @NotNull
   private final ObjectProperty<BctStatusInfo> bctStatusInfoProperty;
   private static final Logger LOGGER = LoggerFactory.getLogger(BctComponentTileModel.class);

   @Inject
   public BctComponentTileModel(@NotNull UiParticipantMixin uiParticipantMixin) {
      super();
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      this.uiParticipantMixin = uiParticipantMixin;
      this.bbpSpecialStateProperty = new SimpleObjectProperty<>();
      this.bctStatusInfoProperty = new SimpleObjectProperty<>();
   }

   @NotNull
   public final ObjectProperty<BctBatterySpecialState> getBbpSpecialStateProperty() {
      return this.bbpSpecialStateProperty;
   }

   @NotNull
   public final ObjectProperty<BctStatusInfo> getBctStatusInfoProperty() {
      return this.bctStatusInfoProperty;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(
         FlowKt.onEach(
            UiFlowUtils.INSTANCE.getNotNullConflatedFlow(this.uiParticipantMixin, Status.INSTANCE), new BctComponentTileModel.startSubscriptions$1(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            UiFlowUtils.INSTANCE.getNotNullConflatedFlow(this.uiParticipantMixin, BbpSpecialStates.INSTANCE),
            new BctComponentTileModel.startSubscriptions$2(this, null)
         ),
         this.getScope()
      );
   }

   public final void checkSavedDataAndStartBctAction(@NotNull BctAction bctAction) {
      Intrinsics.checkNotNullParameter(bctAction, "bctAction");
      if (this.bbpSpecialStateProperty.get() == BctBatterySpecialState.STORED_DATA) {
         BctPopupProvider popupProviderValue = this.popupProvider;
         if (this.popupProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupProvider");
            popupProviderValue = null;
         }

         popupProviderValue.getBctResetSavedDataPopup(confirmation -> BctComponentTileModel.checkSavedDataAndStartBctAction$lambda$0(this, bctAction, confirmation)).show();
      } else {
         this.startBctAction(bctAction);
      }
   }

   private final void startBctAction(BctAction bctAction) {
      this.uiParticipantMixin.getBus().rpcAsync(StartBctAction.INSTANCE, bctAction).thenAccept(it -> BctComponentTileModel.startBctAction$lambda$2(bctAction, it));
   }

   private static final void checkSavedDataAndStartBctAction$lambda$0(BctComponentTileModel this$0, BctAction $bctAction, boolean confirmation) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($bctAction, "$bctAction");
      if (Intrinsics.areEqual(Boolean.TRUE, confirmation)) {
         this$0.uiParticipantMixin.getBus().rpcSync(ReinitBattery.INSTANCE);
         this$0.startBctAction($bctAction);
      }
   }

   private static final void startBctAction$lambda$2$lambda$1(BctAction $bctAction, ErrorResult bctError) {
      Intrinsics.checkNotNullParameter($bctAction, "$bctAction");
      LOGGER.error("Error during start {}: {}.", $bctAction, bctError);
   }

   private static final void startBctAction$lambda$2(BctAction $bctAction, Either it) {
      Intrinsics.checkNotNullParameter($bctAction, "$bctAction");
      it.handleLeft(bctError -> BctComponentTileModel.startBctAction$lambda$2$lambda$1($bctAction, (ErrorResult)bctError));
   }

   public static final CoroutineDispatcher access$getJavaFx(BctComponentTileModel $this) {
      return $this.getJavaFx();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/componentpanel/BctComponentTileModel$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-bdp-ui-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/componentpanel/BctComponentTileModel$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/componentpanel/BctComponentTileModel;",
            "eds-bdp-ui-bct"
      }
   )
   public interface Provider {
      @NotNull
      BctComponentTileModel get();
   }

   @DebugMetadata(
      f = "BctComponentTileModel.kt",
      l = 47,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctComponentTileModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<BctStatusInfo, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctComponentTileModel this$0;

      startSubscriptions$1(BctComponentTileModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BctStatusInfo it = (BctStatusInfo)this.L$0;
               CoroutineContext javaFxContext = BctComponentTileModel.access$getJavaFx(this.this$0);
               Function2 block = new BctComponentTileModel.startSubscriptions$1.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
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
         BctComponentTileModel.startSubscriptions$1 continuation = new BctComponentTileModel.startSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BctStatusInfo p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctComponentTileModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctComponentTileModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctComponentTileModel$startSubscriptions$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BctComponentTileModel this$0;
         final BctStatusInfo $it;

         $1(BctComponentTileModel $receiver, BctStatusInfo $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getBctStatusInfoProperty().set(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BctComponentTileModel.startSubscriptions$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctComponentTileModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BctComponentTileModel.kt",
      l = 51,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctComponentTileModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctBatterySpecialState;"}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function2<BctBatterySpecialState, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctComponentTileModel this$0;

      startSubscriptions$2(BctComponentTileModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BctBatterySpecialState it = (BctBatterySpecialState)this.L$0;
               CoroutineContext javaFxContext = BctComponentTileModel.access$getJavaFx(this.this$0);
               Function2 block = new BctComponentTileModel.startSubscriptions$2.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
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
         BctComponentTileModel.startSubscriptions$2 continuation = new BctComponentTileModel.startSubscriptions$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BctBatterySpecialState p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctComponentTileModel.startSubscriptions$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctComponentTileModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctComponentTileModel$startSubscriptions$2$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BctComponentTileModel this$0;
         final BctBatterySpecialState $it;

         $1(BctComponentTileModel $receiver, BctBatterySpecialState $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getBbpSpecialStateProperty().set(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BctComponentTileModel.startSubscriptions$2.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctComponentTileModel.startSubscriptions$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
