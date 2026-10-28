package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.Methods.GetUrlObject;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.domain.persistence.ProxyState;
import com.bosch.ebike.diagnostic.domain.persistence.Proxy.DataPoints.State;
import com.vdurmont.semver4j.Semver;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.Pair;
import org.apache.http.client.utils.URIBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Deprecated(forRemoval = false)
public abstract class HttpServiceLegacy extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(HttpServiceLegacy.class);
   private static final String USER_AGENT_PREFIX = "bdp/";
   private final ExternalSystemUrl defaultBasePath;

   protected HttpServiceLegacy(@NotNull AddressBook addressBook, @NotNull List<DataPoint<?>> dataPointTypes, @NotNull ExternalSystemUrl defaultBasePath) {
      super(addressBook, dataPointTypes);
      this.defaultBasePath = defaultBasePath;
   }

   @Override
   protected void doInit() {
      this.getConfigurations().forEach(ApiConfiguration::configure);
      // Bytecode: subscribeToDataPointAndRead(DataPoint, Consumer) - expliziter Cast, da die Lambda sonst mehrdeutig ist
      this.subscribeToDataPointAndRead(AccessToken.INSTANCE, (Consumer<com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken>) token -> this.setAccessTokenForHttpClient(token != null ? token.encodedForm() : null));
      this.subscribeToDataPointAndRead(State.INSTANCE, this::setProxySelectorForHttpClient);
      this.afterInitialization(Urls.INSTANCE, () -> this.setBasePathGetParameters(this.defaultBasePath, this::setBasePath));
   }

   public abstract void setBasePath(@Nullable String var1);

   protected void setAccessTokenForHttpClient(String encodedToken) {
      this.getConfigurations().forEach(config -> config.setAccessToken(encodedToken));
   }

   protected abstract List<? extends ApiConfiguration> getConfigurations();

   protected void forceRefreshOfToken() {
      com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken token = this.bus.read(AccessToken.INSTANCE);
      this.setAccessTokenForHttpClient(token == null ? null : token.encodedForm());
   }

   public void setProxySelectorForHttpClient(@Nullable ProxyState proxySelector) {
      if (proxySelector != null) {
         this.getConfigurations().forEach(client -> client.configureProxy(proxySelector));
      }
   }

   public String getUserAgent() {
      Semver bdpVersion = this.getBus().rpcSync(GetCurrentBdpVersion.INSTANCE).orElse(new Semver("0.0.0"));
      return "bdp/" + bdpVersion.toString();
   }

   protected void setBasePathGetParameters(ExternalSystemUrl externalSystemUrl, Consumer<String> setBasePathFunction) {
      this.setBasePathGetParameters(externalSystemUrl, UrlFileLookupMode.USE_RESOURCES_DEFINED_IN_SETTINGS, setBasePathFunction);
   }

   protected Map<String, String> setBasePathGetParameters(
      ExternalSystemUrl externalSystemUrl, UrlFileLookupMode urlFileLookupMode, Consumer<String> setBasePathFunction
   ) {
      return this.bus.rpcSync(GetUrlObject.INSTANCE, new Pair<>(externalSystemUrl, urlFileLookupMode)).andThen(urlObject -> {
         URIBuilder builder = new URIBuilder();
         builder.setScheme(urlObject.getScheme());
         builder.setHost(urlObject.getHost());
         builder.setPath(urlObject.getPath());

         try {
            URL url = builder.build().toURL();
            return Either.right(new Pair<>(url, urlObject.getParameters()));
         } catch (MalformedURLException | URISyntaxException e) {
            LOGGER.error("Could not set default base path to {}: some features may not work.", externalSystemUrl);
            return Either.left(new ExceptionThrown(e));
         }
      }).observeLeft(e -> {
         EitherUtils.log(LOGGER, e);
         setBasePathFunction.accept(null);
      }).mapRight(urlAndParams -> {
         URL url = urlAndParams.getFirst();
         Map<String, String> params = urlAndParams.getSecond();
         setBasePathFunction.accept(url.toString());
         return params;
      }).orElse(Map.of());
   }
}
