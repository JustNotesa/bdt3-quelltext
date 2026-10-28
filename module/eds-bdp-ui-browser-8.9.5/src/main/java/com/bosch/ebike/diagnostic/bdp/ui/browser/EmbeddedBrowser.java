package com.bosch.ebike.diagnostic.bdp.ui.browser;

import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserParams;
import java.util.List;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.scene.layout.StackPane;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H&\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/EmbeddedBrowser;",
         "",
         "browseTo",
         "",
         "browserParams",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/embedded/EmbeddedBrowserParams;",
         "configure",
         "executeScript",
         "script",
         "",
         "getLayout",
         "Ljavafx/scene/layout/StackPane;",
         "isLoadingSite",
         "Ljavafx/beans/property/ReadOnlyBooleanProperty;",
         "whitelist",
         "hosts",
         "",
         "Companion",
         "eds-bdp-ui-browser"
   }
)
public interface EmbeddedBrowser {
   @NotNull
   EmbeddedBrowser.Companion Companion = EmbeddedBrowser.Companion.$$INSTANCE;
   @NotNull
   String defaultFallbackUrl = "https://www.bosch-ebike.com";

   @NotNull
   StackPane getLayout();

   @Nullable
   Object executeScript(@NotNull String var1);

   @NotNull
   ReadOnlyBooleanProperty isLoadingSite();

   void configure();

   void browseTo(@NotNull EmbeddedBrowserParams var1);

   void whitelist(@NotNull List<String> var1);

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/EmbeddedBrowser$Companion;",
            "",
            "()V",
            "defaultFallbackUrl",
            "",
            "defaultWhitelistedHosts",
            "",
            "getDefaultWhitelistedHosts",
            "()Ljava/util/List;",
            "testingWhitelistedHosts",
            "getTestingWhitelistedHosts",
            "eds-bdp-ui-browser"
      }
   )
   final class Companion {
      static final EmbeddedBrowser.Companion $$INSTANCE = new EmbeddedBrowser.Companion();
      @NotNull
      public static final String defaultFallbackUrl = "https://www.bosch-ebike.com";
      @NotNull
      private static final List<String> defaultWhitelistedHosts;
      @NotNull
      private static final List<String> testingWhitelistedHosts = CollectionsKt.listOf("bosch.tech");

      private Companion() {
      }

      @NotNull
      public final List<String> getDefaultWhitelistedHosts() {
         return defaultWhitelistedHosts;
      }

      @NotNull
      public final List<String> getTestingWhitelistedHosts() {
         return testingWhitelistedHosts;
      }

      static {
         String[] var0 = new String[]{
            "bosch.com", "connected-biking.cloud", "bosch-ebike.net", "bosch-ebike.biz", "bosch-ebike.com", "bosch-ebike.de", "bosch.form.cloud"
         };
         defaultWhitelistedHosts = CollectionsKt.listOf(var0);
      }
   }
}
