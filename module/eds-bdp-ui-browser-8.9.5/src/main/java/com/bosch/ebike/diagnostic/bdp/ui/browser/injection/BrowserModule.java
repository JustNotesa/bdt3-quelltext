package com.bosch.ebike.diagnostic.bdp.ui.browser.injection;

import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.browser.EmbeddedBrowser;
import com.bosch.ebike.diagnostic.bdp.ui.browser.desktop.DesktopBrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserWebkit;
import com.bosch.ebike.diagnostic.bdp.ui.browser.popup.BrowserPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.browser.popup.BrowserPopupProviderImpl;
import com.bosch.ebike.diagnostic.common.common.inject.OverridableModule;
import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014\u00a8\u0006\u0005",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/injection/BrowserModule;",
         "Lcom/bosch/ebike/diagnostic/common/common/inject/OverridableModule;",
         "()V",
         "configure",
         "",
         "eds-bdp-ui-browser"
   }
)
public final class BrowserModule extends OverridableModule {
   public BrowserModule() {
      super(BrowserStarter.class);
   }

   @Override
   protected void configure() {
      super.configure();
      this.bind(BrowserStarter.class).to(DesktopBrowserStarter.class);
      this.bind(EmbeddedBrowser.class).to(EmbeddedBrowserWebkit.class).asEagerSingleton();
      this.bind(BrowserPopupProvider.class).to(BrowserPopupProviderImpl.class);
   }
}
