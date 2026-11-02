package com.bosch.ebike.diagnostic.bdp.ui.browser.desktop;

import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import java.awt.Desktop;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/desktop/DesktopBrowserStarter;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/BrowserStarter;",
         "()V",
         "browseTo",
         "",
         "uri",
         "Ljava/net/URI;",
         "eds-bdp-ui-browser"
   }
)
public final class DesktopBrowserStarter implements BrowserStarter {
   private static final Logger LOGGER = LoggerFactory.getLogger(DesktopBrowserStarter.class);

   @Override
   public void browseTo(@Nullable URI uri) throws IOException {
      // MAC-PORT TEST-STUB (nicht Bosch-Original): Wenn BDT_AUTH_STUB gesetzt ist
      // und das Ziel auf localhost zeigt (lokale Keycloak-Attrappe), wird KEIN echter
      // Browser geoeffnet. Grund: ein echter Browser (z.B. Firefox) feuert aus seiner
      // Historie phantom-Anfragen ohne Query an den Callback-Server und loest damit
      // "Callback did not contain required query parameters" aus. Stattdessen ruft das
      // Tool die Auth-URL selbst per HTTP ab; die Attrappe liefert den Code dann direkt
      // an den Callback-Server. Die echten Login-Pruefungen (PKCE, Token-Signatur,
      // iss/aud/exp) bleiben unveraendert. Siehe mac-port/keycloak-stub/README.md.
      if (uri != null && System.getenv("BDT_AUTH_STUB") != null && isLocalhost(uri)) {
         fetchViaHttpInBackground(uri);
         return;
      }

      if (uri != null && Desktop.isDesktopSupported()) {
         Desktop.getDesktop().browse(uri);
      } else {
         throw new IOException("Could not open browser at " + uri);
      }
   }

   private static boolean isLocalhost(URI uri) {
      String host = uri.getHost();
      return "localhost".equals(host) || "127.0.0.1".equals(host);
   }

   private static void fetchViaHttpInBackground(URI uri) {
      Thread t = new Thread(() -> {
         try {
            LOGGER.info("[AUTH-STUB] Rufe Auth-URL direkt per HTTP ab (kein Browser): {}", uri);
            HttpURLConnection conn = (HttpURLConnection)new URL(uri.toString()).openConnection();
            conn.setRequestMethod("GET");
            conn.setInstanceFollowRedirects(true);
            conn.setConnectTimeout(10000);
            conn.setReadTimeout(10000);
            int code = conn.getResponseCode();
            try (InputStream in = conn.getInputStream()) {
               in.readAllBytes();
            } catch (IOException ignored) {
               // Antwortkoerper ist fuer den Stub-Ablauf nicht noetig
            }
            LOGGER.info("[AUTH-STUB] Auth-URL beantwortet mit HTTP {}", code);
         } catch (Exception e) {
            LOGGER.error("[AUTH-STUB] Konnte Auth-URL nicht abrufen: {}", e.getMessage());
         }
      }, "auth-stub-browser");
      t.setDaemon(true);
      t.start();
   }
}
