package com.bosch.ebike.diagnostic.base.domain.obc.service.urls;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpHelper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Inject;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.Headers.Builder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DealerPortalUrlProvider {
   protected static final Logger LOGGER = LoggerFactory.getLogger(DealerPortalUrlProvider.class);
   @Inject
   private HttpHelper httpHelper;

   public Map<ExternalSystemUrl, String> loadDealerPortalUrlsViaHttp(URL urlToFetchUrlsFrom) {
      Headers headers = new Builder().build();
      JsonNode urls = null;

      try {
         URI uri = urlToFetchUrlsFrom.toURI();
         Response response = this.httpHelper.performRequest(uri, "GET", headers, null);
         if (response != null && response.code() >= 200 && response.code() <= 299) {
            String bodyAsString = response.body().string();
            urls = new ObjectMapper().readTree(bodyAsString);
            LOGGER.info("Received urls for portal: {}", urls);
         } else {
            LOGGER.error("Invalid response code {} received when trying to retrieve URLs", response != null ? response.code() : "-");
         }
      } catch (IOException | URISyntaxException e) {
         LOGGER.error("Could not load URLs or parse response body: message {}", e.getMessage());
      }

      return this.dealerPortalBdpUrlsToUrlMap(urls);
   }

   protected Map<ExternalSystemUrl, String> dealerPortalBdpUrlsToUrlMap(JsonNode urls) {
      EnumMap<ExternalSystemUrl, String> result = new EnumMap<>(ExternalSystemUrl.class);
      Arrays.stream(ExternalSystemUrl.values()).filter(ExternalSystemUrl::isUrlFromHttp).forEach(url -> {
         String externalUrl = this.getExternalUrlFromResponse(urls, url);
         if (externalUrl != null) {
            result.put(url, externalUrl);
         }
      });
      return result;
   }

   private String getExternalUrlFromResponse(JsonNode urls, ExternalSystemUrl url) {
      boolean valueIsMissing = urls == null || urls.get(url.getJsonFieldName()) == null;
      if (valueIsMissing) {
         LOGGER.warn("Skipping url entry for {} as it was not present in the response", url);
         return null;
      } else {
         return urls.get(url.getJsonFieldName()).textValue();
      }
   }
}
