package com.bosch.ebike.diagnostic.bdp.ui.service.listener;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.google.inject.Inject;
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
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/listener/BrcProgressListener;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/AbstractUiService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "popupProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/contract/popup/BdPopupProvider;",
         "bikeFlashService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/bdp/ui/contract/popup/BdPopupProvider;Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;)V",
         "popup",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/BdPopupControl;",
         "Ljava/lang/Void;",
         "doInit",
         "",
         "doShutdown",
         "updateProgress",
         "update",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/Bes3BikeUpdate;",
         "bdp-ui"
   }
)
public final class BrcProgressListener extends AbstractUiService {
   @NotNull
   private final Bus bus;
   @NotNull
   private final BdPopupProvider popupProvider;
   @NotNull
   private final BikeFlashService bikeFlashService;
   @Nullable
   private BdPopupControl<Void> popup;

   @Inject
   private BrcProgressListener(Bus bus, BdPopupProvider popupProvider, BikeFlashService bikeFlashService) {
      super(CollectionsKt.listOf(bikeFlashService));
      this.bus = bus;
      this.popupProvider = popupProvider;
      this.bikeFlashService = bikeFlashService;
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(FlowKt.onEach(this.bikeFlashService.getCurrentProgress(), new BrcProgressListener.doInit$1(this, null)), this.getScope());
   }

   @Override
   public void doShutdown() {
      super.doShutdown();
      this.updateProgress(null);
   }

   public final void updateProgress(@Nullable Bes3BikeUpdate update) {
      if (this.popup != null) {
         KotlinBruecke.BuildersKt_launch$default(this.getScope(), this.getJavaFx(), null, new BrcProgressListener.updateProgress$1(this, null), 2, null);
      }

      if (update != null) {
         KotlinBruecke.BuildersKt_launch$default(this.getScope(), this.getJavaFx(), null, new BrcProgressListener.updateProgress$2(this, update, null), 2, null);
      }
   }

   public static final BdPopupControl access$getPopup$p(BrcProgressListener $this) {
      return $this.popup;
   }

   public static final void access$setPopup$p(BrcProgressListener $this, BdPopupControl $set$$$) {
      $this.popup = $set$$$;
   }

   public static final BdPopupProvider access$getPopupProvider$p(BrcProgressListener $this) {
      return $this.popupProvider;
   }

   @DebugMetadata(
      f = "BrcProgressListener.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.service.listener.BrcProgressListener$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/Bes3BikeUpdate;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<Bes3BikeUpdate, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BrcProgressListener this$0;

      doInit$1(BrcProgressListener $receiver, Continuation $completion) {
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
               Bes3BikeUpdate it = (Bes3BikeUpdate)this.L$0;
               this.this$0.updateProgress(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BrcProgressListener.doInit$1 continuation = new BrcProgressListener.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes3BikeUpdate p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcProgressListener.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BrcProgressListener.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.service.listener.BrcProgressListener$updateProgress$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class updateProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BrcProgressListener this$0;

      updateProgress$1(BrcProgressListener $receiver, Continuation $completion) {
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
               BdPopupControl currentPopup = BrcProgressListener.access$getPopup$p(this.this$0);
               Intrinsics.checkNotNull(currentPopup);
               currentPopup.close(null);
               BrcProgressListener.access$setPopup$p(this.this$0, null);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new BrcProgressListener.updateProgress$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcProgressListener.updateProgress$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BrcProgressListener.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.service.listener.BrcProgressListener$updateProgress$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class updateProgress$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BrcProgressListener this$0;
      final Bes3BikeUpdate $update;

      updateProgress$2(BrcProgressListener $receiver, Bes3BikeUpdate $update, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$update = $update;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BdPopupControl newPopup = BrcProgressListener.access$getPopupProvider$p(this.this$0).getBikeTransfer(this.$update);
               BrcProgressListener.access$setPopup$p(this.this$0, newPopup);
               newPopup.show();
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new BrcProgressListener.updateProgress$2(this.this$0, this.$update, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcProgressListener.updateProgress$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
