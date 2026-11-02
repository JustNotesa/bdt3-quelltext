package com.bosch.ebike.diagnostic.bdp.ui.service.listener;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.service.ApplicationService;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanStatus;
import com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanWatchdogService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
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
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\f\u001a\u00020\rH\u0014J\u0016\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/listener/BoschDevNodeCleanServiceListener;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/AbstractUiService;",
         "watchdog",
         "Lcom/bosch/ebike/diagnostic/service/bes2/BoschDevNodeCleanWatchdogService;",
         "application",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/ApplicationService;",
         "popupProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/contract/popup/BdPopupProvider;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/BoschDevNodeCleanWatchdogService;Lcom/bosch/ebike/diagnostic/bdp/ui/service/ApplicationService;Lcom/bosch/ebike/diagnostic/bdp/ui/contract/popup/BdPopupProvider;)V",
         "currentPopup",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/BdPopupControl;",
         "Ljava/lang/Void;",
         "doInit",
         "",
         "replacePopup",
         "newPopup",
         "showOrHidePopup",
         "state",
         "Lcom/bosch/ebike/diagnostic/service/bes2/BoschDevNodeCleanStatus;",
         "bdp-ui"
   }
)
public final class BoschDevNodeCleanServiceListener extends AbstractUiService {
   @NotNull
   private final BoschDevNodeCleanWatchdogService watchdog;
   @NotNull
   private final BdPopupProvider popupProvider;
   @Nullable
   private BdPopupControl<Void> currentPopup;

   @Inject
   private BoschDevNodeCleanServiceListener(BoschDevNodeCleanWatchdogService watchdog, ApplicationService application, BdPopupProvider popupProvider) {
      super(CollectionsKt.listOf(new AbstractService[]{watchdog, application}));
      this.watchdog = watchdog;
      this.popupProvider = popupProvider;
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(FlowKt.onEach(this.watchdog.getServiceState(), new BoschDevNodeCleanServiceListener.doInit$1(this, null)), this.getScope());
   }

   private final void showOrHidePopup(BoschDevNodeCleanStatus state) {
      // Kotlin-Enum-when (WhenMappings.$EnumSwitchMapping$0): Ordinal-Mapping 1..5
      switch (state) {
         case NO_APPLICABLE_BUI_CONNECTED:
            break;
         case MISSING:
            BdPopupControl missingPopup = this.popupProvider.getBoschDevNodeCleanServiceMissingPopup();
            Intrinsics.checkNotNullExpressionValue(missingPopup, "popupProvider.boschDevNodeCleanServiceMissingPopup");
            this.replacePopup(missingPopup);
            break;
         case STARTING:
            BdPopupControl startingPopup = this.popupProvider.getBoschDevNodeCleanServiceStartingPopup();
            Intrinsics.checkNotNullExpressionValue(startingPopup, "popupProvider.boschDevNo\u2026CleanServiceStartingPopup");
            this.replacePopup(startingPopup);
            break;
         case RUNNING:
            if (this.currentPopup != null) {
               this.currentPopup.close(null);
            }
            break;
         case START_ERROR:
            BdPopupControl startFailedPopup = this.popupProvider.getBoschDevNodeCleanServiceStartFailedPopup();
            Intrinsics.checkNotNullExpressionValue(startFailedPopup, "popupProvider.boschDevNo\u2026anServiceStartFailedPopup");
            this.replacePopup(startFailedPopup);
      }
   }

   private final void replacePopup(BdPopupControl<Void> newPopup) {
      newPopup.show();
      if (this.currentPopup != null) {
         this.currentPopup.close(null);
      }

      this.currentPopup = newPopup;
   }

   public static final void access$showOrHidePopup(BoschDevNodeCleanServiceListener $this, BoschDevNodeCleanStatus state) {
      $this.showOrHidePopup(state);
   }

   @DebugMetadata(
      f = "BoschDevNodeCleanServiceListener.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.service.listener.BoschDevNodeCleanServiceListener$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/BoschDevNodeCleanStatus;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<BoschDevNodeCleanStatus, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BoschDevNodeCleanServiceListener this$0;

      doInit$1(BoschDevNodeCleanServiceListener $receiver, Continuation $completion) {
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
               BoschDevNodeCleanStatus it = (BoschDevNodeCleanStatus)this.L$0;
               BoschDevNodeCleanServiceListener.access$showOrHidePopup(this.this$0, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BoschDevNodeCleanServiceListener.doInit$1 continuation = new BoschDevNodeCleanServiceListener.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BoschDevNodeCleanStatus p1, @Nullable Continuation<? super Unit> p2) {
         return ((BoschDevNodeCleanServiceListener.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
