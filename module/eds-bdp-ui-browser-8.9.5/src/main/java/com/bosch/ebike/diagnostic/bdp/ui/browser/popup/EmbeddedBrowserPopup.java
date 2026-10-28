package com.bosch.ebike.diagnostic.bdp.ui.browser.popup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserParams;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0002\f\rB\u0019\b\u0007\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/EmbeddedBrowserPopup;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/popup/BdJavaViewPopup;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/EmbeddedBrowserPopupView;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/EmbeddedBrowserPopupViewModel;",
         "",
         "browserParams",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/embedded/EmbeddedBrowserParams;",
         "viewLoader",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdFluentViewLoader;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/browser/embedded/EmbeddedBrowserParams;Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdFluentViewLoader;)V",
         "init",
         "",
         "Companion",
         "Provider",
         "eds-bdp-ui-browser"
   }
)
public final class EmbeddedBrowserPopup extends BdJavaViewPopup<EmbeddedBrowserPopupView, EmbeddedBrowserPopupViewModel, Boolean> {
   @NotNull
   public static final EmbeddedBrowserPopup.Companion Companion = new EmbeddedBrowserPopup.Companion(null);
   @NotNull
   private final EmbeddedBrowserParams browserParams;
   @NotNull
   private static final PopupPriority PRIORITY_EMBEDDED_BROWSER_POPUP = PopupPriority.EMBEDDED_BROWSER;

   @Inject
   public EmbeddedBrowserPopup(@Assisted @NotNull EmbeddedBrowserParams browserParams, @NotNull BdFluentViewLoader viewLoader) {
      super(browserParams.getCallback(), PRIORITY_EMBEDDED_BROWSER_POPUP.getContext(), PRIORITY_EMBEDDED_BROWSER_POPUP.getPriority(), viewLoader);
      Intrinsics.checkNotNullParameter(browserParams, "browserParams");
      Intrinsics.checkNotNullParameter(viewLoader, "viewLoader");
      this.browserParams = browserParams;
   }

   public final void init() {
      this.getViewModel().closeActionProperty().set(() -> EmbeddedBrowserPopup.init$lambda$0(this));
      this.getViewModel().getBrowserParams().set(this.browserParams);
   }

   private static final void init$lambda$0(EmbeddedBrowserPopup this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.getViewModel().clear();
      this$0.close(false);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/EmbeddedBrowserPopup$Companion;",
            "",
            "()V",
            "PRIORITY_EMBEDDED_BROWSER_POPUP",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/popup/PopupPriority;",
            "eds-bdp-ui-browser"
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
            "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/EmbeddedBrowserPopup$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/EmbeddedBrowserPopup;",
            "browserParams",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/embedded/EmbeddedBrowserParams;",
            "eds-bdp-ui-browser"
      }
   )
   public interface Provider {
      @NotNull
      EmbeddedBrowserPopup get(@NotNull EmbeddedBrowserParams var1);
   }
}
