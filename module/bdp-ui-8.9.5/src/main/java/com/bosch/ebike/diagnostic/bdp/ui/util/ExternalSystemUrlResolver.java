package com.bosch.ebike.diagnostic.bdp.ui.util;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.Methods.GetUrl;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExternalSystemUrlResolver {
   private static final Logger LOGGER = LoggerFactory.getLogger(ExternalSystemUrlResolver.class);
   private final Bus bus;
   private final BrowserStarter browserStarter;

   @Inject
   public ExternalSystemUrlResolver(Bus bus, BrowserStarter browserStarter) {
      this.bus = bus;
      this.browserStarter = browserStarter;
   }

   public void openUrlInBrowser(ExternalSystemUrl systemUrl) {
      try {
         URL url = this.getUrl(systemUrl);
         LOGGER.info("Open URL: '{}'", url);
         this.browserStarter.browseTo(url.toURI());
      } catch (IOException | URISyntaxException ex) {
         LOGGER.error("Failed to open ExternalSystemUrl '{}'", systemUrl.name(), ex);
      }
   }

   public URL getUrl(ExternalSystemUrl systemUrl) throws URISyntaxException {
      Either<ErrorResult, URL> urlObjectEither = this.bus.rpcSync(GetUrl.INSTANCE, systemUrl);
      if (urlObjectEither.isLeft()) {
         throw new URISyntaxException("<URL missing>", String.format("Error loading the ExternalSystemUrl.'%s'", systemUrl.name()));
      } else {
         return urlObjectEither.getRight();
      }
   }
}
