package com.bosch.ebike.diagnostic.bdp.ui.service.listener;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.service.ApplicationService;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BikeAdapter;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB'\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\u0017\u0010\u0016\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002\u00a2\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/listener/UsbVersionListener;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "popupProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/contract/popup/BdPopupProvider;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BikeAdapter;",
         "uiExecutor",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UIExecutor;",
         "application",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/ApplicationService;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/contract/popup/BdPopupProvider;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BikeAdapter;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UIExecutor;Lcom/bosch/ebike/diagnostic/bdp/ui/service/ApplicationService;)V",
         "popup",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/BdPopupControl;",
         "Ljava/lang/Void;",
         "getPopup",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/BdPopupControl;",
         "popup$delegate",
         "Lkotlin/Lazy;",
         "doInit",
         "",
         "doShutdown",
         "hideExistingPopup",
         "onUsbVersionChange",
         "version",
         "",
         "(Ljava/lang/Integer;)V",
         "showUsbVersionMissmatchPopup",
         "Companion",
         "bdp-ui"
   }
)
public final class UsbVersionListener extends AbstractService {
   @NotNull
   public static final UsbVersionListener.Companion Companion = new UsbVersionListener.Companion(null);
   @NotNull
   private final BdPopupProvider popupProvider;
   @NotNull
   private final Bes3BikeAdapter bike;
   @NotNull
   private final UIExecutor uiExecutor;
   @NotNull
   private final Lazy popup$delegate;
   public static final int USB_PROTOCOL_CURRENT_VERSION = 6;

   @Inject
   private UsbVersionListener(BdPopupProvider popupProvider, Bes3BikeAdapter bike, UIExecutor uiExecutor, ApplicationService application) {
      super(CollectionsKt.listOf(new IService[]{bike, application}));
      this.popupProvider = popupProvider;
      this.bike = bike;
      this.uiExecutor = uiExecutor;
      this.popup$delegate = LazyKt.lazy(new UsbVersionListener.popup$2(this));
   }

   private final BdPopupControl<Void> getPopup() {
      Lazy popupDelegate = this.popup$delegate;
      Object popupValue = popupDelegate.getValue();
      Intrinsics.checkNotNullExpressionValue(popupValue, "<get-popup>(...)");
      return (BdPopupControl<Void>)popupValue;
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(FlowKt.onEach(this.bike.getBrcUsbVersion(), new UsbVersionListener.doInit$1(this, null)), this.getScope());
   }

   @Override
   public void doShutdown() {
      super.doShutdown();
      this.hideExistingPopup();
   }

   private final void onUsbVersionChange(Integer version) {
      if (version != null && version > 6) {
         this.showUsbVersionMissmatchPopup();
      } else {
         this.hideExistingPopup();
      }
   }

   private final void showUsbVersionMissmatchPopup() {
      this.getPopup().show();
   }

   private final void hideExistingPopup() {
      this.getPopup().close(null);
   }

   public static final UIExecutor access$getUiExecutor$p(UsbVersionListener $this) {
      return $this.uiExecutor;
   }

   public static final void access$onUsbVersionChange(UsbVersionListener $this, Integer version) {
      $this.onUsbVersionChange(version);
   }

   public static final BdPopupProvider access$getPopupProvider$p(UsbVersionListener $this) {
      return $this.popupProvider;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/bdp/ui/service/listener/UsbVersionListener$Companion;", "", "()V", "USB_PROTOCOL_CURRENT_VERSION", "", "bdp-ui"}
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "UsbVersionListener.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.service.listener.UsbVersionListener$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "version", ""}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final UsbVersionListener this$0;

      doInit$1(UsbVersionListener $receiver, Continuation $completion) {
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
               Integer version = (Integer)this.L$0;
               UsbVersionListener.access$getUiExecutor$p(this.this$0)
                  .execute(() -> UsbVersionListener.doInit$1.invokeSuspend$lambda$0(this.this$0, version));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         UsbVersionListener.doInit$1 continuation = new UsbVersionListener.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Integer p1, @Nullable Continuation<? super Unit> p2) {
         return ((UsbVersionListener.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final void invokeSuspend$lambda$0(UsbVersionListener this$0, Integer $version) {
         UsbVersionListener.access$onUsbVersionChange(this$0, $version);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/BdPopupControl;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "invoke"}
   )
   static final class popup$2 extends Lambda<BdPopupControl<Void>> implements Function0<BdPopupControl<Void>> {
      final UsbVersionListener this$0;

      popup$2(UsbVersionListener $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      public final BdPopupControl<Void> invoke() {
         return UsbVersionListener.access$getPopupProvider$p(this.this$0).getUsbMissmatchPopup();
      }
   }
}
