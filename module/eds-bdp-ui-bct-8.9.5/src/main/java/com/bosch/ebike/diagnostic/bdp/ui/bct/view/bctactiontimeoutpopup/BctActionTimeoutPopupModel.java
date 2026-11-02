package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactiontimeoutpopup;

import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.DisconnectTimeout;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.Methods.StopBctAction;
import com.google.inject.Inject;
import javafx.beans.property.SimpleIntegerProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0006\u0010\r\u001a\u00020\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bctactiontimeoutpopup/BctActionTimeoutPopupModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "remainingTimeProperty",
         "Ljavafx/beans/property/SimpleIntegerProperty;",
         "getRemainingTimeProperty",
         "()Ljavafx/beans/property/SimpleIntegerProperty;",
         "setRemainingTimeProperty",
         "(Ljavafx/beans/property/SimpleIntegerProperty;)V",
         "startSubscriptions",
         "",
         "stopBctAction",
         "eds-bdp-ui-bct"
   }
)
public final class BctActionTimeoutPopupModel extends BdModel {
   @NotNull
   private final UiParticipantMixin uiParticipantMixin;
   @NotNull
   private SimpleIntegerProperty remainingTimeProperty;

   @Inject
   public BctActionTimeoutPopupModel(@NotNull UiParticipantMixin uiParticipantMixin) {
      super();
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      this.uiParticipantMixin = uiParticipantMixin;
      this.remainingTimeProperty = new SimpleIntegerProperty(0);
   }

   @NotNull
   public final SimpleIntegerProperty getRemainingTimeProperty() {
      return this.remainingTimeProperty;
   }

   public final void setRemainingTimeProperty(@NotNull SimpleIntegerProperty $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.remainingTimeProperty = $set$$$;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), this.getJavaFx(), null, new BctActionTimeoutPopupModel.startSubscriptions$1(this, null), 2, null);
   }

   public final void stopBctAction() {
      this.uiParticipantMixin.getBus().rpcSync(StopBctAction.INSTANCE, Unit.INSTANCE).handleLeft(BctActionTimeoutPopupModel::stopBctAction$lambda$0);
   }

   private static final void stopBctAction$lambda$0(ErrorResult bctError) {
      AbstractService.Companion.getLOGGER().error("Error during stopping bct action. {}.", bctError);
   }

   public static final UiParticipantMixin access$getUiParticipantMixin$p(BctActionTimeoutPopupModel $this) {
      return $this.uiParticipantMixin;
   }

   @DebugMetadata(
      f = "BctActionTimeoutPopupModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactiontimeoutpopup.BctActionTimeoutPopupModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final BctActionTimeoutPopupModel this$0;

      startSubscriptions$1(BctActionTimeoutPopupModel $receiver, Continuation $completion) {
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
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               FlowKt.launchIn(
                  FlowKt.onEach(
                     BusFlowKt.busFlow(BctActionTimeoutPopupModel.access$getUiParticipantMixin$p(this.this$0).getBus(), DisconnectTimeout.INSTANCE),
                     new BctActionTimeoutPopupModel.startSubscriptions$1.$1(this.this$0, null)
                  ),
                  $this$launch
               );
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BctActionTimeoutPopupModel.startSubscriptions$1 continuation = new BctActionTimeoutPopupModel.startSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctActionTimeoutPopupModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctActionTimeoutPopupModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactiontimeoutpopup.BctActionTimeoutPopupModel$startSubscriptions$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
         d2 = {"<anonymous>", "", "it", ""}
      )
      static final class $1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final BctActionTimeoutPopupModel this$0;

         $1(BctActionTimeoutPopupModel $receiver, Continuation $completion) {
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
                  Integer it = (Integer)this.L$0;
                  this.this$0.getRemainingTimeProperty().setValue(it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            BctActionTimeoutPopupModel.startSubscriptions$1.$1 continuation = new BctActionTimeoutPopupModel.startSubscriptions$1.$1(this.this$0, $completion);
            continuation.L$0 = value;
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@Nullable Integer p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctActionTimeoutPopupModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
