package com.bosch.ebike.diagnostic.bdp.ui.browser.popup;

import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserParams;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/BrowserPopupProviderImpl;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/BrowserPopupProvider;",
         "embeddedBrowserPopupProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/EmbeddedBrowserPopup$Provider;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/browser/popup/EmbeddedBrowserPopup$Provider;)V",
         "getEmbeddedBrowserPopup",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/BdPopupControl;",
         "",
         "browserParams",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/embedded/EmbeddedBrowserParams;",
         "eds-bdp-ui-browser"
   }
)
public final class BrowserPopupProviderImpl implements BrowserPopupProvider {
   @NotNull
   private final EmbeddedBrowserPopup.Provider embeddedBrowserPopupProvider;

   @Inject
   public BrowserPopupProviderImpl(@NotNull EmbeddedBrowserPopup.Provider embeddedBrowserPopupProvider) {
      super();
      Intrinsics.checkNotNullParameter(embeddedBrowserPopupProvider, "embeddedBrowserPopupProvider");
      this.embeddedBrowserPopupProvider = embeddedBrowserPopupProvider;
   }

   @NotNull
   @Override
   public BdPopupControl<Boolean> getEmbeddedBrowserPopup(@NotNull EmbeddedBrowserParams browserParams) {
      Intrinsics.checkNotNullParameter(browserParams, "browserParams");
      EmbeddedBrowserPopup popup = this.embeddedBrowserPopupProvider.get(browserParams);
      popup.init();
      return popup;
   }
}
