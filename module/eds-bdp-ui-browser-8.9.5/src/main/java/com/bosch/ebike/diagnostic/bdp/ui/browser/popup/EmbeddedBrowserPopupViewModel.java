package com.bosch.ebike.diagnostic.bdp.ui.browser.popup;

import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserParams;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModelBase;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u00020\u000bH\u0014R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/EmbeddedBrowserPopupViewModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/popup/simplepopup/BdSimplePopupViewModelBase;",
         "()V",
         "browserParams",
         "Ljavafx/beans/property/SimpleObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/embedded/EmbeddedBrowserParams;",
         "getBrowserParams",
         "()Ljavafx/beans/property/SimpleObjectProperty;",
         "setBrowserParams",
         "(Ljavafx/beans/property/SimpleObjectProperty;)V",
         "clear",
         "",
         "extend",
         "eds-bdp-ui-browser"
   }
)
public final class EmbeddedBrowserPopupViewModel extends BdSimplePopupViewModelBase {
   @NotNull
   private SimpleObjectProperty<EmbeddedBrowserParams> browserParams = new SimpleObjectProperty<>();

   @NotNull
   public final SimpleObjectProperty<EmbeddedBrowserParams> getBrowserParams() {
      return this.browserParams;
   }

   public final void setBrowserParams(@NotNull SimpleObjectProperty<EmbeddedBrowserParams> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.browserParams = $set$$$;
   }

   @Override
   protected void extend() {
   }

   public final void clear() {
      this.browserParams.set(new EmbeddedBrowserParams(null, null, null, null, 15, null));
   }
}
