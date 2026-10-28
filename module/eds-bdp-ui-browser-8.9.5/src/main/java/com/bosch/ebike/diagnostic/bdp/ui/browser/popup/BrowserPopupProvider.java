package com.bosch.ebike.diagnostic.bdp.ui.browser.popup;

import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserParams;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/BrowserPopupProvider;",
         "",
         "getEmbeddedBrowserPopup",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/BdPopupControl;",
         "",
         "browserParams",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/embedded/EmbeddedBrowserParams;",
         "eds-bdp-ui-browser"
   }
)
public interface BrowserPopupProvider {
   @NotNull
   BdPopupControl<Boolean> getEmbeddedBrowserPopup(@NotNull EmbeddedBrowserParams var1);
}
