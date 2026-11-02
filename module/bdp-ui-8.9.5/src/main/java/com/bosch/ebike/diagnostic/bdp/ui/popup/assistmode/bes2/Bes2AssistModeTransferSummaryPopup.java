package com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.bes2;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.AssistModeAction;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0002\r\u000eB3\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0002\u0010\f\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/bes2/Bes2AssistModeTransferSummaryPopup;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/popup/BdViewPopup;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/bes2/Bes2AssistModeTransferSummaryView;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/bes2/Bes2AssistModeTransferSummaryViewModel;",
         "",
         "viewLoader",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdFluentViewLoader;",
         "consumer",
         "Ljava/util/function/Consumer;",
         "installable",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2DuApplication;",
         "removable",
         "(Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdFluentViewLoader;Ljava/util/function/Consumer;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2DuApplication;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2DuApplication;)V",
         "Companion",
         "Provider",
         "bdp-ui"
   }
)
public final class Bes2AssistModeTransferSummaryPopup extends BdViewPopup<Bes2AssistModeTransferSummaryView, Bes2AssistModeTransferSummaryViewModel, Boolean> {
   @NotNull
   public static final Bes2AssistModeTransferSummaryPopup.Companion Companion = new Bes2AssistModeTransferSummaryPopup.Companion(null);
   @NotNull
   private static final PopupPriority popupPriority = PopupPriority.ASSIST_MODE_TRANSFER_SUMMERY;

   @Inject
   public Bes2AssistModeTransferSummaryPopup(
      @NotNull BdFluentViewLoader viewLoader,
      @Assisted @NotNull Consumer<Boolean> consumer,
      @Assisted("install") @NotNull Bes2DuApplication installable,
      @Assisted("remove") @NotNull Bes2DuApplication removable
   ) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      Intrinsics.checkNotNullParameter(viewLoader, "viewLoader");
      Intrinsics.checkNotNullParameter(consumer, "consumer");
      Intrinsics.checkNotNullParameter(installable, "installable");
      Intrinsics.checkNotNullParameter(removable, "removable");
      this.getViewModel().getAssistModeTransferList().add(new Bes2AssistModeTransfer(removable, AssistModeAction.DELETE));
      this.getViewModel().getAssistModeTransferList().add(new Bes2AssistModeTransfer(installable, AssistModeAction.INSTALL));
      this.getViewModel().setCancelAction(new Bes2AssistModeTransferSummaryPopup.$1(this));
      this.getViewModel().setTransferAction(new Bes2AssistModeTransferSummaryPopup.$2(this));
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "", "invoke"}
   )
   static final class $1 extends Lambda<Unit> implements Function0<Unit> {
      final Bes2AssistModeTransferSummaryPopup this$0;

      $1(Bes2AssistModeTransferSummaryPopup $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      // REKONSTRUIERT aus Bytecode: Original hat "void invoke()" plus Brücke "Object invoke()";
      // Java kann beide nicht gleichzeitig führen -> Unit-Variante (Brücke und Verhalten identisch)
      public final Unit invoke() {
         this.this$0.close(false);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "", "invoke"}
   )
   static final class $2 extends Lambda<Unit> implements Function0<Unit> {
      final Bes2AssistModeTransferSummaryPopup this$0;

      $2(Bes2AssistModeTransferSummaryPopup $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      // REKONSTRUIERT aus Bytecode: Original hat "void invoke()" plus Brücke "Object invoke()";
      // Java kann beide nicht gleichzeitig führen -> Unit-Variante (Brücke und Verhalten identisch)
      public final Unit invoke() {
         this.this$0.close(true);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/bes2/Bes2AssistModeTransferSummaryPopup$Companion;",
            "",
            "()V",
            "popupPriority",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/popup/PopupPriority;",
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

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\bH&\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/bes2/Bes2AssistModeTransferSummaryPopup$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/bes2/Bes2AssistModeTransferSummaryPopup;",
            "consumer",
            "Ljava/util/function/Consumer;",
            "",
            "installable",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2DuApplication;",
            "removable",
            "bdp-ui"
      }
   )
   public interface Provider {
      @NotNull
      Bes2AssistModeTransferSummaryPopup get(
         @NotNull Consumer<Boolean> consumer, @Assisted("install") @NotNull Bes2DuApplication installable, @Assisted("remove") @NotNull Bes2DuApplication removable
      );
   }
}
