package com.bosch.ebike.diagnostic.bdp.ui.view.download;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \n2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0002\n\u000bB\u0019\b\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\t\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/download/FileDownloadPopup;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/popup/BdViewPopup;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/download/FileDownloadView;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/download/FileDownloadViewModel;",
         "",
         "progress",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "viewLoader",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdFluentViewLoader;",
         "(Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdFluentViewLoader;)V",
         "Companion",
         "Provider",
         "bdp-ui"
   }
)
public final class FileDownloadPopup extends BdViewPopup<FileDownloadView, FileDownloadViewModel, Unit> {
   @NotNull
   public static final FileDownloadPopup.Companion Companion = new FileDownloadPopup.Companion(null);
   @NotNull
   private static final PopupPriority popupPriority = PopupPriority.BIKE_TRANSFER;

   @Inject
   private FileDownloadPopup(@Assisted SubscribableProgress progress, BdFluentViewLoader viewLoader) {
      super(FileDownloadPopup::_init_$lambda$0, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getViewModel().setClosePopupCallback(new FileDownloadPopup.$2(this));
      this.getViewModel().subscribeProgressBar(progress);
   }

   private static final void _init_$lambda$0(Unit it) {
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "", "invoke"}
   )
   static final class $2 extends Lambda<Unit> implements Function0<Unit> {
      final FileDownloadPopup this$0;

      $2(FileDownloadPopup $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      // REKONSTRUIERT aus Bytecode: Original hat "void invoke()" plus Brücke "Object invoke()";
      // Java kann beide nicht gleichzeitig führen -> Unit-Variante (Brücke und Verhalten identisch)
      public final Unit invoke() {
         this.this$0.close(null);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/download/FileDownloadPopup$Companion;",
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
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/download/FileDownloadPopup$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/download/FileDownloadPopup;",
            "progress",
            "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
            "bdp-ui"
      }
   )
   public interface Provider {
      @NotNull
      FileDownloadPopup get(@NotNull SubscribableProgress progress);
   }
}
